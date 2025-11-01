package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8y4 */
/* loaded from: classes5.dex */
public final class C190488y4 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final String A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        C03G c03g = new C03G();
        c03g.element = C18O.A0g(threadKey);
        if (threadKey.A15()) {
            ((C112715Pz) C1C7.A05(fbUserSession, 66406)).A01(new C187208rO(c03g, 8), threadKey.A01);
        }
        return (String) c03g.element;
    }

    public static final String A01(Integer num) {
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 3) {
            return "theme";
        }
        if (iIntValue == 0) {
            return "manual";
        }
        if (iIntValue == -3) {
            return "suggestion";
        }
        return null;
    }

    public static final void A02(FbUserSession fbUserSession, C190488y4 c190488y4, Message message, Integer num, int i) {
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c190488y4.A00), C18M.A00(1726));
        if (c62112rgA0A.isSampled()) {
            C9BS c9bs = new C9BS();
            AbstractC93764aE.A0s(c9bs, threadKey, A00(fbUserSession, threadKey));
            c9bs.A01(AbstractC77253iK.A00(threadKey), "type");
            c62112rgA0A.A7h(c9bs, "thread");
            String str = message.A1q;
            c62112rgA0A.A6X("offline_threading_id", str != null ? C18O.A0c(str) : null);
            c62112rgA0A.A6X("magic_word_count_distinct", C18N.A0l(i));
            AbstractC93734aB.A1M(c62112rgA0A, null);
            c62112rgA0A.A7f("magic_word_type", A01(num));
            c62112rgA0A.Beo();
        }
    }

    public final void A03(FbUserSession fbUserSession, ThreadKey threadKey, Integer num, String str) {
        C9BR c9br;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1724));
        if (c62112rgA0A.isSampled()) {
            if (threadKey != null) {
                c9br = new C9BR();
                c9br.A07("id", A00(fbUserSession, threadKey));
                c9br.A07("key", threadKey.A0z());
                c9br.A01(AbstractC77253iK.A00(threadKey), "type");
            } else {
                c9br = null;
            }
            c62112rgA0A.A7h(c9br, "thread");
            AbstractC93734aB.A1M(c62112rgA0A, str);
            c62112rgA0A.A7f("magic_word_type", A01(num));
            c62112rgA0A.Beo();
        }
    }

    public final void A04(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0I(fbUserSession, threadKey);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1722));
        if (c62112rgA0A.isSampled()) {
            C9BQ c9bq = new C9BQ();
            AbstractC93764aE.A0s(c9bq, threadKey, A00(fbUserSession, threadKey));
            c9bq.A01(AbstractC77253iK.A00(threadKey), "type");
            c62112rgA0A.A7f("magic_word", null);
            c62112rgA0A.A7f("emoji", null);
            c62112rgA0A.A7h(c9bq, "thread");
            AbstractC93734aB.A1M(c62112rgA0A, str);
            c62112rgA0A.Beo();
        }
    }

    public final void A05(ThreadKey threadKey, String str) {
        C24750yX.A0I(str, threadKey);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "ls_message_click");
        if (c62112rgA0A.isSampled()) {
            C9BC c9bc = new C9BC();
            c9bc.A01(EnumC125845w6.A0L, "type");
            C9BB c9bb = new C9BB();
            c9bb.A01(C83W.CLICK, "category");
            C9BD c9bd = new C9BD();
            c9bd.A07("id", str);
            C9BE c9be = new C9BE();
            c9be.A07("id", C18O.A0g(threadKey));
            c9be.A07("key", threadKey.A0z());
            c9be.A01(AbstractC77253iK.A00(threadKey), "type");
            AbstractC165637oT.A18(c9bb, c9bc, c9be, c9bd, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}
