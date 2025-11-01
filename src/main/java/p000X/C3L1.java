package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.3L1 */
/* loaded from: classes2.dex */
public final class C3L1 {
    public AnonymousClass399 A00;
    public String A01;
    public String A02;

    public static final void A00(EnumC26010CNk enumC26010CNk, AnonymousClass399 anonymousClass399, CNZ cnz, FbUserSession fbUserSession, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "gaming_emoji_pong_pigeon_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(cnz, "event");
            c62112rgA0A.A5q(enumC26010CNk, TraceFieldType.ContentType);
            c62112rgA0A.A5q(anonymousClass399, "entry_point");
            c62112rgA0A.A7f("session_id", str2);
            if (C18N.A1X(C1CO.A08(), 36320429595378011L)) {
                c62112rgA0A.A7f("message_id", str);
            }
            c62112rgA0A.Beo();
        }
    }
}
