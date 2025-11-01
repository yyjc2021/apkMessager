package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RV7 implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onFinishPostRequest$1";
    public final /* synthetic */ R4W A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ boolean A03;

    public RV7(R4W r4w, String str, Map map, boolean z) {
        this.A00 = r4w;
        this.A01 = str;
        this.A03 = z;
        this.A02 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.C5u(this.A01, this.A02, this.A03);
    }
}
