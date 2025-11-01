package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67X, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67X implements C67T {
    public final boolean A00;

    public C67X(boolean z) {
        this.A00 = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        String string;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (!C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        if (!this.A00) {
            return C6DL.A00(c6dj, (C123075qq) C272118f.A01(68528));
        }
        C134166Rq c134166Rq = (C134166Rq) C272118f.A01(69022);
        C24750yX.A0G(c134166Rq, 1);
        if (c6dj == 0) {
            return null;
        }
        ECS ecs = (ECS) c6dj;
        if (C18N.A04(ecs) == 0 || c6dj.AZp(0) != 15) {
            return null;
        }
        Integer num = C0RG.A01;
        String string2 = ecs.mResultSet.getString(0, 21);
        if (string2 == null) {
            string2 = "not available";
        }
        Uri uriA03 = c134166Rq.A03(c6dj, 0);
        String string3 = uriA03 != null ? uriA03.toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        Uri uriA04 = c134166Rq.A04(c6dj, 0);
        if (uriA04 == null || (string = uriA04.toString()) == null) {
            string = "";
        }
        String string4 = ecs.mResultSet.getString(0, 171);
        C24750yX.A0C(string4);
        return C6DL.A01(num, string4, string2, string3, string, AbstractC93744aC.A0o(ecs, 0));
    }

    public C67X() {
        this(false);
    }
}
