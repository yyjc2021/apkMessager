package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3n */
/* loaded from: classes11.dex */
public final class C60001U3n extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3477$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60001U3n(UCC ucc, SHT sht, C53292Zf c53292Zf, String str, int i, int i2, int i3) {
        super(2);
        this.f3477$t = i3;
        this.A02 = sht;
        this.A04 = c53292Zf;
        this.A03 = ucc;
        this.A05 = str;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        THz.A01(AbstractC56224RyX.A0R(obj, obj2), (UCC) this.A03, (SHT) this.A02, (C53292Zf) this.A04, this.A05, AbstractC58458THb.A00(this.A00), this.A01);
        return C0Es.A00;
    }
}
