package p000X;

import android.media.metrics.LogSessionId;
import android.os.Build;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QQp {
    public static final QQp A03;
    public C53411QGc A00;
    public Object A01;
    public String A02;

    static {
        QQp qQp = new QQp();
        qQp.A02 = "";
        qQp.A00 = Build.VERSION.SDK_INT >= 31 ? new C53411QGc() : null;
        qQp.A01 = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = qQp;
    }

    public synchronized LogSessionId A00() {
        C53411QGc c53411QGc;
        c53411QGc = this.A00;
        AbstractC116205dI.A01(c53411QGc);
        return c53411QGc.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QQp) {
                QQp qQp = (QQp) obj;
                if (!AbstractC57752iI.A00(this.A02, qQp.A02) || !AbstractC57752iI.A00(this.A00, qQp.A00) || !AbstractC57752iI.A00(this.A01, qQp.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36437HSs.A0M(this.A02, this.A00, this.A01);
    }
}
