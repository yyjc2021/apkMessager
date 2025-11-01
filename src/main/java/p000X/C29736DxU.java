package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29736DxU extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1544$t;
    public final int A00;
    public final int A01;
    public final long A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29736DxU(Object obj, Object obj2, Object obj3, int i, int i2, int i3, long j) {
        super(1);
        this.f1544$t = i3;
        this.A05 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
        this.A02 = j;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C23908BQl c23908BQl;
        C56332fO c56332fO = (C56332fO) obj;
        switch (this.f1544$t) {
            case 0:
                C24750yX.A0G(c56332fO, 0);
                c56332fO.A09((AbstractC09640Lv) this.A03, "item_container");
                c23908BQl = (C23908BQl) this.A04;
                break;
            case 1:
                C24750yX.A0G(c56332fO, 0);
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) this.A03;
                C22710AqA.A03(c56332fO, (HighlightsAttachmentContent) AbstractC12100Xa.A0V(highlightsFeedContent.A0g), highlightsFeedContent);
                C22710AqA.A04(c56332fO, highlightsFeedContent, (C23908BQl) this.A04, this.A01, this.A00, this.A02);
                C22710AqA.A01(c56332fO, null, null, highlightsFeedContent, null);
                return c56332fO;
            default:
                C24750yX.A0G(c56332fO, 0);
                c23908BQl = (C23908BQl) this.A04;
                EGI egi = (EGI) this.A03;
                EnumEntries enumEntries = EnumC22669ApV.A01;
                EnumC22669ApV enumC22669ApV = egi.A01;
                C24750yX.A0G(enumC22669ApV, 0);
                boolean zA1W = C18O.A1W(enumC22669ApV, EnumC22669ApV.A03);
                int i = c23908BQl.A06;
                if (!zA1W) {
                    i--;
                }
                C22710AqA.A05(c56332fO, null, c23908BQl.A00(), c23908BQl.A00, i, zA1W);
                int i2 = c23908BQl.A02;
                B20 b20 = new B20();
                b20.A09("extra_ids", C18O.A0x("unread_stories_count", String.valueOf(i2)));
                c56332fO.A09(b20, "action_info");
                break;
        }
        C22710AqA.A04(c56332fO, null, c23908BQl, this.A01, this.A00, this.A02);
        return c56332fO;
    }
}
