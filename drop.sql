
    set client_min_messages = WARNING;

    alter table if exists detaglio_carello 
       drop constraint if exists FK2jk8w0k7b6geha85h7qhv3if8;

    drop table if exists carello cascade;

    drop table if exists detaglio_carello cascade;

    drop table if exists messaggi_sistema cascade;
