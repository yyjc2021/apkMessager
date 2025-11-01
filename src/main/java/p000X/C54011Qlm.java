package p000X;

import android.net.Uri;
import com.facebook.exoplayer.formatevaluator.configuration.AbrContextAwareConfiguration;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qlm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54011Qlm {
    public HeroPlayerSetting A00;
    public C6NL A01;

    public static int A00(C6NL c6nl, AbstractC54000QlN abstractC54000QlN, long j) {
        InterfaceC56096Rvl interfaceC56096RvlA03;
        if (abstractC54000QlN == null || (interfaceC56096RvlA03 = abstractC54000QlN.A03()) == null) {
            return 0;
        }
        long jA02 = c6nl.A02(0);
        long jAow = interfaceC56096RvlA03.Aow();
        long jMax = Math.max(0L, AbstractC50864Ofz.A0M(jAow, interfaceC56096RvlA03.BCc(jA02)));
        int iBCe = (int) interfaceC56096RvlA03.BCe(Math.max(interfaceC56096RvlA03.BJk(jAow), (interfaceC56096RvlA03.BJk(jMax) + interfaceC56096RvlA03.Akt(jMax, jA02)) - j), jA02);
        AbstractC103564sq.A02("Exo2DashManifestWrapper", "prefetch: lastSegNum:%d first:%d prefetchStart:%d edgeLatencyMs:%d", Long.valueOf(jMax), Long.valueOf(jAow), Integer.valueOf(iBCe), Long.valueOf(AbstractC93734aB.A07(j)));
        return iBCe;
    }

    public static QKT A01(C116065d4 c116065d4, C54011Qlm c54011Qlm, String str, List list) {
        C57219Sj4 c57219Sj4A00 = null;
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() == 1) {
            arrayListA0t.add(EnumC52239Phj.A0Y);
        } else if (c116065d4 != null) {
            C132756Mc[] c132756McArrA01 = AbstractC157577aG.A01(list);
            C6NL c6nl = c54011Qlm.A01;
            if (c6nl != null) {
                c57219Sj4A00 = AbstractC57460Snq.A00(c6nl.A08(), c6nl.A05(), c6nl.A07(), c6nl.A06(), c6nl.A03(), c6nl.A04(), c6nl.A09(), c6nl.A0A());
            }
            if (c132756McArrA01.length == 0) {
                return null;
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            boolean zA02 = C6PJ.A02(c132756McArrA01[0]);
            int iA05 = zA02 ? 0 : c116065d4.A08.A05(null, null, null, c132756McArrA01, c116065d4.A0H.A02);
            Arrays.sort(c132756McArrA01, new C160017em());
            int iA06 = c116065d4.A08.A06(c132756McArrA01);
            C116075d5 c116075d5 = new C116075d5();
            AbrContextAwareConfiguration abrContextAwareConfiguration = c116065d4.A0F;
            C116105d8 c116105d8 = new C116105d8(c116065d4.A05, null, abrContextAwareConfiguration, c116075d5, c116065d4.A06.A04);
            EnumC115515by enumC115515by = EnumC115515by.A06;
            int iA00 = C116065d4.A00(c116065d4, zA02);
            C157217Yx c157217Yx = new C157217Yx();
            c157217Yx.A01 = 0L;
            c157217Yx.A02 = 0L;
            c157217Yx.A03 = 0L;
            c157217Yx.A04 = enumC115515by;
            c157217Yx.A00 = iA00;
            C7Pm c7PmASE = c116105d8.ASE(null, c157217Yx, c57219Sj4A00, c132756McArrA01, iA05, iA06);
            C132756Mc c132756Mc = c7PmASE.A01;
            if (zA02) {
                c116065d4.A0K = c132756Mc;
            } else {
                c116065d4.A0L = c132756Mc;
            }
            long j = c7PmASE.A00;
            arrayListA0t2.add(EnumC52239Phj.A0c);
            C115995cu c115995cu = c116065d4.A09;
            if (c115995cu != null && !abrContextAwareConfiguration.abrSetting.shouldDeprecateLiveInitialABR) {
                c115995cu.A01.D3J(str, c132756Mc.A0Y);
            }
            return new QKT(c132756Mc, arrayListA0t2, 50, j, j);
        }
        return new QKT(AbstractC54000QlN.A00(list, 0), arrayListA0t, -1, 0L, 0L);
    }

    public static AbstractC54000QlN A02(C132756Mc c132756Mc, List list) {
        if (c132756Mc == null || list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC54000QlN abstractC54000QlNA0b = AbstractC50863Ofy.A0b(it);
            String str = abstractC54000QlNA0b.A03.A0Y;
            if (str != null && str.equals(c132756Mc.A0Y)) {
                return abstractC54000QlNA0b;
            }
        }
        return null;
    }

    public static void A03(C115915ck c115915ck, EnumC132956Mw enumC132956Mw, C54011Qlm c54011Qlm, AbstractC54000QlN abstractC54000QlN, String str, List list, int i) {
        InterfaceC56096Rvl interfaceC56096RvlA03;
        Uri uriA00;
        if (abstractC54000QlN == null || (interfaceC56096RvlA03 = abstractC54000QlN.A03()) == null || i < 0) {
            return;
        }
        long j = i;
        long jAow = interfaceC56096RvlA03.Aow();
        if (j < jAow || j > AbstractC50864Ofz.A0M(jAow, interfaceC56096RvlA03.BCc(0L))) {
            return;
        }
        String strA08 = abstractC54000QlN.A08();
        C53607QRo c53607QRoBCg = interfaceC56096RvlA03.BCg(j);
        if (c53607QRoBCg == null || (uriA00 = c53607QRoBCg.A00(strA08)) == null || c115915ck.A01(uriA00, str) != null) {
            return;
        }
        AbstractC103564sq.A02("Exo2DashManifestWrapper", "Enqueue dash live init segment uri: %s", uriA00);
        int iA00 = abstractC54000QlN instanceof PM9 ? ((PM9) abstractC54000QlN).A00.A00(j) : -1;
        String strA05 = abstractC54000QlN.A05();
        int iBJk = (int) (interfaceC56096RvlA03.BJk(j) / 1000);
        int iAkt = (int) (interfaceC56096RvlA03.Akt(j, c54011Qlm.A01.A02(0)) / 1000);
        C132756Mc c132756Mc = abstractC54000QlN.A03;
        C24750yX.A0G(c132756Mc, 7);
        C52689Prh c52689Prh = new C52689Prh();
        c52689Prh.A03 = uriA00;
        c52689Prh.A06 = strA05;
        c52689Prh.A05 = enumC132956Mw;
        c52689Prh.A07 = false;
        c52689Prh.A02 = iBJk;
        c52689Prh.A01 = iAkt;
        c52689Prh.A04 = c132756Mc;
        c52689Prh.A00 = iA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c52689Prh);
    }

    public static void A04(C115915ck c115915ck, EnumC132956Mw enumC132956Mw, AbstractC54000QlN abstractC54000QlN, String str, List list) {
        C53607QRo c53607QRo;
        if (abstractC54000QlN == null || (c53607QRo = abstractC54000QlN.A04) == null) {
            return;
        }
        Uri uriA00 = c53607QRo.A00(abstractC54000QlN.A08());
        if (c115915ck.A01(uriA00, str) == null) {
            AbstractC103564sq.A02("Exo2DashManifestWrapper", "Enqueue dash live init segment uri: %s", uriA00);
            String strA05 = abstractC54000QlN.A05();
            C132756Mc c132756Mc = abstractC54000QlN.A03;
            C18O.A1P(uriA00, 1, c132756Mc);
            C52689Prh c52689Prh = new C52689Prh();
            c52689Prh.A03 = uriA00;
            c52689Prh.A06 = strA05;
            c52689Prh.A05 = enumC132956Mw;
            c52689Prh.A07 = true;
            c52689Prh.A02 = 0;
            c52689Prh.A01 = 0;
            c52689Prh.A04 = c132756Mc;
            c52689Prh.A00 = -1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c52689Prh);
        }
    }
}
