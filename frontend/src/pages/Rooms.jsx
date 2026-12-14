import { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import StudentForm from "../components/RoomForm";
import RoomForm from "../components/RoomForm";

function Rooms() {
  const { isWarden } = useAuth();
  const [rooms, setStudents] = useState([]);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const loadRooms = async () => {
    try {
      const { data } = await api.get("/rooms");

      setRooms(data);
      setError("");
    } catch {
      setError("Could not load rooms");
    } finally {
      setLoading(false);
    }
  };


  useEffect(() => {
    loadRooms();
  }, []);

  const handleSave = async (roomData) => {
    try {
      if (editing) {
        await api.put(`/rooms/${editing.id}`, roomData);
      } else {
        await api.post("/rooms", roomData);
      }
      setEditing(null);
      await loadRoom();
      return true;
    } catch (err) {
      setError(err.response?.status === 403 ? "Only wardens can do this" : "Save failed");
      return false;
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this room?")) return;
    try {
      await api.delete(`/rooms/${id}`);
      await loadStudents();
    } catch (err) {
      setError(err.response?.status === 403 ? "Only wardens can do this" : "Delete failed");
    }
  };

  return (
    <div>
      <h2>Rooms</h2>
      {error && <p className="error">{error}</p>}

      {isWarden && (
        <RoomForm
          key={editing?.id ?? "new"}
          initial={editing}
          onSave={handleSave}
          onCancel={() => setEditing(null)}
        />
      )}

      {loading ? (
        <p>Loading...</p>
      ) : Rooms.length === 0 ? (
        <p>No rooms yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Room No</th>
              <th>Block</th>
              <th>Capacity</th>
              <th>Room Time</th>
              {isWarden && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {Rooms.map((s) => (
              <tr key={s.id}>
                <td>{s.id}</td>
                <td>{s.roomNo}</td>
                <td>{s.block}</td>
                <td>{s.capacity}</td>
                <td>{s.roomtime}</td>
                {isWarden && (
                  <td className="row">
                    <button className="secondary" onClick={() => setEditing(s)}>Edit</button>
                    <button className="danger" onClick={() => handleDelete(s.id)}>Delete</button>
                  </td>
                )}
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default Rooms;
