package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.locationsharing.core.models.Location;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KAQ implements InterfaceC44515Kxx {
    @Override // p000X.InterfaceC44515Kxx
    public void DCn(InterfaceC36417HRx interfaceC36417HRx, Location location, String str, long j) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DDP(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) {
        interfaceC36416HRw.onSuccess();
    }

    @Override // p000X.InterfaceC44515Kxx
    public void DJA(InterfaceC36416HRw interfaceC36416HRw, Location location, ImmutableList immutableList) {
        interfaceC36416HRw.onSuccess();
    }
}
