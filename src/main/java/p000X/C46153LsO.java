package p000X;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46153LsO extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A05;

    public C46153LsO() {
        super("CountDownComponent");
    }

    public static LrZ A05(C41681s6 c41681s6) {
        C46153LsO c46153LsO = new C46153LsO();
        LrZ lrZ = new LrZ(c46153LsO, c41681s6, 0, 0);
        lrZ.A03 = new String[]{"buttonText", "colorScheme", "countDownText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        lrZ.A02 = bitSetA1D;
        lrZ.A01 = c46153LsO;
        lrZ.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lrZ;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = C0CS.A00(c41681s6.A0C, 40.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C45009LJr c45009LJr = (C45009LJr) AbstractC36436HSr.A0N(viewGroup);
        LJP ljp = (LJP) viewGroup.getChildAt(1);
        CountDownTimer countDownTimer = c45009LJr.A02;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            c45009LJr.A02 = null;
        }
        InterfaceC17960lN interfaceC17960lN = c45009LJr.A04;
        if (interfaceC17960lN == null || c45009LJr.A05 == null) {
            AbstractC36438HSt.A1A(c45009LJr.A03);
            c45009LJr.setVisibility(8);
        } else {
            long jNow = (c45009LJr.A01 + c45009LJr.A00) - interfaceC17960lN.now();
            if (jNow > 0) {
                AbstractC93754aD.A17(c45009LJr.A03);
                c45009LJr.setVisibility(0);
                c45009LJr.A02 = new LI7(c45009LJr, jNow, 0).start();
            }
        }
        C1GB c1gb = c41681s6.A02;
        ljp.A00 = c1gb == null ? null : ((C46153LsO) c1gb).A02;
        ljp.setOnClickListener(ViewOnClickListenerC48818NbV.A00(ljp, 51));
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        MigColorScheme migColorScheme = this.A03;
        String str = this.A05;
        String str2 = this.A04;
        long j = this.A01;
        long j2 = this.A00;
        InterfaceC17960lN interfaceC17960lNA09 = ECH.A09();
        C45009LJr c45009LJr = (C45009LJr) AbstractC36436HSr.A0N(viewGroup);
        c45009LJr.A05 = str;
        c45009LJr.A04 = interfaceC17960lNA09;
        c45009LJr.A01 = j;
        c45009LJr.A00 = j2;
        C2IH c2ih = C2IH.A05;
        c45009LJr.setTextSize(2, c2ih.textSizeSp);
        ECG.A1B(c45009LJr, migColorScheme);
        C2I4 c2i4 = C2I4.A03;
        Context context = c41681s6.A0C;
        c45009LJr.setTypeface(c2i4.A00(context));
        TextView textView = (TextView) viewGroup.getChildAt(1);
        textView.setBackgroundResource(C01903.mig_button_flat_background);
        textView.setText(str2);
        textView.setTextSize(2, c2ih.textSizeSp);
        ECG.A1B(textView, migColorScheme);
        textView.setTypeface(c2i4.A00(context));
        c45009LJr.A03 = textView;
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C45009LJr c45009LJr = (C45009LJr) AbstractC36436HSr.A0N(viewGroup);
        LJP ljp = (LJP) viewGroup.getChildAt(1);
        CountDownTimer countDownTimer = c45009LJr.A02;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            c45009LJr.A02 = null;
        }
        ljp.A00 = null;
        ljp.setOnClickListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C46153LsO c46153LsO = (C46153LsO) c1gb;
                String str = this.A04;
                String str2 = c46153LsO.A04;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c46153LsO.A03;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                if (this.A00 == c46153LsO.A00 && this.A01 == c46153LsO.A01) {
                    String str3 = this.A05;
                    String str4 = c46153LsO.A05;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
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
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        C45009LJr c45009LJr = new C45009LJr(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(c45009LJr, layoutParams);
        LJP ljp = new LJP(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        relativeLayout.addView(ljp, layoutParams2);
        return relativeLayout;
    }
}
