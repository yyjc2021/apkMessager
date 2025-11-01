package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Kek, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43398Kek extends C0RQ implements Function0 {
    public final /* synthetic */ long $cornerRadius;
    public final /* synthetic */ int $glimmerColor;
    public final /* synthetic */ EnumC36870Hef $glimmerShape;
    public final /* synthetic */ C03R $opacityPair;
    public final /* synthetic */ InterfaceC44803L6i $theme;
    public final /* synthetic */ InterfaceC44222Kt4 $themeConfig;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ IQJ this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43398Kek(InterfaceC44222Kt4 interfaceC44222Kt4, C479229a c479229a, EnumC36870Hef enumC36870Hef, InterfaceC44803L6i interfaceC44803L6i, IQJ iqj, C03R c03r, int i, long j) {
        super(0);
        this.$themeConfig = interfaceC44222Kt4;
        this.$glimmerShape = enumC36870Hef;
        this.this$0 = iqj;
        this.$glimmerColor = i;
        this.$this_render = c479229a;
        this.$cornerRadius = j;
        this.$theme = interfaceC44803L6i;
        this.$opacityPair = c03r;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        float[] fArr;
        boolean zBWM = this.$themeConfig.BWM();
        EnumC36870Hef enumC36870Hef = this.$glimmerShape;
        int i = this.this$0.A00;
        int i2 = this.$glimmerColor;
        float fA01 = AbstractC22358AkJ.A01(this.$this_render, this.$cornerRadius);
        InterfaceC44803L6i interfaceC44803L6i = this.$theme;
        C03R c03r = this.$opacityPair;
        float fCf8 = interfaceC44803L6i.Cf8((EnumC39837Ivi) c03r.first, false);
        float fCf82 = interfaceC44803L6i.Cf8((EnumC39837Ivi) c03r.second, false);
        C40179J3t c40179J3t = new C40179J3t();
        c40179J3t.A01 = fCf8;
        c40179J3t.A00 = fCf82;
        InterfaceC44803L6i interfaceC44803L6i2 = this.$theme;
        C03R c03r2 = this.$opacityPair;
        float fCf83 = interfaceC44803L6i2.Cf8((EnumC39837Ivi) c03r2.first, true);
        float fCf84 = interfaceC44803L6i2.Cf8((EnumC39837Ivi) c03r2.second, true);
        C40179J3t c40179J3t2 = new C40179J3t();
        c40179J3t2.A01 = fCf83;
        c40179J3t2.A00 = fCf84;
        IQJ iqj = this.this$0;
        JAN jan = iqj.A01;
        if (jan != null) {
            C479229a c479229a = this.$this_render;
            JAN jan2 = iqj.A01;
            long j = jan2.A03;
            long j2 = jan2.A01;
            long j3 = jan2.A00;
            fArr = new float[]{AbstractC22358AkJ.A01(c479229a, jan.A02), AbstractC22358AkJ.A01(c479229a, jan2.A02), AbstractC22358AkJ.A01(c479229a, j), AbstractC22358AkJ.A01(c479229a, j), AbstractC22358AkJ.A01(c479229a, j2), AbstractC22358AkJ.A01(c479229a, j2), AbstractC22358AkJ.A01(c479229a, j3), AbstractC22358AkJ.A01(c479229a, j3)};
        } else {
            fArr = null;
        }
        return new C36854HeP(c40179J3t, c40179J3t2, enumC36870Hef, fArr, fA01, i, i2, zBWM);
    }
}
