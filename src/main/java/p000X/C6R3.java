package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6R3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6R3 implements C68G {
    public static final C6R3 A00 = new C6R3();
    public static final InterfaceC21907AcR A01 = C5WI.A00;
    public static final Integer A02 = 80;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String strAxe;
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(interfaceC161537hH, 4);
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        InterfaceC113135Si interfaceC113135SiB8s = interfaceC163177k1.B8s();
        if (interfaceC113135SiB8s != null && interfaceC113135SiB8s.BOq() != null) {
            return C1295268d.A00(interfaceC165077nI, interfaceC163177k1, c6d4, i);
        }
        String strAxf = interfaceC165077nI.Axf(i);
        if (strAxf != null && strAxf.length() != 0 && (strAxe = interfaceC165077nI.Axe(i)) != null && strAxe.length() != 0) {
            int i2 = 0;
            List listA0w = C18O.A0w(strAxf, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            List listA0w2 = C18O.A0w(strAxe, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            if (listA0w.size() == listA0w2.size()) {
                String strBIV = interfaceC165077nI.BIV(i);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                boolean z = interfaceC165077nI.Akz(i) > 0;
                int size = listA0w.size();
                while (true) {
                    if (i2 < size) {
                        Integer numA0e = AbstractC18180ln.A0e(C18N.A0w(listA0w, i2));
                        Integer numA0e2 = AbstractC18180ln.A0e(C18N.A0w(listA0w2, i2));
                        if (numA0e == null || numA0e2 == null || numA0e.intValue() < 0 || numA0e2.intValue() < 0) {
                            break;
                        }
                        C209269xF c209269xF = (C209269xF) AbstractC21411ALr.A00.invoke(C18N.A17(c6d4.A0G, c6d4.A0H));
                        String strA00 = c209269xF.A00(strBIV, numA0e.intValue(), numA0e2.intValue());
                        if (strA00 == null) {
                            strA00 = "";
                        }
                        C7JL c7jl = new C7JL(numA0e.intValue(), numA0e2.intValue(), strA00);
                        FbUserSession fbUserSessionA02 = C1BN.A02();
                        if (!z || c209269xF.A01(fbUserSessionA02, c7jl, strBIV)) {
                            arrayListA0t.add(c7jl);
                        }
                        i2++;
                    } else if (!arrayListA0t.isEmpty()) {
                        return new C186288pk(arrayListA0t, 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return A02;
    }
}
