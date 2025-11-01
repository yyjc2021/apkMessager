package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITM extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Animator.AnimatorListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BTR A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22208Ahj A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22184AhD A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public ITM() {
        super("ReactionsAnimation");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37107Hie c37107Hie = (C37107Hie) obj;
        FbUserSession fbUserSession = this.A01;
        Animator.AnimatorListener animatorListener = this.A00;
        BTR btr = this.A02;
        InterfaceC22184AhD interfaceC22184AhD = this.A04;
        InterfaceC22208Ahj interfaceC22208Ahj = this.A03;
        boolean z = this.A05;
        boolean zA0U = C24750yX.A0U(c41681s6, c37107Hie);
        AbstractC22363AkO.A0u(2, fbUserSession, btr, interfaceC22184AhD, interfaceC22208Ahj);
        Context contextA00 = C41681s6.A00(c41681s6);
        Integer num = C0RG.A00;
        int iB8n = interfaceC22208Ahj.B8n(contextA00, num, zA0U);
        int iB8p = interfaceC22208Ahj.B8p(contextA00, fbUserSession, num, z);
        c37107Hie.A0D.setColor(iB8n);
        c37107Hie.A0B.setColor(iB8n);
        c37107Hie.A0E.setColor(iB8p);
        c37107Hie.invalidateSelf();
        Drawable drawableB8Z = interfaceC22184AhD.B8Z(contextA00, fbUserSession, new Reaction(btr.A01, num));
        c37107Hie.A0I = drawableB8Z;
        if (drawableB8Z != null) {
            drawableB8Z.setAlpha(c37107Hie.A02);
        }
        c37107Hie.invalidateSelf();
        ValueAnimator valueAnimator = c37107Hie.A0A;
        if (valueAnimator.isStarted()) {
            return;
        }
        if (animatorListener != null) {
            valueAnimator.addListener(animatorListener);
        }
        C0ID.A00(valueAnimator);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37107Hie c37107Hie = (C37107Hie) obj;
        C24750yX.A0G(c37107Hie, 1);
        c37107Hie.stop();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ITM itm = (ITM) c1gb;
                Animator.AnimatorListener animatorListener = this.A00;
                Animator.AnimatorListener animatorListener2 = itm.A00;
                if (animatorListener != null) {
                    if (animatorListener.equals(animatorListener2)) {
                    }
                } else if (animatorListener2 != null) {
                    return false;
                }
                InterfaceC22208Ahj interfaceC22208Ahj = this.A03;
                InterfaceC22208Ahj interfaceC22208Ahj2 = itm.A03;
                if (interfaceC22208Ahj != null) {
                    if (!interfaceC22208Ahj.equals(interfaceC22208Ahj2)) {
                        return false;
                    }
                } else if (interfaceC22208Ahj2 != null) {
                    return false;
                }
                InterfaceC22184AhD interfaceC22184AhD = this.A04;
                InterfaceC22184AhD interfaceC22184AhD2 = itm.A04;
                if (interfaceC22184AhD != null) {
                    if (!interfaceC22184AhD.equals(interfaceC22184AhD2)) {
                        return false;
                    }
                } else if (interfaceC22184AhD2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = itm.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A05 == itm.A05) {
                    BTR btr = this.A02;
                    BTR btr2 = itm.A02;
                    if (btr != null) {
                        if (!btr.equals(btr2)) {
                            return false;
                        }
                    } else if (btr2 != null) {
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
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) throws Resources.NotFoundException {
        C24750yX.A0G(context, 0);
        C37107Hie c37107Hie = new C37107Hie();
        c37107Hie.A0D = AbstractC36435HSq.A0U();
        c37107Hie.A0B = AbstractC36435HSq.A0U();
        c37107Hie.A0C = AbstractC36435HSq.A0U();
        c37107Hie.A0E = AbstractC36435HSq.A0U();
        c37107Hie.A0H = AbstractC36435HSq.A0a();
        c37107Hie.A0F = AbstractC36435HSq.A0Y();
        c37107Hie.A0G = AbstractC36435HSq.A0Y();
        PointF[] pointFArr = new PointF[7];
        int i = 0;
        do {
            pointFArr[i] = new PointF();
            i++;
        } while (i < 7);
        c37107Hie.A0M = pointFArr;
        PointF[] pointFArr2 = new PointF[7];
        int i2 = 0;
        do {
            pointFArr2[i2] = new PointF();
            i2++;
        } while (i2 < 7);
        c37107Hie.A0L = pointFArr2;
        c37107Hie.A0J = new float[16];
        c37107Hie.A0K = new float[12];
        Resources resources = context.getResources();
        c37107Hie.A04 = resources.getDimensionPixelOffset(2132344837);
        c37107Hie.A03 = AbstractC36436HSr.A0A(resources);
        c37107Hie.A05 = resources.getDimensionPixelSize(2132344911);
        int iA09 = AbstractC36436HSr.A09(resources);
        c37107Hie.A09 = iA09;
        c37107Hie.A08 = AbstractC36436HSr.A07(resources);
        c37107Hie.A07 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        Paint paint = c37107Hie.A0D;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        c37107Hie.A0D.setAntiAlias(true);
        c37107Hie.A0B.setStyle(style);
        float f = iA09;
        c37107Hie.A0B.setStrokeWidth(f);
        c37107Hie.A0B.setAntiAlias(true);
        Paint paint2 = c37107Hie.A0B;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        c37107Hie.A0C.setColor(context.getColor(C01872._name_removed__res_0x7f1802b1));
        c37107Hie.A0C.setStyle(style);
        c37107Hie.A0C.setStrokeWidth(f);
        c37107Hie.A0C.setAntiAlias(true);
        c37107Hie.A0C.setStrokeCap(cap);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190030);
        c37107Hie.A0E.setStyle(style);
        c37107Hie.A0E.setTextSize(dimensionPixelSize);
        Paint paint3 = c37107Hie.A0E;
        paint3.setTypeface(C43911wQ.A00(context, paint3.getTypeface(), C0RG.A00, C0RG.A0C));
        c37107Hie.A0E.getTextBounds("+1", 0, 2, c37107Hie.A0G);
        c37107Hie.A06 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
        c37107Hie.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190091);
        c37107Hie.onBoundsChange(AbstractC36436HSr.A0J(c37107Hie));
        ValueAnimator duration = ValueAnimator.ofInt(0, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS).setDuration(1200L);
        c37107Hie.A0A = duration;
        C36458HTw.A03(duration, c37107Hie, 52);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37107Hie;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        Reactor reactor;
        Reactor reactor2;
        ITM itm = (ITM) c1gb;
        ITM itm2 = (ITM) c1gb2;
        BTR btr = itm == null ? null : itm.A02;
        BTR btr2 = itm2 != null ? itm2.A02 : null;
        String str = null;
        String str2 = (btr == null || (reactor2 = (Reactor) btr.A00) == null) ? null : reactor2.A00;
        if (btr2 != null && (reactor = (Reactor) btr2.A00) != null) {
            str = reactor.A00;
        }
        return !C24750yX.areEqual(str2, str);
    }
}
