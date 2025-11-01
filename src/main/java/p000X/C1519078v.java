package p000X;

import com.facebook.messaging.muteng.engine.logger.MutationEngineLoggerImpl;
import java.util.List;
import java.util.Map;

/* renamed from: X.78v */
/* loaded from: classes4.dex */
public final class C1519078v extends C0JW {
    public final int A00;
    public final long A01;
    public final long A02;
    public final EnumC105264ww A03;
    public final EnumC105334x5 A04;
    public final Long A05;
    public final String A06;
    public final String A07;
    public final List A08;
    public final Map A09;

    public C1519078v(EnumC105264ww enumC105264ww, EnumC105334x5 enumC105334x5, Long l, String str, String str2, List list, Map map, int i, long j, long j2) {
        C18Q.A0J(1, str, enumC105264ww, enumC105334x5, str2);
        AbstractC93744aC.A1L(map, 9, list);
        this.A07 = str;
        this.A03 = enumC105264ww;
        this.A04 = enumC105334x5;
        this.A06 = str2;
        this.A01 = j;
        this.A02 = j2;
        this.A05 = l;
        this.A00 = i;
        this.A09 = map;
        this.A08 = list;
    }

    public static /* synthetic */ C1519078v A00(C1519078v c1519078v, EnumC105334x5 enumC105334x5, String str, int i, int i2) {
        int i3 = i;
        String str2 = str;
        EnumC105334x5 enumC105334x52 = enumC105334x5;
        String str3 = c1519078v.A07;
        EnumC105264ww enumC105264ww = c1519078v.A03;
        if ((i2 & 4) != 0) {
            enumC105334x52 = c1519078v.A04;
        }
        if ((i2 & 8) != 0) {
            str2 = c1519078v.A06;
        }
        long j = c1519078v.A01;
        long j2 = c1519078v.A02;
        Long l = c1519078v.A05;
        if ((i2 & 128) != 0) {
            i3 = c1519078v.A00;
        }
        Map map = c1519078v.A09;
        List list = c1519078v.A08;
        C24750yX.A0G(str3, 0);
        C18Q.A0W(enumC105264ww, enumC105334x52, str2);
        C18O.A1Q(map, 8, list);
        return new C1519078v(enumC105264ww, enumC105334x52, l, str3, str2, list, map, i3, j, j2);
    }

    public static void A01(C273418w c273418w, C1519078v c1519078v) {
        C0M4 c0m4 = c273418w.A00;
        ((MutationEngineLoggerImpl) c0m4.get()).A03(c1519078v);
        MutationEngineLoggerImpl mutationEngineLoggerImpl = (MutationEngineLoggerImpl) c0m4.get();
        C24750yX.A0G(c1519078v, 0);
        MutationEngineLoggerImpl.A00(mutationEngineLoggerImpl).markerPoint(935401723, c1519078v.A07.hashCode(), "schedule_start");
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1519078v) {
                C1519078v c1519078v = (C1519078v) obj;
                if (!C24750yX.areEqual(this.A07, c1519078v.A07) || this.A03 != c1519078v.A03 || this.A04 != c1519078v.A04 || !C24750yX.areEqual(this.A06, c1519078v.A06) || this.A01 != c1519078v.A01 || this.A02 != c1519078v.A02 || !C24750yX.areEqual(this.A05, c1519078v.A05) || this.A00 != c1519078v.A00 || !C24750yX.areEqual(this.A09, c1519078v.A09) || !C24750yX.areEqual(this.A08, c1519078v.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A08, AnonymousClass002.A03(this.A09, (((AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A06, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A03, AbstractC93734aB.A03(this.A07)))))) + AnonymousClass001.A00(this.A05)) * 31) + this.A00) * 31));
    }
}
