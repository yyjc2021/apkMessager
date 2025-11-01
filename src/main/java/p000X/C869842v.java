package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.42v */
/* loaded from: classes3.dex */
public final class C869842v extends AbstractC63432tz {
    public static final EnumC53392Zp A07 = EnumC53392Zp.A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53392Zp A06;

    @NeverInline
    public C869842v() {
        super("Ring");
        this.A00 = -1;
        this.A06 = A07;
        this.A02 = -1;
        this.A03 = 0;
        this.A04 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C870042x();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
        AbstractC53732aN.A04(c44301x5, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Shader linearGradient;
        if (c41681s6.A05 == null) {
            c41681s6.A0I();
        }
        AnonymousClass438 anonymousClass438 = (AnonymousClass438) obj;
        EnumC53392Zp enumC53392Zp = this.A06;
        int i = this.A01;
        int iA00 = this.A02;
        int iA002 = this.A00;
        int i2 = this.A03;
        int i3 = this.A04;
        C24750yX.A0G(anonymousClass438, 1);
        C24750yX.A0G(enumC53392Zp, 2);
        if (enumC53392Zp == EnumC53392Zp.A02 && i == 0) {
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            if (iA002 == -1) {
                iA002 = C0CS.A00(context, 2.0f);
            }
            float f = iA002;
            int iA003 = iA00;
            if (iA00 == -1) {
                iA003 = C0CS.A00(context, 2.0f);
            }
            float f2 = iA003;
            float f3 = (f / 2.0f) - (f2 / 2.0f);
            float fSqrt = f3 - (f3 / ((float) Math.sqrt(2.0d)));
            RectF rectF = anonymousClass438.A05;
            linearGradient = new RadialGradient(rectF.left + fSqrt, rectF.bottom - fSqrt, (f3 + f2) * 2.0f, new int[]{Color.parseColor("#0099FF"), Color.parseColor("#A033FF"), Color.parseColor("#FF5280"), Color.parseColor("#FF7061")}, new float[]{0.0f, 0.61f, 0.93f, 1.0f}, Shader.TileMode.CLAMP);
        } else {
            if (enumC53392Zp != EnumC53392Zp.A03 || i != 0) {
                Paint paint = anonymousClass438.A04;
                if (paint.getColor() != i) {
                    paint.setColor(i);
                    anonymousClass438.invalidateSelf();
                }
                Context context2 = c41681s6.A0C;
                C24750yX.A0C(context2);
                if (iA00 == -1) {
                    iA00 = C0CS.A00(context2, 2.0f);
                }
                anonymousClass438.A01(iA00);
                if (anonymousClass438.A01 != i2) {
                    anonymousClass438.A01 = i2;
                    anonymousClass438.invalidateSelf();
                }
                if (anonymousClass438.A02 == i3) {
                    anonymousClass438.A02 = i3;
                    anonymousClass438.invalidateSelf();
                    return;
                }
                return;
            }
            Context context3 = c41681s6.A0C;
            C24750yX.A0C(context3);
            if (iA002 == -1) {
                iA002 = C0CS.A00(context3, 2.0f);
            }
            float f4 = iA002;
            if (iA00 == -1) {
                C0CS.A00(context3, 2.0f);
            }
            double dCos = Math.cos(0.6108652381980153d);
            double dSin = Math.sin(0.6108652381980153d);
            float[] fArr = {(float) (0.5d - (dCos * 0.75d)), (float) ((dSin * 0.75d) + 0.5d)};
            float f5 = (float) (0.5d - (dSin * 0.7d));
            linearGradient = new LinearGradient(fArr[0] * f4, f4 * fArr[1], f4 * new float[]{(float) ((dCos * 0.7d) + 0.5d), f5}[0], f4 * f5, new int[]{Color.parseColor("#FFD600"), Color.parseColor("#FF7A00"), Color.parseColor("#FF0169"), Color.parseColor("#D300C5")}, new float[]{0.1435f, 0.3779f, 0.6071f, 0.831f}, Shader.TileMode.CLAMP);
        }
        Paint paint2 = anonymousClass438.A04;
        paint2.setShader(linearGradient);
        paint2.setAlpha(255);
        anonymousClass438.invalidateSelf();
        Context context22 = c41681s6.A0C;
        C24750yX.A0C(context22);
        if (iA00 == -1) {
        }
        anonymousClass438.A01(iA00);
        if (anonymousClass438.A01 != i2) {
        }
        if (anonymousClass438.A02 == i3) {
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(obj, 1);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AnonymousClass438 anonymousClass438 = (AnonymousClass438) obj;
        C24750yX.A0G(anonymousClass438, 1);
        anonymousClass438.A04.setShader(null);
        anonymousClass438.invalidateSelf();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C870042x) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C869842v c869842v = (C869842v) c1gb;
                if (this.A00 == c869842v.A00) {
                    FbUserSession fbUserSession = this.A05;
                    FbUserSession fbUserSession2 = c869842v.A05;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A01 == c869842v.A01) {
                        EnumC53392Zp enumC53392Zp = this.A06;
                        EnumC53392Zp enumC53392Zp2 = c869842v.A06;
                        if (enumC53392Zp != null) {
                            if (!enumC53392Zp.equals(enumC53392Zp2)) {
                                return false;
                            }
                        } else if (enumC53392Zp2 != null) {
                            return false;
                        }
                        if (this.A02 != c869842v.A02 || this.A03 != c869842v.A03 || this.A04 != c869842v.A04) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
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
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new AnonymousClass438();
    }
}
