package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.CoverImagePlugin;
import com.facebook.video.plugins.LoadingSpinnerPlugin;
import com.facebook.video.plugins.common.VideoPlugin;

/* loaded from: classes7.dex */
public final class EIS implements HRE, CallerContextable {
    public static final CallerContext A07 = CallerContext.A06(EIS.class);
    public static final String __redex_internal_original_name = "MontageRichVideoPlayer";
    public EIT A00;
    public final FbUserSession A01;
    public final C30280EGi A02;
    public final EIR A03;
    public final PlayerOrigin A04;
    public final RichVideoPlayer A05;
    public final boolean A06;

    public EIS(FbUserSession fbUserSession, C30280EGi c30280EGi, EIR eir, PlayerOrigin playerOrigin, RichVideoPlayer richVideoPlayer, boolean z) {
        C18P.A1I(richVideoPlayer, playerOrigin);
        AbstractC93754aD.A1M(c30280EGi, fbUserSession);
        this.A05 = richVideoPlayer;
        this.A04 = playerOrigin;
        this.A03 = eir;
        this.A06 = z;
        this.A02 = c30280EGi;
        this.A01 = fbUserSession;
        richVideoPlayer.A07 = new EIX(this, 3);
        Context contextA0B = AbstractC93734aB.A0B(richVideoPlayer);
        richVideoPlayer.A0R(new VideoPlugin(contextA0B));
        richVideoPlayer.A0R(new CoverImagePlugin(contextA0B, A07));
        richVideoPlayer.A0R(new LoadingSpinnerPlugin(contextA0B));
    }

    @Override // p000X.HRE
    public int Ahp() {
        return this.A05.Ahp();
    }

    @Override // p000X.HRE
    public float Ahu() {
        int iBND = this.A05.BND();
        if (iBND <= 0) {
            return 0.0f;
        }
        return r0.Ahp() / iBND;
    }

    @Override // p000X.HRE
    public int Akm() {
        return this.A05.BND();
    }

    @Override // p000X.HRE
    public View BNo() {
        return this.A05;
    }

    @Override // p000X.HRE
    public boolean Bbm() {
        return this.A05.Bbl();
    }

    @Override // p000X.HRE
    public void BeU(Uri uri, VideoPlayerParams videoPlayerParams, int i, int i2, boolean z) {
        EIT eit;
        String str;
        int iA08;
        int i3;
        if (i2 <= 0) {
            throw C18N.A0k();
        }
        this.A02.A03(uri, videoPlayerParams);
        EIR eir = this.A03;
        if (eir != null) {
            FbUserSession fbUserSession = this.A01;
            PlayerOrigin playerOrigin = this.A04;
            C24750yX.A0I(fbUserSession, playerOrigin);
            C273418w.A0E(eir.A00).execute(new EIU(fbUserSession, eir, playerOrigin, videoPlayerParams));
        }
        C6J8 c6j8 = new C6J8(this.A01);
        c6j8.A02 = videoPlayerParams;
        c6j8.A00 = i / i2;
        c6j8.A02(A07);
        if (uri != null) {
            c6j8.A04(C2CD.A00(uri), "CoverImageParamsKey");
        }
        RichVideoPlayer richVideoPlayer = this.A05;
        richVideoPlayer.A0U(z);
        VideoDataSource videoDataSource = videoPlayerParams.A0a;
        richVideoPlayer.A0O((videoDataSource == null || (str = videoDataSource.A0B) == null || (iA08 = AbstractC18130li.A08(str, AbstractC76793hO.A00(86), 0, false)) <= 0 || (i3 = iA08 + 100) >= str.length() || AbstractC18130li.A07(str, "urn:mpeg:dash:profile:isoff-live:2011", i3) <= 0) ? this.A04 : PlayerOrigin.A0c);
        richVideoPlayer.A0P(c6j8.A01());
        richVideoPlayer.D1c(EnumC105054wK.A24, this.A06);
        if (this.A00 != null) {
            if (C18N.A1X(C1CO.A08(), 36311594846850487L) && (eit = this.A00) != null) {
                eit.A00.A0G.Bxy();
            }
            EIT eit2 = this.A00;
            if (eit2 != null) {
                eit2.A00.A0G.By3();
            }
        }
    }

    @Override // p000X.HRE
    public void ChJ(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        this.A05.A0N(enumC105054wK, -1);
    }

    @Override // p000X.HRE
    public void Cn1() {
    }

    @Override // p000X.HRE
    public void CsQ() {
        this.A05.A0N(EnumC105054wK.A24, -1);
    }

    @Override // p000X.HRE
    public void Cws(EIT eit) {
        this.A00 = eit;
    }

    @Override // p000X.HRE
    public void D1b(boolean z) {
        this.A05.D1c(EnumC105054wK.A00, z);
    }

    @Override // p000X.HRE
    public void DGZ() {
        this.A05.A0J();
    }

    @Override // p000X.HRE
    public void pause() {
        this.A05.Cgd(EnumC105054wK.A2g);
    }

    @Override // p000X.HRE
    public void stop() {
        RichVideoPlayer richVideoPlayer = this.A05;
        EnumC105054wK enumC105054wK = EnumC105054wK.A08;
        richVideoPlayer.Cgd(enumC105054wK);
        richVideoPlayer.Cub(enumC105054wK, 0);
    }
}
