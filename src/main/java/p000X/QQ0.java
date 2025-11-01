package p000X;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes10.dex */
public final class QQ0 {
    public int A00;
    public Class A01;
    public String A02;
    public Method A03;
    public ThreadMode A04;
    public boolean A05;

    private synchronized void A00() {
        if (this.A02 == null) {
            StringBuilder sbA0l = AnonymousClass001.A0l(64);
            Method method = this.A03;
            sbA0l.append(method.getDeclaringClass().getName());
            sbA0l.append('#');
            sbA0l.append(method.getName());
            sbA0l.append('(');
            this.A02 = AnonymousClass001.A0e(this.A01.getName(), sbA0l);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof QQ0)) {
            return false;
        }
        A00();
        QQ0 qq0 = (QQ0) obj;
        qq0.A00();
        return this.A02.equals(qq0.A02);
    }

    public int hashCode() {
        return this.A03.hashCode();
    }
}
