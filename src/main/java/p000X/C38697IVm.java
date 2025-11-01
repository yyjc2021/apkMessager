package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38697IVm extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C52052Sj A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40916JXt A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;
    public static final CallerContext A05 = CallerContext.A0B("FDSSubNavigationBarComponent");
    public static final Random A07 = new Random();
    public static final C37204HkM A06 = new C37204HkM();

    public C38697IVm() {
        super("FDSSubNavigationBarComponent");
    }

    public static C38386IJj A05(C41681s6 c41681s6) {
        C38697IVm c38697IVm = new C38697IVm();
        C38386IJj c38386IJj = new C38386IJj(c38697IVm, c41681s6, 0, 0);
        c38386IJj.A03 = new String[]{"fbUserSession", "subNavBarConfig", "surfaceIdentifier"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c38386IJj.A02 = bitSetA1D;
        c38386IJj.A00 = c38697IVm;
        c38386IJj.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38386IJj;
    }

    public static void A06(C62112rg c62112rg, C40952JZh c40952JZh, int i, long j) {
        c62112rg.A6X("view_session", Long.valueOf(i));
        c62112rg.A7f("plink_id", c40952JZh.A01);
        c62112rg.A7f("plink_style", "no-icon");
        c62112rg.A6X("plink_position", Long.valueOf(j));
    }

    @NeverInline
    public static void A07(C41681s6 c41681s6, int i) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(Integer.valueOf(i)), "updateState:FDSSubNavigationBarComponent.onUpdateSelectedPosition");
        }
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        String str;
        C62112rg c62112rgA0A;
        Double dValueOf;
        String str2;
        switch (c89744Gn.A01) {
            case -2140388826:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                Object[] objArr = c89744Gn.A03;
                C40952JZh c40952JZh = (C40952JZh) objArr[0];
                int iA0N = AbstractC36437HSs.A0N(objArr, 1);
                int iA0N2 = AbstractC36437HSs.A0N(objArr, 2);
                C38697IVm c38697IVm = (C38697IVm) c4aq;
                IWJ iwj = (IWJ) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
                FbUserSession fbUserSession = c38697IVm.A00;
                str = c38697IVm.A03;
                boolean z = iwj.A01;
                C24750yX.A0G(fbUserSession, 1);
                C18O.A1M(str, 2, c40952JZh);
                C273418w c273418wA00 = C273318u.A00(99917);
                if (z) {
                    c273418wA00.get();
                    long j = iA0N;
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "sub_navbar_api_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("event_type", "sub_nav_bar_item_impression");
                        A06(c62112rgA0A, c40952JZh, iA0N2, j);
                        dValueOf = Double.valueOf(0.0d);
                        str2 = "initial_visibility";
                        c62112rgA0A.A5g(str2, dValueOf);
                        c62112rgA0A.A7f("surface_identifier", str);
                        c62112rgA0A.Beo();
                        break;
                    }
                }
                break;
            case -2018042908:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                Object[] objArr2 = c89744Gn.A03;
                C40952JZh c40952JZh2 = (C40952JZh) objArr2[0];
                int iA0N3 = AbstractC36437HSs.A0N(objArr2, 1);
                int iA0N4 = AbstractC36437HSs.A0N(objArr2, 2);
                View view = ((C4b5) obj).A00;
                C38697IVm c38697IVm2 = (C38697IVm) c4aq2;
                FbUserSession fbUserSession2 = c38697IVm2.A00;
                str = c38697IVm2.A03;
                C40916JXt c40916JXt = c38697IVm2.A02;
                C24750yX.A0G(c41681s62, 0);
                C24750yX.A0G(fbUserSession2, 1);
                AbstractC93764aE.A0k(2, str, c40916JXt, c40952JZh2);
                AbstractC272018e.A05(99917);
                c40952JZh2.A00.onClick(view);
                if (c40916JXt.A01) {
                    A07(c41681s62, iA0N3);
                }
                long j2 = iA0N3;
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "sub_navbar_api_event");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("event_type", "sub_nav_bar_item_click");
                    A06(c62112rgA0A, c40952JZh2, iA0N4, j2);
                    c62112rgA0A.A7f("surface_identifier", str);
                    c62112rgA0A.Beo();
                    break;
                }
                break;
            case -1048037474:
                C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
                break;
            case 1455277189:
                C2KK c2kk = (C2KK) obj;
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                Object[] objArr3 = c89744Gn.A03;
                C40952JZh c40952JZh3 = (C40952JZh) objArr3[0];
                int iA0N5 = AbstractC36437HSs.A0N(objArr3, 1);
                int iA0N6 = AbstractC36437HSs.A0N(objArr3, 2);
                int i = c2kk.A04;
                int i2 = c2kk.A05;
                float f = c2kk.A00;
                float f2 = c2kk.A01;
                C38697IVm c38697IVm3 = (C38697IVm) c4aq3;
                IWJ iwj2 = (IWJ) c41681s63.A0J(AbstractC165617oR.A0K(c41681s63));
                FbUserSession fbUserSession3 = c38697IVm3.A00;
                str = c38697IVm3.A03;
                boolean z2 = iwj2.A01;
                C24750yX.A0G(fbUserSession3, 1);
                C18O.A1M(str, 2, c40952JZh3);
                C273418w c273418wA002 = C273318u.A00(99917);
                if (!z2) {
                    C33993FzY c33993FzY = (C33993FzY) C273418w.A0D(c273418wA002);
                    long j3 = iA0N5;
                    float f3 = (i * 100) / f;
                    float f4 = (i2 * 100) / f2;
                    int iA07 = ((HTD) C273418w.A0D(c33993FzY.A00)).A07();
                    c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "sub_navbar_api_event");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("event_type", "sub_nav_bar_item_impression");
                        A06(c62112rgA0A, c40952JZh3, iA0N6, j3);
                        c62112rgA0A.A5g("initial_visibility", Double.valueOf(f2 / 100.0d));
                        c62112rgA0A.A5g("height_to_width_ratio", Double.valueOf(f3 / f4));
                        dValueOf = Double.valueOf(f4 / iA07);
                        str2 = "item_to_screen_width_ratio";
                        c62112rgA0A.A5g(str2, dValueOf);
                        c62112rgA0A.A7f("surface_identifier", str);
                        c62112rgA0A.Beo();
                        break;
                    }
                }
                break;
            case 2056175642:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                int iA0N7 = AbstractC36437HSs.A0N(c89744Gn.A03, 0);
                C38697IVm c38697IVm4 = (C38697IVm) c4aq4;
                FbUserSession fbUserSession4 = c38697IVm4.A00;
                String str3 = c38697IVm4.A03;
                C24750yX.A0G(c41681s64, 0);
                C24750yX.A0G(fbUserSession4, 1);
                C24750yX.A0G(str3, 2);
                AbstractC272018e.A05(99917);
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), "sub_navbar_api_event");
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A7f("event_type", "sub_nav_bar_impression");
                    c62112rgA0A2.A6X("view_session", C18N.A0l(iA0N7));
                    c62112rgA0A2.A7f("surface_identifier", str3);
                    c62112rgA0A2.Beo();
                }
                if (c41681s64.A02 != null) {
                    AbstractC22364AkP.A10(c41681s64, true);
                    break;
                }
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWJ iwj = (IWJ) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C40916JXt c40916JXt = this.A02;
        boolean z = this.A04;
        int i = iwj.A00;
        C18P.A1I(fbUserSession, c40916JXt);
        C41797Jnk c41797Jnk = new C41797Jnk();
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43141KZl(fbUserSession, c41797Jnk, c41681s6, c40916JXt, c03gA0x, i, z), "FDSSubNavigationBarComponent", c03gA0x);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWJ();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 != -967750011) {
            return null;
        }
        throw AnonymousClass001.A0R("position");
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A01;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((IWJ) abstractC64162vT).A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{null, null, null, false, false, false, this.A00, 0, false, Boolean.valueOf(this.A04), false, null, false, this.A02, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
