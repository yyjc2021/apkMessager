package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.KeG */
/* loaded from: classes8.dex */
public final class C43368KeG extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2542$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43368KeG(C41957JsS c41957JsS, int i, int i2) {
        super(0);
        this.f2542$t = i2;
        this.A01 = c41957JsS;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f2542$t != 0) {
            return new KLF(new HV3(((C41957JsS) this.A01).A01, this.A00, 1, -1), KLF.A08, C0RG.A03, AbstractC36436HSr.A0s("(^>>> ?)((.|(\\r\\n)|\\r|\\n)*?\\S(.|(\\r\\n)|\\r|\\n)*?)(^<<<)\\s*?", 8), true, true, true, false);
        }
        return new KLF(new HV3(((C41957JsS) this.A01).A01, this.A00, 1, -1), new KLW(3), C0RG.A02, AbstractC36436HSr.A0s("((^> )(.*\\S.*)((\\r\\n)|\\r|\\n)?)(^> ?(.*)((\\r\\n)|\\r|\\n)?)*", 8), true, false, true, false);
    }
}
