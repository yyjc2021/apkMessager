package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import dalvik.annotation.optimization.NeverInline;
import java.text.StringCharacterIterator;

/* loaded from: classes6.dex */
public final class CZS {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public double A00() {
        double dA06 = ((C119605kR) C273418w.A0D(this.A02)).A00.A06() / 1.0E9d;
        if (dA06 != 0.0d) {
            return ((((C119605kR) C273418w.A0D(this.A02)).A02() / 1.0E9d) / dA06) * 100.0d;
        }
        return 0.0d;
    }

    public String A01(long j) {
        Object[] objArrA1a;
        String str;
        if (j == Long.MIN_VALUE) {
            j++;
        }
        long jAbs = Math.abs(j);
        if (0 > jAbs || jAbs >= 1000) {
            StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("KMGTPE");
            while (jAbs >= 1000000) {
                jAbs = AbstractC93734aB.A07(jAbs);
                stringCharacterIterator.next();
            }
            objArrA1a = new Object[]{Float.valueOf(jAbs / 1000.0f), Character.valueOf(stringCharacterIterator.current())};
            str = "%.1f %cB";
        } else {
            objArrA1a = C18N.A1a(jAbs);
            str = "%d b";
        }
        return StringLocaleUtil.A00(str, objArrA1a);
    }

    @NeverInline
    public void A02() {
        AbstractC22354AkF.A1X(C273418w.A0A(this.A01), AbstractC93754aD.A0a(this.A04, C1DM.A71), false);
    }

    public void A03(boolean z) {
        AbstractC22354AkF.A1X(C273418w.A0A(this.A01), AbstractC93754aD.A0a(this.A04, C1DM.A6r), z);
    }

    public boolean A04() {
        C273418w.A0G(this.A03);
        return C273418w.A0B(this.A01).Ac7(AbstractC93754aD.A0a(this.A04, C1DM.A6r), true);
    }

    public boolean A05(FbUserSession fbUserSession) {
        return AbstractC22358AkJ.A0x(((C21y) AbstractC93754aD.A0m(this.A00, fbUserSession, 82163)).A06()) == C21n.A04;
    }
}
