package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.FbImageView;
import com.facebook.widget.RoundedCornersFrameLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.IkA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39238IkA extends HTS {
    public int A00;
    public int A01;
    public int A02;
    public Uri A03;
    public RelativeLayout A04;
    public C0X0 A05;
    public LifecycleOwner A06;
    public FbUserSession A07;
    public CallerContext A08;
    public C53F A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C194979Hm A0D;
    public LithoView A0E;
    public LithoView A0F;
    public LithoView A0G;
    public LithoView A0H;
    public LithoView A0I;
    public LithoView A0J;
    public LithoView A0K;
    public JQ6 A0L;
    public MediaViewerTheme A0M;
    public ThreadKey A0N;
    public ThreadSummary A0O;
    public MediaMessageItem A0P;
    public FbLinearLayout A0Q;
    public FbImageView A0R;
    public RoundedCornersFrameLayout A0S;
    public RoundedCornersFrameLayout A0T;
    public C1282862g A0U;
    public CharSequence A0V;
    public String A0W;
    public String A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;

    public static final FrameLayout.LayoutParams A00(C39238IkA c39238IkA) {
        RoundedCornersFrameLayout roundedCornersFrameLayout = c39238IkA.A0T;
        if (roundedCornersFrameLayout == null) {
            C24750yX.A0O("roundedCornersView");
            throw C0RU.createAndThrow();
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(roundedCornersFrameLayout.getLayoutParams());
        if ((layoutParams.width == -1 || layoutParams.height == -1) && c39238IkA.A01 > 0 && c39238IkA.A02 > 0) {
            c39238IkA.A02(layoutParams);
        }
        int iMax = (int) Math.max(layoutParams.height, 350.0d);
        layoutParams.height = iMax;
        int iMax2 = (int) Math.max(layoutParams.width, 350.0d);
        layoutParams.width = iMax2;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iMax2, iMax);
        layoutParams2.gravity = 17;
        return layoutParams2;
    }

    public static final C25112Bqf A01(C39238IkA c39238IkA) {
        MigColorScheme migColorSchemeA0W = AbstractC36439HSu.A0W(c39238IkA);
        FbUserSession fbUserSession = c39238IkA.A07;
        C0X0 c0x0 = c39238IkA.A05;
        LifecycleOwner lifecycleOwner = c39238IkA.A06;
        MediaMessageItem mediaMessageItem = c39238IkA.A0P;
        boolean zA05 = AbstractC182408iA.A05(mediaMessageItem.AzZ());
        ThreadKey threadKey = c39238IkA.A0N;
        boolean z = c39238IkA.A0Y;
        C273418w.A0D(c39238IkA.A0A);
        boolean zA1X = C18N.A1X(C1CO.A0A(fbUserSession), 36324634367186710L);
        MediaViewerTheme mediaViewerTheme = c39238IkA.A0M;
        C22554AnZ c22554AnZ = new C22554AnZ(c39238IkA, 47);
        AbstractC93764aE.A0k(2, c0x0, lifecycleOwner, migColorSchemeA0W);
        C24750yX.A0G(mediaViewerTheme, 10);
        C25112Bqf c25112Bqf = new C25112Bqf();
        c25112Bqf.A02 = fbUserSession;
        c25112Bqf.A00 = c0x0;
        c25112Bqf.A01 = lifecycleOwner;
        c25112Bqf.A06 = migColorSchemeA0W;
        c25112Bqf.A05 = mediaMessageItem;
        c25112Bqf.A09 = zA05;
        c25112Bqf.A04 = threadKey;
        c25112Bqf.A0A = z;
        c25112Bqf.A08 = zA1X;
        c25112Bqf.A03 = mediaViewerTheme;
        c25112Bqf.A07 = c22554AnZ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25112Bqf;
    }

    private final void A02(ViewGroup.LayoutParams layoutParams) {
        RelativeLayout relativeLayout = this.A04;
        if (relativeLayout != null) {
            int height = relativeLayout.getHeight();
            RelativeLayout relativeLayout2 = this.A04;
            if (relativeLayout2 != null) {
                int width = relativeLayout2.getWidth();
                float f = this.A02 / this.A01;
                float f2 = width;
                float f3 = height;
                if (f > f2 / f3) {
                    layoutParams.height = (int) (f2 / f);
                } else {
                    layoutParams.height = height;
                    width = (int) (f3 * f);
                }
                layoutParams.width = width;
                return;
            }
        }
        C24750yX.A0O("mediaMessageContainer");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C39238IkA c39238IkA, int i) {
        int iMax;
        RoundedCornersFrameLayout roundedCornersFrameLayout;
        if (c39238IkA.A01 <= 0 || c39238IkA.A02 <= 0) {
            return;
        }
        boolean z = c39238IkA.A0e;
        if (!z) {
            i = 0;
        }
        RoundedCornersFrameLayout roundedCornersFrameLayout2 = c39238IkA.A0T;
        if (roundedCornersFrameLayout2 != null) {
            roundedCornersFrameLayout2.setCornerRadius(i);
            RoundedCornersFrameLayout roundedCornersFrameLayout3 = c39238IkA.A0T;
            if (roundedCornersFrameLayout3 != null) {
                ViewGroup.LayoutParams layoutParams = roundedCornersFrameLayout3.getLayoutParams();
                if (z || !c39238IkA.A0b) {
                    C24750yX.A0F(layoutParams);
                    c39238IkA.A02(layoutParams);
                    FbImageView fbImageView = c39238IkA.A0R;
                    if (fbImageView != null && fbImageView.getVisibility() == 0) {
                        layoutParams.height = (int) Math.max(layoutParams.height, 350.0d);
                        iMax = (int) Math.max(layoutParams.width, 350.0d);
                    }
                    roundedCornersFrameLayout = c39238IkA.A0T;
                    if (roundedCornersFrameLayout != null) {
                        roundedCornersFrameLayout.setLayoutParams(layoutParams);
                        return;
                    }
                } else {
                    iMax = -1;
                    layoutParams.height = -1;
                }
                layoutParams.width = iMax;
                roundedCornersFrameLayout = c39238IkA.A0T;
                if (roundedCornersFrameLayout != null) {
                }
            }
        }
        C24750yX.A0O("roundedCornersView");
        throw C0RU.createAndThrow();
    }

    public final View A04() {
        RoundedCornersFrameLayout roundedCornersFrameLayout = this.A0T;
        if (roundedCornersFrameLayout != null) {
            return AbstractC36436HSr.A0N(roundedCornersFrameLayout);
        }
        C24750yX.A0O("roundedCornersView");
        throw C0RU.createAndThrow();
    }

    public final void A05() {
        String str;
        int iA0D = AbstractC36437HSs.A0D(this.A0R);
        LithoView lithoView = this.A0E;
        if (lithoView == null) {
            str = "blurredMediaInfoView";
        } else {
            lithoView.A10(null);
            RoundedCornersFrameLayout roundedCornersFrameLayout = this.A0S;
            if (roundedCornersFrameLayout != null) {
                roundedCornersFrameLayout.setVisibility(iA0D);
                View viewA04 = A04();
                if (viewA04 != null) {
                    viewA04.setVisibility(0);
                }
                A07(true);
                this.A0U = null;
                this.A0D = new C194979Hm(false, this.A0c, 5);
                A03(this, this.A00);
                return;
            }
            str = "blurFrameLayout";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(boolean z) throws Resources.NotFoundException {
        RoundedCornersFrameLayout roundedCornersFrameLayout;
        Resources resources;
        String string;
        if (this.A0c || this.A0U != null) {
            FbImageView fbImageView = this.A0R;
            if (z && fbImageView != null) {
                AbstractC1286864n.A01(this.A03, fbImageView, this.A09, this.A08);
            }
            FbImageView fbImageView2 = this.A0R;
            if (fbImageView2 != null) {
                fbImageView2.setVisibility(0);
            }
            LithoView lithoView = this.A0E;
            String str = "blurredMediaInfoView";
            if (lithoView != null) {
                C24750yX.A0C(lithoView.A0A);
                C1282862g c1282862g = this.A0U;
                C9O6 c9o6 = null;
                if (c1282862g != null) {
                    c9o6 = new C9O6(AbstractC165617oR.A0D(this.A0C), c1282862g, true, true);
                    lithoView.A10(c9o6);
                    roundedCornersFrameLayout = this.A0S;
                    if (roundedCornersFrameLayout == null) {
                        roundedCornersFrameLayout.setVisibility(0);
                        AbstractC93754aD.A17(A04());
                        A07(false);
                        this.A0D = new C194979Hm(true, this.A0c, 5);
                        A03(this, this.A00);
                        return;
                    }
                    str = "blurFrameLayout";
                } else {
                    if (this.A0c) {
                        String str2 = this.A0X;
                        if (str2 == null || str2.equals("")) {
                            resources = getResources();
                            string = resources.getString(2132025450);
                        } else {
                            resources = getResources();
                            string = AbstractC93744aC.A0l(resources, str2, 2132025451);
                        }
                        c1282862g = new C1282862g(null, null, EnumC34131dQ.A31, null, string, resources.getString(2132025449), null, false);
                        c9o6 = new C9O6(AbstractC165617oR.A0D(this.A0C), c1282862g, true, true);
                    }
                    lithoView.A10(c9o6);
                    roundedCornersFrameLayout = this.A0S;
                    if (roundedCornersFrameLayout == null) {
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A07(boolean z) {
        int i;
        LithoView lithoView = this.A0F;
        if (lithoView != null) {
            LithoView lithoView2 = this.A0I;
            if (lithoView2 == null) {
                C24750yX.A0O("mediaSourcePillView");
                throw C0RU.createAndThrow();
            }
            if (lithoView2.getVisibility() == 0 || !this.A0Z) {
                i = 8;
            } else {
                if (!AbstractC41818JoB.A00(this.A07, this.A0P)) {
                    i = 0;
                    if (!z) {
                    }
                }
            }
            lithoView.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A08(boolean z) {
        int i;
        LithoView lithoView = this.A0I;
        if (lithoView == null) {
            C24750yX.A0O("mediaSourcePillView");
            throw C0RU.createAndThrow();
        }
        if (this.A0a) {
            i = z ? 0 : 8;
        }
        lithoView.setVisibility(i);
    }
}
