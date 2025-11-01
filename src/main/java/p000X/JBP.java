package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JBP {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.IFg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.KFX] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [X.IFm] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9, types: [X.IFl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final IFp A00(HTZ htz, long j) {
        int i;
        ?? c38295IFg;
        long jA02;
        long jA00;
        int i2;
        long jA01;
        int i3;
        if (htz.A05 != 16593) {
            throw AnonymousClass001.A0L("Unknown canvas path.");
        }
        String strA0E = htz.A0E();
        String strA04 = strA0E != null ? C24750yX.A04(strA0E) : null;
        if (!C24750yX.areEqual(strA04, "nonzero")) {
            i = C24750yX.areEqual(strA04, "evenodd") ? 1 : 0;
        }
        List listA0J = htz.A0J();
        C24750yX.A0C(listA0J);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J);
        Iterator it = listA0J.iterator();
        while (it.hasNext()) {
            HTZ htzA0s = AbstractC22358AkJ.A0s(it);
            int i4 = htzA0s.A05;
            if (i4 == 16631) {
                jA01 = AbstractC41820JoD.A01(htzA0s, j);
                i3 = 1;
            } else if (i4 == 16630) {
                jA01 = AbstractC41820JoD.A01(htzA0s, j);
                i3 = 0;
            } else {
                if (i4 == 16632) {
                    String strA0E2 = htzA0s.A0E();
                    float fA00 = AbstractC36440HSv.A00(j);
                    float fA002 = JBT.A00(strA0E2, 0.0f, fA00);
                    String strA0G = htzA0s.A0G();
                    float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                    jA02 = AbstractC41820JoD.A02(strA0G, fIntBitsToFloat, fA002);
                    jA00 = AbstractC41820JoD.A02(htzA0s.A0F(), fIntBitsToFloat, JBT.A00(htzA0s.A0H(), 0.0f, fA00));
                    i2 = 1;
                } else {
                    if (i4 == 16629) {
                        String strA0E3 = htzA0s.A0E();
                        float fA003 = AbstractC36440HSv.A00(j);
                        float fA004 = JBT.A00(strA0E3, 0.0f, fA003);
                        String strA0G2 = htzA0s.A0G();
                        float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                        long jA022 = AbstractC41820JoD.A02(strA0G2, fIntBitsToFloat2, fA004);
                        long jA023 = AbstractC41820JoD.A02(htzA0s.A0F(), fIntBitsToFloat2, JBT.A00(htzA0s.A0H(), 0.0f, fA003));
                        long jA024 = AbstractC41820JoD.A02(htzA0s.getString(42), fIntBitsToFloat2, JBT.A00(htzA0s.A0I(), 0.0f, fA003));
                        IFi iFi = new IFi();
                        iFi.A00 = jA022;
                        iFi.A01 = jA023;
                        iFi.A02 = jA024;
                        c38295IFg = iFi;
                    } else if (i4 == 16628) {
                        long jA012 = AbstractC41820JoD.A01(htzA0s, j);
                        float fA005 = JBT.A00(htzA0s.A0I(), 0.0f, 0.0f);
                        float fAp7 = htzA0s.Ap7(42, 0.0f);
                        float fAp72 = htzA0s.Ap7(40, 0.0f);
                        boolean z = htzA0s.getBoolean(38, true);
                        IFk iFk = new IFk();
                        iFk.A03 = jA012;
                        iFk.A01 = fA005;
                        iFk.A02 = fAp7;
                        iFk.A00 = fAp72;
                        iFk.A04 = z;
                        c38295IFg = iFk;
                    } else if (i4 == 16603) {
                        String strA0F = htzA0s.A0F();
                        float fA006 = AbstractC36440HSv.A00(j);
                        float fA007 = JBT.A00(strA0F, 0.0f, fA006);
                        String strA0I = htzA0s.A0I();
                        float fIntBitsToFloat3 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                        long jA025 = AbstractC41820JoD.A02(strA0I, fIntBitsToFloat3, fA007);
                        long jA002 = JF1.A00(JBT.A00(htzA0s.A0H(), 0.0f, fA006), JBT.A00(htzA0s.A0G(), 0.0f, fIntBitsToFloat3));
                        float fA008 = JBT.A00(htzA0s.A0E(), 0.0f, 0.0f);
                        C38297IFj c38297IFj = new C38297IFj();
                        c38297IFj.A02 = jA025;
                        c38297IFj.A01 = jA002;
                        c38297IFj.A00 = fA008;
                        c38295IFg = c38297IFj;
                    } else if (i4 == 16608) {
                        String strA0H = htzA0s.A0H();
                        float fA009 = AbstractC36440HSv.A00(j);
                        float fA0010 = JBT.A00(strA0H, 0.0f, fA009);
                        String strA0F2 = htzA0s.A0F();
                        float fIntBitsToFloat4 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                        jA02 = AbstractC41820JoD.A02(strA0F2, fIntBitsToFloat4, fA0010);
                        jA00 = JF1.A00(JBT.A00(htzA0s.A0G(), 0.0f, fA009), JBT.A00(htzA0s.A0E(), 0.0f, fIntBitsToFloat4));
                        i2 = 0;
                    } else if (i4 == 16596) {
                        long jA013 = AbstractC41820JoD.A01(htzA0s, j);
                        float fA0011 = JBT.A00(htzA0s.A0H(), 0.0f, 0.0f);
                        C38296IFh c38296IFh = new C38296IFh();
                        c38296IFh.A01 = jA013;
                        c38296IFh.A00 = fA0011;
                        c38295IFg = c38296IFh;
                    } else {
                        if (i4 == 16600) {
                            c38295IFg = KFX.A00;
                        } else {
                            if (i4 != 16614) {
                                throw AnonymousClass001.A0L("Unknown canvas child path.");
                            }
                            HTZ htzA08 = htzA0s.A08();
                            if (htzA08 == null) {
                                throw AnonymousClass001.A0L("Path Add must specify the path which should be added");
                            }
                            HTZ htzB0l = htzA0s.B0l(36);
                            IFx iFxA00 = htzB0l != null ? JBS.A00(htzB0l, j) : IFx.A07;
                            IFp iFpA00 = A00(htzA08, j);
                            C24750yX.A0G(iFxA00, 2);
                            c38295IFg = new C38295IFg();
                            c38295IFg.A00 = iFpA00;
                            c38295IFg.A01 = iFxA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        arrayListA1R.add(c38295IFg);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c38295IFg);
                }
                c38295IFg = new IFm(jA02, jA00, i2);
                arrayListA1R.add(c38295IFg);
            }
            c38295IFg = new IFl(jA01, i3);
            arrayListA1R.add(c38295IFg);
        }
        IFp iFp = new IFp();
        iFp.A00 = i;
        iFp.A01 = arrayListA1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iFp;
    }
}
