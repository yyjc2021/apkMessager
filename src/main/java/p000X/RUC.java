package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RUC implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onFinishFetchOffsetGetRequest$1";
    public final /* synthetic */ R4W A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;

    public RUC(R4W r4w, String str, Map map) {
        this.A00 = r4w;
        this.A01 = str;
        this.A02 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.C5t(this.A01, this.A02);
    }
}
