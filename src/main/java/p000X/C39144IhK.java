package p000X;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbView;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.widget.FbImageView;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.IhK */
/* loaded from: classes8.dex */
public final class C39144IhK extends AbstractC39178Ihz {
    public RelativeLayout A00;
    public SeekBar A01;
    public JMU A02;
    public ThreadKey A03;
    public FbView A04;
    public FbView A05;
    public C6IX A06;
    public FbImageView A07;
    public FbImageView A08;
    public FbImageView A09;
    public FbImageView A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public TextView A0E;
    public TextView A0F;
    public final long A0G;
    public final FbUserSession A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C40901JXe A0L;
    public final long A0M;

    public C39144IhK(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        super(context, null, AbstractC22357AkI.A1Y(fbUserSession) ? 1 : 0);
        this.A0H = fbUserSession;
        this.A03 = threadKey;
        this.A0G = 42L;
        this.A0J = AbstractC165607oQ.A0M();
        this.A0L = new C40901JXe();
        this.A0M = 10000L;
        this.A0K = C273318u.A01(context, 67082);
        this.A0I = AbstractC22354AkF.A0U(context);
        this.A00 = (RelativeLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b183f);
        this.A01 = (SeekBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1409);
        this.A0E = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b0781);
        this.A0F = AbstractC36435HSq.A0l(this, R.id._name_removed__res_0x7f0b12d3);
        this.A0E.setTextColor(-1);
        this.A0F.setTextColor(-1);
        A00(this);
        C39140IhC.A03(this, 11);
        C39140IhC.A03(this, 10);
        C39140IhC.A03(this, 9);
        C54054QnB.A00().A06(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C39144IhK c39144IhK) {
        boolean z;
        C40901JXe c40901JXe = c39144IhK.A0L;
        FbUserSession fbUserSession = c39144IhK.A0H;
        if (c40901JXe.A01(fbUserSession, c39144IhK.A03)) {
            c39144IhK.A08 = (FbImageView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b0425);
            c39144IhK.A09 = (FbImageView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b1316);
            c39144IhK.A0A = (FbImageView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b14ab);
            FbView fbView = (FbView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b184c);
            c39144IhK.A05 = fbView;
            if (fbView != null) {
                AbstractC165617oR.A11(fbView, AbstractC22353AkE.A03(c39144IhK.getContext(), EnumC41571rt.A0k));
            }
            FbView fbView2 = (FbView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b140c);
            c39144IhK.A04 = fbView2;
            if (fbView2 != null) {
                fbView2.setBackgroundResource(C01903.seek_bar_bottom_gradient);
            }
            FbImageView fbImageView = c39144IhK.A09;
            if (fbImageView != null) {
                AbstractC36436HSr.A1G(fbImageView, EnumC34131dQ.A6O, AbstractC165617oR.A0D(c39144IhK.A0J));
            }
            FbImageView fbImageView2 = c39144IhK.A0A;
            if (fbImageView2 != null) {
                AbstractC36436HSr.A1G(fbImageView2, EnumC34131dQ.A3I, AbstractC165617oR.A0D(c39144IhK.A0J));
            }
        } else {
            c39144IhK.A08 = (c39144IhK.A0C || c39144IhK.A03 != null) ? (FbImageView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b11c3) : null;
        }
        if (c40901JXe.A00(fbUserSession, c39144IhK.A03)) {
            FbImageView fbImageView3 = (FbImageView) AbstractC07540Bh.A02(c39144IhK, R.id._name_removed__res_0x7f0b0f36);
            c39144IhK.A07 = fbImageView3;
            if (fbImageView3 != null) {
                K09.A01(fbImageView3, c39144IhK, 92);
            }
        }
        FbImageView fbImageView4 = c39144IhK.A08;
        if (fbImageView4 != null) {
            K09.A01(fbImageView4, c39144IhK, 93);
        }
        FbImageView fbImageView5 = c39144IhK.A0A;
        if (fbImageView5 != null) {
            K09.A01(fbImageView5, c39144IhK, 94);
        }
        FbImageView fbImageView6 = c39144IhK.A09;
        if (fbImageView6 != null) {
            K09.A01(fbImageView6, c39144IhK, 95);
        }
        RelativeLayout relativeLayout = c39144IhK.A00;
        relativeLayout.setPadding(0, relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        c39144IhK.A01.setOnSeekBarChangeListener(new K1Y(c39144IhK, 3));
        boolean zA1X = C18N.A1X(C1CO.A08(), 36320455364198791L);
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36325557784631928L)) {
            C6IX c6ix = c39144IhK.A06;
            if (c6ix != null) {
                boolean zA00 = c6ix.A00();
                z = true;
                if (!zA00) {
                    z = false;
                }
            }
            A03(c39144IhK, EnumC105054wK.A2f, false);
        }
        if (!zA1X) {
            A05(c39144IhK, false);
            A03(c39144IhK, EnumC105054wK.A2f, false);
        }
        z = c39144IhK.A0D;
        A05(c39144IhK, z);
        A03(c39144IhK, EnumC105054wK.A2f, false);
    }

    public static final void A01(C39144IhK c39144IhK, int i) {
        C6IC c6ic = ((AbstractC36482HUz) c39144IhK).A06;
        if (c6ic != null) {
            c6ic.A0A(new C6JV(EnumC105054wK.A2g, i));
            return;
        }
        L6R l6r = ((AbstractC36482HUz) c39144IhK).A07;
        if (l6r != null) {
            l6r.Cub(EnumC105054wK.A2g, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0025, code lost:
    
        if (r0 < r6) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C39144IhK c39144IhK, int i) {
        String str;
        int iAhp;
        int iBND;
        VideoPlayerParams videoPlayerParams = ((AbstractC39178Ihz) c39144IhK).A09;
        if (videoPlayerParams == null || (str = videoPlayerParams.A0u) == null) {
            return;
        }
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39144IhK).A09;
        if (anonymousClass899 != null) {
            iAhp = anonymousClass899.A02(((AbstractC36482HUz) c39144IhK).A03, str);
        } else {
            L6R l6r = ((AbstractC36482HUz) c39144IhK).A07;
            if (l6r == null) {
                return;
            } else {
                iAhp = l6r.Ahp();
            }
        }
        AnonymousClass899 anonymousClass8992 = ((AbstractC36482HUz) c39144IhK).A09;
        if (anonymousClass8992 != null) {
            iBND = anonymousClass8992.A03(((AbstractC36482HUz) c39144IhK).A03, str);
        } else {
            L6R l6r2 = ((AbstractC36482HUz) c39144IhK).A07;
            if (l6r2 == null) {
                return;
            } else {
                iBND = l6r2.BND();
            }
        }
        int i2 = (int) (iAhp + (c39144IhK.A0M * i));
        if (i2 <= 0) {
            if (i2 < 0) {
                i2 = 0;
                A01(c39144IhK, i2);
                return;
            }
            A01(c39144IhK, iBND);
        }
    }

    public static final void A03(C39144IhK c39144IhK, EnumC105054wK enumC105054wK, boolean z) {
        C6IC c6ic = ((AbstractC36482HUz) c39144IhK).A06;
        if (c6ic != null) {
            c6ic.A0A(new C6IT(enumC105054wK, z));
        } else {
            L6R l6r = ((AbstractC36482HUz) c39144IhK).A07;
            if (l6r != null) {
                l6r.D1c(enumC105054wK, z);
            }
        }
        A06(c39144IhK, z);
        if (c39144IhK.A0B && C18N.A1X(C1CO.A0A(c39144IhK.A0H), 36325557784500854L)) {
            ((C93834aM) C273418w.A0D(c39144IhK.A0K)).A03(c39144IhK.A00, AbstractC165627oS.A0o(c39144IhK.A0I), C18N.A0t(c39144IhK.getContext(), 2132025448));
        }
    }

    public static final void A05(C39144IhK c39144IhK, boolean z) {
        EnumC34131dQ enumC34131dQ = z ? EnumC34131dQ.A5U : EnumC34131dQ.A5m;
        FbImageView fbImageView = c39144IhK.A08;
        if (fbImageView != null) {
            AbstractC36436HSr.A1G(fbImageView, enumC34131dQ, AbstractC165617oR.A0D(c39144IhK.A0J));
        }
    }

    public static final void A06(C39144IhK c39144IhK, boolean z) {
        EnumC34131dQ enumC34131dQ = (c39144IhK.A0B && C18N.A1X(C1CO.A0A(c39144IhK.A0H), 36325557784500854L)) ? EnumC34131dQ.A5N : z ? EnumC34131dQ.A0o : EnumC34131dQ.A0p;
        FbImageView fbImageView = c39144IhK.A07;
        if (fbImageView != null) {
            AbstractC36436HSr.A1G(fbImageView, enumC34131dQ, AbstractC165617oR.A0D(c39144IhK.A0J));
        }
    }

    public static final boolean A07(C39144IhK c39144IhK) {
        String str;
        Boolean boolValueOf;
        boolean zBZT;
        VideoPlayerParams videoPlayerParams = ((AbstractC39178Ihz) c39144IhK).A09;
        if (videoPlayerParams == null || (str = videoPlayerParams.A0u) == null) {
            return false;
        }
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39144IhK).A09;
        if (anonymousClass899 != null) {
            zBZT = anonymousClass899.A0A(((AbstractC36482HUz) c39144IhK).A03, str);
        } else {
            L6R l6r = ((AbstractC36482HUz) c39144IhK).A07;
            if (l6r == null) {
                boolValueOf = null;
                return AbstractC22359AkK.A1Y(boolValueOf);
            }
            zBZT = l6r.BZT();
        }
        boolValueOf = Boolean.valueOf(zBZT);
        return AbstractC22359AkK.A1Y(boolValueOf);
    }

    public static final boolean A08(C39144IhK c39144IhK) {
        String str;
        Boolean boolValueOf;
        boolean zIsPlaying;
        if (C18N.A1X(C1CO.A0B(c39144IhK.A0H, 0), 36325557784631928L)) {
            C6IX c6ix = c39144IhK.A06;
            return c6ix != null && c6ix.A00();
        }
        VideoPlayerParams videoPlayerParams = ((AbstractC39178Ihz) c39144IhK).A09;
        if (videoPlayerParams == null || (str = videoPlayerParams.A0u) == null) {
            return false;
        }
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) c39144IhK).A09;
        if (anonymousClass899 != null) {
            zIsPlaying = anonymousClass899.A0B(((AbstractC36482HUz) c39144IhK).A03, str);
        } else {
            L6R l6r = ((AbstractC36482HUz) c39144IhK).A07;
            if (l6r == null) {
                boolValueOf = null;
                return C18O.A1Y(boolValueOf, true);
            }
            zIsPlaying = l6r.isPlaying();
        }
        boolValueOf = Boolean.valueOf(zIsPlaying);
        return C18O.A1Y(boolValueOf, true);
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "VideoMessageControlsPlugin";
    }

    @Override // p000X.AbstractC39178Ihz
    public void A0k(int i) {
        RelativeLayout relativeLayout;
        int i2;
        super.A0k(i);
        if (this.A06 == C6IX.A04 && C18N.A1X(C1CO.A0A(this.A0H), 36325557784566391L)) {
            int iA0D = AbstractC36437HSs.A0D(this.A08);
            FbImageView fbImageView = this.A09;
            if (fbImageView != null) {
                fbImageView.setVisibility(iA0D);
            }
            FbImageView fbImageView2 = this.A0A;
            if (fbImageView2 != null) {
                fbImageView2.setVisibility(iA0D);
            }
        } else {
            FbImageView fbImageView3 = this.A08;
            if (fbImageView3 != null) {
                fbImageView3.setVisibility(i);
            }
            FbImageView fbImageView4 = this.A09;
            if (fbImageView4 != null) {
                fbImageView4.setVisibility(i);
            }
            FbImageView fbImageView5 = this.A0A;
            if (fbImageView5 != null) {
                fbImageView5.setVisibility(i);
            }
        }
        FbImageView fbImageView6 = this.A07;
        if (fbImageView6 != null) {
            fbImageView6.setVisibility(i);
        }
        FbView fbView = this.A05;
        if (fbView != null) {
            fbView.setVisibility(i);
        }
        FbView fbView2 = this.A04;
        if (fbView2 != null) {
            fbView2.setVisibility(i);
        }
        FbImageView fbImageView7 = this.A08;
        if (fbImageView7 == null || fbImageView7.getVisibility() != 0) {
            relativeLayout = this.A00;
            i2 = 0;
        } else {
            relativeLayout = this.A00;
            i2 = C01903.layout_video_control_gradient;
        }
        relativeLayout.setBackgroundResource(i2);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMediaDimensionsEvent(J4K j4k) {
        C24750yX.A0G(j4k, 0);
        if (j4k.A00 == 2) {
            int i = j4k.A02;
            int i2 = j4k.A01;
            Integer num = i == i2 ? C0RG.A0C : i < i2 ? C0RG.A01 : C0RG.A00;
            FbImageView fbImageView = this.A09;
            if (fbImageView != null) {
                fbImageView.setVisibility(num == C0RG.A01 ? 8 : 0);
            }
            FbImageView fbImageView2 = this.A0A;
            if (fbImageView2 != null) {
                fbImageView2.setVisibility(num == C0RG.A01 ? 8 : 0);
            }
        } else {
            FbImageView fbImageView3 = this.A09;
            if (fbImageView3 != null) {
                fbImageView3.setVisibility(0);
            }
            FbImageView fbImageView4 = this.A0A;
            if (fbImageView4 != null) {
                fbImageView4.setVisibility(0);
            }
        }
        C54054QnB.A00().A07(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMediaViewerDestroyEvent(C40423JDs c40423JDs) {
        C54054QnB.A00().A07(this);
    }
}
