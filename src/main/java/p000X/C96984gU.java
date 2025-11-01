package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.4gU */
/* loaded from: classes4.dex */
public final class C96984gU implements C45X {
    @Override // p000X.C45X
    public String BEC() {
        return "PrivacyXAppInit";
    }

    @Override // p000X.C45X
    public void init() {
        String strA00;
        C09L[] c09lArr;
        int i;
        int iA03 = C0DX.A03(225967299);
        C0NX c0nxA0X = C18P.A0X();
        C1BN.A0A();
        int iA08 = C18N.A08(C1CO.A08(), 36597347609743148L);
        if (iA08 <= 0) {
            strA00 = "";
        } else {
            Object objA11 = AbstractC93734aB.A11();
            if (objA11 == C02P.A0D || objA11 == C02P.A0Q) {
                strA00 = AnonymousClass000.A00(27);
            } else {
                C18960nH.A0F("PrivacyXAppInit", "Could not determine expected authority prefix for this app");
                strA00 = "";
            }
        }
        C24750yX.A0G(c0nxA0X, 1);
        C96994gV c96994gV = new C96994gV();
        c96994gV.A00 = c0nxA0X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Arrays.copyOf(AnonymousClass001.A1a(strA00, iA08), 2);
        C10020Nw c10020Nw = new C10020Nw();
        c10020Nw.A01 = c96994gV;
        c10020Nw.A00 = iA08;
        c10020Nw.A02 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (C09K.class) {
            C09K.A01 = c10020Nw;
            c09lArr = C09K.A02;
            i = C09K.A00;
            C09K.A02 = null;
        }
        if (iA08 > 0 && c09lArr != null) {
            int length = c09lArr.length;
            int iMin = Math.min(i, length);
            for (int i2 = 0; i2 < iMin; i2++) {
                C09L c09l = c09lArr[i2];
                c10020Nw.A00(c09l.A01, c09l.A02, c09l.A00);
            }
            if (iMin < i) {
                InterfaceC09250Jq interfaceC09250JqACl = c96994gV.A00.ACl("content_resolver_dropped", 817892585);
                interfaceC09250JqACl.A8a("early_calls_count", i);
                interfaceC09250JqACl.A8a("buffer_size", length);
                interfaceC09250JqACl.report();
            }
        }
        C0DX.A09(816648464, iA03);
    }
}
