package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EZ4 extends AbstractC45222La6 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C34213GCu A02;
    public final /* synthetic */ ImmutableList A03;
    public final /* synthetic */ Integer A04;

    public EZ4(FbUserSession fbUserSession, C273418w c273418w, C34213GCu c34213GCu, ImmutableList immutableList, Integer num) {
        this.A02 = c34213GCu;
        this.A04 = num;
        this.A00 = fbUserSession;
        this.A03 = immutableList;
        this.A01 = c273418w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        GBu gBu = (GBu) C273418w.A0D(this.A02.A03);
        Integer num = this.A04;
        FbUserSession fbUserSession = this.A00;
        gBu.A01(fbUserSession, num, true);
        C34591Gc2 c34591Gc2 = (C34591Gc2) C273418w.A0D(this.A01);
        ImmutableList immutableList = this.A03;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            ThreadKey threadKey = (ThreadKey) immutableList.get(i);
            if (ThreadKey.A0s(threadKey)) {
                C34591Gc2.A00(c34591Gc2, threadKey.A03);
            }
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ((C5QQ) AbstractC29061Hl.A06(fbUserSession, 49653)).A0S(ECF.A0m(c4ggA0e));
        }
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        ((GBu) C273418w.A0D(this.A02.A03)).A01(this.A00, this.A04, false);
    }
}
