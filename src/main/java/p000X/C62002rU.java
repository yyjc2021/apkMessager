package p000X;

import com.facebook.common.network.FbNetworkManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2rU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62002rU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f132$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62002rU(String str, Object obj, int i) {
        super(0);
        this.f132$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f132$t != 0) {
            return ((C34061dI) this.A00).A00.A0a(this.A01);
        }
        AbstractC63262tc abstractC63262tc = (AbstractC63262tc) this.A00;
        String str = this.A01;
        abstractC63262tc.A01 = str;
        QuickPerformanceLogger quickPerformanceLogger = abstractC63262tc.A04;
        if (!quickPerformanceLogger.isMarkerOn(729361873, 1)) {
            abstractC63262tc.A00++;
            quickPerformanceLogger.markerStart(729361873, 1, false);
            quickPerformanceLogger.markerAnnotate(729361873, 1, TraceFieldType.HostName, str);
            quickPerformanceLogger.markerAnnotate(729361873, 1, "request_count", abstractC63262tc.A00);
            quickPerformanceLogger.markerAnnotate(729361873, 1, "start_network_state", ((FbNetworkManager) ((C1W6) abstractC63262tc).A00.A00.get()).A0R());
        }
        return C0Es.A00;
    }
}
