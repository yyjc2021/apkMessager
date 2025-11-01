package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.2tL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63112tL implements C4A3 {

    /* renamed from: $t */
    public final int f219$t;
    public final Object A00;

    public C63112tL(Object obj, int i) {
        this.f219$t = i;
        this.A00 = obj;
    }

    public static StringBuilder A00(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            sb.append(str);
            return sb;
        }
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        return sb;
    }

    public final void A01(String str, String str2, String str3, long j, short s) {
        String strA04 = C24750yX.A04(AbstractC065906w.A00(s));
        StringBuilder sbA00 = A00(str, str3, str3.length());
        sbA00.append('/');
        String strA0e = AnonymousClass001.A0e(strA04, sbA00);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A00;
        abstractC63092tJ.A0W(strA0e, TimeUnit.MILLISECONDS, j);
        abstractC63092tJ.A0V(str2, AbstractC10760Rg.A0b(str3, strA04, '/'));
    }

    public final void A02(String str, String str2, String str3, long j, short s) {
        String strA04 = C24750yX.A04(AbstractC065906w.A00(s));
        StringBuilder sbA00 = A00(str, str3, str3.length());
        sbA00.append('/');
        String strA0e = AnonymousClass001.A0e(strA04, sbA00);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A00;
        abstractC63092tJ.A0W(strA0e, TimeUnit.MILLISECONDS, j);
        abstractC63092tJ.A0V(str2, AbstractC10760Rg.A0b(str3, strA04, '/'));
    }

    public final void A03(String str, String str2, String str3, long j, short s) {
        String strA04 = C24750yX.A04(AbstractC065906w.A00(s));
        StringBuilder sbA00 = A00(str, str3, str3.length());
        sbA00.append('/');
        String strA0e = AnonymousClass001.A0e(strA04, sbA00);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A00;
        abstractC63092tJ.A0W(strA0e, TimeUnit.MILLISECONDS, j);
        abstractC63092tJ.A0V(str2, AbstractC10760Rg.A0b(str3, strA04, '/'));
    }

    public final void A04(String str, String str2, String str3, long j, short s) {
        String strA04 = C24750yX.A04(AbstractC065906w.A00(s));
        StringBuilder sbA00 = A00(str, str3, str3.length());
        sbA00.append('/');
        String strA0e = AnonymousClass001.A0e(strA04, sbA00);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) this.A00;
        abstractC63092tJ.A0W(strA0e, TimeUnit.MILLISECONDS, j);
        abstractC63092tJ.A0V(str2, AbstractC10760Rg.A0b(str3, strA04, '/'));
    }
}
