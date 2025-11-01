package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K4j, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42355K4j implements C4FJ {

    /* renamed from: $t */
    public final int f2361$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C42355K4j(FbUserSession fbUserSession, C135236Vt c135236Vt, int i) {
        this.f2361$t = i;
        this.A00 = c135236Vt;
        this.A01 = fbUserSession;
    }

    @Override // p000X.C4FJ
    public /* bridge */ /* synthetic */ void ADG(Object obj, Object obj2) {
        ThreadSummary threadSummary;
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        ThreadSummary threadSummary2;
        LithoView lithoView;
        String str;
        MarketplaceThreadData marketplaceThreadData2;
        MarketplaceThreadUserData marketplaceThreadUserData2;
        int i = this.f2361$t;
        Object obj3 = this.A00;
        if (i == 0) {
            C135236Vt c135236Vt = (C135236Vt) obj3;
            if (c135236Vt.A00 == null || (threadSummary = c135236Vt.A08) == null || (marketplaceThreadData = threadSummary.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || marketplaceThreadUserData.A08 == null) {
                return;
            }
            HRJ hrj = (HRJ) c135236Vt.A0F.get();
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            ThreadSummary threadSummary3 = c135236Vt.A08;
            String str2 = threadSummary3.A0l.A00.A08;
            hrj.D9v(c135236Vt.A00, fbUserSession, EnumC113335Tj.A0V, threadSummary3, EnumC113315Th.A08, str2);
            return;
        }
        C135236Vt c135236Vt2 = (C135236Vt) obj3;
        if (c135236Vt2.A00 == null || (threadSummary2 = c135236Vt2.A08) == null || (lithoView = c135236Vt2.A06) == null || (str = c135236Vt2.A0h) == null || (marketplaceThreadData2 = threadSummary2.A0l) == null || (marketplaceThreadUserData2 = marketplaceThreadData2.A01) == null || marketplaceThreadUserData2.A08 == null || !AbstractC157357Zr.A00(threadSummary2, str)) {
            return;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(lithoView.getContext());
        C6W3 c6w3 = c135236Vt2.A0X;
        c6w3.A01 = C0RG.A01;
        c6w3.D1K(c135236Vt2.A05);
        C58462jc c58462jc = c135236Vt2.A04;
        if (c58462jc != null) {
            c6w3.CzD(c58462jc);
        }
        c6w3.Cgy((FbUserSession) this.A01, c41681s6A0L.A0C);
    }
}
