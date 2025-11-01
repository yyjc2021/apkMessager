package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.45A */
/* loaded from: classes3.dex */
public final class C45A {
    public final C0M4 A01;
    public final Context A04;
    public final Resources A05;
    public final FbUserSession A06;
    public final C1ZI A0A;
    public final C0M4 A03 = new C271918d(148184);
    public final C0M4 A00 = new C271818c(66011);
    public final C53762aQ A07 = (C53762aQ) AbstractC272018e.A05(65553);
    public final C0M4 A08 = new C271818c(100090);
    public final C0M4 A09 = new C271818c(81983);
    public final C0M4 A02 = new C271818c(32937);

    public C45A(FbUserSession fbUserSession) {
        this.A06 = fbUserSession;
        Context contextA00 = FbInjector.A00();
        this.A04 = contextA00;
        this.A05 = contextA00.getResources();
        Integer num = C1C7.A00;
        this.A01 = new C29931Lm(fbUserSession, 16671);
        this.A0A = ((C1ZH) C272118f.A01(16645)).A00("notification_instance");
    }

    public String A00(FbUserSession fbUserSession, Message message) {
        String strA08;
        C5RE c5re = (C5RE) C272118f.A01(100476);
        C0M4 c0m4 = this.A00;
        C1C7.A04(((C19p) c0m4.get()).A02(), 16774);
        C876846i c876846i = (C876846i) this.A02.get();
        ThreadKey threadKey = message.A0V;
        ParticipantInfo participantInfoA00 = C2NJ.A00(message, c876846i.A06(fbUserSession, threadKey));
        if (participantInfoA00 != null && !AbstractC29281Ij.A0A(participantInfoA00.A0A.A00) && (strA08 = ((C36611i3) C1C7.A04(((C19p) c0m4.get()).A02(), 16671)).A08(participantInfoA00, threadKey)) != null) {
            return strA08;
        }
        String str = message.A1f;
        c5re.A00(fbUserSession, null, "getSenderName", str, null, "Sender name is null, fall back to app name");
        this.A0A.Bet("notif_processing", AbstractC10760Rg.A0k("Sender name is null, fall back to app name", ", messageId:", str));
        return this.A05.getString(2132026101);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A01(Message message, ThreadSummary threadSummary) {
        Resources resources;
        int i;
        ThreadKey threadKey = message.A0V;
        C272118f.A01(68117);
        FbUserSession fbUserSession = this.A06;
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72343982457235741L);
        if (!message.A28 || zA1X) {
            if (threadSummary != null) {
                boolean z = ((C113985Wj) this.A08.get()).A00(fbUserSession, threadSummary);
                C78773lK c78773lK = (C78773lK) this.A09.get();
                boolean zA1O = AnonymousClass001.A1O(zA1X ? c78773lK.A05() : c78773lK.A07(message, threadSummary));
                if (!z && !zA1O) {
                    String strA00 = A00(fbUserSession, message);
                    boolean z2 = threadSummary != null && C2P5.A0F(threadSummary);
                    if (ThreadKey.A0m(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0V(threadKey) || z2 || message.A0L == null || ThreadKey.A0b(threadKey)) {
                        String strA02 = A02(threadSummary);
                        return AbstractC29281Ij.A0A(strA02) ? A00(fbUserSession, message) : strA02;
                    }
                    if (threadKey == null || !threadKey.A16()) {
                        return strA00;
                    }
                    Context context = this.A04;
                    C18O.A1K(context, 0, strA00);
                    if (!strA00.startsWith(C18N.A0t(context, 2132034759))) {
                        return strA00;
                    }
                    String strA0f = C18O.A0f(context, AbstractC26256CaR.A00(context, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED, strA00), 2132034738);
                    C24750yX.A0C(strA0f);
                    return strA0f;
                }
                resources = this.A05;
                i = 2132026101;
            }
        } else {
            resources = this.A04.getResources();
            i = 2132034601;
        }
        return resources.getString(i);
    }

    public String A02(ThreadSummary threadSummary) {
        C5TN c5tnA04;
        if (threadSummary != null && (c5tnA04 = ((C5TM) C1C7.A04(((C19p) this.A00.get()).A02(), 65584)).A04(threadSummary)) != null) {
            String str = c5tnA04.A03;
            if (str != null) {
                return str;
            }
            ImmutableList immutableList = c5tnA04.A02;
            if (!immutableList.isEmpty()) {
                return this.A07.A01(immutableList);
            }
        }
        return "";
    }
}
