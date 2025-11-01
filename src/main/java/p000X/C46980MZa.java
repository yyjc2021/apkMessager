package p000X;

import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.MZa */
/* loaded from: classes9.dex */
public final class C46980MZa {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C28061Ce A05;

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0013, code lost:
    
        if (r11.contains(r10) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ca, code lost:
    
        if (r10.equals(r0) == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C118455hk A00(String str, String str2, List list) {
        String strA00;
        this.A01.get();
        if (list != null) {
            if (!list.contains("all")) {
            }
            C0M4 c0m4 = this.A04;
            c0m4.get();
            C28061Ce c28061Ce = this.A05;
            C28061Ce c28061Ce2 = NLM.A02;
            C28061Ce c28061CeA06 = c28061Ce.A06(AbstractC10760Rg.A0Z(str, "/"));
            NLM nlm = (NLM) c0m4.get();
            C1BN.A0B();
            String[] strArrA01 = nlm.A01(c28061CeA06);
            long jAxM = C18N.A0Q(nlm.A01).AxM(C18N.A0S(c28061CeA06, "createdAtMs"), -1L);
            int days = (int) TimeUnit.MILLISECONDS.toDays(C18N.A05(r5, C18N.A0S(c28061CeA06, "ttlMs")) + AbstractC22360AkL.A08());
            String str3 = strArrA01[3];
            String str4 = strArrA01[2];
            C118455hk c118455hk = new C118455hk();
            c118455hk.A01 = jAxM;
            c118455hk.A02 = str3;
            c118455hk.A03 = str4;
            c118455hk.A00 = days;
            return c118455hk;
        }
        switch (str2.hashCode()) {
            case -1371732749:
                strA00 = AbstractC36434HSp.A00(427);
                break;
            case -964702720:
                strA00 = "reg_confirmation";
                break;
            case -928605645:
                strA00 = ECE.A00(533);
                break;
            case -79952443:
                strA00 = AbstractC93724aA.A00(1190);
                break;
            case 43563737:
                strA00 = "e2e_test";
                break;
            case 103149417:
                strA00 = "login";
                break;
            case 194665278:
                strA00 = "mobile_center_on_demand";
                break;
            case 1016980192:
                strA00 = AbstractC36434HSp.A00(290);
                break;
            case 1047116752:
                strA00 = "login_prefill";
                break;
            case 1677656584:
                strA00 = AbstractC36434HSp.A00(426);
                break;
            case 1784172763:
                strA00 = "upgrade_interstitial_on_demand";
                break;
            case 1993772541:
                strA00 = "reg_masked_prefill";
                break;
            default:
                ((NLO) this.A03.get()).A02(AbstractC10760Rg.A0Z("usage_denied:", str2));
                return null;
        }
    }

    public SettableFuture A01(String str, String str2) {
        byte[] bArrDecode = Base64.decode(str, 0);
        C46928MWr c46928MWr = new C46928MWr();
        c46928MWr.A00 = 0;
        c46928MWr.A01 = bArrDecode;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        byte b = bArrDecode[0];
        c46928MWr.A00 = 1;
        if (b == -121) {
            byte b2 = bArrDecode[1];
            c46928MWr.A00 = 2;
            if (b2 == 11) {
                byte b3 = bArrDecode[2];
                c46928MWr.A00 = 3;
                if (b3 == 53) {
                    int iA00 = c46928MWr.A00();
                    int iA002 = c46928MWr.A00();
                    ArrayList arrayListA0u = AnonymousClass001.A0u(iA002);
                    for (int i = 0; i < iA002; i++) {
                        int iA003 = c46928MWr.A00();
                        try {
                            String str3 = new String(c46928MWr.A01, c46928MWr.A00, iA003, "UTF-8");
                            c46928MWr.A00 += iA003;
                            arrayListA0u.add(str3);
                        } catch (UnsupportedEncodingException e) {
                            throw C18N.A0r("unsupported utf-8", e);
                        }
                    }
                    FbUserSession fbUserSession = this.A00;
                    C47715Mn0 c47715Mn0 = (C47715Mn0) this.A02.get();
                    NLO nlo = (NLO) this.A03.get();
                    C0M4 c0m4 = this.A04;
                    NLM nlm = (NLM) c0m4.get();
                    c0m4.get();
                    C28061Ce c28061Ce = this.A05;
                    C28061Ce c28061Ce2 = NLM.A02;
                    C28061Ce c28061CeA06 = c28061Ce.A06(AbstractC10760Rg.A0Z(str2, "/"));
                    C46891MUx c46891MUx = new C46891MUx();
                    c46891MUx.A05 = C18N.A0f();
                    c46891MUx.A00 = fbUserSession;
                    c46891MUx.A01 = c47715Mn0;
                    c46891MUx.A02 = nlo;
                    c46891MUx.A03 = nlm;
                    c46891MUx.A04 = c28061CeA06;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C46928MWr c46928MWr2 = new C46928MWr();
                    c46928MWr2.A00 = 0;
                    c46928MWr2.A01 = c46928MWr.A01;
                    c46928MWr2.A00 = c46928MWr.A00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    NFM nfm = new NFM();
                    nfm.A02 = null;
                    nfm.A05 = AbstractC36435HSq.A1K(false);
                    nfm.A01 = c46928MWr2;
                    nfm.A03 = arrayListA0u;
                    nfm.A00 = c46891MUx;
                    nfm.A04 = AnonymousClass001.A0u(iA00);
                    for (int i2 = 0; i2 < iA00; i2++) {
                        nfm.A04.add("");
                    }
                    nfm.A06 = c46891MUx.A03.A01(c46891MUx.A04);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    nfm.A02(0, null);
                    return c46891MUx.A05;
                }
            }
        }
        throw AnonymousClass001.A0L("bad header");
    }

    public String A02() {
        String strGroup;
        String str;
        NLM nlm = (NLM) this.A04.get();
        C28061Ce c28061Ce = this.A05;
        HashMap mapA0w = AnonymousClass001.A0w();
        Pattern patternCompile = Pattern.compile("^([^/]+)/0$");
        Iterator it = C18N.A0Q(nlm.A01).AvC(c28061Ce).iterator();
        while (it.hasNext()) {
            Matcher matcher = patternCompile.matcher(((C4JC) it.next()).A02(c28061Ce));
            if (matcher.matches() && (strGroup = matcher.group(1)) != null && !strGroup.isEmpty() && (str = nlm.A01(c28061Ce.A06(AbstractC10760Rg.A0Z(strGroup, "/")))[0]) != null && !str.isEmpty()) {
                mapA0w.put(strGroup, str);
            }
        }
        try {
            return C37991kY.A00().A0T(mapA0w);
        } catch (AbstractC79203mA e) {
            C18960nH.A0H("HeadwindFb4aStorage", "Cannot serialize cursor", e);
            return "{}";
        }
    }
}
