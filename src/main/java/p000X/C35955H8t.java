package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.collect.ImmutableList;
import org.json.JSONException;

/* renamed from: X.H8t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35955H8t implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C2NK A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ ParticipantInfo A04;
    public final /* synthetic */ ThreadKey A05;
    public final /* synthetic */ ThreadSummary A06;
    public final /* synthetic */ C1073952q A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;

    public C35955H8t(FbUserSession fbUserSession, C2NK c2nk, Message message, ParticipantInfo participantInfo, ThreadKey threadKey, ThreadSummary threadSummary, C1073952q c1073952q, String str, String str2, String str3, long j) {
        this.A07 = c1073952q;
        this.A01 = fbUserSession;
        this.A02 = c2nk;
        this.A04 = participantInfo;
        this.A03 = message;
        this.A05 = threadKey;
        this.A08 = str;
        this.A06 = threadSummary;
        this.A09 = str2;
        this.A0A = str3;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C18960nH.A0Q(C1073952q.__redex_internal_original_name, th, "Unable to fetch server thread key");
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        Long l;
        String str = (String) obj;
        C1073952q c1073952q = this.A07;
        FbUserSession fbUserSession = this.A01;
        C2NK c2nk = this.A02;
        ParticipantInfo participantInfo = this.A04;
        String strA00 = c2nk.A00(participantInfo);
        String str2 = participantInfo.A0G.f3830id;
        Message message = this.A03;
        String str3 = message.A1f;
        String strA13 = AbstractC93734aB.A13(message);
        long j = message.A05;
        ImmutableList immutableList = C1073952q.A0E;
        String strA01 = ((C209239xC) c1073952q.A04.get()).A01(message);
        ImmutableList immutableList2 = message.A10;
        ThreadKey threadKey = this.A05;
        boolean zA15 = threadKey.A15();
        String str4 = this.A08;
        int iA00 = C1073952q.A00(message, c1073952q);
        SecretString secretString = participantInfo.A0C;
        String strA132 = null;
        String str5 = secretString != null ? secretString.A00 : null;
        String string = Long.toString(threadKey.A05);
        ThreadSummary threadSummary = this.A06;
        if (threadSummary != null && (l = threadSummary.A1Y) != null) {
            strA132 = ECG.A13(l);
        }
        C1073952q.A04(fbUserSession, c1073952q, null, null, immutableList2, null, strA00, str2, str3, strA13, str, null, strA01, str4, str5, string, strA132, this.A09, this.A0A, iA00, j, this.A00, false, zA15);
    }
}
