package p000X;

import android.net.Uri;

/* renamed from: X.68f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1295468f {
    public final InterfaceC163117jv A00;

    public C1295468f(InterfaceC163117jv interfaceC163117jv) {
        C24750yX.A0G(interfaceC163117jv, 1);
        this.A00 = interfaceC163117jv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BTS A00(InterfaceC165077nI interfaceC165077nI, InterfaceC164397m6 interfaceC164397m6, int i) {
        C6DJ c6dj = (C6DJ) this.A00.AWM(interfaceC165077nI, i);
        if (c6dj != 0 && C18N.A04((ECS) c6dj) != 0) {
            String strB5W = interfaceC164397m6.B5W(c6dj, 0);
            if (strB5W != null) {
                try {
                    Uri uriA04 = C0C4.A04(strB5W);
                    if (uriA04 != null) {
                        String strB0Q = interfaceC164397m6.B0Q(c6dj, 0);
                        for (EnumC118355hZ enumC118355hZ : EnumC118355hZ.values()) {
                            if (C24750yX.areEqual(enumC118355hZ.value, strB0Q)) {
                                return new BTS(uriA04, enumC118355hZ);
                            }
                        }
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
        }
        return null;
    }
}
