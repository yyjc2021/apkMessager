package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.3mf */
/* loaded from: classes3.dex */
public final class C79473mf extends AbstractC882549g {
    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C79483mg c79483mg = (C79483mg) obj2;
        if (obj != null && c79483mg != null) {
            quickEventImpl.B04().A03("app_init_ms", c79483mg.A00);
            quickEventImpl.B04().A03("time_since_app_init_ms", quickEventImpl.B10() - c79483mg.A00);
            quickEventImpl.B04().A03("first_foreground_ms", c79483mg.A01);
            quickEventImpl.B04().A03("last_foreground_ms", c79483mg.A02);
            quickEventImpl.B04().A06("startup_status", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            quickEventImpl.B04().A06("is_first_foreground", false);
            quickEventImpl.B04().A03("time_since_foreground_ms", quickEventImpl.B10() - c79483mg.A02);
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "startup_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 12;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C79483mg.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return true;
    }
}
