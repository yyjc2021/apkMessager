package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8V5 */
/* loaded from: classes5.dex */
public final class C8V5 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C0K4 A02;

    public C8V5(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = fbUserSession;
        this.A01 = C273318u.A01(context, 67133);
        this.A02 = AnonymousClass016.A01(new C186688qS(47, context, this));
    }

    public final boolean A00() {
        InterfaceC90164Io interfaceC90164IoA0f;
        long j;
        EnumC183418kA enumC183418kAA00 = ((C183408k9) this.A02.getValue()).A00();
        if (enumC183418kAA00 == null) {
            return false;
        }
        int iOrdinal = enumC183418kAA00.ordinal();
        if (iOrdinal == 0) {
            C461821h c461821h = (C461821h) C273418w.A0D(this.A01);
            return C18N.A1X(C461821h.A00(c461821h), 36317461771661844L) && !C18N.A1X(C461821h.A00(c461821h), 36320876270339002L);
        }
        if (iOrdinal == 1) {
            interfaceC90164IoA0f = AbstractC165637oT.A0f(this.A01);
            j = 36317461772382743L;
        } else {
            if (iOrdinal != 2) {
                throw C18N.A16();
            }
            interfaceC90164IoA0f = AbstractC165637oT.A0f(this.A01);
            j = 36317461772251670L;
        }
        return C18N.A1X(interfaceC90164IoA0f, j);
    }
}
