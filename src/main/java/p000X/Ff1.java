package p000X;

import android.R;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class Ff1 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;

    public final void A00(Context context, ThreadSummary threadSummary) {
        C24750yX.A0I(context, threadSummary);
        C273418w.A0G(this.A01);
        C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, this.A02);
        AbstractC22355AkG.A14(context.getResources(), c23061AwOA0U, 2132030101);
        AbstractC22354AkF.A13(context.getResources(), c23061AwOA0U, C2TH.A07(threadSummary) ? 2132030096 : 2132030099);
        c23061AwOA0U.A0G(new GTZ(6, context, this, threadSummary), context.getResources().getString(2132030100));
        c23061AwOA0U.A0E(new GUR(threadSummary, this, 18), context.getResources().getString(R.string.cancel));
        c23061AwOA0U.A06(new GTJ(threadSummary, this, 3));
        AbstractC22355AkG.A17(c23061AwOA0U);
    }
}
