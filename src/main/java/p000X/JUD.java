package p000X;

import android.view.View;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;

/* loaded from: classes8.dex */
public final class JUD {
    public C2D2 A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final View A04;
    public final MontageBackgroundColor A05;
    public final Boolean A06;
    public final boolean A07;

    public JUD(J6J j6j) {
        C2D2 c2d2 = null;
        C2D2 c2d22 = j6j.A04;
        if (c2d22 != null) {
            try {
                C2D2 c2d2A08 = c2d22.A08();
                C2D2.A04(j6j.A04);
                j6j.A04 = null;
                c2d2 = c2d2A08;
            } catch (Throwable th) {
                C2D2.A04(j6j.A04);
                j6j.A04 = null;
                throw th;
            }
        }
        this.A00 = c2d2;
        this.A04 = j6j.A03;
        this.A03 = j6j.A02;
        this.A01 = j6j.A00;
        this.A05 = j6j.A05;
        this.A06 = j6j.A06;
        this.A02 = j6j.A01;
        this.A07 = j6j.A07;
    }
}
