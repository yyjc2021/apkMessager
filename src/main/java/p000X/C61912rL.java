package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.2rL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61912rL extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f123$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61912rL(int i, Object obj, Object obj2, boolean z) {
        super(1);
        this.f123$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean zADg;
        if (this.f123$t != 0) {
            C4BP c4bp = (C4BP) obj;
            C24750yX.A0G(c4bp, 0);
            zADg = c4bp.ADh((C2JH) this.A01, (Function1) this.A00, this.A02);
        } else {
            C4BP c4bp2 = (C4BP) obj;
            C24750yX.A0G(c4bp2, 0);
            zADg = c4bp2.ADg((C2JH) this.A01, this.A00, this.A02);
        }
        return Boolean.valueOf(zADg);
    }
}
