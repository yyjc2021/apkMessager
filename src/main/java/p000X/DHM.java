package p000X;

import android.content.Context;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DHM implements EAQ {
    public static final Set A03 = AbstractC23750vr.A07("is_first_screen", "logging_parameters", "referral_source");
    public final Map A00;
    public final Map A01;
    public final /* synthetic */ C48944Ndo A02;

    public DHM(Boolean bool, Map map, Map map2, long j) {
        this.A02 = new C48944Ndo(bool, "com.bloks.www.screen_query.avatar_bridges_viewer_unlockables", null, map, map2, 719983200, j, true);
        this.A00 = map;
        this.A01 = map2;
    }

    public void A00(InterfaceC50500OVr interfaceC50500OVr, HYA hya) {
        AbstractC93754aD.A1K(interfaceC50500OVr, hya);
        this.A02.A02(interfaceC50500OVr, hya, null, false);
    }

    @Override // p000X.EAQ
    public Map AVi() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAQ
    public Map Aer() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAQ
    public void BUZ(InterfaceC50500OVr interfaceC50500OVr, HYA hya) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAQ
    public void Cjr(Context context, InterfaceC50500OVr interfaceC50500OVr, HYA hya) {
        throw C0RU.createAndThrow();
    }
}
