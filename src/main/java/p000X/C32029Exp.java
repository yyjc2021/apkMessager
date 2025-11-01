package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.rtc.incall.impl.active.video.VideoControls;

/* renamed from: X.Exp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32029Exp extends AbstractC63432tz {
    public static final BTN A07 = new BTN(16, (Object) null, false);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC174368Cd A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BTN A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34175GAv A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C32029Exp() {
        super("LithoVideoControls");
        this.A01 = A07;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int i;
        VideoControls videoControls = (VideoControls) obj;
        boolean z = this.A05;
        boolean z2 = this.A06;
        boolean z3 = this.A04;
        BTN btn = this.A01;
        boolean z4 = this.A03;
        EnumC174368Cd enumC174368Cd = this.A00;
        C34175GAv c34175GAv = this.A02;
        C18O.A1N(videoControls, 1, btn);
        videoControls.A0U(z, z3, z4);
        videoControls.A05.setEnabled(z2);
        videoControls.A03 = btn;
        VideoControls.A00(videoControls);
        if (enumC174368Cd == null) {
            i = 2132032432;
        } else {
            int iOrdinal = enumC174368Cd.ordinal();
            if (iOrdinal != 0) {
                i = 2132032434;
                if (iOrdinal != 1) {
                }
            } else {
                i = 2132032433;
            }
        }
        videoControls.A02.setContentDescription(videoControls.getContext().getString(i));
        videoControls.A04 = c34175GAv;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C32029Exp c32029Exp = (C32029Exp) c1gb;
                C34175GAv c34175GAv = this.A02;
                C34175GAv c34175GAv2 = c32029Exp.A02;
                if (c34175GAv != null) {
                    if (c34175GAv.equals(c34175GAv2)) {
                    }
                } else if (c34175GAv2 != null) {
                    return false;
                }
                if (this.A03 == c32029Exp.A03) {
                    BTN btn = this.A01;
                    BTN btn2 = c32029Exp.A01;
                    if (btn != null) {
                        if (!btn.equals(btn2)) {
                            return false;
                        }
                    } else if (btn2 != null) {
                        return false;
                    }
                    EnumC174368Cd enumC174368Cd = this.A00;
                    EnumC174368Cd enumC174368Cd2 = c32029Exp.A00;
                    if (enumC174368Cd != null) {
                        if (!enumC174368Cd.equals(enumC174368Cd2)) {
                            return false;
                        }
                    } else if (enumC174368Cd2 != null) {
                        return false;
                    }
                    if (this.A04 != c32029Exp.A04 || this.A05 != c32029Exp.A05 || this.A06 != c32029Exp.A06) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new VideoControls(context, null, 0);
    }
}
