create table if not exists field_mapping_event_upload(
field_mapping_event_import_id Integer not null,
ds_name varchar(255) null,
file_name varchar(255) null,
field_mapping_event_imported_by varchar(255) null,
remarks varchar(255) null,
next_action varchar(255) null,
approval_required char null,
auto_appproval varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint field_mapping_event_upload_pk primary key(field_mapping_event_import_id));