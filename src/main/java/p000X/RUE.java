package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RUE implements Runnable {
    public static final String __redex_internal_original_name = "TransferProgressAsyncListener$onSendFetchOffsetGetRequest$1";
    public final /* synthetic */ R4W A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ Map A02;

    public RUE(R4W r4w, String str, Map map) {
        this.A00 = r4w;
        this.A01 = str;
        this.A02 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A00.CTN(this.A01, this.A02);
    }
}
