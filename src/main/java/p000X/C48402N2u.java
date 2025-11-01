package p000X;

import android.app.Notification;

/* renamed from: X.N2u, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48402N2u {
    public final int A00;
    public final int A01;
    public final Notification A02;

    public C48402N2u(int notificationId, Notification notification, int foregroundServiceType) {
        this.A01 = notificationId;
        this.A02 = notification;
        this.A00 = foregroundServiceType;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        C48402N2u c48402N2u = (C48402N2u) o;
        if (this.A01 == c48402N2u.A01 && this.A00 == c48402N2u.A00) {
            return this.A02.equals(c48402N2u.A02);
        }
        return false;
    }

    public int hashCode() {
        return C18N.A07(this.A02, ((this.A01 * 31) + this.A00) * 31);
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("ForegroundInfo{");
        sbA0o.append("mNotificationId=");
        sbA0o.append(this.A01);
        sbA0o.append(", mForegroundServiceType=");
        sbA0o.append(this.A00);
        sbA0o.append(", mNotification=");
        sbA0o.append(this.A02);
        return AnonymousClass001.A0f(sbA0o);
    }
}
