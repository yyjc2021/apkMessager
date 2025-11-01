package p000X;

import com.facebook.advancedcryptotransportmedia.mca.MailboxAdvancedCryptoTransportMediaJNI;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.util.NotificationScope;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class S0J implements MailboxCallback {

    /* renamed from: $t */
    public final int f3287$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public S0J(C56332fO c56332fO, FbUserSession fbUserSession, C139736gO c139736gO, ThreadKey threadKey, String str, String str2, int i) {
        this.f3287$t = i;
        if (1 - i != 0) {
            this.A01 = fbUserSession;
            this.A03 = c139736gO;
        } else {
            this.A03 = c139736gO;
            this.A01 = fbUserSession;
        }
        this.A02 = threadKey;
        this.A00 = c56332fO;
        this.A04 = str;
        this.A05 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0081  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        boolean z;
        long jLongValue;
        C131266Fs c131266Fs;
        MailboxCallback c59071Thk;
        switch (this.f3287$t) {
            case 0:
                AccountSession accountSession = (AccountSession) obj;
                String strA1G = ECF.A1G(C1290766h.A00, 1);
                NotificationScope notificationScopeA01 = ((C41651s1) accountSession.getNotificationCenterCallbackManager()).A01(new C187408rj(this, 2), strA1G, 1);
                ECF.A1U(notificationScopeA01, this.A02, strA1G);
                MailboxAdvancedCryptoTransportMediaJNI.dispatchVOOOOOO(4, accountSession, this.A01, this.A04, this.A05, this.A03, notificationScopeA01);
                return;
            case 1:
                Number number = (Number) AbstractC22359AkK.A0z(obj);
                if (number != null) {
                    z = AbstractC93744aC.A0Y(number) != null;
                }
                C5PQ c5pq = (C5PQ) C273418w.A0D(((C139736gO) this.A03).A01);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A02;
                C56332fO c56332fO = (C56332fO) this.A00;
                String str = this.A04;
                String str2 = this.A05;
                if (C18N.A1X(C1CO.A0B(c56332fO, 2), 36323629344248169L)) {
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
                    Long lA0j = AbstractC165617oR.A0j(threadKey);
                    if (lA0j != null) {
                        tTn.A05("thread_fbid", lA0j.toString());
                    }
                    TTn.A01(tTn, threadKey, str, str2, z);
                }
                if (ECG.A1a(C1CO.A08(), 36323629344313706L)) {
                    c56332fO.A0C("event_type", "chat_head");
                    c56332fO.A0C("thread_id", C18O.A0g(threadKey));
                    c56332fO.A0C(TraceFieldType.TransportType, str2);
                    c56332fO.A0E(Boolean.valueOf(z));
                    AbstractC165637oT.A16(c56332fO, threadKey, str);
                    c56332fO.Beo();
                    return;
                }
                return;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                Number number2 = (Number) mailboxNullable.value;
                if (number2 != null) {
                    jLongValue = number2.longValue();
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    c131266Fs = (C131266Fs) AbstractC29061Hl.A06(anonymousClass473, 66407);
                    c59071Thk = new C59071Thk(this.A00, anonymousClass473, this.A03, this.A02, this.A04, this.A05, 0, jLongValue);
                    break;
                } else {
                    return;
                }
            default:
                Number number3 = (Number) AbstractC22359AkK.A0z(obj);
                if (number3 != null) {
                    jLongValue = number3.longValue();
                    c131266Fs = (C131266Fs) AbstractC29061Hl.A06((AnonymousClass473) this.A01, 66407);
                    c59071Thk = new S0K(this.A00, this.A03, this.A02, this.A05, this.A04, 1, jLongValue);
                    break;
                } else {
                    return;
                }
        }
        c131266Fs.A02(c59071Thk, jLongValue);
    }

    @NeverInline
    public S0J(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i) {
        this.f3287$t = i;
        this.A00 = obj;
        this.A02 = obj3;
        this.A01 = obj4;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = obj2;
    }
}
