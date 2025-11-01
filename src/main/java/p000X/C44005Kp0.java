package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kp0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44005Kp0 extends C0RQ implements Function2 {
    public final /* synthetic */ C2JG $isDownloadingInProgress;
    public final /* synthetic */ float $itemHalfHeightDp;
    public final /* synthetic */ float $itemMaxHeightDp;
    public final /* synthetic */ int $maxGridItems = 4;
    public final /* synthetic */ List $mediaPreviewItems;
    public final /* synthetic */ int $numColumns;
    public final /* synthetic */ int $overFlowCount;
    public final /* synthetic */ int $previewItemCount;
    public final /* synthetic */ IQ1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44005Kp0(C2JG c2jg, IQ1 iq1, List list, float f, float f2, int i, int i2, int i3) {
        super(2);
        this.this$0 = iq1;
        this.$previewItemCount = i;
        this.$itemMaxHeightDp = f;
        this.$itemHalfHeightDp = f2;
        this.$overFlowCount = i2;
        this.$mediaPreviewItems = list;
        this.$numColumns = i3;
        this.$isDownloadingInProgress = c2jg;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        C120955my c120955my = (C120955my) obj;
        C0BU c0bu = (C0BU) obj2;
        boolean zA0V = C24750yX.A0V(c120955my, c0bu);
        IQ1 iq1 = this.this$0;
        int i = this.$previewItemCount;
        int i2 = c0bu.A00;
        float f = (i <= 2 || (i == 3 && i2 == 0)) ? this.$itemMaxHeightDp : this.$itemHalfHeightDp;
        if (i2 == this.$maxGridItems - (zA0V ? 1 : 0)) {
            z = iq1.A05.size() > this.$maxGridItems;
        }
        C42864KOm c42864KOm = (C42864KOm) c0bu.A01;
        int i3 = this.$overFlowCount;
        int size = this.$mediaPreviewItems.size();
        int i4 = this.$numColumns;
        float fA00 = AbstractC42038JuL.A00(c120955my, i2 == 0 ? EnumC40024Iyo.A0C : EnumC40024Iyo.A0D);
        float fA002 = AbstractC42038JuL.A00(c120955my, i2 == i4 + (-1) ? EnumC40024Iyo.A0C : EnumC40024Iyo.A0D);
        int i5 = size % i4;
        float fA003 = AbstractC42038JuL.A00(c120955my, (i5 != zA0V ? !(i5 == 0 && i2 == size - i4) : i2 != 0) ? EnumC40024Iyo.A0D : EnumC40024Iyo.A0C);
        float fA004 = AbstractC42038JuL.A00(c120955my, i2 == size - (zA0V ? 1 : 0) ? EnumC40024Iyo.A0C : EnumC40024Iyo.A0D);
        JAK jak = new JAK();
        jak.A02 = fA00;
        jak.A03 = fA002;
        jak.A00 = fA003;
        jak.A01 = fA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        E48 e48 = new E48(i2, 6, c120955my.AgU().A0M(JPD.class), this.this$0, this.$isDownloadingInProgress);
        IQ1 iq12 = this.this$0;
        boolean z2 = iq12.A06;
        AnonymousClass473 anonymousClass473 = iq12.A01;
        AbstractC165617oR.A1U(c42864KOm, zA0V ? 1 : 0, anonymousClass473);
        IQC iqc = new IQC();
        iqc.A03 = c42864KOm;
        iqc.A00 = f;
        iqc.A06 = z;
        iqc.A01 = i3;
        iqc.A04 = jak;
        iqc.A05 = e48;
        iqc.A07 = z2;
        iqc.A02 = anonymousClass473;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iqc;
    }
}
