package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.67Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C67Y implements C67T {
    public static final C67Y A00 = new C67Y();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    @Override // p000X.C67T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) {
        boolean z;
        Integer numAzt;
        C24750yX.A0G(interfaceC165077nI, 1);
        if (!C6DK.A02(interfaceC165077nI, i)) {
            return null;
        }
        if ((interfaceC165077nI.Azt(i) == null || ((numAzt = interfaceC165077nI.Azt(i)) != null && numAzt.intValue() == 0)) && interfaceC165077nI.AzH(i) <= 0) {
            int iAzI = interfaceC165077nI.AzI(i);
            z = (iAzI & 1) == 1 && (iAzI & 3) != 3;
        }
        return C6DM.A00.A00(c6dj, C6DN.A00, z);
    }
}
