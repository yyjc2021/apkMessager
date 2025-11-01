package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1293267j implements C67T {
    public static final C1293267j A00 = new C1293267j();

    @Override // p000X.C67T
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBAD = interfaceC165077nI.BAD(i);
        if (numBAD == null || numBAD.intValue() != 1) {
            return null;
        }
        int iBA5 = interfaceC165077nI.BA5(i);
        String strBA4 = interfaceC165077nI.BA4(i);
        if (strBA4 != null) {
            return C6DQ.A00(strBA4, iBA5);
        }
        return null;
    }
}
