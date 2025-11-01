package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.GPh */
/* loaded from: classes7.dex */
public final class C34396GPh {
    public static boolean A04;
    public G4o A00;
    public InterfaceC880948m A01;
    public final C273418w A03 = C273318u.A00(68336);
    public final C273418w A02 = C273518x.A00(68360);

    public static final String A00(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        Object next;
        UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
        ImmutableList immutableList = threadSummary.A1B;
        if (immutableList != null) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(AbstractC93734aB.A0j(it).A05.A0G);
            }
            Iterator it2 = arrayListA1R.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (!next.equals(userKeyA0a)) {
                    break;
                }
            }
            UserKey userKey = (UserKey) next;
            if (userKey != null) {
                return userKey.f3830id;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, InterfaceC22212Ahp interfaceC22212Ahp, C142566lf c142566lf, String str) {
        UserKey userKey;
        ImmutableList immutableList;
        Integer num;
        Integer num2;
        Integer num3 = C0RG.A00;
        if (C24750yX.areEqual(str, AbstractC47202MeB.A00(num3)) || C24750yX.areEqual(str, AbstractC47202MeB.A00(C0RG.A01))) {
            C271818c c271818cA00 = C271818c.A00(16494);
            AbstractC055801y.A01(196542465);
            long jCurrentMonotonicTimestamp = C18N.A0W(c271818cA00).currentMonotonicTimestamp();
            AbstractC165637oT.A12(C18P.A0H());
            MPLTracker.startInteraction(196542465, 0, jCurrentMonotonicTimestamp);
        } else if (C24750yX.areEqual(str, AbstractC47202MeB.A00(C0RG.A0Y))) {
            AbstractC055801y.A01(196545014);
            long jCurrentMonotonicTimestamp2 = ((QuickPerformanceLogger) C272118f.A01(16494)).currentMonotonicTimestamp();
            C1BN.A0A();
            MPLTracker.startInteraction(196545014, 0, jCurrentMonotonicTimestamp2);
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        String strA0s = AbstractC93754aD.A0s(c142566lf.A01());
        if (strA0s == null) {
            strA0s = "";
        }
        String strValueOf = String.valueOf(c142566lf.A0B);
        if (strValueOf == null) {
            strValueOf = "";
        }
        String str2 = c142566lf.A0I;
        C24750yX.A0C(str2);
        A7l a7l = new A7l(c142566lf, interfaceC22212Ahp, 16);
        String str3 = c142566lf.A0K;
        C24750yX.A0C(str3);
        ViewOnClickListenerC34505Gad viewOnClickListenerC34505Gad = ViewOnClickListenerC34505Gad.A00;
        A7l a7l2 = new A7l(c142566lf, interfaceC22212Ahp, 17);
        Integer num4 = C0RG.A0Y;
        boolean zAreEqual = C24750yX.areEqual(str, AbstractC47202MeB.A00(num4));
        Integer num5 = C0RG.A0C;
        BTI bti = new BTI(zAreEqual ? FQ3.A04 : FQ3.A03, num5);
        if (str == null || str.equals(AbstractC47202MeB.A00(num3)) || str.equals(AbstractC47202MeB.A00(C0RG.A01))) {
            UserKey userKeyA0a = C18N.A0a(((FbUserSessionImpl) fbUserSession).A00);
            userKey = null;
            if (threadSummary != null && (immutableList = threadSummary.A1B) != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(AbstractC93734aB.A0j(it).A05.A0G);
                }
                Iterator it2 = arrayListA1R.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (!next.equals(userKeyA0a)) {
                        userKey = next;
                        break;
                    }
                }
                userKey = userKey;
            }
        } else {
            userKey = null;
        }
        if (str == null || str.equals(AbstractC47202MeB.A00(num3))) {
            num = C0RG.A01;
            num2 = num;
        } else {
            num2 = C0RG.A01;
            if (!str.equals(AbstractC47202MeB.A00(num2))) {
                num = str.equals(AbstractC47202MeB.A00(num4)) ? C0RG.A0N : null;
            }
        }
        String str4 = c142566lf.A0P;
        if (str != null && !str.equals(AbstractC47202MeB.A00(num3)) && !str.equals(AbstractC47202MeB.A00(num2))) {
            num5 = null;
            if (str.equals(AbstractC47202MeB.A00(num4))) {
                num5 = num4;
            }
        }
        AbstractC33492FqV.A00(a7l, viewOnClickListenerC34505Gad, a7l2, c0x0, bti, userKey, num, num5, num3, strA0s, strValueOf, str2, str3, str4, c142566lf.A0R, null, null, false, true);
        int i = c142566lf.A01;
        HeterogeneousMap heterogeneousMapA00 = c142566lf.A00();
        C24750yX.A0C(heterogeneousMapA00);
        interfaceC22212Ahp.BQb(heterogeneousMapA00, i);
    }
}
