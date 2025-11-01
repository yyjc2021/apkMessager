package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S6P extends AbstractC57097Sdo {
    public final int A00;
    public final long A01;

    public S6P(long j) {
        super.A00 = Build.VERSION.SDK_INT >= 29 ? AbstractC57394SmY.A00(j) : new PorterDuffColorFilter(TSS.A01(j), PorterDuff.Mode.SRC_IN);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = j;
        this.A00 = 5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof S6P) {
                long j = this.A01;
                S6P s6p = (S6P) obj;
                long j2 = s6p.A01;
                long j3 = TVs.A01;
                if (j != j2 || this.A00 != s6p.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A01;
        long j2 = TVs.A01;
        return AbstractC22358AkJ.A03(j) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BlendModeColorFilter(color=");
        AbstractC56225RyY.A18(this.A01, sbA0k);
        sbA0k.append(", blendMode=");
        return AnonymousClass001.A0a(AbstractC57393SmX.A00(this.A00), sbA0k);
    }
}
