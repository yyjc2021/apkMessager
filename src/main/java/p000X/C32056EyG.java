package p000X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.PillFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32056EyG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EJK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public IFC A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30317EHx A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EH0 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33195FlW A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    public C32056EyG() {
        super("StoryViewerPollStickerComponent");
    }

    public static C31822Etx A05(C41681s6 c41681s6) {
        C32056EyG c32056EyG = new C32056EyG();
        C31822Etx c31822Etx = new C31822Etx(c32056EyG, c41681s6, 0, 0);
        c31822Etx.A03 = new String[]{"bucket", "bucketEvents", "fbUserSession", "launchSource", "parentSize", "pollStickerDelegate", "storyCard", "storyCardOverlay", "storyViewerInterruptManager", "tappableStickerDelegate"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(10);
        c31822Etx.A02 = bitSetA1D;
        c31822Etx.A01 = c32056EyG;
        c31822Etx.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31822Etx;
    }

    public static final void A06(TVv tVv) {
        if (tVv.A05 != null) {
            for (int i = 0; i < tVv.A0N.size(); i++) {
                ((TextView) tVv.A0N.get(i)).setText("");
                ((TextView) tVv.A0L.get(i)).setText("");
                View view = (View) tVv.A0K.get(i);
                int[] iArrA08 = TVv.A08(tVv, TVv.A0c);
                Drawable background = view.getBackground();
                Preconditions.checkNotNull(background);
                TVv.A01((GradientDrawable) background, tVv, iArrA08);
            }
        }
        if (tVv.A00 > 0.0f) {
            for (TextView textView : tVv.A0N) {
                textView.setVisibility(4);
                textView.setTextSize(0, tVv.A00);
            }
        }
        tVv.A09();
        tVv.A0O = false;
        if (tVv.A05 != null) {
            AnimatorSet animatorSet = tVv.A02;
            if (animatorSet != null) {
                animatorSet.cancel();
                tVv.A02 = null;
            }
            tVv.A05.clearAnimation();
        }
        tVv.A0P = false;
        tVv.A0R = false;
        tVv.A0O = false;
        tVv.A00 = -1.0f;
        tVv.A02 = null;
        tVv.A05 = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        TVv tVv = ((C32089Eyn) AbstractC165617oR.A0K(c41681s6)).A01;
        C24750yX.A0G(tVv, 1);
        A06(tVv);
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        C32089Eyn c32089Eyn = (C32089Eyn) AbstractC165617oR.A0K(c41681s6);
        EH0 eh0 = this.A04;
        InterfaceC36408HRi interfaceC36408HRi = this.A05;
        TVv tVv = c32089Eyn.A01;
        C18Q.A0W(eh0, interfaceC36408HRi, tVv);
        AbstractC272018e.A05(164039);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        C2N6.A07(immutableListM410of, AbstractC165597oP.A00(701));
        C2N6.A07(immutableListM410of2, "seenByList");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tVv.A0J = interfaceC36408HRi;
        C58462jc c58462jcA0w = AbstractC34428GQz.A01(interfaceC36408HRi).A0w();
        ECH.A1V(c58462jcA0w);
        int intValue = c58462jcA0w.getBooleanValue(-282985720) ? -1 : c58462jcA0w.getIntValue(1760627594);
        String strA0m = c58462jcA0w.A0m();
        C58540TMl c58540TMl = (C58540TMl) C1C7.A04(tVv.A06, 163908);
        InterfaceC36408HRi interfaceC36408HRi2 = tVv.A0J;
        Preconditions.checkNotNull(interfaceC36408HRi2);
        c58540TMl.A02(AbstractC34428GQz.A02(c58462jcA0w, intValue, true), strA0m, AbstractC93734aB.A07(((EIG) interfaceC36408HRi2).A01.A05 + 86400000));
        tVv.A0I = eh0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 829436257) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C32089Eyn c32089Eyn = (C32089Eyn) AbstractC165617oR.A0K(c1gf.A00);
            FbUserSession fbUserSession = ((C32056EyG) c4aq).A00;
            TVv tVv = c32089Eyn.A01;
            G3z g3z = c32089Eyn.A00;
            C18Q.A0W(fbUserSession, tVv, g3z);
            tVv.A09();
            g3z.A04.getValue();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32089Eyn();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C32089Eyn c32089Eyn = (C32089Eyn) AbstractC165617oR.A0K(c41681s6);
        FbFrameLayout fbFrameLayout = (FbFrameLayout) obj;
        FbUserSession fbUserSession = this.A00;
        EKN ekn = this.A07;
        InterfaceC36408HRi interfaceC36408HRi = this.A05;
        EJK ejk = this.A01;
        EKN ekn2 = this.A06;
        String str = this.A09;
        TVv tVv = c32089Eyn.A01;
        C24750yX.A0G(fbFrameLayout, 1);
        AbstractC22363AkO.A1V(fbUserSession, ekn, interfaceC36408HRi, ejk, ekn2);
        AbstractC22360AkL.A1Q(str, tVv);
        tVv.A0G = new JUC(fbUserSession, ejk, c41681s6, tVv, interfaceC36408HRi, ekn2, ekn, fbFrameLayout);
        ViewOnClickListenerC34489GaN viewOnClickListenerC34489GaN = new ViewOnClickListenerC34489GaN(fbUserSession, ejk, c41681s6, tVv, interfaceC36408HRi, ekn, ekn2, fbFrameLayout);
        View view = tVv.A05;
        if (view != null) {
            view.setOnClickListener(viewOnClickListenerC34489GaN);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        PillFrameLayout pillFrameLayout;
        String str;
        C32089Eyn c32089Eyn = (C32089Eyn) AbstractC165617oR.A0K(c41681s6);
        FrameLayout frameLayout = (FrameLayout) obj;
        FbUserSession fbUserSession = this.A00;
        InterfaceC36408HRi interfaceC36408HRi = this.A05;
        EJK ejk = this.A01;
        C30317EHx c30317EHx = this.A03;
        C33195FlW c33195FlW = this.A08;
        IFC ifc = this.A02;
        TVv tVv = c32089Eyn.A01;
        G3z g3z = c32089Eyn.A00;
        C24750yX.A0G(frameLayout, 1);
        AbstractC22363AkO.A0u(2, fbUserSession, ejk, c30317EHx, c33195FlW);
        AbstractC165637oT.A1O(tVv, g3z);
        boolean zEquals = "IG_TWO_OPTION_COMBINED".equals(ejk.A0x());
        Context context = frameLayout.getContext();
        if (zEquals) {
            C39188IiD c39188IiD = new C39188IiD(context, null, 0);
            c39188IiD.A00 = new Path();
            c39188IiD.setLayerType(1, null);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            pillFrameLayout = c39188IiD;
        } else {
            pillFrameLayout = new PillFrameLayout(context);
        }
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        ECG.A1A(pillFrameLayout, resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190023), resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19002a));
        Context context2 = pillFrameLayout.getContext();
        LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e021d, pillFrameLayout);
        LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e021e, pillFrameLayout);
        pillFrameLayout.setId(R.id._name_removed__res_0x7f0b0852);
        pillFrameLayout.setTag(R.id._name_removed__res_0x7f0b0854, zEquals ? "ig_poll_style_tag" : "fb_poll_style_tag");
        frameLayout.removeAllViews();
        frameLayout.addView(pillFrameLayout);
        if (tVv.A05 == null) {
            tVv.A0B(pillFrameLayout, ifc, zEquals, true);
        }
        if (interfaceC36408HRi != null) {
            EIG eig = (EIG) interfaceC36408HRi;
            if (AbstractC33166Fl3.A00((EJN) eig.A06.get()) != null) {
                tVv.A0A();
                ((C30371EKd) C1C7.A04(fbUserSession, 101160)).A01(context, tVv.A0H);
                MontageCard montageCard = eig.A01;
                if (montageCard.A0G != null) {
                    c41681s6.A06(C1GE.A03, C32056EyG.class, "StoryViewerPollStickerComponent", new Object[]{frameLayout}, 829436257);
                }
                User userA0Y = C18P.A0Y();
                if (userA0Y == null || (str = userA0Y.A17) == null || !str.equals(interfaceC36408HRi.AaJ())) {
                    View viewFindViewById = frameLayout.findViewById(R.id._name_removed__res_0x7f0b0852);
                    if (viewFindViewById == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MontageUser montageUser = montageCard.A08;
                    if (montageUser != null) {
                        ((C48332Ba) C1C7.A04(eig.A00, 65744)).A00(montageUser.A01);
                    }
                    g3z.A02 = c30317EHx;
                    g3z.A01 = frameLayout;
                    g3z.A00 = viewFindViewById;
                    ((C58342jQ) C273418w.A0D(g3z.A03)).A0W(fbUserSession, AbstractC38267IEa.class, "7051");
                }
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        TVv tVv = ((C32089Eyn) AbstractC165617oR.A0K(c41681s6)).A01;
        C24750yX.A0G(tVv, 2);
        A06(tVv);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32089Eyn c32089Eyn = (C32089Eyn) abstractC64162vT;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(fbUserSession, 1);
        Object objA05 = C1C7.A05(fbUserSession, 163907);
        Object objA052 = AbstractC272018e.A05(101154);
        if (objA05 != null) {
            c32089Eyn.A01 = (TVv) objA05;
        }
        if (objA052 != null) {
            c32089Eyn.A00 = (G3z) objA052;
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
                C32056EyG c32056EyG = (C32056EyG) c1gb;
                EH0 eh0 = this.A04;
                EH0 eh02 = c32056EyG.A04;
                if (eh0 == null) {
                    if (eh02 != null) {
                        return false;
                    }
                }
                C33195FlW c33195FlW = this.A08;
                C33195FlW c33195FlW2 = c32056EyG.A08;
                if (c33195FlW != null) {
                    if (!c33195FlW.equals(c33195FlW2)) {
                        return false;
                    }
                } else if (c33195FlW2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32056EyG.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                String str = this.A09;
                String str2 = c32056EyG.A09;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                IFC ifc = this.A02;
                IFC ifc2 = c32056EyG.A02;
                if (ifc != null) {
                    if (!ifc.equals(ifc2)) {
                        return false;
                    }
                } else if (ifc2 != null) {
                    return false;
                }
                EKN ekn = this.A06;
                EKN ekn2 = c32056EyG.A06;
                if (ekn != null) {
                    if (!ekn.equals(ekn2)) {
                        return false;
                    }
                } else if (ekn2 != null) {
                    return false;
                }
                InterfaceC36408HRi interfaceC36408HRi = this.A05;
                InterfaceC36408HRi interfaceC36408HRi2 = c32056EyG.A05;
                if (interfaceC36408HRi != null) {
                    if (!interfaceC36408HRi.equals(interfaceC36408HRi2)) {
                        return false;
                    }
                } else if (interfaceC36408HRi2 != null) {
                    return false;
                }
                EJK ejk = this.A01;
                EJK ejk2 = c32056EyG.A01;
                if (ejk != null) {
                    if (!ejk.equals(ejk2)) {
                        return false;
                    }
                } else if (ejk2 != null) {
                    return false;
                }
                C30317EHx c30317EHx = this.A03;
                C30317EHx c30317EHx2 = c32056EyG.A03;
                if (c30317EHx != null) {
                    if (!c30317EHx.equals(c30317EHx2)) {
                        return false;
                    }
                } else if (c30317EHx2 != null) {
                    return false;
                }
                EKN ekn3 = this.A07;
                EKN ekn4 = c32056EyG.A07;
                if (ekn3 != null) {
                    if (!ekn3.equals(ekn4)) {
                        return false;
                    }
                } else if (ekn4 != null) {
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
