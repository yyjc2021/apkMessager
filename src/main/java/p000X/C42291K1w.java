package p000X;

import android.view.Window;
import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.K1w, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42291K1w implements InterfaceC44406KwA {
    public final /* synthetic */ HZ0 A00;

    public C42291K1w(HZ0 hz0) {
        this.A00 = hz0;
    }

    @Override // p000X.InterfaceC44406KwA
    public void Bvy(K2O k2o, boolean z) {
        this.A00.A0Z(k2o);
    }

    @Override // p000X.InterfaceC44406KwA
    public boolean CIQ(K2O k2o) {
        Window.Callback callback = this.A00.A0A.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(MinidumpReader.MODULE_FULL_SIZE, k2o);
        return true;
    }
}
