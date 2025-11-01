package p000X;

import com.facebook.http.interfaces.RequestPriority;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.entity.StringEntity;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NFM {
    public C46891MUx A00;
    public C46928MWr A01;
    public Integer A02;
    public List A03;
    public List A04;
    public AtomicBoolean A05;
    public String[] A06;

    private String A00() {
        List list;
        C46928MWr c46928MWr = this.A01;
        int iA00 = c46928MWr.A00();
        if (iA00 < 0 || iA00 > 2) {
            throw AbstractC10760Rg.A03("unknown ref type: ", iA00);
        }
        int iA002 = c46928MWr.A00();
        if (iA00 == 0) {
            list = this.A03;
        } else {
            if (iA00 != 1) {
                return this.A06[iA002];
            }
            list = this.A04;
        }
        return C18N.A0w(list, iA002);
    }

    private void A01(int i, String str) {
        Integer num = this.A02;
        if (num != null) {
            try {
                C46891MUx c46891MUx = this.A00;
                String[] strArr = this.A06;
                int iIntValue = num.intValue();
                NLM nlm = c46891MUx.A03;
                C28051Cd c28051Cd = c46891MUx.A04;
                C48c c48cA0V = C18P.A0V(nlm.A01);
                c48cA0V.CkB(C18N.A0S(c28051Cd, "createdAtMs"), C18P.A0D(nlm.A00));
                c48cA0V.Ck8(C18N.A0S(c28051Cd, "ttlMs"), iIntValue);
                c48cA0V.CkF(C18N.A0S(c28051Cd, String.valueOf(0)), strArr[0]);
                c48cA0V.CkF(C18N.A0S(c28051Cd, String.valueOf(1)), strArr[1]);
                c48cA0V.CkF(C18N.A0S(c28051Cd, String.valueOf(2)), strArr[2]);
                c48cA0V.CkF(C18N.A0S(c28051Cd, String.valueOf(3)), strArr[3]);
                c48cA0V.commitImmediately();
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
        }
        try {
            C46891MUx c46891MUx2 = this.A00;
            MQT mqt = new MQT();
            mqt.A00 = i;
            mqt.A01 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c46891MUx2.A05.set(mqt);
        } catch (RuntimeException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0293, code lost:
    
        r4.set(r13, r3.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r4 = r25.A04;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.OKL] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.apache.http.client.methods.HttpGet] */
    /* JADX WARN: Type inference failed for: r5v2, types: [org.apache.http.client.methods.HttpUriRequest] */
    /* JADX WARN: Type inference failed for: r5v3, types: [org.apache.http.client.methods.HttpPost] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(int i, Throwable th) {
        C46928MWr c46928MWr;
        int iA00;
        int iA002;
        StringBuilder sbA0n;
        String strA00;
        boolean z;
        int i2;
        LinkedHashMap linkedHashMapA10;
        C48161Muv c48161Muv;
        C47715Mn0 c47715Mn0;
        ?? httpGet;
        int i3;
        OKL okl;
        int i4 = i;
        ?? e = th;
        if (!this.A05.compareAndSet(false, true)) {
            throw AnonymousClass001.A0T("Reentering Headwind Context while still proceeding");
        }
        loop0: while (true) {
            boolean z2 = true;
            while (true) {
                String string = null;
                if (i4 == 0) {
                    if (!z2) {
                        A01(0, null);
                        return;
                    }
                    try {
                        c46928MWr = this.A01;
                        iA00 = c46928MWr.A00();
                    } catch (OKL e2) {
                        e = e2;
                        i4 = e.errorCode;
                    } catch (RuntimeException e3) {
                        e = e3;
                        i4 = 1;
                        string = e.toString();
                        A01(i4, string);
                        return;
                    }
                    if (iA00 != 0) {
                        if (iA00 == 1) {
                            iA002 = c46928MWr.A00();
                            String strA002 = A00();
                            String strA003 = A00();
                            List list = this.A04;
                            sbA0n = AnonymousClass001.A0n(strA002);
                            sbA0n.append(strA003);
                            break;
                        }
                        if (iA00 == 2) {
                            int iA003 = c46928MWr.A00();
                            int iA004 = c46928MWr.A00();
                            int iA005 = c46928MWr.A00();
                            String strA004 = A00();
                            strA00 = A00();
                            z = !A00().isEmpty();
                            boolean z3 = !A00().isEmpty();
                            String strA005 = A00();
                            i2 = Integer.parseInt(A00());
                            String strA006 = A00();
                            String strA007 = A00();
                            linkedHashMapA10 = C18N.A10();
                            for (String str : strA005.split("\n")) {
                                String[] strArrSplit = str.split(":", 2);
                                if (strArrSplit.length == 2) {
                                    linkedHashMapA10.put(strArrSplit[0], strArrSplit[1]);
                                }
                            }
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (String str2 : strA006.split("\n")) {
                                try {
                                    AnonymousClass001.A1J(arrayListA0t, Integer.parseInt(str2));
                                } catch (NumberFormatException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            this.A05.set(false);
                            C46891MUx c46891MUx = this.A00;
                            c48161Muv = new C48161Muv(this, arrayListA0t, iA003, iA004, iA005);
                            c47715Mn0 = c46891MUx.A01;
                            if (z3) {
                                OKL okl2 = new OKL("Insecure HTTPS not supported");
                                okl2.errorCode = 9;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (!c48161Muv.A00.compareAndSet(false, true)) {
                                    throw AnonymousClass001.A0T("HttpRequest already handled");
                                }
                                c48161Muv.A04.A02(9, okl2);
                                return;
                            }
                            if ("GET".equalsIgnoreCase(strA004)) {
                                httpGet = new HttpGet(strA00);
                                break loop0;
                            }
                            if (!"POST".equalsIgnoreCase(strA004)) {
                                throw new OKL(5);
                            }
                            httpGet = new HttpPost(strA00);
                            try {
                                httpGet.setEntity(new StringEntity(strA007, "UTF-8"));
                                break loop0;
                            } catch (UnsupportedEncodingException e5) {
                                i3 = 8;
                                okl = new OKL(e5.getMessage());
                                okl.errorCode = i3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                throw okl;
                            }
                        }
                        if (iA00 == 3) {
                            this.A00.A02.A02(A00());
                            break;
                        }
                        if (iA00 != 4) {
                            if (iA00 != 6) {
                                if (iA00 != 7) {
                                    throw AbstractC10760Rg.A03("invalid opcode: ", iA00);
                                }
                                if (!A00().equals(A00())) {
                                    i3 = 10;
                                    okl = new OKL("Refs not equal");
                                    break;
                                }
                            } else {
                                int i5 = Integer.parseInt(A00());
                                String strA008 = A00();
                                String strA009 = A00();
                                String strA0010 = A00();
                                String strA0011 = A00();
                                this.A02 = Integer.valueOf(i5);
                                String[] strArr = this.A06;
                                strArr[0] = strA008;
                                strArr[1] = strA009;
                                strArr[2] = strA0010;
                                strArr[3] = strA0011;
                            }
                        } else {
                            iA002 = c46928MWr.A00();
                            String strA0012 = A00();
                            String strA0013 = A00();
                            int i6 = Integer.parseInt(A00());
                            boolean z4 = !A00().isEmpty();
                            boolean z5 = !A00().isEmpty();
                            boolean z6 = !A00().isEmpty();
                            boolean z7 = !A00().isEmpty();
                            try {
                                Matcher matcher = Pattern.compile(AbstractC10760Rg.A0Z((z6 || z7) ? AbstractC10760Rg.A0x("(?", z6 ? "i" : "", z7 ? "m" : "", ")") : "", strA0012)).matcher(strA0013);
                                sbA0n = AnonymousClass001.A0k();
                                boolean z8 = true;
                                while (true) {
                                    if (matcher.find()) {
                                        if (!z8) {
                                            sbA0n.append("\n");
                                        }
                                        try {
                                            sbA0n.append(matcher.group(i6));
                                            z8 = false;
                                            if (!z4) {
                                                break;
                                            }
                                        } catch (IndexOutOfBoundsException unused) {
                                            throw new OKL(4);
                                        }
                                    } else if (z8 && !z5) {
                                        throw new OKL(2);
                                    }
                                }
                            } catch (Exception unused2) {
                                throw new OKL(3);
                            }
                        }
                    } else {
                        z2 = false;
                    }
                } else if (e != 0) {
                }
            }
        }
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            httpGet.setHeader(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        C2q2 c2q2A00 = C61402qR.A00(AbstractC10760Rg.A0Z("Headwind: ", strA00), OJn.A00, httpGet);
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        if (i2 > 0) {
            c2q2A00.A04 = i2;
        }
        if (!z) {
            HttpClientParams.setRedirecting(httpGet.getParams(), false);
        }
        C1E6.A0E(L9u.A00(c48161Muv, c47715Mn0, 13), ((C60192oE) c47715Mn0.A00.get()).A00(c2q2A00.A00()).A02, C85753z1.A00);
    }
}
