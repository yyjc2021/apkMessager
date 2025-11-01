package p000X;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import com.facebook.quicklog.QuickEventImpl;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.P3z, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51816P3z extends AbstractC882549g {
    public Context A00;
    public PowerManager A01;
    public C54051Qn7 A02;
    public C0GE A03;

    public static String A00(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            switch (i) {
                case 0:
                    return "NONE";
                case 1:
                    return "LIGHT";
                case 2:
                    return "MODERATE";
                case 3:
                    return "SEVERE";
                case 4:
                    return "CRITICAL";
                case 5:
                    return "EMERGENCY";
                case 6:
                    return "SHUTDOWN";
            }
        }
        return OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    }

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        PowerManager powerManager;
        C53480QJf c53480QJf = new C53480QJf();
        if (this.A02 == null) {
            this.A02 = new C54051Qn7();
        }
        if (this.A01 == null) {
            this.A01 = (PowerManager) this.A00.getSystemService("power");
        }
        c53480QJf.A00 = this.A02.A08(this.A00);
        c53480QJf.A01 = this.A02.A06();
        c53480QJf.A02 = this.A02.A07();
        if (Build.VERSION.SDK_INT >= 29 && (powerManager = this.A01) != null) {
            c53480QJf.A03 = powerManager.getCurrentThermalStatus();
        }
        return c53480QJf;
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C53480QJf c53480QJf = (C53480QJf) obj;
        C53480QJf c53480QJf2 = (C53480QJf) obj2;
        if (c53480QJf != null && c53480QJf2 != null) {
            C0GE c0ge = this.A03;
            if (c0ge == null) {
                c0ge = new C0GE();
                this.A03 = c0ge;
            }
            quickEventImpl.B04().A07("cpu_vendor", c0ge.A01);
            quickEventImpl.B04().A07("cpu_name", c0ge.A00);
            int i = c53480QJf.A00;
            if (i != Integer.MIN_VALUE) {
                quickEventImpl.B04().A02("battery_temp", i);
                quickEventImpl.B04().A02("battery_temp_inc", c53480QJf2.A00 - i);
            }
            int i2 = c53480QJf.A01;
            if (i2 != Integer.MIN_VALUE) {
                quickEventImpl.B04().A02("cpu_temp", i2);
                quickEventImpl.B04().A02("cpu_temp_inc", c53480QJf2.A01 - i2);
            }
            int i3 = c53480QJf.A02;
            if (i3 != Integer.MIN_VALUE) {
                quickEventImpl.B04().A02("gpu_temp", i3);
                quickEventImpl.B04().A02("gpu_temp_inc", c53480QJf2.A02 - i3);
            }
            quickEventImpl.B04().A07("thermal_status_start", A00(c53480QJf.A03));
            quickEventImpl.B04().A07("thermal_status_stop", A00(c53480QJf2.A03));
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "thermal_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 21;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C53480QJf.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A08;
    }
}
