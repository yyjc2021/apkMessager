package com.facebook.katana.model;

import com.facebook.auth.credentials.SessionCookie;
import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebook.common.json.AutoGenJsonSerializer;
import com.facebook.ipc.model.FacebookUser;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p000X.C0NH;
import p000X.C39121mv;
import p000X.M3B;
import redex.C$StoreFenceHelper;

@AutoGenJsonSerializer
@JsonDeserialize(using = FacebookSessionInfoDeserializer.class)
@Deprecated
@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public class FacebookSessionInfo {
    public C0NH A00;

    @JsonProperty("filter")
    public String mFilterKey;

    @JsonProperty("profile")
    public FacebookUser mMyself;

    @JsonProperty("username")
    public String username = null;

    @JsonProperty("session_key")
    public String sessionKey = null;

    @JsonProperty("secret")
    public String sessionSecret = null;

    @JsonProperty("access_token")
    public String oAuthToken = null;

    @JsonProperty("machine_id")
    public String machineID = null;

    @JsonProperty("error_data")
    public String errorData = null;

    @JsonProperty("uid")
    public long userId = -1;
    public List A01 = null;

    @JsonProperty("analytics_claim")
    public String analyticsClaim = null;

    @JsonProperty("active_uid")
    public String activeUserId = null;

    public FacebookSessionInfo() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @JsonProperty("session_cookies")
    public List<SessionCookie> getSessionCookies() {
        List list = this.A01;
        if (list != null) {
            return Collections.unmodifiableList(list);
        }
        return null;
    }

    @JsonProperty("session_cookies")
    public void setSessionCookies(C39121mv c39121mv) {
        if (c39121mv == null) {
            this.A01 = null;
            return;
        }
        try {
            this.A01 = (List) C39121mv.A00(c39121mv.A02, c39121mv).A1F(new M3B(this));
        } catch (IOException unused) {
            this.A01 = null;
        }
    }
}
