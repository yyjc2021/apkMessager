package p000X;

import android.app.Notification;

/* renamed from: X.NcP, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48868NcP implements OR8 {
    public int A00;
    public Notification A01;
    public String A02;
    public String A03;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("NotifyTask[");
        sbA0o.append("packageName:");
        sbA0o.append(this.A02);
        sbA0o.append(", id:");
        sbA0o.append(this.A00);
        sbA0o.append(", tag:");
        sbA0o.append(this.A03);
        return AnonymousClass001.A0e("]", sbA0o);
    }
}
