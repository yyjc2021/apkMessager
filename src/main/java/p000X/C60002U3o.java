package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3o */
/* loaded from: classes11.dex */
public final class C60002U3o extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ long $color;
    public final /* synthetic */ String $contentDescription;
    public final /* synthetic */ UBR $contentScale;
    public final /* synthetic */ EnumC34131dQ $icon;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ EnumC45771zl $size;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60002U3o(UCC ucc, UBR ubr, EnumC34131dQ enumC34131dQ, EnumC45771zl enumC45771zl, String str, int i, int i2, long j) {
        super(2);
        this.$icon = enumC34131dQ;
        this.$modifier = ucc;
        this.$color = j;
        this.$size = enumC45771zl;
        this.$contentScale = ubr;
        this.$contentDescription = str;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        EnumC34131dQ enumC34131dQ = this.$icon;
        UCC ucc = this.$modifier;
        long j = this.$color;
        AbstractC57477SoA.A00(interfaceC10960SgA0R, ucc, this.$contentScale, enumC34131dQ, this.$size, this.$contentDescription, AbstractC58458THb.A00(this.$$changed), this.$$default, j);
        return C0Es.A00;
    }
}
