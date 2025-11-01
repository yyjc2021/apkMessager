package p000X;

import android.app.Activity;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.JrD */
/* loaded from: classes8.dex */
public final class C41892JrD {
    public final JB9 A00;

    /* JADX WARN: Removed duplicated region for block: B:109:0x00f8 A[PHI: r14
      0x00f8: PHI (r14v1 int) = (r14v0 int), (r14v2 int) binds: [B:106:0x00f0, B:108:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0108 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C41892JrD(Activity activity, View view, InterfaceC44233KtF interfaceC44233KtF, JRN jrn, C1GB c1gb, C1GB c1gb2, C41681s6 c41681s6, Integer num, Iterable iterable, String str, Function1 function1, Function1 function12, Function1 function13, int i, boolean z, boolean z2) {
        I0d i0dA0Q;
        int iIntValue;
        Integer num2;
        I1K i1k;
        Integer num3;
        int iA04 = AbstractC93754aD.A04(c41681s6, activity, 1);
        C24750yX.A0G(num, 24);
        JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6);
        jyrA00.A01 = activity;
        jyrA00.A0G = str;
        jyrA00.A0B = (jrn == null || iterable != null) ? null : A00(jrn, c41681s6);
        jyrA00.A0F = c1gb;
        jyrA00.A0E = c1gb2;
        if (iterable == null) {
            i0dA0Q = null;
        } else {
            I0d i0d = new I0d();
            i0d.A01 = c41681s6;
            i0d.A02 = AbstractC93734aB.A0x();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ArrayList arrayListA1R = AnonymousClass177.A1R(iterable);
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                JTI jti = (JTI) it.next();
                I1E i1eA00 = JCF.A00(c41681s6);
                JWT jwt = jti.A03;
                i1eA00.A05 = jwt.A00();
                AbstractC42040JuP.A0E(jti.A00, i1eA00, new I1Q(c41681s6));
                JW1 jw1 = jti.A02;
                C29X c29x = null;
                if (jw1 != null) {
                    i1eA00.A04 = jw1.A00();
                }
                int iIntValue2 = Integer.MAX_VALUE;
                if (jw1 == null || (num3 = jw1.A01) == null) {
                    iIntValue = Integer.MAX_VALUE;
                } else {
                    iIntValue = num3.intValue();
                    if (iIntValue > 0) {
                    }
                    num2 = jwt.A01;
                    if (num2 != null || (iIntValue2 = num2.intValue()) > 0) {
                        i1eA00.A01 = iIntValue2;
                    }
                    i1eA00.A02 = K09.A00(jti, 24);
                    i1eA00.A07 = true;
                    i1k = jti.A01;
                    if (i1k == null) {
                        c29x = i1k.A01;
                    }
                    i1eA00.A0c(c29x);
                    arrayListA1R.add(new C40599JKq(i1eA00));
                }
                i1eA00.A00 = iIntValue;
                num2 = jwt.A01;
                if (num2 != null) {
                    i1eA00.A01 = iIntValue2;
                }
                i1eA00.A02 = K09.A00(jti, 24);
                i1eA00.A07 = true;
                i1k = jti.A01;
                if (i1k == null) {
                }
                i1eA00.A0c(c29x);
                arrayListA1R.add(new C40599JKq(i1eA00));
            }
            i0dA0Q = i0d.A0Q(ImmutableList.copyOf((Collection) arrayListA1R));
            i0dA0Q.A00 = jrn == null ? null : A00(jrn, c41681s6);
        }
        jyrA00.A0C = i0dA0Q;
        jyrA00.A03 = view;
        jyrA00.A0A = interfaceC44233KtF != null ? interfaceC44233KtF.ACD(c41681s6) : null;
        jyrA00.A02 = function1 == null ? null : new DialogInterfaceOnShowListenerC36994Hgi(function1, iA04);
        jyrA00.A06 = function12 == null ? null : new C42373K5b(function12, 0);
        jyrA00.A05 = function13 != null ? new C42372K5a(function13, 0) : null;
        jyrA00.A0H = z;
        jyrA00.A0K = true;
        jyrA00.A00 = i;
        jyrA00.A0I = false;
        jyrA00.A0J = z2;
        jyrA00.A08 = num.intValue() != 0 ? EnumC39855Iw0.A02 : EnumC39855Iw0.A03;
        this.A00 = jyrA00.A01(CallerContext.A08);
    }

    public static final C40600JKr A00(JRN jrn, C41681s6 c41681s6) {
        I11 i11A00 = JCG.A00(c41681s6);
        i11A00.A0r(jrn.A02);
        InterfaceC44234KtG interfaceC44234KtG = jrn.A00;
        if (interfaceC44234KtG != null) {
            i11A00.A00 = interfaceC44234KtG.ACC(c41681s6);
        }
        InterfaceC44234KtG interfaceC44234KtG2 = jrn.A01;
        if (interfaceC44234KtG2 != null) {
            i11A00.A01 = interfaceC44234KtG2.ACC(c41681s6);
        }
        i11A00.A0c(null);
        return new C40600JKr(i11A00);
    }

    public static final void A01(C41892JrD c41892JrD, C41892JrD c41892JrD2) {
        c41892JrD.A00.A03(c41892JrD2.A00, true);
    }

    public final void A02() {
        this.A00.A01();
    }

    public final void A03() {
        this.A00.A02();
    }
}
