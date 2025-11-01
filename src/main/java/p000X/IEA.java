package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class IEA extends AbstractC37843Hyi {
    public final /* synthetic */ ImageView.ScaleType A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C40821JTx A02;
    public final /* synthetic */ KD9 A03;

    public IEA(ImageView.ScaleType scaleType, FbUserSession fbUserSession, C40821JTx c40821JTx, KD9 kd9) {
        this.A03 = kd9;
        this.A01 = fbUserSession;
        this.A00 = scaleType;
        this.A02 = c40821JTx;
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        C18960nH.A0E(KD9.__redex_internal_original_name, "Failed to load gallery image");
    }
}
