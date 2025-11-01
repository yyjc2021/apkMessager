package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1293067h implements C67T {
    public static final C1293067h A00 = new C1293067h();

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        C1520979q c1520979q = null;
        if (C6DK.A02(interfaceC165077nI, i)) {
            String strAzS = interfaceC165077nI.AzS(i);
            C24750yX.A0C(strAzS);
            if (strAzS.startsWith("typing_indicator:")) {
                c1520979q = new C1520979q();
                c1520979q.A02 = interfaceC165077nI.BJp(i) > System.currentTimeMillis();
            }
        }
        return c1520979q;
    }
}
