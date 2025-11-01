package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28426DaI implements InterfaceC30531Og {
    public final ThirdPartyAppsSettingsRepository A00;
    public final Context A01;
    public final FbUserSession A02;

    @NeverInline
    public C28426DaI(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A00 = (ThirdPartyAppsSettingsRepository) C1C7.A05(fbUserSession, 82339);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = this.A00;
            ((C23K) C273418w.A0D(thirdPartyAppsSettingsRepository.A04)).A00(thirdPartyAppsSettingsRepository.A07);
            C29054DmG.A04(this, null, AbstractC93754aD.A10(), 12);
        } else {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                throw C18P.A0c(str);
            }
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = this.A00;
            ((C23K) C273418w.A0D(thirdPartyAppsSettingsRepository2.A04)).A01(thirdPartyAppsSettingsRepository2.A07);
        }
    }
}
