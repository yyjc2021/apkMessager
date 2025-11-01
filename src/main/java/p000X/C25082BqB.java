package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;

/* renamed from: X.BqB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25082BqB extends C1H4 {
    public final C273418w A00;
    public final Function0 A01;
    public final Context A02;
    public final FbUserSession A03;
    public final EnumC34131dQ A04;
    public final MigColorScheme A05;
    public final Number A06;
    public final String A07;
    public final boolean A08;

    public C25082BqB(Context context, FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, MigColorScheme migColorScheme, Number number, String str, Function0 function0, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC93754aD.A1M(number, migColorScheme);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A08 = z;
        this.A07 = str;
        this.A06 = number;
        this.A05 = migColorScheme;
        this.A04 = enumC34131dQ;
        this.A01 = function0;
        this.A00 = AbstractC165607oQ.A0M();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        String string;
        C24750yX.A0G(c479229a, 0);
        if (!this.A08) {
            return AbstractC22352AkD.A0P();
        }
        C24054BZb c24054BZbA05 = C25397Bvx.A05(c479229a.A06);
        c24054BZbA05.A2L("");
        c24054BZbA05.A01.A02 = this.A03;
        c24054BZbA05.A02.set(1);
        Number number = this.A06;
        if (C24750yX.areEqual(number, 0)) {
            string = String.valueOf(this.A07);
        } else {
            long jLongValue = number.longValue();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String str = this.A07;
            if (jLongValue >= 10) {
                sbA0k.append(str);
                sbA0k.append(" (9+)");
            } else {
                sbA0k.append(str);
                sbA0k.append(" (");
                sbA0k.append(number);
                sbA0k.append(')');
            }
            string = sbA0k.toString();
        }
        C25397Bvx c25397Bvx = c24054BZbA05.A01;
        c25397Bvx.A05 = string;
        BitSet bitSet = c24054BZbA05.A02;
        bitSet.set(2);
        c25397Bvx.A03 = this.A05;
        bitSet.set(0);
        c24054BZbA05.A2P(AbstractC165617oR.A0D(this.A00).A04(this.A04));
        c24054BZbA05.A01.A01 = DFG.A00(this, 39);
        C25397Bvx c25397BvxA2N = c24054BZbA05.A2N();
        C24750yX.A0C(c25397BvxA2N);
        return c25397BvxA2N;
    }
}
