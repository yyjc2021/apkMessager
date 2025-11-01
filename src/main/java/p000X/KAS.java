package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSharer;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KAS implements InterfaceC22098Afg {
    public final Map A00 = C18N.A10();

    @Override // p000X.InterfaceC22098Afg
    public void BDZ(InterfaceC36417HRx interfaceC36417HRx, String str) {
        interfaceC36417HRx.onSuccess(ImmutableList.copyOf((Collection) AbstractC12100Xa.A0j(this.A00.values())));
    }

    @Override // p000X.InterfaceC22098Afg
    public void DJp(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSharer liveLocationSharer, String str) {
        C24750yX.A0G(liveLocationSharer, 1);
        this.A00.put(liveLocationSharer.A04, liveLocationSharer);
        interfaceC36416HRw.onSuccess();
    }
}
