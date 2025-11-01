package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.ReD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55261ReD extends C0RQ implements Function0 {
    public final /* synthetic */ P5u this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55261ReD(P5u p5u) {
        super(0);
        this.this$0 = p5u;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.this$0.A01.isValid()) {
            this.this$0.A01.release();
        }
        return C0Es.A00;
    }
}
