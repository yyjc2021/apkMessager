package p000X;

import android.content.Context;
import com.facebook.video.plugins.SoundTogglePlugin;

/* loaded from: classes8.dex */
public final class JWK {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ SoundTogglePlugin A01;

    public JWK(Context context, SoundTogglePlugin soundTogglePlugin) {
        this.A01 = soundTogglePlugin;
        this.A00 = context;
    }

    public void A00(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        SoundTogglePlugin soundTogglePlugin = this.A01;
        EnumC105054wK enumC105054wK2 = SoundTogglePlugin.A08;
        if (((AbstractC36482HUz) soundTogglePlugin).A07 == null || soundTogglePlugin.A01 || SoundTogglePlugin.A08 != enumC105054wK) {
            return;
        }
        SoundTogglePlugin.A01(AbstractC93754aD.A0M(this.A00), soundTogglePlugin, !soundTogglePlugin.A02.BbM());
    }
}
