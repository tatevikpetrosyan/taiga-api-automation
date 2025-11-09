package io.taiga.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserStory {

    public Object due_date;
    public String due_date_reason;
    public String due_date_status;
    public int total_comments;
    public ArrayList<Object> tags;
    public ArrayList<Object> attachments;
    public Integer status;
    public StatusExtraInfo status_extra_info;
    public Object assigned_to;
    public Object assigned_to_extra_info;
    public int owner;
    public OwnerExtraInfo owner_extra_info;
    public boolean is_watcher;
    public int total_watchers;
    public boolean is_voter;
    public int total_voters;
    public int project;
    public ProjectExtraInfo project_extra_info;
    public int id;
    public int ref;
    public Object milestone;
    public Object milestone_slug;
    public Object milestone_name;
    public boolean is_closed;
    public long backlog_order;
    public long sprint_order;
    public long kanban_order;
    public Date created_date;
    public Date modified_date;
    public Object finish_date;
    public String subject;
    public boolean client_requirement;
    public boolean team_requirement;
    public Object generated_from_issue;
    public Object generated_from_task;
    public Object from_task_ref;
    public Object external_reference;
    public Object tribe_gig;
    public int version;
    public ArrayList<Object> watchers;
    public boolean is_blocked;
    public String blocked_note;
    public Object total_points;
    public String comment;
    public Object origin_issue;
    public Object origin_task;
    public Object epics;
    public Object epic_order;
    public ArrayList<Object> tasks;
    public int total_attachments;
    public Object swimlane;
    public ArrayList<Object> assigned_users;
    public String blocked_note_html;
    public String description;
    public String description_html;

}
