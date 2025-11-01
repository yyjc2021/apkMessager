package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.6Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C131596Hk {
    public static final Rect A0A = new Rect();
    public int A00;
    public Handler A01;
    public HandlerThread A02;
    public boolean A03;
    public boolean A04;
    public int A05;
    public int A06;
    public boolean A07;
    public final int A08;
    public final C131606Hl A09;

    public C131596Hk(Context context, C131606Hl c131606Hl, boolean z) throws Resources.NotFoundException {
        C24750yX.A0G(c131606Hl, 2);
        Resources resources = context.getResources();
        this.A09 = c131606Hl;
        this.A06 = resources.getConfiguration().orientation;
        this.A08 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
        if (z && !this.A03) {
            this.A03 = true;
            HandlerThread handlerThread = new HandlerThread("SoftInputDetectorNoDi");
            AbstractC11190Tg.A00(handlerThread);
            this.A02 = handlerThread;
            handlerThread.start();
            HandlerThread handlerThread2 = this.A02;
            C24750yX.A0F(handlerThread2);
            this.A01 = new Handler(handlerThread2.getLooper());
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070015);
        A00(context);
        this.A00 = dimensionPixelSize;
    }

    public static final int A00(Context context) {
        int i = context.getResources().getDisplayMetrics().heightPixels;
        if (Build.VERSION.SDK_INT < 35 || context.getApplicationInfo().targetSdkVersion < 35) {
            return i;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        if (windowManager == null) {
            throw AnonymousClass001.A0O();
        }
        WindowMetrics maximumWindowMetrics = windowManager.getMaximumWindowMetrics();
        C24750yX.A0C(maximumWindowMetrics);
        Insets insets = maximumWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        C24750yX.A0C(insets);
        return (i - insets.bottom) - insets.top;
    }

    public static final void A01(View view, C131596Hk c131596Hk, int i, boolean z) throws Resources.NotFoundException {
        Resources resources = view.getResources();
        int i2 = resources.getConfiguration().orientation;
        if (i2 != c131596Hk.A06) {
            c131596Hk.A06 = i2;
            Context contextA0B = AbstractC93734aB.A0B(view);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070015);
            A00(contextA0B);
            c131596Hk.A00 = dimensionPixelSize;
        }
        int size = View.MeasureSpec.getSize(i);
        if (size != c131596Hk.A05 || c131596Hk.A07 || z) {
            Rect rect = A0A;
            view.getWindowVisibleDisplayFrame(rect);
            if (rect.bottom <= 0) {
                c131596Hk.A04 = false;
                return;
            }
            c131596Hk.A05 = size;
            c131596Hk.A07 = size > rect.height();
            Context context = view.getContext();
            C24750yX.A0C(context);
            int iA00 = (rect.top + A00(context)) - rect.bottom;
            boolean z2 = iA00 > c131596Hk.A08;
            c131596Hk.A04 = z2;
            if (z2) {
                c131596Hk.A00 = iA00;
            }
        }
    }

    public final void A02(View view, int i, boolean z) {
        C24750yX.A0G(view, 0);
        Handler handler = this.A01;
        if (handler != null) {
            handler.post(new KXL(view, this, i, z));
        } else {
            A01(view, this, i, z);
        }
    }
}
