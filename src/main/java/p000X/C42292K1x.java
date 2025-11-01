package p000X;

import android.view.Window;
import com.facebook.acra.util.minidump.MinidumpReader;

/* renamed from: X.K1x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42292K1x implements InterfaceC44406KwA {
    public final /* synthetic */ HZ0 A00;

    public C42292K1x(HZ0 hz0) {
        this.A00 = hz0;
    }

    @Override // p000X.InterfaceC44406KwA
    public void Bvy(K2O k2o, boolean z) {
        K2O k2oA03 = k2o.A03();
        boolean zA1X = AbstractC93744aC.A1X(k2oA03, k2o);
        HZ0 hz0 = this.A00;
        if (zA1X) {
            k2o = k2oA03;
        }
        C40239J6c[] c40239J6cArr = hz0.A0f;
        if (c40239J6cArr != null) {
            for (C40239J6c c40239J6c : c40239J6cArr) {
                if (c40239J6c != null && c40239J6c.A0A == k2o) {
                    if (!zA1X) {
                        hz0.A0Y(c40239J6c, z);
                        return;
                    } else {
                        hz0.A0X(k2oA03, c40239J6c, c40239J6c.A01);
                        hz0.A0Y(c40239J6c, true);
                        return;
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC44406KwA
    public boolean CIQ(K2O k2o) {
        Window.Callback callback;
        if (k2o != k2o.A03()) {
            return true;
        }
        HZ0 hz0 = this.A00;
        if (!hz0.A0X || (callback = hz0.A0A.getCallback()) == null || hz0.A0U) {
            return true;
        }
        callback.onMenuOpened(MinidumpReader.MODULE_FULL_SIZE, k2o);
        return true;
    }
}
