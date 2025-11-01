package p000X;

import java.util.Map;

/* renamed from: X.MHb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public enum EnumC46593MHb {
    GRANTED("granted"),
    DENIED("denied"),
    ALWAYS("always"),
    WHILE_IN_USE("while_in_use"),
    NOT_IMPLEMENTED("not_implemented"),
    STATUS_ERROR("status_error"),
    NEVER_ASK_AGAIN("never_ask_again"),
    /* JADX INFO: Fake field, exist only in values array */
    REQUESTED("requested");

    public static final Map A00 = AnonymousClass001.A0w();
    public final String name;

    static {
        for (EnumC46593MHb enumC46593MHb : values()) {
            A00.put(enumC46593MHb.name, enumC46593MHb);
        }
    }

    EnumC46593MHb(String str) {
        this.name = str;
    }
}
