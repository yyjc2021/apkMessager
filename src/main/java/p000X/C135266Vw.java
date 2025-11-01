package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6Vw */
/* loaded from: classes4.dex */
public final class C135266Vw extends AbstractC1518678r {
    public C0X0 A00;
    public ThreadSummary A01;
    public String A02;
    public String A03;
    public InterfaceC76673fl A04;
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 100093);
    public final HRJ A08 = (HRJ) AbstractC272018e.A09(null, 65696);
    public final C0M4 A07 = new C271918d((InterfaceC76673fl) null, 49329);
    public final C0M4 A05 = new C271818c(65727);

    public C135266Vw(C45U c45u) {
        this.A04 = c45u.BBz();
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        return 2132025192;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "SHOW_TRANSACTION_SURVEY";
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00b4  */
    @Override // p000X.InterfaceC164787ml
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cgy(FbUserSession fbUserSession, Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        MarketplaceThreadUserData marketplaceThreadUserData;
        C0X0 c0x0;
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        String str;
        this.A07.get();
        ThreadSummary threadSummary = this.A01;
        if (threadSummary != null && this.A03 != null && (c0x0 = this.A00) != null && (marketplaceThreadData = threadSummary.A0l) != null && ((marketplaceThreadData.A04 != null || this.A02 != null) && (marketplaceThreadUserData2 = marketplaceThreadData.A00) != null && (str = marketplaceThreadUserData2.A08) != null)) {
            HRJ hrj = this.A08;
            hrj.D9x(c0x0, fbUserSession, EnumC113335Tj.A0P, threadSummary, str);
            String str2 = (String) AbstractC93764aE.A0B(C0CW.A01.A00(this.A01), 5).A00(new C187488rs(6)).A00;
            if (str2 != null) {
                hrj.A5R(new C35163Gld(context, fbUserSession, (C32884Fdy) this.A06.get(), str2));
                return;
            }
            return;
        }
        if (threadSummary != null) {
            z = threadSummary.A0l == null;
        }
        C0NH c0nhA0I = C18N.A0I(this.A05);
        ThreadSummary threadSummary2 = this.A01;
        Boolean boolValueOf = Boolean.valueOf(AnonymousClass001.A1T(threadSummary2));
        Boolean boolValueOf2 = Boolean.valueOf(AnonymousClass001.A1T(this.A03));
        Boolean boolValueOf3 = Boolean.valueOf(AnonymousClass001.A1T(this.A00));
        if (!z) {
            z2 = threadSummary2.A0l.A04 == null;
        }
        Boolean boolValueOf4 = Boolean.valueOf(z2);
        if (z || (marketplaceThreadUserData = threadSummary2.A0l.A00) == null) {
            z3 = true;
        } else {
            String str3 = marketplaceThreadUserData.A08;
            z3 = false;
            if (str3 == null) {
            }
        }
        Boolean boolValueOf5 = Boolean.valueOf(z3);
        if (!z) {
            z4 = threadSummary2.A0l.A05 == null;
        }
        c0nhA0I.DBJ("marketplace_measurement", StringFormatUtil.formatStrLocaleSafe("Error open MAS survey. Null params: mThreadSummary: %b, mViewerId: %b, mFragmentManager: %b, conversationID: %b, buyer: %b, forsaleItemID: %b, mConversationID: %b", boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, Boolean.valueOf(z4), Boolean.valueOf(this.A02 == null)), 1);
    }
}
