package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.Thk */
/* loaded from: classes11.dex */
public final class C59071Thk implements MailboxCallback {

    /* renamed from: $t */
    public final int f3401$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    public C59071Thk(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i, long j) {
        this.f3401$t = i;
        this.A04 = obj3;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A00 = j;
        this.A01 = obj;
        this.A05 = str;
        this.A06 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003c  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        if (this.f3401$t != 0) {
            Mailbox mailbox = (Mailbox) obj;
            MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, (MailboxFutureImpl) this.A02, false, 0, 1, AbstractC56224RyX.A0Z(C46268LvK.A00, mailbox, this.A04), null, AbstractC44809L6o.A00(91), "IssueReactionsV2DetailsUsersListFetch", new L7S(this, 51));
            return;
        }
        Number number = (Number) AbstractC22359AkK.A0z(obj);
        if (number != null) {
            z = AbstractC93744aC.A0Y(number) != null;
        }
        C5PQ c5pq = (C5PQ) C273418w.A0D(((C139736gO) this.A04).A01);
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        ThreadKey threadKey = (ThreadKey) this.A03;
        long j = this.A00;
        C56332fO c56332fO = (C56332fO) this.A01;
        String str = this.A05;
        String str2 = this.A06;
        if (C18N.A1X(C1CO.A0B(c56332fO, 3), 36323629344248169L)) {
            ImmutableMap immutableMap = C5PQ.A00(c5pq).A00;
            String str3 = XplatRemoteAsset.UNKNOWN;
            String str4 = (String) immutableMap.getOrDefault(str, XplatRemoteAsset.UNKNOWN);
            String str5 = (String) C5PQ.A00(c5pq).A01.getOrDefault(str, "unknown_trigger");
            C58365TBr c58365TBrA00 = C5PQ.A00(c5pq);
            if (str4 != null) {
                str3 = str4;
            }
            if (str5 == null) {
                str5 = "NULL_TRIGGER";
            }
            TTn tTn = new TTn(fbUserSession, c58365TBrA00, str3, str5);
            tTn.A05("legacy_table_source", "msg_thread_events");
            Long lValueOf = Long.valueOf(j);
            if (lValueOf != null) {
                tTn.A05("thread_fbid", lValueOf.toString());
            }
            TTn.A01(tTn, threadKey, str, str2, z);
        }
        if (ECG.A1a(C1CO.A08(), 36323629344313706L)) {
            c56332fO.A0C("event_type", "chat_head");
            c56332fO.A0C("thread_id", String.valueOf(j));
            c56332fO.A0C(TraceFieldType.TransportType, str2);
            c56332fO.A0E(Boolean.valueOf(z));
            AbstractC165637oT.A16(c56332fO, threadKey, str);
            c56332fO.Beo();
        }
    }
}
