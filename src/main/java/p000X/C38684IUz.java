package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.ReactionMetaData;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.UserKey;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38684IUz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Animator.AnimatorListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ReactionMetaData A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C183978l9 A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C38684IUz() {
        super("ReactionsAnimation");
    }

    public static C38327IHc A05(C41681s6 c41681s6) {
        C38684IUz c38684IUz = new C38684IUz();
        C38327IHc c38327IHc = new C38327IHc(c38684IUz, c41681s6, 0, 0);
        c38327IHc.A03 = new String[]{"animatorListener", "colorStrategy", "fbUserSession", "hasUserReacted", "reactionPendingAnimation"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c38327IHc.A02 = bitSetA1D;
        c38327IHc.A01 = c38684IUz;
        c38327IHc.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38327IHc;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWP();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException {
        ValueAnimator valueAnimator;
        IWP iwp = (IWP) AbstractC165617oR.A0K(c41681s6);
        C37108Hif c37108Hif = (C37108Hif) obj;
        FbUserSession fbUserSession = this.A01;
        C183978l9 c183978l9 = this.A03;
        Animator.AnimatorListener animatorListener = this.A00;
        ReactionMetaData reactionMetaData = this.A02;
        boolean z = this.A04;
        C37120Hir c37120Hir = iwp.A00;
        UserKey userKey = iwp.A01;
        AbstractC22363AkO.A1U(c37108Hif, fbUserSession, c183978l9, animatorListener);
        AbstractC22361AkM.A0z(5, reactionMetaData, c37120Hir, userKey);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iB8n = c183978l9.B8n(contextA00, C0RG.A00, z);
        c37108Hif.A0D.setColor(iB8n);
        c37108Hif.A0B.setColor(iB8n);
        c37108Hif.invalidateSelf();
        c37108Hif.A0E.setColor(0);
        c37108Hif.invalidateSelf();
        UserKey userKey2 = reactionMetaData.A00;
        if (userKey2 == userKey) {
            Drawable drawableA00 = c37108Hif.A0J.A00(fbUserSession, reactionMetaData.A03);
            if (drawableA00 != null) {
                Drawable drawableMutate = drawableA00.mutate();
                c37108Hif.A0I = drawableMutate;
                drawableMutate.setAlpha(c37108Hif.A02);
            }
            valueAnimator = c37108Hif.A0A;
            if (valueAnimator.isStarted()) {
                valueAnimator.addListener(animatorListener);
                C0ID.A00(valueAnimator);
                return;
            }
            return;
        }
        int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190061);
        String str = reactionMetaData.A03;
        c37120Hir.A02 = contextA00;
        C53472Zx c53472Zx = c37120Hir.A07;
        c53472Zx.A09(contextA00, null, null, C53612aB.A0C, null, 0.0f, dimensionPixelSize, C53472Zx.A0U, true, false);
        c53472Zx.A0B(C53512a1.A02(userKey2));
        c53472Zx.A0D = new KH7(c37120Hir, 1);
        c37120Hir.A00 = AbstractC36436HSr.A07(c37120Hir.A02.getResources());
        c37120Hir.A01 = AbstractC165627oS.A04(c37120Hir.A02);
        Paint paintA0U = AbstractC36435HSq.A0U();
        c37120Hir.A03 = paintA0U;
        paintA0U.setStyle(Paint.Style.FILL_AND_STROKE);
        c37120Hir.A03.setAntiAlias(true);
        c37120Hir.A03.setColor(-1);
        c37120Hir.A03.setStrokeWidth(c37120Hir.A00);
        c37120Hir.A04 = c37120Hir.A06.A00(fbUserSession, str);
        c37120Hir.Bpd();
        c37108Hif.A0I = c37120Hir;
        c37120Hir.setCallback(c37108Hif);
        c37108Hif.invalidateSelf();
        valueAnimator = c37108Hif.A0A;
        if (valueAnimator.isStarted()) {
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37120Hir c37120Hir = ((IWP) AbstractC165617oR.A0K(c41681s6)).A00;
        C18P.A1I(obj, c37120Hir);
        c37120Hir.C0D();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWP iwp = (IWP) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        Object objA13 = AbstractC165607oQ.A13(c41681s6.A0C, 114830);
        Object objA1B = ECF.A1B();
        if (objA13 != null) {
            iwp.A00 = (C37120Hir) objA13;
        }
        if (objA1B != null) {
            iwp.A01 = (UserKey) objA1B;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38684IUz c38684IUz = (C38684IUz) c1gb;
                Animator.AnimatorListener animatorListener = this.A00;
                Animator.AnimatorListener animatorListener2 = c38684IUz.A00;
                if (animatorListener != null) {
                    if (animatorListener.equals(animatorListener2)) {
                    }
                } else if (animatorListener2 != null) {
                    return false;
                }
                C183978l9 c183978l9 = this.A03;
                C183978l9 c183978l92 = c38684IUz.A03;
                if (c183978l9 != null) {
                    if (!c183978l9.equals(c183978l92)) {
                        return false;
                    }
                } else if (c183978l92 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c38684IUz.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A04 == c38684IUz.A04) {
                    ReactionMetaData reactionMetaData = this.A02;
                    ReactionMetaData reactionMetaData2 = c38684IUz.A02;
                    if (reactionMetaData != null) {
                        if (!reactionMetaData.equals(reactionMetaData2)) {
                            return false;
                        }
                    } else if (reactionMetaData2 != null) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(599);
        Context applicationContext = context.getApplicationContext();
        AbstractC272018e.A0F(c4mp);
        try {
            C37108Hif c37108Hif = new C37108Hif();
            c37108Hif.A0J = (C184108lM) AbstractC272018e.A05(115226);
            Paint paintA0U = AbstractC36435HSq.A0U();
            c37108Hif.A0D = paintA0U;
            Paint paintA0U2 = AbstractC36435HSq.A0U();
            c37108Hif.A0B = paintA0U2;
            Paint paintA0U3 = AbstractC36435HSq.A0U();
            c37108Hif.A0C = paintA0U3;
            Paint paintA0U4 = AbstractC36435HSq.A0U();
            c37108Hif.A0E = paintA0U4;
            c37108Hif.A0H = AbstractC36435HSq.A0a();
            c37108Hif.A0F = AbstractC36435HSq.A0Y();
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            c37108Hif.A0G = rectA0Y;
            c37108Hif.A0N = new PointF[7];
            c37108Hif.A0M = new PointF[7];
            c37108Hif.A0K = new float[16];
            c37108Hif.A0L = new float[12];
            Resources resources = applicationContext.getResources();
            c37108Hif.A04 = resources.getDimensionPixelOffset(2132344837);
            c37108Hif.A03 = AbstractC36436HSr.A0A(resources);
            c37108Hif.A05 = resources.getDimensionPixelSize(2132344911);
            int iA09 = AbstractC36436HSr.A09(resources);
            c37108Hif.A09 = iA09;
            c37108Hif.A08 = AbstractC36436HSr.A07(resources);
            c37108Hif.A07 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
            Paint.Style style = Paint.Style.FILL;
            paintA0U.setStyle(style);
            paintA0U.setAntiAlias(true);
            paintA0U2.setStyle(style);
            float f = iA09;
            paintA0U2.setStrokeWidth(f);
            paintA0U2.setAntiAlias(true);
            Paint.Cap cap = Paint.Cap.ROUND;
            paintA0U2.setStrokeCap(cap);
            AbstractC36436HSr.A0w(applicationContext, paintA0U3, C01872._name_removed__res_0x7f1802b1);
            paintA0U3.setStyle(style);
            paintA0U3.setStrokeWidth(f);
            paintA0U3.setAntiAlias(true);
            paintA0U3.setStrokeCap(cap);
            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190030);
            paintA0U4.setColor(-1);
            paintA0U4.setStyle(style);
            paintA0U4.setTextSize(dimensionPixelSize);
            paintA0U4.setTypeface(C43911wQ.A00(applicationContext, paintA0U4.getTypeface(), C0RG.A00, C0RG.A0C));
            paintA0U4.getTextBounds("+1", 0, 2, rectA0Y);
            c37108Hif.A06 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002c);
            c37108Hif.A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190091);
            c37108Hif.onBoundsChange(c37108Hif.getBounds());
            c37108Hif.setCallback(null);
            ValueAnimator duration = ValueAnimator.ofInt(0, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS).setDuration(1200L);
            c37108Hif.A0A = duration;
            C36458HTw.A03(duration, c37108Hif, 25);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37108Hif;
        } finally {
            AbstractC272018e.A0D();
        }
    }
}
