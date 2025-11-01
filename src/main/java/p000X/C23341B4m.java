package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.BaseMountingView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewDisableTitleParamsMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.xapp.messaging.composer.quickreply.event.OverrideQuickReplyEvent;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.meta.common.appcontext.AppContext;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4m */
/* loaded from: classes6.dex */
public final class C23341B4m extends C62082rd implements InterfaceC876245z, C0LR, AnonymousClass472, C4EI {
    public static final String __redex_internal_original_name = "AiBotImmersivePickerWithPreviewFragment";
    public GestureDetector A00;
    public ViewGroup A01;
    public FrameLayout A02;
    public FrameLayout A03;
    public C51553OvL A04;
    public RecyclerView A05;
    public InterfaceC875145m A06;
    public InterfaceC164137le A07;
    public LithoView A08;
    public LithoView A09;
    public LithoView A0A;
    public C23181AyZ A0B;
    public D9Z A0C;
    public DWX A0D;
    public ThreadKey A0E;
    public C146176s7 A0F;
    public C4CP A0G;
    public EnumC28021Bz A0H;
    public C137236bs A0I;
    public boolean A0J;
    public boolean A0K;
    public LithoView A0L;
    public CUR A0M;
    public C26138CTl A0N;
    public InterfaceC30082E7t A0O;
    public final C273418w A0R;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0W;
    public final C273418w A0X;
    public final C273418w A0Y;
    public final C273418w A0Z;
    public final C273418w A0a;
    public final C273418w A0b;
    public final C28167DOr A0c;
    public final InterfaceC30097E8j A0f;
    public final C0K4 A0i;
    public final C23073Awe A0j;
    public final C0K4 A0k;
    public final C273418w A0V = C273518x.A00(67031);
    public final C273418w A0S = C273518x.A00(66034);
    public final C23341B4m A0d = this;
    public final C143526nJ A0g = new C143526nJ();
    public final C34921ew A0P = new C34921ew(this, __redex_internal_original_name);
    public final InterfaceC90084Ig A0h = new C28495Dbl(this, 0);
    public final InterfaceC056402f A0Q = C29101Hq.A00.A00(AppContext.A01());
    public final C27263Crb A0e = new C27263Crb();

    public C23341B4m() {
        Integer num = C0RG.A0C;
        this.A0i = C29682Dwb.A00(num, this, 38);
        this.A0R = AbstractC22354AkF.A0G();
        this.A0Y = AbstractC29061Hl.A02(AbstractC165607oQ.A0C(this.A0i), 82614);
        this.A0Z = AbstractC29061Hl.A02(AbstractC165607oQ.A0C(this.A0i), 82613);
        this.A0X = C273318u.A00(82615);
        this.A0b = C273318u.A00(69320);
        this.A0U = AbstractC22354AkF.A0V(this);
        this.A0W = AbstractC22354AkF.A0W(this);
        this.A0T = C273318u.A00(16425);
        this.A0a = C273318u.A00(477);
        this.A0f = C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(this.A0R), AbstractC165607oQ.A0C(this.A0i)), 72341650292415907L) ? new C28359DWc(this) : null;
        this.A0j = new C23073Awe(this, 1);
        C29682Dwb c29682DwbA01 = C29682Dwb.A01(this, 43);
        C0K4 c0k4A00 = C29682Dwb.A00(num, C29682Dwb.A01(this, 40), 41);
        this.A0k = AbstractC22352AkD.A0C(C29682Dwb.A01(c0k4A00, 42), c29682DwbA01, C29692Dwl.A00(c0k4A00, null, 19), AbstractC93734aB.A1G(C23109AxG.class));
        this.A0c = new C28167DOr(this);
    }

    @NeverInline
    public static final C2ON A01(C23341B4m c23341B4m) {
        String string;
        Bundle bundle = c23341B4m.mArguments;
        if (bundle != null && bundle.getBoolean("is_from_tab_bar")) {
            return C2ON.A0B;
        }
        Bundle bundle2 = c23341B4m.mArguments;
        if (bundle2 == null || (string = bundle2.getString("arg_entry_point")) == null) {
            return null;
        }
        return C2ON.valueOf(string);
    }

    @NeverInline
    public static final FbUserSession A02(C23341B4m c23341B4m) {
        return AbstractC165607oQ.A0C(c23341B4m.A0i);
    }

    @NeverInline
    public static final C27862DAx A03(C23341B4m c23341B4m) {
        return AbstractC22357AkI.A0N(c23341B4m.A0Y);
    }

    @NeverInline
    public static final C23109AxG A04(C23341B4m c23341B4m) {
        return (C23109AxG) c23341B4m.A0k.getValue();
    }

    public static final EnumC28021Bz A05(C23341B4m c23341B4m) {
        EnumC28021Bz enumC28021Bz = c23341B4m.A0H;
        return (enumC28021Bz == EnumC28021Bz.A09 || enumC28021Bz == null) ? AbstractC136606an.A00(A01(c23341B4m)) : enumC28021Bz;
    }

    public static final void A06(C23341B4m c23341B4m) {
        AbstractC22357AkI.A0P(c23341B4m.A0R);
    }

    public static final void A07(C23341B4m c23341B4m) {
        LithoView lithoView = c23341B4m.A0L;
        if (lithoView == null || lithoView.getParent() == null) {
            Bundle bundle = c23341B4m.mArguments;
            ThreadKey threadKey = (ThreadKey) AbstractC22359AkK.A0x(bundle != null ? bundle.getParcelable("ai_ugc_immersive_preview_bot_id") : null);
            Bundle bundle2 = c23341B4m.mArguments;
            Long lA0j = bundle2 != null ? AbstractC22356AkH.A0j(bundle2, "ai_ugc_immersive_activity_id") : null;
            LithoView lithoView2 = c23341B4m.A0L;
            if (lithoView2 != null) {
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23341B4m.A0i);
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23341B4m.A0U);
                C27215Cqk c27215Cqk = new C27215Cqk(c23341B4m, threadKey, lA0j);
                C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
                C24171BbU c24171BbU = new C24171BbU();
                c24171BbU.A00 = fbUserSessionA0C;
                c24171BbU.A02 = migColorSchemeA0o;
                c24171BbU.A01 = c27215Cqk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView2.A10(c24171BbU);
            }
        }
    }

    public static final void A08(C23341B4m c23341B4m, BRU bru, ThreadKey threadKey) {
        List list;
        List listA0m;
        ThreadKey threadKey2;
        String str;
        String str2;
        if (c23341B4m.A0D == null) {
            Context contextRequireContext = c23341B4m.requireContext();
            C34921ew c34921ew = c23341B4m.A0P;
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23341B4m.A0i);
            C23341B4m c23341B4m2 = c23341B4m.A0d;
            InterfaceC90084Ig interfaceC90084Ig = c23341B4m.A0h;
            InterfaceC875145m interfaceC875145m = c23341B4m.A06;
            if (interfaceC875145m == null) {
                str2 = "contentViewManager";
            } else {
                A05(c23341B4m);
                C143526nJ c143526nJ = c23341B4m.A0g;
                C2ON c2onA01 = A01(c23341B4m);
                CUR cur = c23341B4m.A0M;
                if (cur == null) {
                    str2 = "dataBridge";
                } else {
                    C29682Dwb c29682DwbA01 = C29682Dwb.A01(c23341B4m, 37);
                    AbstractC93764aE.A0k(2, c34921ew, fbUserSessionA0C, c23341B4m2);
                    C18O.A1Q(interfaceC90084Ig, 5, c143526nJ);
                    DWX dwx = new DWX();
                    dwx.A00 = contextRequireContext;
                    dwx.A04 = c34921ew;
                    dwx.A02 = fbUserSessionA0C;
                    dwx.A03 = c23341B4m2;
                    dwx.A0E = interfaceC90084Ig;
                    dwx.A05 = interfaceC875145m;
                    dwx.A0C = threadKey;
                    dwx.A0D = c143526nJ;
                    dwx.A01 = c2onA01;
                    dwx.A0A = cur;
                    dwx.A0H = c29682DwbA01;
                    dwx.A06 = AbstractC22354AkF.A0G();
                    C23109AxG c23109AxG = cur.A02;
                    dwx.A0B = c23109AxG;
                    dwx.A08 = AbstractC29061Hl.A02(fbUserSessionA0C, 82613);
                    dwx.A09 = AbstractC29061Hl.A02(fbUserSessionA0C, 66035);
                    dwx.A0K = true;
                    dwx.A0F = new AtomicBoolean(false);
                    dwx.A0G = new AtomicBoolean(false);
                    dwx.A07 = C273318u.A00(82525);
                    dwx.A0I = new C22392Aks(dwx, 30);
                    if (c23109AxG.A09.intValue() == 2) {
                        C27641CzB c27641CzB = (C27641CzB) C273418w.A0D(dwx.A07);
                        Context context = dwx.A00;
                        if (!c27641CzB.A02(context, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT") && !((C27641CzB) C273418w.A0D(dwx.A07)).A02(context, "AI_STUDIO_CREATION_NUX_CONSENT")) {
                            C74E c74e = C74E.A02;
                            C0X0 c0x0BjJ = dwx.A0E.BjJ();
                            if (c0x0BjJ != null) {
                                if (c0x0BjJ.A0a("AiBotNuxBottomsheetFragment") instanceof AiBotNuxBottomsheetFragment) {
                                    dwx.A0J = false;
                                } else if (!dwx.A0J) {
                                    dwx.A0J = true;
                                    dwx.A0D.ARc(ClearTextEvent.A00);
                                    AbstractC22354AkF.A1R(AbstractC22357AkI.A0O(dwx.A08), "nux_shown", 283784433);
                                    AiBotNuxBottomsheetFragment aiBotNuxBottomsheetFragment = new AiBotNuxBottomsheetFragment();
                                    InterfaceC875145m interfaceC875145m2 = dwx.A05;
                                    C27641CzB c27641CzB2 = (C27641CzB) C273418w.A0D(dwx.A07);
                                    FbUserSession fbUserSession = dwx.A02;
                                    AbstractC26273Cai.A00(c0x0BjJ, dwx.A01, interfaceC875145m2, aiBotNuxBottomsheetFragment, CKV.A0G, dwx.A0C, c27641CzB2.A00(fbUserSession), "AI_STUDIO_ENGAGEMENT_NUX_CONSENT", C22408Al8.A08(c74e, dwx, 0), new C22431AlV(6, c74e, dwx, true), false, ((C27641CzB) C273418w.A0D(dwx.A07)).A03(fbUserSession), true);
                                }
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c23341B4m.A0D = dwx;
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        View view = c23341B4m.mView;
        if (view != null) {
            AbstractC22363AkO.A10(view);
        }
        DWX dwx2 = c23341B4m.A0D;
        if (dwx2 != null) {
            dwx2.A0C = threadKey;
        }
        if (c23341B4m.A02 != null) {
            Context contextRequireContext2 = c23341B4m.requireContext();
            FrameLayout frameLayout = c23341B4m.A02;
            int id = frameLayout != null ? frameLayout.getId() : 0;
            FrameLayout frameLayout2 = c23341B4m.A02;
            if (frameLayout2 == null) {
                throw AnonymousClass001.A0O();
            }
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
            EnumC28021Bz enumC28021BzA05 = A05(c23341B4m);
            C74E c74e2 = C74E.A02;
            BRU bru2 = C23109AxG.A00(c23341B4m).A02;
            String str3 = bru2 != null ? bru2.A0A : null;
            BRU bru3 = C23109AxG.A00(c23341B4m).A02;
            c35821ggA00.A01(anonymousClass289, new ThreadViewAiBotParamsMetadata(enumC28021BzA05, c74e2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str3, bru3 != null ? bru3.A0B : null, null, null, null, null, null, null, false, false, false, false, false, false, true, false, false, false, false, false, false, true, false, false, false, false, false, true, true, false, false, true, true, false, false, false, false, false, false, true, false, false, false, false, false, false));
            AnonymousClass289 anonymousClass2892 = ThreadViewDisableTitleParamsMetadata.A01;
            ThreadViewDisableTitleParamsMetadata threadViewDisableTitleParamsMetadata = new ThreadViewDisableTitleParamsMetadata();
            threadViewDisableTitleParamsMetadata.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2892, threadViewDisableTitleParamsMetadata);
            HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
            C34921ew c34921ew2 = c23341B4m.A0P;
            String string = A05(c23341B4m).toString();
            G8D g8d = (G8D) AbstractC272018e.A05(98363);
            C7Zu c7Zu = (C7Zu) C273418w.A0D(c23341B4m.A0b);
            Context contextRequireContext3 = c23341B4m.requireContext();
            C137236bs c137236bs = c23341B4m.A0I;
            if (c137236bs != null) {
                C35895H6h c35895H6h = new C35895H6h(contextRequireContext3, null, c7Zu, g8d, c137236bs);
                C23341B4m c23341B4m3 = c23341B4m.A0d;
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c23341B4m.A0i);
                C143526nJ c143526nJ2 = c23341B4m.A0g;
                C144386ok c144386ok = new C144386ok(contextRequireContext2, c23341B4m.A0h.BjJ(), fbUserSessionA0C2, c23341B4m3, threadKey, c143526nJ2, c35895H6h);
                LithoView lithoView = c23341B4m.A08;
                if (lithoView != null) {
                    ((BaseMountingView) lithoView).A0J.A0F();
                }
                C146176s7 c146176s7 = c23341B4m.A0F;
                if (c146176s7 == null) {
                    str2 = "composerViewCreator";
                } else {
                    C137236bs c137236bs2 = c23341B4m.A0I;
                    if (c137236bs2 != null) {
                        C6BA c6ba = C6BA.A00;
                        C24750yX.A0D(c6ba);
                        LithoView lithoViewA00 = c146176s7.A00(contextRequireContext2, null, frameLayout2, c23341B4m3, AbstractC165607oQ.A0C(c23341B4m.A0i), c34921ew2, c144386ok, c6ba, new DWL(c23341B4m, bru), c23341B4m.A0D, c23341B4m.A0f, new C28361DWe(c23341B4m), new C146196s9(), c137236bs2, c143526nJ2, heterogeneousMapA00, new MailboxThreadSourceKey(threadKey, A04(c23341B4m).A08), new C159817eQ(), string, id);
                        AbstractC145966rZ.A00(lithoViewA00, -2);
                        c23341B4m.A08 = lithoViewA00;
                        lithoViewA00.addOnLayoutChangeListener(c23341B4m.A0e.A03);
                        FrameLayout frameLayout3 = c23341B4m.A02;
                        if (frameLayout3 != null) {
                            frameLayout3.removeAllViews();
                        }
                        FrameLayout frameLayout4 = c23341B4m.A02;
                        if (frameLayout4 != null) {
                            frameLayout4.addView(lithoViewA00);
                        }
                    }
                    str2 = "composerContext";
                }
            } else {
                str2 = "composerContext";
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        DWX dwx3 = c23341B4m.A0D;
        if (dwx3 != null) {
            C23109AxG c23109AxG2 = dwx3.A0B;
            BRU bru4 = ((C23938BRp) c23109AxG2.A0D.getValue()).A02;
            if (bru4 == null || (list = bru4.A0F) == null) {
                list = C17700kr.A00;
            }
            if (AbstractC22357AkI.A0P(dwx3.A06).A1F(dwx3.A02)) {
                Long lValueOf = null;
                if ((bru4 == null || (str = bru4.A0E) == null || str.length() == 0) && !list.isEmpty()) {
                    if (bru4 != null && (threadKey2 = bru4.A07) != null) {
                        lValueOf = Long.valueOf(threadKey2.A02);
                    }
                    C27840D9e c27840D9e = c23109AxG2.A05;
                    synchronized (c27840D9e) {
                        listA0m = AbstractC12100Xa.A0m(c27840D9e.A08);
                    }
                    if (AbstractC12100Xa.A15(listA0m, lValueOf)) {
                        return;
                    }
                    EBH ebh = dwx3.A0D;
                    OverrideQuickReplyEvent overrideQuickReplyEvent = new OverrideQuickReplyEvent();
                    overrideQuickReplyEvent.A01 = list;
                    overrideQuickReplyEvent.A00 = "OverrideQuickReplyEvent";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ebh.ARc(overrideQuickReplyEvent);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(C23341B4m c23341B4m, C23938BRp c23938BRp) {
        LithoView lithoView;
        boolean z;
        BRU bru = c23938BRp.A02;
        if (bru == null || (lithoView = c23341B4m.A09) == null) {
            return;
        }
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23341B4m.A0i);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23341B4m.A0W);
        boolean z2 = A04(c23341B4m).A0E;
        C2ON c2onA01 = A01(c23341B4m);
        String strA02 = C27840D9e.A02(c23341B4m);
        Integer num = C0RG.A0C;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
        EnumC28021Bz enumC28021Bz = c23341B4m.A0H;
        if (enumC28021Bz != EnumC28021Bz.A09) {
            z = enumC28021Bz == EnumC28021Bz.A2e;
        }
        C27214Cqj c27214Cqj = new C27214Cqj(c23341B4m, bru, c23938BRp);
        C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
        AbstractC165617oR.A1V(num, 8, c27862DAxA0N);
        C24778BlH c24778BlH = new C24778BlH();
        c24778BlH.A01 = fbUserSessionA0C;
        c24778BlH.A05 = migColorSchemeA0o;
        c24778BlH.A09 = z2;
        c24778BlH.A00 = c2onA01;
        c24778BlH.A07 = strA02;
        c24778BlH.A04 = bru;
        c24778BlH.A06 = num;
        c24778BlH.A02 = c27214Cqj;
        c24778BlH.A03 = c27862DAxA0N;
        c24778BlH.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24778BlH);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        DN0.A00(this, 0);
        getChildFragmentManager().A1I(this.A0j, true);
    }

    @Override // p000X.AnonymousClass472
    public ThreadKey BIw() {
        return this.A0E;
    }

    @Override // p000X.AnonymousClass472
    public boolean BVE() {
        return false;
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        DWX dwx;
        if (!A04(this).A0E) {
            A06(this);
            if (C18N.A1X(C1CO.A05(AbstractC165607oQ.A0C(this.A0i)), 72340211484135958L) && ((dwx = this.A0D) == null || !dwx.A0F.get())) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        if (C18N.A1X(AbstractC22361AkM.A0a(this), 72340211480596991L)) {
            this.A0G = c4cp;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(1220759835);
        C24750yX.A0G(layoutInflater, 0);
        final Context contextRequireContext = requireContext();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            this.A07 = new C127495za(window, AbstractC22357AkI.A0O(this.A0Z).A08, false, false, false);
        }
        this.A0F = new C146176s7();
        this.A0A = new LithoView(contextRequireContext, (AttributeSet) null);
        this.A0L = new LithoView(contextRequireContext, (AttributeSet) null);
        Bundle bundle2 = this.mArguments;
        ThreadKey threadKey = (ThreadKey) AbstractC22359AkK.A0x(bundle2 != null ? bundle2.getParcelable("ai_ugc_immersive_preview_bot_id") : null);
        if (threadKey != null) {
            A04(this).A0E = true;
        }
        Bundle bundle3 = this.mArguments;
        Long lA0j = bundle3 != null ? AbstractC22356AkH.A0j(bundle3, "ai_ugc_immersive_activity_id") : null;
        Bundle bundle4 = this.mArguments;
        Serializable serializable = bundle4 != null ? bundle4.getSerializable("ai_ugc_immersive_ai_thread_view_source") : null;
        this.A0H = serializable instanceof EnumC28021Bz ? (EnumC28021Bz) serializable : null;
        this.A0I = new C137236bs(contextRequireContext);
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A0i);
        C24750yX.A0G(fbUserSessionA0C, 1);
        C26138CTl c26138CTl = new C26138CTl();
        c26138CTl.A00 = fbUserSessionA0C;
        c26138CTl.A03 = C9Xt.A04.A00();
        AK8 ak8 = new AK8();
        ak8.A00 = true;
        ak8.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26138CTl.A01 = new C74W(ak8);
        c26138CTl.A02 = DXY.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0N = c26138CTl;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e005c, viewGroup, false);
        AbstractC22364AkP.A0q(viewInflate, this.A0W.A00);
        this.A01 = viewGroup;
        this.A04 = new C51553OvL();
        C137236bs c137236bs = this.A0I;
        String str = "composerContext";
        if (c137236bs != null) {
            C23109AxG c23109AxGA04 = A04(this);
            RecyclerView recyclerView = this.A05;
            C26138CTl c26138CTl2 = this.A0N;
            if (c26138CTl2 == null) {
                str = "aiBotVoiceButtonRailFactory";
            } else {
                C27263Crb c27263Crb = this.A0e;
                C18O.A1N(c23109AxGA04, 2, c27263Crb);
                CUR cur = new CUR();
                cur.A04 = c137236bs;
                cur.A02 = c23109AxGA04;
                cur.A00 = recyclerView;
                cur.A03 = c26138CTl2;
                cur.A01 = c27263Crb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0M = cur;
                RecyclerView recyclerView2 = (RecyclerView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b00db);
                this.A05 = recyclerView2;
                if (recyclerView2 != null) {
                    recyclerView2.A1G(new LinearLayoutManager(contextRequireContext) { // from class: com.facebook.messaging.aibot.botpicker.ugcbot.immersive.AiBotImmersivePickerWithPreviewFragment$onCreateView$2
                        @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
                        public boolean A1n() {
                            return false;
                        }
                    });
                }
                if (C18N.A1X(AbstractC22361AkM.A0a(this), 72340211484267031L) && !A04(this).A0E) {
                    C29682Dwb c29682DwbA01 = C29682Dwb.A01(this, 39);
                    C23039Avs c23039Avs = new C23039Avs();
                    c23039Avs.A00 = c29682DwbA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = new GestureDetector(contextRequireContext, c23039Avs);
                }
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(this.A0i);
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
                CUR cur2 = this.A0M;
                if (cur2 == null) {
                    str = "dataBridge";
                } else {
                    C2ON c2onA01 = A01(this);
                    C24750yX.A0G(fbUserSessionA0C2, 2);
                    C23181AyZ c23181AyZ = new C23181AyZ();
                    c23181AyZ.A00 = contextRequireContext;
                    c23181AyZ.A03 = fbUserSessionA0C2;
                    c23181AyZ.A01 = c0x0A0C;
                    c23181AyZ.A05 = cur2;
                    c23181AyZ.A02 = c2onA01;
                    c23181AyZ.A04 = this;
                    c23181AyZ.A06 = AnonymousClass001.A0t();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0B = c23181AyZ;
                    RecyclerView recyclerView3 = this.A05;
                    if (recyclerView3 != null) {
                        recyclerView3.A19(c23181AyZ);
                    }
                    RecyclerView recyclerView4 = this.A05;
                    if (recyclerView4 != null) {
                        recyclerView4.A1E(new C23189Ayh());
                    }
                    C51553OvL c51553OvL = new C51553OvL();
                    this.A04 = c51553OvL;
                    c51553OvL.A04(null);
                    RecyclerView recyclerView5 = this.A05;
                    if (recyclerView5 != null) {
                        recyclerView5.A1J(new C22862Asu(this, 3));
                    }
                    C51553OvL c51553OvL2 = this.A04;
                    if (c51553OvL2 == null) {
                        str = "snapHelper";
                    } else {
                        c51553OvL2.A04(this.A05);
                        RecyclerView recyclerView6 = this.A05;
                        if (recyclerView6 != null) {
                            recyclerView6.A16.add(new DH0(this, 0));
                        }
                        LithoView lithoView = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0cc4);
                        this.A0A = lithoView;
                        if (lithoView != null) {
                            lithoView.A11(new C25146BrD());
                        }
                        this.A09 = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b00da);
                        this.A02 = (FrameLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b00d8);
                        A04(this).A03(getViewLifecycleOwner(), threadKey, lA0j, true);
                        this.A03 = (FrameLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b00dc);
                        if (AbstractC26268Cad.A00(A01(this))) {
                            long jA06 = AbstractC22356AkH.A06();
                            int iA01 = AbstractC22356AkH.A01(AbstractC22357AkI.A0I(this), jA06);
                            FrameLayout frameLayout = this.A02;
                            if (frameLayout != null) {
                                frameLayout.setPadding(0, 0, 0, iA01);
                            }
                            FrameLayout frameLayout2 = this.A03;
                            if (frameLayout2 != null) {
                                frameLayout2.setPadding(0, 0, 0, iA01);
                            }
                            c27263Crb.A00 = AbstractC22356AkH.A01(AbstractC22352AkD.A0L(contextRequireContext), jA06);
                        }
                        ((C29321Iv) C273418w.A0D(this.A0V)).A05(5505032, (short) 2);
                        if (Build.VERSION.SDK_INT < 35) {
                            this.A0O = new C28173DOx(viewInflate, C29967E3i.A00(this, 33), E4S.A00);
                        }
                        C137236bs c137236bs2 = this.A0I;
                        if (c137236bs2 != null) {
                            C145196qB c145196qB = new C145196qB(c137236bs2);
                            c145196qB.addView(viewInflate);
                            C0DX.A08(1970525207, iA02);
                            return c145196qB;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1958452811);
        super.onDestroy();
        getChildFragmentManager().A1H(this.A0j);
        C0DX.A08(-205284701, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-348311668);
        super.onDestroyView();
        this.A05 = null;
        LithoView lithoView = this.A09;
        if (lithoView != null) {
            lithoView.A0y();
        }
        this.A09 = null;
        this.A01 = null;
        this.A0D = null;
        LithoView lithoView2 = this.A0A;
        if (lithoView2 != null) {
            lithoView2.A0y();
        }
        this.A0A = null;
        LithoView lithoView3 = this.A0L;
        if (lithoView3 != null) {
            lithoView3.A0y();
        }
        this.A0L = null;
        LithoView lithoView4 = this.A08;
        if (lithoView4 != null) {
            lithoView4.A0y();
        }
        this.A08 = null;
        C4CP c4cp = this.A0G;
        if (c4cp != null) {
            c4cp.D6h(0);
        }
        if (Build.VERSION.SDK_INT < 35) {
            C6HL.A03(this.A0c);
        } else {
            InterfaceC30082E7t interfaceC30082E7t = this.A0O;
            if (interfaceC30082E7t != null) {
                interfaceC30082E7t.destroy();
            }
            this.A0O = null;
        }
        C0DX.A08(346690327, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0086  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onHiddenChanged(boolean z) {
        C4CP c4cp;
        int i;
        DWX dwx;
        super.onHiddenChanged(z);
        if (z) {
            DWX dwx2 = this.A0D;
            if (dwx2 != null && dwx2.A0K) {
                dwx2.A0K = false;
                ((C43021uj) C273418w.A0D(dwx2.A09)).A04 = dwx2.A0K;
            }
            C4CP c4cp2 = this.A0G;
            if (c4cp2 != null) {
                c4cp2.D6h(0);
            }
        } else if (!C23109AxG.A00(this).A0A) {
            A06(this);
            if (C18N.A1X(C1CO.A05(AbstractC165607oQ.A0C(this.A0i)), 72340211485577757L)) {
                c4cp = this.A0G;
                if (c4cp != null) {
                    i = 8;
                    c4cp.D6h(i);
                }
                dwx = this.A0D;
                if (dwx != null) {
                }
            } else {
                c4cp = this.A0G;
                if (c4cp != null) {
                    i = 4;
                    c4cp.D6h(i);
                }
                dwx = this.A0D;
                if (dwx != null) {
                    dwx.A0K = true;
                    ((C43021uj) C273418w.A0D(dwx.A09)).A04 = dwx.A0K;
                    dwx.A0F.set(false);
                    dwx.A0G.set(false);
                }
            }
        }
        boolean z2 = !z;
        AbstractC58294T8f.A00 = z2;
        Iterator it = AbstractC58294T8f.A01.iterator();
        while (it.hasNext()) {
            ((C58343TAr) it.next()).A00.A00 = z2;
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws PackageManager.NameNotFoundException {
        ThreadKey threadKey;
        ThreadKey threadKey2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A06 = AbstractC44921yC.A00(view);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 14);
        BRU bru = C23109AxG.A00(this).A02;
        if (bru != null && (threadKey = bru.A07) != null && Long.valueOf(threadKey.A02) != null) {
            C23109AxG c23109AxGA04 = A04(this);
            BRU bru2 = ((C23938BRp) c23109AxGA04.A0D.getValue()).A02;
            if (bru2 != null && (threadKey2 = bru2.A07) != null) {
                long j = threadKey2.A02;
                C27840D9e c27840D9e = c23109AxGA04.A05;
                synchronized (c27840D9e) {
                    c27840D9e.A08.add(Long.valueOf(j));
                }
            }
            RecyclerView recyclerView = this.A05;
            if (recyclerView != null) {
                recyclerView.post(new RunnableC28572Dd0(this));
            }
        }
        requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), 0);
        C24750yX.A0C(C18N.A0v(AbstractC22361AkM.A0a(this), 72903161433227486L));
        AbstractC58294T8f.A00 = true;
        Iterator it = AbstractC58294T8f.A01.iterator();
        while (it.hasNext()) {
            ((C58343TAr) it.next()).A00.A00 = true;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            C6HL.A02(this.A0c);
            C6HL.A01(view, false);
        }
        C273418w.A0G(this.A0S);
        if (C18N.A1X(AbstractC93734aB.A0o(AbstractC165607oQ.A0C(this.A0i), 0), 72340211485643294L)) {
            AbstractC30195ECn.A00().A01(requireContext(), C2ON.A0W, AbstractC165607oQ.A0C(this.A0i));
        }
    }
}
