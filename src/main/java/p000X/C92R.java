package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.92R */
/* loaded from: classes5.dex */
public final class C92R extends C0RQ implements Function0 {
    public static final C92R A00 = new C92R();

    public C92R() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C193769Cn c193769Cn = new C193769Cn(1);
        c193769Cn.A00 = -5L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c193769Cn;
    }
}
