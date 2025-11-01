package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.mqtt.service.ConnectionConfig;

/* renamed from: X.2Nk */
/* loaded from: classes2.dex */
public final class C50992Nk {
    public ConnectionConfig A00;
    public boolean A01;
    public final Context A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;

    public C50992Nk() {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = new C271818c(16780);
        this.A05 = new C271818c(16644);
        this.A04 = new C271818c(66105);
        this.A01 = true;
        this.A00 = null;
    }
}
