package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Jli, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41683Jli {
    public String A00;
    public final C273418w A02 = AbstractC93734aB.A0X();
    public final C0Js A01 = (C0Js) C272118f.A01(65750);
    public final Map A03 = AnonymousClass001.A0w();

    private final void A00(JUB jub) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A02), C18M.A00(1189));
        if (c62112rgA0A.isSampled()) {
            long j = jub.A04;
            long j2 = jub.A05;
            double d = j - j2;
            double d2 = j2 - jub.A06;
            if (j2 <= 0.0d) {
                d = 0.0d;
                d2 = 0.0d;
            }
            c62112rgA0A.A5g("browsing_time", Double.valueOf(d));
            c62112rgA0A.A6X(TraceFieldType.ContentType, C18N.A0l(jub.A00));
            c62112rgA0A.A6X("loaded_result_count", C18N.A0l(jub.A02));
            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "content_search");
            String str = jub.A07;
            C24750yX.A0F(str);
            c62112rgA0A.A7f("query", str);
            c62112rgA0A.A5g("search_time", Double.valueOf(d2));
            c62112rgA0A.A6X(AbstractC50862Ofx.A00(285), C18N.A0l(jub.A03));
            c62112rgA0A.A6X(AbstractC93724aA.A00(1658), C18N.A0l(jub.A01));
            c62112rgA0A.Beo();
        }
    }

    public void A01(int i, int i2) {
        JUB jub;
        Map map = this.A03;
        if (map.containsKey(this.A00)) {
            JUB jub2 = (JUB) map.get(this.A00);
            C24750yX.A0F(jub2);
            jub2.A03 = i;
            jub2.A04 = this.A01.now();
            jub2.A02 = i2;
        }
        Iterator itA0v = C18O.A0v(map);
        JUB jub3 = null;
        loop0: while (true) {
            jub = jub3;
            do {
                if (itA0v.hasNext()) {
                    jub3 = (JUB) map.get(itA0v.next());
                    C24750yX.A0F(jub3);
                    if (jub3.A03 != -1) {
                        A00(jub3);
                        break loop0;
                    } else if (jub3.A02 > 0) {
                        jub = jub3;
                        break loop0;
                    } else if (jub != null) {
                    }
                } else if (jub != null) {
                    break loop0;
                }
            } while (AbstractC22358AkJ.A06(jub3.A07) <= AbstractC22358AkJ.A06(jub.A07));
        }
        A00(jub);
        map.clear();
    }
}
