package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.location.picker.NearbyPlacesView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public final class R5I implements InterfaceC55677Rme {

    /* renamed from: $t */
    public final int f3166$t;
    public final Object A00;
    public final Object A01;

    public R5I(FbUserSession fbUserSession, AbstractC51642Owp abstractC51642Owp, int i) {
        this.f3166$t = i;
        this.A00 = abstractC51642Owp;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC55677Rme
    public void CGt(NearbyPlace nearbyPlace) {
        int i = this.f3166$t;
        AbstractC51642Owp abstractC51642Owp = (AbstractC51642Owp) this.A00;
        if (i == 0) {
            InterfaceC55677Rme interfaceC55677Rme = abstractC51642Owp.A04;
            if (interfaceC55677Rme != null) {
                interfaceC55677Rme.CGt(nearbyPlace);
            }
            if (AbstractC50867Og2.A19(abstractC51642Owp)) {
                AbstractC51642Owp.A02(nearbyPlace, abstractC51642Owp);
                return;
            }
            return;
        }
        if (AbstractC50867Og2.A19(abstractC51642Owp)) {
            ImmutableList immutableListA01 = AbstractC51642Owp.A01(abstractC51642Owp);
            if (nearbyPlace.A0B && immutableListA01.contains(nearbyPlace)) {
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableListA01.iterator();
                while (it.hasNext()) {
                    NearbyPlace nearbyPlace2 = (NearbyPlace) it.next();
                    String str = nearbyPlace2.A07;
                    AnonymousClass066.A00(str);
                    if (!str.equals(nearbyPlace.A07)) {
                        builder.add((Object) nearbyPlace2);
                    }
                }
                AbstractC51642Owp.A03(abstractC51642Owp, builder);
            }
            abstractC51642Owp.A05.A00(null, abstractC51642Owp.A08);
            NearbyPlacesView nearbyPlacesView = abstractC51642Owp.A06;
            nearbyPlacesView.A00.setVisibility(0);
            nearbyPlacesView.A01.setVisibility(8);
            nearbyPlacesView.A06.A03();
        }
    }
}
