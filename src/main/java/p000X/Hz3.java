package p000X;

import java.util.Arrays;
import java.util.TimerTask;

/* loaded from: classes8.dex */
public final class Hz3 extends HTj {
    public int A00;
    public TimerTask A01;

    public final C7n7 A07() {
        C7n7 c7n7 = (C7n7) A02((this.A00 + 1) % ((HTi) this).A04.length);
        if (c7n7 != null) {
            return c7n7;
        }
        throw AnonymousClass001.A0O();
    }

    public final void A08() {
        int i = this.A00;
        int length = ((HTi) this).A04.length;
        int i2 = ((i - 1) + length) % length;
        int i3 = (i + 1) % length;
        ((HTj) this).A02++;
        ((HTj) this).A03 = 0;
        boolean[] zArr = this.A0A;
        int i4 = i3 + 1;
        Arrays.fill(zArr, 0, i4, true);
        Arrays.fill(zArr, i4, this.A0C.length, false);
        invalidateSelf();
        zArr[i2] = false;
        this.A08[i2] = 0;
        invalidateSelf();
        A04();
        this.A00 = i3;
    }
}
