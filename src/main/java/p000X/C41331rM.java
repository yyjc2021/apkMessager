package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;

/* renamed from: X.1rM */
/* loaded from: classes2.dex */
public final class C41331rM {
    public AbstractC63362tn A00;
    public AbstractC63362tn A01;
    public final C273418w A02 = C273518x.A00(65727);
    public final Executor A04 = (Executor) C272118f.A01(16436);
    public final C273418w A03 = C273518x.A00(66086);

    /* JADX WARN: Removed duplicated region for block: B:80:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ThreadSummary A00(Long l, String str, String str2, int i, long j, long j2) {
        List listA0t;
        ImmutableList immutableListA01;
        ThreadKey threadKeyA0N = i != 2 ? i != 5 ? i != 201 ? i != 15 ? i != 16 ? ThreadKey.A0N(j, j2) : ThreadKey.A01(j) : ThreadKey.A02(j) : ThreadKey.A0K(j, j2) : ThreadKey.A0P(C2M9.A0H, j) : ThreadKey.A0A(j);
        C2MQ c2mq = new C2MQ();
        c2mq.A02(threadKeyA0N);
        c2mq.A1s = str;
        c2mq.A0c = EnumC28011By.A0M;
        if (str2 != null) {
            List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str2, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                String[] strArrA1b = C18N.A1b(listA0t, 0);
                ImmutableList.Builder builder = ImmutableList.builder();
                while (i < r1) {
                }
                immutableListA01 = C1C4.A01(builder);
                if (immutableListA01.size() != 1) {
                }
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (C18P.A09(listIterator) != 0) {
                        listA0t = C18P.A0t(listA04, listIterator);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                String[] strArrA1b2 = C18N.A1b(listA0t, 0);
                ImmutableList.Builder builder2 = ImmutableList.builder();
                for (String str3 : strArrA1b2) {
                    try {
                        Uri uriA04 = C0C4.A04(str3);
                        if (uriA04 != null) {
                            builder2.add((Object) uriA04);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                immutableListA01 = C1C4.A01(builder2);
                if (immutableListA01.size() != 1) {
                    c2mq.A0S = (Uri) C18N.A0p(immutableListA01);
                } else if (immutableListA01.size() > 1) {
                    if (i == 16) {
                        c2mq.A16 = immutableListA01;
                    } else {
                        c2mq.A1A = immutableListA01;
                    }
                }
            }
        }
        if (l != null) {
            c2mq.A1Z = l;
        }
        return new ThreadSummary(c2mq);
    }

    @NeverInline
    public static final C41321rL A01(C41331rM c41331rM) {
        return (C41321rL) C273418w.A0D(c41331rM.A03);
    }

    public static final ImmutableList A02(C41331rM c41331rM, String str, String str2, String str3) throws NumberFormatException {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (str != null && str2 != null) {
            try {
                Charset charset = StandardCharsets.UTF_8;
                C24750yX.A0D(charset);
                byte[] bytes = str3.getBytes(charset);
                C24750yX.A0C(bytes);
                int i = Integer.parseInt(str);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= bytes.length) {
                        i2 = -1;
                        break;
                    }
                    if ((bytes[i2] & 192) != 128) {
                        if (i3 == i) {
                            break;
                        }
                        i3++;
                    }
                    i2++;
                }
                builder.add((Object) new MessageSearchMatchRangesModel(Integer.parseInt(str2), i2));
            } catch (NumberFormatException unused) {
                C273418w.A06(c41331rM.A02).DBI("MsysSearchMessageFetcher", "matchOffset or offsetLength has number format exception error");
            }
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A03(String str) {
        List listA0t;
        String[] strArrA1b;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (str != null && str.length() != 0) {
            List listA04 = new C03L("\\s+").A04(str, 0);
            if (listA04.isEmpty()) {
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
                while (i < strArrA1b.length) {
                }
            } else {
                ListIterator listIterator = listA04.listIterator(listA04.size());
                while (listIterator.hasPrevious()) {
                    if (C18P.A09(listIterator) != 0) {
                        listA0t = C18P.A0t(listA04, listIterator);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
                for (int i = 0; i < strArrA1b.length; i += 4) {
                    if (Integer.parseInt(strArrA1b[i]) == 5) {
                        builder.add((Object) new MessageSearchMatchRangesModel(Integer.parseInt(strArrA1b[i + 3]), Integer.parseInt(strArrA1b[i + 2])));
                    }
                }
            }
        }
        return C1C4.A01(builder);
    }

    private final void A04(FbUserSession fbUserSession) {
        ((C4GJ) C1C7.A05(fbUserSession, 16585)).A09(new C64182vV(this, 5));
    }

    public static final void A05(FbUserSession fbUserSession, int i) {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99116);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "clearMessageSearchTable");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59028Tgz(c1070751eA07, privacyContextNewPrivacyContextNative, mailboxFeature, iA02, i, 1), false), iA02);
        c1070751eA07.addResultCallback(new MailboxCallback() { // from class: X.3Sp
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        });
    }

    @NeverInline
    public static final void A06(FbUserSession fbUserSession, int i) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 98328);
        C72053Sq c72053Sq = new MailboxCallback() { // from class: X.3Sq
            @Override // com.facebook.msys.mca.MailboxCallback
            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
            }
        };
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new ED9(i, 1, mailboxFeature, mailboxFutureImplA04), false);
        mailboxFutureImplA04.addResultCallback(c72053Sq);
    }

    public static final void A07(FbUserSession fbUserSession, HND hnd, Number number) {
        C24750yX.A0G(fbUserSession, 0);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        C64182vV c64182vV = new C64182vV(hnd, 7);
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A01(null, null, fbUserSession, 99116);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "loadGetOpenThreadKeyFromCutoverThreadKey");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C56322S0q(iA02, 3, mailboxFeature, c1070751eA07, privacyContextNewPrivacyContextNative, number), false), iA02);
        c1070751eA07.addResultCallback(c64182vV);
    }

    @NeverInline
    public static final void A08(FbUserSession fbUserSession, InterfaceC75823dg interfaceC75823dg) {
        C24750yX.A0I(fbUserSession, interfaceC75823dg);
        ((C79463md) C1C7.A05(fbUserSession, 98328)).A00().addResultCallback(new C64182vV(interfaceC75823dg, 6));
    }

    public static final void A09(FbUserSession fbUserSession, MailboxCallback mailboxCallback, String str) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 99116);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA01 = AbstractC62092re.A01(mailboxCallback, c1070751eA07, "loadVerifyOpenMessageExists");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C59029Th1(c1070751eA07, privacyContextNewPrivacyContextNative, mailboxFeature, str, iA01, 2), false), iA01);
    }

    public static final boolean A0A() {
        return ((C462121l) C272118f.A01(67915)).A01() == C21n.A03;
    }

    public final void A0B(FbUserSession fbUserSession, ThreadKey threadKey, HND hnd, String str, long j) {
        C24750yX.A0G(threadKey, 1);
        if (!threadKey.A15()) {
            throw C18N.A0k();
        }
        long j2 = threadKey.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 99116);
        GxY gxY = new GxY(fbUserSession, c273418wA02, AbstractC29061Hl.A02(fbUserSession, 16585), hnd, this, str, j2, j);
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        ((C1070651d) C273418w.A0D(c273418wA02)).A03(privacyContextNewPrivacyContextNative, str, j2).addResultCallback(gxY);
    }

    public final void A0C(FbUserSession fbUserSession, ThreadSummary threadSummary, HNG hng, String str, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(threadSummary, 2);
        if (this.A01 == null) {
            this.A01 = new F7Y(fbUserSession, threadSummary, hng, this, (C1070651d) C1C7.A05(fbUserSession, 99116), str, j);
            A04(fbUserSession);
        }
        A0G(fbUserSession, Long.valueOf(j), str, null, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0D(FbUserSession fbUserSession, ThreadSummary threadSummary, HNG hng, String str, long j, boolean z, boolean z2) {
        boolean z3;
        C24750yX.A0H(fbUserSession, 0, threadSummary);
        ThreadKey threadKey = threadSummary.A0i;
        if (!threadKey.A15()) {
            throw C18N.A0k();
        }
        if (str == null || str.length() == 0) {
            hng.Bwj(C18N.A0c());
            return;
        }
        String strValueOf = String.valueOf(threadKey.A0x());
        long j2 = threadKey.A01;
        C79463md c79463md = (C79463md) C1C7.A05(fbUserSession, 98328);
        Long lValueOf = Long.valueOf(j2);
        if (z2) {
            A01(this);
            z3 = C18N.A1X(C1CO.A03(), 72341615931956542L);
        }
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c79463md, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C59044ThJ(c79463md, mailboxFutureImplA04, lValueOf, str, j, z, z3), false);
        mailboxFutureImplA04.addResultCallback(this.A04, new Gx8(hng, this, fbUserSession, threadSummary, strValueOf, 0));
    }

    public final void A0E(FbUserSession fbUserSession, HNE hne, String str, long j) {
        C18O.A1L(str, 0, fbUserSession);
        ((C79463md) C1C7.A01(null, null, fbUserSession, 98328)).A01(null, str, 10, j).addResultCallback(this.A04, new ECY(hne, this, 12));
    }

    public final void A0F(FbUserSession fbUserSession, HNF hnf, String str) {
        C24750yX.A0G(fbUserSession, 1);
        if (this.A01 == null) {
            this.A01 = new F7V(fbUserSession, hnf, this, (C1070651d) C1C7.A05(fbUserSession, 99116), str);
            A04(fbUserSession);
        }
        A0G(fbUserSession, null, str, null, 1);
    }

    public final void A0G(FbUserSession fbUserSession, Long l, String str, String str2, int i) {
        C24750yX.A0G(fbUserSession, 0);
        if (str == null || str.length() == 0) {
            return;
        }
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "2971616476299527");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        if (str2 != null && this.A01 != null) {
            A04(fbUserSession);
        }
        C1070651d c1070651d = (C1070651d) C1C7.A01(null, null, fbUserSession, 99116);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA02 = AbstractC62092re.A02(c1070751eA07, "issueMessageSearchQuery");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C59072Thl(c1070751eA07, privacyContextNewPrivacyContextNative, c1070651d, l, str, str2, iA02, i), false), iA02);
        c1070751eA07.addResultCallback(new ED9(i, 2, fbUserSession, this));
    }
}
