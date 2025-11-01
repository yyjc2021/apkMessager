package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gdx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34705Gdx implements InterfaceC36367HPs {
    public final FbUserSession A00;
    public final C4H2 A01 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C34705Gdx(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36367HPs
    public C33012Fhp AYQ() {
        C18N.A19();
        C1YE c1ye = this.A02;
        c1ye.A05("messaging.aibot.intf.AiBotPluginSpec", "getAiBotFacebookProfileProvider");
        c1ye.A00();
        return null;
    }

    @Override // p000X.InterfaceC36367HPs
    public C22367AkT Avm() {
        C18N.A19();
        C1YE c1ye = this.A02;
        c1ye.A05("messaging.aibot.intf.AiBotPluginSpec", "getLauncher");
        c1ye.A00();
        return null;
    }

    @Override // p000X.InterfaceC36367HPs
    public void CiM(Context context, C2ON c2on, FbUserSession fbUserSession) {
        C18N.A19();
        C1YE c1ye = this.A02;
        c1ye.A05("messaging.aibot.intf.AiBotPluginSpec", "prefetchUgcAiHome");
        c1ye.A00();
    }
}
