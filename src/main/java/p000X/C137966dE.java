package p000X;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137966dE extends C1H4 {
    public final FbUserSession A00;
    public final AbstractC90674Kz A01;
    public final C1H4 A02;
    public final C29X A03;
    public final MontageBucketInfo A04;
    public final ThreadViewColorScheme A05;
    public final InterfaceC22000Adx A06;
    public final C136626ap A07;
    public final C136506ad A08;
    public final C53062Yh A09;
    public final InterfaceC78183kB A0A;
    public final ThreadThemeInfo A0B;
    public final String A0C;
    public final boolean A0D;
    public final boolean A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;

    public C137966dE(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C1H4 c1h4, C29X c29x, MontageBucketInfo montageBucketInfo, ThreadViewColorScheme threadViewColorScheme, InterfaceC22000Adx interfaceC22000Adx, C136626ap c136626ap, C136506ad c136506ad, C53062Yh c53062Yh, InterfaceC78183kB interfaceC78183kB, ThreadThemeInfo threadThemeInfo, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadViewColorScheme, 4);
        C24750yX.A0G(interfaceC78183kB, 5);
        this.A00 = fbUserSession;
        this.A09 = c53062Yh;
        this.A05 = threadViewColorScheme;
        this.A0A = interfaceC78183kB;
        this.A0G = z;
        this.A0I = z2;
        this.A01 = abstractC90674Kz;
        this.A04 = montageBucketInfo;
        this.A0C = str;
        this.A02 = c1h4;
        this.A07 = c136626ap;
        this.A06 = interfaceC22000Adx;
        this.A08 = c136506ad;
        this.A0D = z3;
        this.A0B = threadThemeInfo;
        this.A0E = z4;
        this.A0F = z5;
        this.A0H = z6;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        String strA01;
        C138006dI c138006dI;
        int iCsG;
        C49302Fg c49302FgA2N;
        C137996dH c137996dH;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186688qS(44, c479229a, this));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C186688qS(43, c2jgA00, this));
        if (c2jgA00.A00() != null && (c137996dH = (C137996dH) c2jgA00.A00()) != null) {
            Object objA00 = c2jgA002.A00();
            C137986dG c137986dG = c137996dH.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137986dG.A01;
            c1ye.A05("messaging.threadview.titlebar.customtitle.TitleBarCustomTitleInterfaceSpec", "onAttached");
            try {
                if (C137986dG.A00(c137986dG)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.copresence.threadheader.copresencecustomtitle.CopresenceCustomTitleImplementation", "onAttached");
                    try {
                        try {
                            C24750yX.A0G(objA00, 0);
                            throw AnonymousClass001.A0R("threadViewSurface");
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        boolean z = this.A0I;
        String str = this.A0C;
        if (z) {
            EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0Z("subtitle-transition-key-", str));
            c51932RwA00.A03(C2IU.A00);
            c51932RwA00.A01(0.0f);
            c51932RwA00.A02(0.0f);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "custom-title-transition-key");
            c51932RwA002.A03(C2IU.A08);
            c123295rH = new C123295rH(c51932RwA00, c51932RwA002);
        } else {
            c123295rH = null;
        }
        C2S1.A00(c479229a, c123295rH);
        C273418w c273418wA00 = C273318u.A00(67372);
        C273418w c273418wA002 = C27791Ba.A00(AbstractC480329m.A00(c479229a), 65585);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Context contextA00 = AbstractC480329m.A00(c479229a);
        C53062Yh c53062Yh = this.A09;
        C125475vR c125475vR = (C125475vR) c273418wA002.A00.get();
        C136626ap c136626ap = this.A07;
        boolean z2 = c136626ap != null;
        StringBuilder sb = new StringBuilder();
        if (c53062Yh == null) {
            strA01 = "";
        } else {
            strA01 = c53062Yh.A03;
            if (strA01 == null) {
                strA01 = c125475vR.A01(c53062Yh.A02);
            }
        }
        AbstractC49542Gf.A08(strA01, sb, false);
        AbstractC49542Gf.A08(str, sb, true);
        if (z2) {
            AbstractC49542Gf.A08(contextA00.getString(2132034149), sb, true);
        }
        String string = sb.toString();
        C24750yX.A0C(string);
        C29X c29x = new C29X(null, new C61692qy(C0RG.A0N, string, 0));
        if (c136626ap != null) {
            c29x = new C29X(new C29X(c29x, new C61692qy(C0RG.A1G, new C186668qQ(34, c479229a, this), 2)), new C61692qy(C0RG.A01, "android.widget.Button", 0));
        }
        C0M4 c0m4 = c273418wA00.A00;
        c0m4.get();
        ThreadThemeInfo threadThemeInfo = this.A0B;
        MigColorScheme migColorScheme = this.A05.A0E;
        C24750yX.A0C(migColorScheme);
        int iA06 = AbstractC43351vP.A06(C84583wT.A00(migColorScheme, threadThemeInfo), 204);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(iA06));
        C29X c29x2 = new C29X(c29x, new C61692qy(C0RG.A15, stateListDrawable, 2));
        Integer num = C0RG.A0C;
        C29X c29xA00 = new C29X(c29x2, new C61692qy(num, false, 2)).A00(this.A03);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        FbUserSession fbUserSession = this.A00;
        InterfaceC78183kB interfaceC78183kB = this.A0A;
        boolean z3 = this.A0D;
        AbstractC90674Kz abstractC90674Kz = this.A01;
        boolean z4 = this.A0E;
        MontageBucketInfo montageBucketInfo = this.A04;
        InterfaceC22000Adx interfaceC22000Adx = this.A06;
        C136506ad c136506ad = this.A08;
        if (this.A0H) {
            c138006dI = null;
        } else {
            C79893nP c79893nPA00 = AbstractC79883nO.A00();
            c79893nPA00.A01(AnonymousClass277.END, EnumC45451zD.A04.A00());
            c138006dI = new C138006dI(fbUserSession, abstractC90674Kz, c79893nPA00.A00, montageBucketInfo, interfaceC22000Adx, c136506ad, migColorScheme, interfaceC78183kB, null, z3, z4);
        }
        c2h4.A00(c138006dI);
        C1H4 c1h4 = this.A02;
        Object obj = c0m4.get();
        C45441zC c45441zC = (C45441zC) ((C186278pj) c2jgA002.A00()).A00;
        boolean z5 = this.A0F;
        boolean z6 = this.A0G;
        if (c53062Yh != null) {
            C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
            C41681s6 c41681s62 = c2h4.A00;
            C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
            C41681s6 c41681s63 = c2h42.A00;
            C24750yX.A0G(fbUserSession, 0);
            C24750yX.A0G(obj, 4);
            if (threadThemeInfo == null || (iCsG = threadThemeInfo.A0Q) == 0) {
                iCsG = migColorScheme.CsG(C29V.A09);
            }
            C53142Yp c53142Yp = new C53142Yp(c41681s63, new C53132Yo());
            c53142Yp.A2Q(fbUserSession);
            c53142Yp.A2R(C29T.A0C);
            c53142Yp.A2P(iCsG);
            c53142Yp.A2S(c53062Yh);
            c53142Yp.A2C("custom-title-transition-key");
            EnumC51922Rv enumC51922Rv2 = EnumC51922Rv.GLOBAL;
            c53142Yp.A1n(enumC51922Rv2);
            c53142Yp.A01.A07 = z5;
            c2h42.A00(c53142Yp.A2N());
            if (z6) {
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s63, 0);
                c49312FhA05.A2S(c45761zk.A0B(EnumC34131dQ.A0x, EnumC45771zl.SIZE_32, migColorScheme.BMz()));
                c49312FhA05.A0a(24.0f);
                c49312FhA05.A0p(24.0f);
                c49302FgA2N = c49312FhA05.A2N();
            } else {
                c49302FgA2N = null;
            }
            c2h42.A00(c49302FgA2N);
            AnonymousClass271 anonymousClass271A0g = C2H5.A0g(c41681s62, c2h42, null, null, null, c28u, null, null, false);
            EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
            C29X c29x3 = new C29X(new C29X(new C29X(new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)), new C61672qw(num, 1.0f, 1)), new C120675mV(c45441zC, C0RG.A02)), new C61682qx(num, 0, Double.doubleToRawLongBits(48.0d)));
            C2H4 c2h43 = new C2H4(c41681s62, new ArrayList());
            c2h43.A00(anonymousClass271A0g);
            c2h43.A00(new C180538eN(fbUserSession, new C29X(null, new C123305rI(c2h43.A00, enumC51922Rv2, AbstractC10760Rg.A0Z("subtitle-transition-key-", str))), migColorScheme, threadThemeInfo, str));
            c2h43.A00((str == null || str.length() == 0) ? c1h4 : null);
            c1gbA0H = C2H5.A0H(c41681s62, c2h43, c29x3, null, null, null, enumC49622Gn, null, false);
            AbstractC138016dJ.A01(c1gbA0H, "menu_bar_tooltip_anchor_key_1");
        }
        c2h4.A00(c1gbA0H);
        AnonymousClass271 anonymousClass271A0g2 = C2H5.A0g(c41681s6, c2h4, c29xA00, null, null, c28u, null, null, false);
        AbstractC138016dJ.A01(anonymousClass271A0g2, "menu_bar_tooltip_anchor_key_2");
        return anonymousClass271A0g2;
    }
}
