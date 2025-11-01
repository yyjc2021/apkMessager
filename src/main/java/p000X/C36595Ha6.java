package p000X;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ha6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36595Ha6 implements InterfaceC44485KxR {
    public final C36594Ha5 A00 = new C36594Ha5();
    public final ExecutorService A02 = Executors.newSingleThreadExecutor();
    public final Map A01 = C18N.A10();

    @Override // p000X.InterfaceC44485KxR
    public C36619HaU BEX(HYP hyp) {
        return null;
    }

    @Override // p000X.InterfaceC44485KxR
    public C36691Hbe D73(C36624HaZ c36624HaZ, Object obj, Map map) {
        Map map2 = this.A01;
        C24750yX.A0G(map2, 1);
        C42751KJy c42751KJy = new C42751KJy();
        c42751KJy.A00 = map2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C36691Hbe(c42751KJy, obj);
    }
}
