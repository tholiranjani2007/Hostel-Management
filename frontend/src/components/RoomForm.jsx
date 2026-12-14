import { useState } from "react";

const emptyForm = { roomNo: "", block: "", capacity: "", roomtime: "" };

function RoomForm({ initial, onSave, onCancel }) {
  const [form, setForm] = useState(
    initial
      ? { roomNo: initial.roomNo, block: initial.block, capacity: initial.capacity, roomtime: initial.roomtime }
      : emptyForm
  );

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const ok = await onSave(form);
    if (ok && !initial) setForm(emptyForm);
  };

  return (
    <form className="card room-form" onSubmit={handleSubmit}>
      <h3>{initial ? `Edit room #${initial.id}` : "Add room"}</h3>
      <input name="roomNo" placeholder="Room No" value={form.roomNo} onChange={handleChange} required />
      <input name="block" placeholder="Block" value={form.block} onChange={handleChange} required />
      <input name="capacity" type="number" placeholder="Capacity" value={form.capacity} onChange={handleChange} required />
      <input name="roomtime" placeholder="Room Time" value={form.roomtime} onChange={handleChange} required />
      <div className="row">
        <button type="submit">{initial ? "Update" : "Add"}</button>
        {initial && (
          <button type="button" className="secondary" onClick={onCancel}>Cancel</button>
        )}
      </div>
    </form>
  );
}

export default RoomForm;
