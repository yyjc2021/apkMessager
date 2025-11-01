package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.5Ti */
/* loaded from: classes4.dex */
public final class C113325Ti {
    public final C273418w A00 = C273318u.A00(67131);
    public final InterfaceC12750aj A02 = C273518x.A00(67132);
    public final C34421dv A01 = (C34421dv) C272118f.A01(67655);

    /* JADX WARN: Removed duplicated region for block: B:236:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC113335Tj A00(FbUserSession fbUserSession, ThreadSummary threadSummary, Integer num) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(num, 2);
        if (threadSummary == null) {
            return null;
        }
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        if (threadSummary.A08 != 0) {
            if (C18N.A1V(C1DO.A0A, C273418w.A09(this.A00), 36314992164807997L)) {
                return EnumC113335Tj.A0N;
            }
        }
        if (C2P5.A0E(threadSummary)) {
            return this.A01.A01() ? EnumC113335Tj.A0y : EnumC113335Tj.A0x;
        }
        boolean zA1L = threadKey.A1L();
        if (zA1L) {
            ImmutableList immutableList = threadSummary.A1B;
            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    if (AbstractC93734aB.A0j(it).A05.A0Q) {
                        return this.A01.A01() ? EnumC113335Tj.A11 : EnumC113335Tj.A10;
                    }
                }
            }
        }
        if (ThreadKey.A0a(threadKey)) {
            return EnumC113335Tj.A0g;
        }
        if (ThreadKey.A0j(threadKey)) {
            return EnumC113335Tj.A0h;
        }
        if (threadSummary.A0l != null || threadKey.A1P()) {
            return AbstractC157357Zr.A00(threadSummary, String.valueOf(threadKey.A05)) ? EnumC113335Tj.A0Y : EnumC113335Tj.A0O;
        }
        if (threadKey.A15()) {
            return threadKey.A11() ? EnumC113335Tj.A0A : EnumC113335Tj.A09;
        }
        if (AbstractC113405Tq.A00(threadSummary)) {
            return EnumC113335Tj.A0m;
        }
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == EnumC28011By.A0V) {
            return zA1L ? EnumC113335Tj.A0a : EnumC113335Tj.A0Z;
        }
        if (enumC28011By == EnumC28011By.A0T) {
            return zA1L ? EnumC113335Tj.A0K : EnumC113335Tj.A0J;
        }
        if (ThreadKey.A0q(threadKey)) {
            User userA02 = ((C1072752b) C1C7.A02(null, fbUserSession, 49244)).A02(threadKey);
            if (userA02 != null) {
                boolean zA0D = userA02.A0D();
                boolean z = zA0D;
                boolean z2 = ((C30403ELm) ((C1282462c) this.A00.A00.get()).A00.A00.get()).A00(fbUserSession, AbstractC33508Fqn.A00) && (userA02.A24 || userA02.A23);
                if (z || z2) {
                    return EnumC113335Tj.A12;
                }
                boolean z3 = zA0D ? false : true;
                if (((Boolean) AbstractC272018e.A05(98344)).booleanValue() && z3) {
                    return EnumC113335Tj.A0e;
                }
                if (threadSummary.A0G != 0) {
                    this.A02.get();
                    if (C18N.A1X(C1CO.A08(), 36316224820358082L)) {
                        return EnumC113335Tj.A0B;
                    }
                }
            }
        } else {
            if (C2TH.A08(threadSummary)) {
                return num.intValue() == 2 ? EnumC113335Tj.A0H : EnumC113335Tj.A0G;
            }
            if (C2TH.A07(threadSummary)) {
                return num.intValue() == 2 ? EnumC113335Tj.A0F : EnumC113335Tj.A0E;
            }
            if (zA1L || threadKey.A14()) {
                return EnumC113335Tj.A0L;
            }
            if (!threadKey.A13()) {
                C18960nH.A0G("FRXLaunchLocationResolver", "Cannot resolve FRXLaunchLocation for thread summary");
                return null;
            }
        }
        return EnumC113335Tj.A04;
    }
}
