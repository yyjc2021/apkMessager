package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3q, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C60004U3q extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ String $contentDescription;
    public final /* synthetic */ UBR $contentScale;
    public final /* synthetic */ boolean $disableDefaultSize;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ THC $painter;
    public final /* synthetic */ long $tint;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60004U3q(UCC ucc, THC thc, UBR ubr, String str, int i, int i2, long j, boolean z) {
        super(2);
        this.$painter = thc;
        this.$contentDescription = str;
        this.$modifier = ucc;
        this.$tint = j;
        this.$contentScale = ubr;
        this.$disableDefaultSize = z;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        THC thc = this.$painter;
        String str = this.$contentDescription;
        UCC ucc = this.$modifier;
        long j = this.$tint;
        TKH.A00(interfaceC10960SgA0R, ucc, thc, this.$contentScale, str, AbstractC58458THb.A00(this.$$changed), this.$$default, j, this.$disableDefaultSize);
        return C0Es.A00;
    }
}
