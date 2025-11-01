package p000X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.Ey3, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32043Ey3 extends AbstractC63432tz {
    public static final CallerContext A05 = CallerContext.A0B("StoryViewerReactionStickerComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnTouchListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33819FwG A04;

    public C32043Ey3() {
        super("StoryViewerReactionStickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C34950Gi3();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C34953Gi6();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        InterfaceC162197iL interfaceC162197iLA01;
        C53F c53f;
        C32066EyQ c32066EyQ = (C32066EyQ) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        C58462jc c58462jc = this.A03;
        JYK jyk = c32066EyQ.A00;
        C18Q.A0W(fbUserSession, c58462jc, jyk);
        String strA0m = c58462jc.A0m();
        if (strA0m == null && c58462jc.A0t(-1934345189) == null) {
            interfaceC162197iLA01 = C5LL.A02;
            c53f = C53F.A0P;
        } else {
            jyk.A03 = "story_feedback";
            if (strA0m == null) {
                strA0m = "";
            }
            jyk.A01 = strA0m;
            String strA0t = c58462jc.A0t(-1934345189);
            jyk.A02 = strA0t != null ? strA0t : "";
            C55J c55jA00 = jyk.A00();
            interfaceC162197iLA01 = C53Y.A01(c55jA00.A06(fbUserSession));
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A0G = C54K.A00(new K96(c55jA00));
            c53f = new C53F(c53gA0E);
        }
        ((C34953Gi6) AbstractC63432tz.A0C(c41681s6)).A01 = interfaceC162197iLA01;
        ((C34953Gi6) AbstractC63432tz.A0C(c41681s6)).A00 = c53f;
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C24750yX.A0G(c49852Hm, 1);
        Integer numValueOf = Integer.valueOf(c49852Hm.A05());
        Integer numValueOf2 = Integer.valueOf(c49852Hm.A00());
        C34950Gi3 c34950Gi3 = (C34950Gi3) interfaceC49842Hl;
        c34950Gi3.A01 = numValueOf;
        c34950Gi3.A00 = numValueOf2;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        C34950Gi3 c34950Gi3 = (C34950Gi3) interfaceC49842Hl;
        C34950Gi3 c34950Gi32 = (C34950Gi3) interfaceC49842Hl2;
        c34950Gi3.A00 = c34950Gi32.A00;
        c34950Gi3.A01 = c34950Gi32.A01;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        C34953Gi6 c34953Gi6 = (C34953Gi6) interfaceC44101Kr7;
        C34953Gi6 c34953Gi62 = (C34953Gi6) interfaceC44101Kr72;
        c34953Gi6.A00 = c34953Gi62.A00;
        c34953Gi6.A01 = c34953Gi62.A01;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32066EyQ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View viewFindViewById;
        ViewGroup viewGroup = (ViewGroup) obj;
        C58462jc c58462jc = this.A03;
        View.OnTouchListener onTouchListener = this.A01;
        C33819FwG c33819FwG = this.A04;
        int i = this.A00;
        InterfaceC162197iL interfaceC162197iL = ((C34953Gi6) AbstractC63432tz.A0C(c41681s6)).A01;
        C53F c53f = ((C34953Gi6) AbstractC63432tz.A0C(c41681s6)).A00;
        C34950Gi3 c34950Gi3 = (C34950Gi3) interfaceC49842Hl;
        int iIntValue = c34950Gi3.A01.intValue();
        int iIntValue2 = c34950Gi3.A00.intValue();
        C18O.A1K(c41681s6, 0, viewGroup);
        int iA0A = AbstractC165627oS.A0A(c58462jc, onTouchListener, 2);
        C24750yX.A0G(c33819FwG, 4);
        AbstractC22360AkL.A1P(interfaceC162197iL, c53f);
        C22579Any c22579Any = new C22579Any(4);
        if (i == 0) {
            viewGroup.removeAllViews();
            ImageView imageView = new ImageView(viewGroup.getContext());
            imageView.setId(R.id._name_removed__res_0x7f0b1555);
            AbstractC22359AkK.A19(imageView);
            GJQ.A00(imageView, c58462jc, iIntValue, iIntValue2);
            AbstractC1286864n.A04(imageView, new AnonymousClass547(new C37860Hyz(c22579Any, iA0A)), c53f, interfaceC162197iL, A05);
            viewGroup.addView(imageView);
            C32058EyI.A06(c33819FwG.A00, 1);
        } else if (i == 2) {
            View viewFindViewById2 = viewGroup.findViewById(R.id._name_removed__res_0x7f0b1555);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(4);
                AbstractC1286864n.A05(viewFindViewById2, c53f, C5LL.A02, A05);
            }
        } else if (i == iA0A && (viewFindViewById = viewGroup.findViewById(R.id._name_removed__res_0x7f0b1555)) != null) {
            viewFindViewById.setVisibility(0);
            AbstractC1286864n.A04(viewFindViewById, new AnonymousClass547(new C37860Hyz(c22579Any, 4)), c53f, interfaceC162197iL, A05);
        }
        viewGroup.setOnTouchListener(onTouchListener);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        C24750yX.A0G(view, 1);
        ImageView imageView = (ImageView) view.findViewById(R.id._name_removed__res_0x7f0b1555);
        if (imageView != null) {
            Object drawable = imageView.getDrawable();
            if (drawable instanceof C7n7) {
                Object objAXc = ((C7n7) drawable).AXc();
                if (objAXc instanceof Animatable) {
                    Object obj2 = (Animatable) objAXc;
                    if (obj2 instanceof C111655Li) {
                        Object obj3 = ((C111655Li) obj2).A00;
                        if (obj3 instanceof InterfaceC76573fZ) {
                            ((InterfaceC76573fZ) obj3).pause();
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32066EyQ c32066EyQ = (C32066EyQ) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(115206);
        if (objA05 != null) {
            c32066EyQ.A00 = (JYK) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C32043Ey3 c32043Ey3 = (C32043Ey3) c1gb;
                if (this.A00 == c32043Ey3.A00) {
                    C58462jc c58462jc = this.A03;
                    C58462jc c58462jc2 = c32043Ey3.A03;
                    if (c58462jc == null) {
                        if (c58462jc2 != null) {
                            return false;
                        }
                    }
                    FbUserSession fbUserSession = this.A02;
                    FbUserSession fbUserSession2 = c32043Ey3.A02;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C33819FwG c33819FwG = this.A04;
                    C33819FwG c33819FwG2 = c32043Ey3.A04;
                    if (c33819FwG != null) {
                        if (!c33819FwG.equals(c33819FwG2)) {
                            return false;
                        }
                    } else if (c33819FwG2 != null) {
                        return false;
                    }
                    View.OnTouchListener onTouchListener = this.A01;
                    View.OnTouchListener onTouchListener2 = c32043Ey3.A01;
                    if (onTouchListener != null) {
                        if (!onTouchListener.equals(onTouchListener2)) {
                            return false;
                        }
                    } else if (onTouchListener2 != null) {
                        return false;
                    }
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
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        FbFrameLayout fbFrameLayout = new FbFrameLayout(context);
        fbFrameLayout.setClipChildren(false);
        fbFrameLayout.setClipToPadding(false);
        return fbFrameLayout;
    }
}
