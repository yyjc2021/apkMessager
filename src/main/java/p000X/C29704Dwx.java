package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.Dwx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29704Dwx extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1527$t = 1;
    public final float A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29704Dwx(float f, boolean z) {
        super(1);
        this.A00 = f;
        this.A01 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f1527$t == 0) {
            throw AnonymousClass001.A0R("setName");
        }
        float fA00 = C18N.A00(obj);
        boolean z = this.A01;
        float f = this.A00;
        return Float.valueOf(z ? f - Math.min(fA00, f) : (-f) + Math.min(fA00, f));
    }
}
