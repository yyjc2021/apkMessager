package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.Random;

/* renamed from: X.1YV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YV implements C0NX {
    public int A00;
    public int A01;
    public final LightweightQuickPerformanceLogger A02;
    public final Random A03;

    public C1YV(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, Random random, int i, int i2) {
        this.A02 = lightweightQuickPerformanceLogger;
        this.A03 = random;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.C0NX
    public InterfaceC09250Jq ACl(String str, int i) {
        return ACm(false, str, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // p000X.C0NX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC09250Jq ACm(Boolean bool, String str, int i) {
        boolean z;
        int i2 = this.A01;
        if (i2 > 0) {
            z = this.A03.nextInt() % i2 != 0;
        }
        return new C58332jO(this.A02, str, i, this.A00, z, bool.booleanValue());
    }

    @Override // p000X.C0NX
    public void CqL(int i, String str) {
        ACl(str, i).report();
    }
}
