package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.853, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass853 implements InterfaceC22077AfD {
    @Override // p000X.InterfaceC22077AfD
    public C1GB AJO(FbUserSession fbUserSession, C41681s6 c41681s6, C29X c29x, C82W c82w, String str, String str2, String str3, String str4, Function1 function1, C08Q c08q, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c82w, 3);
        C85M c85m = new C85M(c41681s6, new C85L());
        C85L c85l = c85m.A01;
        c85l.A01 = fbUserSession;
        BitSet bitSet = c85m.A02;
        bitSet.set(0);
        c85m.A2L(str2);
        c85l.A02 = c82w;
        bitSet.set(1);
        c85l.A00 = i;
        AbstractC49322Fi.A00(c85m, c29x);
        c85l.A05 = function1;
        c85l.A04 = str3;
        c85l.A06 = c08q;
        c85l.A03 = str4;
        AbstractC88894Cm.A05(bitSet, c85m.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c85m.A0D();
        }
        return c85l;
    }
}
