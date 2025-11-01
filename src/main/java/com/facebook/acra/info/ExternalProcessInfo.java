package com.facebook.acra.info;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class ExternalProcessInfo {
    public final LinkedHashMap acraFields = new LinkedHashMap();
    public String message;
    public Integer pid;

    public final String getAcraField(String str) {
        C24750yX.A0G(str, 0);
        return (String) this.acraFields.get(str);
    }

    public final Map getAcraFields() {
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.acraFields);
        C24750yX.A0C(mapUnmodifiableMap);
        return mapUnmodifiableMap;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getPid() {
        return this.pid;
    }

    public final void setAcraField(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.acraFields.put(str, str2);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setPid(Integer num) {
        this.pid = num;
    }
}
