package p000X;

import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.results.DataFetchDisposition;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummaryResult;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.EYw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30637EYw extends C4CG {

    /* renamed from: $t */
    public final int f1719$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C30637EYw(Object obj, Object obj2, String str, int i) {
        this.f1719$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00db, code lost:
    
        if (r1 > r2.A01.size()) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0161  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        boolean z;
        String str;
        String str2;
        Integer num;
        Boolean bool;
        MessagesCollection messagesCollection;
        if (this.f1719$t == 0) {
            CommunityMessagingThreadSummaryResult communityMessagingThreadSummaryResult = (CommunityMessagingThreadSummaryResult) ECH.A0B(obj).A0A();
            String str3 = null;
            if (communityMessagingThreadSummaryResult == null || communityMessagingThreadSummaryResult.A04 == null) {
                z = false;
            } else {
                z = true;
                if (communityMessagingThreadSummaryResult.A03 != null) {
                }
            }
            C34635Gcl c34635Gcl = (C34635Gcl) this.A01;
            C22G c22gA0G = AbstractC22357AkI.A0G(c34635Gcl.A02);
            MutableLiveData mutableLiveData = (MutableLiveData) this.A00;
            boolean z2 = !z;
            if (communityMessagingThreadSummaryResult != null) {
                str = communityMessagingThreadSummaryResult.A03;
                str2 = communityMessagingThreadSummaryResult.A02;
                num = communityMessagingThreadSummaryResult.A01;
                bool = communityMessagingThreadSummaryResult.A00;
                str3 = communityMessagingThreadSummaryResult.A04;
            } else {
                str = null;
                str2 = null;
                num = null;
                bool = null;
            }
            CommunityMessagingThreadSummary communityMessagingThreadSummary = new CommunityMessagingThreadSummary();
            communityMessagingThreadSummary.A01 = num;
            communityMessagingThreadSummary.A02 = str2;
            communityMessagingThreadSummary.A03 = null;
            communityMessagingThreadSummary.A04 = str;
            communityMessagingThreadSummary.A00 = bool;
            communityMessagingThreadSummary.A06 = z2;
            communityMessagingThreadSummary.A07 = z;
            communityMessagingThreadSummary.A05 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22gA0G.A00(mutableLiveData, communityMessagingThreadSummary);
            C07260Aa.A02(c34635Gcl.A05).remove(this.A02);
            return;
        }
        OperationResult operationResult = (OperationResult) obj;
        EGW egw = (EGW) this.A00;
        egw.A03 = null;
        GKV gkv = egw.A0L;
        egw.A0L = null;
        GKV gkv2 = (GKV) this.A01;
        FbUserSession fbUserSession = egw.A01;
        FetchThreadResult fetchThreadResult = (FetchThreadResult) operationResult.A0A();
        C28N c28nA0R = ECG.A0R(egw.A07);
        if (fetchThreadResult == null || (messagesCollection = fetchThreadResult.A03) == null) {
            messagesCollection = null;
        }
        c28nA0R.A00(gkv2, messagesCollection);
        Bundle bundle = operationResult.resultDataBundle;
        if (bundle != null) {
            bundle.getString(Property.SYMBOL_Z_ORDER_SOURCE);
        }
        if (fetchThreadResult == null) {
            EGW.A06(fbUserSession, egw, gkv2, gkv, new C36182HHv());
        } else {
            ThreadSummary threadSummary = fetchThreadResult.A05;
            if (threadSummary == null) {
                if (EGW.A03(egw, fetchThreadResult.A07) != null) {
                    EGX egxA02 = EGW.A02(fbUserSession, fetchThreadResult, egw);
                    egw.A0M = egxA02;
                    C4G2 c4g2 = egw.A04;
                    if (c4g2 != null) {
                        c4g2.CHR(gkv2, egxA02);
                        ECG.A0R(egw.A07).A00(gkv2, egw.A0M);
                        C4G2 c4g22 = egw.A04;
                        GKV gkv3 = egw.A0K;
                        Preconditions.checkNotNull(gkv3);
                        c4g22.CCl(gkv3, egw.A0M);
                    }
                }
                EGW.A06(fbUserSession, egw, gkv2, gkv, new C36182HHv());
            } else if (egw.A0K == null) {
                C18N.A0I(egw.A09).softReport(EGW.__redex_internal_original_name, "Null params", new Throwable());
            } else {
                MessagesCollection messagesCollection2 = fetchThreadResult.A03;
                Preconditions.checkNotNull(messagesCollection2, "params = %s, delayedForceUpdate = %s", gkv2, gkv);
                ThreadKey threadKey = gkv2.A05;
                ThreadKey threadKey2 = threadSummary.A0i;
                if (!Objects.equal(threadKey, threadKey2) && threadKey.A0x() != threadKey2.A0x()) {
                    throw AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("Invalid threadKey after thread fetch. callerContext=%s, mThreadKey=%s, threadSummary.threadKey=%s, loadType=%s, numMessages=%s, %s", gkv2.A04.toString(), threadKey, threadKey2, gkv2.A06, messagesCollection2 != null ? ECH.A0s(messagesCollection2.A01) : "na", fetchThreadResult.A02));
                }
                DataFetchDisposition dataFetchDisposition = fetchThreadResult.A02;
                EGX egxA022 = EGW.A02(fbUserSession, fetchThreadResult, egw);
                egw.A0M = egxA022;
                EGW.A0G(egxA022);
                GKV gkv4 = egw.A0K;
                C4G2 c4g23 = egw.A04;
                if (c4g23 != null) {
                    c4g23.CHR(gkv2, egw.A0M);
                    ECG.A0R(egw.A07).A00(gkv2, egw.A0M);
                }
                if (egw.A0K == gkv4) {
                    EnumC37111iy enumC37111iy = dataFetchDisposition.A07;
                    if (enumC37111iy == EnumC37111iy.IN_MEMORY_CACHE || enumC37111iy == EnumC37111iy.LOCAL_DISK_CACHE || enumC37111iy == EnumC37111iy.LOCAL_UNSPECIFIED_CACHE) {
                        if (!dataFetchDisposition.A04.asBoolean(false) || dataFetchDisposition.A01.asBoolean(false)) {
                            int i = egw.A0K.A00;
                            if (!messagesCollection2.A02) {
                            }
                        }
                        EGW.A08(EnumC28211Dd.A04, egw, egw.A0K);
                    }
                    C4G2 c4g24 = egw.A04;
                    if (c4g24 != null) {
                        c4g24.CCl(egw.A0K, egw.A0M);
                        EGW.A0A(egw.A07, egw);
                    }
                }
            }
            if (gkv != null) {
                EGW.A05(fbUserSession, egw, gkv);
            }
        }
        EGW.A09(operationResult, egw, this.A02, false);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        if (this.f1719$t != 0) {
            EGW egw = (EGW) this.A00;
            egw.A03 = null;
            GKV gkv = egw.A0L;
            egw.A0L = null;
            EGW.A06(egw.A01, egw, (GKV) this.A01, gkv, th);
            String str = this.A02;
            EGW.A0E(egw, str, th);
            th.getMessage();
            EGW.A0I(str);
            return;
        }
        C24750yX.A0G(th, 0);
        C27341Ct0 c27341Ct0 = new C27341Ct0();
        c27341Ct0.A06 = false;
        c27341Ct0.A05 = true;
        if (th.getCause() instanceof LGD) {
            Throwable cause = th.getCause();
            C24750yX.A0K(cause, "null cannot be cast to non-null type com.facebook.graphql.error.GraphQLException");
            Summary summary = ((LGD) cause).summary;
            c27341Ct0.A03 = summary.summary;
            c27341Ct0.A01 = summary.description;
            c27341Ct0.A00 = Integer.valueOf(summary.code);
        }
        C34635Gcl c34635Gcl = (C34635Gcl) this.A01;
        AbstractC22357AkI.A0G(c34635Gcl.A02).A00((MutableLiveData) this.A00, new CommunityMessagingThreadSummary(c27341Ct0));
        Map map = c34635Gcl.A05;
        C07260Aa.A02(map).remove(this.A02);
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        if (this.f1719$t == 0) {
            Map map = ((C34635Gcl) this.A01).A05;
            C07260Aa.A02(map).remove(this.A02);
        } else {
            EGW egw = (EGW) this.A00;
            String str = this.A02;
            EGW.A0D(egw, str);
            cancellationException.getMessage();
            EGW.A0I(str);
        }
    }
}
