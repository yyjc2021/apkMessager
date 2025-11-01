package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class TTy {
    public final C273418w A00 = C273518x.A00(68618);

    @NeverInline
    public TTy() {
    }

    public static final String A00(TTy tTy, String str) {
        return !C18N.A1V(C1DO.A0A, C53222Yx.A00((C53222Yx) C273418w.A0D(tTy.A00)), 36318990783167282L) ? "" : str;
    }

    public static final void A01(C56332fO c56332fO, EnumC77263iL enumC77263iL, EnumC198449Za enumC198449Za, EnumC56823SXl enumC56823SXl, String str) {
        S9T s9t = new S9T();
        AbstractC56224RyX.A0s(enumC198449Za, s9t, str);
        AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iL, c56332fO, s9t);
    }

    public static final void A02(C56332fO c56332fO, EnumC77263iL enumC77263iL, EnumC198449Za enumC198449Za, EnumC56823SXl enumC56823SXl, String str, long j) {
        S9V s9v = new S9V();
        AbstractC56224RyX.A0s(enumC198449Za, s9v, str);
        s9v.A01(enumC56823SXl, "poll_type");
        s9v.A06("options_added", Long.valueOf(j));
        AbstractC56224RyX.A0r(enumC77263iL, c56332fO, s9v);
    }

    public final void A03(EnumC198449Za enumC198449Za, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        String str2 = str;
        EnumC198449Za enumC198449Za2 = enumC198449Za;
        C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(fbUserSession), "new_poll_submit_error"), 176);
        if (c56332fO.A00.isSampled()) {
            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            if (enumC198449Za == null) {
                enumC198449Za2 = EnumC198449Za.UNKNOWN;
            }
            if (threadKey.A15()) {
                C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C59056ThV(c56332fO, enumC77263iLA00, enumC198449Za2, enumC56823SXl, this, str2, 2), threadKey.A01));
                return;
            }
            String strA00 = A00(this, C18O.A0g(threadKey));
            if (str == null) {
                str2 = "";
            }
            S9P s9p = new S9P();
            AbstractC56224RyX.A0s(enumC198449Za2, s9p, strA00);
            s9p.A01(enumC56823SXl, "poll_type");
            s9p.A07("exception_message", str2);
            AbstractC56224RyX.A0r(enumC77263iLA00, c56332fO, s9p);
        }
    }

    public final void A04(EnumC198449Za enumC198449Za, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), "open_existing_poll"), 179);
        if (c56332fO.A00.isSampled()) {
            AbstractC22359AkK.A0r(fbUserSession).A01(new C56323S0r(enumC198449Za, threadKey, c56332fO, this, str, 5), threadKey.A01);
        }
    }

    public final void A05(EnumC198449Za enumC198449Za, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0I(fbUserSession, threadKey);
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), "open_existing_poll"), 179);
        if (c56332fO.A00.isSampled()) {
            String strA00 = A00(this, C18O.A0g(threadKey));
            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            S9R s9r = new S9R();
            C24750yX.A0F(str);
            s9r.A07("question_id", str);
            if (enumC198449Za == null) {
                enumC198449Za = EnumC198449Za.UNKNOWN;
            }
            s9r.A01(enumC198449Za, "entry_point");
            s9r.A01(enumC56823SXl, "poll_type");
            s9r.A07("thread_id", strA00);
            AbstractC56224RyX.A0r(enumC77263iLA00, c56332fO, s9r);
        }
    }

    public final void A06(FbUserSession fbUserSession, ThreadKey threadKey) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(fbUserSession), "change_vote"), 23);
        if (c56332fO.A00.isSampled()) {
            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            if (threadKey.A15()) {
                C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C59012Tgj(3, c56332fO, enumC77263iLA00, enumC56823SXl, this), threadKey.A01));
            } else {
                String strA00 = A00(this, C18O.A0g(threadKey));
                S9K s9k = new S9K();
                s9k.A07("thread_id", strA00);
                AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iLA00, c56332fO, s9k);
            }
        }
    }

    public final void A07(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        String str2 = str;
        C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(fbUserSession), "existing_poll_submit_error"), 48);
        if (c56332fO.A00.isSampled()) {
            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            if (threadKey.A15()) {
                C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C56323S0r(c56332fO, enumC77263iLA00, enumC56823SXl, this, str2, 4), threadKey.A01));
                return;
            }
            String strA00 = A00(this, C18O.A0g(threadKey));
            if (str == null) {
                str2 = "";
            }
            S9L s9l = new S9L();
            s9l.A07("thread_id", strA00);
            s9l.A07("exception_message", str2);
            AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iLA00, c56332fO, s9l);
        }
    }

    public final void A08(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0I(fbUserSession, threadKey);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "remove_poll");
        if (c62112rgA0A.isSampled()) {
            S9S s9s = new S9S();
            s9s.A07("thread_id", A00(this, C18O.A0g(threadKey)));
            s9s.A01(AbstractC77253iK.A00(threadKey), "thread_type");
            if (str != null) {
                s9s.A07("question_id", str);
            }
            c62112rgA0A.A7h(s9s, "poll");
            c62112rgA0A.Beo();
        }
    }
}
