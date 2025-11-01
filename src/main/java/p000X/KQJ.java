package p000X;

import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarContextView;

/* loaded from: classes8.dex */
public final class KQJ implements Runnable {
    public static final String __redex_internal_original_name = "AppCompatDelegateImpl$6";
    public final /* synthetic */ HZ0 A00;

    public KQJ(HZ0 hz0) {
        this.A00 = hz0;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0022  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        ViewGroup viewGroup;
        HZ0 hz0 = this.A00;
        hz0.A0B.showAtLocation(hz0.A0M, 55, 0, 0);
        C0VG c0vg = hz0.A0O;
        if (c0vg != null) {
            c0vg.A01();
        }
        if (!hz0.A0d || (viewGroup = hz0.A09) == null) {
            z = false;
        } else {
            boolean zIsLaidOut = viewGroup.isLaidOut();
            z = true;
            if (!zIsLaidOut) {
            }
        }
        ActionBarContextView actionBarContextView = hz0.A0M;
        if (!z) {
            actionBarContextView.setAlpha(1.0f);
            hz0.A0M.setVisibility(0);
            return;
        }
        actionBarContextView.setAlpha(0.0f);
        C0VG c0vgA03 = C0AH.A03(hz0.A0M);
        c0vgA03.A03(1.0f);
        hz0.A0O = c0vgA03;
        c0vgA03.A08(new C37410Hq3(this, 0));
    }
}
