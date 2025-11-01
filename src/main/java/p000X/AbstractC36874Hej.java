package p000X;

import java.util.Map;

/* renamed from: X.Hej, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36874Hej {
    public final String A00;
    public final Map A02 = C18N.A10();
    public final Map A01 = C18N.A10();

    public AbstractC36874Hej(String str) {
        this.A00 = str;
    }

    public static C03R A00(AbstractC36874Hej abstractC36874Hej, Object obj) {
        abstractC36874Hej.A03("cache_src", "memory");
        return new C03R(obj, new C39361Ini(C05A.A0A(abstractC36874Hej.A02), C05A.A0A(abstractC36874Hej.A01)));
    }

    public static C03R A01(AbstractC36874Hej abstractC36874Hej, Object obj, long j) {
        abstractC36874Hej.A02("parse_end", j);
        return new C03R(obj, new C36929Hff(C05A.A0A(abstractC36874Hej.A02), C05A.A0A(abstractC36874Hej.A01)));
    }

    public final void A02(String str, long j) {
        C24750yX.A0G(str, 0);
        this.A02.put(AbstractC10760Rg.A0b(this.A00, str, '_'), Long.valueOf(j));
    }

    public final void A03(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.put(AbstractC10760Rg.A0b(this.A00, str, '_'), str2);
    }
}
