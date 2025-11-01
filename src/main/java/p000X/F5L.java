package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import java.util.Map;

/* loaded from: classes7.dex */
public final class F5L extends AbstractC35722Gzq {
    public FbUserSession A00;
    public C0M4 A01;
    public C101144ns A02;
    public C101054ni A03;
    public C82823sl A04;
    public C34589Gc0 A05;
    public GQV A06;

    public Bundle A0g(ThreadKey threadKey, UserKey userKey, long j, long j2) {
        SQLiteDatabase sQLiteDatabaseA0F = AbstractC93754aD.A0F(((C100654n3) this.A01.get()).A0F);
        AbstractC058503g.A01(sQLiteDatabaseA0F, 1357587396);
        try {
            ContentValues contentValuesA0A = AbstractC93734aB.A0A();
            AbstractC93744aC.A15(contentValuesA0A, "last_read_receipt_time", j);
            AbstractC93744aC.A15(contentValuesA0A, "last_read_receipt_watermark_time", j2);
            ECI.A1B(contentValuesA0A, sQLiteDatabaseA0F, AbstractC105354x7.A00(new C38171l0("thread_key", threadKey.toString()), new C38171l0("user_key", userKey.toString())), "thread_participants");
            sQLiteDatabaseA0F.setTransactionSuccessful();
            AbstractC058503g.A03(sQLiteDatabaseA0F, 572231940);
            ThreadSummary threadSummaryA0D = this.A03.A0D(threadKey);
            Bundle bundleA0G = C18N.A0G();
            if (threadSummaryA0D != null) {
                bundleA0G.putParcelable("threadSummary", threadSummaryA0D);
            }
            return bundleA0G;
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabaseA0F, 1357976239);
            throw th;
        }
    }

    public void A0h(Bundle bundle, long j) {
        ThreadSummary threadSummaryA0o = ECF.A0o(bundle, "threadSummary");
        if (threadSummaryA0o != null) {
            this.A02.A03.A0c(threadSummaryA0o);
            C34589Gc0 c34589Gc0 = this.A05;
            Map map = c34589Gc0.A06;
            ThreadKey threadKey = threadSummaryA0o.A0i;
            FbUserSession fbUserSession = c34589Gc0.A00;
            Bundle bundleA0G = C18N.A0G();
            C142136ks c142136ks = (C142136ks) C1C7.A04(fbUserSession, 49551);
            long j2 = threadSummaryA0o.A0N;
            if (threadKey.A06 == C2M9.A0M) {
                ThreadParticipant threadParticipantA07 = c142136ks.A01.A07(threadSummaryA0o);
                if (threadParticipantA07 != null && threadParticipantA07.A03 >= j2) {
                    bundleA0G = C1OF.A00(FbTraceNode.A03, EnumC114065Wr.READ_RECEIPT, threadKey, j, threadSummaryA0o.A0L);
                }
            } else {
                Object objA1B = ECF.A1B();
                C4GG it = threadSummaryA0o.A1B.iterator();
                while (it.hasNext()) {
                    ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(it);
                    if (!Objects.equal(objA1B, C2NN.A00(threadParticipantA0j)) && threadParticipantA0j.A03 < j2) {
                        break;
                    }
                }
                bundleA0G = C1OF.A00(FbTraceNode.A03, EnumC114065Wr.READ_RECEIPT, threadKey, j, threadSummaryA0o.A0L);
            }
            map.put(threadKey, bundleA0G);
        }
    }

    @Override // p000X.InterfaceC36357HPi
    public void BQA(Bundle bundle, C34199GCc c34199GCc) {
        A0h(bundle, ((H59) C32394FEw.A00((C32394FEw) c34199GCc.A02, 19)).actionTimestampMs.longValue());
    }
}
