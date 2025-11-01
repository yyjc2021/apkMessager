package com.facebook.p104rp.platform.metaai.rsys.voicestate;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93764aE;
import p000X.C0JW;
import p000X.C24750yX;

/* loaded from: classes6.dex */
public final class Trigger extends C0JW {

    @SerializedName("event")
    public final String event;

    public Trigger(String str) {
        this.event = str;
    }

    public static /* synthetic */ Trigger copy$default(Trigger trigger, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = trigger.event;
        }
        return new Trigger(str);
    }

    public final String component1() {
        return this.event;
    }

    public final Trigger copy(String str) {
        return new Trigger(str);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof Trigger) && C24750yX.areEqual(this.event, ((Trigger) obj).event));
    }

    public final String getEvent() {
        return this.event;
    }

    public int hashCode() {
        String str = this.event;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("Trigger(event=", this.event);
    }

    public /* synthetic */ Trigger(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    public Trigger() {
        this(null);
    }
}
