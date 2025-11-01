package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.0P3 */
/* loaded from: classes.dex */
public final class C0P3 {
    public long A00 = 0;
    public long A01 = 0;
    public Integer A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0P3 c0p3 = (C0P3) obj;
                if (this.A00 != c0p3.A00 || this.A01 != c0p3.A01 || this.A02 != c0p3.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public void A00(C0P3 c0p3) {
        this.A02 = c0p3.A02;
        this.A00 = c0p3.A00;
        this.A01 = c0p3.A01;
    }

    public void A01(C0P3 c0p3, C0P3 c0p32) {
        if (c0p3 == null) {
            c0p32.A00(this);
            return;
        }
        if (c0p3.A02 != this.A02) {
            AbstractC09940Nm.A00("AppWakeupMetrics", AbstractC10760Rg.A0L(c0p3, "Sum only allowed for similar wakeups: ", toString(), ", "), null);
        }
        c0p32.A02 = this.A02;
        c0p32.A00 = this.A00 + c0p3.A00;
        c0p32.A01 = this.A01 + c0p3.A01;
    }

    public int hashCode() {
        Integer num = this.A02;
        return AnonymousClass002.A02(this.A01, AnonymousClass002.A01(this.A00, (num != null ? AbstractC14590dr.A00(num).hashCode() + num.intValue() : 0) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{reason=");
        Integer num = this.A02;
        sbA0k.append(num != null ? AbstractC14590dr.A00(num) : StrictModeDI.empty);
        sbA0k.append(", count=");
        sbA0k.append(this.A00);
        sbA0k.append(", wakeupTimeMs=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e("}", sbA0k);
    }
}
