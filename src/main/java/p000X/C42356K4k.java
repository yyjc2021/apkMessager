package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.K4k, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42356K4k implements C4FJ {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ MWF A03;
    public final /* synthetic */ ThreadSummary A04;

    public C42356K4k(Context context, C0X0 c0x0, FbUserSession fbUserSession, MWF mwf, ThreadSummary threadSummary) {
        this.A03 = mwf;
        this.A01 = c0x0;
        this.A04 = threadSummary;
        this.A02 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.C4FJ
    public /* bridge */ /* synthetic */ void ADG(Object obj, Object obj2) {
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        ThreadSummary threadSummary = this.A04;
        MWF mwf = this.A03;
        String str = mwf.A0b;
        if (str == null || (marketplaceThreadData = threadSummary.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A01) == null || marketplaceThreadUserData.A08 == null || !AbstractC157357Zr.A00(threadSummary, str)) {
            return;
        }
        C0M4 c0m4 = mwf.A0U;
        ((C6W3) c0m4.get()).A01 = C0RG.A01;
        ((C7LA) c0m4.get()).Cgy(this.A02, this.A00);
    }
}
