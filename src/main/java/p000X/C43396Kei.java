package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Kei, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43396Kei extends C0RQ implements Function0 {
    public final /* synthetic */ C1GB $richResponseComponentWithoutDate;
    public final /* synthetic */ C44301x5 $screenSize;
    public final /* synthetic */ String $seeMoreText;
    public final /* synthetic */ long $sizeConstraint;
    public final /* synthetic */ C81583qW $this_RenderWithConstraints;
    public final /* synthetic */ float $truncationHorizontalPadding;
    public final /* synthetic */ float $truncationVerticalPadding;
    public final /* synthetic */ C38467IMm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43396Kei(C1GB c1gb, C44301x5 c44301x5, C81583qW c81583qW, C38467IMm c38467IMm, String str, float f, float f2, long j) {
        super(0);
        this.$this_RenderWithConstraints = c81583qW;
        this.$screenSize = c44301x5;
        this.$sizeConstraint = j;
        this.$richResponseComponentWithoutDate = c1gb;
        this.$seeMoreText = str;
        this.this$0 = c38467IMm;
        this.$truncationHorizontalPadding = f;
        this.$truncationVerticalPadding = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C81583qW c81583qW = this.$this_RenderWithConstraints;
        C44301x5 c44301x5 = this.$screenSize;
        long j = this.$sizeConstraint;
        C1GB c1gb = this.$richResponseComponentWithoutDate;
        String str = this.$seeMoreText;
        C38467IMm c38467IMm = this.this$0;
        String str2 = c38467IMm.A02.A04;
        C40348JAr c40348JAr = c38467IMm.A03;
        AnonymousClass271 anonymousClass271A00 = AbstractC40483JGc.A00(c81583qW, null, c38467IMm.A01, c40348JAr.A03, c40348JAr.A04, str, str2, this.$truncationHorizontalPadding, this.$truncationVerticalPadding, c40348JAr.A08);
        C40348JAr c40348JAr2 = this.this$0.A03;
        InterfaceC44188KsW interfaceC44188KsW = c40348JAr2.A01;
        if (c40348JAr2.A06 || !(interfaceC44188KsW instanceof C42868KOq)) {
            return null;
        }
        int i = (int) (((C42868KOq) interfaceC44188KsW).A00 * c44301x5.A00);
        int iA01 = C49502Gb.A01(j);
        if (iA01 <= 0 || iA01 > c44301x5.A01) {
            iA01 = c44301x5.A01;
        }
        int i2 = AbstractC44311x6.A00;
        int iA06 = AbstractC36436HSr.A06(iA01);
        C44301x5 c44301x52 = new C44301x5();
        C41681s6 c41681s6AgU = c81583qW.AgU();
        c1gb.measure(c41681s6AgU, iA06, i2, c44301x52);
        C44301x5 c44301x53 = new C44301x5();
        anonymousClass271A00.measure(c41681s6AgU, iA06, i2, c44301x53);
        return C18N.A17(Boolean.valueOf(C18O.A1U(c44301x52.A00, i)), AbstractC22352AkD.A0f(AbstractC165617oR.A07(i - c44301x53.A00)));
    }
}
