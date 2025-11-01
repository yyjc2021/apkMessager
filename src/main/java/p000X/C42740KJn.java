package p000X;

import android.app.Dialog;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KJn */
/* loaded from: classes8.dex */
public final class C42740KJn implements OXG {

    /* renamed from: $t */
    public final int f2451$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C42740KJn(int i, Object obj, Object obj2, Object obj3) {
        this.f2451$t = i;
        this.A02 = obj2;
        this.A00 = obj;
        this.A01 = obj3;
    }

    @Override // p000X.OXG
    public void onFailure(Throwable th) {
        switch (this.f2451$t) {
            case 0:
                C37876HzS c37876HzSA00 = ((JWR) this.A02).A00();
                C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, 10, "editor_native_async_components_fetch_action_end");
                C273418w.A0C(c37876HzSA00.A00).markerEnd(231933580, 10, (short) 3);
                break;
            case 1:
                ((Dialog) this.A02).dismiss();
                AbstractC22352AkD.A1V(this.A00, th);
                AbstractC40547JIo.A00 = false;
                break;
            case 2:
                ((Dialog) this.A02).dismiss();
                AbstractC22352AkD.A1V(this.A00, th);
                CQM.A00 = false;
                break;
            case 3:
            case 4:
            case 6:
                C41968Jsf c41968Jsf = (C41968Jsf) this.A02;
                QuickPerformanceLogger quickPerformanceLoggerA00 = JGR.A00();
                if (quickPerformanceLoggerA00.isMarkerOn(2293785)) {
                    if (th != null) {
                        quickPerformanceLoggerA00.markerAnnotate(2293785, "failure_reason", th.getMessage());
                    }
                    quickPerformanceLoggerA00.markerEnd(2293785, (short) 3);
                }
                c41968Jsf.A04.invoke();
                AbstractC22352AkD.A1R(this.A00);
                break;
            case 5:
                ((C41968Jsf) this.A02).A05.invoke(new C36860HeV(this.A00, 3));
                break;
        }
    }

    @Override // p000X.OXG
    public void onSuccess() {
        Function0 function0;
        switch (this.f2451$t) {
            case 0:
                C37876HzS c37876HzSA00 = ((JWR) this.A02).A00();
                C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, 10, "editor_native_async_components_fetch_action_end");
                C273418w.A0C(c37876HzSA00.A00).markerEnd(231933580, 10, (short) 2);
                C24750yX.A0G(AbstractC10760Rg.A0Z("AEv2 - async components fetch action success ", C065606s.A09(C06q.A08, ((KQB) this.A01).A00())), 1);
                return;
            case 1:
                ((Dialog) this.A02).dismiss();
                AbstractC22352AkD.A1R(this.A01);
                AbstractC40547JIo.A00 = false;
                return;
            case 2:
                ((Dialog) this.A02).dismiss();
                AbstractC22352AkD.A1R(this.A01);
                CQM.A00 = false;
                return;
            case 3:
            case 5:
                ((C41968Jsf) this.A02).A04.invoke();
                function0 = (Function0) this.A01;
                if (function0 == null) {
                    return;
                }
                break;
            case 4:
            case 6:
                ((C41968Jsf) this.A02).A04.invoke();
                function0 = (Function0) this.A01;
                break;
            default:
                return;
        }
        function0.invoke();
    }

    public C42740KJn(C41968Jsf c41968Jsf, Function0 function0, Function0 function02, int i) {
        this.f2451$t = i;
        this.A02 = c41968Jsf;
        this.A01 = function0;
        this.A00 = function02;
    }
}
