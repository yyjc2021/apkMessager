package p000X;

import com.meta.foa.performancelogging.FOAMessagingPerformanceLogger;

/* renamed from: X.Iod, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39413Iod extends AbstractC56274RzQ {
    public static volatile C39413Iod A00;

    public C39413Iod() {
        super(false, true);
    }

    public InterfaceC44802L6g A00(Integer num) {
        return (InterfaceC44802L6g) super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public /* bridge */ /* synthetic */ FOAMessagingPerformanceLogger getLogger(Integer num) {
        return super.getLogger(num);
    }

    @Override // p000X.AbstractC56274RzQ
    public String getTAG() {
        return "MDCoreSnapshotLoggingController";
    }
}
