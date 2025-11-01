package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.gif.AnimatedImagePlayButtonView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;

/* renamed from: X.IhV */
/* loaded from: classes8.dex */
public final class C39154IhV extends AbstractC36482HUz {
    public final AnimatedImagePlayButtonView A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C39154IhV(FbUserSession fbUserSession, Context context) {
        super(context, null, AbstractC93744aC.A1W(fbUserSession) ? 1 : 0);
        this.A02 = fbUserSession;
        this.A01 = C273518x.A00(66885);
        A0D(C01932._name_removed__res_0x7f1e0066);
        this.A00 = (AnimatedImagePlayButtonView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0112);
        AbstractC36436HSr.A1R(new C39141IhD(fbUserSession, this), this);
    }

    public static final C167327sI A00(C39154IhV c39154IhV) {
        C131276Fw c131276Fw = (C131276Fw) C273418w.A0D(c39154IhV.A01);
        C6J9 c6j9 = ((AbstractC36482HUz) c39154IhV).A05;
        String strA03 = c6j9 != null ? c6j9.A03() : null;
        PlayerOrigin playerOrigin = ((AbstractC36482HUz) c39154IhV).A03;
        if (playerOrigin == null) {
            playerOrigin = PlayerOrigin.A0m;
        }
        return c131276Fw.A07(playerOrigin, strA03).A04();
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        VideoPlayerParams videoPlayerParams;
        this.A00.A0U(C0RG.A0N);
        C6J9 c6j9 = ((AbstractC36482HUz) this).A05;
        if (c6j9 == null || (videoPlayerParams = c6j9.A03) == null || !videoPlayerParams.A2C) {
            return;
        }
        ((AbstractC36482HUz) this).A05 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0022 A[RETURN] */
    @Override // p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) {
        boolean zIsPlaying;
        C24750yX.A0G(c6j9, 0);
        if (c6j9.A03.A2C) {
            ((AbstractC36482HUz) this).A05 = c6j9;
        }
        C24750yX.A0B(c6j9.A01);
        if (((AbstractC36482HUz) this).A0B) {
            C167327sI c167327sIA00 = A00(this);
            if (c167327sIA00 != null) {
                zIsPlaying = c167327sIA00.isPlaying();
                if (zIsPlaying) {
                    return;
                }
            }
        } else {
            L6R l6r = ((AbstractC36482HUz) this).A07;
            if (l6r != null) {
                zIsPlaying = l6r.isPlaying();
                if (zIsPlaying) {
                }
            }
        }
        this.A00.A0U(C0RG.A00);
    }
}
