package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.widget.RoundedCornersFrameLayout;

/* loaded from: classes7.dex */
public final class EI6 extends AbstractC34186GBk implements HSZ, CallerContextable {
    public static final String __redex_internal_original_name = "MontageViewerVideoController";
    public Drawable A00;
    public FbUserSession A01;
    public FbDraweeView A02;
    public VideoAttachmentData A03;
    public C1278160i A04;
    public EI5 A05;
    public HRE A06;
    public RoundedCornersFrameLayout A07;
    public boolean A09;
    public final Context A0A;
    public final HQ5 A0F;
    public final InterfaceC36391HQq A0G;
    public final InterfaceC165107nL A0H;
    public final C43961wV A0I;
    public final C0M4 A0C = C271918d.A00(101272);
    public final C0M4 A0E = C271918d.A00(16396);
    public final C0M4 A0B = C271918d.A00(69455);
    public final C0M4 A0D = C271818c.A00(101113);
    public Runnable A08 = new Runnable() { // from class: X.EI7
        public static final String __redex_internal_original_name = "MontageViewerVideoController$$ExternalSyntheticLambda0";

        @Override // java.lang.Runnable
        public final void run() {
            EI6 ei6 = this.A00;
            HRE hre = ei6.A06;
            if (hre != null) {
                ei6.A0F.DIu(hre.Ahu());
            }
            ((Handler) ei6.A0E.get()).postDelayed(ei6.A08, 42L);
        }
    };

    public EI6(Context context, ViewStub viewStub, FbUserSession fbUserSession, HQ5 hq5, EI5 ei5, InterfaceC36391HQq interfaceC36391HQq, InterfaceC165107nL interfaceC165107nL) {
        this.A0F = hq5;
        this.A0A = context;
        this.A0H = interfaceC165107nL;
        this.A0G = interfaceC36391HQq;
        this.A0I = C43961wV.A00(viewStub);
        this.A05 = ei5;
        this.A01 = fbUserSession;
        this.A04 = new C1278160i(context);
    }

    @Override // p000X.HSZ
    public long BJf() {
        if (this.A03 == null || this.A09 || this.A06 == null) {
            return 0L;
        }
        this.A0D.get();
        return Math.max(0L, (C18N.A1X(C1CO.A05(this.A01), 2378184483410287560L) ? this.A06.Akm() : this.A03.A04) - this.A06.Ahp());
    }

    @Override // p000X.HSZ
    public boolean Bbm() {
        HRE hre = this.A06;
        return hre != null && hre.Bbm();
    }

    @Override // p000X.HSZ
    public void D1b(boolean z) {
        HRE hre = this.A06;
        if (hre != null) {
            hre.D1b(z);
        }
    }

    @Override // p000X.HN6
    public void pause() {
        HRE hre = this.A06;
        if (hre != null) {
            hre.pause();
            AbstractC93734aB.A0I(this.A0E).removeCallbacks(this.A08);
        }
    }

    @Override // p000X.HSZ
    public void stop() {
        HRE hre = this.A06;
        if (hre != null) {
            hre.stop();
            AbstractC93734aB.A0I(this.A0E).removeCallbacks(this.A08);
        }
    }
}
