package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.9xq */
/* loaded from: classes5.dex */
public final class C209559xq {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public String A00 = ConstantsKt.CAMERA_ID_FRONT;

    public final void A00() {
        this.A00 = C18O.A0e();
        C0M4 c0m4 = this.A01.A00;
        C18N.A0W(c0m4).markerStart(610211794);
        C18N.A0W(c0m4).markerPoint(610211794, this.A00, "memory viewer launch start");
    }

    public final void A01() {
        C0M4 c0m4 = this.A01.A00;
        if (C18N.A0W(c0m4).isMarkerOn(610211794)) {
            C18N.A0W(c0m4).markerPoint(610211794, this.A00, "memory viewer launch without image loaded");
        }
    }

    public final void A02(String str) {
        C273418w.A0C(this.A01).markerAnnotate(610211794, this.A00, str);
    }
}
