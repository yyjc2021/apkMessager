package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.KaB */
/* loaded from: classes8.dex */
public final class RunnableC43167KaB implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarItemComponentSpec$onCreateLayout$$inlined$traceRender$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C41681s6 A04;
    public final /* synthetic */ C40952JZh A05;
    public final /* synthetic */ C03G A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;

    public RunnableC43167KaB(FbUserSession fbUserSession, C41797Jnk c41797Jnk, C41681s6 c41681s6, C40952JZh c40952JZh, C03G c03g, int i, int i2, boolean z, boolean z2) {
        this.A03 = c41797Jnk;
        this.A06 = c03g;
        this.A05 = c40952JZh;
        this.A07 = z;
        this.A04 = c41681s6;
        this.A02 = fbUserSession;
        this.A00 = i;
        this.A01 = i2;
        this.A08 = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSSubNavigationBarItemComponent");
            c41797Jnk.A00();
            C03G c03g = this.A06;
            C40952JZh c40952JZh = this.A05;
            boolean z = this.A07;
            EnumC39947IxU enumC39947IxUA05 = C38685IVa.A05(c40952JZh);
            C41681s6 c41681s6 = this.A04;
            Context context = c41681s6.A0C;
            float fA09 = AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190015);
            Resources system = Resources.getSystem();
            C24750yX.A0C(system);
            int iA05 = AbstractC81593qX.A05(system, fA09);
            C57162hE c57162hE = new C57162hE();
            C41966Jsb c41966Jsb = C41922Jrn.A05;
            C41922Jrn c41922JrnA03 = c41966Jsb.A03(c41681s6);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            AbstractC37926I0w i1o = c40952JZh.A04 ? new I1O(c41681s6) : AbstractC40391JCi.A00(c41681s6);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2Q(C28u.FLEX_START);
            C28u c28u = C28u.CENTER;
            anonymousClass273A01.A2R(c28u);
            anonymousClass273A01.A1o(c28u);
            anonymousClass273A01.A2V();
            if (!this.A08) {
                anonymousClass273A01.A0t(c41922JrnA03.A02(EnumC40031Iyv.A0l));
            }
            c41966Jsb.A03(c41681s6).A02(EnumC40031Iyv.A02);
            EnumC41571rt enumC41571rt = enumC39947IxUA05.textColor;
            EnumC40022Iym enumC40022Iym = enumC39947IxUA05.textStyle;
            I14 i14 = new I14(c41681s6);
            String str = c40952JZh.A03;
            if (str == null) {
                ((AbstractC42040JuP) i14).A00 = true;
            }
            i14.A06 = str;
            if (enumC40022Iym == null) {
                ((AbstractC42040JuP) i14).A00 = true;
            }
            C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14, enumC40022Iym);
            c41921JrmA09.A01 = 1;
            AbstractC42040JuP.A0K(enumC41571rt, i14, c41921JrmA09);
            i14.A0j(C2GD.RELATIVE);
            String str2 = "android.widget.Button";
            i14.A0m("android.widget.Button");
            CallerContext callerContext = CallerContext.A08;
            anonymousClass273A01.A2P(AbstractC165607oQ.A0X(C26D.A01(c41681s6, null, 0), i14.A0T(callerContext)));
            C62O c62oA0T = AbstractC22353AkE.A0T();
            c62oA0T.setShape(0);
            c62oA0T.setCornerRadius(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190040));
            c62oA0T.setColor(JCW.A00(enumC39947IxUA05.backgroundColor, c41681s6));
            anonymousClass273A01.A1Q(c62oA0T);
            anonymousClass273A01.A10(c41922JrnA03.A02(EnumC40031Iyv.A03));
            anonymousClass273A01.A11(c41922JrnA03.A02(EnumC40031Iyv.A04));
            float fA092 = AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190015);
            C24750yX.A0C(Resources.getSystem());
            anonymousClass273A01.A0h(AbstractC81593qX.A05(r0, fA092));
            float f = iA05;
            anonymousClass273A01.A0c(f);
            anonymousClass273A01.A0a(f);
            anonymousClass273A01.A0Z(0.0f);
            anonymousClass273A01.A0Y(0.0f);
            anonymousClass273A01.A1m(c57162hE);
            anonymousClass273A01.A1l(c41681s6.A0G(C38685IVa.class, "FDSSubNavigationBarItemComponent", new Object[]{c57162hE}, -813576304));
            anonymousClass273A01.A0o(0.5f);
            anonymousClass273A01.A0n(0.5f);
            i1o.A04 = anonymousClass273A01;
            i1o.A06 = c41681s6.A0G(C38685IVa.class, "FDSSubNavigationBarItemComponent", new Object[]{c57162hE}, -2018042908);
            int i2 = this.A00;
            int i3 = this.A01;
            String strA0D = c41681s6.A0E.A0D(2132022719, AnonymousClass001.A1a(Integer.valueOf(i2), i3));
            String str3 = c40952JZh.A02;
            if (str3 == null) {
                str3 = c40952JZh.A03;
                C24750yX.A0C(str3);
            }
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s, %s", str3, strA0D);
            C24750yX.A0F(strLocaleSafe);
            i1o.A08 = strLocaleSafe;
            C37911I0e c37911I0e = new C37911I0e(EnumC39897Iwg.A02, c41681s6);
            c37911I0e.A02 = EnumC39736Iu5.A03;
            float fA093 = AbstractC36437HSs.A09(context, C01882._name_removed__res_0x7f190040);
            C24750yX.A0C(Resources.getSystem());
            c37911I0e.A0S(AbstractC81593qX.A05(r0, fA093));
            i1o.A0s(c37911I0e);
            AbstractC42040JuP.A0M(i1o);
            i1o.A0o(false);
            i1o.A0B = enumC39947IxUA05 == EnumC39947IxU.A03;
            i1o.A07 = c41681s6.A0E(C38685IVa.class, "FDSSubNavigationBarItemComponent", 1456766093);
            int iOrdinal = enumC39947IxUA05.ordinal();
            if (iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6 || iOrdinal == 7 || iOrdinal == 8) {
                str2 = "android.widget.TabWidget";
            }
            i1o.A09 = str2;
            i1o.A0b(AbstractC165607oQ.A0b(new C43779Kl1(enumC39947IxUA05, c41681s6, c40952JZh, i2, i3, z)));
            AbstractC42040JuP.A0B(callerContext, i1o, c26uA01);
            c03g.element = c26uA01.A00;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A03);
            throw th;
        }
    }
}
