package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;

/* loaded from: classes7.dex */
public final class GS4 {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public GEW A04;

    /* JADX WARN: Multi-variable type inference failed */
    public static C31686Eqn A00(ImmutableList immutableList, String str) {
        String strA0m;
        String strA0m2;
        if (immutableList != null && !immutableList.isEmpty()) {
            if (immutableList.size() == 1) {
                return ((C58462jc) immutableList.get(0)).A18();
            }
            if (immutableList.size() == 2) {
                C31686Eqn c31686EqnA18 = ((C58462jc) immutableList.get(0)).A18();
                C31686Eqn c31686EqnA182 = ((C58462jc) immutableList.get(1)).A18();
                if (c31686EqnA18 != null && (strA0m2 = c31686EqnA18.A0m()) != null && !strA0m2.equals(str)) {
                    return c31686EqnA18;
                }
                if (c31686EqnA182 != null && (strA0m = c31686EqnA182.A0m()) != null && !strA0m.equals(str)) {
                    return c31686EqnA182;
                }
            }
            C18960nH.A0E("SearchFetcherHelper", " null other user in canonical thread");
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x011e  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ThreadSummary A01(C58462jc c58462jc, GS4 gs4) {
        C2MQ c2mqA0U;
        String strA0t;
        C51b c51b;
        String strA0n;
        ImmutableList immutableListA04;
        ImmutableList immutableListA042;
        ?? A04 = 241987690;
        HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 241987690, 1710897872);
        if (ht4A0J != null) {
            String strA0t2 = ht4A0J.A0t(1930607596);
            if (strA0t2 == null) {
                C18960nH.A0E("SearchFetcherHelper", "getGroupThreadKey() or getGroupThreadKey().getThreadFbid() returned null");
                return null;
            }
            c2mqA0U = ECG.A0U(ThreadKey.A0A(Long.valueOf(strA0t2).longValue()));
            c2mqA0U.A0c = EnumC28011By.A0M;
            C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1224321666, -2053575892);
            if (c58462jcA0K != null && (immutableListA042 = gs4.A04(c58462jcA0K.A1J(874013709))) != null) {
                c2mqA0U.A1B = immutableListA042;
            }
            String strA0t3 = c58462jc.A0t(1930845088);
            if (strA0t3 != null) {
                c2mqA0U.A1s = strA0t3;
            }
            HT4 ht4A0Q = ECF.A0Q(c58462jc, C58462jc.class, 1706599295);
            if (ht4A0Q != null) {
                String strA0n2 = ht4A0Q.A0n();
                if (!AbstractC29281Ij.A0A(strA0n2)) {
                    A04 = C0C4.A04(strA0n2);
                }
            }
            return ECF.A0q(c2mqA0U);
        }
        HT4 ht4A0J2 = C18N.A0J(c58462jc, C58462jc.class, -1429891371, 1591524491);
        if (ht4A0J2 == null || (strA0t = ht4A0J2.A0t(1333068768)) == null) {
            C18960nH.A0E("SearchFetcherHelper", "getCanonicalThreadKey() or getCanonicalThreadKey().getOtherUserId() returned null");
            return null;
        }
        String str = ((User) AbstractC272018e.A07(FbInjector.A00(), 69404)).A17;
        ThreadKey threadKeyA0N = ThreadKey.A0N(Long.valueOf(strA0t).longValue(), Long.valueOf(str).longValue());
        C58462jc c58462jcA0K2 = C18N.A0K(c58462jc, -1224321666, -2053575892);
        ImmutableList immutableListA1J = c58462jcA0K2 == null ? null : c58462jcA0K2.A1J(874013709);
        C31686Eqn c31686EqnA00 = A00(immutableListA1J, str);
        if (c31686EqnA00 == null) {
            return null;
        }
        String typeName = c31686EqnA00.getTypeName();
        if (typeName == null) {
            c51b = C51b.A07;
            if (c51b == C51b.A06) {
                threadKeyA0N = ThreadKey.A0K(Long.parseLong(strA0t), Long.parseLong(str));
            }
            C58462jc c58462jcA0K3 = C18N.A0K(c31686EqnA00, -1058332932, 1679342960);
            strA0n = c58462jcA0K3 != null ? c58462jcA0K3.A0n() : null;
            immutableListA04 = gs4.A04(immutableListA1J);
            c2mqA0U = ECG.A0U(threadKeyA0N);
            c2mqA0U.A1s = c31686EqnA00.A0l();
            c2mqA0U.A0c = EnumC28011By.A0M;
            if (immutableListA04 != null) {
                c2mqA0U.A1B = immutableListA04;
            }
            if (strA0n != null) {
                A04 = C0C4.A04(strA0n);
            }
        } else {
            if (typeName.equals("XFBMSGRMetaManagedGenerativeAIBot")) {
                c51b = C51b.A06;
            } else if (typeName.equals("Page")) {
                c51b = C51b.A0U;
            }
            if (c51b == C51b.A06) {
            }
            C58462jc c58462jcA0K32 = C18N.A0K(c31686EqnA00, -1058332932, 1679342960);
            if (c58462jcA0K32 != null) {
            }
            immutableListA04 = gs4.A04(immutableListA1J);
            c2mqA0U = ECG.A0U(threadKeyA0N);
            c2mqA0U.A1s = c31686EqnA00.A0l();
            c2mqA0U.A0c = EnumC28011By.A0M;
            if (immutableListA04 != null) {
            }
            if (strA0n != null) {
            }
        }
        return ECF.A0q(c2mqA0U);
        c2mqA0U.A0S = A04;
        return ECF.A0q(c2mqA0U);
    }

    public static C51b A02(C58462jc c58462jc, ThreadSummary threadSummary) {
        if (c58462jc.A0L(241987690, C58462jc.class, 1710897872) != null) {
            if (threadSummary != null) {
                return C1070551c.A01(threadSummary);
            }
            return null;
        }
        C58462jc c58462jcA0K = C18N.A0K(c58462jc, -1224321666, -2053575892);
        C31686Eqn c31686EqnA00 = A00(c58462jcA0K == null ? null : c58462jcA0K.A1J(874013709), ((User) AbstractC272018e.A07(FbInjector.A00(), 69404)).A17);
        if (c31686EqnA00 == null) {
            return null;
        }
        String typeName = c31686EqnA00.getTypeName();
        if (typeName != null) {
            if (typeName.equals("XFBMSGRMetaManagedGenerativeAIBot")) {
                return C51b.A06;
            }
            if (typeName.equals("Page")) {
                return C51b.A0U;
            }
        }
        return C51b.A07;
    }

    public static ImmutableList.Builder A03(C31687Eqo c31687Eqo) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C58462jc c58462jcA0K = C18N.A0K(c31687Eqo, -1224321666, 915169554);
        if (c58462jcA0K != null) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListA0c = c31687Eqo.A0c(-253143335, C58462jc.class, 578735763);
            if (immutableListA0c != null) {
                C4GG it = immutableListA0c.iterator();
                while (it.hasNext()) {
                    hashSetA0x.add(ECI.A12(it));
                }
            }
            C4GG it2 = c58462jcA0K.A1J(225299949).iterator();
            while (it2.hasNext()) {
                HT4 ht4A0J = C18N.A0J(AbstractC93734aB.A0V(it2), C58462jc.class, 266399994, -17391336);
                if (ht4A0J != null) {
                    C2ME c2me = new C2ME();
                    C79113lz c79113lzA0l = ECF.A0l();
                    String strA0m = ht4A0J.A0m();
                    c79113lzA0l.A0A = C18N.A0a(strA0m);
                    c79113lzA0l.A0E = ht4A0J.A0l();
                    c79113lzA0l.A0D = "";
                    c79113lzA0l.A08 = ECH.A0F(ht4A0J);
                    c2me.A01(c79113lzA0l.A00());
                    c2me.A02(hashSetA0x.contains(strA0m) ? C2MG.A05 : C2MG.A04);
                    builder.add((Object) new ThreadParticipant(c2me));
                }
            }
        }
        return builder;
    }

    private ImmutableList A04(ImmutableList immutableList) {
        String strA0m;
        String strA0l;
        if (immutableList == null) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(ECW.A00(this, 42), immutableList)).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            if (ht4A0V == null || (strA0m = ht4A0V.A0m()) == null || (strA0l = ht4A0V.A0l()) == null) {
                C18960nH.A0E("SearchFetcherHelper", "null participant, id, or name.");
            } else {
                C79113lz c79113lzA0l = ECF.A0l();
                c79113lzA0l.A0A = C18N.A0a(strA0m);
                c79113lzA0l.A0E = strA0l;
                c79113lzA0l.A0D = "";
                c79113lzA0l.A08 = ECH.A0F(ht4A0V);
                builder.add((Object) ECJ.A0J(c79113lzA0l));
            }
        }
        return builder.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public User A05(C31687Eqo c31687Eqo) {
        C2LD c2ld;
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(c31687Eqo.A0m());
        c1cpA0g.A00(ECH.A0F(c31687Eqo));
        c1cpA0g.A0S = new Name(null, null, c31687Eqo.A0l());
        c1cpA0g.A1O = c31687Eqo.A0t(-265713450);
        c1cpA0g.A1d = c31687Eqo.getBooleanValue(-401406676);
        c1cpA0g.A01 = (float) c31687Eqo.getDoubleValue(-29772510);
        C58462jc c58462jcA0K = C18N.A0K(c31687Eqo, 661774770, 406913835);
        String strA0k = null;
        if (c58462jcA0K != null) {
            ImmutableList immutableListA1J = c58462jcA0K.A1J(1987300124);
            if (!immutableListA1J.isEmpty() && AbstractC165607oQ.A0G(immutableListA1J, 0).A0Q(C58462jc.class, 270580075) != null) {
                strA0k = ECF.A0N(AbstractC165607oQ.A0G(immutableListA1J, 0), C58462jc.class, 270580075).A0k();
            }
        }
        c1cpA0g.A1X = strA0k;
        ECJ.A14(c31687Eqo, c1cpA0g);
        C8N1 c8n1 = (C8N1) c31687Eqo.A0h(C8N1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1907103615);
        if (c8n1 != null) {
            switch (c8n1.ordinal()) {
                case 5:
                    c2ld = C2LD.A05;
                    break;
                case 6:
                    c2ld = C2LD.A06;
                    break;
                case 7:
                    c2ld = C2LD.A07;
                    break;
                case 9:
                    c2ld = C2LD.A09;
                    break;
                case 15:
                    c2ld = C2LD.A0F;
                    break;
                case 17:
                    c2ld = C2LD.A0H;
                    break;
                case 20:
                    c2ld = C2LD.A0I;
                    break;
                case 24:
                    c2ld = C2LD.A0K;
                    break;
                default:
                    c2ld = C2LD.A0L;
                    break;
            }
        }
        c1cpA0g.A0Z = c2ld;
        c1cpA0g.A1g = c31687Eqo.getBooleanValue(306587367);
        c1cpA0g.A1n = c31687Eqo.getBooleanValue(715993815);
        boolean booleanValue = c31687Eqo.getBooleanValue(-220546204);
        c1cpA0g.A1e = booleanValue;
        c1cpA0g.A0l = EL7.A04((ELG) c31687Eqo.A0L(1737943201, ELG.class, -58880199));
        c1cpA0g.A2M = c31687Eqo.getBooleanValue(1565553213);
        HT4 ht4A0J = C18N.A0J(c31687Eqo, C58462jc.class, -1479097612, -1258965222);
        if (ht4A0J != null) {
            c1cpA0g.A22 = ht4A0J.getBooleanValue(-777550868);
            c1cpA0g.A23 = ht4A0J.getBooleanValue(-143789102);
        }
        C58462jc c58462jcA0K2 = C18N.A0K(c31687Eqo, -1058332932, 1679342960);
        if (c58462jcA0K2 != null) {
            String strA0n = c58462jcA0K2.A0n();
            c1cpA0g.A1U = strA0n;
            ECI.A1S(c1cpA0g, strA0n, ((C56662gH) this.A01.get()).A01());
        }
        if (booleanValue) {
            c1cpA0g.A0g = ELB.A00(c31687Eqo);
            C31702Er3 c31702Er3A00 = C31687Eqo.A00(c31687Eqo);
            c1cpA0g.A0f = c31702Er3A00 != null ? ECJ.A0W(c31702Er3A00) : null;
        }
        if (ht4A0J != null) {
            c1cpA0g.A0j = C176518Mc.A01((ELK) ht4A0J.A0h(ELK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -483544115));
            c1cpA0g.A03(AbstractC1920093d.A02((C8N0) ht4A0J.A0h(C8N0.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1228196154)));
        }
        String strA0t = c31687Eqo.A0t(-1843381686);
        if (!AbstractC29281Ij.A0A(strA0t)) {
            c1cpA0g.A1P = strA0t;
        }
        long jA07 = ECF.A07(c31687Eqo, 1262854404);
        c1cpA0g.A0F = jA07;
        Capabilities capabilitiesA03 = Capabilities.A01.A03(new long[]{0, jA07});
        c1cpA0g.A1i = capabilitiesA03.A00(76);
        c1cpA0g.A1w = capabilitiesA03.A00(83);
        return ECF.A11(c1cpA0g);
    }
}
