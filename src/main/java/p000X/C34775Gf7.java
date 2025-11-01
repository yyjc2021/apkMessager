package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.Future;

/* renamed from: X.Gf7 */
/* loaded from: classes7.dex */
public final class C34775Gf7 implements InterfaceC162087iA {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        Future futureA0h;
        Object objA0k;
        if (!c51k.A01()) {
            return false;
        }
        FbUserSession fbUserSessionA00 = c51k.A00();
        String strA1b = "MessagingBlendedSearchScoreSyncWorker";
        try {
            C35981gx c35981gx = (C35981gx) this.A01.get();
            C1F6 c1f6A17 = ECF.A17();
            c1f6A17.A08(EnumC36231hP.A08);
            c1f6A17.A08(EnumC36231hP.A0A);
            c1f6A17.A08(EnumC36231hP.A0P);
            ImmutableList immutableListA02 = c35981gx.A02(fbUserSessionA00, c1f6A17.build());
            C0M4 c0m4 = this.A00;
            InterfaceC76673fl interfaceC76673fl = ((C34649Gd1) c0m4.get()).A02;
            AbstractC272018e.A09(interfaceC76673fl, 67644);
            if (C59562n5.A03.contains(EnumC59572n6.A03)) {
                C1ER c1erA00 = C1EO.A00(C18N.A0G(), fbUserSessionA00, C34649Gd1.A04, (BlueServiceOperationFactory) AbstractC272018e.A09(interfaceC76673fl, 65947), C18M.A00(560), 1798231088);
                c1erA00.A0A = true;
                C1ER.A00(c1erA00, true);
            }
            C34649Gd1 c34649Gd1 = (C34649Gd1) c0m4.get();
            C1F6 c1f6A172 = ECF.A17();
            c1f6A172.A08(EnumC32503FMv.A06);
            c1f6A172.A08(EnumC32503FMv.A09);
            c1f6A172.A08(EnumC32503FMv.A0D);
            ImmutableSet immutableSetBuild = c1f6A172.build();
            if (immutableListA02 == null) {
                futureA0h = AbstractC76803hP.A0E(true);
            } else {
                try {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it = immutableListA02.iterator();
                    while (it.hasNext()) {
                        C4GG it2 = ((C3IA) it.next()).A02.iterator();
                        while (it2.hasNext()) {
                            builder.add(it2.next());
                        }
                    }
                    ImmutableList immutableListBuild = builder.build();
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C4GG it3 = immutableSetBuild.iterator();
                    while (it3.hasNext()) {
                        EnumC32503FMv enumC32503FMv = (EnumC32503FMv) it3.next();
                        ImmutableSet immutableSetA06 = AbstractC88604Ay.A01(immutableListBuild).A04(new EEX(enumC32503FMv, 3)).A03(new H75(3)).A06();
                        if (immutableSetA06.isEmpty()) {
                            C24750yX.A0G(enumC32503FMv, 0);
                            String str = enumC32503FMv.loggingName;
                            C24750yX.A0G(str, 1);
                            objA0k = new C1FJ(new GBb(null, null, null, str, -1, -1, -1, -1, 0, -1, -1, -1, -1, -1, -1));
                        } else {
                            C32786Fbm c32786Fbm = (C32786Fbm) c34649Gd1.A01.get();
                            C24750yX.A0I(fbUserSessionA00, enumC32503FMv);
                            immutableSetA06.size();
                            objA0k = ECG.A0k(ECH.A0p(c32786Fbm.A01), new HGL(3, immutableSetA06, enumC32503FMv, c32786Fbm, fbUserSessionA00));
                        }
                        builder2.add(objA0k);
                    }
                    C2XC c2xcA01 = C1E6.A01(builder2.build());
                    C4LW c4lw = c34649Gd1.A03;
                    C1E5 c1e5 = C1E5.A01;
                    C1E6.A0E(c4lw, c2xcA01, c1e5);
                    C1E6.A0E(new C30616EWi(fbUserSessionA00, c34649Gd1, 8), c2xcA01, c1e5);
                    futureA0h = C2AA.A02(C34649Gd1.A05, c2xcA01, c1e5);
                } catch (Exception e) {
                    C34310GHo.A00(null, (C34310GHo) c34649Gd1.A00.get(), null, null, null, null, "all", e);
                    futureA0h = AbstractC165617oR.A0h(e);
                }
            }
            strA1b = ECI.A1b(futureA0h);
            return strA1b != 0;
        } catch (Exception e2) {
            C18960nH.A0J(strA1b, "Exception running", e2);
            return false;
        }
    }
}
