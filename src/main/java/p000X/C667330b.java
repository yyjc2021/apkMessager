package p000X;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Vibrator;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.resources.p103ui.FbView;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.widget.FbImageView;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* renamed from: X.30b */
/* loaded from: classes2.dex */
public final class C667330b extends C62082rd implements InterfaceC83863v3, InterfaceC55632eC, HRL {
    public static final Map A11;
    public static final Map A12;
    public static final Map A13;
    public static final Map A14;
    public static final String __redex_internal_original_name = "EmojiPongFragment";
    public float A00;
    public float A01;
    public float A03;
    public int A04;
    public Vibrator A05;
    public FbUserSession A06;
    public InterfaceC875145m A07;
    public LithoView A08;
    public LithoView A09;
    public LithoView A0A;
    public LithoView A0B;
    public LithoView A0C;
    public LithoView A0D;
    public LithoView A0E;
    public LithoView A0F;
    public LithoView A0G;
    public LithoView A0H;
    public LithoView A0I;
    public LithoView A0J;
    public ThreadSummary A0K;
    public InterfaceC141096ir A0L;
    public MigColorScheme A0M;
    public MigColorScheme A0N;
    public MigColorScheme A0O;
    public FbFrameLayout A0P;
    public FbFrameLayout A0Q;
    public FbLinearLayout A0R;
    public FbTextView A0S;
    public FbTextView A0T;
    public FbTextView A0U;
    public FbTextView A0V;
    public FbView A0W;
    public FbImageView A0X;
    public FbImageView A0Y;
    public C4H5 A0Z;
    public String A0b;
    public String A0c;
    public String A0d;
    public boolean A0h;
    public AnonymousClass399 A0j;
    public final ValueAnimator A0k;
    public final ValueAnimator A0l;
    public final ValueAnimator A0m;
    public final ValueAnimator A0n;
    public final ValueAnimator A0o;
    public final C0K4 A0x;
    public final C0K4 A0y;
    public final C0K4 A0z;
    public final C0K4 A10;
    public final C273418w A0q = C18N.A0L();
    public final C273418w A0r = C273518x.A00(16710);
    public final C273418w A0u = C273518x.A00(67301);
    public final C273418w A0s = C273518x.A00(16618);
    public final C273418w A0t = C273518x.A00(16658);
    public final C273418w A0p = C273318u.A00(83086);
    public final Random A0w = new Random();
    public String A0e = "";
    public String A0f = "";
    public float A02 = 1.0f;
    public float A0i = -1.0f;
    public List A0g = C17700kr.A00;
    public final List A0v = AnonymousClass001.A0t();
    public Integer A0a = 0;

    static {
        Float fValueOf = Float.valueOf(1.3f);
        A13 = C05A.A0D(C18N.A17("\u1f3c0", fValueOf), C18N.A17("\u1f3b1", fValueOf), C18N.A17("\u1f3d3", Float.valueOf(1.2f)), C18N.A17("\u1f95a", Float.valueOf(0.8f)));
        A12 = C05A.A0D(C18N.A17("\u1f3c0", Float.valueOf(3.0f)), C18N.A17("\u1f3b1", Float.valueOf(5.0f)), C18N.A17("\u1f3d3", Float.valueOf(2.0f)));
        C03R[] c03rArr = new C03R[30];
        boolean zA1X = C18O.A1X(new C03R[]{C18N.A17("\u1f95a", "\u1f423"), C18N.A17("\u1f423", "\u1f425"), C18N.A17("\u1f425", "\u1f413"), C18N.A17("\u1f331", "\u1f33f"), C18N.A17("\u1f33f", "\u1f333"), C18N.A17("\u1f347", "\u1f377"), C18N.A17("\u1f41b", "\u1f98b"), C18N.A17("\u1f34f", "\u1f34e"), C18N.A17("\u1f476", "\u1f9d2"), C18N.A17("\u1f9d2", "\u1f466"), C18N.A17("\u1f466", "\u1f468"), C18N.A17("\u1f319", "\u1f31b"), C18N.A17("\u1f31b", "\u1f31c"), C18N.A17("\u1f31c", "\u1f31d"), C18N.A17("\u1f31d", "\u1f319"), C18N.A17("\u1f327\ufe0f", "\u26c8\ufe0f"), C18N.A17("\u1f315", "\u1f316"), C18N.A17("\u1f316", "\u1f317"), C18N.A17("\u1f317", "\u1f318"), C18N.A17("\u1f318", "\u1f311"), C18N.A17("\u1f311", "\u1f312"), C18N.A17("\u1f312", "\u1f313"), C18N.A17("\u1f313", "\u1f314"), C18N.A17("\u1f314", "\u1f315"), C18N.A17("\u1f954", "\u1f35f"), C18N.A17("\u1f434", "\u1f984"), C18N.A17("\u1f30e", "\u1f30d")}, c03rArr);
        System.arraycopy(new C03R[]{C18N.A17("\u1f30d", "\u1f30f"), C18N.A17("\u1f30f", "\u1f30e"), C18N.A17("\u1f33e", "\u1f956")}, zA1X ? 1 : 0, c03rArr, 27, 3);
        A11 = C05A.A0D(c03rArr);
        C03R[] c03rArr2 = new C03R[112];
        System.arraycopy(new C03R[]{C18N.A17("\u1f3ae", "\u1f47e"), C18N.A17("\u1f579", "\u1f47e"), C18N.A17("\u1f3b1", "\u2728"), C18N.A17("\u1f3c0", "\u1f4a8"), C18N.A17("\u1f3d3", "\u1f3be"), C18N.A17("\u1f95a", "\u1f414"), C18N.A17("\u1f315", "\u1f319"), C18N.A17("\u1f383", "\u1f36c"), C18N.A17("\u26f9\ufe0f", "\u1f3c0"), C18N.A17("\u26f9\u1f3fb", "\u1f3c0"), C18N.A17("\u26f9\u1f3fc", "\u1f3c0"), C18N.A17("\u26f9\u1f3fd", "\u1f3c0"), C18N.A17("\u26f9\u1f3fe", "\u1f3c0"), C18N.A17("\u26f9\u1f3ff", "\u1f3c0"), C18N.A17("\u26f9\ufe0f\u200d\u2640\ufe0f", "\u1f3c0"), C18N.A17("\u26f9\u1f3fb\u200d\u2640\ufe0f", "\u1f3c0"), C18N.A17("\u26f9\u1f3fc\u200d\u2640\ufe0f", "\u1f3c0"), C18N.A17("\u26f9\u1f3fd\u200d\u2640\ufe0f", "\u1f3c0"), C18N.A17("\u26f9\u1f3fe\u200d\u2640\ufe0f", "\u1f3c0"), C18N.A17("\u26f9\u1f3ff\u200d\u2640\ufe0f", "\u1f3c0"), C18N.A17("\u1f605", "\u1f4a7"), C18N.A17("\u1f923", "\u1f4a7"), C18N.A17("\u1f622", "\u1f4a7"), C18N.A17("\u1f602", "\u1f4a7"), C18N.A17("\u1f972", "\u1f4a7"), C18N.A17("\u1f639", "\u1f4a7"), C18N.A17("\u1f62d", "\u1f4a6")}, zA1X ? 1 : 0, c03rArr2, zA1X ? 1 : 0, 27);
        System.arraycopy(new C03R[]{new C03R("\u1f525", "\u1f525"), C18N.A17("\u1f32a\ufe0f", "\u1f343"), C18N.A17("\u1f60d", "\u2764\ufe0f"), C18N.A17("\u1f4a9", "\u1fab0"), C18N.A17("\u1f6f8", "\u1f47d"), C18N.A17("\u1f451", "\u1f48e"), C18N.A17("\u1f984", "\u1f308"), C18N.A17("\u1f916", "\u2699\ufe0f"), C18N.A17("\u1f621", "\u1f4a5"), C18N.A17("\u1f973", "\u1f389"), C18N.A17("\u1f634", "\u1f4a4"), C18N.A17("\u1f911", "\u1f4b8"), C18N.A17("\u1f975", "\u1f525"), C18N.A17("\u1f976", "\u2744\ufe0f"), C18N.A17("\u1f915", "\u1f48a"), C18N.A17("\u1f912", "\u1f321\ufe0f"), C18N.A17("\u1f479", "\u1f525"), C18N.A17("\u1f47a", "\u1f525"), C18N.A17("\u1f927", "\u1f4a8"), C18N.A17("\u1f974", "\u1f300"), C18N.A17("\u1f47d", "\u1f6f8"), C18N.A17("\u1f383", "\u1f36c"), C18N.A17("\u1f607", "\u2728"), C18N.A17("\u1f913", "\u1f4da"), C18N.A17("\u1f60e", "\u1f576\ufe0f"), C18N.A17("\u1f478", "\u1f451"), C18N.A17("\u1f490", "\u1f338")}, zA1X ? 1 : 0, c03rArr2, 27, 27);
        System.arraycopy(new C03R[]{C18N.A17("\u1f468\u200d\u1f680", "\u1f680"), C18N.A17("\u1f469\u200d\u1f680", "\u1f315"), C18N.A17("\u1f468\u200d\u1f692", "\u1f525"), C18N.A17("\u1f469\u200d\u1f692", "\u1f9ef"), C18N.A17("\u1f46e", "\u1f693"), C18N.A17("\u1f9d9", "\u2728"), C18N.A17("\u1f9da", "\u2728"), C18N.A17("\u1f9db", "\u1f987"), C18N.A17("\u1f9dc\u200d\u2640\ufe0f", "\u1f4a7"), C18N.A17("\u1f9dc\u200d\u2642\ufe0f", "\u1f4a7"), C18N.A17("\u1f9b8", "\u26a1"), C18N.A17("\u1f9dd", "\u1f332"), C18N.A17("\u1f9de", "\u1f4a8"), C18N.A17("\u1f9df", "\u1f9e0"), C18N.A17("\u1f31f", "\u2728"), C18N.A17("\u1f3b6", "\u1f3b5"), C18N.A17("\u1f413", "\u1f95a"), C18N.A17("\u1f414", "\u1f95a"), new C03R("\u2744\ufe0f", "\u2744\ufe0f"), C18N.A17("\u1f4a6", "\u1f4a7"), C18N.A17("\u1f697", "\u1f4a8"), C18N.A17("\u1f680", "\u1f525"), C18N.A17("\u1f496", "\u2728"), C18N.A17("\u1f355", "\u1f9c0"), C18N.A17("\u1f694", "\u1f6a8"), C18N.A17("\u1f693", "\u1f6a8"), C18N.A17("\u1f9cb", "\u2022")}, zA1X ? 1 : 0, c03rArr2, 54, 27);
        System.arraycopy(new C03R[]{C18N.A17("\u2620\ufe0f", "\u1f9b4"), C18N.A17("\u1f480", "\u1f9b4"), C18N.A17("\u1f635\u200d\u1f4ab", "\u1f300"), C18N.A17("\u1f978", "\u1f443"), C18N.A17("\u1f929", "\u2b50\ufe0f"), C18N.A17("\u1f9e0", "\u1f4a1"), C18N.A17("\u1f440", "\u1f441"), C18N.A17("\u1f933", "\u1f4f1"), C18N.A17("\u1f491", "\u2764\ufe0f"), C18N.A17("\u1f48f", "\u2764\ufe0f"), C18N.A17("\u1f3a9", "\u1f407"), C18N.A17("\u1f977", "\u2726"), C18N.A17("\u1f469\u1f3fc\u200d\u1f33e", "\u1f955"), C18N.A17("\u1f9d1\u1f3fc\u200d\u1f33e", "\u1f955"), C18N.A17("\u1f468\u1f3fc\u200d\u1f33e", "\u1f955"), C18N.A17("\u1f41d", "\u1f36f"), C18N.A17("\u1f577", "\u1f95a"), C18N.A17("\u1f409", "\u9f99"), C18N.A17("\u1f382", "\u1f370"), C18N.A17("\u1fad6", "\u1f375"), C18N.A17("\u1f37e", "\u1f942"), C18N.A17("\u1f3ae", "\u1f47e"), C18N.A17("\u1f415", "\u1f43e"), C18N.A17("\u1f429", "\u1f43e"), C18N.A17("\u1f9ae", "\u1f43e"), C18N.A17("\u1f415\u200d\u1f9ba", "\u1f43e"), C18N.A17("\u1f43f", "\u1f95c")}, zA1X ? 1 : 0, c03rArr2, 81, 27);
        System.arraycopy(new C03R[]{C18N.A17("\u1faf6", "\u2764\ufe0f"), C18N.A17("\u1f57a\u1f3fc", "\u1faa9"), C18N.A17("\u1faa9", "\u1f3b5"), C18N.A17("\u1f3b0", "\u1f4b8")}, zA1X ? 1 : 0, c03rArr2, MinidumpReader.MODULE_FULL_SIZE, 4);
        A14 = C05A.A0D(c03rArr2);
    }

    public C667330b() {
        Integer num = C0RG.A0C;
        this.A10 = AnonymousClass016.A00(num, new C29102DnB(this, 16));
        this.A0x = AnonymousClass016.A00(num, new C29102DnB(this, 9));
        this.A0z = AnonymousClass016.A00(num, new C29102DnB(this, 13));
        this.A0y = AnonymousClass016.A00(num, new C29102DnB(this, 12));
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        C24750yX.A0C(duration);
        duration.setInterpolator(new LinearInterpolator());
        A02(duration, this, 8);
        duration.addListener(new DBF(this, new C29102DnB(this, 14), 1));
        this.A0m = duration;
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        C24750yX.A0C(duration2);
        duration2.setInterpolator(new AccelerateInterpolator());
        A02(duration2, this, 9);
        this.A0n = duration2;
        ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(1000L);
        C24750yX.A0C(duration3);
        duration3.setInterpolator(new LinearInterpolator());
        A02(duration3, this, 3);
        duration3.addListener(new DBF(this, new C29102DnB(this, 10), 1));
        this.A0k = duration3;
        ValueAnimator duration4 = ValueAnimator.ofFloat(-2.0f, 2.0f).setDuration(400L);
        C24750yX.A0C(duration4);
        duration4.setInterpolator(new CycleInterpolator(4.0f));
        A02(duration4, this, 11);
        duration4.addListener(new DBF(this, new C29102DnB(this, 15), 1));
        this.A0o = duration4;
        ValueAnimator duration5 = ValueAnimator.ofFloat(1.0f, 0.5f).setDuration(200L);
        C24750yX.A0C(duration5);
        duration5.setStartDelay(1200L);
        A02(duration5, this, 4);
        duration5.addListener(new DBF(this, new C29102DnB(this, 11), 1));
        this.A0l = duration5;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A01() throws Resources.NotFoundException {
        String str;
        Resources resourcesA0S;
        int i;
        CharSequence text;
        MigColorScheme migColorScheme;
        LithoView lithoView = this.A0C;
        if (lithoView != null) {
            C2HW c2hwA05 = C2HO.A05(lithoView.A0A);
            FbUserSession fbUserSession = this.A06;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                C2HO c2ho = c2hwA05.A01;
                c2ho.A0K = fbUserSession;
                c2hwA05.A2Q(String.valueOf(this.A04));
                C29T c29t = C29T.A06;
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                MigColorScheme migColorScheme2 = this.A0M;
                str = "colorScheme";
                if (migColorScheme2 != null) {
                    c2ho.A0G = AbstractC49822Hj.A00(c41681s6, c29t, migColorScheme2);
                    c2ho.A03 = 128.0f;
                    c2hwA05.A0U(0.25f);
                    MigColorScheme migColorScheme3 = this.A0M;
                    if (migColorScheme3 != null) {
                        A04(lithoView, c2hwA05, c2ho, migColorScheme3.B7S());
                        if (A0C(this)) {
                            return;
                        }
                        str = "fbUserSession";
                        if (this.A06 != null) {
                            if (C18N.A1X(C1CO.A08(), 36320429595312474L) && this.A04 == C18P.A03(this.A0a) + 1) {
                                LithoView lithoView2 = this.A0B;
                                if (lithoView2 != null) {
                                    C2HW c2hwA052 = C2HO.A05(lithoView2.A0A);
                                    FbUserSession fbUserSession2 = this.A06;
                                    if (fbUserSession2 != null) {
                                        C2HO c2ho2 = c2hwA052.A01;
                                        c2ho2.A0K = fbUserSession2;
                                        int iNextInt = this.A0w.nextInt(4);
                                        if (iNextInt == 0) {
                                            resourcesA0S = C62082rd.A0S(this);
                                            i = 2132022050;
                                        } else if (iNextInt == 1) {
                                            resourcesA0S = C62082rd.A0S(this);
                                            i = 2132022051;
                                        } else if (iNextInt == 2) {
                                            resourcesA0S = C62082rd.A0S(this);
                                            i = 2132022052;
                                        } else if (iNextInt == 3) {
                                            resourcesA0S = C62082rd.A0S(this);
                                            i = 2132022053;
                                        } else if (iNextInt != 4) {
                                            text = "";
                                            c2hwA052.A2Q(text);
                                            C29T c29t2 = C29T.A0C;
                                            C41681s6 c41681s62 = lithoView2.A0A;
                                            C24750yX.A0C(c41681s62);
                                            migColorScheme = this.A0M;
                                            str = "colorScheme";
                                            if (migColorScheme != null) {
                                                c2ho2.A0G = AbstractC49822Hj.A00(c41681s62, c29t2, migColorScheme);
                                                c2ho2.A03 = 22.0f;
                                                MigColorScheme migColorScheme4 = this.A0M;
                                                if (migColorScheme4 != null) {
                                                    int iB7S = migColorScheme4.B7S();
                                                    if (this.A0M != null) {
                                                        A04(lithoView2, c2hwA052, c2ho2, AbstractC43351vP.A06(iB7S, (int) (0.25f * ((r0.B7S() >> 24) & 255))));
                                                    }
                                                }
                                            }
                                        } else {
                                            resourcesA0S = C62082rd.A0S(this);
                                            i = 2132022054;
                                        }
                                        text = resourcesA0S.getText(i);
                                        C24750yX.A0C(text);
                                        c2hwA052.A2Q(text);
                                        C29T c29t22 = C29T.A0C;
                                        C41681s6 c41681s622 = lithoView2.A0A;
                                        C24750yX.A0C(c41681s622);
                                        migColorScheme = this.A0M;
                                        str = "colorScheme";
                                        if (migColorScheme != null) {
                                        }
                                    }
                                }
                                A03(this.A0B);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        } else if (A0C(this)) {
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static void A02(ValueAnimator valueAnimator, Object obj, int i) {
        valueAnimator.addUpdateListener(new DBJ(new C22808As2(obj, i), obj, 0));
    }

    public static final void A03(View view) {
        if (view != null) {
            view.setAlpha(0.0f);
            view.setScaleX(0.5f);
            view.setScaleY(0.5f);
            view.setVisibility(0);
            view.animate().setDuration(300L).setInterpolator(new OvershootInterpolator()).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
        }
    }

    public static void A04(LithoView lithoView, C2HW c2hw, C2HO c2ho, int i) {
        c2hw.A2P(i);
        c2ho.A0H = Layout.Alignment.ALIGN_CENTER;
        lithoView.A10(c2hw.A2N());
    }

    public static final void A05(U9Q u9q, C667330b c667330b) {
        LithoView lithoView = c667330b.A0F;
        if (lithoView != null) {
            C2HE c2heA05 = C2H9.A05(lithoView.A0A, 0);
            String string = c667330b.getString(2132022057, StringFormatUtil.formatStrLocaleSafe("%03d", Integer.valueOf(C273418w.A0B(c667330b.A0q).Atr(C1DM.A5m, 0))));
            C24750yX.A0C(string);
            c2heA05.A2q(string);
            c2heA05.A2Y();
            c2heA05.A2n(u9q);
            MigColorScheme migColorScheme = c667330b.A0M;
            if (migColorScheme == null) {
                C24750yX.A0O("colorScheme");
                throw C0RU.createAndThrow();
            }
            c2heA05.A2p(migColorScheme);
            lithoView.A10(c2heA05.A2N());
        }
    }

    public static final void A06(C667330b c667330b) {
        C3L1 c3l1 = (C3L1) C273418w.A0D(c667330b.A0p);
        FbUserSession fbUserSession = c667330b.A06;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C3L1.A00(EnumC26010CNk.PLAY_AGAIN, c3l1.A00, CNZ.CLICK, fbUserSession, c3l1.A01, c3l1.A02);
        A09(c667330b);
    }

    public static final void A07(final C667330b c667330b) throws Resources.NotFoundException {
        View view;
        FbLinearLayout fbLinearLayout;
        FbTextView fbTextView;
        FbView fbView;
        FbTextView fbTextView2;
        FbTextView fbTextView3;
        FbTextView fbTextView4;
        if (c667330b.getContext() == null || (view = c667330b.mView) == null || (fbLinearLayout = c667330b.A0R) == null || (fbTextView = c667330b.A0S) == null || (fbView = c667330b.A0W) == null) {
            return;
        }
        float f = c667330b.A00;
        float f2 = c667330b.A02;
        Map map = A13;
        c667330b.A00 = f + (f2 * ((int) ((20.0f * (C18N.A0m(c667330b.A0e, map) != null ? r0.floatValue() : 1.0f)) + c667330b.A04)));
        c667330b.A01 = c667330b.A01 + (c667330b.A0i * ((int) ((20.0f * (C18N.A0m(c667330b.A0e, map) != null ? r0.floatValue() : 1.0f)) + c667330b.A04)));
        float width = c667330b.A00 - (fbTextView.getWidth() / 2);
        float width2 = c667330b.A00 + (fbTextView.getWidth() / 2);
        if (width < 0.0f || width2 > view.getWidth()) {
            c667330b.A02 *= -1.0f;
            c667330b.A00 = width < 0.0f ? fbTextView.getWidth() / 2 : view.getWidth() - (fbTextView.getWidth() / 2);
        }
        if (c667330b.A01 - (fbTextView.getHeight() / 2) < 0.0f) {
            c667330b.A0i *= -1.0f;
        }
        float y = (fbLinearLayout.getY() + fbLinearLayout.getHeight()) - fbView.getHeight();
        float f3 = c667330b.A01;
        if (f3 > y) {
            if (c667330b.getContext() != null) {
                FbTextView fbTextView5 = c667330b.A0S;
                if (fbTextView5 != null) {
                    fbTextView5.setVisibility(8);
                }
                if (A0C(c667330b)) {
                    if (c667330b.A06 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    if (C18N.A1X(C1CO.A08(), 36320429595312474L) && c667330b.A04 <= C18P.A03(c667330b.A0a)) {
                        C0ID.A00(c667330b.A0o);
                    }
                }
                if (c667330b.getContext() != null && (fbTextView3 = c667330b.A0T) != null && (fbTextView4 = c667330b.A0S) != null) {
                    c667330b.A03 = fbTextView4.getRotation();
                    fbTextView3.setX(fbTextView4.getX());
                    fbTextView3.setY(fbTextView4.getY());
                    fbTextView3.setAlpha(1.0f);
                    fbTextView3.setRotation(c667330b.A03);
                    fbTextView3.setVisibility(0);
                    C0ID.A00(c667330b.A0k);
                }
                Vibrator vibrator = c667330b.A05;
                if (vibrator != null) {
                    AbstractC185038n3.A00(vibrator, -1, 100L);
                    return;
                }
                return;
            }
            return;
        }
        if (f3 + fbTextView.getHeight() >= y) {
            RectF rectF = new RectF(fbLinearLayout.getX(), y, fbLinearLayout.getX() + fbLinearLayout.getWidth(), fbLinearLayout.getY() + fbLinearLayout.getHeight());
            RectF rectF2 = new RectF(c667330b.A00 - (fbTextView.getWidth() / 2), c667330b.A01 - (fbTextView.getHeight() / 2), c667330b.A00 + (fbTextView.getWidth() / 2), c667330b.A01 + (fbTextView.getHeight() / 2));
            if (c667330b.A0i > 0.0f && RectF.intersects(rectF, rectF2)) {
                c667330b.A0i *= -1.0f;
                c667330b.A04++;
                c667330b.A01();
                Vibrator vibrator2 = c667330b.A05;
                if (vibrator2 != null) {
                    AbstractC185038n3.A00(vibrator2, -1, 30L);
                }
                int i = c667330b.A04;
                if (i > 0 && i % 5 == 0) {
                    List list = c667330b.A0g;
                    A0A(c667330b, AnonymousClass001.A01(list.get((i / 5) % list.size())));
                }
                FbTextView fbTextView6 = c667330b.A0V;
                if (fbTextView6 != null) {
                    CharSequence text = fbTextView6.getText();
                    C24750yX.A0C(text);
                    if (!AbstractC18130li.A0Q(text)) {
                        fbTextView6.setX(c667330b.A00 - (fbTextView6.getWidth() / 2));
                        fbTextView6.setY(c667330b.A01 - (fbTextView6.getHeight() / 2));
                        fbTextView6.setAlpha(1.0f);
                        fbTextView6.setVisibility(0);
                        C0ID.A00(c667330b.A0m);
                        C0ID.A00(c667330b.A0n);
                    }
                }
                String strA0c = AnonymousClass001.A0c(c667330b.A0e, A11);
                if (strA0c != null && c667330b.A0w.nextFloat() < 0.1f) {
                    c667330b.A0e = strA0c;
                    FbTextView fbTextView7 = c667330b.A0S;
                    if (fbTextView7 != null) {
                        fbTextView7.setText(strA0c);
                    }
                    FbTextView fbTextView8 = c667330b.A0T;
                    if (fbTextView8 != null) {
                        fbTextView8.setText(c667330b.A0e);
                    }
                    String strA0c2 = AnonymousClass001.A0c(c667330b.A0e, A14);
                    if (strA0c2 != null && (fbTextView2 = c667330b.A0V) != null) {
                        fbTextView2.setText(strA0c2);
                    }
                }
                if (C24750yX.areEqual(c667330b.A0e, "\u1f47b")) {
                    if (c667330b.A0w.nextBoolean()) {
                        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(500L);
                        C24750yX.A0C(duration);
                        duration.addUpdateListener(new DBJ(new C22808As2(c667330b, 5), c667330b, 0));
                        C0ID.A00(duration);
                        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
                        C24750yX.A0C(duration2);
                        duration2.setStartDelay(r7.nextInt(2000) + 500);
                        A02(duration2, c667330b, 6);
                        C0ID.A00(duration2);
                    }
                }
                if (C24750yX.areEqual(c667330b.A0e, "\u1f4a1")) {
                    List list2 = c667330b.A0g;
                    int iA01 = AnonymousClass001.A01(list2.get((c667330b.A04 / 5) % list2.size()));
                    ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                    Integer numValueOf = Integer.valueOf(iA01);
                    ValueAnimator duration3 = ValueAnimator.ofObject(argbEvaluator, numValueOf, Integer.valueOf(C18P.A0A(c667330b.A10)), numValueOf).setDuration(200L);
                    C24750yX.A0C(duration3);
                    duration3.addUpdateListener(new DBJ(new C22808As2(c667330b, 7), c667330b, 0));
                    C0ID.A00(duration3);
                }
            }
        }
        FbTextView fbTextView9 = c667330b.A0S;
        if (fbTextView9 != null) {
            fbTextView9.setX(c667330b.A00 - (fbTextView9.getWidth() / 2));
            fbTextView9.setY(c667330b.A01 - (fbTextView9.getHeight() / 2));
            fbTextView9.setRotation(fbTextView9.getRotation() + ((int) ((5.0f * (C18N.A0m(c667330b.A0e, A12) != null ? r0.floatValue() : 1.0f)) + (c667330b.A04 * 0.5f))));
        }
        view.postDelayed(new Runnable() { // from class: X.3WR
            public static final String __redex_internal_original_name = "EmojiPongFragment$playNextFrame$1";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                C667330b.A07(this.A00);
            }
        }, 16L);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C667330b c667330b) {
        boolean z;
        int iA0A;
        int iA0A2;
        Window window;
        Window window2;
        FbLinearLayout fbLinearLayout = c667330b.A0R;
        if (fbLinearLayout != null) {
            z = fbLinearLayout.getVisibility() == 8;
        }
        boolean z2 = !z;
        if (z) {
            iA0A = C18P.A0A(c667330b.A0y);
            iA0A2 = C18P.A0A(c667330b.A0z);
        } else {
            iA0A = AnonymousClass001.A01(c667330b.A0g.get(0));
            iA0A2 = AnonymousClass001.A01(c667330b.A0g.get(0));
        }
        FragmentActivity activity = c667330b.getActivity();
        if (activity != null && (window2 = activity.getWindow()) != null) {
            C11670Vf c11670Vf = new C11670Vf(window2.getDecorView(), window2);
            c11670Vf.A02(z2);
            c11670Vf.A01(z2);
        }
        FragmentActivity activity2 = c667330b.getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        C43411vV.A02(window, iA0A);
        AbstractC43401vU.A03(window, iA0A2);
    }

    public static final void A09(final C667330b c667330b) throws Resources.NotFoundException {
        View view;
        LithoView lithoView;
        String str;
        Drawable drawable;
        if (c667330b.getContext() == null || (view = c667330b.mView) == null) {
            return;
        }
        c667330b.A0g = AbstractC16950jO.A1N(c667330b.A0g);
        c667330b.A04 = 0;
        c667330b.A01();
        LithoView lithoView2 = c667330b.A0C;
        if (lithoView2 != null) {
            lithoView2.setVisibility(0);
        }
        Random random = c667330b.A0w;
        c667330b.A02 = (((random.nextFloat() * 0.5f) + 1.0f) - 0.25f) * (random.nextBoolean() ? 1.0f : -1.0f);
        c667330b.A0i = ((random.nextFloat() * 0.5f) - 1.0f) - 0.25f;
        c667330b.A00 = ((view.getWidth() / 2.0f) + random.nextInt(10)) - 5.0f;
        c667330b.A01 = ((view.getHeight() / 2.0f) + random.nextInt(10)) - 5.0f;
        FbTextView fbTextView = c667330b.A0S;
        if (fbTextView != null) {
            fbTextView.setVisibility(0);
        }
        FbLinearLayout fbLinearLayout = c667330b.A0R;
        if (fbLinearLayout != null) {
            fbLinearLayout.setVisibility(0);
        }
        FbImageView fbImageView = c667330b.A0Y;
        if (fbImageView != null) {
            fbImageView.setVisibility(8);
        }
        LithoView lithoView3 = c667330b.A0I;
        if (lithoView3 != null) {
            lithoView3.setVisibility(8);
        }
        LithoView lithoView4 = c667330b.A08;
        if (lithoView4 != null) {
            lithoView4.setVisibility(8);
        }
        LithoView lithoView5 = c667330b.A0G;
        if (lithoView5 != null) {
            lithoView5.setVisibility(4);
        }
        LithoView lithoView6 = c667330b.A0J;
        if (lithoView6 != null) {
            lithoView6.setVisibility(8);
        }
        LithoView lithoView7 = c667330b.A0D;
        if (lithoView7 != null) {
            lithoView7.setVisibility(8);
        }
        LithoView lithoView8 = c667330b.A0H;
        if (lithoView8 != null) {
            lithoView8.setVisibility(8);
        }
        LithoView lithoView9 = c667330b.A0J;
        if (lithoView9 != null) {
            lithoView9.setVisibility(8);
        }
        LithoView lithoView10 = c667330b.A0A;
        if (lithoView10 != null) {
            lithoView10.setVisibility(8);
        }
        LithoView lithoView11 = c667330b.A0J;
        if (lithoView11 != null) {
            lithoView11.A10(null);
        }
        A0A(c667330b, AnonymousClass001.A01(c667330b.A0g.get(0)));
        FbImageView fbImageView2 = c667330b.A0X;
        if (fbImageView2 != null && (drawable = fbImageView2.getDrawable()) != null) {
            drawable.setTint(C18P.A0A(c667330b.A0x));
        }
        A05(C29V.A09, c667330b);
        if (A0C(c667330b) && (lithoView = c667330b.A0B) != null) {
            C2HW c2hwA05 = C2HO.A05(lithoView.A0A);
            FbUserSession fbUserSession = c667330b.A06;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                C2HO c2ho = c2hwA05.A01;
                c2ho.A0K = fbUserSession;
                c2hwA05.A2Q(C18O.A0f(lithoView.getContext(), c667330b.A0a, 2132022069));
                C29T c29t = C29T.A0C;
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                MigColorScheme migColorScheme = c667330b.A0M;
                str = "colorScheme";
                if (migColorScheme != null) {
                    c2ho.A0G = AbstractC49822Hj.A00(c41681s6, c29t, migColorScheme);
                    c2ho.A03 = 22.0f;
                    MigColorScheme migColorScheme2 = c667330b.A0M;
                    if (migColorScheme2 != null) {
                        int iB7S = migColorScheme2.B7S();
                        if (c667330b.A0M != null) {
                            A04(lithoView, c2hwA05, c2ho, AbstractC43351vP.A06(iB7S, (int) (0.25f * ((r0.B7S() >> 24) & 255))));
                            lithoView.setAlpha(1.0f);
                            lithoView.setVisibility(0);
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        String str2 = c667330b.A0f;
        c667330b.A0e = str2;
        FbTextView fbTextView2 = c667330b.A0S;
        if (fbTextView2 != null) {
            fbTextView2.setText(str2);
        }
        A08(c667330b);
        if (c667330b.mView != null) {
            ValueAnimator duration = ValueAnimator.ofFloat(r3.getWidth() / 4.0f, r3.getWidth() / 2.0f).setDuration(500L);
            C24750yX.A0C(duration);
            duration.setInterpolator(new OvershootInterpolator());
            duration.addUpdateListener(new DBJ(new C22808As2(c667330b, 10), c667330b, 0));
            C0ID.A00(duration);
        }
        Vibrator vibrator = c667330b.A05;
        if (vibrator != null) {
            AbstractC185038n3.A00(vibrator, -1, 100L);
        }
        view.postDelayed(new Runnable() { // from class: X.3WS
            public static final String __redex_internal_original_name = "EmojiPongFragment$startGame$2";

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                C667330b.A07(this.A00);
            }
        }, 16L);
    }

    public static final void A0A(C667330b c667330b, int i) {
        Window window;
        View view = c667330b.mView;
        if (view != null) {
            view.setBackground(new ColorDrawable(i));
        }
        FragmentActivity activity = c667330b.getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        C43411vV.A02(window, i);
        AbstractC43401vU.A03(window, i);
    }

    private final boolean A0B() {
        if (this.A06 != null) {
            if (C18N.A1X(C273418w.A09(C169447vx.A02), 36317474656170564L)) {
                return false;
            }
            if (this.A0h) {
                if (this.A06 != null) {
                    if (!C18N.A1X(C1CO.A08(), 36320429594853715L)) {
                    }
                }
            }
            if (this.A0h) {
                return false;
            }
            if (this.A06 != null) {
                return C18N.A1X(C1CO.A08(), 36320429594919252L);
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    public static final boolean A0C(C667330b c667330b) {
        String str = c667330b.A0c;
        return (str == null || str.length() == 0 || AnonymousClass399.EMOJI_GRID != c667330b.A0j) ? false : true;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String string;
        AnonymousClass399 anonymousClass399ValueOf;
        String string2;
        String string3;
        this.A06 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        String str = "\u1f3c0";
        if (bundle2 != null && (string3 = bundle2.getString("emoji", "\u1f3c0")) != null) {
            str = string3;
        }
        this.A0e = str;
        this.A0f = str;
        Bundle bundle3 = this.mArguments;
        this.A0c = bundle3 != null ? bundle3.getString("challenger_name", null) : null;
        Bundle bundle4 = this.mArguments;
        this.A0a = bundle4 != null ? Integer.valueOf(bundle4.getInt("challenger_score", 0)) : null;
        Bundle bundle5 = this.mArguments;
        this.A0d = bundle5 != null ? bundle5.getString("chat_name", null) : null;
        Bundle bundle6 = this.mArguments;
        String str2 = "";
        if (bundle6 == null || (string = bundle6.getString("message_id", "")) == null) {
            string = "";
        }
        if (string.length() > 0 && !A0C(this)) {
            C48c c48cA0A = C273418w.A0A(this.A0q);
            c48cA0A.CkF(C1DM.A5n, string);
            c48cA0A.commit();
        }
        Bundle bundle7 = this.mArguments;
        if (bundle7 != null && (string2 = bundle7.getString("entrypoint", "")) != null) {
            str2 = string2;
        }
        try {
            anonymousClass399ValueOf = AnonymousClass399.valueOf(str2);
        } catch (IllegalArgumentException unused) {
            anonymousClass399ValueOf = null;
        }
        this.A0j = anonymousClass399ValueOf;
        C0M4 c0m4 = this.A0p.A00;
        C3L1 c3l1 = (C3L1) c0m4.get();
        AnonymousClass399 anonymousClass399 = this.A0j;
        String strA0e = C18O.A0e();
        c3l1.A00 = anonymousClass399;
        c3l1.A01 = string;
        c3l1.A02 = strA0e;
        C3L1 c3l12 = (C3L1) c0m4.get();
        FbUserSession fbUserSession = this.A06;
        if (fbUserSession != null) {
            C3L1.A00(null, c3l12.A00, CNZ.GAME_START, fbUserSession, c3l12.A01, c3l12.A02);
            C1SJ c1sj = (C1SJ) C273418w.A0D(this.A0s);
            FbUserSession fbUserSession2 = this.A06;
            if (fbUserSession2 != null) {
                c1sj.A09(null, this, fbUserSession2);
                final C35221fa c35221fa = (C35221fa) C273418w.A0D(this.A0t);
                if (((C1CI) c35221fa.A01.get()).A0A()) {
                    Iterator it = c35221fa.A03.iterator();
                    if (it.hasNext()) {
                        throw C18P.A0e(it);
                    }
                    C35221fa.A00(c35221fa, XplatRemoteAsset.UNKNOWN).A02(this);
                } else {
                    ((Handler) c35221fa.A02.get()).post(new Runnable() { // from class: X.3XQ
                        public static final String __redex_internal_original_name = "NavigationLoggerV2Api$$ExternalSyntheticLambda5";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C35221fa c35221fa2 = c35221fa;
                            Fragment fragment = this;
                            Iterator it2 = c35221fa2.A03.iterator();
                            if (it2.hasNext()) {
                                throw C18P.A0e(it2);
                            }
                            C35221fa.A00(c35221fa2, XplatRemoteAsset.UNKNOWN).A02(fragment);
                        }
                    });
                }
                Bundle bundle8 = this.mArguments;
                this.A0h = bundle8 != null ? bundle8.getBoolean("is_open_thread") : false;
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return AnonymousClass399.EMOJI_GRID == this.A0j ? "emoji_pong_grid_messenger" : "emoji_pong_messenger";
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(559501789);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0235, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(1183655456, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Window window;
        int iA02 = C0DX.A02(427911079);
        super.onDestroyView();
        MigColorScheme migColorScheme = this.A0O;
        if (migColorScheme == null) {
            C24750yX.A0O("colorSchemeSelected");
            throw C0RU.createAndThrow();
        }
        boolean z = migColorScheme instanceof LightColorScheme;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C11670Vf c11670Vf = new C11670Vf(window.getDecorView(), window);
            c11670Vf.A02(z);
            c11670Vf.A01(z);
        }
        this.A0W = null;
        this.A09 = null;
        this.A0R = null;
        this.A0S = null;
        this.A0V = null;
        this.A0C = null;
        this.A0F = null;
        this.A0T = null;
        FbFrameLayout fbFrameLayout = this.A0Q;
        if (fbFrameLayout != null) {
            fbFrameLayout.removeAllViews();
        }
        this.A0Q = null;
        FbFrameLayout fbFrameLayout2 = this.A0P;
        if (fbFrameLayout2 != null) {
            fbFrameLayout2.removeAllViews();
        }
        this.A0P = null;
        this.A0U = null;
        this.A0X = null;
        this.A0Y = null;
        this.A0I = null;
        this.A08 = null;
        this.A0G = null;
        this.A0J = null;
        this.A0E = null;
        this.A0D = null;
        this.A0H = null;
        this.A0Z = null;
        this.A0B = null;
        this.A0A = null;
        C0DX.A08(1383584226, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1168084827);
        super.onResume();
        A08(this);
        C0DX.A08(684792524, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:317:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0536  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        FbTextView fbTextView;
        FbTextView fbTextView2;
        FbTextView fbTextView3;
        FbImageView fbImageView;
        Drawable drawable;
        FbImageView fbImageView2;
        LithoView lithoView;
        LithoView lithoView2;
        View view2;
        Context context;
        FbTextView fbTextView4;
        List list;
        String str;
        String str2;
        int i = 0;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context context2 = view.getContext();
        C24750yX.A0C(context2);
        this.A0M = (MigColorScheme) C273418w.A0D(C273318u.A01(context2, 66205));
        this.A0N = (MigColorScheme) C273418w.A0D(C273318u.A01(context2, 66204));
        this.A0O = (MigColorScheme) C273418w.A0D(C273318u.A01(context2, 66203));
        this.A0g = AbstractC16250gj.A1H(Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180110)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180111)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180112)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180113)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180112)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180114)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180115)), Integer.valueOf(context2.getColor(C01872._name_removed__res_0x7f180116)));
        View view3 = this.mView;
        FbLinearLayout fbLinearLayout = view3 != null ? (FbLinearLayout) view3.findViewById(R.id._name_removed__res_0x7f0b1064) : null;
        this.A0R = fbLinearLayout;
        this.A09 = fbLinearLayout != null ? (LithoView) fbLinearLayout.findViewById(R.id._name_removed__res_0x7f0b1065) : null;
        FbLinearLayout fbLinearLayout2 = this.A0R;
        this.A0W = fbLinearLayout2 != null ? (FbView) fbLinearLayout2.findViewById(R.id._name_removed__res_0x7f0b1066) : null;
        String str3 = "fbUserSession";
        if (this.A06 == null) {
            C24750yX.A0O(str3);
        } else {
            if (!C18N.A1X(C1CO.A03(), 72343896558151932L)) {
                LithoView lithoView3 = this.A09;
                if (lithoView3 != null) {
                    lithoView3.setVisibility(8);
                }
            } else if (getContext() != null) {
                String str4 = this.A0b;
                if (str4 == null || str4.length() == 0) {
                    FbUserSession fbUserSession = this.A06;
                    if (fbUserSession != null) {
                        AbstractC68843Dh.A00(fbUserSession, new E3Z(this, 42), new E3Z(this, 43));
                    }
                    C24750yX.A0O(str3);
                } else {
                    LithoView lithoView4 = this.A09;
                    if (lithoView4 != null) {
                        lithoView4.setVisibility(0);
                    }
                    LithoView lithoView5 = this.A09;
                    if (lithoView5 != null) {
                        String str5 = this.A0b;
                        C24877Bms c24877Bms = new C24877Bms();
                        c24877Bms.A00 = str5;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView5.A10(c24877Bms);
                    }
                }
            }
            FbView fbView = this.A0W;
            if (fbView != null) {
                fbView.setBackgroundResource(C01903.emoji_pong_paddle_background);
            }
            View view4 = this.mView;
            if (view4 == null || (fbTextView = (FbTextView) view4.findViewById(R.id._name_removed__res_0x7f0b01f1)) == null) {
                fbTextView = null;
            } else {
                fbTextView.setText(this.A0e);
            }
            this.A0S = fbTextView;
            View view5 = this.mView;
            if (view5 == null || (fbTextView2 = (FbTextView) view5.findViewById(R.id._name_removed__res_0x7f0b1241)) == null) {
                fbTextView2 = null;
            } else {
                String strA0c = AnonymousClass001.A0c(this.A0e, A14);
                if (strA0c != null) {
                    fbTextView2.setText(strA0c);
                }
            }
            this.A0V = fbTextView2;
            View view6 = this.mView;
            this.A0C = view6 != null ? (LithoView) view6.findViewById(R.id._name_removed__res_0x7f0b0616) : null;
            View view7 = this.mView;
            this.A0F = view7 != null ? (LithoView) view7.findViewById(R.id._name_removed__res_0x7f0b09df) : null;
            View view8 = this.mView;
            if (view8 == null || (fbTextView3 = (FbTextView) view8.findViewById(R.id._name_removed__res_0x7f0b07ea)) == null) {
                fbTextView3 = null;
            } else {
                fbTextView3.setText(this.A0e);
            }
            this.A0T = fbTextView3;
            View view9 = this.mView;
            this.A0Q = view9 != null ? (FbFrameLayout) view9.findViewById(R.id._name_removed__res_0x7f0b079e) : null;
            View view10 = this.mView;
            if (view10 == null || (fbImageView = (FbImageView) view10.findViewById(R.id._name_removed__res_0x7f0b06df)) == null) {
                fbImageView = null;
            } else {
                fbImageView.setImageResource(((C45761zk) C273418w.A0D(this.A0r)).A00());
                fbImageView.setOnClickListener(new DFH(this, 14));
            }
            this.A0X = fbImageView;
            FbImageView fbImageView3 = null;
            fbImageView3 = null;
            if (A0B()) {
                View view11 = this.mView;
                if (view11 != null && (fbImageView2 = (FbImageView) view11.findViewById(R.id._name_removed__res_0x7f0b130b)) != null) {
                    fbImageView2.setImageResource(((C45761zk) C273418w.A0D(this.A0r)).A04(EnumC34131dQ.A6I));
                    fbImageView2.setOnClickListener(new DFH(this, 15));
                    fbImageView3 = fbImageView2;
                }
                this.A0Y = fbImageView3;
                if (fbImageView3 != null && (drawable = fbImageView3.getDrawable()) != null) {
                    drawable.setTint(C18P.A0A(this.A10));
                }
                if (!A0B()) {
                    View view12 = this.mView;
                    LithoView lithoView6 = view12 != null ? (LithoView) view12.findViewById(R.id._name_removed__res_0x7f0b00fd) : null;
                    this.A08 = lithoView6;
                    if (lithoView6 == null) {
                        View view13 = this.mView;
                        lithoView = view13 != null ? (LithoView) view13.findViewById(R.id._name_removed__res_0x7f0b0928) : null;
                        this.A0E = lithoView;
                        if (lithoView == null) {
                            C41681s6 c41681s6 = lithoView.A0A;
                            C2HW c2hwA05 = C2HO.A05(c41681s6);
                            FbUserSession fbUserSession2 = this.A06;
                            if (fbUserSession2 == null) {
                                str2 = "fbUserSession";
                            } else {
                                C2HO c2ho = c2hwA05.A01;
                                c2ho.A0K = fbUserSession2;
                                c2hwA05.A2Q(lithoView.getResources().getText(2132022056));
                                C29T c29t = C29T.A06;
                                C24750yX.A0C(c41681s6);
                                MigColorScheme migColorScheme = this.A0M;
                                str2 = "colorScheme";
                                if (migColorScheme != null) {
                                    c2ho.A0G = AbstractC49822Hj.A00(c41681s6, c29t, migColorScheme);
                                    c2ho.A03 = 56.0f;
                                    MigColorScheme migColorScheme2 = this.A0M;
                                    if (migColorScheme2 != null) {
                                        A04(lithoView, c2hwA05, c2ho, migColorScheme2.B7S());
                                        View view14 = this.mView;
                                        this.A0D = view14 == null ? (LithoView) view14.findViewById(R.id._name_removed__res_0x7f0b0887) : null;
                                        View view15 = this.mView;
                                        lithoView2 = view15 == null ? (LithoView) view15.findViewById(R.id._name_removed__res_0x7f0b0f62) : null;
                                        this.A0H = lithoView2;
                                        if (lithoView2 == null) {
                                            C41681s6 c41681s62 = lithoView2.A0A;
                                            C24750yX.A0C(c41681s62);
                                            CharSequence text = lithoView2.getResources().getText(2132022061);
                                            C24750yX.A0C(text);
                                            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
                                            c2heA05.A2q(text);
                                            c2heA05.A2o(C29T.A05);
                                            c2heA05.A2T();
                                            MigColorScheme migColorScheme3 = this.A0M;
                                            if (migColorScheme3 != null) {
                                                c2heA05.A2p(migColorScheme3);
                                                lithoView2.A10(c2heA05.A2N());
                                                view2 = this.mView;
                                                if (view2 != null) {
                                                    view2.setOnTouchListener(new DFY(this, 4));
                                                }
                                                context = getContext();
                                                if (context != null) {
                                                    int i2 = 0;
                                                    do {
                                                        FbTextView fbTextView5 = new FbTextView(context);
                                                        FbFrameLayout fbFrameLayout = this.A0Q;
                                                        if (fbFrameLayout != null) {
                                                            fbFrameLayout.addView(fbTextView5);
                                                        }
                                                        fbTextView5.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                                                        if (i2 == 0) {
                                                            String strA0c2 = AnonymousClass001.A0c(this.A0e, A14);
                                                            if (strA0c2 == null) {
                                                                strA0c2 = this.A0e;
                                                            }
                                                            fbTextView5.setText(strA0c2);
                                                            fbTextView5.setTextColor(C18P.A0A(this.A0x));
                                                            fbTextView5.setAlpha(0.5f);
                                                            Random random = this.A0w;
                                                            fbTextView5.setTextSize(random.nextInt(40) + 20.0f);
                                                            fbTextView5.setRotation(random.nextInt(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH));
                                                            C0M4 c0m4 = this.A0u.A00;
                                                            fbTextView5.setX(random.nextInt(((HTD) c0m4.get()).A07()));
                                                            fbTextView5.setY(random.nextInt(((HTD) c0m4.get()).A05()));
                                                            i2++;
                                                        }
                                                    } while (i2 < 25);
                                                }
                                                View view16 = this.mView;
                                                this.A0G = view16 == null ? (LithoView) view16.findViewById(R.id._name_removed__res_0x7f0b09f5) : null;
                                                if (this.A06 != null) {
                                                    if (C18N.A1X(C1CO.A08(), 36320429594984789L) || C18N.A1X(C1CO.A08(), 36320429595050326L)) {
                                                        View view17 = this.mView;
                                                        this.A0J = view17 != null ? (LithoView) view17.findViewById(R.id._name_removed__res_0x7f0b1443) : null;
                                                    }
                                                    if (A0C(this)) {
                                                        View view18 = this.mView;
                                                        LithoView lithoView7 = view18 != null ? (LithoView) view18.findViewById(R.id._name_removed__res_0x7f0b042b) : null;
                                                        this.A0B = lithoView7;
                                                        if (lithoView7 != null) {
                                                            C41681s6 c41681s63 = lithoView7.A0A;
                                                            C2HW c2hwA052 = C2HO.A05(c41681s63);
                                                            FbUserSession fbUserSession3 = this.A06;
                                                            if (fbUserSession3 == null) {
                                                                str = "fbUserSession";
                                                            } else {
                                                                C2HO c2ho2 = c2hwA052.A01;
                                                                c2ho2.A0K = fbUserSession3;
                                                                c2hwA052.A2Q(C18O.A0f(lithoView7.getContext(), this.A0a, 2132022069));
                                                                C29T c29t2 = C29T.A0C;
                                                                C24750yX.A0C(c41681s63);
                                                                MigColorScheme migColorScheme4 = this.A0M;
                                                                str = "colorScheme";
                                                                if (migColorScheme4 != null) {
                                                                    c2ho2.A0G = AbstractC49822Hj.A00(c41681s63, c29t2, migColorScheme4);
                                                                    c2ho2.A03 = 22.0f;
                                                                    c2hwA052.A0U(0.25f);
                                                                    MigColorScheme migColorScheme5 = this.A0M;
                                                                    if (migColorScheme5 != null) {
                                                                        A04(lithoView7, c2hwA052, c2ho2, migColorScheme5.B7S());
                                                                        lithoView7.setVisibility(8);
                                                                        lithoView7.setTranslationY(-48.0f);
                                                                    }
                                                                }
                                                            }
                                                            C24750yX.A0O(str);
                                                        }
                                                        View view19 = this.mView;
                                                        LithoView lithoView8 = view19 != null ? (LithoView) view19.findViewById(R.id._name_removed__res_0x7f0b042a) : null;
                                                        this.A0A = lithoView8;
                                                        if (lithoView8 != null) {
                                                            C41681s6 c41681s64 = lithoView8.A0A;
                                                            C24750yX.A0C(c41681s64);
                                                            String strA0f = C18O.A0f(lithoView8.getContext(), this.A0c, 2132022049);
                                                            C24750yX.A0C(strA0f);
                                                            C2HE c2heA052 = C2H9.A05(c41681s64, 0);
                                                            c2heA052.A2q(strA0f);
                                                            c2heA052.A2o(C29T.A05);
                                                            c2heA052.A2T();
                                                            MigColorScheme migColorScheme6 = this.A0M;
                                                            if (migColorScheme6 != null) {
                                                                c2heA052.A2p(migColorScheme6);
                                                                lithoView8.A10(c2heA052.A2N());
                                                                lithoView8.setVisibility(8);
                                                            }
                                                        }
                                                    }
                                                    if (A0C(this)) {
                                                        if (this.A06 != null) {
                                                            if (C18N.A1X(C1CO.A08(), 36320429595509084L)) {
                                                                View view20 = this.mView;
                                                                if (view20 == null || (fbTextView4 = (FbTextView) view20.findViewById(R.id._name_removed__res_0x7f0b088f)) == null) {
                                                                    fbTextView4 = null;
                                                                } else {
                                                                    fbTextView4.setText(this.A0e);
                                                                }
                                                                this.A0U = fbTextView4;
                                                                View view21 = this.mView;
                                                                this.A0P = view21 != null ? (FbFrameLayout) view21.findViewById(R.id._name_removed__res_0x7f0b0791) : null;
                                                                Context context3 = getContext();
                                                                if (context3 != null) {
                                                                    int i3 = 0;
                                                                    do {
                                                                        list = this.A0v;
                                                                        list.add(Float.valueOf(7.2f * i));
                                                                        i++;
                                                                    } while (i < 50);
                                                                    Collections.shuffle(list);
                                                                    do {
                                                                        FbTextView fbTextView6 = new FbTextView(context3);
                                                                        FbFrameLayout fbFrameLayout2 = this.A0P;
                                                                        if (fbFrameLayout2 != null) {
                                                                            fbFrameLayout2.addView(fbTextView6);
                                                                        }
                                                                        fbTextView6.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                                                                        if (i3 % 2 == 0) {
                                                                            String strA0c3 = AnonymousClass001.A0c(this.A0e, A14);
                                                                            if (strA0c3 == null) {
                                                                                strA0c3 = this.A0e;
                                                                            }
                                                                            fbTextView6.setText(strA0c3);
                                                                            fbTextView6.setTextColor(C18P.A0A(this.A0x));
                                                                            fbTextView6.setAlpha(0.5f);
                                                                            Random random2 = this.A0w;
                                                                            fbTextView6.setTextSize(random2.nextInt(30) + 30.0f);
                                                                            fbTextView6.setRotation(random2.nextInt(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH));
                                                                            i3++;
                                                                        }
                                                                    } while (i3 < 50);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    AbstractC1072652a.A01(view);
                                                    Object systemService = requireContext().getSystemService("vibrator");
                                                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                                                    this.A05 = (Vibrator) systemService;
                                                    this.A07 = AbstractC44921yC.A00(view);
                                                    view.post(new Runnable() { // from class: X.3WQ
                                                        public static final String __redex_internal_original_name = "EmojiPongFragment$onViewCreated$1";

                                                        @Override // java.lang.Runnable
                                                        public final void run() throws Resources.NotFoundException {
                                                            C667330b.A09(this.A00);
                                                        }
                                                    });
                                                    return;
                                                }
                                                C24750yX.A0O(str3);
                                            }
                                            str = "colorScheme";
                                            C24750yX.A0O(str);
                                        } else {
                                            view2 = this.mView;
                                            if (view2 != null) {
                                            }
                                            context = getContext();
                                            if (context != null) {
                                            }
                                            View view162 = this.mView;
                                            this.A0G = view162 == null ? (LithoView) view162.findViewById(R.id._name_removed__res_0x7f0b09f5) : null;
                                            if (this.A06 != null) {
                                            }
                                            C24750yX.A0O(str3);
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str2);
                        } else {
                            View view142 = this.mView;
                            this.A0D = view142 == null ? (LithoView) view142.findViewById(R.id._name_removed__res_0x7f0b0887) : null;
                            View view152 = this.mView;
                            if (view152 == null) {
                            }
                            this.A0H = lithoView2;
                            if (lithoView2 == null) {
                            }
                        }
                    } else {
                        FbUserSession fbUserSession4 = this.A06;
                        if (fbUserSession4 != null) {
                            String string = lithoView6.getResources().getString(2132022070);
                            C24750yX.A0C(string);
                            DFH dfh = new DFH(this, 13);
                            MigColorScheme migColorScheme7 = this.A0N;
                            if (migColorScheme7 != null) {
                                C24369Beg c24369Beg = new C24369Beg();
                                c24369Beg.A01 = fbUserSession4;
                                c24369Beg.A03 = string;
                                c24369Beg.A00 = dfh;
                                c24369Beg.A02 = migColorScheme7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView6.A10(c24369Beg);
                                View view132 = this.mView;
                                if (view132 != null) {
                                }
                                this.A0E = lithoView;
                                if (lithoView == null) {
                                }
                            }
                            str3 = "colorSchemeDark";
                        }
                        C24750yX.A0O(str3);
                    }
                }
            } else {
                if (this.A06 != null) {
                    if (!C18N.A1X(C1CO.A08(), 36320429594984789L) && !C18N.A1X(C1CO.A08(), 36320429595050326L)) {
                        View view22 = this.mView;
                        LithoView lithoView9 = view22 != null ? (LithoView) view22.findViewById(R.id._name_removed__res_0x7f0b130c) : null;
                        this.A0I = lithoView9;
                        if (lithoView9 != null) {
                            C24068BZp c24068BZpA05 = C25458Bww.A05(lithoView9.A0A);
                            FbUserSession fbUserSession5 = this.A06;
                            if (fbUserSession5 != null) {
                                c24068BZpA05.A2Q(fbUserSession5);
                                c24068BZpA05.A0a(48.0f);
                                MigColorScheme migColorScheme8 = this.A0N;
                                if (migColorScheme8 != null) {
                                    c24068BZpA05.A2R(migColorScheme8);
                                    c24068BZpA05.A2T(lithoView9.getResources().getString(2132022064));
                                    c24068BZpA05.A01.A03 = new DFH(this, 16);
                                    lithoView9.A10(c24068BZpA05.A2N());
                                }
                                str3 = "colorSchemeDark";
                            }
                        }
                    }
                    if (!A0B()) {
                    }
                }
                C24750yX.A0O(str3);
            }
        }
        throw C0RU.createAndThrow();
    }
}
