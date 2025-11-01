package p000X;

import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.video.player.FbVideoView;
import com.facebook.video.plugins.CoverImagePlugin;

/* renamed from: X.IgX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39100IgX extends FbVideoView implements InterfaceC44576Kyw, CallerContextable {
    public static final CallerContext A0G = CallerContext.A08(C39100IgX.class, "video_cover");
    public static final String __redex_internal_original_name = "VideoMessageMediaView";
    public GestureDetector A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public JMJ A05;
    public JMO A06;
    public C39144IhK A07;
    public CoverImagePlugin A08;
    public C188728ux A09;
    public AbstractC131886Ir A0A;
    public Integer A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public IFJ A0F;

    @Override // com.facebook.video.player.RichVideoPlayer
    public void A0I() {
        this.A0F = new IFJ(Ahp(), isPlaying(), 2);
        super.A0I();
    }

    @Override // p000X.InterfaceC44576Kyw
    public IFJ BNZ() {
        return new IFJ(Ahp(), isPlaying(), 2);
    }

    @Override // p000X.InterfaceC44576Kyw
    public IFJ BNa() {
        return this.A0F;
    }

    @Override // p000X.InterfaceC44576Kyw
    public void BSK() {
        this.A07.A0k(8);
    }

    @Override // p000X.InterfaceC44576Kyw
    public void ChY(int i) {
        String strBNI;
        Number number;
        if (this.A0E && (strBNI = BNI()) != null && (number = (Number) ((C189188vj) C273418w.A0D(this.A04)).A02.A04(strBNI)) != null) {
            i = number.intValue();
        }
        Cub(EnumC105054wK.A2g, i);
        if (isPlaying()) {
            return;
        }
        ChJ(EnumC105054wK.A2h);
    }

    @Override // p000X.InterfaceC44576Kyw
    public void D9a() {
        this.A07.A0k(0);
    }
}
