package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.RUz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54969RUz implements Runnable {
    public static final String __redex_internal_original_name = "VideoRealtimeMqttHandler$onMessage$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC55709RnA A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ byte[] A03;

    @NeverInline
    public RunnableC54969RUz(InterfaceC55709RnA interfaceC55709RnA, String str, byte[] bArr, long j) {
        this.A01 = interfaceC55709RnA;
        this.A02 = str;
        this.A03 = bArr;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.BQV(this.A02, this.A03, this.A00);
    }
}
