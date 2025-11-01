package p000X;

import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.K1r */
/* loaded from: classes8.dex */
public final class C42286K1r implements InterfaceC44405Kw9 {
    public final /* synthetic */ C37354Hoc A00;

    public C42286K1r(C37354Hoc c37354Hoc) {
        this.A00 = c37354Hoc;
    }

    @Override // p000X.InterfaceC44405Kw9
    public boolean CEm(MenuItem menuItem, K2O k2o) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0017  */
    @Override // p000X.InterfaceC44405Kw9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CEs(K2O k2o) {
        boolean z;
        K23 k23;
        C37354Hoc c37354Hoc = this.A00;
        ActionMenuView actionMenuView = ((K27) c37354Hoc.A02).A09.A0H;
        if (actionMenuView == null || (k23 = actionMenuView.A07) == null) {
            z = false;
        } else {
            boolean zA02 = k23.A02();
            z = true;
            if (!zA02) {
            }
        }
        Window.Callback callback = c37354Hoc.A00;
        if (z) {
            callback.onPanelClosed(MinidumpReader.MODULE_FULL_SIZE, k2o);
        } else if (callback.onPreparePanel(0, null, k2o)) {
            callback.onMenuOpened(MinidumpReader.MODULE_FULL_SIZE, k2o);
        }
    }
}
