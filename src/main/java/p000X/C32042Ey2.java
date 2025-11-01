package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.forked.viewer.model.AudienceControlData;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.PillFrameLayout;
import java.util.BitSet;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ey2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32042Ey2 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AudienceControlData A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27501CwE A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C32042Ey2() {
        super("StoryViewerContributionStickerComponent");
    }

    public static C31821Etw A05(C41681s6 c41681s6) {
        C32042Ey2 c32042Ey2 = new C32042Ey2();
        C31821Etw c31821Etw = new C31821Etw(c32042Ey2, c41681s6, 0, 0);
        c31821Etw.A03 = new String[]{"appNavigationDelegate", "fbUserSession", "owner", "storyCard", "storyCardOverlay", "viewerSessionId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c31821Etw.A02 = bitSetA1D;
        c31821Etw.A01 = c32042Ey2;
        c31821Etw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31821Etw;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C34951Gi4();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        C32088Eym c32088Eym = (C32088Eym) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        InterfaceC36408HRi interfaceC36408HRi = this.A04;
        C32929FfK c32929FfK = c32088Eym.A01;
        JYK jyk = c32088Eym.A00;
        AbstractC22363AkO.A1U(fbUserSession, interfaceC36408HRi, c32929FfK, jyk);
        c32929FfK.A05 = interfaceC36408HRi;
        jyk.A03 = "contribution_sticker";
        jyk.A01 = "ContributionSticker";
        jyk.A02 = "https://lookaside.facebook.com/assets/400755604113787/";
        jyk.A04 = true;
        C55J c55jA00 = jyk.A00();
        C37855Hyu c37855Hyu = (C37855Hyu) AbstractC165607oQ.A13(c41681s6.A0C, 114913);
        ((AbstractC41776JnM) c37855Hyu).A01 = CallerContext.A0B("StoryViewerContributionStickerComponentSpec");
        InterfaceC163537kc[] interfaceC163537kcArr = {new K96(c55jA00)};
        C08060Dl c08060Dl = new C08060Dl(1);
        Collections.addAll(c08060Dl, interfaceC163537kcArr);
        c37855Hyu.A01 = c08060Dl;
        ((AbstractC41776JnM) c37855Hyu).A02 = c55jA00.A06(fbUserSession);
        ((AbstractC41776JnM) c37855Hyu).A00 = new C37859Hyy(1);
        ((C34951Gi4) AbstractC63432tz.A0C(c41681s6)).A00 = c37855Hyu.A04();
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((C34951Gi4) interfaceC44101Kr7).A00 = ((C34951Gi4) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32088Eym();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C58462jc c58462jcAcP;
        C32088Eym c32088Eym = (C32088Eym) AbstractC165617oR.A0K(c41681s6);
        ViewGroup viewGroup = (ViewGroup) obj;
        InterfaceC36408HRi interfaceC36408HRi = this.A04;
        AudienceControlData audienceControlData = this.A02;
        C27501CwE c27501CwE = this.A03;
        String str = this.A05;
        FbUserSession fbUserSession = this.A00;
        EJK ejk = this.A01;
        C32929FfK c32929FfK = c32088Eym.A01;
        C37852Hyr c37852Hyr = ((C34951Gi4) AbstractC63432tz.A0C(c41681s6)).A00;
        AbstractC22363AkO.A0u(1, viewGroup, c27501CwE, str, fbUserSession);
        AbstractC22362AkN.A1U(ejk, c32929FfK, c37852Hyr);
        Context context = viewGroup.getContext();
        FbDraweeView fbDraweeView = new FbDraweeView(context);
        fbDraweeView.setId(R.id._name_removed__res_0x7f0b1555);
        AbstractC22359AkK.A19(fbDraweeView);
        fbDraweeView.A05(c37852Hyr);
        PillFrameLayout pillFrameLayout = new PillFrameLayout(context);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        ECG.A1A(pillFrameLayout, resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f1900a1), resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
        pillFrameLayout.addView(fbDraweeView);
        viewGroup.removeAllViews();
        viewGroup.addView(pillFrameLayout);
        if (c32929FfK.A00 == null && (c58462jcAcP = ejk.AcP()) != null) {
            c32929FfK.A00 = pillFrameLayout;
            c32929FfK.A01 = c58462jcAcP;
        }
        if (interfaceC36408HRi == null || AbstractC33166Fl3.A00((EJN) ((EIG) interfaceC36408HRi).A06.get()) == null) {
            return;
        }
        c32929FfK.A00(fbUserSession);
        ((C30371EKd) C1C7.A03(c32929FfK.A03, fbUserSession, 101160)).A01(context, c32929FfK.A04);
        GaD gaD = new GaD(10, c27501CwE, interfaceC36408HRi, audienceControlData);
        View view = c32929FfK.A00;
        if (view != null) {
            view.setOnClickListener(gaD);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C32088Eym c32088Eym = (C32088Eym) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C32929FfK c32929FfK = c32088Eym.A01;
        C37852Hyr c37852Hyr = ((C34951Gi4) AbstractC63432tz.A0C(c41681s6)).A00;
        C24750yX.A0J(fbUserSession, c32929FfK);
        if (c37852Hyr != null) {
            Object objA0D = c37852Hyr.A0D();
            if (objA0D instanceof C111655Li) {
                Object obj2 = ((C111655Li) objA0D).A00;
                if (obj2 instanceof InterfaceC76573fZ) {
                    ((InterfaceC76573fZ) obj2).pause();
                }
            }
            C30371EKd c30371EKd = (C30371EKd) C1C7.A03(c32929FfK.A03, fbUserSession, 101160);
            InterfaceC36298HMz interfaceC36298HMz = c32929FfK.A04;
            C24750yX.A0G(interfaceC36298HMz, 0);
            c30371EKd.A03.remove(interfaceC36298HMz);
            c32929FfK.A01 = null;
            c32929FfK.A00 = null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32088Eym c32088Eym = (C32088Eym) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        Object objA13 = AbstractC165607oQ.A13(c41681s6.A0C, 101159);
        Object objA05 = AbstractC272018e.A05(115206);
        if (objA13 != null) {
            c32088Eym.A01 = (C32929FfK) objA13;
        }
        if (objA05 != null) {
            c32088Eym.A00 = (JYK) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C32042Ey2 c32042Ey2 = (C32042Ey2) c1gb;
                C27501CwE c27501CwE = this.A03;
                C27501CwE c27501CwE2 = c32042Ey2.A03;
                if (c27501CwE == null) {
                    if (c27501CwE2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32042Ey2.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                AudienceControlData audienceControlData = this.A02;
                AudienceControlData audienceControlData2 = c32042Ey2.A02;
                if (audienceControlData != null) {
                    if (!audienceControlData.equals(audienceControlData2)) {
                        return false;
                    }
                } else if (audienceControlData2 != null) {
                    return false;
                }
                InterfaceC36408HRi interfaceC36408HRi = this.A04;
                InterfaceC36408HRi interfaceC36408HRi2 = c32042Ey2.A04;
                if (interfaceC36408HRi != null) {
                    if (!interfaceC36408HRi.equals(interfaceC36408HRi2)) {
                        return false;
                    }
                } else if (interfaceC36408HRi2 != null) {
                    return false;
                }
                EJK ejk = this.A01;
                EJK ejk2 = c32042Ey2.A01;
                if (ejk != null) {
                    if (!ejk.equals(ejk2)) {
                        return false;
                    }
                } else if (ejk2 != null) {
                    return false;
                }
                String str = this.A05;
                String str2 = c32042Ey2.A05;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        CustomFrameLayout customFrameLayout = new CustomFrameLayout(context);
        AbstractC22355AkG.A15(customFrameLayout, -2);
        return customFrameLayout;
    }
}
