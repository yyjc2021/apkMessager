package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kgi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43515Kgi extends C0RQ implements Function0 {
    public static final C43515Kgi A00 = new C43515Kgi();

    public C43515Kgi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C41870Jqq c41870Jqq = new C41870Jqq();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41870Jqq;
    }
}
