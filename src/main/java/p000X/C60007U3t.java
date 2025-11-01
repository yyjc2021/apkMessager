package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.U3t */
/* loaded from: classes11.dex */
public final class C60007U3t extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ C53612aB $badgeConfiguration;
    public final /* synthetic */ String $contentDescription;
    public final /* synthetic */ long $fillColor;
    public final /* synthetic */ UCC $modifier;
    public final /* synthetic */ C53512a1 $params;
    public final /* synthetic */ U6Z $shape;
    public final /* synthetic */ float $tileSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60007U3t(UCC ucc, U6Z u6z, C53512a1 c53512a1, C53612aB c53612aB, String str, float f, int i, int i2, long j) {
        super(2);
        this.$params = c53512a1;
        this.$contentDescription = str;
        this.$modifier = ucc;
        this.$tileSize = f;
        this.$shape = u6z;
        this.$fillColor = j;
        this.$badgeConfiguration = c53612aB;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C53512a1 c53512a1 = this.$params;
        String str = this.$contentDescription;
        UCC ucc = this.$modifier;
        float f = this.$tileSize;
        AbstractC57478SoB.A00(interfaceC10960SgA0R, ucc, this.$shape, c53512a1, this.$badgeConfiguration, str, f, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$fillColor);
        return C0Es.A00;
    }
}
