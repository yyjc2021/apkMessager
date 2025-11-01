package p000X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* loaded from: classes8.dex */
public class HTD {
    public DisplayMetrics A00;
    public DisplayMetrics A01;
    public DisplayMetrics A02;
    public DisplayMetrics A03;
    public Display A04;
    public final Context A05;

    public HTD(Context context) {
        this.A05 = context;
        A01(this, true);
    }

    public static int A01(HTD htd, boolean z) {
        if (htd.A04 == null) {
            htd.A04 = ((WindowManager) htd.A05.getSystemService("window")).getDefaultDisplay();
        }
        int iA04 = AbstractC22358AkJ.A04(htd.A05);
        DisplayMetrics displayMetrics = iA04 == 1 ? htd.A02 : htd.A00;
        if (htd.A04 != null && (z || displayMetrics == null)) {
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            Display display = htd.A04;
            AnonymousClass066.A00(display);
            display.getMetrics(displayMetrics2);
            DisplayMetrics displayMetrics3 = new DisplayMetrics();
            htd.A04.getRealMetrics(displayMetrics3);
            if (iA04 != 1) {
                htd.A01 = displayMetrics3;
                htd.A00 = displayMetrics2;
                return iA04;
            }
            int i = displayMetrics2.widthPixels;
            int i2 = displayMetrics2.heightPixels;
            if (i > i2) {
                displayMetrics2.widthPixels = i2;
                displayMetrics2.heightPixels = i;
                i2 = i;
            }
            int i3 = displayMetrics3.widthPixels;
            if (i3 > i2) {
                displayMetrics3.widthPixels = displayMetrics3.heightPixels;
                displayMetrics3.heightPixels = i3;
            }
            htd.A03 = displayMetrics3;
            htd.A02 = displayMetrics2;
        }
        return iA04;
    }

    public synchronized float A02() {
        return (A01(this, false) == 1 ? this.A02 : this.A00).density;
    }

    public synchronized int A03() {
        return (A01(this, false) == 1 ? this.A03 : this.A01).heightPixels;
    }

    public synchronized int A04() {
        return (A01(this, false) == 1 ? this.A03 : this.A01).widthPixels;
    }

    public synchronized int A05() {
        return (A01(this, false) == 1 ? this.A02 : this.A00).heightPixels;
    }

    public synchronized int A06() {
        return Math.max(A07(), A05());
    }

    public synchronized int A07() {
        return (A01(this, false) == 1 ? this.A02 : this.A00).widthPixels;
    }

    public synchronized int A08() {
        return Math.min(A07(), A05());
    }
}
