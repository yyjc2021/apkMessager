package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29697Dwq extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1525$t;
    public final float A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29697Dwq(float f, int i) {
        super(1);
        this.f1525$t = i;
        this.A00 = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        float fA01;
        switch (this.f1525$t) {
            case 3:
            case 5:
                ((Number) obj).floatValue();
                fA01 = this.A00;
                break;
            case 4:
                fA01 = AbstractC066207a.A01(Math.abs(C18N.A00(obj)) / this.A00, 0.0f, 1.0f);
                break;
            default:
                throw AnonymousClass001.A0R("setName");
        }
        return Float.valueOf(fA01);
    }
}
