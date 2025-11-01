package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchMoreMessagesParams;
import com.facebook.messaging.service.model.FetchMoreMessagesResult;
import com.facebook.user.model.User;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.EYx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30638EYx extends C4CG {

    /* renamed from: $t */
    public final int f1720$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C30638EYx(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f1720$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = str;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        EGW egw;
        MessagesCollection messagesCollectionA00;
        MessagesCollection messagesCollection;
        OperationResult operationResult = (OperationResult) obj;
        if (this.f1720$t != 0) {
            egw = (EGW) this.A00;
            C1OF c1ofA0e = ECF.A0e(egw.A0A);
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            ThreadKey threadKey = ((GKV) this.A02).A05;
            c1ofA0e.A09(fbUserSession, threadKey, EGW.__redex_internal_original_name);
            ECG.A0R(egw.A07).A00(threadKey, null);
        } else {
            egw = (EGW) this.A00;
            egw.A02 = null;
            Object obj2 = this.A02;
            EGX egx = egw.A0M;
            if (egx == null) {
                ECG.A0R(egw.A07).A00(obj2, "currentResultIsNull");
            } else {
                egw.A0N = false;
                if (egx.A02 != null && egx.A01 != null) {
                    FetchMoreMessagesResult fetchMoreMessagesResult = (FetchMoreMessagesResult) operationResult.A0A();
                    if (fetchMoreMessagesResult != null && (messagesCollectionA00 = fetchMoreMessagesResult.A02) != null) {
                        GKV gkv = egw.A0K;
                        Preconditions.checkNotNull(gkv);
                        if (Platform.stringIsNullOrEmpty(gkv.A08)) {
                            GKV gkv2 = egw.A0K;
                            Preconditions.checkNotNull(gkv2);
                            if (gkv2.A02 <= 0) {
                                messagesCollectionA00 = C100864nP.A00(egw.A0M.A01, messagesCollectionA00, egw.A0G, false);
                            }
                        }
                        EGX egx2 = egw.A0M;
                        ThreadSummary threadSummary = egx2.A02;
                        User user = egx2.A04;
                        ImmutableMap immutableMap = egx2.A06;
                        ImmutableList immutableList = egx2.A05;
                        DataFetchDisposition dataFetchDisposition = fetchMoreMessagesResult.A01;
                        boolean z = fetchMoreMessagesResult.A03;
                        Preconditions.checkNotNull(threadSummary);
                        egw.A0M = new EGX(dataFetchDisposition, messagesCollectionA00, threadSummary, ThreadKey.A0k(threadSummary.A0i) ? C5Sb.TINCAN_DISAPPEARING : C5Sb.UNSPECIFIED, user, immutableList, immutableMap, z);
                    }
                    EGW.A0G(egw.A0M);
                    C4G2 c4g2 = egw.A04;
                    if (c4g2 != null) {
                        c4g2.CHR(obj2, egw.A0M);
                        ECG.A0R(egw.A07).A00(obj2, egw.A0M);
                        C4G2 c4g22 = egw.A04;
                        GKV gkv3 = egw.A0K;
                        Preconditions.checkNotNull(gkv3);
                        c4g22.CCl(gkv3, egw.A0M);
                    }
                }
            }
            int i = ((FetchMoreMessagesParams) this.A01).A00;
            EGX egx3 = egw.A0M;
            if (egx3 != null && (messagesCollection = egx3.A01) != null && !messagesCollection.A01.isEmpty()) {
                int size = egx3.A01.A01.size();
                AbstractC62122ri abstractC62122riA0G = ECF.A0G(EQ1.A00((C35291fi) egw.A0E.get()), "android_load_more_messages");
                if (abstractC62122riA0G.A0C()) {
                    abstractC62122riA0G.A07("num_msgs", size);
                    abstractC62122riA0G.A06("num_page", Math.ceil(size / i));
                    abstractC62122riA0G.A07("page_size", i);
                    abstractC62122riA0G.A03();
                }
            }
        }
        EGW.A09(operationResult, egw, this.A03, true);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        int i = this.f1720$t;
        EGW egw = (EGW) this.A00;
        if (i != 0) {
            EGW.A0E(egw, this.A03, th);
            ECG.A0R(egw.A07).A00(null, th);
            return;
        }
        egw.A02 = null;
        GKV gkv = (GKV) this.A02;
        ServiceException serviceExceptionA00 = ServiceException.A00(th);
        boolean z = egw.A0N;
        C32870Fdi c32870Fdi = new C32870Fdi();
        c32870Fdi.A00 = serviceExceptionA00;
        c32870Fdi.A01 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4G2 c4g2 = egw.A04;
        if (c4g2 != null) {
            c4g2.CCM(gkv, c32870Fdi);
            ((C28N) egw.A07.get()).A00(gkv, c32870Fdi);
        }
        EGW.A0B(egw, c32870Fdi, gkv);
        egw.A0N = false;
        EGW.A0E(egw, this.A03, th);
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        int i = this.f1720$t;
        EGW egw = (EGW) this.A00;
        String str = this.A03;
        if (i != 0) {
            EGW.A0D(egw, str);
        }
        EGW.A0D(egw, str);
    }
}
