package p000X;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.WindowManager;

/* renamed from: X.OlC, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51160OlC {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public boolean A08;
    public final WindowManager A09;
    public final C51161OlD A0A;
    public final ChoreographerFrameCallbackC51156Ol8 A0B;

    public C51160OlC(Context context) {
        if (context != null) {
            WindowManager windowManagerA0X = AbstractC50864Ofz.A0X(context);
            this.A09 = windowManagerA0X;
            if (windowManagerA0X != null) {
                DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
                this.A0A = displayManager == null ? null : new C51161OlD(displayManager, this);
                this.A0B = ChoreographerFrameCallbackC51156Ol8.A05;
            }
            this.A06 = -9223372036854775807L;
            this.A07 = -9223372036854775807L;
        }
        this.A09 = null;
        this.A0A = null;
        this.A0B = null;
        this.A06 = -9223372036854775807L;
        this.A07 = -9223372036854775807L;
    }

    public static void A00(C51160OlC c51160OlC) {
        if (c51160OlC.A09.getDefaultDisplay() != null) {
            long refreshRate = (long) (1.0E9d / r0.getRefreshRate());
            c51160OlC.A06 = refreshRate;
            c51160OlC.A07 = (refreshRate * 80) / 100;
        }
    }

    public C51160OlC() {
        this(null);
    }
}
