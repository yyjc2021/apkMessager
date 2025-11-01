package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2rW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62022rW extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f134$t;
    public final Object A00;
    public final String A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62022rW(Object obj, String str, int i, boolean z) {
        super(1);
        this.f134$t = i;
        this.A01 = str;
        this.A00 = obj;
        this.A02 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f134$t == 0) {
            C4BP c4bp = (C4BP) obj;
            C24750yX.A0G(c4bp, 0);
            return c4bp.A99((AbstractC64162vT) this.A00, this.A01, this.A02);
        }
        C4BP c4bp2 = (C4BP) obj;
        C24750yX.A0G(c4bp2, 0);
        c4bp2.DJI((C52122Sr) this.A00, this.A01, this.A02);
        return C0Es.A00;
    }
}
