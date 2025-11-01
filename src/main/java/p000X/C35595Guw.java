package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.banner.messagingcommerce.ShippingCarrier;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Guw */
/* loaded from: classes7.dex */
public final class C35595Guw implements UBW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ C93784aG A02;
    public final /* synthetic */ NLB A03;
    public final /* synthetic */ McomThreadIds A04;
    public final /* synthetic */ ImmutableList A05;
    public final /* synthetic */ Boolean A06;
    public final /* synthetic */ Integer A07;

    public C35595Guw(FbUserSession fbUserSession, C41681s6 c41681s6, C93784aG c93784aG, NLB nlb, McomThreadIds mcomThreadIds, ImmutableList immutableList, Boolean bool, Integer num) {
        this.A03 = nlb;
        this.A00 = fbUserSession;
        this.A04 = mcomThreadIds;
        this.A01 = c41681s6;
        this.A07 = num;
        this.A06 = bool;
        this.A05 = immutableList;
        this.A02 = c93784aG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.UBW
    public void onClick(View view) {
        this.A03.A02(this.A00, ML0.INIT, ML2.MARK_AS_SHIPPED, this.A04, null, "mas_show_carrier_picker");
        C41681s6 c41681s6 = this.A01;
        Integer num = this.A07;
        Boolean bool = this.A06;
        ImmutableList immutableList = this.A05;
        C93784aG c93784aG = this.A02;
        CharSequence[] charSequenceArr = new CharSequence[immutableList.size() + 1];
        for (int i = 0; i < immutableList.size(); i++) {
            charSequenceArr[i] = ((ShippingCarrier) immutableList.get(i)).A00;
        }
        charSequenceArr[immutableList.size()] = c41681s6.A0P(2132025144);
        C23061AwO c23061AwOA04 = c93784aG.A04(c41681s6.A0C);
        c23061AwOA04.A0M(2132025142);
        c23061AwOA04.A0O(new GUR(c41681s6, immutableList, 15), charSequenceArr, num != null ? num.intValue() : bool.booleanValue() ? immutableList.size() : -1);
        c23061AwOA04.A0A(null);
        c23061AwOA04.A07(null);
        AbstractC22355AkG.A17(c23061AwOA04);
    }
}
