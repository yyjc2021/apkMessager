package p000X;

import java.util.HashMap;
import java.util.concurrent.BlockingQueue;

/* renamed from: X.Rd6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55235Rd6 extends HashMap<String, Object> {
    public final /* synthetic */ AbstractC51635Owf this$0;
    public final /* synthetic */ String val$surface;

    public C55235Rd6(AbstractC51635Owf abstractC51635Owf, String str) {
        this.this$0 = abstractC51635Owf;
        this.val$surface = str;
        put("surface", str);
        BlockingQueue blockingQueue = AbstractC51635Owf.A03;
        put(C18M.A00(73), Long.valueOf(((R1Z) abstractC51635Owf).A01.get()));
        put("cache_hit_count", Long.valueOf(abstractC51635Owf.A00.get()));
        put("cache_miss_count", Long.valueOf(abstractC51635Owf.A01.get()));
    }
}
