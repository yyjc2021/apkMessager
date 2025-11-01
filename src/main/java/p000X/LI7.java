package p000X;

import android.os.CountDownTimer;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes9.dex */
public final class LI7 extends CountDownTimer {

    /* renamed from: $t */
    public final int f2708$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LI7(Object obj, long j, int i) {
        super(j, 1000L);
        this.f2708$t = i;
        this.A00 = obj;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        if (this.f2708$t != 0) {
            NMD nmd = (NMD) this.A00;
            nmd.A08 = true;
            nmd.A07();
        } else {
            C45009LJr c45009LJr = (C45009LJr) this.A00;
            AbstractC36438HSt.A1A(c45009LJr.A03);
            c45009LJr.setVisibility(8);
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        if (this.f2708$t == 0) {
            long jA07 = AbstractC93734aB.A07(j);
            long j2 = jA07 / 60;
            long j3 = jA07 - (60 * j2);
            C45009LJr c45009LJr = (C45009LJr) this.A00;
            String str = c45009LJr.A05;
            if (str != null) {
                c45009LJr.setText(str.replace("%1$s", StringFormatUtil.formatStrLocaleSafe(AbstractC93724aA.A00(221), Long.valueOf(j2), Long.valueOf(j3))));
            }
        }
    }
}
