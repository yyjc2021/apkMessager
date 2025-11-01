package p000X;

import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.DpV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29244DpV extends C0RQ implements Function0 {
    public static final C29244DpV A00 = new C29244DpV();

    public C29244DpV() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC25888CIi enumC25888CIi = EnumC25888CIi.A03;
        BQC bqc = new BQC();
        bqc.A03 = enumC25888CIi;
        bqc.A02 = 0.0f;
        bqc.A01 = 1.0f;
        bqc.A00 = 0.8f;
        bqc.A05 = true;
        bqc.A04 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bqc;
    }
}
