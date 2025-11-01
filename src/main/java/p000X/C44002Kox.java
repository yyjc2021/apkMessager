package p000X;

import com.meta.metaai.imagine.service.model.SpotlightItem;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kox */
/* loaded from: classes8.dex */
public final class C44002Kox extends C0RQ implements Function2 {
    public final /* synthetic */ C2JG $focusedItem;
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $itemHorizontalPadding;
    public final /* synthetic */ C0CN $itemWidth;
    public final /* synthetic */ long $roundedCornerRadius;
    public final /* synthetic */ SpotlightItem $spotlightItem;
    public final /* synthetic */ IN9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44002Kox(C2JG c2jg, IN9 in9, SpotlightItem spotlightItem, C0CN c0cn, int i, int i2, long j) {
        super(2);
        this.$itemWidth = c0cn;
        this.$itemHorizontalPadding = i;
        this.$spotlightItem = spotlightItem;
        this.$focusedItem = c2jg;
        this.$index = i2;
        this.$roundedCornerRadius = j;
        this.this$0 = in9;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C120955my c120955my = (C120955my) obj;
        boolean zA0U = C24750yX.A0U(c120955my, obj2);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA0T = AbstractC22360AkL.A0T(C61682qx.A00(null, num, zA0U ? 1 : 0, this.$itemWidth.element | 9221401712017801216L), zA0U ? 1 : 0, 9221401712017801216L | this.$itemHorizontalPadding);
        SpotlightItem spotlightItem = this.$spotlightItem;
        C2JG c2jg = this.$focusedItem;
        int i = this.$index;
        long j = this.$roundedCornerRadius;
        IN9 in9 = this.this$0;
        C41681s6 c41681s6 = c120955my.A00;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        List list = spotlightItem.A02;
        boolean z = spotlightItem.A04;
        boolean zA1P = AnonymousClass001.A1P(AbstractC165627oS.A08(c2jg), i);
        String str = spotlightItem.A01;
        String strA0t = str != null ? AbstractC93754aD.A0t(str) : null;
        String str2 = spotlightItem.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165647oU.A0Q(null, C0RG.A01, num, 100.0f, zA0U ? 1 : 0), C0RG.A0Y, new C22563Ani(i, 28, in9, spotlightItem));
        C22500Ame c22500Ame = new C22500Ame(i, 22, spotlightItem, in9);
        C38483INc c38483INc = new C38483INc();
        c38483INc.A04 = list;
        c38483INc.A07 = z;
        c38483INc.A06 = zA1P;
        c38483INc.A05 = c22500Ame;
        c38483INc.A00 = j;
        c38483INc.A01 = c29xA0Y;
        c38483INc.A03 = strA0t;
        c38483INc.A02 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165617oR.A0J(c38483INc, c41681s6, c2h4A0V, c29xA0T);
    }
}
