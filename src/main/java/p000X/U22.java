package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U22 extends C0RQ implements Function0 {
    public static final U22 A00 = new U22();

    public U22() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        long j = TVs.A05;
        C57308Skv c57308Skv = new C57308Skv();
        c57308Skv.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57308Skv;
    }
}
