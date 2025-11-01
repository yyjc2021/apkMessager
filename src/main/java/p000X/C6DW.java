package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.6DW */
/* loaded from: classes4.dex */
public final class C6DW {
    public final C273418w A00;
    public final C273418w A01;
    public final C1Ae A02;

    public C6DW(C1Ae c1Ae) {
        this.A02 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A01 = C273318u.A03(interfaceC76673fl, 65552);
        this.A00 = C273318u.A03(interfaceC76673fl, 67097);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, AbstractC187598s8 abstractC187598s8, int i, int i2) {
        boolean z;
        boolean z2;
        Integer numA09;
        int iIntValue;
        String string;
        String strValueOf = String.valueOf(interfaceC165077nI.BCz(i));
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        int iA01 = C6D5.A01(interfaceC21890AcA, strValueOf);
        int iA00 = -1;
        if (iA01 == -1) {
            c0m4.get();
            iA00 = C6D5.A00(interfaceC161537hH, strValueOf);
        }
        String strB31 = interfaceC165077nI.B31(i);
        Long lAwl = interfaceC165077nI.Awl(i);
        C2ZY c2zyA01 = C6DK.A01(Integer.valueOf(interfaceC165077nI.BCy(i)));
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) this.A01.A00.get());
        C24750yX.A0G(c2zyA01, 0);
        abstractC187598s8.A04 = c2zyA01;
        String strAzS = interfaceC165077nI.AzS(i);
        C24750yX.A0C(strAzS);
        abstractC187598s8.A08 = strAzS;
        if (lAwl != null && (string = lAwl.toString()) != null) {
            strB31 = string;
        }
        abstractC187598s8.A0A = strB31;
        C6D5 c6d5 = (C6D5) c0m4.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        C02M.A05("ParticipantAdapterUtil.getParticipantOrSender", -767784028);
        try {
            C5W0 c5w0A07 = iA01 != -1 ? c6d5.A07(interfaceC21890AcA, iA01, i2) : C6D5.A03(interfaceC161537hH, c6d5, iA00, i2);
            C02M.A00(1860726923);
            abstractC187598s8.A02(c5w0A07);
            if (i2 != 152 || (numA09 = ((C6D5) c0m4.get()).A09(interfaceC21890AcA, i2)) == null || (iIntValue = numA09.intValue()) < 0 || !Capabilities.A01.A03(new long[]{((ECS) interfaceC21890AcA).mResultSet.getLong(iIntValue, 23)}).A00(EnumC182658ij.A03.value)) {
                z = ((C6D5) c0m4.get()).A0B(interfaceC161537hH, interfaceC21890AcA, iA01, iA00, i2);
            }
            abstractC187598s8.A0G = z;
            abstractC187598s8.A02 = interfaceC165077nI.BJp(i);
            long jBJp = interfaceC165077nI.BJp(i);
            Long lValueOf = Long.valueOf(jBJp);
            if (7 != i2) {
                z2 = 8 == i2;
            }
            if (!z2 || lValueOf == null) {
                jBJp = interfaceC165077nI.B7R(i);
            }
            abstractC187598s8.A01 = jBJp;
            abstractC187598s8.A07 = z2 ? null : interfaceC165077nI.BCS(i);
            abstractC187598s8.A06 = interfaceC165077nI.Awn(i);
        } catch (Throwable th) {
            C02M.A00(-196334287);
            throw th;
        }
    }
}
