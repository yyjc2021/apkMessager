package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8QM */
/* loaded from: classes5.dex */
public final class C8QM {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final FbUserSession A03;
    public final C1Ae A04;

    public C8QM(C1Ae c1Ae) {
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        this.A03 = fbUserSessionA06;
        this.A00 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 65713);
        this.A01 = C273518x.A00(65751);
        this.A02 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSessionA06, 68177);
    }

    public static long A00(C8QM c8qm) {
        CallModel callModelA01 = C8QN.A01(((C40561pr) c8qm.A02.A00.get()).A01());
        Long lValueOf = callModelA01 != null ? Long.valueOf((callModelA01.callCreatedTimestampMs - SystemClock.uptimeMillis()) + System.currentTimeMillis()) : null;
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            if (jLongValue != -1) {
                return ((C0Js) c8qm.A01.A00.get()).now() - jLongValue;
            }
        }
        return -1L;
    }

    public ImmutableList A01() {
        Object objA09 = AbstractC272018e.A09(this.A04.A00.A00, 66270);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(new Predicates.NotPredicate(objA09 == null ? Predicates.ObjectPredicate.IS_NULL : new Predicates.IsEqualToPredicate(objA09)), C8R2.A04(C8QN.A01(((C40561pr) this.A02.A00.get()).A01()))));
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }
}
