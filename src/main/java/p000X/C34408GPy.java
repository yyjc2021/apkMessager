package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;
import com.facebook.user.model.User;

/* renamed from: X.GPy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34408GPy {
    public Context A00;
    public C0X0 A01;
    public EnumC32520FNw A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C34217GDa A0G;
    public E9X A0H;
    public ThreadSummary A0I;
    public FNA A0J;
    public EnumC32502FMu A0K;
    public C32718Fa3 A0L;
    public BlockUserBottomSheetFragment A0M;
    public GvQ A0N;
    public GvU A0O;
    public InterfaceC36385HQk A0P;
    public G1N A0Q;
    public AbstractC63362tn A0R;
    public User A0S;
    public Integer A0T;
    public String A0U;
    public boolean A0V;

    public static String A00(C34408GPy c34408GPy) {
        String str = c34408GPy.A0S.A0n.f3830id;
        C24750yX.A0C(str);
        return str;
    }

    public static void A01(C34408GPy c34408GPy, int i) {
        A02(c34408GPy, new HLZ(c34408GPy, i));
    }

    public static final void A02(C34408GPy c34408GPy, C08S c08s) {
        String str = c34408GPy.A0U;
        if (str == null) {
            C24750yX.A0O("requestId");
            throw C0RU.createAndThrow();
        }
        ThreadSummary threadSummary = c34408GPy.A0I;
        ThreadKey threadKeyA02 = null;
        if (ThreadKey.A0Y(threadSummary != null ? threadSummary.A0i : null)) {
            threadKeyA02 = ThreadKey.A02(1L);
        } else if (threadSummary != null) {
            threadKeyA02 = threadSummary.A0i;
        }
        Long lA0c = C18O.A0c(A00(c34408GPy));
        FOX foxA01 = c34408GPy.A0J.A01();
        EnumC32502FMu enumC32502FMu = c34408GPy.A0K;
        c08s.invoke(str, threadKeyA02, lA0c, foxA01, enumC32502FMu != null ? enumC32502FMu.A00() : null, c34408GPy.A02);
    }
}
