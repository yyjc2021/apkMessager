package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.math.BigInteger;

/* renamed from: X.4IH */
/* loaded from: classes3.dex */
public final class C4IH {
    public final C273418w A00 = C273518x.A00(67604);

    private final boolean A00() {
        return ((C5TT) this.A00.A00.get()).A04("message_send_public") && C18N.A1X(C1CO.A08(), 2342160470986600986L);
    }

    public static final boolean A01(C4IH c4ih) {
        return ((C5TT) c4ih.A00.A00.get()).A04("message_send_private") && C18N.A1X(C1CO.A08(), 2342160470986535449L);
    }

    public final BigInteger A02(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 1);
        C0M4 c0m4 = this.A00.A00;
        C5TT c5tt = (C5TT) c0m4.get();
        long jA01 = c5tt.A01("read_only");
        long[] jArr = new long[4];
        jArr[0] = c5tt.A01("generic_read_only_block");
        jArr[1] = c5tt.A01("message_send");
        jArr[2] = c5tt.A01("messenger_only_accounts_read_only_block");
        long jA012 = 0;
        long jA013 = (num == C0RG.A00 && A01(this)) ? ((C5TT) c0m4.get()).A01("message_send_private") : 0L;
        if (num == C0RG.A01 && A00()) {
            jA012 = ((C5TT) c0m4.get()).A01("message_send_public");
        }
        jArr[3] = Math.max(jA013, jA012);
        int i = 0;
        do {
            jA01 = Math.max(jA01, jArr[i]);
            i++;
        } while (i < 4);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(jA01 * 1000);
        C24750yX.A0C(bigIntegerValueOf);
        return bigIntegerValueOf;
    }

    public final boolean A03(Integer num) {
        boolean zA00;
        C24750yX.A0G(num, 0);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C5TT c5tt = (C5TT) this.A00.A00.get();
        if (!c5tt.A04("read_only") && !c5tt.A04("generic_read_only_block") && !c5tt.A04("message_send") && !c5tt.A04("messenger_only_accounts_read_only_block")) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                zA00 = A00();
            } else {
                if (iIntValue != 0) {
                    if (iIntValue != 2) {
                        throw new C0zg();
                    }
                    return false;
                }
                zA00 = A01(this);
            }
            if (!zA00) {
                return false;
            }
        }
        return true;
    }

    @NeverInline
    public final boolean A04(Integer num) {
        C24750yX.A0G(num, 1);
        return num == C0RG.A01 && A00();
    }
}
