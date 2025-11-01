package p000X;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.8MR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8MR {
    public UsageStatsManager A00;
    public final Context A01;
    public final C8MS A02;
    public final C0M4 A03;
    public final C0M4 A07;
    public final C0M4 A08;
    public final Context A09;
    public final C0M4 A05 = new C271818c(49554);
    public final C0M4 A06 = new C271818c(49553);
    public final C0M4 A04 = new C271818c(65725);

    public C8MR() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A09 = contextA00;
        this.A03 = new C27801Bb(contextA00, 131196);
        this.A08 = new C27801Bb(contextA00, 131204);
        this.A00 = null;
        this.A07 = new C271818c(16422);
        this.A02 = new C8MS();
    }
}
