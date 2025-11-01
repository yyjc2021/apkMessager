package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dv7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29590Dv7 extends C0RQ implements Function0 {
    public static final C29590Dv7 A00 = new C29590Dv7();

    public C29590Dv7() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C17700kr c17700kr = C17700kr.A00;
        CGW cgw = new CGW();
        cgw.A00 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cgw;
    }
}
