package p000X;

/* renamed from: X.9ha */
/* loaded from: classes5.dex */
public final class C201669ha {
    public C273418w A00;
    public boolean A01;

    public final synchronized void A00(C207029ru c207029ru, boolean z) {
        C24750yX.A0G(c207029ru, 0);
        C78353kW c78353kW = C78343kV.A03;
        String str = c207029ru.A00;
        boolean z2 = c207029ru.A01;
        c78353kW.A05("AvatarEffectDeliveryQPLLogger", "markDeliveryStart -> entry point: %s; is camera on: %b", str, Boolean.valueOf(z2));
        C273418w.A0C(this.A00).markerStart(579669752);
        C273418w.A0C(this.A00).markerAnnotate(579669752, "starting_point", str);
        C273418w.A0C(this.A00).markerAnnotate(579669752, AbstractC36434HSp.A00(113), z);
        C273418w.A0C(this.A00).markerAnnotate(579669752, "camera_on_when_starting", z2);
        this.A01 = false;
    }

    public final void A01(String str) {
        boolean zIsMarkerOn = C273418w.A0C(this.A00).isMarkerOn(579669752);
        C78353kW c78353kW = C78343kV.A03;
        if (!zIsMarkerOn) {
            AbstractC165607oQ.A1T(c78353kW, "AvatarEffectDeliveryQPLLogger", "markEffectMetadataFetched skipped because marker is not started");
            return;
        }
        c78353kW.A05("AvatarEffectDeliveryQPLLogger", "markEffectMetadataFetched from %s", str);
        C273418w.A0C(this.A00).markerPoint(579669752, "metadata_ready");
        C273418w.A0C(this.A00).markerAnnotate(579669752, "metadata_source", str);
    }

    public final void A02(String str, String str2) {
        boolean zIsMarkerOn = C273418w.A0C(this.A00).isMarkerOn(579669752);
        C78353kW c78353kW = C78343kV.A03;
        if (!zIsMarkerOn) {
            AbstractC165607oQ.A1T(c78353kW, "AvatarEffectDeliveryQPLLogger", "endMarkerWithFailure skipped because marker is not started");
            return;
        }
        c78353kW.A05("AvatarEffectDeliveryQPLLogger", "endMarkerWithFailure, reason: %s, error message: %s", str, str2);
        C273418w.A0C(this.A00).markerAnnotate(579669752, "failure_reason", str);
        if (str2 != null) {
            C273418w.A0C(this.A00).markerAnnotate(579669752, "error_message", str2);
        }
        C273418w.A0C(this.A00).markerEnd(579669752, (short) 3);
    }
}
