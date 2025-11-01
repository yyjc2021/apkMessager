package p000X;

import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.systrace.Systrace;

/* renamed from: X.2tK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63102tK implements Handler.Callback {

    /* renamed from: $t */
    public final int f218$t;
    public final Object A00;

    public C63102tK(Object obj, int i) {
        this.f218$t = i;
        this.A00 = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Number number;
        if (this.f218$t != 0) {
            C1BN.A0B();
            C27961Bs.A00((C27961Bs) this.A00);
            return true;
        }
        C24750yX.A0G(message, 0);
        if (message.what == 1) {
            Object obj = message.obj;
            if ((obj instanceof Integer) && (number = (Number) obj) != null) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                C29321Iv c29321Iv = (C29321Iv) this.A00;
                int iIntValue = number.intValue();
                synchronized (c29321Iv.A09) {
                    SparseArray sparseArray = c29321Iv.A02;
                    C1UB c1ub = (C1UB) sparseArray.get(iIntValue);
                    if (c1ub != null && ((C0Js) c29321Iv.A06.A00.get()).now() - c1ub.A00 >= C29321Iv.A00(c29321Iv, iIntValue)) {
                        sparseArray.remove(iIntValue);
                        int i = c1ub.A01;
                        if (i > 0) {
                            Systrace.A05(8L, "Critical Path Entered", i);
                        }
                        sparseArray.size();
                        ((QuickPerformanceLogger) c29321Iv.A07.A00.get()).markerPoint(5505191, C1UC.A00("timeout", iIntValue));
                    }
                    if (!c29321Iv.A06()) {
                        ((QuickPerformanceLogger) c29321Iv.A07.A00.get()).markerEnd(5505191, (short) 4);
                    }
                }
                C29321Iv.A01(c29321Iv, true);
            }
        }
        return true;
    }
}
