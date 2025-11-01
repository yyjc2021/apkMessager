package p000X;

/* renamed from: X.5Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC112775Qf {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    DEFAULT("DEFAULT"),
    THREADS_ICON("THREADS_ICON"),
    FACEBOOK_ICON("FACEBOOK_ICON"),
    EXTERNAL_LINK_ICON("EXTERNAL_LINK_ICON"),
    MESSENGER_ICON("MESSENGER_ICON"),
    INSTAGRAM_ICON("INSTAGRAM_ICON"),
    OCULUS_ICON("OCULUS_ICON"),
    META_AI_ICON("META_AI_ICON"),
    META_HORIZON_ICON("META_HORIZON_ICON");

    public final String serverValue;

    EnumC112775Qf(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
