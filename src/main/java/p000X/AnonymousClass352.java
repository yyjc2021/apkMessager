package p000X;

import com.facebook.mobileconfig.MobileConfigCrashReportUtils;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.352 */
/* loaded from: classes2.dex */
public final class AnonymousClass352 extends AbstractC882549g {
    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return MobileConfigCrashReportUtils.getInstance().getSerializedCanaryData();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        if (obj2 != null) {
            quickEventImpl.B04().A06("canary_ids", obj2);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "mcc_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 23;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return String.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
