package com.facebook.katana.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@AutoGenJsonDeserializer
@JsonDeserialize(using = UserServerSettingDeserializer.class)
/* loaded from: classes7.dex */
public class UserServerSetting {

    @JsonProperty("project")
    public final String mProjectName = null;

    @JsonProperty("setting")
    public final String mSettingName = null;

    @JsonProperty("value")
    public final String mValue = null;
}
