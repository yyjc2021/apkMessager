package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.intereffectlinking.InterEffectLinkingFailureHandler;
import com.google.common.collect.ImmutableList;

/* loaded from: classes10.dex */
public final class R3O implements InterfaceC55642Rm5 {
    public final /* synthetic */ R3N A00;

    public R3O(R3N r3n) {
        this.A00 = r3n;
    }

    @Override // p000X.InterfaceC55642Rm5
    public void CrF(String str, boolean z, InterEffectLinkingFailureHandler interEffectLinkingFailureHandler) {
        AbstractC93754aD.A1K(str, interEffectLinkingFailureHandler);
        R3N r3n = this.A00;
        C52448PnY c52448PnY = (C52448PnY) C273418w.A0D(r3n.A06);
        FbUserSession fbUserSession = r3n.A01;
        C24750yX.A0G(fbUserSession, 0);
        C201629hV c201629hVA02 = ((C41733Jme) C273418w.A0D(c52448PnY.A01)).A02(ImmutableList.m411of((Object) str));
        InterfaceC76673fl interfaceC76673fl = c52448PnY.A00.A00.A00;
        ((HTL) AbstractC272018e.A09(interfaceC76673fl, 502)).A0j((Context) AbstractC272018e.A09(interfaceC76673fl, 66026), fbUserSession);
        ((HTL) AbstractC272018e.A09(interfaceC76673fl, 502)).A0j((Context) AbstractC272018e.A09(interfaceC76673fl, 66026), fbUserSession).A0A(c201629hVA02);
    }
}
