package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONException;

/* renamed from: X.H8u, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35956H8u implements C4LW {

    /* renamed from: $t */
    public final int f2049$t;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final String A08;
    public final String A09;

    public C35956H8u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, String str3, int i, long j) {
        this.f2049$t = i;
        this.A01 = obj6;
        this.A02 = obj;
        this.A03 = obj3;
        this.A07 = str;
        this.A09 = str2;
        this.A06 = obj5;
        this.A04 = obj2;
        this.A05 = obj4;
        this.A08 = str3;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws JSONException {
        if (this.f2049$t == 0) {
            C1073952q c1073952q = (C1073952q) this.A01;
            ThreadKey threadKey = (ThreadKey) this.A06;
            ParticipantInfo participantInfo = (ParticipantInfo) this.A05;
            Message message = (Message) this.A04;
            C1073952q.A02((FbUserSession) this.A02, message, participantInfo, threadKey, (ThreadSummary) this.A03, c1073952q, this.A07, this.A08, this.A09, this.A00);
            return;
        }
        C18960nH.A0H(C1073952q.__redex_internal_original_name, "Failed fetching group thread summary", th);
        ((C1073952q) this.A01).A01.get();
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Failed fetching group thread summary fortype %s with message %s:", this.A08, th.getMessage());
        String str = ((Message) this.A03).A1f;
        String str2 = this.A07;
        String str3 = this.A09;
        C24750yX.A0G(strLocaleSafe, 1);
        C30388EKw.A00("foa_send_notif_failed", str2, str, strLocaleSafe, str3);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        if (this.f2049$t == 0) {
            C1073952q c1073952q = (C1073952q) this.A01;
            ThreadKey threadKey = (ThreadKey) this.A06;
            ParticipantInfo participantInfo = (ParticipantInfo) this.A05;
            C1073952q.A02((FbUserSession) this.A02, (Message) obj, participantInfo, threadKey, (ThreadSummary) this.A03, c1073952q, this.A07, this.A08, this.A09, this.A00);
            return;
        }
        ThreadSummary threadSummary = (ThreadSummary) obj;
        if (threadSummary == null) {
            C18960nH.A0F(C1073952q.__redex_internal_original_name, "Group thread summary is null");
            ((C1073952q) this.A01).A01.get();
            C30388EKw.A00("foa_send_notif_failed", this.A07, ((Message) this.A03).A1f, "Thread summary is null", this.A09);
            return;
        }
        ImmutableList immutableList = C1073952q.A0E;
        ThreadKey threadKey2 = (ThreadKey) this.A06;
        threadKey2.A0x();
        String str = threadSummary.A1s;
        C1073952q c1073952q2 = (C1073952q) this.A01;
        C209239xC c209239xC = (C209239xC) c1073952q2.A04.get();
        FbUserSession fbUserSession = (FbUserSession) this.A02;
        ImmutableList immutableListA00 = c209239xC.A00(fbUserSession, threadSummary);
        ListenableFuture listenableFutureA01 = C1073952q.A01(fbUserSession, threadKey2, c1073952q2);
        C1E6.A0C(c1073952q2.A02, new C35961H8z(this, immutableListA00, threadSummary, str, 9), listenableFutureA01);
    }
}
