package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.resources.p103ui.FbFrameLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C4d extends AbstractC41979JtA {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C42041JuR A03;
    public C4c A04;
    public LithoView A05;

    @Override // p000X.AbstractC41979JtA
    public View A05(ViewGroup viewGroup) {
        C0WF c0wf = this.A04.A01;
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A02);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this.A03, 90);
        C22387Akn c22387Akn = new C22387Akn(this, 17);
        C22660ApM c22660ApMA00 = C22660ApM.A00(c0wf, this, 14);
        C22660ApM c22660ApMA002 = C22660ApM.A00(c0wf, this, 15);
        C18Q.A0W(fbUserSession, c0wf, migColorSchemeA0o);
        C25174Brf c25174Brf = new C25174Brf();
        c25174Brf.A00 = fbUserSession;
        c25174Brf.A06 = c0wf;
        c25174Brf.A01 = migColorSchemeA0o;
        c25174Brf.A02 = c22615AoZA0w;
        c25174Brf.A03 = c22387Akn;
        c25174Brf.A05 = c22660ApMA00;
        c25174Brf.A04 = c22660ApMA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = LithoView.A01(context, c25174Brf);
        FbFrameLayout fbFrameLayout = new FbFrameLayout(context);
        AbstractC22356AkH.A15(fbFrameLayout, -1);
        LithoView lithoView = this.A05;
        if (lithoView != null) {
            fbFrameLayout.addView(lithoView);
        }
        return fbFrameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    @Override // p000X.AbstractC41979JtA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0R(C6HZ c6hz, JZM jzm) {
        boolean z;
        C24750yX.A0G(jzm, 1);
        if (jzm.A01 == EnumC39851Ivw.A0L) {
            z = jzm.A03;
        }
        C4c c4c = this.A04;
        MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) c4c.A01.getValue();
        if (musicStickerPickerUiState != null && musicStickerPickerUiState.A05 != z) {
            C42041JuR c42041JuR = this.A03;
            boolean zA13 = c42041JuR.A13();
            if (z) {
                if (zA13) {
                    c42041JuR.A0c();
                }
            } else if (zA13) {
                c42041JuR.A0g();
            } else {
                c42041JuR.A0v(true);
            }
            CL0 cl0 = musicStickerPickerUiState.A03;
            MusicData musicData = musicStickerPickerUiState.A04;
            long j = musicStickerPickerUiState.A01;
            long j2 = musicStickerPickerUiState.A00;
            MontageStickerOverlayBounds montageStickerOverlayBounds = musicStickerPickerUiState.A02;
            AbstractC93754aD.A1N(cl0, musicData, 1);
            AbstractC22356AkH.A1U(c4c.A00, new MusicStickerPickerUiState(montageStickerOverlayBounds, cl0, musicData, j, j2, z));
        }
        return z;
    }
}
