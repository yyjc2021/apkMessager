package p000X;

import com.facebook.common.util.TriState;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* renamed from: X.Kdf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43338Kdf extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f2528$t;
    public Object A00;
    public boolean A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43338Kdf(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f2528$t = i;
        this.A02 = obj;
        this.A03 = obj2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C43338Kdf c43338Kdf;
        if (this.f2528$t != 0) {
            boolean zA1U = AnonymousClass001.A1U(obj2);
            c43338Kdf = new C43338Kdf(this.A02, this.A03, (InterfaceC09350Kg) obj3, 1);
            c43338Kdf.A00 = obj;
            c43338Kdf.A01 = zA1U;
        } else {
            boolean zA1U2 = AnonymousClass001.A1U(obj);
            c43338Kdf = new C43338Kdf(this.A02, this.A03, (InterfaceC09350Kg) obj3, 0);
            c43338Kdf.A01 = zA1U2;
            c43338Kdf.A00 = obj2;
        }
        return c43338Kdf.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b6  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        K5W k5w;
        TriState triState;
        List list;
        String str;
        JSO jso;
        QuickPerformanceLogger quickPerformanceLogger;
        if (this.f2528$t != 0) {
            C0AX.A01(obj);
            C41771JnH c41771JnH = (C41771JnH) this.A00;
            if (!this.A01 || ((str = c41771JnH.A04) != null && str.length() != 0)) {
                return c41771JnH;
            }
            AbstractC42831uN.A04(null, (C4D0) this.A02);
            C37464HrD c37464HrD = (C37464HrD) this.A03;
            if (c37464HrD.A0C && (quickPerformanceLogger = (jso = c37464HrD.A05).A01) != null) {
                quickPerformanceLogger.markerPoint(325718833, jso.A00, "forced_timeout");
                quickPerformanceLogger.markerAnnotate(325718833, jso.A00, "request_error_message", "timeout");
                quickPerformanceLogger.markerAnnotate(325718833, jso.A00, "silent_retry_timeout", 20000L);
            }
            return new C41771JnH(null, null, C39443Ip7.A00, null, null, null, null, null, true);
        }
        C0AX.A01(obj);
        boolean z = this.A01;
        BTN btn = (BTN) this.A00;
        if (!z || ((C0BN) this.A02).element) {
            if (btn != null) {
                if (btn.A01) {
                    List list2 = (List) btn.A00;
                    if (list2 != null && AbstractC165607oQ.A1b(list2)) {
                        ((C0BN) this.A02).element = true;
                        k5w = ((C41998JtT) this.A03).A0H;
                        triState = TriState.YES;
                        list = (List) btn.A00;
                    }
                    if (z) {
                    }
                } else {
                    ((C0BN) this.A02).element = true;
                    k5w = ((C41998JtT) this.A03).A0H;
                    triState = TriState.NO;
                    list = C17700kr.A00;
                }
                k5w.CWi(triState, list);
            } else if (z) {
                ((C41998JtT) this.A03).A0H.BeW();
            } else {
                ((C41998JtT) this.A03).A0H.C1Z();
            }
        }
        return C0Es.A00;
    }
}
