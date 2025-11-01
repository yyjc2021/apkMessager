package p000X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicksilver.views.loading.progress.CircularProgressView;
import com.facebook.user.model.User;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.tiles.ThreadTileView;
import java.util.Timer;

/* renamed from: X.NPt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48738NPt {
    public int A00;
    public Context A01;
    public View A02;
    public ViewGroup A03;
    public C1Ae A04;
    public C273418w A05;
    public C273418w A06;
    public C48287Mye A07;
    public C41880Jr0 A08;
    public NH0 A09;
    public CircularProgressView A0A;
    public User A0B;
    public BetterTextView A0C;
    public BetterTextView A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public Timer A0K;
    public Timer A0L;
    public Timer A0M;
    public boolean A0N;

    public static BetterTextView A00(C48738NPt c48738NPt) {
        ViewGroup viewGroup = c48738NPt.A03;
        C24750yX.A0F(viewGroup);
        BetterTextView betterTextView = (BetterTextView) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0d4d);
        c48738NPt.A0C = betterTextView;
        return betterTextView;
    }

    public static BetterTextView A01(C48738NPt c48738NPt) {
        ViewGroup viewGroup = c48738NPt.A03;
        C24750yX.A0F(viewGroup);
        BetterTextView betterTextView = (BetterTextView) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0d50);
        c48738NPt.A0D = betterTextView;
        return betterTextView;
    }

    public static final void A02(FbUserSession fbUserSession, C46977MYw c46977MYw, C48738NPt c48738NPt) {
        String str;
        String str2;
        if (c46977MYw == null || (str = c46977MYw.A03) == null || (str2 = c46977MYw.A02) == null) {
            return;
        }
        NH0 nh0 = c48738NPt.A09;
        N00 n00 = new N00();
        n00.A00(MJ1.valueOf(str));
        n00.A01 = str2;
        nh0.A0B = new N36(n00);
        nh0.A0D = Integer.valueOf(c46977MYw.A00);
        nh0.A0F = c46977MYw.A01;
        ((C41911Jra) AbstractC165627oS.A12((Context) AbstractC93744aC.A0f(c48738NPt.A04, 66026), 115416)).A03(fbUserSession);
        nh0.A08(c46977MYw.A04);
    }

    public static final void A03(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        c48738NPt.A00 = 0;
        Timer timer = new Timer();
        c48738NPt.A0M = timer;
        timer.schedule(new OLF(fbUserSession, c48738NPt), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        ViewGroup viewGroup = c48738NPt.A03;
        if (viewGroup != null) {
            CircularProgressView circularProgressView = c48738NPt.A0A;
            if (circularProgressView == null) {
                circularProgressView = (CircularProgressView) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0d4e);
                c48738NPt.A0A = circularProgressView;
            }
            C24750yX.A0F(circularProgressView);
            circularProgressView.setVisibility(8);
            BetterTextView betterTextViewA00 = c48738NPt.A0C;
            if (betterTextViewA00 != null || (betterTextViewA00 = A00(c48738NPt)) != null) {
                betterTextViewA00.setText(2132031311);
            }
            BetterTextView betterTextView = c48738NPt.A0C;
            if (betterTextView != null) {
                ViewOnClickListenerC48816NbT.A00(betterTextView, fbUserSession, c48738NPt, 40);
            }
            BetterTextView betterTextViewA01 = c48738NPt.A0D;
            if (betterTextViewA01 == null) {
                betterTextViewA01 = A01(c48738NPt);
            }
            if (c48738NPt.A0G == null) {
                if (betterTextViewA01 != null) {
                    betterTextViewA01.setText(2132031310);
                }
            } else if (betterTextViewA01 != null) {
                betterTextViewA01.setText(c48738NPt.A0F);
            }
        }
    }

    public static final void A04(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2 = c48738NPt.A03;
        if (viewGroup2 != null) {
            LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup2);
            if (c48738NPt.A02 == null) {
                View viewInflate = layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e06a0, c48738NPt.A03, false);
                c48738NPt.A02 = viewInflate;
                if (viewInflate != null) {
                    viewInflate.setOnTouchListener(ViewOnTouchListenerC48829Nbg.A00);
                }
                View view = c48738NPt.A02;
                ViewParent parent = view != null ? view.getParent() : null;
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    viewGroup.removeView(c48738NPt.A02);
                }
                View view2 = c48738NPt.A02;
                ViewGroup viewGroup3 = c48738NPt.A03;
                if (view2 != null && viewGroup3 != null) {
                    viewGroup3.addView(view2);
                    c48738NPt.A08.A03(view2, null, viewGroup3.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190002));
                }
            }
            ViewGroup viewGroup4 = c48738NPt.A03;
            C24750yX.A0F(viewGroup4);
            ((ThreadTileView) AbstractC07540Bh.A02(viewGroup4, R.id._name_removed__res_0x7f0b0d4f)).A01(((C36571hz) AbstractC165617oR.A0m(c48738NPt.A04, fbUserSession, 67147)).A0Q(c48738NPt.A0B));
            CircularProgressView circularProgressView = c48738NPt.A0A;
            if (circularProgressView == null) {
                ViewGroup viewGroup5 = c48738NPt.A03;
                C24750yX.A0F(viewGroup5);
                circularProgressView = (CircularProgressView) AbstractC07540Bh.A02(viewGroup5, R.id._name_removed__res_0x7f0b0d4e);
                c48738NPt.A0A = circularProgressView;
            }
            C24750yX.A0F(circularProgressView);
            circularProgressView.A00();
            CircularProgressView circularProgressView2 = c48738NPt.A0A;
            C24750yX.A0F(circularProgressView2);
            circularProgressView2.setVisibility(0);
            BetterTextView betterTextViewA00 = c48738NPt.A0C;
            if (betterTextViewA00 != null || (betterTextViewA00 = A00(c48738NPt)) != null) {
                betterTextViewA00.setText(2132031306);
            }
            BetterTextView betterTextView = c48738NPt.A0C;
            if (betterTextView != null) {
                ViewOnClickListenerC48816NbT.A00(betterTextView, fbUserSession, c48738NPt, 41);
            }
            BetterTextView betterTextViewA01 = c48738NPt.A0D;
            if (betterTextViewA01 == null) {
                betterTextViewA01 = A01(c48738NPt);
            }
            String str = c48738NPt.A0G;
            if (str == null) {
                if (betterTextViewA01 != null) {
                    betterTextViewA01.setText(2132031312);
                }
            } else if (betterTextViewA01 != null) {
                betterTextViewA01.setText(str);
            }
        }
    }

    public static final void A05(FbUserSession fbUserSession, C48738NPt c48738NPt) {
        if (c48738NPt.A0J != null) {
            C47841MpC c47841MpC = (C47841MpC) C273418w.A0D(c48738NPt.A06);
            String str = c48738NPt.A0J;
            C24750yX.A0F(str);
            C47844MpF c47844MpF = new C47844MpF(c48738NPt);
            C24750yX.A0I(fbUserSession, str);
            ECH.A0d(c47841MpC.A00).A08(LWn.A00(c47844MpF, 29), AbstractC10760Rg.A0Z("leave_queue_method_tag", str), new OHQ(fbUserSession, str, 4));
        }
    }

    public static final void A06(FbUserSession fbUserSession, C48738NPt c48738NPt, int i) {
        C273418w.A07(c48738NPt.A05).A06(i == 10 ? new OC4(fbUserSession, c48738NPt) : new OE5(fbUserSession, c48738NPt, i));
    }

    public static void A07(C48738NPt c48738NPt) {
        C0M4 c0m4 = ((C47841MpC) c48738NPt.A06.A00.get()).A00.A00;
        ((C5LB) c0m4.get()).A06("poll_queue_method_tag");
        ((C5LB) c0m4.get()).A06("join_queue_method_tag");
        ((C5LB) c0m4.get()).A06("offline_match_method_tag");
    }

    public static final void A08(C48738NPt c48738NPt) {
        View view = c48738NPt.A02;
        if (view != null) {
            C41880Jr0.A02(view, new C49781Nyk(c48738NPt, 4));
        }
    }

    public static final void A09(C48738NPt c48738NPt, String str) {
        ViewGroup viewGroup = c48738NPt.A03;
        if (viewGroup != null) {
            if (c48738NPt.A0A == null) {
                c48738NPt.A0A = (CircularProgressView) AbstractC07540Bh.A02(viewGroup, R.id._name_removed__res_0x7f0b0d4e);
            }
            BetterTextView betterTextViewA00 = c48738NPt.A0C;
            if (betterTextViewA00 != null || (betterTextViewA00 = A00(c48738NPt)) != null) {
                betterTextViewA00.setText(2132031306);
            }
            BetterTextView betterTextView = c48738NPt.A0C;
            if (betterTextView != null) {
                ViewOnClickListenerC48815NbS.A01(betterTextView, c48738NPt, 53);
            }
            BetterTextView betterTextViewA01 = c48738NPt.A0D;
            if (betterTextViewA01 == null && (betterTextViewA01 = A01(c48738NPt)) == null) {
                return;
            }
            if (str == null) {
                str = "";
            }
            betterTextViewA01.setText(str);
        }
    }

    public final void A0A(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        Timer timer = this.A0L;
        if (timer != null) {
            timer.cancel();
            this.A0L = null;
        }
        if (this.A0J != null) {
            A05(fbUserSession, this);
        }
        A07(this);
        C48287Mye c48287Mye = this.A07;
        if (c48287Mye != null) {
            c48287Mye.A00();
        }
    }
}
