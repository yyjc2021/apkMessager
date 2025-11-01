package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.IUn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38672IUn extends AbstractC63432tz {
    public static final MigColorScheme A03 = LightColorScheme.A00();
    public C89744Gn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47742MnR A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    public C38672IUn() {
        super("CountrySpinnerComponent");
        this.A02 = A03;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        AbstractC36439HSu.A1D(new C37348HoR(c41681s6.A0C), c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        MigColorScheme migColorScheme = this.A02;
        C47742MnR c47742MnR = this.A01;
        C37348HoR c37348HoR = (C37348HoR) ((View) obj);
        c37348HoR.A01 = migColorScheme.B7S();
        C1GB c1gb = c41681s6.A02;
        c37348HoR.A02 = c1gb == null ? null : ((C38672IUn) c1gb).A00;
        c37348HoR.setOnItemSelectedListener(c37348HoR.A08);
        if (c37348HoR.A00 != 2132672565) {
            c37348HoR.A00 = C01932._name_removed__res_0x7f1e0035;
            C37348HoR.A00(c37348HoR.getContext(), c37348HoR);
        }
        c37348HoR.A03 = c47742MnR;
        c37348HoR.A01(c47742MnR.A00);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37348HoR c37348HoR = (C37348HoR) ((View) obj);
        c37348HoR.setOnItemSelectedListener(null);
        c37348HoR.A02 = null;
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
                C38672IUn c38672IUn = (C38672IUn) c1gb;
                MigColorScheme migColorScheme = this.A02;
                MigColorScheme migColorScheme2 = c38672IUn.A02;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                C47742MnR c47742MnR = this.A01;
                C47742MnR c47742MnR2 = c38672IUn.A01;
                if (c47742MnR != null) {
                    if (!c47742MnR.equals(c47742MnR2)) {
                        return false;
                    }
                } else if (c47742MnR2 != null) {
                    return false;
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
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C37348HoR c37348HoR = new C37348HoR(context);
        c37348HoR.setBackgroundResource(R.color.transparent);
        return c37348HoR;
    }
}
