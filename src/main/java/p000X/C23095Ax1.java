package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerViewerPopupUiState;

/* renamed from: X.Ax1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23095Ax1 extends AndroidViewModel {
    public FbUserSession A00;
    public final C273418w A01;
    public final InterfaceC12030Wt A02;
    public final C0WC A03;
    public final InterfaceC12090Wz A04;
    public final C0WF A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23095Ax1(Application application) {
        super(application);
        C24750yX.A0G(application, 1);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new MusicStickerViewerPopupUiState("", "", "", false));
        this.A03 = c0vwA10;
        this.A05 = AbstractC22352AkD.A0z(c0vwA10);
        this.A01 = C273518x.A00(82710);
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 1, 0);
        this.A02 = c07370AoA00;
        this.A04 = new C07380Ap(null, c07370AoA00);
    }
}
