package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RV5 implements Runnable {
    public static final String __redex_internal_original_name = "ResponseAsyncHandler$onCompletion$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ RC8 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ Map A03;

    public RV5(RC8 rc8, String str, Map map, int i) {
        this.A01 = rc8;
        this.A02 = str;
        this.A00 = i;
        this.A03 = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A00.Bwl(this.A02, this.A00, this.A03);
    }
}
