package p000X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.activity.InCallActivity;
import com.facebook.messaging.rtc.incall.impl.root.WindowInsetsReportingFrameLayout;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.camera.gen.CameraModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.screenshot.ScreenRecordContentObserver;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8G2 */
/* loaded from: classes5.dex */
public final class C8G2 extends B6B implements InterfaceC21975AdY {
    public static final String __redex_internal_original_name = "RootCallFragment";
    public Handler A01;
    public View A02;
    public ViewGroup A03;
    public LinearLayout A04;
    public DialogInterfaceC37358Hog A05;
    public DialogInterfaceC37358Hog A06;
    public Fragment A07;
    public FbUserSession A08;
    public C123985sb A09;
    public C8GS A0A;
    public C175338Gh A0B;
    public C175398Gp A0D;
    public C8GH A0E;
    public C175378Gn A0F;
    public WindowInsetsReportingFrameLayout A0G;
    public C8GP A0H;
    public InterfaceC22288Aj8 A0I;
    public C186958qt A0J;
    public C8GE A0K;
    public InterfaceC22020AeI A0L;
    public C43961wV A0M;
    public C43961wV A0N;
    public C43961wV A0O;
    public C43961wV A0P;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public InterfaceC22282Aj2 A0V;
    public C8GQ A0W;
    public C40561pr A0X;
    public InterfaceC22289Aj9 A0Y;
    public C175328Gg A0Z;
    public C176318La A0a;
    public C40611px A0b;
    public C8GF A0c;
    public C175278Gb A0d;
    public C8GT A0e;
    public C8GW A0f;
    public Integer A0Q = C0RG.A00;
    public final String A0z = "avatar_post_call_upsell_promo";
    public final String A0y = "avatar_post_call_upsell_impression";
    public final String A0w = "avatar_post_call_upsell_promo_button_tapped";
    public final String A0x = "avatar_post_call_upsell_promo_button_dismissed";
    public final C273418w A0s = C273318u.A00(66995);
    public final C273418w A0k = C273318u.A00(67836);
    public final C273418w A0m = C273318u.A02(this, 67086);
    public final C273418w A0l = C273318u.A02(this, 66427);
    public final C273418w A0q = C273318u.A00(163859);
    public final C273418w A0g = C273318u.A00(66470);
    public final C273418w A0p = C273318u.A00(66997);
    public final C273418w A0j = C273318u.A00(67770);
    public final C273418w A0h = C273318u.A02(this, 66769);
    public final C273418w A0i = C273318u.A00(132830);
    public final C273418w A0u = C273318u.A00(68157);
    public final C273418w A0v = C273318u.A00(68150);
    public final C273418w A0t = C273318u.A02(this, 67064);
    public final C273418w A0o = C273518x.A00(66450);
    public final C273418w A0r = C273518x.A00(131091);
    public final C273418w A0n = C273518x.A00(131160);
    public AbstractC198729aC A0C = C8G3.A00;
    public int A00 = 1;
    public final C8G4 A16 = new C8G4(this);
    public final C8G5 A14 = new C8G5(this);
    public final InterfaceC22204Ahd A17 = new InterfaceC22204Ahd() { // from class: X.8G6
        @Override // p000X.InterfaceC22204Ahd
        public void BpS() {
            C8G2.A02(this.A00);
        }

        @Override // p000X.InterfaceC22204Ahd
        public /* synthetic */ void CNe(Context context, List list) {
        }

        @Override // p000X.InterfaceC22204Ahd
        public void CYu(Context context, String str, String str2, String str3, int i) {
            String str4;
            C8G2 c8g2 = this.A00;
            if (c8g2.A0E == null) {
                str4 = "presenter";
            } else {
                C273418w.A0G(c8g2.A0j);
                FbUserSession fbUserSession = c8g2.A08;
                str4 = "fbUserSession";
                if (fbUserSession != null) {
                    if (!C1928798b.A00(fbUserSession, C273418w.A00(c8g2.A0n))) {
                        return;
                    }
                    C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(c8g2.A0h);
                    FbUserSession fbUserSession2 = c8g2.A08;
                    if (fbUserSession2 != null) {
                        C21064A0u.A00(fbUserSession2, c21064A0u, "avatar_end_call_upsell_visible", "call_end_promo");
                        return;
                    }
                }
            }
            C24750yX.A0O(str4);
            throw C0RU.createAndThrow();
        }

        @Override // p000X.InterfaceC22204Ahd
        public void Cd9(Integer num) {
            C8G2.A05(this.A00, 300000L);
        }
    };
    public final Runnable A18 = new Runnable() { // from class: X.8G7
        public static final String __redex_internal_original_name = "RootCallFragment$delayedFinishCallUiRunnable$1";

        @Override // java.lang.Runnable
        public final void run() {
            C8G2.A03(this.A00);
        }
    };
    public final C8G8 A15 = new C8G8(this);
    public final AnonymousClass937 A12 = new C1916791i(this, 15);
    public final C0K4 A10 = AnonymousClass016.A01(new C186548qD(this, 30));
    public final C0K4 A11 = AnonymousClass016.A00(C0RG.A0C, new C186548qD(this, 31));
    public final InterfaceC21962AdL A13 = new InterfaceC21962AdL() { // from class: X.8G9
        @Override // p000X.InterfaceC21962AdL
        public void CJZ(String str, boolean z, boolean z2) {
            CryptoE2eeModel cryptoE2eeModel;
            String str2;
            if (z2) {
                C8G2 c8g2 = this.A00;
                C8GS c8gs = c8g2.A0A;
                if (c8gs == null) {
                    str2 = "avatarInRtcPresenter";
                } else {
                    Context contextRequireContext = c8g2.requireContext();
                    C175338Gh c175338Gh = c8g2.A0B;
                    if (c175338Gh != null) {
                        C80113nm c80113nmA00 = AbstractC79973nY.A00();
                        CameraModel cameraModel = c80113nmA00 != null ? (CameraModel) AbstractC165607oQ.A0u(c80113nmA00).A00(CameraModel.class) : null;
                        C80113nm c80113nmA002 = AbstractC79973nY.A00();
                        if (c80113nmA002 == null || (cryptoE2eeModel = (CryptoE2eeModel) AbstractC165607oQ.A0u(c80113nmA002).A00(CryptoE2eeModel.class)) == null || cryptoE2eeModel.mode != 1 || !C18N.A1X(C273418w.A09(c8gs.A03), 36313901248683967L) || cameraModel == null || !cameraModel.cameraOn || c175338Gh.A00 != EnumC174368Cd.FRONT || C8I7.A05(c8gs.A06)) {
                            return;
                        }
                        ((C141316jM) c8gs.A0F.getValue()).A00(new HK9(contextRequireContext, c8gs, new C207029ru("avatar_group_effect", cameraModel.cameraOn), str, 9));
                        return;
                    }
                    str2 = "cameraState";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            }
        }
    };

    private final void A01(Fragment fragment, String str) {
        C0A7 c0a7 = new C0A7(this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager());
        c0a7.A0T(fragment, str, R.id._name_removed__res_0x7f0b0377);
        c0a7.A07();
        this.A07 = fragment;
    }

    @NeverInline
    public static final void A02(C8G2 c8g2) {
        Handler handler = c8g2.A01;
        if (handler == null) {
            throw AnonymousClass001.A0O();
        }
        handler.removeCallbacks(c8g2.A18);
    }

    public static final void A03(C8G2 c8g2) {
        C8GH c8gh = c8g2.A0E;
        if (c8gh != null) {
            if ((((C40531pn) C8GH.A02(c8gh)).A0H || ((C40531pn) C8GH.A02(c8gh)).A00 == 0 || ((AbstractC189448wA.A00(C8r3.A0M(c8gh)) instanceof C197679Ty) && C18N.A1X(AbstractC93744aC.A0L(c8gh.A0R), 36326176259726309L))) && !c8gh.A04) {
                InterfaceC22020AeI interfaceC22020AeI = c8g2.A0L;
                if (interfaceC22020AeI == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC22020AeI.Bsh();
                return;
            }
            C8GH c8gh2 = c8g2.A0E;
            if (c8gh2 != null) {
                c8gh2.A0d(c8g2.requireContext());
                return;
            }
        }
        C24750yX.A0O("presenter");
        throw C0RU.createAndThrow();
    }

    public static final void A04(C8G2 c8g2) {
        A05(c8g2, 3000L);
    }

    @NeverInline
    public static final void A05(C8G2 c8g2, long j) {
        A02(c8g2);
        Handler handler = c8g2.A01;
        if (handler == null) {
            throw AnonymousClass001.A0O();
        }
        handler.postDelayed(c8g2.A18, j);
    }

    @Override // p000X.AbstractC883449r
    public LayoutInflater A15() {
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0r.A00.get())).Ac4(36323895632286550L);
        Context contextRequireContext = requireContext();
        if (!zAc4) {
            return LayoutInflater.from(contextRequireContext);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(contextRequireContext);
        C24750yX.A0C(layoutInflaterFrom);
        return new C37220Hkc(requireContext(), layoutInflaterFrom);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A17() {
        super.A17();
        C8GQ c8gq = this.A0W;
        if (c8gq == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c8gq.A02.clear();
        C8GP c8gp = this.A0H;
        if (c8gp == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c8gp.A00 = null;
        c8gp.A01 = null;
        A1U(this.A0f);
        C8GP c8gp2 = this.A0H;
        if (c8gp2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A1U(c8gp2);
        A1U((AbstractC90684La) this.A0t.A00.get());
        C175278Gb c175278Gb = this.A0d;
        if (c175278Gb == null) {
            C24750yX.A0O("systemUiVisibilityManager");
            throw C0RU.createAndThrow();
        }
        A1U(c175278Gb);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = (Handler) AbstractC272018e.A05(16396);
        this.A08 = ((C19p) C272118f.A01(66011)).A05(this);
        this.A0c = (C8GF) AbstractC272018e.A05(66996);
        this.A0s.A00.get();
        C0K4 c0k4 = this.A11;
        String str = (String) c0k4.getValue();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A08;
        String str2 = "fbUserSession";
        if (fbUserSession != null) {
            this.A0E = new C8GH(contextRequireContext, fbUserSession, str);
            FbUserSession fbUserSession2 = this.A08;
            if (fbUserSession2 != null) {
                this.A0J = (C186958qt) C1C7.A02(null, fbUserSession2, 66841);
                FbUserSession fbUserSession3 = this.A08;
                if (fbUserSession3 != null) {
                    this.A0H = (C8GP) C1C7.A02(null, fbUserSession3, 68167);
                    FbUserSession fbUserSession4 = this.A08;
                    if (fbUserSession4 != null) {
                        this.A0W = (C8GQ) C1C7.A02(null, fbUserSession4, 68174);
                        FbUserSession fbUserSession5 = this.A08;
                        if (fbUserSession5 != null) {
                            this.A0I = (InterfaceC22288Aj8) C1C7.A02(null, fbUserSession5, 65971);
                            FbUserSession fbUserSession6 = this.A08;
                            if (fbUserSession6 != null) {
                                this.A0Y = (InterfaceC22289Aj9) C1C7.A02(null, fbUserSession6, 68165);
                                FbUserSession fbUserSession7 = this.A08;
                                if (fbUserSession7 != null) {
                                    this.A0a = (C176318La) C1C7.A02(null, fbUserSession7, 68125);
                                    FbUserSession fbUserSession8 = this.A08;
                                    if (fbUserSession8 != null) {
                                        this.A0b = (C40611px) C1C7.A02(null, fbUserSession8, 66479);
                                        FbUserSession fbUserSession9 = this.A08;
                                        if (fbUserSession9 != null) {
                                            this.A0A = (C8GS) C1C7.A02(null, fbUserSession9, 68155);
                                            FbUserSession fbUserSession10 = this.A08;
                                            if (fbUserSession10 != null) {
                                                this.A0e = (C8GT) C1C7.A02(null, fbUserSession10, 66079);
                                                this.A09 = (C123985sb) AbstractC272018e.A05(69391);
                                                FbUserSession fbUserSession11 = this.A08;
                                                if (fbUserSession11 != null) {
                                                    this.A0X = (C40561pr) C1C7.A02(null, fbUserSession11, 68177);
                                                    FbUserSession fbUserSession12 = this.A08;
                                                    if (fbUserSession12 != null) {
                                                        this.A0V = (InterfaceC22282Aj2) C1C7.A02(null, fbUserSession12, 66444);
                                                        C186958qt c186958qt = this.A0J;
                                                        if (c186958qt == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("RootCallFragment_create");
                                                        C186958qt c186958qt2 = this.A0J;
                                                        if (c186958qt2 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        C273418w.A0C(c186958qt2.A07).markerStart(16252932);
                                                        C4MP c4mp = (C4MP) AbstractC272018e.A05(225);
                                                        Looper mainLooper = Looper.getMainLooper();
                                                        Context contextRequireContext2 = requireContext();
                                                        if (mainLooper == null) {
                                                            C24750yX.A0F(mainLooper);
                                                        }
                                                        C8GU c8gu = new C8GU(contextRequireContext2, mainLooper);
                                                        Context contextRequireContext3 = requireContext();
                                                        FbUserSession fbUserSession13 = this.A08;
                                                        if (fbUserSession13 != null) {
                                                            C8G4 c8g4 = this.A16;
                                                            Resources resources = requireContext().getResources();
                                                            AbstractC272018e.A0F(c4mp);
                                                            try {
                                                                C8GW c8gw = new C8GW(contextRequireContext3, resources, fbUserSession13, c8g4, c8gu);
                                                                AbstractC272018e.A0D();
                                                                this.A0f = c8gw;
                                                                A1T(c8gw);
                                                                C4GK c4gk = this.A0H;
                                                                if (c4gk == null) {
                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                }
                                                                A1T(c4gk);
                                                                A1T((AbstractC90684La) this.A0t.A00.get());
                                                                AbstractC272018e.A05(66994);
                                                                FbUserSession fbUserSession14 = this.A08;
                                                                if (fbUserSession14 != null) {
                                                                    C175278Gb c175278Gb = new C175278Gb(requireContext(), fbUserSession14, (String) c0k4.getValue());
                                                                    this.A0d = c175278Gb;
                                                                    A1T(c175278Gb);
                                                                    C175298Gd c175298Gd = (C175298Gd) this.A0v.A00.get();
                                                                    FbUserSession fbUserSession15 = this.A08;
                                                                    if (fbUserSession15 != null) {
                                                                        c175298Gd.A00 = requireActivity();
                                                                        ((C40561pr) C1C7.A02(null, fbUserSession15, 68177)).A03(c175298Gd.A02, C18170lm.A00);
                                                                        int i = C8N8.A01(c175298Gd.A01) ? 6 : 0;
                                                                        Activity activity = c175298Gd.A00;
                                                                        if (activity != null) {
                                                                            activity.setVolumeControlStream(i);
                                                                        }
                                                                        C175308Ge c175308Ge = new C175308Ge(this);
                                                                        C175318Gf c175318Gf = (C175318Gf) this.A0m.A00.get();
                                                                        InterfaceC22204Ahd interfaceC22204Ahd = this.A17;
                                                                        String str3 = (String) c0k4.getValue();
                                                                        C186958qt c186958qt3 = this.A0J;
                                                                        C24750yX.A0G(str3, 1);
                                                                        c175318Gf.A02 = interfaceC22204Ahd;
                                                                        c175318Gf.A04 = str3;
                                                                        c175318Gf.A01 = c186958qt3;
                                                                        C175318Gf.A00(c175318Gf);
                                                                        C8QY c8qy = (C8QY) this.A0l.A00.get();
                                                                        FragmentActivity fragmentActivityRequireActivity = requireActivity();
                                                                        C8G5 c8g5 = this.A14;
                                                                        C24750yX.A0G(c8g5, 2);
                                                                        c8qy.A02 = c175308Ge;
                                                                        c8qy.A01 = c8g5;
                                                                        c8qy.A00 = fragmentActivityRequireActivity;
                                                                        C186958qt c186958qt4 = this.A0J;
                                                                        if (c186958qt4 == null) {
                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                        }
                                                                        C8oM.A01(C186958qt.A01(c186958qt4)).BKZ(((C40531pn) ((C49W) c186958qt4.A03.get())).A0A).Bip("RootCallFragment_create", null);
                                                                        FbUserSession fbUserSession16 = this.A08;
                                                                        if (fbUserSession16 != null) {
                                                                            this.A0Z = (C175328Gg) C1C7.A02(null, fbUserSession16, 68128);
                                                                            FbUserSession fbUserSession17 = this.A08;
                                                                            if (fbUserSession17 != null) {
                                                                                this.A0B = (C175338Gh) C1C7.A02(null, fbUserSession17, 66073);
                                                                                C175328Gg c175328Gg = this.A0Z;
                                                                                if (c175328Gg != null) {
                                                                                    c175328Gg.A01(this.A13);
                                                                                    return;
                                                                                }
                                                                                str2 = "enteredAvatarsModeStateSyncMessageHandler";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th) {
                                                                AbstractC272018e.A0D();
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC30093E8f
    public InterfaceC22204Ahd BHO() {
        return (C175318Gf) C273418w.A0D(this.A0m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:671:0x04ee, code lost:
    
        if (r13 != false) goto L672;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:512:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:632:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:683:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x05eb  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x05f9  */
    /* JADX WARN: Removed duplicated region for block: B:757:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:793:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:805:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:870:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:878:0x08aa  */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v8, types: [X.9Br] */
    /* JADX WARN: Type inference failed for: r22v0, types: [X.8G2, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r9v12, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r9v41, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r9v9, types: [androidx.fragment.app.Fragment] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        String str;
        boolean zA1X;
        C62082rd c193619Bt;
        String str2;
        short s;
        C186958qt c186958qt;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        AnonymousClass994 anonymousClass994;
        C186958qt c186958qt2;
        QuickPerformanceLogger quickPerformanceLoggerA0C2;
        int i2;
        C186958qt c186958qt3;
        QuickPerformanceLogger quickPerformanceLoggerA0C3;
        int i3;
        String strA15;
        Long lValueOf;
        String str3;
        C186958qt c186958qt4;
        QuickPerformanceLogger quickPerformanceLoggerA0C4;
        int i4;
        boolean z;
        ViewGroup viewGroup;
        View viewA00;
        View view;
        boolean z2;
        int i5;
        int i6;
        C43961wV c43961wV;
        boolean zA1X2;
        View viewA01;
        Resources resources;
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int i7;
        int i8;
        int i9;
        int i10;
        ViewGroup.LayoutParams layoutParams;
        Resources resources2;
        int i11;
        float dimension;
        ViewGroup viewGroup2;
        C62082rd c62082rd;
        C175828In c175828In = (C175828In) interfaceC21880Abz;
        C24750yX.A0G(c175828In, 0);
        Integer num = this.A0Q;
        Integer num2 = C0RG.A01;
        boolean z3 = num == num2;
        int i12 = c175828In.A02;
        long j = LocationComponentOptions.STALE_STATE_DELAY_MS;
        String str4 = "fbUserSession";
        switch (i12) {
            case 1:
                Fragment fragment = this.A07;
                if (fragment != null) {
                    C0A7 c0a7 = new C0A7(this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager());
                    c0a7.A0L(fragment);
                    c0a7.A07();
                    this.A07 = null;
                }
                z = c175828In.A0E;
                Integer num3 = this.A0Q;
                if (!z) {
                    if (num3 != num2 && this.A03 != null) {
                        this.A0Q = num2;
                        C175398Gp c175398Gp = this.A0D;
                        if (c175398Gp == null) {
                            throw AnonymousClass001.A0O();
                        }
                        viewA00 = c175398Gp.A00();
                        viewGroup2 = this.A03;
                        if (viewGroup2 != null) {
                            throw AnonymousClass001.A0O();
                        }
                        AbstractC165647oU.A0w(viewA00);
                        viewGroup2.removeAllViews();
                        C78353kW c78353kW = C78343kV.A03;
                        c78353kW.A08(__redex_internal_original_name, "CoWatch: addView started", new Object[0]);
                        viewGroup2.addView(viewA00);
                        c78353kW.A08(__redex_internal_original_name, "CoWatch: addView finished", new Object[0]);
                    }
                    view = this.A02;
                    if (view != null) {
                        throw AnonymousClass001.A0O();
                    }
                    view.setAlpha(c175828In.A01);
                    if (c175828In.A0I) {
                        C43961wV c43961wV2 = this.A0M;
                        if (c43961wV2 != null) {
                            viewA01 = c43961wV2.A01();
                            C43961wV c43961wV3 = this.A0M;
                            if (c43961wV3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c43961wV3.A04();
                        } else {
                            viewA01 = null;
                        }
                        C0M4 c0m4 = this.A0p.A00;
                        ((C8K2) c0m4.get()).A00 = viewA01;
                        C8K2 c8k2 = (C8K2) c0m4.get();
                        FbUserSession fbUserSession = this.A08;
                        if (fbUserSession != null) {
                            View view2 = c8k2.A00;
                            if (view2 != null) {
                                c8k2.A02 = (CardView) view2.findViewById(R.id._name_removed__res_0x7f0b071f);
                                c8k2.A01 = view2.findViewById(R.id._name_removed__res_0x7f0b0721);
                                View view3 = c8k2.A00;
                                if (view3 != null && c175828In.A0F && !(c175828In.AdK() instanceof C8HS)) {
                                    if (!(view3 instanceof LinearLayout)) {
                                        throw C18N.A0k();
                                    }
                                    C24750yX.A0K(view3, AbstractC22351AkC.A00(27));
                                    ((LinearLayout) view3).setGravity(80);
                                }
                                CardView cardView = c8k2.A02;
                                if (cardView != null) {
                                    cardView.A02(0);
                                    InterfaceC161107ga interfaceC161107ga = cardView.A04;
                                    C125405vK c125405vK = (C125405vK) interfaceC161107ga;
                                    c125405vK.A01.setElevation(0.0f);
                                    if (false != cardView.A01) {
                                        cardView.A01 = false;
                                        AbstractC125435vN.A00(interfaceC161107ga, ((C125425vM) c125405vK.A00).A00);
                                    }
                                    if (cardView.A00) {
                                        cardView.A00 = false;
                                        AbstractC125435vN.A00(interfaceC161107ga, ((C125425vM) c125405vK.A00).A00);
                                    }
                                }
                                CardView cardView2 = c8k2.A02;
                                View view4 = c8k2.A01;
                                if (cardView2 != null && view4 != null) {
                                    Rect rectBOl = c175828In.BOl();
                                    C24750yX.A0C(rectBOl);
                                    boolean z4 = c175828In.A03 == 2;
                                    boolean z5 = c175828In.AdK() instanceof C8HS;
                                    boolean z6 = c175828In.A0F;
                                    float dimension2 = 0.0f;
                                    if (!z6) {
                                        if (!z5) {
                                            if (!z4 || c175828In.A0J) {
                                                resources2 = view4.getResources();
                                                i11 = C01882._name_removed__res_0x7f190028;
                                            } else {
                                                resources2 = view4.getResources();
                                                i11 = C01882._name_removed__res_0x7f190009;
                                            }
                                            dimension = resources2.getDimension(i11) + c175828In.A00 + rectBOl.top;
                                            int i13 = (int) dimension;
                                            view4.setLayoutParams(new LinearLayout.LayoutParams(-1, i13));
                                            ((C8GR) C1C7.A02(null, fbUserSession, 68165)).A06 = i13;
                                            resources = cardView2.getResources();
                                            C24750yX.A0C(resources);
                                            float f = resources.getConfiguration().screenWidthDp;
                                            if (z6 || z5) {
                                                if (z4) {
                                                    boolean z7 = c175828In.A0J;
                                                    i10 = R.dimen._name_removed__res_0x7f070008;
                                                    if (z7) {
                                                    }
                                                    layoutParams = cardView2.getLayoutParams();
                                                    if (layoutParams != null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                                    if (z6 && !z5) {
                                                        ((ViewGroup.LayoutParams) marginLayoutParams).width = AbstractC81593qX.A02(375.0f);
                                                        ((ViewGroup.LayoutParams) marginLayoutParams).height = AbstractC81593qX.A02(540.0f);
                                                    } else if (!z4 || c175828In.A0J) {
                                                        ((ViewGroup.LayoutParams) marginLayoutParams).height = -1;
                                                        ((ViewGroup.LayoutParams) marginLayoutParams).width = -1;
                                                    } else {
                                                        ((ViewGroup.LayoutParams) marginLayoutParams).width = c8k2.A03.getResources().getDimensionPixelSize(R.dimen._name_removed__res_0x7f070062);
                                                        if (z5) {
                                                            ((ViewGroup.LayoutParams) marginLayoutParams).height = -1;
                                                        }
                                                    }
                                                    int i14 = dimensionPixelSize + i9;
                                                    marginLayoutParams.setMargins(((z4 || z6) && !c175828In.A0J) ? ((AbstractC81593qX.A02(f) - ((ViewGroup.LayoutParams) marginLayoutParams).width) - i14) - i8 : 0, 0, i14, dimensionPixelSize2 + i7);
                                                    cardView2.setLayoutParams(marginLayoutParams);
                                                    if ((z4 || z6) && !c175828In.A0J) {
                                                        dimension2 = resources.getDimension(C01882._name_removed__res_0x7f190009);
                                                    }
                                                    cardView2.A01(dimension2);
                                                }
                                                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070008);
                                                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070008);
                                                i7 = !c175828In.A0J ? rectBOl.bottom : 0;
                                                i8 = 0;
                                                i9 = 0;
                                                layoutParams = cardView2.getLayoutParams();
                                                if (layoutParams != null) {
                                                }
                                            } else {
                                                i10 = C01882._name_removed__res_0x7f190009;
                                            }
                                            dimensionPixelSize = resources.getDimensionPixelSize(i10);
                                            dimensionPixelSize2 = resources.getDimensionPixelSize(i10);
                                            i9 = rectBOl.right;
                                            i7 = rectBOl.bottom;
                                            i8 = rectBOl.left;
                                            layoutParams = cardView2.getLayoutParams();
                                            if (layoutParams != null) {
                                            }
                                        }
                                    }
                                    if (!c175828In.A0J) {
                                        dimension = 0.0f;
                                    }
                                    int i132 = (int) dimension;
                                    view4.setLayoutParams(new LinearLayout.LayoutParams(-1, i132));
                                    ((C8GR) C1C7.A02(null, fbUserSession, 68165)).A06 = i132;
                                    resources = cardView2.getResources();
                                    C24750yX.A0C(resources);
                                    float f2 = resources.getConfiguration().screenWidthDp;
                                    if (z6) {
                                        if (z4) {
                                        }
                                        dimensionPixelSize = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070008);
                                        dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen._name_removed__res_0x7f070008);
                                        if (!c175828In.A0J) {
                                        }
                                        i8 = 0;
                                        i9 = 0;
                                        layoutParams = cardView2.getLayoutParams();
                                        if (layoutParams != null) {
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        C43961wV c43961wV4 = this.A0M;
                        if (c43961wV4 != null) {
                            c43961wV4.A03();
                        }
                    }
                    boolean z8 = c175828In.A0H;
                    LinearLayout linearLayout = this.A04;
                    if (z8) {
                        if (linearLayout == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        linearLayout.setVisibility(0);
                        C0M4 c0m42 = this.A0r.A00;
                        boolean zA1X3 = C18N.A1X((InterfaceC90164Io) c0m42.get(), 36319939967205211L);
                        C43961wV c43961wV5 = this.A0P;
                        if (zA1X3) {
                            if (c43961wV5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c43961wV5.A04();
                            c43961wV = this.A0O;
                            if (c43961wV == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        } else {
                            if (c43961wV5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            c43961wV5.A03();
                            boolean zA1X4 = C18N.A1X((InterfaceC90164Io) c0m42.get(), 2342162949180768089L);
                            c43961wV = this.A0O;
                            if (zA1X4) {
                                if (c43961wV == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c43961wV.A04();
                                zA1X2 = C18N.A1X((InterfaceC90164Io) c0m42.get(), 36323509084901645L);
                                C43961wV c43961wV6 = this.A0N;
                                if (zA1X2) {
                                    if (c43961wV6 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c43961wV6.A03();
                                } else {
                                    if (c43961wV6 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    c43961wV6.A04();
                                }
                            } else if (c43961wV == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                        }
                        c43961wV.A03();
                        zA1X2 = C18N.A1X((InterfaceC90164Io) c0m42.get(), 36323509084901645L);
                        C43961wV c43961wV62 = this.A0N;
                        if (zA1X2) {
                        }
                    } else {
                        if (linearLayout == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        linearLayout.setVisibility(8);
                    }
                    AbstractC198729aC abstractC198729aCAdK = c175828In.AdK();
                    C24750yX.A0C(abstractC198729aCAdK);
                    boolean z9 = !c175828In.A0D;
                    boolean z10 = c175828In.A0J;
                    if (abstractC198729aCAdK.equals(this.A0C) && z3 == z && this.A0U == z10 && this.A00 == i12) {
                        z2 = true;
                        if (this.A0T != this.A0S) {
                        }
                    } else {
                        z2 = false;
                    }
                    if (this.A03 == null || z2) {
                        return;
                    }
                    this.A0C = abstractC198729aCAdK;
                    this.A0U = z10;
                    this.A00 = i12;
                    boolean z11 = this.A0S;
                    this.A0T = z11;
                    if ((abstractC198729aCAdK instanceof C8G3) || z10 || i12 == 7 || z11) {
                        i5 = 0;
                        i6 = 0;
                    } else {
                        if (!(abstractC198729aCAdK instanceof C8HS)) {
                            throw AnonymousClass001.A0L(abstractC198729aCAdK.toString());
                        }
                        InterfaceC22292AjF interfaceC22292AjF = ((C8HS) abstractC198729aCAdK).A00;
                        i6 = interfaceC22292AjF.AcO().bottom;
                        i5 = interfaceC22292AjF.AcO().top;
                    }
                    ViewGroup viewGroup3 = this.A03;
                    if (viewGroup3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewGroup3.getLayoutParams();
                    C24750yX.A0K(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = (z && z9) ? 0 : i6;
                    ViewGroup viewGroup4 = this.A03;
                    if (viewGroup4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    viewGroup4.requestLayout();
                    C43961wV c43961wV7 = this.A0M;
                    if (c43961wV7 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c43961wV7.A05()) {
                        ViewGroup.LayoutParams layoutParams3 = c43961wV7.A01().getLayoutParams();
                        C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = i5;
                        C43961wV c43961wV8 = this.A0M;
                        if (c43961wV8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c43961wV8.A01().requestLayout();
                    }
                    WindowInsetsReportingFrameLayout windowInsetsReportingFrameLayout = this.A0G;
                    if (windowInsetsReportingFrameLayout == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ViewGroup.LayoutParams layoutParams4 = windowInsetsReportingFrameLayout.getLayoutParams();
                    C24750yX.A0K(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = i5;
                    WindowInsetsReportingFrameLayout windowInsetsReportingFrameLayout2 = this.A0G;
                    if (windowInsetsReportingFrameLayout2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    windowInsetsReportingFrameLayout2.requestLayout();
                    return;
                }
                Integer num4 = C0RG.A00;
                if (num3 != num4 && (viewGroup = this.A03) != null) {
                    this.A0Q = num4;
                    C175378Gn c175378Gn = this.A0F;
                    if (c175378Gn == null) {
                        throw AnonymousClass001.A0O();
                    }
                    viewA00 = c175378Gn.A00(viewGroup);
                    viewGroup2 = this.A03;
                    if (viewGroup2 != null) {
                    }
                }
                view = this.A02;
                if (view != null) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 2:
            case 12:
                C0M4 c0m43 = this.A0q.A00;
                c0m43.get();
                if (!C1927997q.class.isInstance(this.A07)) {
                    str = "Incoming";
                    ?? A0a = (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A0a("Incoming");
                    c62082rd = A0a;
                    if (A0a == 0) {
                        c0m43.get();
                        String str5 = (String) this.A11.getValue();
                        String str6 = (String) this.A10.getValue();
                        C24750yX.A0G(str5, 0);
                        C1927997q c1927997q = new C1927997q();
                        Bundle bundle = new Bundle();
                        bundle.putString("local_call_id", str5);
                        bundle.putString("answer_source", str6);
                        c1927997q.setArguments(bundle);
                        c1927997q.A02 = new C97r(this);
                        c62082rd = c1927997q;
                    }
                    A01(c62082rd, str);
                }
                z = c175828In.A0E;
                Integer num32 = this.A0Q;
                if (!z) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 3:
                C0M4 c0m44 = this.A0g.A00;
                c0m44.get();
                if (!C176048Jr.class.isInstance(this.A07)) {
                    str = "Active";
                    ?? A0a2 = (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A0a("Active");
                    c62082rd = A0a2;
                    if (A0a2 == 0) {
                        c0m44.get();
                        String str7 = (String) this.A11.getValue();
                        C24750yX.A0G(str7, 0);
                        C62082rd c176048Jr = new C176048Jr();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("local_call_id", str7);
                        c176048Jr.setArguments(bundle2);
                        c62082rd = c176048Jr;
                    }
                    A01(c62082rd, str);
                }
                z = c175828In.A0E;
                Integer num322 = this.A0Q;
                if (!z) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 4:
                this.A0R = false;
                C0M4 c0m45 = this.A0j.A00;
                c0m45.get();
                FbUserSession fbUserSession2 = this.A08;
                if (fbUserSession2 != null) {
                    C0M4 c0m46 = this.A0n.A00;
                    if (C1928798b.A00(fbUserSession2, ((InterfaceC17960lN) c0m46.get()).now())) {
                        C123985sb c123985sb = this.A09;
                        if (c123985sb == null) {
                            str4 = "avatarInRtcGatingUtil";
                        } else {
                            FbUserSession fbUserSession3 = this.A08;
                            if (fbUserSession3 != null) {
                                C273418w.A0G(c123985sb.A00);
                                boolean zA00 = C8BV.A00(fbUserSession3);
                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                if (zA00) {
                                    zA1X = C18N.A1X(interfaceC90164IoA08, 36313901248159677L);
                                } else {
                                    ((MobileConfigUnsafeContext) interfaceC90164IoA08).Bfl(36313901245013930L);
                                    zA1X = C18N.A1V(C1DO.A0A, C1CO.A08(), 36313901245013930L);
                                }
                                if (zA1X) {
                                    if (!(this.A07 instanceof C193579Bp)) {
                                        this.A0R = true;
                                        C193579Bp c193579Bp = new C193579Bp();
                                        c193579Bp.A00 = new C206079q2(this);
                                        c0m45.get();
                                        FbUserSession fbUserSession4 = this.A08;
                                        if (fbUserSession4 != null) {
                                            long jA0F = C18P.A0F(c0m46);
                                            C1928898c c1928898c = (C1928898c) C1C7.A05(fbUserSession4, 66833);
                                            C28061Ce c28061Ce = C1928898c.A06;
                                            C1928898c.A02(c1928898c, c28061Ce, C1928898c.A00(c1928898c, c28061Ce) + 1);
                                            C28061Ce c28061Ce2 = C1928898c.A0C;
                                            String str8 = ((FbUserSessionImpl) c1928898c.A00).A00;
                                            C48c c48cA0A = C273418w.A0A(c1928898c.A03);
                                            c48cA0A.CkB(C28061Ce.A01.A03(c28061Ce2, str8), jA0F);
                                            c48cA0A.commit();
                                            C21064A0u c21064A0u = (C21064A0u) C273418w.A0D(this.A0h);
                                            FbUserSession fbUserSession5 = this.A08;
                                            if (fbUserSession5 != null) {
                                                String str9 = this.A0y;
                                                String str10 = this.A0z;
                                                AbstractC93764aE.A13(fbUserSession5, str9, str10);
                                                C21064A0u.A00(fbUserSession5, c21064A0u, str9, str10);
                                                str = "AvatarUpsell";
                                                c62082rd = c193579Bp;
                                                A01(c62082rd, str);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        Fragment fragment2 = this.A07;
                        if (!(fragment2 instanceof C190658yM) && !(fragment2 instanceof C193589Bq)) {
                            str = "Ended";
                            C190658yM c190658yM = (C190658yM) (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A0a("Ended");
                            C190658yM c190658yM2 = c190658yM;
                            if (c190658yM == null) {
                                String str11 = (String) this.A11.getValue();
                                C24750yX.A0G(str11, 0);
                                C190658yM c190658yM3 = new C190658yM();
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("local_call_id", str11);
                                c190658yM3.setArguments(bundle3);
                                c190658yM2 = c190658yM3;
                            }
                            c190658yM2.A00 = new C1928998d(this);
                            c193619Bt = c190658yM2;
                            c62082rd = c193619Bt;
                            A01(c62082rd, str);
                        }
                    }
                    z = c175828In.A0E;
                    Integer num3222 = this.A0Q;
                    if (!z) {
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 5:
                if (this.A0R) {
                    z = c175828In.A0E;
                    Integer num32222 = this.A0Q;
                    if (!z) {
                    }
                } else {
                    C0M4 c0m47 = this.A0m.A00;
                    C175318Gf c175318Gf = (C175318Gf) c0m47.get();
                    C175318Gf.A00(c175318Gf);
                    if (!c175318Gf.A0A) {
                        C175318Gf c175318Gf2 = (C175318Gf) c0m47.get();
                        C175318Gf.A00(c175318Gf2);
                        C0M4 c0m48 = c175318Gf2.A09.A00;
                        if (AbstractC165627oS.A0u(c0m48).A01 == 1 && AbstractC165627oS.A0u(c0m48).A02 > 0 && !AbstractC165637oT.A1X(c175318Gf2.A07)) {
                            long jNow = ((C0Js) C272118f.A01(65750)).now() - c175828In.A04;
                            if (jNow > LocationComponentOptions.STALE_STATE_DELAY_MS) {
                                C273418w.A0G(this.A0k);
                                ThreadKey threadKey = c175828In.A07;
                                FbUserSession fbUserSession6 = this.A08;
                                if (fbUserSession6 != null) {
                                    if (threadKey != null) {
                                        String strValueOf = String.valueOf(threadKey.A05);
                                        User userA00 = ((C48332Ba) C1C7.A05(fbUserSession6, 65744)).A00(C18N.A0a(strValueOf));
                                        if (userA00 != null && userA00.A0D() && C18N.A1X(AbstractC93744aC.A0L(this.A0r), 36313570535611783L)) {
                                            if (!(this.A07 instanceof C193599Br)) {
                                                str2 = "Survey";
                                                C193599Br c193599Br = (C193599Br) getChildFragmentManager().A0a("Survey");
                                                s = 2;
                                                ?? r14 = c193599Br;
                                                if (c193599Br == null) {
                                                    if (AbstractC165637oT.A04(this) == 1) {
                                                        C186958qt c186958qt5 = this.A0J;
                                                        if (c186958qt5 != null) {
                                                            quickPerformanceLoggerA0C3 = C273418w.A0C(c186958qt5.A07);
                                                            i3 = 658900875;
                                                            quickPerformanceLoggerA0C3.markerStart(i3);
                                                        }
                                                        if (AbstractC165637oT.A04(this) == 2) {
                                                            InterfaceC22020AeI interfaceC22020AeI = this.A0L;
                                                            if (interfaceC22020AeI == null) {
                                                                throw AnonymousClass001.A0O();
                                                            }
                                                            ((C8JE) ((InCallActivity) interfaceC22020AeI).A0X.getValue()).A00.setRequestedOrientation(1);
                                                        }
                                                        strA15 = AbstractC93734aB.A15(threadKey);
                                                        if (strValueOf == null) {
                                                            strValueOf = "";
                                                        }
                                                        String str12 = (String) this.A11.getValue();
                                                        lValueOf = Long.valueOf(jNow);
                                                        str3 = c175828In.A09;
                                                        if (strA15 == null) {
                                                            strA15 = "";
                                                        }
                                                        C24750yX.A0G(str12, 1);
                                                        Bundle bundleA0G = C18N.A0G();
                                                        bundleA0G.putString("localCallId", str12);
                                                        C193599Br c193599Br2 = new C193599Br();
                                                        c193599Br2.setArguments(bundleA0G);
                                                        if (lValueOf == null) {
                                                            jNow = 0;
                                                        }
                                                        c193599Br2.A00 = jNow;
                                                        if (str3 == null) {
                                                            str3 = "";
                                                        }
                                                        c193599Br2.A06 = str3;
                                                        c193599Br2.A04 = strValueOf;
                                                        c193599Br2.A05 = strA15;
                                                        r14 = c193599Br2;
                                                    } else {
                                                        if (AbstractC165637oT.A04(this) == 2 && (c186958qt3 = this.A0J) != null) {
                                                            quickPerformanceLoggerA0C3 = C273418w.A0C(c186958qt3.A07);
                                                            i3 = 658914343;
                                                            quickPerformanceLoggerA0C3.markerStart(i3);
                                                        }
                                                        if (AbstractC165637oT.A04(this) == 2) {
                                                        }
                                                        strA15 = AbstractC93734aB.A15(threadKey);
                                                        if (strValueOf == null) {
                                                        }
                                                        String str122 = (String) this.A11.getValue();
                                                        lValueOf = Long.valueOf(jNow);
                                                        str3 = c175828In.A09;
                                                        if (strA15 == null) {
                                                        }
                                                        C24750yX.A0G(str122, 1);
                                                        Bundle bundleA0G2 = C18N.A0G();
                                                        bundleA0G2.putString("localCallId", str122);
                                                        C193599Br c193599Br22 = new C193599Br();
                                                        c193599Br22.setArguments(bundleA0G2);
                                                        if (lValueOf == null) {
                                                        }
                                                        c193599Br22.A00 = jNow;
                                                        if (str3 == null) {
                                                        }
                                                        c193599Br22.A06 = str3;
                                                        c193599Br22.A04 = strValueOf;
                                                        c193599Br22.A05 = strA15;
                                                        r14 = c193599Br22;
                                                    }
                                                }
                                                r14.A03 = new C206069q1(this);
                                                anonymousClass994 = r14;
                                                A01(anonymousClass994, str2);
                                                if (AbstractC165637oT.A04(this) != 1) {
                                                }
                                            }
                                        } else if (!(this.A07 instanceof AnonymousClass994)) {
                                            str2 = "Survey";
                                            AnonymousClass994 anonymousClass9942 = (AnonymousClass994) getChildFragmentManager().A0a("Survey");
                                            s = 2;
                                            AnonymousClass994 anonymousClass9943 = anonymousClass9942;
                                            if (anonymousClass9942 == null) {
                                                if (AbstractC165637oT.A04(this) == 1) {
                                                    C186958qt c186958qt6 = this.A0J;
                                                    if (c186958qt6 != null) {
                                                        quickPerformanceLoggerA0C = C273418w.A0C(c186958qt6.A07);
                                                        i = 658900875;
                                                        quickPerformanceLoggerA0C.markerStart(i);
                                                    }
                                                    if (AbstractC165637oT.A04(this) == 2) {
                                                        InterfaceC22020AeI interfaceC22020AeI2 = this.A0L;
                                                        if (interfaceC22020AeI2 == null) {
                                                            throw AnonymousClass001.A0O();
                                                        }
                                                        ((C8JE) ((InCallActivity) interfaceC22020AeI2).A0X.getValue()).A00.setRequestedOrientation(1);
                                                    }
                                                    String str13 = (String) this.A11.getValue();
                                                    String str14 = c175828In.A09;
                                                    C24750yX.A0C(str14);
                                                    boolean z12 = c175828In.A0G;
                                                    C24750yX.A0G(str13, 0);
                                                    Bundle bundleA0G3 = C18N.A0G();
                                                    bundleA0G3.putString("localCallId", str13);
                                                    AnonymousClass994 anonymousClass9944 = new AnonymousClass994();
                                                    anonymousClass9944.setArguments(bundleA0G3);
                                                    anonymousClass9944.A05 = str13;
                                                    anonymousClass9944.A00 = jNow;
                                                    anonymousClass9944.A06 = str14;
                                                    anonymousClass9944.A07 = z12;
                                                    anonymousClass9943 = anonymousClass9944;
                                                } else {
                                                    if (AbstractC165637oT.A04(this) == 2 && (c186958qt = this.A0J) != null) {
                                                        quickPerformanceLoggerA0C = C273418w.A0C(c186958qt.A07);
                                                        i = 658914343;
                                                        quickPerformanceLoggerA0C.markerStart(i);
                                                    }
                                                    if (AbstractC165637oT.A04(this) == 2) {
                                                    }
                                                    String str132 = (String) this.A11.getValue();
                                                    String str142 = c175828In.A09;
                                                    C24750yX.A0C(str142);
                                                    boolean z122 = c175828In.A0G;
                                                    C24750yX.A0G(str132, 0);
                                                    Bundle bundleA0G32 = C18N.A0G();
                                                    bundleA0G32.putString("localCallId", str132);
                                                    AnonymousClass994 anonymousClass99442 = new AnonymousClass994();
                                                    anonymousClass99442.setArguments(bundleA0G32);
                                                    anonymousClass99442.A05 = str132;
                                                    anonymousClass99442.A00 = jNow;
                                                    anonymousClass99442.A06 = str142;
                                                    anonymousClass99442.A07 = z122;
                                                    anonymousClass9943 = anonymousClass99442;
                                                }
                                            }
                                            anonymousClass9943.A02 = new C208749vw(this);
                                            anonymousClass994 = anonymousClass9943;
                                            A01(anonymousClass994, str2);
                                            if (AbstractC165637oT.A04(this) != 1) {
                                                C186958qt c186958qt7 = this.A0J;
                                                if (c186958qt7 != null) {
                                                    quickPerformanceLoggerA0C2 = C273418w.A0C(c186958qt7.A07);
                                                    i2 = 658900875;
                                                    quickPerformanceLoggerA0C2.markerEnd(i2, s);
                                                }
                                            } else if (AbstractC165637oT.A04(this) == s && (c186958qt2 = this.A0J) != null) {
                                                quickPerformanceLoggerA0C2 = C273418w.A0C(c186958qt2.A07);
                                                i2 = 658914343;
                                                quickPerformanceLoggerA0C2.markerEnd(i2, s);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (!(this.A07 instanceof C23327B3w) && c175828In.A0C) {
                        str = "Survey";
                        C62082rd c62082rd2 = (C23327B3w) getChildFragmentManager().A0a("Survey");
                        c193619Bt = c62082rd2;
                        if (c62082rd2 == null) {
                            if (AbstractC165637oT.A04(this) == 1) {
                                C186958qt c186958qt8 = this.A0J;
                                if (c186958qt8 != null) {
                                    quickPerformanceLoggerA0C4 = C273418w.A0C(c186958qt8.A07);
                                    i4 = 658900875;
                                    quickPerformanceLoggerA0C4.markerStart(i4);
                                }
                                Bundle bundleA0G4 = C18N.A0G();
                                C62082rd c23327B3w = new C23327B3w();
                                c23327B3w.setArguments(bundleA0G4);
                                c193619Bt = c23327B3w;
                            } else {
                                if (AbstractC165637oT.A04(this) == 2 && (c186958qt4 = this.A0J) != null) {
                                    quickPerformanceLoggerA0C4 = C273418w.A0C(c186958qt4.A07);
                                    i4 = 658914343;
                                    quickPerformanceLoggerA0C4.markerStart(i4);
                                }
                                Bundle bundleA0G42 = C18N.A0G();
                                C62082rd c23327B3w2 = new C23327B3w();
                                c23327B3w2.setArguments(bundleA0G42);
                                c193619Bt = c23327B3w2;
                            }
                        }
                        c62082rd = c193619Bt;
                        A01(c62082rd, str);
                    }
                    z = c175828In.A0E;
                    Integer num322222 = this.A0Q;
                    if (!z) {
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 6:
            case 10:
                if (!(this.A07 instanceof C193629Bu)) {
                    if (i12 != 6) {
                        j = 15000;
                    }
                    C193629Bu c193629Bu = (C193629Bu) getChildFragmentManager().A0a("Redial");
                    if (c193629Bu == null) {
                        c193629Bu = new C193629Bu();
                        Bundle bundleA0G5 = C18N.A0G();
                        bundleA0G5.putBoolean("is_picture_in_picture_mode", this.A0S);
                        bundleA0G5.putParcelable("thread_key", c175828In.A07);
                        c193629Bu.setArguments(bundleA0G5);
                    }
                    c193629Bu.A05 = new C208889wJ(this, j);
                    if (C18N.A1X(AbstractC93744aC.A0L(((C205969pr) AbstractC272018e.A05(66862)).A00), 36326416777960546L)) {
                        A02(this);
                    } else {
                        A05(this, j);
                    }
                    A01(c193629Bu, "Redial");
                }
                z = c175828In.A0E;
                Integer num3222222 = this.A0Q;
                if (!z) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 7:
                if (!(this.A07 instanceof C1921293r)) {
                    str = "Countdown";
                    ?? A0a3 = (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A0a("Countdown");
                    c62082rd = A0a3;
                    if (A0a3 == 0) {
                        c193619Bt = new C1921293r();
                        c62082rd = c193619Bt;
                    }
                    A01(c62082rd, str);
                }
                z = c175828In.A0E;
                Integer num32222222 = this.A0Q;
                if (!z) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 8:
            default:
                throw AbstractC10760Rg.A03("Unhandled call state=", i12);
            case 9:
                if (!(this.A07 instanceof C193619Bt)) {
                    str = "Safety_Warning_Interstitial";
                    ?? A0a4 = getChildFragmentManager().A0a("Safety_Warning_Interstitial");
                    c62082rd = A0a4;
                    if (A0a4 == 0) {
                        c193619Bt = new C193619Bt();
                        c62082rd = c193619Bt;
                    }
                    A01(c62082rd, str);
                }
                z = c175828In.A0E;
                Integer num322222222 = this.A0Q;
                if (!z) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 11:
                if (!(this.A07 instanceof C193589Bq)) {
                    String str15 = (String) this.A11.getValue();
                    C24750yX.A0G(str15, 0);
                    C62082rd c193589Bq = new C193589Bq();
                    Bundle bundleA0G6 = C18N.A0G();
                    bundleA0G6.putString("LOCAL_CALL_ID", str15);
                    c193589Bq.setArguments(bundleA0G6);
                    Handler handler = this.A01;
                    if (handler != null) {
                        handler.postDelayed(new AQE(this), LocationComponentOptions.STALE_STATE_DELAY_MS);
                    }
                    str = C193589Bq.__redex_internal_original_name;
                    c62082rd = c193589Bq;
                    A01(c62082rd, str);
                }
                z = c175828In.A0E;
                Integer num3222222222 = this.A0Q;
                if (!z) {
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
        }
    }

    @Override // androidx.fragment.app.Fragment, p000X.C0LR
    public Context getContext() {
        C8GE c8ge = this.A0K;
        if (c8ge == null) {
            Context context = super.getContext();
            c8ge = context != null ? new C8GE(context, (String) this.A11.getValue(), ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0r.A00.get())).Ac4(36323887043531599L)) : null;
            this.A0K = c8ge;
        }
        return c8ge;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A0L = (InterfaceC22020AeI) context;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C8GH c8gh = this.A0E;
        if (c8gh == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = requireContext();
        C8GR c8grA00 = C8GH.A00(c8gh);
        int i = c8grA00.A02;
        int i2 = configuration.orientation;
        if (i != i2) {
            c8grA00.A02 = i2;
            Iterator it = c8grA00.A0d.iterator();
            while (it.hasNext()) {
                ((InterfaceC22214Ahr) it.next()).C27();
            }
            C8GR.A02(c8grA00);
            C8GR.A03(c8grA00);
        }
        C175818Im c175818ImA01 = C8GH.A01(c8gh);
        C8GH.A00(c8gh);
        c175818ImA01.A0F = contextRequireContext.getResources().getBoolean(R.bool._name_removed__res_0x7f050006);
        c175818ImA01.A0D = AnonymousClass001.A1P(C8GH.A00(c8gh).A02, 2);
        C175828In.A00(c175818ImA01, c8gh);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String str;
        int iA02 = C0DX.A02(-265606389);
        C24750yX.A0G(layoutInflater, 0);
        C186958qt c186958qt = this.A0J;
        if (c186958qt != null) {
            C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("RootCallFragment_onCreateView");
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06d9, viewGroup, false);
            this.A03 = (ViewGroup) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b097c);
            if (this.A0c != null) {
                Context context = getContext();
                if (context != null) {
                    FbUserSession fbUserSession = this.A08;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                    } else {
                        this.A0F = new C175378Gn(fbUserSession, context);
                        this.A0u.A00.get();
                        Context context2 = getContext();
                        if (context2 != null) {
                            this.A0D = new C175398Gp(context2);
                            C175378Gn c175378Gn = this.A0F;
                            if (c175378Gn != null) {
                                ViewGroup viewGroup2 = this.A03;
                                if (viewGroup2 != null) {
                                    View viewA00 = c175378Gn.A00(viewGroup2);
                                    ViewGroup viewGroup3 = this.A03;
                                    if (viewGroup3 != null) {
                                        viewGroup3.addView(viewA00);
                                        this.A0Q = C0RG.A00;
                                        WindowInsetsReportingFrameLayout windowInsetsReportingFrameLayout = (WindowInsetsReportingFrameLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0377);
                                        this.A0G = windowInsetsReportingFrameLayout;
                                        if (windowInsetsReportingFrameLayout != null) {
                                            windowInsetsReportingFrameLayout.A00 = this.A15;
                                            this.A02 = AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0378);
                                            this.A0M = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0720));
                                            C24750yX.A0F(viewInflate);
                                            this.A04 = (LinearLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b066a);
                                            C43961wV c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1894));
                                            this.A0O = c43961wVA00;
                                            final int i2 = C01903.webrtc_latest_indicator_dot;
                                            final int i3 = 2132035495;
                                            c43961wVA00.A02 = new InterfaceC76003eL(this) { // from class: X.8HO
                                                public final /* synthetic */ C8G2 A02;

                                                {
                                                    this.A02 = this;
                                                }

                                                @Override // p000X.InterfaceC76003eL
                                                public final void C98(View view) {
                                                    C24750yX.A0G(view, 0);
                                                    view.setBackground(view.getContext().getDrawable(i2));
                                                    view.setOnClickListener(new A7i(i3, 2, this.A02));
                                                }
                                            };
                                            C43961wV c43961wVA002 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1895));
                                            this.A0P = c43961wVA002;
                                            final int i4 = C01903.webrtc_staging_indicator_dot;
                                            final int i5 = 2132035504;
                                            c43961wVA002.A02 = new InterfaceC76003eL(this) { // from class: X.8HO
                                                public final /* synthetic */ C8G2 A02;

                                                {
                                                    this.A02 = this;
                                                }

                                                @Override // p000X.InterfaceC76003eL
                                                public final void C98(View view) {
                                                    C24750yX.A0G(view, 0);
                                                    view.setBackground(view.getContext().getDrawable(i4));
                                                    view.setOnClickListener(new A7i(i5, 2, this.A02));
                                                }
                                            };
                                            C43961wV c43961wVA003 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b1366));
                                            this.A0N = c43961wVA003;
                                            final int i6 = C01903.rpsdk_indicator_dot;
                                            final int i7 = 2132031967;
                                            c43961wVA003.A02 = new InterfaceC76003eL(this) { // from class: X.8HO
                                                public final /* synthetic */ C8G2 A02;

                                                {
                                                    this.A02 = this;
                                                }

                                                @Override // p000X.InterfaceC76003eL
                                                public final void C98(View view) {
                                                    C24750yX.A0G(view, 0);
                                                    view.setBackground(view.getContext().getDrawable(i6));
                                                    view.setOnClickListener(new A7i(i7, 2, this.A02));
                                                }
                                            };
                                            C186958qt c186958qt2 = this.A0J;
                                            if (c186958qt2 != null) {
                                                C8oM.A01(C186958qt.A01(c186958qt2)).BKZ(((C40531pn) ((C49W) c186958qt2.A03.get())).A0A).Bip("RootCallFragment_onCreateView", null);
                                                InterfaceC22289Aj9 interfaceC22289Aj9 = this.A0Y;
                                                if (interfaceC22289Aj9 != null) {
                                                    C8GR c8gr = (C8GR) interfaceC22289Aj9;
                                                    c8gr.AFp();
                                                    c8gr.A05(0);
                                                    c8gr.A04(0);
                                                    c8gr.A0E = false;
                                                    C0DX.A08(-1931639124, iA02);
                                                    return viewInflate;
                                                }
                                                str = "activeDrawerSharedState";
                                            } else {
                                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                i = -125786153;
                                            }
                                        } else {
                                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                            i = -1849522749;
                                        }
                                    } else {
                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                        i = 1699256528;
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                    i = 980958982;
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                i = 1551085260;
                            }
                        } else {
                            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            i = -1904439639;
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -2091832049;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 792863292;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -576630417;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        int iA02 = C0DX.A02(667057682);
        super.onDestroy();
        C0M4 c0m4 = this.A0o.A00;
        QuickPerformanceLogger quickPerformanceLogger = ((C174278Bu) c0m4.get()).A00;
        quickPerformanceLogger.markerPoint(887570397, "call_ended");
        quickPerformanceLogger.markerEnd(887570397, (short) 2);
        ((C174278Bu) c0m4.get()).A00.markerEnd(887560851, (short) 2);
        C175298Gd c175298Gd = (C175298Gd) this.A0v.A00.get();
        FbUserSession fbUserSession = this.A08;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            c175298Gd.A00 = null;
            ((C40561pr) C1C7.A02(null, fbUserSession, 68177)).A02(c175298Gd.A02);
            Handler handler = this.A01;
            if (handler == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-1427536456, iA02);
                throw illegalStateExceptionA0O;
            }
            handler.removeCallbacksAndMessages(null);
            C175328Gg c175328Gg = this.A0Z;
            if (c175328Gg != null) {
                InterfaceC21962AdL interfaceC21962AdL = this.A13;
                synchronized (c175328Gg) {
                    C24750yX.A0G(interfaceC21962AdL, 0);
                    c175328Gg.A04.remove(interfaceC21962AdL);
                }
                C0DX.A08(-1001317681, iA02);
                return;
            }
            str = "enteredAvatarsModeStateSyncMessageHandler";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2019213035);
        C8GH c8gh = this.A0E;
        if (c8gh == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c8gh.A0X();
        C8K2 c8k2 = (C8K2) this.A0p.A00.get();
        c8k2.A02 = null;
        c8k2.A01 = null;
        super.onDestroyView();
        this.A0F = null;
        this.A0D = null;
        this.A03 = null;
        this.A0G = null;
        this.A02 = null;
        this.A04 = null;
        C0DX.A08(1504802131, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1082224107);
        super.onDetach();
        A02(this);
        this.A0L = null;
        this.A0K = null;
        C0DX.A08(-1483511701, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(556497675);
        C175378Gn c175378Gn = this.A0F;
        if (c175378Gn == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-316283257, iA02);
            throw illegalStateExceptionA0O;
        }
        ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c175378Gn.A02, c175378Gn.A03, 68165)).Cov(c175378Gn.A04);
        super.onPause();
        C0DX.A08(544017405, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPictureInPictureModeChanged(boolean z) {
        this.A0S = z;
        AbstractC79973nY.A01(null, C8J1.A02(this), false).A00.invoke(z ? C185398nj.A00 : C185408nk.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02b2  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        C186958qt c186958qt;
        int iA02 = C0DX.A02(-632052440);
        super.onResume();
        Object obj = this.A0L;
        if (obj != null) {
            ((Activity) obj).setShowWhenLocked(true);
            C186958qt c186958qt2 = this.A0J;
            if (c186958qt2 != null) {
                C8oM.A01(C186958qt.A01(c186958qt2)).BKZ(((C40531pn) ((C49W) c186958qt2.A03.get())).A0A).Bir("RootCallFragment_onResume");
                C175378Gn c175378Gn = this.A0F;
                if (c175378Gn != null) {
                    ((InterfaceC22289Aj9) AbstractC29061Hl.A04(c175378Gn.A02, c175378Gn.A03, 68165)).A6M(c175378Gn.A04);
                    Bundle bundle = this.mArguments;
                    if (bundle != null) {
                        String string = bundle.getString("localCallId");
                        String str = "presenter";
                        if (bundle.getBoolean("autoEndCall", false)) {
                            bundle.remove("autoEndCall");
                            AbstractC78323kT.A00(EnumC78313kS.A0X, null, string, null, null);
                            C8GH c8gh = this.A0E;
                            if (c8gh != null) {
                                GS8 gs8 = (GS8) C273418w.A0D(c8gh.A0f);
                                FbUserSession fbUserSession = c8gh.A06;
                                if (gs8.A05(fbUserSession)) {
                                    ((C209349xP) C273418w.A0D(c8gh.A0e)).A02((Context) C273318u.A05(c8gh.A05, 66026), fbUserSession, "Auto end call is true leave call from confirmation dialog", false);
                                } else {
                                    if (string == null) {
                                        AbstractC78323kT.A00(EnumC78313kS.A16, null, null, null, C18O.A0x(FalcoACSProvider.TAG, "CallPresenter-hangUpFromNotification"));
                                    }
                                    ((C174278Bu) C273418w.A0D(c8gh.A0H)).A03("notification", C8R2.A0B(AbstractC165637oT.A0i(((AbstractC191338zW) c8gh).A00)), ((C40531pn) C8GH.A02(c8gh)).A0V);
                                    AbstractC165627oS.A0v(c8gh.A0E).A0n(string, "Auto end call is true");
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (bundle.getBoolean("acceptWithoutUi", false)) {
                            bundle.remove("acceptWithoutUi");
                            C8GH c8gh2 = this.A0E;
                            if (c8gh2 != null) {
                                c8gh2.A0e(requireContext(), true, false);
                                if (string == null || !C18N.A1X(AbstractC93744aC.A0L(this.A0r), 36318952124594932L)) {
                                    if (bundle.getBoolean("stopScreenSharing", false)) {
                                        bundle.remove("stopScreenSharing");
                                        InterfaceC22282Aj2 interfaceC22282Aj2 = this.A0V;
                                        if (interfaceC22282Aj2 == null) {
                                            str = "screenSharingActionLogger";
                                        } else {
                                            interfaceC22282Aj2.BhC("notification");
                                            if (string != null) {
                                                C8GT c8gt = this.A0e;
                                                if (c8gt == null) {
                                                    str = "screenSharingLauncher";
                                                } else {
                                                    c8gt.A04(string, C0RG.A01);
                                                }
                                            }
                                        }
                                    }
                                    c186958qt = this.A0J;
                                    if (c186958qt == null) {
                                        C273418w.A0C(c186958qt.A07).markerPoint(16252929, "DRAW_COMPLETE");
                                        c186958qt.A0H = true;
                                        C186958qt.A02(c186958qt);
                                        C186958qt.A03(c186958qt, 16252932);
                                        Iterator it = c186958qt.A0E.iterator();
                                        if (it.hasNext()) {
                                            it.next();
                                            throw AnonymousClass001.A0R("onCallUiShown");
                                        }
                                        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A06;
                                        if (dialogInterfaceC37358Hog != null) {
                                            dialogInterfaceC37358Hog.dismiss();
                                        }
                                        this.A06 = null;
                                        FbUserSession fbUserSession2 = this.A08;
                                        if (fbUserSession2 == null) {
                                            str = "fbUserSession";
                                        } else {
                                            C91K c91k = (C91K) C1C7.A02(null, fbUserSession2, 66492);
                                            if (c91k.A01) {
                                                C8GH c8gh3 = this.A0E;
                                                if (c8gh3 != null) {
                                                    AbstractC165627oS.A0h(c8gh3.A0L).A0I(C8JC.A06);
                                                    c91k.A02 = false;
                                                }
                                            }
                                            C186958qt c186958qt3 = this.A0J;
                                            if (c186958qt3 != null) {
                                                C8oM.A01(C186958qt.A01(c186958qt3)).BKZ(((C40531pn) ((C49W) c186958qt3.A03.get())).A0A).Bip("RootCallFragment_onResume", null);
                                                C8GH c8gh4 = this.A0E;
                                                if (c8gh4 != null) {
                                                    C0M4 c0m4 = c8gh4.A0G.A00;
                                                    ((L8T) c0m4.get()).init();
                                                    C91H c91h = (C91H) c0m4.get();
                                                    C8GL c8gl = c8gh4.A0k;
                                                    C24750yX.A0G(c8gl, 0);
                                                    c91h.A00.add(c8gl);
                                                    ((L8T) c0m4.get()).A06();
                                                    ((L8T) c0m4.get()).A03();
                                                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342431974171418L)) {
                                                        C0M4 c0m42 = c8gh4.A0F.A00;
                                                        ((C91I) c0m42.get()).init();
                                                        C91I c91i = (C91I) c0m42.get();
                                                        C8GM c8gm = c8gh4.A0j;
                                                        C24750yX.A0G(c8gm, 0);
                                                        c91i.A06.add(c8gm);
                                                        C91I c91i2 = (C91I) c0m42.get();
                                                        L77 l77 = c91i2.A03;
                                                        if (l77 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        Context context = c91i2.A01;
                                                        if (l77.A09(AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}))) {
                                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
                                                            FbUserSession fbUserSession3 = C19p.A07;
                                                            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                                            c91i2.A02.get();
                                                            C24750yX.A0G(fbUserSessionA06, 0);
                                                            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342431974171418L)) {
                                                                ContentResolver contentResolver = context.getContentResolver();
                                                                Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                                                ScreenRecordContentObserver screenRecordContentObserver = c91i2.A04;
                                                                if (screenRecordContentObserver == null) {
                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                }
                                                                contentResolver.registerContentObserver(uri, true, screenRecordContentObserver);
                                                            }
                                                            ScreenRecordContentObserver screenRecordContentObserver2 = c91i2.A04;
                                                            if (screenRecordContentObserver2 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            screenRecordContentObserver2.A02 = c91i2;
                                                            OYU oyu = c91i2.A05;
                                                            if (oyu == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            oyu.C0K("Manually started screen record detector.");
                                                        }
                                                    }
                                                    C0DX.A08(-1533840375, iA02);
                                                    return;
                                                }
                                            } else {
                                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                                i = 1927292847;
                                            }
                                        }
                                    } else {
                                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                        i = 150033361;
                                    }
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P(AbstractC76793hO.A00(335));
                                    i = 428687873;
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (bundle.getBoolean("autoAcceptCall", false)) {
                            bundle.remove("autoAcceptCall");
                            boolean z = bundle.getBoolean("acceptWithoutVideo", false);
                            AbstractC78323kT.A00(EnumC78313kS.A04, null, string, null, C18O.A0x("accept_without_video", String.valueOf(z)));
                            C8GH c8gh5 = this.A0E;
                            if (c8gh5 != null) {
                                c8gh5.A0e(requireContext(), false, z);
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (string == null) {
                        }
                        if (bundle.getBoolean("stopScreenSharing", false)) {
                        }
                        c186958qt = this.A0J;
                        if (c186958qt == null) {
                        }
                    } else {
                        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                        i = 650449845;
                    }
                } else {
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = 1238085623;
                }
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 719892388;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1164980103;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(81107299);
        super.onStart();
        C4IH c4ih = (C4IH) C272118f.A01(67605);
        if (this.A08 != null) {
            if (((C5TT) c4ih.A00.A00.get()).A04("screen_capture_video_call")) {
                C272118f.A01(68360);
                if (this.A08 != null) {
                    if (C18N.A1X(C1CO.A03(), 72342431974368028L)) {
                        requireActivity().getWindow().setFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                    }
                }
            }
            InterfaceC22288Aj8 interfaceC22288Aj8 = this.A0I;
            if (interfaceC22288Aj8 == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(1598867525, iA02);
                throw illegalStateExceptionA0O;
            }
            C191188zH.A03((C191188zH) interfaceC22288Aj8, "CALL_UI", "FULL_SCREEN_SHOWN", null);
            AbstractC79973nY.A01(null, C8J1.A02(this), false).A00.invoke(C185378nh.A00);
            C0DX.A08(561842303, iA02);
            return;
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ac  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.473, java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStop() {
        InterfaceC22288Aj8 interfaceC22288Aj8;
        C191188zH c191188zH;
        ?? r4;
        String str;
        String str2;
        InterfaceC22289Aj9 interfaceC22289Aj9;
        String str3;
        int iA02 = C0DX.A02(1152311599);
        requireActivity().getWindow().clearFlags(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        C176318La c176318La = this.A0a;
        if (c176318La == null) {
            str3 = "videoChatLinkController";
        } else {
            int iA07 = ((C40611px) c176318La.A08.A00.get()).A07();
            if (iA07 == 1 || iA07 == 2) {
                ((C8BY) c176318La.A02.get()).A0e(1, "User backgrounded call while in a meetup while in lobby");
                ((C40531pn) C273418w.A0D(c176318La.A04)).A0D(false);
            }
            if (getActivity() != null) {
                WindowManager windowManager = requireActivity().getWindowManager();
                if (windowManager == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay.getState() == 2) {
                    InterfaceC22288Aj8 interfaceC22288Aj82 = this.A0I;
                    if (interfaceC22288Aj82 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c191188zH = (C191188zH) interfaceC22288Aj82;
                    r4 = 0;
                    str = "CALL_UI";
                    str2 = "FULL_SCREEN_HIDDEN_DISPLAY_ON";
                } else {
                    int state = defaultDisplay.getState();
                    interfaceC22288Aj8 = this.A0I;
                    if (state == 1) {
                        if (interfaceC22288Aj8 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c191188zH = (C191188zH) interfaceC22288Aj8;
                        r4 = 0;
                        str = "CALL_UI";
                        str2 = "FULL_SCREEN_HIDDEN_DISPLAY_OFF";
                    } else if (interfaceC22288Aj8 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
                C191188zH.A03(c191188zH, str, str2, r4);
                interfaceC22289Aj9 = this.A0Y;
                if (interfaceC22289Aj9 != null) {
                    str3 = "activeDrawerSharedState";
                } else {
                    interfaceC22289Aj9.Cov(this.A12);
                    C8GH c8gh = this.A0E;
                    if (c8gh != null) {
                        if (AbstractC189448wA.A00((C80023nd) ((AbstractC191338zW) c8gh).A00.AqB().invoke()) instanceof C197679Ty) {
                            C8G2 c8g2 = (C8G2) C8r3.A0N(c8gh);
                            A02(c8g2);
                            A03(c8g2);
                        }
                        AbstractC79973nY.A01(r4, C8J1.A02(this), false).A00.invoke(C185218nQ.A00);
                        super.onStop();
                        C0DX.A08(584058815, iA02);
                        return;
                    }
                    str3 = "presenter";
                }
            } else {
                interfaceC22288Aj8 = this.A0I;
                if (interfaceC22288Aj8 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            c191188zH = (C191188zH) interfaceC22288Aj8;
            r4 = 0;
            str = "CALL_UI";
            str2 = "FULL_SCREEN_HIDDEN";
            C191188zH.A03(c191188zH, str, str2, r4);
            interfaceC22289Aj9 = this.A0Y;
            if (interfaceC22289Aj9 != null) {
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C186958qt c186958qt = this.A0J;
        if (c186958qt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).Bir("RootCallFragment_onViewCreated");
        C8GH c8gh = this.A0E;
        if (c8gh == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c8gh.A0Z(this);
        C186958qt c186958qt2 = this.A0J;
        if (c186958qt2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C8oM.A01(C186958qt.A01(c186958qt2)).BKZ(((C40531pn) ((C49W) c186958qt2.A03.get())).A0A).Bip("RootCallFragment_onViewCreated", null);
        (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A1M(new C187918sn(this, 1), getViewLifecycleOwner(), "CODEC_AVATAR_SURVEY_ON_SHOW_SURVEY");
        (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A1M(new C187918sn(this, 2), getViewLifecycleOwner(), "CODEC_AVATAR_SURVEY_ON_SHOW_THANKS");
        (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A1M(new C187918sn(this, 3), getViewLifecycleOwner(), "CODEC_AVATAR_SURVEY_ON_CANCEL");
        (this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager()).A1M(new C187918sn(this, 4), getViewLifecycleOwner(), "BIZ_RTC_AFTER_HOURS_ON_CANCEL");
    }
}
