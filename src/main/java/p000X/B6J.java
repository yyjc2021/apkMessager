package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public final class B6J extends C45I {
    public final /* synthetic */ int A00;
    public final /* synthetic */ LithoView A01;
    public final /* synthetic */ C209289xI A02;
    public final /* synthetic */ DHY A03;

    public B6J(LithoView lithoView, C209289xI c209289xI, DHY dhy, int i) {
        this.A03 = dhy;
        this.A01 = lithoView;
        this.A02 = c209289xI;
        this.A00 = i;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        DHY dhy = this.A03;
        if (operationResult == null) {
            throw AnonymousClass001.A0O();
        }
        Object objA09 = operationResult.A09();
        C24750yX.A0K(objA09, AbstractC165597oP.A00(658));
        ImmutableList immutableListSubList = ((FetchRecentEmojiResult) objA09).A00;
        CallerContext callerContext = DHY.A0e;
        if (immutableListSubList.size() > 18) {
            immutableListSubList = immutableListSubList.subList(0, 18);
            C24750yX.A0C(immutableListSubList);
        }
        dhy.A0T = immutableListSubList;
        LithoView lithoView = this.A01;
        lithoView.A11(DHY.A00(lithoView, this.A02, dhy, this.A00));
        dhy.A07 = null;
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A06(DHY.class, "Failed to load recent emojis.", th);
        DHY dhy = this.A03;
        dhy.A0T = ImmutableList.m410of();
        LithoView lithoView = this.A01;
        lithoView.A11(DHY.A00(lithoView, this.A02, dhy, this.A00));
        dhy.A07 = null;
    }
}
