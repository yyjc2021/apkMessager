package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.TouchDelegate;
import com.facebook.messaging.rtc.incall.impl.active.ActiveCallControls;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbImageButton;

/* renamed from: X.HVu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC36500HVu implements Runnable {
    public static final String __redex_internal_original_name = "ActiveCallControls$updateCallSettingsTouchDelegate$1";
    public final /* synthetic */ ActiveCallControls A00;
    public final /* synthetic */ boolean A01;

    public RunnableC36500HVu(ActiveCallControls activeCallControls, boolean z) {
        this.A01 = z;
        this.A00 = activeCallControls;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        TouchDelegate touchDelegate;
        boolean z = this.A01;
        ActiveCallControls activeCallControls = this.A00;
        if (z) {
            Resources resources = activeCallControls.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002b);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000f);
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            FbImageButton fbImageButton = activeCallControls.A0L;
            if (fbImageButton == null) {
                return;
            }
            fbImageButton.getHitRect(rectA0Y);
            int iHeight = (dimensionPixelSize - rectA0Y.height()) / 2;
            int iWidth = (dimensionPixelSize2 - rectA0Y.width()) / 2;
            rectA0Y.top -= iHeight;
            rectA0Y.right += iWidth;
            rectA0Y.bottom += iHeight;
            rectA0Y.left -= iWidth;
            touchDelegate = new TouchDelegate(rectA0Y, activeCallControls.A0L);
        } else {
            touchDelegate = null;
        }
        activeCallControls.setTouchDelegate(touchDelegate);
    }
}
