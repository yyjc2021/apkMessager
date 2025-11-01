package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.KBv */
/* loaded from: classes8.dex */
public final class C42549KBv implements InterfaceC44616Kza {
    public View.OnLayoutChangeListener A00;
    public C0M4 A01;
    public C39162Ihj A02;
    public C43961wV A03;

    @Override // p000X.InterfaceC44616Kza
    public int Ahp() {
        C43961wV c43961wV = this.A03;
        if (!c43961wV.A05()) {
            return 0;
        }
        RichVideoPlayer richVideoPlayer = (RichVideoPlayer) c43961wV.A01();
        C51056OjJ c51056OjJ = richVideoPlayer.A05;
        return (c51056OjJ == null || !c51056OjJ.Ba0()) ? richVideoPlayer.Ahp() : richVideoPlayer.BND();
    }

    @Override // p000X.InterfaceC44616Kza
    public AbstractC42001JtZ Avn() {
        return null;
    }

    @Override // p000X.InterfaceC44616Kza
    public int BND() {
        return ((RichVideoPlayer) this.A03.A01()).BND();
    }

    @Override // p000X.InterfaceC44616Kza
    public boolean BRs() {
        C51056OjJ c51056OjJ = ((RichVideoPlayer) this.A03.A01()).A05;
        return c51056OjJ != null && c51056OjJ.Ba0();
    }

    @Override // p000X.InterfaceC44616Kza
    public void BSe() {
        this.A03.A03();
    }

    @Override // p000X.InterfaceC44616Kza
    public void Bcv(int i) {
        C43961wV c43961wV = this.A03;
        if (c43961wV.A05()) {
            RichVideoPlayer richVideoPlayer = (RichVideoPlayer) c43961wV.A01();
            EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
            richVideoPlayer.Cub(enumC105054wK, i);
            ((RichVideoPlayer) c43961wV.A01()).ChJ(enumC105054wK);
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void BxC() {
        C39162Ihj c39162Ihj = this.A02;
        if (c39162Ihj != null) {
            c39162Ihj.A00.A00();
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void ChZ(FbUserSession fbUserSession) {
        C43961wV c43961wV = this.A03;
        if (c43961wV.A05()) {
            ((RichVideoPlayer) c43961wV.A01()).ChJ(EnumC105054wK.A2g);
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void CmK(AbstractC1521779z abstractC1521779z) {
        C43961wV c43961wV = this.A03;
        if (!c43961wV.A05() || ((RichVideoPlayer) c43961wV.A01()).A0B == null) {
            return;
        }
        ((RichVideoPlayer) c43961wV.A01()).A0B.Cm7(abstractC1521779z);
    }

    @Override // p000X.InterfaceC44616Kza
    public void D1H(JVN jvn) {
    }

    @Override // p000X.InterfaceC44616Kza
    public void D2E(View.OnLayoutChangeListener onLayoutChangeListener) {
        this.A00 = onLayoutChangeListener;
    }

    @Override // p000X.InterfaceC44616Kza
    public void DAm() {
        this.A03.A04();
    }

    @Override // p000X.InterfaceC44616Kza
    public void DBl(FbUserSession fbUserSession, C22891AtO c22891AtO, C6HV c6hv, MontageBackgroundColor montageBackgroundColor, VideoPlayerParams videoPlayerParams, boolean z, boolean z2, boolean z3) {
        RichVideoPlayer richVideoPlayer = (RichVideoPlayer) this.A03.A01();
        richVideoPlayer.A0K(C6I3.A09);
        C6J9 c6j9A01 = AbstractC36436HSr.A0k(fbUserSession, videoPlayerParams).A01();
        richVideoPlayer.setScaleX(z ? -1.0f : 1.0f);
        richVideoPlayer.A0O(PlayerOrigin.A0O);
        richVideoPlayer.A0P(c6j9A01);
        if (z3) {
            richVideoPlayer.ChJ(EnumC105054wK.A2g);
        }
        richVideoPlayer.D1c(EnumC105054wK.A2g, z2);
        C39162Ihj c39162Ihj = this.A02;
        if (c39162Ihj != null) {
            c39162Ihj.A00.A01(c22891AtO);
        }
        ((RichVideoPlayer) this.A03.A01()).A07 = new EIX(this, 1);
    }

    @Override // p000X.InterfaceC44616Kza
    public void DDD() {
        C43961wV c43961wV = this.A03;
        if (c43961wV.A05()) {
            ((RichVideoPlayer) c43961wV.A01()).Cgd(EnumC105054wK.A2g);
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void DGX() {
        C43961wV c43961wV = this.A03;
        if (c43961wV.A05()) {
            ((RichVideoPlayer) c43961wV.A01()).A0J();
        }
    }

    @Override // p000X.InterfaceC44616Kza
    public void DGs(AbstractC1521779z abstractC1521779z) {
        C43961wV c43961wV = this.A03;
        if (!c43961wV.A05() || ((RichVideoPlayer) c43961wV.A01()).A0B == null) {
            return;
        }
        ((RichVideoPlayer) c43961wV.A01()).A0B.Cm7(abstractC1521779z);
    }
}
