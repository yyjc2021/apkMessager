package p000X;

import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks.ScheduledBreaksMailboxLifecycleListener;
import com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.supervision.SupervisionEdgeMailboxLifecycleListener;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8u0 */
/* loaded from: classes5.dex */
public final class C8u0 implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f559$t;
    public final Object A00;

    @NeverInline
    public C8u0(Object obj, int i) {
        this.f559$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        switch (this.f559$t) {
            case 0:
                C1737589k c1737589k = (C1737589k) this.A00;
                if (set.contains(c1737589k.A05)) {
                    Iterator itA11 = AnonymousClass001.A11(c1737589k.A07);
                    while (itA11.hasNext()) {
                        ((EGB) C18N.A0o(itA11)).A03();
                    }
                }
                if (set.contains(c1737589k.A04)) {
                    Iterator itA112 = AnonymousClass001.A11(c1737589k.A06);
                    while (itA112.hasNext()) {
                        ((EGB) C18N.A0o(itA112)).A03();
                    }
                    break;
                }
                break;
            case 1:
                if (set.contains("queryAllQuietTimes") || set.contains("getGuardianID")) {
                    ScheduledBreaksMailboxLifecycleListener.A00((ScheduledBreaksMailboxLifecycleListener) this.A00, false);
                    break;
                }
                break;
            default:
                if (set.contains("getSupervisionEdge")) {
                    SupervisionEdgeMailboxLifecycleListener.A00((SupervisionEdgeMailboxLifecycleListener) this.A00);
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
