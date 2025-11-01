package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class DBA {
    public C29X A00;
    public CharSequence A03;
    public CharSequence A04;
    public final CharSequence A06;
    public boolean A05 = true;
    public S2B A01 = S2B.A01;
    public MigColorScheme A02 = LightColorScheme.A00();

    public DBA(CharSequence charSequence) {
        this.A06 = charSequence;
    }

    public static DBA A00() {
        int i = AbstractC93944aY.A00;
        return new DBA("");
    }

    public static DBA A01(C49D c49d, int i) {
        DBA dba = new DBA(AbstractC480029j.A08(c49d, i));
        dba.A0C(AbstractC480029j.A08(c49d, i));
        return dba;
    }

    @NeverInline
    public static DBA A02(C49D c49d, int i) {
        return new DBA(AbstractC480029j.A08(c49d, i));
    }

    public static C93954aZ A03(DBA dba, Object obj, int i) {
        dba.A01 = new DSI(obj, i);
        return dba.A09();
    }

    public static void A04(C93934aX c93934aX, DBA dba) {
        c93934aX.A2W(dba.A09());
    }

    public static void A05(C93934aX c93934aX, DBA dba, Object obj, int i) {
        dba.A01 = new DSI(obj, i);
        c93934aX.A2W(dba.A09());
    }

    @NeverInline
    public static void A06(DBA dba, C49D c49d, int i) {
        dba.A0C(AbstractC480029j.A08(c49d, i));
    }

    @NeverInline
    public static void A07(DBA dba, Object obj, int i) {
        dba.A01 = new DSI(obj, i);
    }

    public static void A08(DBA dba, Object obj, Object obj2, int i) {
        dba.A01 = new DS3(obj, obj2, i);
    }

    @NeverInline
    public final C93954aZ A09() {
        int i = AbstractC93944aY.A00;
        CharSequence charSequence = this.A03;
        if (charSequence == null) {
            C24750yX.A0O("text");
            throw C0RU.createAndThrow();
        }
        CharSequence charSequence2 = this.A04;
        boolean z = this.A05;
        return new C93954aZ(this.A00, this.A01, this.A02, charSequence, charSequence2, this.A06, null, z);
    }

    public final void A0A(S2B s2b) {
        C24750yX.A0G(s2b, 0);
        this.A01 = s2b;
    }

    @NeverInline
    public final void A0B(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        this.A02 = migColorScheme;
    }

    public final void A0C(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        this.A03 = charSequence;
    }
}
