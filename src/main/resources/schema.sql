alter table p_delivery_rotations
    alter column hub_id set default '00000000-0000-0000-0000-000000000000';

update p_delivery_rotations
set hub_id = '00000000-0000-0000-0000-000000000000'
where hub_id is null;

alter table p_delivery_rotations
    alter column hub_id set not null;
