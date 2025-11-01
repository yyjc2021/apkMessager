package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.KfW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43441KfW extends C0RQ implements Function0 {
    public static final C43441KfW A00 = new C43441KfW();

    public C43441KfW() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C20H c20h = new C20H(null);
        int andIncrement = C20F.A09.getAndIncrement();
        JAW jaw = new JAW();
        jaw.A00 = andIncrement;
        jaw.A05 = c20h;
        jaw.A04 = null;
        jaw.A03 = null;
        jaw.A02 = new C42490K9o();
        jaw.A01 = new C49535NqC();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return jaw;
    }
}
