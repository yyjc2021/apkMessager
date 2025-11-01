package p000X;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes7.dex */
public final class GB6 {
    public int A00;
    public int A01;
    public int A02;
    public PendingIntent A03;
    public PendingIntent A04;
    public IconCompat A05;
    public String A06;

    @Deprecated
    public GB6() {
    }

    public C5VF A00() {
        String str = this.A06;
        if (str == null) {
            if (this.A04 == null) {
                throw AnonymousClass001.A0R("Must supply pending intent or shortcut to bubble");
            }
            if (this.A05 == null) {
                throw AnonymousClass001.A0R("Must supply an icon or shortcut for the bubble");
            }
        }
        PendingIntent pendingIntent = this.A04;
        PendingIntent pendingIntent2 = this.A03;
        IconCompat iconCompat = this.A05;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        C5VF c5vf = new C5VF();
        c5vf.A04 = pendingIntent;
        c5vf.A05 = iconCompat;
        c5vf.A00 = i;
        c5vf.A01 = i2;
        c5vf.A03 = pendingIntent2;
        c5vf.A02 = i3;
        c5vf.A06 = str;
        c5vf.A02 = i3;
        return c5vf;
    }
}
