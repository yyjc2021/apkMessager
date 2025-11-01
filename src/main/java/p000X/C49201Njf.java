package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Njf */
/* loaded from: classes9.dex */
public final class C49201Njf implements C4FJ {

    /* renamed from: $t */
    public final int f2876$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C49201Njf(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2876$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A03 = obj4;
        this.A01 = obj2;
    }

    @Override // p000X.C4FJ
    public /* bridge */ /* synthetic */ void ADG(Object obj, Object obj2) {
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str;
        NM5 nm5;
        if (this.f2876$t == 0) {
            C0X0 c0x0 = (C0X0) this.A02;
            ThreadSummary threadSummary = (ThreadSummary) this.A03;
            MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
            if (marketplaceThreadData == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || (str = marketplaceThreadUserData.A08) == null) {
                return;
            }
            ((HRJ) ((MWF) this.A00).A03.get()).D9v(c0x0, (FbUserSession) this.A01, EnumC113335Tj.A0V, threadSummary, EnumC113315Th.A08, str);
            return;
        }
        String str2 = (String) obj;
        C24750yX.A0I(str2, obj2);
        try {
            QuickPromotionDefinition quickPromotionDefinition = (QuickPromotionDefinition) this.A02;
            if (quickPromotionDefinition == null || (nm5 = (NM5) this.A03) == null) {
                throw AnonymousClass001.A0T("Unexpected action, QP is null");
            }
            if (C24750yX.areEqual(C18N.A18(str2).getString("promotionID"), quickPromotionDefinition._promotionId)) {
                nm5.A03();
                ((Runnable) this.A01).run();
            }
        } catch (Exception e) {
            ((C0NH) this.A00).DBS("QP_invalid_nt_action", StringFormatUtil.formatStrLocaleSafe("Invalid NT action %s data: %s", obj2, str2), e);
        }
    }
}
