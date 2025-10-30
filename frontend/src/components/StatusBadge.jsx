export default function StatusBadge({ status }){
const color = status === 'ACCEPTED' ? 'bg-emerald-100 text-emerald-700' :
status === 'RUNNING' ? 'bg-blue-100 text-blue-700' :
status === 'PENDING' ? 'bg-gray-100 text-gray-700' :
status ? 'bg-rose-100 text-rose-700' : 'bg-gray-100 text-gray-700'
return (
<span className={`inline-block rounded-full px-2.5 py-1 text-xs font-medium ${color}`}>
{status || '—'}
</span>
)
}