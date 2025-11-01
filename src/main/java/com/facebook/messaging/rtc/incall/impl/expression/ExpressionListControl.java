package com.facebook.messaging.rtc.incall.impl.expression;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AS6;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC186008pI;
import p000X.AbstractC26537CfL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass473;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C120725mb;
import p000X.C175538Hh;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C207989u2;
import p000X.C21227ADi;
import p000X.C21249AEe;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C31882Euz;
import p000X.C32057EyH;
import p000X.C41681s6;
import p000X.C4GG;
import p000X.C8I3;
import p000X.C8JB;
import p000X.C8JC;
import p000X.C8r3;
import p000X.DSV;
import p000X.EnumC120715ma;
import p000X.EnumC44251wz;
import p000X.FKY;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.InterfaceC90164Io;
import p000X.RunnableC21665AVl;

/* loaded from: classes5.dex */
public final class ExpressionListControl extends LinearLayout implements InterfaceC21975AdY {
    public final Context A00;
    public final View A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C41681s6 A05;
    public final LithoView A06;
    public final C0K4 A07;
    public final C0K4 A08;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionListControl(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ImmutableList A00(ImmutableList immutableList) {
        String strBGK;
        Context context;
        int i;
        long j;
        int i2;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C8I3 c8i3 = (C8I3) c4ggA0e.next();
            C207989u2 c207989u2 = (C207989u2) C273418w.A0D(this.A04);
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A07);
            Resources resourcesA08 = AbstractC165607oQ.A08(this);
            InterfaceC90164Io interfaceC90164IoA0A = C1CO.A0A(fbUserSessionA0C);
            if (c8i3 != null) {
                switch (c8i3.ordinal()) {
                    case 1:
                        C273418w.A0G(c207989u2.A03);
                        boolean zA01 = C175538Hh.A01(fbUserSessionA0C);
                        context = c207989u2.A00;
                        i = 2132032441;
                        if (zA01) {
                            i = 2132032442;
                        }
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                    case 2:
                    case 6:
                    case 7:
                    case 10:
                    case 11:
                    default:
                        strBGK = "";
                        break;
                    case 3:
                        C273418w.A0G(c207989u2.A03);
                        if (C175538Hh.A00(fbUserSessionA0C)) {
                            context = c207989u2.A00;
                            i = 2132032439;
                        } else {
                            context = c207989u2.A00;
                            i = 2132032438;
                        }
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                    case 4:
                        context = c207989u2.A00;
                        i = 2132032443;
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                    case 5:
                        context = c207989u2.A00;
                        i = 2132032437;
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                    case 8:
                        j = 1189796208320971194L;
                        i2 = 2132032435;
                        strBGK = ((MobileConfigUnsafeContext) interfaceC90164IoA0A).BGK(resourcesA08, i2, j);
                        C24750yX.A0C(strBGK);
                        break;
                    case 9:
                        j = 1189796208321757629L;
                        i2 = 2132032436;
                        strBGK = ((MobileConfigUnsafeContext) interfaceC90164IoA0A).BGK(resourcesA08, i2, j);
                        C24750yX.A0C(strBGK);
                        break;
                    case 12:
                        context = c207989u2.A00;
                        i = 2132032440;
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                    case 13:
                        C273418w.A0G(c207989u2.A03);
                        if (!C175538Hh.A00(fbUserSessionA0C)) {
                            context = c207989u2.A00;
                            i = 2132032445;
                        }
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                    case 14:
                        context = c207989u2.A00;
                        i = 2132032444;
                        strBGK = context.getString(i);
                        C24750yX.A0C(strBGK);
                        break;
                }
            }
            builder.add((Object) strBGK);
        }
        return C1C4.A01(builder);
    }

    public static final void A01(FbUserSession fbUserSession, C8I3 c8i3) {
        C8JB c8jb = (C8JB) AbstractC29061Hl.A06(fbUserSession, 66075);
        c8jb.A0K(c8i3, true, true);
        if (c8jb.A02 == C8JC.A07) {
            c8jb.A0I(C8JC.A06);
        }
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C1GB c1gbA2N;
        C21227ADi c21227ADi = (C21227ADi) interfaceC21880Abz;
        C24750yX.A0G(c21227ADi, 0);
        ImmutableList immutableListA00 = c21227ADi.A00();
        C24750yX.A0C(immutableListA00);
        int i = c21227ADi.A00;
        boolean z = c21227ADi.A03;
        if (z && i >= 0 && !immutableListA00.isEmpty()) {
            A01(AbstractC165607oQ.A0C(this.A07), (C8I3) AbstractC93744aC.A0g(immutableListA00, i));
        }
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A03);
        C0K4 c0k4 = this.A07;
        int i2 = C175538Hh.A02(c0k4) ? 8 : 4;
        c0m4A0I.get();
        int dimensionPixelSize = C175538Hh.A02(c0k4) ? getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b) : 0;
        if (z) {
            LithoView lithoView = this.A06;
            AbstractC186008pI.A00(lithoView);
            lithoView.setVisibility(0);
            lithoView.animate().cancel();
            lithoView.animate().setDuration(200L).alpha(1.0f).withEndAction(RunnableC21665AVl.A00);
            c0m4A0I.get();
            if (C175538Hh.A02(c0k4)) {
                c1gbA2N = new C120725mb(null, null, EnumC44251wz.A04, null, AbstractC165627oS.A0o(this.A02), immutableListA00.size() <= 2 ? EnumC120715ma.A03 : EnumC120715ma.A02, new DSV(this, c21227ADi, 2), AbstractC26537CfL.A00(A00(immutableListA00)), i, true, false, false);
            } else {
                C31882Euz c31882EuzA06 = C32057EyH.A06(this.A05);
                c31882EuzA06.A2P(AbstractC165607oQ.A0C(c0k4));
                c31882EuzA06.A2R(A00(immutableListA00));
                c31882EuzA06.A01.A05 = FKY.A03;
                c31882EuzA06.A2Q(AbstractC165627oS.A0o(this.A02));
                C32057EyH c32057EyH = c31882EuzA06.A01;
                c32057EyH.A02 = i;
                c32057EyH.A0B = true;
                c32057EyH.A04 = new C21249AEe(c21227ADi, this, 1);
                c1gbA2N = c31882EuzA06.A2N();
                C24750yX.A0F(c1gbA2N);
            }
            View view = this.A01;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(view.getLayoutParams());
            layoutParams.setMargins(0, 0, 0, dimensionPixelSize);
            view.setLayoutParams(layoutParams);
            lithoView.A10(c1gbA2N);
        } else {
            boolean zIsEmpty = immutableListA00.isEmpty();
            LithoView lithoView2 = this.A06;
            if (zIsEmpty) {
                lithoView2.animate().cancel();
                lithoView2.animate().setDuration(200L).alpha(0.0f).withEndAction(new AS6(this, i2));
            } else {
                lithoView2.setVisibility(i2);
            }
            View view2 = this.A01;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(view2.getLayoutParams());
            layoutParams2.setMargins(0, dimensionPixelSize, 0, dimensionPixelSize);
            view2.setLayoutParams(layoutParams2);
        }
        C8JB c8jb = (C8JB) AbstractC29061Hl.A06((AnonymousClass473) c0k4.getValue(), 66075);
        c8jb.A0B = z;
        Iterator it = c8jb.A0q.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-604578522);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A08);
        C0DX.A0C(-1199991246, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1089976189);
        C8r3.A0R(this.A08);
        super.onDetachedFromWindow();
        C0DX.A0C(-1135866005, iA06);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (getParent() != null) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpressionListControl(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = context;
        Integer num = C0RG.A0C;
        this.A07 = C187138rF.A00(num, this, 25);
        this.A08 = C187138rF.A00(num, this, 26);
        this.A03 = C273318u.A00(66851);
        this.A04 = C273318u.A01(context, 66727);
        this.A02 = C273318u.A01(context, 66204);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e01e2, (ViewGroup) this, true);
        setClipChildren(false);
        this.A05 = new C41681s6(context);
        this.A06 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1836);
        this.A01 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1833);
        C273418w.A0G(this.A03);
        if (!C175538Hh.A02(this.A07)) {
            AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05b0).setBackground(getResources().getDrawable(C01903.background_gradient));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpressionListControl(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ExpressionListControl(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
