package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HK7 extends C0RQ implements Function1 {
    public final int A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HK7(int i, Object obj, boolean z) {
        super(1);
        this.A01 = obj;
        this.A02 = z;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zA1U = AnonymousClass001.A1U(obj);
        EVl eVl = (EVl) this.A01;
        ECH.A0P(eVl.A0K).A06(10097);
        if (this.A02 && !zA1U) {
            EVl.A03(eVl, eVl.A02, this.A00);
        }
        EVl.A02(eVl);
        return C0Es.A00;
    }
}
