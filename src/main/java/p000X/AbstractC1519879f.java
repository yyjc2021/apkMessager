package p000X;

import android.content.Context;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.time.AwakeTimeSinceBootClock;

/* renamed from: X.79f */
/* loaded from: classes4.dex */
public abstract class AbstractC1519879f implements InterfaceC165027nD, InterfaceC164657mY {
    public long A00() {
        return ((AwakeTimeSinceBootClock) C273418w.A0D(((C54X) this).A02)).nowNanos();
    }

    public abstract Integer A01(Throwable th);

    public String A02() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        AbstractC93754aD.A14(contextA0H);
        return C18O.A0k(C1CO.A08(), 36886776866145980L);
    }

    public String A03(ContextChain contextChain, String str) {
        if (contextChain == null || str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1166283725) {
            if (str.equals("STORIES")) {
                return C18M.A00(584);
            }
            return null;
        }
        if (iHashCode != 2153886) {
            if (iHashCode == 1582976880 && str.equals("reels_tofu")) {
                return "reels_tofu";
            }
            return null;
        }
        if (!str.equals("FEED")) {
            return null;
        }
        String[] strArrSplit = contextChain.toString().split(String.valueOf('/'));
        if (strArrSplit.length < 2 || !"p:reels_ifu".equals(strArrSplit[1])) {
            return null;
        }
        return "reels_ifu";
    }

    @Override // p000X.InterfaceC165027nD
    public /* synthetic */ boolean DJx() {
        return false;
    }
}
