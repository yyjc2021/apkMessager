package p000X;

import java.io.Serializable;

/* renamed from: X.TsJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59555TsJ implements Serializable {
    public static final long serialVersionUID = -8759979445933046293L;

    /* renamed from: e */
    public Throwable f3425e;

    public boolean equals(Object obj) {
        if (!(obj instanceof C59555TsJ)) {
            return false;
        }
        Throwable th = this.f3425e;
        Throwable th2 = ((C59555TsJ) obj).f3425e;
        if (th != th2) {
            return th != null && th.equals(th2);
        }
        return true;
    }

    public int hashCode() {
        return this.f3425e.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NotificationLite.Error[");
        sbA0k.append(this.f3425e);
        return AnonymousClass001.A0e("]", sbA0k);
    }
}
