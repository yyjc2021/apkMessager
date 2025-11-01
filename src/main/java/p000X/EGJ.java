package p000X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.montageattribution.Entity;
import com.facebook.messaging.montage.model.montageattribution.EntityAtRange;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageActorInfo;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.model.montagemetadata.MontageStoryLocationData;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.quickreply.MontageViewerQuickRepliesOverlay;
import com.facebook.messaging.montage.viewer.reaction.MontageMessageReactionViewModel;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.montage.viewer.viewcontroller.model.MontageViewerPageFragmentModel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.tiles.UserTileView;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.widget.RoundedCornersFrameLayout;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMultimap;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EGJ extends C62082rd implements InterfaceC36391HQq, HQ5, C4Ib, CallerContextable {
    public static final String __redex_internal_original_name = "MontageViewerPageFragment";
    public int A00;
    public long A01;
    public long A02;
    public View A03;
    public View A04;
    public View A05;
    public View A06;
    public View A07;
    public LinearLayout A08;
    public LinearLayout A09;
    public ProgressBar A0A;
    public TextView A0B;
    public TextView A0C;
    public TextView A0D;
    public FbUserSession A0E;
    public DialogC39082Ift A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C30299EHe A0R;
    public MontageBucket A0S;
    public MontageCard A0T;
    public C27501CwE A0U;
    public MontageViewerFragment A0V;
    public EHU A0W;
    public C1278160i A0X;
    public GQE A0Y;
    public MontageViewerControlsContainer A0Z;
    public EIZ A0a;
    public EnumC143056mU A0b;
    public FhG A0c;
    public MontageProgressIndicatorView A0d;
    public MontageViewerQuickRepliesOverlay A0e;
    public C30295EHa A0f;
    public C30292EGw A0g;
    public C30296EHb A0h;
    public C30318EHz A0i;
    public C30313EHt A0j;
    public NavigationTrigger A0k;
    public UserTileView A0l;
    public C43961wV A0m;
    public C43961wV A0n;
    public C43961wV A0o;
    public C43961wV A0p;
    public String A0q;
    public String A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public int A14;
    public long A15;
    public long A16;
    public FrameLayout A17;
    public TextView A18;
    public ConstraintLayout A19;
    public MontageBucket A1A;
    public FwU A1B;
    public AbstractC34186GBk A1C;
    public AbstractC34186GBk A1D;
    public AbstractC34186GBk A1E;
    public AbstractC34186GBk A1F;
    public EI1 A1G;
    public InterfaceC165107nL A1H;
    public C43961wV A1I;
    public C43961wV A1J;
    public String A1K;
    public boolean A1L;
    public final C0M4 A1M;
    public final C0M4 A1b;
    public final C0M4 A1j;
    public final C0M4 A1m;
    public final C0M4 A1r;
    public final C0M4 A1s;
    public final C868442g A1t;
    public final EHP A1u;
    public final EHQ A1v;
    public final EHL A1w;
    public final EHM A1x;
    public final EHN A1y;
    public final EHO A1z;
    public final AbstractC34186GBk A21;
    public final InterfaceC36375HQa A22;
    public final C4A5 A23;
    public final MailboxCallback A24;
    public final boolean A28;
    public final C2Pl A2Q;
    public final C81423qG A2R;
    public final C30337EIt A2S;
    public final InterfaceC44296KuH A2T;
    public final AbstractC882749i A2V;
    public final C0M4 A2B = C271918d.A00(100783);
    public boolean A0v = false;
    public final EHF A20 = new EHF(this);
    public final InterfaceC30115E9b A2U = new EHG(this);
    public final Runnable A25 = new EHH(this);
    public final Runnable A26 = new EHJ(this);
    public final Runnable A27 = new EHI(this);
    public final C0M4 A2J = C271918d.A00(250);
    public final C0M4 A2M = C271918d.A00(49243);
    public final C0M4 A1O = AbstractC93744aC.A0H();
    public final C0M4 A1R = C271918d.A00(16396);
    public final C0M4 A1q = ECG.A0B();
    public final C0M4 A1h = C271818c.A00(16437);
    public final C0M4 A1N = C271818c.A00(16424);
    public final C0M4 A2C = new C27801Bb(this, 68048);
    public final C0M4 A2K = C271918d.A00(101135);
    public final C0M4 A2L = C271918d.A00(635);
    public final C0M4 A2N = C271918d.A00(251);
    public final C0M4 A2O = C271918d.A00(252);
    public final C0M4 A2P = C271918d.A00(253);
    public final C0M4 A1o = C271818c.A00(82004);
    public final C0M4 A1Q = AbstractC93744aC.A0G();
    public final C0M4 A1T = C271818c.A00(66230);
    public final C0M4 A1V = C271818c.A00(82986);
    public final C0M4 A2H = C271818c.A00(98519);
    public final C0M4 A1k = C271918d.A00(82488);
    public final C0M4 A2A = C271818c.A00(16710);
    public final C0M4 A1Y = ECF.A0V(this, 66203);
    public final C0M4 A29 = ECF.A0V(this, 101134);
    public final C0M4 A1W = C271818c.A00(66918);
    public final C0M4 A1i = C271818c.A00(65608);
    public final C0M4 A1l = C271818c.A00(3);
    public final C0M4 A1S = C271918d.A00(66272);
    public final C0M4 A2D = C271918d.A00(242);
    public final C0M4 A1p = new C27801Bb(this, 49494);
    public final C0M4 A1P = ECF.A0V(this, 65696);
    public final C0M4 A1Z = ECF.A0V(this, 99090);
    public final C0M4 A1U = ECF.A0V(this, 99527);
    public final C0M4 A2E = C271918d.A00(100264);
    public final C0M4 A1c = C271918d.A00(100821);
    public final C0M4 A1n = new C27801Bb(this, 65901);
    public final C0M4 A2I = C271918d.A00(101119);
    public final C0M4 A1a = C271918d.A00(100836);
    public final C0M4 A1g = ECF.A0V(this, 100784);
    public final C0M4 A2G = C271918d.A00(164228);
    public final C0M4 A1f = C271918d.A00(147882);
    public final C0M4 A2F = C271918d.A00(164227);
    public final C0M4 A1d = ECF.A0V(this, 49530);
    public final C0M4 A1X = C271918d.A00(101102);
    public final C0M4 A1e = C271918d.A00(101118);

    public EGJ() {
        C4A5 c4a5A03 = C1CO.A03();
        this.A23 = c4a5A03;
        this.A2Q = (C2Pl) C272118f.A01(98439);
        this.A2S = (C30337EIt) C272118f.A01(101140);
        this.A1M = C271818c.A00(16424);
        this.A2R = (C81423qG) C272118f.A01(98438);
        this.A1m = C271818c.A00(101113);
        this.A21 = new F1Q();
        this.A0r = "";
        this.A0t = false;
        this.A0z = false;
        this.A02 = Long.MAX_VALUE;
        this.A2V = new C30228EDz(this, 3);
        this.A1b = C271918d.A00(100813);
        this.A1j = C271918d.A00(101024);
        this.A28 = C18N.A1X(c4a5A03, 72341018929863019L);
        this.A2T = new EHK(this);
        this.A1w = new EHL(this);
        this.A1x = new EHM(this);
        this.A1y = new EHN(this);
        this.A1z = new EHO(this);
        this.A1u = new EHP(this);
        this.A1v = new EHQ(this);
        this.A24 = ECr.A00(this, 53);
        this.A22 = new EHR(this);
        this.A1r = C271918d.A00(98510);
        this.A1t = (C868442g) C272118f.A01(99625);
        this.A1s = C271918d.A00(100780);
    }

    public static int A01(EGJ egj) {
        C43961wV c43961wV = egj.A0p;
        if (c43961wV == null || !c43961wV.A05()) {
            return 0;
        }
        return ((MontageViewerReactionsComposerView) c43961wV.A01()).A02.getScrollX();
    }

    public static long A02(EGJ egj) {
        long jA0D;
        if (egj.A0T == null) {
            return 0L;
        }
        Object objA0A = A0A(egj);
        if (objA0A instanceof HSZ) {
            return ((HSZ) objA0A).BJf();
        }
        MontageCard montageCard = egj.A0T;
        long j = montageCard == null ? 0L : montageCard.A04;
        if (egj.A10) {
            jA0D = egj.A15;
        } else {
            if (!egj.A0q() || egj.A16 == 0) {
                return j;
            }
            jA0D = C18P.A0D(egj.A1O) - egj.A16;
        }
        return Math.max(0L, j - jA0D);
    }

    @NeverInline
    public static final Drawable A03(Context context) throws Resources.NotFoundException {
        Drawable drawable = context.getResources().getDrawable(C01892.fb_ic_chevron_right_filled_12);
        if (drawable == null) {
            return null;
        }
        drawable.setColorFilter(Integer.MAX_VALUE, PorterDuff.Mode.SRC_IN);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        return drawable;
    }

    public static C30280EGi A04(EGJ egj) {
        C0M4 c0m4 = egj.A0J;
        Preconditions.checkNotNull(c0m4);
        return (C30280EGi) c0m4.get();
    }

    public static MontageActorInfo A05(EGJ egj) {
        ImmutableList immutableList;
        MontageMetadata montageMetadata;
        MontageBucket montageBucket = egj.A0S;
        if (montageBucket == null || (immutableList = montageBucket.A03) == null || immutableList.isEmpty() || (montageMetadata = ((MontageCard) C18N.A0p(egj.A0S.A03)).A0A) == null) {
            return null;
        }
        return montageMetadata.A04;
    }

    /* JADX WARN: Finally extract failed */
    private AbstractC34186GBk A06() {
        AbstractC34186GBk abstractC34186GBk = this.A1C;
        if (abstractC34186GBk != null) {
            return abstractC34186GBk;
        }
        C4MP c4mp = (C4MP) this.A2L.get();
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSession = this.A0E;
        Preconditions.checkNotNull(fbUserSession);
        InterfaceC165107nL interfaceC165107nLA0C = A0C(this);
        ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b112b);
        AbstractC272018e.A0F(c4mp);
        try {
            final F1R f1r = new F1R();
            f1r.A07 = C271918d.A00(101139);
            f1r.A06 = C271918d.A00(69455);
            Executor executor = (Executor) C272118f.A01(16440);
            C177868Xh c177868Xh = (C177868Xh) C272118f.A01(66530);
            f1r.A0B = this;
            f1r.A00 = contextRequireContext;
            f1r.A03 = fbUserSession;
            f1r.A0C = this;
            f1r.A0E = interfaceC165107nLA0C;
            f1r.A01 = contextRequireContext.getResources();
            f1r.A0F = C43961wV.A00(viewStub);
            f1r.A0G = executor;
            f1r.A0D = c177868Xh;
            f1r.A04 = CallerContext.A0A(F1R.class, "photo_status_thread_view", "photo_status_thread_view");
            f1r.A0A = new InterfaceC36298HMz() { // from class: X.GmU
                @Override // p000X.InterfaceC36298HMz
                public final void CGi() {
                    F1R.A01(f1r);
                }
            };
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A1C = f1r;
            return f1r;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    private AbstractC34186GBk A07() {
        AbstractC34186GBk ei3 = this.A1D;
        if (ei3 == null) {
            C4MP c4mp = (C4MP) this.A2N.get();
            FbUserSession fbUserSession = this.A0E;
            if (fbUserSession == null) {
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            }
            ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1559);
            AbstractC272018e.A0F(c4mp);
            try {
                ei3 = new EI3(viewStub, fbUserSession, this, this);
                AbstractC272018e.A0D();
                this.A1D = ei3;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return ei3;
    }

    private AbstractC34186GBk A08() {
        AbstractC34186GBk ei4 = this.A1E;
        if (ei4 == null) {
            C4MP c4mp = (C4MP) this.A2O.get();
            FbUserSession fbUserSession = this.A0E;
            if (fbUserSession == null) {
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            }
            ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b168e);
            AbstractC272018e.A0F(c4mp);
            try {
                ei4 = new EI4(viewStub, fbUserSession, this, this);
                AbstractC272018e.A0D();
                this.A1E = ei4;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return ei4;
    }

    private AbstractC34186GBk A09() {
        AbstractC34186GBk abstractC34186GBk = this.A1F;
        if (abstractC34186GBk != null) {
            return abstractC34186GBk;
        }
        this.A1m.get();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341474196331460L);
        C4MP c4mp = (C4MP) this.A2P.get();
        Context contextRequireContext = requireContext();
        InterfaceC165107nL interfaceC165107nLA0C = A0C(this);
        ViewStub viewStub = (ViewStub) AbstractC07540Bh.A02(this.mView, R.id._name_removed__res_0x7f0b182c);
        FbUserSession fbUserSession2 = this.A0E;
        PlayerOrigin playerOrigin = zAc4 ? PlayerOrigin.A0M : PlayerOrigin.A0N;
        boolean z = AbstractC30282EGl.A00(this.mArguments);
        AbstractC30282EGl.A00(this.mArguments);
        EI5 ei5 = new EI5(playerOrigin, z, A0r());
        AbstractC272018e.A0F(c4mp);
        try {
            EI6 ei6 = new EI6(contextRequireContext, viewStub, fbUserSession2, this, ei5, this, interfaceC165107nLA0C);
            AbstractC272018e.A0D();
            this.A1F = ei6;
            return ei6;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static AbstractC34186GBk A0A(EGJ egj) {
        MontageCard montageCard = egj.A0T;
        if (montageCard == null) {
            Preconditions.checkNotNull(montageCard);
            throw C0RU.createAndThrow();
        }
        int iOrdinal = montageCard.A07.ordinal();
        if (iOrdinal == 0) {
            return egj.A0v ? egj.A06() : egj.A21;
        }
        if (iOrdinal == 2) {
            return egj.A09();
        }
        if (iOrdinal == 3) {
            return egj.A07();
        }
        if (iOrdinal == 4) {
            return egj.A08();
        }
        throw AnonymousClass001.A0L("Unsupported content type");
    }

    private EI1 A0B() {
        EI1 ei1 = this.A1G;
        if (ei1 != null) {
            return ei1;
        }
        this.A2K.get();
        FbUserSession fbUserSession = this.A0E;
        if (fbUserSession == null) {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        EI1 ei12 = new EI1(fbUserSession, requireContext());
        this.A1G = ei12;
        return ei12;
    }

    public static InterfaceC165107nL A0C(EGJ egj) {
        InterfaceC165107nL interfaceC165107nL = egj.A1H;
        if (interfaceC165107nL != null) {
            return interfaceC165107nL;
        }
        InterfaceC165107nL interfaceC165107nLA01 = ((C51p) egj.A2M.get()).A01(egj);
        egj.A1H = interfaceC165107nLA01;
        return interfaceC165107nLA01;
    }

    public static Double A0D(AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A05("entry_point", 1);
        abstractC09640Lv.A03("request_multi_phase_image", false);
        abstractC09640Lv.A03("multi_phase_high_res_image", false);
        abstractC09640Lv.A05("load_category", 0);
        abstractC09640Lv.A05(AbstractC50862Ofx.A00(224), 0);
        Double dValueOf = Double.valueOf(-1.0d);
        abstractC09640Lv.A04("content_load_start_time", dValueOf);
        abstractC09640Lv.A04("media_load_start_time", dValueOf);
        abstractC09640Lv.A04("media_load_end_time", dValueOf);
        abstractC09640Lv.A04("primary_model_fetcher_start_time", dValueOf);
        abstractC09640Lv.A04("primary_model_fetcher_end_time", dValueOf);
        abstractC09640Lv.A04("secondary_model_fetcher_start_time", dValueOf);
        abstractC09640Lv.A04("secondary_model_fetcher_end_time", dValueOf);
        abstractC09640Lv.A04("media_model_fetcher_start_time", dValueOf);
        abstractC09640Lv.A04("media_model_fetcher_end_time", dValueOf);
        return dValueOf;
    }

    private String A0E(Bundle bundle) {
        long j;
        if (bundle != null) {
            String str = this.A1K;
            if (str != null) {
                return str;
            }
            MontageBucket montageBucket = (MontageBucket) bundle.getParcelable("montage_message_info");
            if (montageBucket != null) {
                j = montageBucket.A01.A00;
            } else {
                MontageCard montageCard = (MontageCard) bundle.getParcelable("archived_messages");
                if (montageCard != null) {
                    j = montageCard.A03;
                }
            }
            String strValueOf = String.valueOf(j);
            this.A1K = strValueOf;
            return strValueOf;
        }
        return null;
    }

    public static String A0F(EGJ egj) {
        User userA00;
        MontageActorInfo montageActorInfo;
        MontageBucket montageBucket = egj.A0S;
        if (montageBucket == null || ECF.A0r(montageBucket) == null) {
            return null;
        }
        egj.A2E.get();
        FbUserSession fbUserSession = egj.A0E;
        Preconditions.checkNotNull(fbUserSession);
        MontageCard montageCardA0r = ECF.A0r(egj.A0S);
        C24750yX.A0G(montageCardA0r, 1);
        MontageMetadata montageMetadata = montageCardA0r.A0A;
        if (montageMetadata != null && (montageActorInfo = montageMetadata.A04) != null) {
            return montageActorInfo.A03;
        }
        C24750yX.A0F(fbUserSession);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65744);
        MontageUser montageUser = montageCardA0r.A08;
        if (montageUser == null || (userA00 = ((C48332Ba) C273418w.A0D(c273418wA02)).A00(montageUser.A01)) == null) {
            return null;
        }
        return userA00.A0a.firstName;
    }

    private void A0G() {
        C0M4 c0m4;
        if (getContext() == null || (c0m4 = this.A1R) == null || c0m4.get() == null) {
            return;
        }
        AbstractC93734aB.A0I(c0m4).removeCallbacks(this.A25);
    }

    private void A0H() {
        EI1 ei1;
        MontageCard montageCard = this.A0T;
        if (montageCard == null) {
            Preconditions.checkNotNull(montageCard);
            throw C0RU.createAndThrow();
        }
        if (!A1j() || this.A0S == null) {
            return;
        }
        EI1 ei1A0B = A0B();
        if (ei1A0B.A03 == null || !ei1A0B.A04() || (ei1 = this.A1G) == null) {
            return;
        }
        FbUserSession fbUserSession = this.A0E;
        Preconditions.checkNotNull(fbUserSession);
        MontageCard montageCard2 = this.A0T;
        MontageBucket montageBucket = this.A0S;
        int i = ((EJW) this.A29.get()).A00;
        MontageBucket montageBucket2 = this.A0S;
        int i2 = montageBucket2 != null ? montageBucket2.A00 : -1;
        C24750yX.A0I(fbUserSession, montageCard2);
        EI1.A01(fbUserSession, montageBucket, ei1, montageCard2.A0D, montageCard2.A03(), montageCard2.A04(), montageCard2.A0G, i, i2);
    }

    private void A0I() {
        FhG fhG;
        if (this.A1L || (fhG = this.A0c) == null || !this.A0y || !this.A0x) {
            return;
        }
        if (this.A01 <= 0) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        fhG.A07(this, C18P.A0D(this.A1O) - this.A01);
        this.A1L = true;
    }

    private void A0J() {
        MontageCard montageCard = this.A0T;
        if (montageCard == null) {
            Preconditions.checkNotNull(montageCard);
            throw C0RU.createAndThrow();
        }
        if (A1j() && montageCard.A02 == 3) {
            this.A1J.A04();
            return;
        }
        C43961wV c43961wV = this.A1J;
        if (c43961wV.A05()) {
            c43961wV.A01().setVisibility(4);
        }
    }

    private void A0K() {
        if (!A1k() || this.A0y) {
            return;
        }
        A0k(this);
        this.A0y = true;
        this.A01 = C18P.A0D(this.A1O);
        A0I();
        A0n(this);
    }

    private void A0L() {
        String str;
        MontageCard montageCard = this.A0T;
        if (montageCard == null || (str = montageCard.A0G) == null || str.startsWith("sent")) {
            return;
        }
        C0M4 c0m4 = this.A2C;
        c0m4.get();
        if (C6GH.A03(this.A0T)) {
            EJW ejw = (EJW) this.A29.get();
            EJX ejx = new EJX(str);
            FbUserSession fbUserSession = this.A0E;
            C24750yX.A0G(fbUserSession, 1);
            ejw.A04();
            String str2 = ejx.A00;
            if (AbstractC18140lj.A0d(str2, "sent", false)) {
                return;
            }
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("story_id", str2);
            graphQlQueryParamSetA0U.A04("include_participants", false);
            C84783ws c84783ws = new C84783ws(C30353EJl.class, null, "FollowerSeenCountQuery", null, "fbandroid", null, -1853566911, 0, 3964367243L, 3964367243L, false, true);
            AbstractC22362AkN.A1K(graphQlQueryParamSetA0U, c84783ws);
            C84793wt c84793wtA07 = AbstractC22354AkF.A07(c84783ws);
            C95214d3 c95214d3 = ejw.A04;
            String strA0Z = AbstractC10760Rg.A0Z("MontageViewerFollowerSeenCountFetch", str2);
            AbstractC93734aB.A1N(c84793wtA07, 1567251216773138L);
            c95214d3.A09(fbUserSession, C34860Ggb.A00, new C34867Ggi(1, ejx, fbUserSession, ejw, this), c84793wtA07, strA0Z, ejw.A08);
            return;
        }
        if (A1j() && this.A0E != null) {
            EJW ejw2 = (EJW) this.A29.get();
            EJX ejx2 = new EJX(str);
            FbUserSession fbUserSession2 = this.A0E;
            C24750yX.A0G(fbUserSession2, 1);
            ejw2.A04();
            EJW.A02(fbUserSession2, this, ejx2, ejw2);
            String str3 = ejx2.A00;
            if (AbstractC18140lj.A0d(str3, "sent", false)) {
                return;
            }
            C06T c06tA02 = GraphQlCallInput.A02.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str3, "story_id");
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
            graphQlQueryParamSetA0E.A04("include_participants", false);
            C85253y2 c85253y2 = new C85253y2(C31145Ehn.class, "FollowerSeenCount", "montage_message_follower_read_subscribe", -1515365864, 1297670676L, 1297670676L);
            AbstractC22362AkN.A1K(graphQlQueryParamSetA0E, c85253y2);
            ejw2.A01 = ((LAK) AbstractC93754aD.A0m(ejw2.A05, fbUserSession2, 131277)).A00(C84793wt.A00(c85253y2), null, new C30357EJp(11, fbUserSession2, ejw2, ejx2, this));
            return;
        }
        c0m4.get();
        if (!C6GH.A04(this.A0T)) {
            c0m4.get();
            MontageCard montageCard2 = this.A0T;
            C24750yX.A0G(montageCard2, 0);
            ImmutableList immutableListA03 = montageCard2.A03();
            if (AbstractC165607oQ.A1a(immutableListA03)) {
                return;
            }
            C4GG c4ggA0e = C18N.A0e(immutableListA03);
            while (c4ggA0e.hasNext()) {
                if (((MontageFeedbackOverlay) c4ggA0e.next()).A0C != null) {
                }
            }
            return;
        }
        if (this.A0E != null) {
            EJW ejw3 = (EJW) this.A29.get();
            EJX ejx3 = new EJX(str);
            FbUserSession fbUserSession3 = this.A0E;
            C24750yX.A0G(fbUserSession3, 1);
            ejw3.A04();
            EJW.A02(fbUserSession3, this, ejx3, ejw3);
        }
    }

    private void A0M() {
        C0M4 c0m4 = this.A1R;
        AbstractC93734aB.A0I(c0m4).removeCallbacks(this.A27);
        AbstractC93734aB.A0I(c0m4).post(this.A26);
    }

    private void A0N() throws NumberFormatException {
        MontageStoryLocationData montageStoryLocationData;
        String str;
        View view;
        int i;
        String str2;
        MontageMusicSticker montageMusicSticker;
        MessengerStoryViewerLoggerData messengerStoryViewerLoggerData;
        Object next;
        Entity entity;
        String str3;
        int iA04;
        TextView textView;
        Context contextRequireContext;
        MontageCard montageCard = this.A0T;
        if (montageCard != null) {
            String str4 = montageCard.A0J;
            if (EIF.A01(str4) && A1j()) {
                A0O();
                this.A0B.setText(getString(2132027308));
                iA04 = ((C45761zk) this.A2A.get()).A04(EnumC34131dQ.A0J);
                if (getContext() == null) {
                    return;
                }
                textView = this.A0B;
                contextRequireContext = getContext();
            } else {
                if (!EIF.A00(str4)) {
                    MontageAttributionData montageAttributionData = montageCard.A09;
                    if (montageAttributionData != null && (str2 = montageAttributionData.A02) != null && !str2.isEmpty()) {
                        this.A0m.A04();
                        ((LithoView) this.A0m.A01()).A10(new C22640Ap2(this.A0E, montageAttributionData, ECF.A0v(this.A1Y), this.A0B.getCurrentTextColor()));
                        A0O();
                        this.A0B.setText(str2);
                        C0M4 c0m4 = this.A1a;
                        c0m4.get();
                        if ("assets_DO_NOT_HARDCODE/facebook_icons/smart-glasses_filled_12_fds-white".equals(C30341EIy.A00(montageAttributionData))) {
                            MontageCard montageCard2 = this.A0T;
                            String str5 = montageCard2.A0G;
                            ImmutableList immutableListA01 = montageCard2.A01();
                            String str6 = immutableListA01.size() == 1 ? ECF.A0j(immutableListA01, 0).A0K : "";
                            MontageUser montageUser = this.A0T.A08;
                            MessengerStoryViewerLoggerData messengerStoryViewerLoggerData2 = new MessengerStoryViewerLoggerData(EnumC143056mU.A0Y, C18O.A0c(str6), C18O.A0c(str5), null, Long.parseLong(montageUser != null ? montageUser.A01.f3830id : ""), false);
                            C30341EIy c30341EIy = (C30341EIy) c0m4.get();
                            FbUserSession fbUserSession = this.A0E;
                            Preconditions.checkNotNull(fbUserSession);
                            c30341EIy.A03(requireContext(), this.A08, this.A0B, fbUserSession, messengerStoryViewerLoggerData2, null, montageAttributionData, this.A0U, this.A23, Long.toString(this.A0T.A03));
                        } else {
                            c0m4.get();
                            ImmutableList immutableList = montageAttributionData.A01;
                            String str7 = null;
                            if (immutableList != null) {
                                Iterator it = AnonymousClass001.A0v(immutableList).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                    Entity entity2 = ((EntityAtRange) next).A02;
                                    if (entity2 != null && (str3 = entity2.A00) != null && str3.length() != 0) {
                                        break;
                                    }
                                }
                                EntityAtRange entityAtRange = (EntityAtRange) next;
                                if (entityAtRange != null && (entity = entityAtRange.A02) != null) {
                                    str7 = entity.A00;
                                }
                            }
                            if ("AI_READY_MADE_CONTENT".equals(str7)) {
                                this.A1X.get();
                                FbUserSession fbUserSession2 = this.A0E;
                                Preconditions.checkNotNull(fbUserSession2);
                                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72340400454570879L)) {
                                    this.A0B.setCompoundDrawables(null, null, A03(requireContext()), null);
                                    ViewOnClickListenerC34510Gai.A01(this.A0B, this, 68);
                                    if (this.A08 != null && C18N.A1X(this.A23, 72341633110121824L)) {
                                        ViewOnClickListenerC34510Gai.A01(this.A08, this, 72);
                                    }
                                }
                            } else {
                                Iterator<E> it2 = this.A0T.A03().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        montageMusicSticker = null;
                                        break;
                                    } else {
                                        montageMusicSticker = ((MontageFeedbackOverlay) it2.next()).A08;
                                        if (montageMusicSticker != null) {
                                            break;
                                        }
                                    }
                                }
                                C30341EIy c30341EIy2 = (C30341EIy) c0m4.get();
                                FbUserSession fbUserSession3 = this.A0E;
                                if (fbUserSession3 == null) {
                                    Preconditions.checkNotNull(fbUserSession3);
                                    throw C0RU.createAndThrow();
                                }
                                TextView textView2 = this.A0B;
                                LinearLayout linearLayout = this.A08;
                                C4A5 c4a5 = this.A23;
                                Context contextRequireContext2 = requireContext();
                                String string = Long.toString(this.A0T.A03);
                                MontageBucket montageBucket = this.A0S;
                                if (montageBucket == null || ECF.A0r(montageBucket) == null || this.A0E == null) {
                                    messengerStoryViewerLoggerData = null;
                                } else {
                                    long j = Long.parseLong(ECF.A0r(this.A0S).A0G);
                                    long jA01 = AbstractC76803hP.A01(this.A0E);
                                    EnumC143056mU enumC143056mU = this.A0b;
                                    if (enumC143056mU == null) {
                                        enumC143056mU = EnumC143056mU.A0X;
                                    }
                                    messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(enumC143056mU, Long.valueOf(j), null, null, jA01, false);
                                }
                                if (c30341EIy2.A03(contextRequireContext2, linearLayout, textView2, fbUserSession3, messengerStoryViewerLoggerData, montageMusicSticker, montageAttributionData, this.A0U, c4a5, string)) {
                                    this.A0B.setCompoundDrawables(null, null, A03(requireContext()), null);
                                }
                            }
                        }
                    }
                    MontageMetadata montageMetadata = this.A0T.A0A;
                    if (montageMetadata == null || (montageStoryLocationData = montageMetadata.A05) == null || (str = montageStoryLocationData.A04) == null || str.isEmpty()) {
                        return;
                    }
                    if (this.A0B.getVisibility() == 0) {
                        this.A18.setVisibility(0);
                        this.A18.setText(str);
                        view = this.A18;
                        i = 34;
                    } else {
                        A0O();
                        this.A0B.setText(str);
                        ViewOnClickListenerC34508Gag.A00(this.A0B, this, montageStoryLocationData, 35);
                        if (this.A08 == null || !C18N.A1X(this.A23, 72341633110121824L)) {
                            return;
                        }
                        view = this.A08;
                        i = 36;
                    }
                    ViewOnClickListenerC34508Gag.A00(view, this, montageStoryLocationData, i);
                    return;
                }
                A0O();
                this.A0B.setText(getString(2132027286));
                iA04 = ((C45761zk) this.A2A.get()).A04(EnumC34131dQ.A0N);
                textView = this.A0B;
                contextRequireContext = requireContext();
            }
            C24750yX.A0G(contextRequireContext, 2);
            Drawable drawable = contextRequireContext.getDrawable(iA04);
            C24750yX.A0F(drawable);
            drawable.setColorFilter(Integer.MAX_VALUE, PorterDuff.Mode.SRC_IN);
            drawable.setBounds(0, 0, 48, 48);
            textView.setCompoundDrawables(drawable, null, null, null);
        }
    }

    @NeverInline
    private void A0O() {
        LinearLayout linearLayout = this.A08;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        TextView textView = this.A0B;
        if (textView != null) {
            textView.setVisibility(0);
        }
        this.A19.setPadding(0, AbstractC93744aC.A05(this).getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), 0, 0);
    }

    private void A0P(long j) {
        A0Z(this);
        this.A0d.A07(j);
        C273418w c273418w = this.A2S.A00;
        C273418w.A0C(c273418w).markerAnnotate(13248089, "marker_end_reason", "progress_indicator_start");
        C273418w.A0C(c273418w).markerEnd(13248089, (short) 2);
    }

    public static void A0Q(View view, EGJ egj, String str) {
        int iA00 = ((C22620Aog) egj.A1k.get()).A00(str);
        Rect rect = new Rect();
        if (view != null) {
            view.getGlobalVisibleRect(rect);
        }
        UserKey userKey = (UserKey) egj.A1S.get();
        if (view == null) {
            rect = null;
        }
        ((MontageViewerReactionsOverlayView) egj.A0o.A01()).A0U(new MontageMessageReactionViewModel(rect, userKey, str, iA00, 0));
        egj.A0o.A04();
    }

    public static void A0R(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, AbstractC09640Lv abstractC09640Lv3, AbstractC09640Lv abstractC09640Lv4, C62112rg c62112rg) {
        c62112rg.A7h(abstractC09640Lv, "message");
        c62112rg.A7h(abstractC09640Lv2, "story");
        c62112rg.A7h(abstractC09640Lv3, "mediaload");
        c62112rg.A7h(abstractC09640Lv4, "media_info");
        c62112rg.Beo();
    }

    public static void A0X(EnumC34131dQ enumC34131dQ, EGJ egj, FFv fFv, String str, int i) {
        int iA04 = ((C45761zk) egj.A2A.get()).A04(enumC34131dQ);
        MenuItemC42184Jz3 menuItemC42184Jz3A0M = fFv.A0M(fFv, str, i, 0);
        fFv.A0O(menuItemC42184Jz3A0M);
        menuItemC42184Jz3A0M.A02(iA04);
    }

    public static void A0Y(C6HV c6hv, EGJ egj) {
        AbstractC10200Or.A09(egj.requireContext(), MontageComposerActivity.A1A(egj.requireContext(), AbstractC147896v0.A02(egj.requireContext(), (C81463qK) AbstractC272018e.A05(83179), C6HZ.A04, c6hv), NavigationTrigger.A03("messenger_montage_viewer")));
    }

    @NeverInline
    public static void A0Z(EGJ egj) {
        MontageCard montageCard = egj.A0T;
        if (montageCard != null) {
            return;
        }
        Preconditions.checkNotNull(montageCard);
        throw C0RU.createAndThrow();
    }

    public static void A0a(EGJ egj) {
        Activity activityA00;
        Window window;
        C0M4 c0m4 = egj.A1P;
        if (((HRJ) c0m4.get()).BXM()) {
            C6W0 c6w0 = ((C135276Vx) ((HRJ) c0m4.get())).A06;
            FeedbackReportFragment feedbackReportFragment = c6w0.A00;
            if (feedbackReportFragment != null) {
                feedbackReportFragment.A0z();
            }
            c6w0.A00 = null;
            if (!AbstractC30282EGl.A01(egj) || (activityA00 = AbstractC460220k.A00(egj.requireContext())) == null || (window = activityA00.getWindow()) == null) {
                return;
            }
            window.setStatusBarColor(0);
        }
    }

    public static void A0b(EGJ egj) {
        ImmutableCollection immutableCollectionAWR;
        if (C18N.A1X(C1CO.A05(egj.A0E), 72340842837120977L)) {
            if (!(!egj.A1j())) {
                return;
            }
        } else if (!egj.A1k() || egj.A1j()) {
            return;
        }
        C43961wV c43961wV = egj.A0p;
        if (c43961wV == null || !c43961wV.A06()) {
            return;
        }
        ImmutableList immutableListA01 = ((C22620Aog) egj.A1k.get()).A01();
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        if (egj.A0T != null) {
            C0M4 c0m4 = egj.A0N;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            ImmutableMultimap immutableMultimapA00 = ((EIJ) c0m4.get()).A00(egj.A0T);
            if (immutableMultimapA00 != null && (immutableCollectionAWR = immutableMultimapA00.AWR(egj.A1S.get())) != null) {
                C4GG it = immutableCollectionAWR.iterator();
                while (it.hasNext()) {
                    linkedHashSetA1B.add(((MontageMessageReaction) it.next()).A02);
                }
            }
        }
        ECG.A0W(egj).A0W(immutableListA01, linkedHashSetA1B);
    }

    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0c(EGJ egj) {
        MontageCard montageCard;
        C0M4 c0m4;
        String strA0m;
        ImmutableList immutableListA1K;
        int size;
        int i;
        ImmutableList immutableListA1K2;
        if (!egj.A0v || (montageCard = egj.A0T) == null) {
            return;
        }
        ImmutableList immutableListA03 = montageCard.A03();
        if (immutableListA03 != null && !immutableListA03.isEmpty()) {
            egj.A2C.get();
            if (C6GH.A04(egj.A0T) && egj.A0E != null) {
                EIG eigA0m = ((HTL) egj.A2D.get()).A0m(egj.A0E, egj.A0T);
                ImmutableList immutableListAoa = eigA0m.Aoa();
                C24750yX.A0C(immutableListAoa);
                EJK ejk = (EJK) AbstractC33169Fl6.A00(immutableListAoa, "StoryOverlayPollSticker").get(0);
                C24750yX.A0G(ejk, 0);
                C58462jc c58462jcA0w = ejk.A0w();
                if (c58462jcA0w == null || ejk.BOS() == null || (strA0m = c58462jcA0w.A0m()) == null || strA0m.length() == 0) {
                    return;
                }
                String strA0x = ejk.A0x();
                if (strA0x != null) {
                    int iHashCode = strA0x.hashCode();
                    if (iHashCode != -405921061) {
                        if (iHashCode != -392708595) {
                            if (iHashCode != 405882748 || !strA0x.equals("TWO_OPTION_COMBINED")) {
                                return;
                            }
                        } else {
                            if (!strA0x.equals("FIVE_OPTION_STAR_RATING") || (immutableListA1K2 = c58462jcA0w.A1K(-892168674, 333599975)) == null) {
                                return;
                            }
                            size = immutableListA1K2.size();
                            i = 5;
                            if (size != i) {
                                return;
                            }
                        }
                    } else if (!strA0x.equals("IG_TWO_OPTION_COMBINED")) {
                        return;
                    }
                    ImmutableList immutableListA1K3 = c58462jcA0w.A1K(-892168674, 333599975);
                    if (immutableListA1K3 == null) {
                        return;
                    }
                    size = immutableListA1K3.size();
                    i = 2;
                    if (size != i) {
                    }
                }
                if (!"TWO_OPTION_COMBINED".equals(strA0x) || (immutableListA1K = c58462jcA0w.A1K(-892168674, 333599975)) == null) {
                    return;
                }
                if (!(immutableListA1K instanceof Collection) || !immutableListA1K.isEmpty()) {
                    Iterator<E> it = immutableListA1K.iterator();
                    while (it.hasNext()) {
                        String strA0k = AbstractC93734aB.A0V(it).A0k();
                        if (strA0k == null || strA0k.length() == 0) {
                            return;
                        }
                    }
                }
                C0M4 c0m42 = egj.A0O;
                if (c0m42 != null) {
                    TVv tVv = (TVv) c0m42.get();
                    tVv.A0J = eigA0m;
                    C58462jc c58462jcA0w2 = AbstractC34428GQz.A01(eigA0m).A0w();
                    Preconditions.checkNotNull(c58462jcA0w2);
                    C24750yX.A0G(c58462jcA0w2, 0);
                    int intValue = c58462jcA0w2.getBooleanValue(-282985720) ? -1 : c58462jcA0w2.getIntValue(1760627594);
                    String strA0m2 = c58462jcA0w2.A0m();
                    C58540TMl c58540TMl = (C58540TMl) C1C7.A04(tVv.A06, 163908);
                    InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
                    Preconditions.checkNotNull(interfaceC36408HRi);
                    c58540TMl.A02(AbstractC34428GQz.A02(c58462jcA0w2, intValue, true), strA0m2, AbstractC93734aB.A07(((EIG) interfaceC36408HRi).A01.A05 + 86400000));
                    View view = tVv.A05;
                    if (view != null) {
                        view.setVisibility(view.isLaidOut() ? 0 : 4);
                        AbstractC41631rz.A01(tVv.A05, new HAB(tVv));
                    }
                    if (egj.getContext() != null) {
                        TVv tVv2 = (TVv) egj.A0O.get();
                        FbUserSession fbUserSession = egj.A0E;
                        Preconditions.checkNotNull(fbUserSession);
                        ((C30371EKd) C1C7.A04(fbUserSession, 101160)).A01(egj.getContext(), tVv2.A0H);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        egj.A0n.A03();
        if (egj.getContext() == null || (c0m4 = egj.A0O) == null) {
            return;
        }
        ((TVv) c0m4.get()).A09();
    }

    public static void A0d(final EGJ egj) {
        Preconditions.checkNotNull(egj.A0S);
        Preconditions.checkState(!egj.A1j());
        String strA0F = A0F(egj);
        Resources resources = egj.requireContext().getResources();
        String strA0l = strA0F != null ? AbstractC93744aC.A0l(resources, strA0F, 2132027327) : resources.getString(2132027326);
        UserKey userKey = egj.A0S.A02;
        if (userKey != null) {
            ((C57772iK) ECG.A0t(egj.A0I)).A00(userKey);
        }
        AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.HAP
            public static final String __redex_internal_original_name = "MontageViewerPageFragment$$ExternalSyntheticLambda29";

            @Override // java.lang.Runnable
            public final void run() {
                MontageBucket montageBucket;
                EGJ egj2 = this.A00;
                MontageViewerFragment montageViewerFragment = egj2.A0V;
                if (montageViewerFragment == null || (montageBucket = egj2.A0S) == null) {
                    return;
                }
                MontageViewerFragment.A0b(montageViewerFragment, C0RG.A1O, montageBucket.A01.A00);
            }
        }, 1000L);
        if (egj.isAdded()) {
            Context context = egj.getContext();
            View view = egj.mView;
            if (context == null || view == null) {
                return;
            }
            AbstractC22359AkK.A0g(context).A03(view, AbstractC22354AkF.A0i(egj.A1Y), strA0l);
        }
    }

    public static void A0e(EGJ egj) {
        A0Z(egj);
        C30290EGu c30290EGu = (C30290EGu) egj.A2I.get();
        MontageCard montageCard = egj.A0T;
        if (montageCard != null) {
            String str = (montageCard.A01() == null || montageCard.A01().isEmpty()) ? "" : ECF.A0j(montageCard.A01(), 0).A0K;
            String strValueOf = String.valueOf(montageCard.A03);
            String str2 = montageCard.A0G;
            C24750yX.A0C(str2);
            boolean zA00 = EIF.A00(montageCard.A0J);
            String str3 = zA00 ? "28790" : "2048";
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30290EGu.A02), "ls_media_view_load_attempt");
            EQW eqw = new EQW();
            eqw.A07("media_id", str);
            C30498EQd c30498EQd = new C30498EQd();
            String str4 = montageCard.A0K;
            if (str4 == null) {
                str4 = "";
            }
            c30498EQd.A07("optimistic_client_id", str4);
            C30499EQe c30499EQe = new C30499EQe();
            c30499EQe.A07("owner_id", "");
            c30499EQe.A07("bucket_id", strValueOf);
            c30499EQe.A07("story_id", str2);
            AbstractC165607oQ.A1I(c30499EQe, "story_source", zA00 ? 1 : 0);
            c30499EQe.A07("sender_fbtype", str3);
            C30497EQc c30497EQc = new C30497EQc();
            c30497EQc.A07("session_id", "");
            Double dA0D = A0D(c30497EQc);
            EQX eqx = new EQX();
            Long lA0s = ECI.A0s();
            eqx.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0s);
            eqx.A06(Property.ICON_TEXT_FIT_WIDTH, lA0s);
            C30495EQa c30495EQa = new C30495EQa();
            c30495EQa.A04("original_bit_rate", dA0D);
            c30495EQa.A04("length_in_sec", dA0D);
            EQZ eqz = new EQZ();
            eqz.A02(c30495EQa, "video");
            EQY eqy = new EQY();
            eqy.A07("raw_type", C30290EGu.A00(montageCard));
            eqy.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0s);
            eqy.A06(Property.ICON_TEXT_FIT_WIDTH, lA0s);
            eqy.A02(eqx, "downsized_dimensions");
            eqy.A02(eqz, "subtype_attrs");
            C30496EQb c30496EQb = new C30496EQb();
            c30496EQb.A02(eqy, "client_data");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7h(eqw, "media");
                A0R(c30498EQd, c30499EQe, c30497EQc, c30496EQb, c62112rgA0A);
            }
        }
        C0M4 c0m4 = egj.A1R;
        AbstractC93734aB.A0I(c0m4).removeCallbacks(egj.A26);
        AbstractC93734aB.A0I(c0m4).postDelayed(egj.A27, 500L);
        if (egj.A0q()) {
            egj.By3();
        }
    }

    public static void A0f(EGJ egj) throws Resources.NotFoundException {
        A0l(egj);
        EI1 ei1 = egj.A1G;
        if (ei1 != null) {
            FbUserSession fbUserSession = egj.A0E;
            Preconditions.checkNotNull(fbUserSession);
            C24750yX.A0G(fbUserSession, 0);
            ei1.A06 = null;
            if (ei1.A03 != null) {
                ei1.A03();
            }
            EI1.A01(fbUserSession, null, ei1, null, null, null, null, 0, 0);
        }
        A0a(egj);
        egj.A0D.setText("");
        egj.A0D.setVisibility(8);
        egj.A0D.setOnClickListener(null);
        LinearLayout linearLayout = egj.A09;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(null);
        }
        egj.A0C.setText("");
        egj.A0C.setVisibility(8);
        egj.A0C.setOnClickListener(null);
        egj.A0B.setText("");
        egj.A0B.setVisibility(8);
        egj.A0B.setCompoundDrawables(null, null, null, null);
        egj.A0m.A03();
        AbstractC22352AkD.A07(egj, R.id._name_removed__res_0x7f0b06e5).setVisibility(8);
        egj.A0B.setOnClickListener(null);
        egj.A19.setPadding(0, 0, 0, 0);
        LinearLayout linearLayout2 = egj.A08;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
            egj.A0D.setPadding(0, 0, 0, 0);
            egj.A08.setOnClickListener(null);
        }
        egj.A18.setText("");
        egj.A18.setVisibility(8);
        egj.A18.setOnClickListener(null);
        egj.A0p.A03();
        FhG fhG = egj.A0c;
        if (fhG != null) {
            fhG.A00();
        }
        egj.A0l.setVisibility(4);
        egj.A0l.A03(null);
        egj.A0l.setOnClickListener(null);
        ECG.A0W(egj).A0U();
        egj.A05.setVisibility(8);
        egj.A1I.A03();
        C43961wV c43961wV = egj.A1J;
        if (c43961wV.A05()) {
            c43961wV.A01().setVisibility(4);
        }
        egj.A0M();
        egj.Cxe(-16777216);
        EHU ehu = egj.A0W;
        C02M.A05("MontageViewerPageController.resetMontageViewerViewControllers", 625425926);
        try {
            C4GG c4ggA0e = C18N.A0e(ehu.A03);
            while (c4ggA0e.hasNext()) {
                AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                if (abstractC30302EHh instanceof C30301EHg) {
                    ((C30301EHg) abstractC30302EHh).A00 = false;
                } else if (abstractC30302EHh instanceof C30303EHi) {
                    EHW ehw = abstractC30302EHh.A06;
                    EHX ehx = new EHX(ehw.A02());
                    ehx.A09 = false;
                    ehw.A03(new MontageViewerPageFragmentModel(ehx));
                }
            }
            C02M.A00(-1152822199);
            egj.A0d.A02();
            if (AbstractC30282EGl.A01(egj)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) egj.A0d.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, AbstractC93744aC.A05(egj).getDimensionPixelSize(C01882._name_removed__res_0x7f190015), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                egj.A0d.setLayoutParams(marginLayoutParams);
                int dimensionPixelSize = AbstractC93744aC.A05(egj).getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
                ViewGroup.LayoutParams layoutParams = egj.A07.getLayoutParams();
                layoutParams.width = dimensionPixelSize;
                layoutParams.height = dimensionPixelSize;
                ViewGroup.LayoutParams layoutParams2 = egj.A06.getLayoutParams();
                layoutParams2.width = dimensionPixelSize;
                layoutParams2.height = dimensionPixelSize;
                ((ViewGroup.MarginLayoutParams) egj.A04.getLayoutParams()).rightMargin = AbstractC93744aC.A05(egj).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a);
            }
            egj.A0x = false;
            egj.A0u = false;
            egj.A1L = false;
            egj.A0t = false;
            egj.A0s = false;
            egj.A16 = 0L;
            egj.A14 = 0;
            egj.A10 = false;
            egj.A12 = false;
            egj.A15 = 0L;
            AbstractC34186GBk abstractC34186GBk = egj.A1F;
            if (abstractC34186GBk != null) {
                abstractC34186GBk.A02();
            }
            AbstractC34186GBk abstractC34186GBk2 = egj.A1C;
            if (abstractC34186GBk2 != null) {
                abstractC34186GBk2.A02();
            }
            AbstractC34186GBk abstractC34186GBk3 = egj.A1D;
            if (abstractC34186GBk3 != null) {
                abstractC34186GBk3.A02();
            }
            AbstractC34186GBk abstractC34186GBk4 = egj.A1E;
            if (abstractC34186GBk4 != null) {
                abstractC34186GBk4.A02();
            }
            egj.A0W.A05(false);
            C30313EHt c30313EHt = egj.A0j;
            if (c30313EHt != null) {
                c30313EHt.A01();
            }
        } catch (Throwable th) {
            C02M.A00(-1829551551);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0g(EGJ egj) {
        View view;
        int i;
        int i2 = 8;
        if (egj.A0T != null && (A0A(egj) instanceof HSZ)) {
            FbUserSession fbUserSession = egj.A0E;
            if (fbUserSession != null) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
                mobileConfigUnsafeContext.Bfl(72340842837186514L);
                mobileConfigUnsafeContext.Bfl(72340842837514199L);
                mobileConfigUnsafeContext.Bfl(72340842837579736L);
                mobileConfigUnsafeContext.Bfl(72340842837645273L);
                fbUserSession = egj.A0E;
                if (fbUserSession != null) {
                    if (!C18N.A1V(C1DO.A0A, C1CO.A03(), 72340842837645273L)) {
                        View view2 = egj.A06;
                        if (egj.A0T == null || !(A0A(egj) instanceof HSZ)) {
                            i = 8;
                            view2.setVisibility(i);
                            view = egj.A07;
                            if (egj.A0T != null && (A0A(egj) instanceof HSZ) && egj.A0w) {
                                i2 = 0;
                            }
                        } else {
                            i = 0;
                            if (egj.A0w) {
                            }
                            view2.setVisibility(i);
                            view = egj.A07;
                            if (egj.A0T != null) {
                                i2 = 0;
                            }
                        }
                    }
                }
            }
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        egj.A06.setVisibility(8);
        view = egj.A07;
        view.setVisibility(i2);
    }

    public static void A0h(EGJ egj) {
        MontageViewerReactionsComposerView montageViewerReactionsComposerViewA0W = ECG.A0W(egj);
        ViewGroup.LayoutParams layoutParams = montageViewerReactionsComposerViewA0W.getLayoutParams();
        if ((layoutParams instanceof LinearLayout.LayoutParams) && egj.A0r()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, AbstractC81593qX.A02(16.0f));
        }
        montageViewerReactionsComposerViewA0W.A02.A01 = egj.A22;
        egj.A0p.A04();
        C272118f.A01(100778);
        if (egj.getContext() == null || !AbstractC49292Ff.A00(egj.getContext()) || C22671ApX.A00(egj.A0E)) {
            montageViewerReactionsComposerViewA0W.setLayoutDirection(0);
        }
        A0b(egj);
    }

    @NeverInline
    public static void A0i(EGJ egj) {
        if (egj.A1B == null) {
            egj.A1B = new FwU(egj);
        }
        egj.A0B().A06 = egj.A1B;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0040, code lost:
    
        if (p000X.AbstractC29281Ij.A09(r1) == false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0j(EGJ egj) {
        C30299EHe c30299EHe;
        UserKey userKey;
        String str;
        EIH eih = new EIH(egj);
        MontageCard montageCard = egj.A0T;
        if (montageCard == null) {
            Preconditions.checkNotNull(montageCard);
            throw C0RU.createAndThrow();
        }
        if (!EIF.A02(montageCard.A0J)) {
            MontageActorInfo montageActorInfoA05 = A05(egj);
            C06D.A02(montageActorInfoA05);
            if (!montageActorInfoA05.A01.equalsIgnoreCase("Page")) {
                MontageUser montageUser = egj.A0T.A08;
                if (montageUser != null) {
                    str = montageUser.A02;
                }
                C35067Gjy c35067Gjy = new C35067Gjy(egj, eih, 2);
                MontageBucket montageBucket = egj.A0S;
                if (montageBucket != null) {
                    c30299EHe = egj.A0R;
                    userKey = montageBucket.A02;
                    Preconditions.checkNotNull(userKey);
                } else {
                    MontageUser montageUser2 = egj.A0T.A08;
                    if (montageUser2 == null) {
                        return;
                    }
                    c30299EHe = egj.A0R;
                    userKey = montageUser2.A01;
                }
                c30299EHe.A03(c35067Gjy, userKey);
                return;
            }
            MontageActorInfo montageActorInfoA052 = A05(egj);
            Preconditions.checkNotNull(montageActorInfoA052);
            str = montageActorInfoA052.A02;
        }
        egj.A0D.setText(str);
        eih.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0k(EGJ egj) {
        MontageBucket montageBucket;
        UserKey userKey;
        boolean z;
        String str;
        MontageCard montageCard;
        MontageUser montageUser;
        if ((!egj.A0v || (montageCard = egj.A0T) == null || (montageUser = montageCard.A08) == null || (userKey = montageUser.A01) == null) && ((montageBucket = egj.A0S) == null || (userKey = montageBucket.A02) == null)) {
            egj.A0l.A03(null);
            return;
        }
        MontageActorInfo montageActorInfoA05 = A05(egj);
        PicSquare picSquare = montageActorInfoA05 != null ? montageActorInfoA05.A00 : null;
        MontageCard montageCard2 = egj.A0T;
        if (montageCard2 == null || EIF.A02(montageCard2.A0J)) {
            z = false;
        } else {
            MontageActorInfo montageActorInfoA052 = A05(egj);
            C06D.A02(montageActorInfoA052);
            boolean zEqualsIgnoreCase = montageActorInfoA052.A01.equalsIgnoreCase("Page");
            z = true;
            if (!zEqualsIgnoreCase) {
            }
        }
        if (z && picSquare != null) {
            egj.A0l.A03(C53512a1.A05(picSquare));
            egj.A0l.setVisibility(0);
            egj.A0l.setClickable(false);
            ECG.A0W(egj).A0U();
            return;
        }
        if (userKey != null) {
            MontageCard montageCard3 = egj.A0T;
            if (montageCard3 == null || !EIF.A00(montageCard3.A0J)) {
                egj.A0l.A03(((egj.A1j() ^ true) && ((C46M) egj.A1i.get()).BcN(userKey)) ? C53512a1.A04(userKey, EnumC51172Oe.A01) : C53512a1.A02(userKey));
                egj.A0l.setVisibility(0);
                egj.A0l.setClickable(true);
                ECG.A0W(egj).A0U();
            } else {
                C34014G0e c34014G0e = (C34014G0e) egj.A2B.get();
                FbUserSession fbUserSession = egj.A0E;
                Preconditions.checkNotNull(fbUserSession);
                String str2 = userKey.f3830id;
                UserTileView userTileView = egj.A0l;
                boolean zA1a = AbstractC22361AkM.A1a(fbUserSession, str2, userTileView);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("profile_id", str2);
                C273418w.A0J(c34014G0e.A01, ED8.A00(c34014G0e, userTileView, 47), ECJ.A0a(C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31204Eim.class, null, "MontageInstagramProfilePicture", null, "fbandroid", null, 190816902, 0, 1374304352L, 1374304352L, false, zA1a)), fbUserSession));
            }
            if (montageActorInfoA05 == null || (str = montageActorInfoA05.A02) == null || str.isEmpty()) {
                return;
            }
            egj.A0l.setContentDescription(str);
        }
    }

    public static void A0l(EGJ egj) {
        if (egj.A0T != null) {
            egj.A0G();
            egj.A0d.A02();
            egj.A15 = 0L;
            egj.A16 = 0L;
            Object objA0A = A0A(egj);
            if (objA0A instanceof HSZ) {
                ((HSZ) objA0A).stop();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0m(EGJ egj) {
        boolean z;
        boolean z2;
        boolean z3;
        C43961wV c43961wV;
        boolean z4 = false;
        if (!egj.A0p.A06()) {
            z = egj.A1j() ? false : true;
        }
        C30281EGj c30281EGjA1Y = egj.A1Y();
        if (c30281EGjA1Y != null) {
            z2 = C30281EGj.A00(c30281EGjA1Y).A03();
        }
        MontageViewerControlsContainer montageViewerControlsContainer = egj.A0Z;
        if (z2 || montageViewerControlsContainer.A03()) {
            z3 = z;
        }
        montageViewerControlsContainer.A01(z3);
        if (!egj.A0Z.A03() && !z) {
            z4 = true;
        }
        C30313EHt c30313EHt = egj.A0j;
        if (c30313EHt != null) {
            if (!z4) {
                c30313EHt.A03(!z);
                return;
            }
            if (!c30313EHt.A04) {
                c30313EHt.A0D.A01().animate().alpha(1.0f).setStartDelay(0L).setListener(new C30359EJr(c30313EHt, 1)).start();
            }
            C30318EHz c30318EHz = egj.A0i;
            if (c30318EHz != null && (c43961wV = c30318EHz.A09) != null) {
                c43961wV.A03();
            }
        } else if (!z4) {
            return;
        }
        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = egj.A0e;
        if (montageViewerQuickRepliesOverlay != null) {
            montageViewerQuickRepliesOverlay.A0A();
        }
        FhG fhG = egj.A0c;
        if (fhG != null) {
            fhG.A00();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:140:0x00d9, code lost:
    
        if (r5.A0z == false) goto L143;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0n(EGJ egj) {
        MontageViewerFragment montageViewerFragment;
        MontageViewerFragment montageViewerFragment2;
        HRE hre;
        boolean z;
        if (C2Pl.A00(egj.A0E) && egj.A0T != null) {
            C1278160i c1278160i = egj.A0X;
            FbUserSession fbUserSession = egj.A0E;
            if (fbUserSession == null) {
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            }
            egj.A0w = ECG.A1Z(C273418w.A0B(c1278160i.A01), C1DM.A4d);
            if (C2Pl.A00(egj.A0E)) {
                A0g(egj);
            }
            boolean z2 = egj.A0w;
            AbstractC34186GBk abstractC34186GBkA0A = A0A(egj);
            if (z2) {
                if ((abstractC34186GBkA0A instanceof EI6) && (hre = ((EI6) abstractC34186GBkA0A).A06) != null) {
                    z = true;
                    hre.D1b(z);
                }
            } else if (!(abstractC34186GBkA0A instanceof F1Q) && (abstractC34186GBkA0A instanceof EI6) && (hre = ((EI6) abstractC34186GBkA0A).A06) != null) {
                z = false;
                hre.D1b(z);
            }
        }
        if (!egj.A0t) {
            if (egj.A0q()) {
                C30281EGj c30281EGjA1Y = egj.A1Y();
                if (egj.A0y && (((montageViewerFragment = egj.A0V) == null || !montageViewerFragment.A1T()) && (((montageViewerFragment2 = egj.A0V) == null || !montageViewerFragment2.A0V.A06()) && !egj.A0Z.A03() && !egj.A0B().A04()))) {
                    C43961wV c43961wV = egj.A0o;
                    if (c43961wV != null && c43961wV.A06()) {
                        ViewGroup viewGroup = (ViewGroup) egj.A0o.A01();
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            if (viewGroup.getChildAt(i).getVisibility() == 0) {
                                break;
                            }
                        }
                    }
                    if (!egj.A12) {
                        if (!egj.A11) {
                            if (egj.A0F == null) {
                                if (!((HRJ) egj.A1P.get()).BXM()) {
                                    if (c30281EGjA1Y != null) {
                                        if (!C30281EGj.A00(c30281EGjA1Y).A03()) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                egj.A1b();
                return;
            }
            return;
        }
        egj.A1c();
    }

    public static void A0o(EGJ egj, boolean z) {
        if (egj.A0T == null || !(A0A(egj) instanceof HSZ)) {
            return;
        }
        egj.A1i(z);
        FbUserSession fbUserSession = egj.A0E;
        Preconditions.checkNotNull(fbUserSession);
        if (C18N.A1V(C1DO.A0A, AbstractC93734aB.A0o(fbUserSession, 0), 72340842837645273L)) {
            return;
        }
        View view = egj.A06;
        if (z) {
            view.setVisibility(8);
            egj.A07.setVisibility(0);
        } else {
            view.setVisibility(0);
            egj.A07.setVisibility(8);
        }
    }

    private boolean A0p() {
        MontageMetadata montageMetadata;
        return (this.A0T == null || AbstractC30282EGl.A01(this) || (!A1j() && (montageMetadata = this.A0T.A0A) != null && !montageMetadata.A0O && !montageMetadata.A0Q)) ? false : true;
    }

    private boolean A0q() {
        MontageBucket montageBucket;
        InterfaceC36408HRi interfaceC36408HRi;
        if (this.A0T == null) {
            return false;
        }
        if (A0A(this) != this.A21 || this.A0g == null) {
            return this.A0x;
        }
        EH0 eh0A1Z = A1Z();
        if (eh0A1Z == null || (montageBucket = this.A0S) == null) {
            return false;
        }
        int i = montageBucket.A00;
        ImmutableList immutableList = eh0A1Z.A01;
        if (i >= immutableList.size() || (interfaceC36408HRi = (InterfaceC36408HRi) immutableList.get(this.A0S.A00)) == null) {
            return false;
        }
        Integer numA01 = EIL.A01(interfaceC36408HRi);
        if (numA01.equals(C0RG.A0Y) || numA01.equals(C0RG.A0u) || numA01.equals(C0RG.A0N)) {
            return true;
        }
        EHW ehw = this.A0W.A02;
        if (ehw == null) {
            C24750yX.A0F(ehw);
        }
        return ehw.A02().A09;
    }

    private boolean A0r() {
        Bundle bundleRequireArguments = this.mArguments;
        if (bundleRequireArguments == null) {
            bundleRequireArguments = requireArguments();
        }
        return bundleRequireArguments.getInt("extra_render_destination", 1) == 1 && C2Pl.A01(this.A0E);
    }

    public static boolean A0s(MontageCard montageCard, EGJ egj) {
        int i = montageCard.A02;
        if (i != 3) {
            C0M4 c0m4 = egj.A0H;
            if (c0m4 == null) {
                Preconditions.checkNotNull(c0m4);
                throw C0RU.createAndThrow();
            }
            if (((HRG) c0m4.get()).B12(montageCard).A00 != EnumC30327EIj.FAILED) {
                if (i != 1) {
                    String str = montageCard.A0G;
                    C24750yX.A0G(str, 0);
                    if (str.length() == 0 || C24750yX.A0W("sent", 1, str)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        if (z) {
            A0K();
            A0b(this);
            return;
        }
        if (this.A0y) {
            C43961wV c43961wV = this.A0p;
            if (c43961wV != null && c43961wV.A05()) {
                c43961wV.A01().scrollTo(0, 0);
            }
            this.A0y = false;
            A0l(this);
        }
        C43961wV c43961wV2 = this.A0p;
        if (c43961wV2 != null && c43961wV2.A06()) {
            ECG.A0W(this).A02.A04();
        }
        this.A1L = false;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A0E = fbUserSessionA09;
        Integer num = C1C7.A00;
        this.A0O = new C29931Lm(this, fbUserSessionA09, 163907);
        this.A0G = new C29931Lm(this, this.A0E, 67411);
        this.A0H = new C29931Lm(this, this.A0E, 132652);
        this.A0I = new C29931Lm(this, this.A0E, 99682);
        this.A0N = new C29931Lm(this, this.A0E, 100440);
        this.A0P = new C29931Lm(this, this.A0E, 49653);
        this.A0K = new C29931Lm(this, this.A0E, 100782);
        this.A0L = new C29931Lm(this, this.A0E, 100779);
        this.A0J = new C29931Lm(this, this.A0E, 100818);
        this.A0M = new C29931Lm(this, this.A0E, 100822);
        this.A0Q = new C29931Lm(this, this.A0E, 66145);
        new C29931Lm(this, this.A0E, 65741);
        String strA0E = A0E(this.mArguments);
        C0M4 c0m4 = this.A0J;
        if (c0m4 != null) {
            ((C30280EGi) c0m4.get()).A0A(strA0E, "viewer_page_fragment_on_create_start");
            boolean zA1N = AnonymousClass001.A1N(AbstractC30282EGl.A01(this) ? 1 : 0);
            AbstractC30282EGl.A00(this.mArguments);
            EHT eht = new EHT(zA1N, A0r());
            C4MP c4mp = (C4MP) this.A2J.get();
            FbUserSession fbUserSession = this.A0E;
            AbstractC272018e.A0F(c4mp);
            try {
                EHU ehu = new EHU(fbUserSession, this, eht);
                AbstractC272018e.A0D();
                this.A0W = ehu;
                this.A0f = new C30295EHa((C33171Fl8) this.A2H.get(), new EHZ(this));
                c0m4 = this.A0J;
                if (c0m4 != null) {
                    ((C30280EGi) c0m4.get()).A0A(strA0E, "viewer_page_fragment_on_create_end");
                    this.A0R = (C30299EHe) AbstractC272018e.A07(requireContext(), 66697);
                    C272118f.A01(67791);
                    if (C6XX.A00(this.A0E)) {
                        ((C135586Xg) C1C7.A04(this.A0E, 81975)).A00(this, "msgr_story");
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    public long A1X() {
        long j;
        MontageBucket montageBucket = this.A0S;
        if (montageBucket == null) {
            j = 0;
        } else {
            j = montageBucket.A01.A00;
            if (j != 0) {
                return j;
            }
        }
        MontageBucket montageBucket2 = this.A1A;
        return montageBucket2 != null ? montageBucket2.A01.A00 : j;
    }

    public C30281EGj A1Y() {
        MontageViewerFragment montageViewerFragment = this.A0V;
        if (montageViewerFragment == null) {
            return null;
        }
        return (C30281EGj) montageViewerFragment.A1O.get();
    }

    public EH0 A1Z() {
        MontageViewerFragment montageViewerFragment;
        MontageBucket montageBucket;
        C30291EGv c30291EGv;
        int iA05;
        if (this.A0g == null || (montageViewerFragment = this.A0V) == null || (montageBucket = this.A0S) == null) {
            return null;
        }
        long j = montageBucket.A01.A00;
        if (j <= 0 || montageBucket.A00 == -1 || (c30291EGv = montageViewerFragment.A0M) == null || (iA05 = c30291EGv.A05(j)) < 0) {
            return null;
        }
        return (EH0) this.A0g.A00.get(Integer.valueOf(iA05));
    }

    public void A1a() {
        MontageMetadata montageMetadata;
        Preconditions.checkNotNull(this.A0T);
        if (A1j() || (montageMetadata = this.A0T.A0A) == null || !montageMetadata.A0P) {
            return;
        }
        EHW ehw = this.A0W.A02;
        if (ehw == null) {
            C24750yX.A0F(ehw);
        }
        if (ehw.A02().A0D) {
            return;
        }
        A0h(this);
        C43961wV c43961wV = this.A0p;
        if (c43961wV == null || !c43961wV.A05()) {
            return;
        }
        c43961wV.A01().scrollTo(0, 0);
    }

    public void A1b() {
        if (this.A10 || this.A0T == null) {
            return;
        }
        MontageProgressIndicatorView montageProgressIndicatorView = this.A0d;
        if (montageProgressIndicatorView.A02 != null) {
            montageProgressIndicatorView.A04();
        }
        MontageCard montageCard = this.A0T;
        this.A15 = (montageCard == null ? 0L : montageCard.A04) - A02(this);
        this.A10 = true;
        this.A0W.A02();
        Object objA0A = A0A(this);
        if (objA0A instanceof HN6) {
            ((HN6) objA0A).pause();
        }
        A0G();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1c() {
        boolean zIsRunning;
        InterfaceC36391HQq interfaceC36391HQq;
        FrameLayout frameLayout;
        MontageCard montageCard;
        String str;
        Context context;
        Integer numValueOf;
        int i;
        MontageBucket montageBucket;
        C30291EGv c30291EGv;
        int iA05;
        if (this.A0T == null) {
            return;
        }
        Object objA0A = A0A(this);
        if (!(objA0A instanceof HSZ)) {
            if (objA0A instanceof F1R) {
                Animatable animatable = ((F1R) objA0A).A02;
                if (animatable != null) {
                    zIsRunning = animatable.isRunning();
                }
            } else {
                ValueAnimator valueAnimator = this.A0d.A02;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    return;
                }
            }
            if (AbstractC30282EGl.A01(this)) {
                A0G();
                this.A10 = false;
                C273418w.A0C(this.A2S.A00).markerPoint(13248089, "content_playback_start");
                if (A0A(this) == this.A21) {
                    By2();
                } else {
                    AbstractC34186GBk abstractC34186GBkA0A = A0A(this);
                    if (abstractC34186GBkA0A instanceof EI6) {
                        EI6 ei6 = (EI6) abstractC34186GBkA0A;
                        ei6.A0I.A04();
                        HRE hre = ei6.A06;
                        if (hre != null) {
                            if (hre.Bbm()) {
                                HRE hre2 = ei6.A06;
                                if (hre2 != null) {
                                    hre2.CsQ();
                                }
                            } else {
                                ei6.A06.ChJ(EnumC105054wK.A2g);
                            }
                            AbstractC93734aB.A0I(ei6.A0E).post(ei6.A08);
                        }
                    } else {
                        if (abstractC34186GBkA0A instanceof EI4) {
                            interfaceC36391HQq = ((EI4) abstractC34186GBkA0A).A02;
                        } else if (abstractC34186GBkA0A instanceof EI3) {
                            EI3 ei3 = (EI3) abstractC34186GBkA0A;
                            Animatable animatable2 = ei3.A00;
                            if (animatable2 != null) {
                                animatable2.start();
                            }
                            interfaceC36391HQq = ei3.A05;
                        } else if (abstractC34186GBkA0A instanceof F1R) {
                            F1R f1r = (F1R) abstractC34186GBkA0A;
                            Animatable animatable3 = f1r.A02;
                            if (animatable3 != null) {
                                animatable3.start();
                            }
                            interfaceC36391HQq = f1r.A0C;
                        }
                        interfaceC36391HQq.By2();
                    }
                    EHU ehu = this.A0W;
                    FbUserSession fbUserSession = this.A0E;
                    A02(this);
                    ehu.A03(fbUserSession);
                }
                if (!AbstractC29281Ij.A0A(this.A0q)) {
                    MontageViewerFragment montageViewerFragment = this.A0V;
                    if (montageViewerFragment == null || montageViewerFragment.A0n) {
                        C18N.A0I(this.A1Q).DBI(__redex_internal_original_name, "Trying to play animated reaction on destroyed viewer");
                    } else {
                        this.A0W.A04(this.A0q);
                        this.A12 = true;
                        this.A0W.A04("");
                        A0Q(null, this, this.A0q);
                        this.A0q = null;
                    }
                }
                C272118f.A01(67791);
                if (!C6XX.A00(this.A0E) || (frameLayout = this.A17) == null || (montageCard = this.A0T) == null || (str = montageCard.A0G) == null || (context = getContext()) == null) {
                    return;
                }
                FbUserSession fbUserSession2 = this.A0E;
                if (fbUserSession2 == null) {
                    Preconditions.checkNotNull(fbUserSession2);
                    throw C0RU.createAndThrow();
                }
                C36507HWh c36507HWh = (C36507HWh) C1C7.A02(context, fbUserSession2, 82005);
                Integer numValueOf2 = null;
                HUZ huz = new HUZ(frameLayout, C36507HWh.A02, "msgr_story", str);
                EnumC143056mU enumC143056mU = this.A0b;
                EnumC131656Hr enumC131656HrA00 = enumC143056mU != null ? enumC143056mU.A00() : null;
                MontageViewerFragment montageViewerFragment2 = this.A0V;
                if (montageViewerFragment2 == null || (montageBucket = this.A0S) == null) {
                    numValueOf = null;
                } else {
                    long j = montageBucket.A01.A00;
                    if (j > 0 && (c30291EGv = montageViewerFragment2.A0M) != null && (iA05 = c30291EGv.A05(j)) >= 0) {
                        numValueOf = Integer.valueOf(iA05);
                    }
                }
                MontageBucket montageBucket2 = this.A0S;
                if (montageBucket2 != null && (i = montageBucket2.A00) != -1) {
                    numValueOf2 = Integer.valueOf(i);
                }
                C0M4 c0m4 = this.A0L;
                c36507HWh.A00(new C36506HWg(enumC131656HrA00, numValueOf, numValueOf2, str, c0m4 == null ? "" : ((EIW) c0m4.get()).A00()), huz);
                return;
            }
            return;
        }
        zIsRunning = ((HSZ) objA0A).Bbm();
        if (zIsRunning) {
            return;
        }
        if (AbstractC30282EGl.A01(this)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() throws Resources.NotFoundException {
        Window window;
        DialogC39082Ift dialogC39082Ift;
        DialogC39082Ift dialogC39082Ift2;
        View view;
        MontageBucket montageBucket;
        EOP eop;
        A0Z(this);
        if (this.A0T == null || this.A0S == null) {
            return;
        }
        A1b();
        EI1 ei1A0B = A0B();
        FbUserSession fbUserSession = this.A0E;
        Preconditions.checkNotNull(fbUserSession);
        MontageCard montageCard = this.A0T;
        MontageBucket montageBucket2 = this.A0S;
        int i = ((EJW) this.A29.get()).A00;
        MontageBucket montageBucket3 = this.A0S;
        int i2 = montageBucket3 != null ? montageBucket3.A00 : -1;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, montageCard);
        EI1.A01(fbUserSession, montageBucket2, ei1A0B, montageCard.A0D, montageCard.A03(), montageCard.A04(), montageCard.A0G, i, i2);
        if (!ei1A0B.A04()) {
            if (ei1A0B.A03 == null) {
                Context context = ei1A0B.A0K;
                ei1A0B.A03 = new DialogC39082Ift(context, 0);
                GCB gcb = new GCB(fbUserSession, ei1A0B);
                C273418w.A0G(ei1A0B.A0O);
                List list = ei1A0B.A0F;
                int i3 = ei1A0B.A01;
                ImmutableList immutableList = ei1A0B.A0B;
                C4G6 c4g6 = ei1A0B.A0C;
                EOu eOu = new EOu();
                eOu.A01 = context;
                eOu.A00 = i3;
                eOu.A02 = fbUserSession;
                eOu.A04 = C273518x.A00(65608);
                eOu.A07 = (MigColorScheme) AbstractC272018e.A07(context, 66203);
                eOu.A0B = list == null ? AnonymousClass001.A0t() : AnonymousClass001.A0v(list);
                eOu.A09 = AnonymousClass001.A0t();
                eOu.A0C = Collections.emptyMap();
                eOu.A0D = Collections.emptyMap();
                eOu.A05 = (C30293EGx) AbstractC272018e.A07(context, 100264);
                eOu.A0A = immutableList;
                eOu.A08 = c4g6;
                EOu.A00(eOu);
                eOu.A03 = C27791Ba.A00(context, 100819);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ei1A0B.A09 = eOu;
                eOu.A06 = gcb;
                if (ei1A0B.A05 == null || !C18N.A1X(C1CO.A03(), 72340842838366179L)) {
                    DialogC39082Ift dialogC39082Ift3 = ei1A0B.A03;
                    if (dialogC39082Ift3 != null) {
                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context, zA0Q ? 1 : 0, false);
                        linearLayoutManager.A0j();
                        RecyclerView recyclerView = new RecyclerView(context);
                        ECG.A1A(recyclerView, -1, -2);
                        recyclerView.A1G(linearLayoutManager);
                        recyclerView.setBackgroundColor(-1);
                        recyclerView.A19(ei1A0B.A09);
                        view = recyclerView;
                        dialogC39082Ift2 = dialogC39082Ift3;
                        dialogC39082Ift2.setContentView(view);
                    }
                    dialogC39082Ift = ei1A0B.A03;
                    if (dialogC39082Ift != null) {
                        dialogC39082Ift.setOnDismissListener(new GUU(ei1A0B, 7));
                    }
                } else {
                    boolean zA1X = C18N.A1X(C1CO.A03(), 72340842838693863L);
                    MontageBucket montageBucket4 = ei1A0B.A05;
                    GCB gcb2 = new GCB(fbUserSession, ei1A0B);
                    EOP eop2 = new EOP();
                    eop2.A01 = fbUserSession;
                    eop2.A00 = context;
                    eop2.A03 = C273318u.A00(101130);
                    eop2.A02 = C273318u.A01(context, 66203);
                    eop2.A04 = montageBucket4;
                    eop2.A05 = gcb2;
                    eop2.A07 = zA1X;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ei1A0B.A08 = eop2;
                    DialogC39082Ift dialogC39082Ift4 = ei1A0B.A03;
                    if (dialogC39082Ift4 != null) {
                        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
                        C45761zk c45761zkA0D = AbstractC165617oR.A0D(ei1A0B.A0L);
                        AbstractC22360AkL.A1O(migColorScheme, c45761zkA0D);
                        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e04ed, (ViewGroup) null);
                        viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                        C18P.A11(viewInflate, migColorScheme);
                        GlyphView glyphView = (GlyphView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0480);
                        AbstractC32588FQm.A00 = glyphView;
                        if (glyphView == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C1BN.A0A();
                        GlyphView glyphView2 = AbstractC32588FQm.A00;
                        if (glyphView2 != null) {
                            glyphView2.setImageDrawable(c45761zkA0D.A07(EnumC34141dR.A14, C2JK.SIZE_32));
                        }
                        GlyphView glyphView3 = AbstractC32588FQm.A00;
                        if (glyphView3 != null) {
                            glyphView3.A00(migColorScheme.B7P());
                        }
                        int iA01 = AbstractC1732086v.A01(context) / 4;
                        float f = AbstractC22358AkJ.A04(context) == 2 ? 0.5625f : 1.78f;
                        ei1A0B.A0E = (ReboundViewPager) viewInflate.findViewById(R.id._name_removed__res_0x7f0b15aa);
                        ei1A0B.A0D = (ReboundViewPager) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0c96);
                        View viewFindViewById = viewInflate.findViewById(R.id._name_removed__res_0x7f0b0480);
                        C24750yX.A0C(viewFindViewById);
                        if (ei1A0B.A0E == null || ei1A0B.A0D == null || (montageBucket = ei1A0B.A05) == null) {
                            ViewOnClickListenerC34508Gag.A00(viewFindViewById, fbUserSession, ei1A0B, 40);
                            view = viewInflate;
                            dialogC39082Ift2 = dialogC39082Ift4;
                            dialogC39082Ift2.setContentView(view);
                        } else {
                            C34013G0d c34013G0d = new C34013G0d(fbUserSession, ei1A0B);
                            EOO eoo = new EOO();
                            eoo.A02 = context;
                            eoo.A06 = zA1X;
                            eoo.A01 = iA01;
                            eoo.A04 = montageBucket;
                            eoo.A05 = c34013G0d;
                            eoo.A03 = fbUserSession;
                            eoo.A00 = (int) (iA01 * f);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ei1A0B.A07 = eoo;
                            if (ei1A0B.A08 == null) {
                                C18960nH.A0E("MontageViewerSeenByListController", "thumbnailAdapter or viewersListAdapter is null");
                                view = viewInflate;
                                dialogC39082Ift2 = dialogC39082Ift4;
                                dialogC39082Ift2.setContentView(view);
                            } else {
                                int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19001b);
                                ReboundViewPager reboundViewPager = ei1A0B.A0E;
                                if (reboundViewPager != null) {
                                    reboundViewPager.A00 = dimensionPixelOffset;
                                    ReboundViewPager.A0A(reboundViewPager, zA0Q, false);
                                }
                                ReboundViewPager reboundViewPager2 = ei1A0B.A0E;
                                if (reboundViewPager2 != null) {
                                    reboundViewPager2.A0J(C0RG.A0C);
                                }
                                ReboundViewPager reboundViewPager3 = ei1A0B.A0E;
                                if (reboundViewPager3 != null) {
                                    ReboundViewPager.A09(reboundViewPager3, 3);
                                    reboundViewPager3.A07 = iA01;
                                    FK2 fk2 = new FK2();
                                    fk2.A03 = iA01;
                                    fk2.A02 = dimensionPixelOffset;
                                    fk2.A01 = 0.72f;
                                    fk2.A00 = 1.0f;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    reboundViewPager3.A0D = fk2;
                                    EOO eoo2 = ei1A0B.A07;
                                    if (eoo2 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    float f2 = ei1A0B.A00;
                                    KK4 kk4 = new KK4();
                                    kk4.A00 = eoo2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    reboundViewPager3.A0H(kk4, f2);
                                }
                                ReboundViewPager reboundViewPager4 = ei1A0B.A0D;
                                if (reboundViewPager4 != null) {
                                    reboundViewPager4.A00 = 0.0f;
                                    ReboundViewPager.A0A(reboundViewPager4, zA0Q, false);
                                }
                                ReboundViewPager reboundViewPager5 = ei1A0B.A0D;
                                if (reboundViewPager5 != null) {
                                    reboundViewPager5.A0J(C0RG.A01);
                                }
                                ReboundViewPager reboundViewPager6 = ei1A0B.A0D;
                                if (reboundViewPager6 != null) {
                                    ReboundViewPager.A09(reboundViewPager6, 3);
                                }
                                ReboundViewPager reboundViewPager7 = ei1A0B.A0D;
                                if (reboundViewPager7 != null && (eop = ei1A0B.A08) != null) {
                                    KK4 kk42 = new KK4();
                                    kk42.A00 = eop;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    reboundViewPager7.A0H(kk42, reboundViewPager7.A01);
                                }
                                ReboundViewPager reboundViewPager8 = ei1A0B.A0E;
                                if (reboundViewPager8 != null) {
                                    reboundViewPager8.A0I(new H93(ei1A0B, 0));
                                }
                                ReboundViewPager reboundViewPager9 = ei1A0B.A0D;
                                if (reboundViewPager9 != null) {
                                    reboundViewPager9.A0I(new H93(ei1A0B, zA0Q ? 1 : 0));
                                }
                                ViewOnClickListenerC34508Gag.A00(viewFindViewById, fbUserSession, ei1A0B, 40);
                                view = viewInflate;
                                dialogC39082Ift2 = dialogC39082Ift4;
                                dialogC39082Ift2.setContentView(view);
                            }
                        }
                    }
                    dialogC39082Ift = ei1A0B.A03;
                    if (dialogC39082Ift != null) {
                    }
                }
            }
            DialogC39082Ift dialogC39082Ift5 = ei1A0B.A03;
            if (dialogC39082Ift5 != null && (window = dialogC39082Ift5.getWindow()) != null) {
                window.addFlags(8);
                ei1A0B.A02 = window.getDecorView().getSystemUiVisibility();
                if (C18N.A1X(C1CO.A03(), 72340842838366179L)) {
                    DialogC39082Ift dialogC39082Ift6 = ei1A0B.A03;
                    if (dialogC39082Ift6 != null) {
                        dialogC39082Ift6.A05(0.0f);
                    }
                } else {
                    AbstractC43371vR.A00(window, 5381);
                }
                if (C18N.A1X(C1CO.A03(), 72340842840135672L)) {
                    AbstractC43371vR.A00(window, 5377);
                    DialogC39082Ift dialogC39082Ift7 = ei1A0B.A03;
                    if (dialogC39082Ift7 != null) {
                        dialogC39082Ift7.A0F(zA0Q, false);
                    }
                } else {
                    DialogC39082Ift dialogC39082Ift8 = ei1A0B.A03;
                    if (dialogC39082Ift8 != null) {
                        dialogC39082Ift8.show();
                    }
                }
                window.clearFlags(8);
            }
        }
        A0i(this);
        FhG fhG = this.A0c;
        if (fhG != null) {
            EHS ehs = (EHS) fhG;
            switch (ehs.f1662$t) {
                case 1:
                case 3:
                    MontageViewerFragment montageViewerFragment = (MontageViewerFragment) ehs.A00;
                    C30294EGz c30294EGz = montageViewerFragment.A0E;
                    if (c30294EGz == null || c30294EGz.A03 == null) {
                        C18N.A0I(montageViewerFragment.A1F).DBR("MontageViewerFragment", "onSeenListOpened before setting mCurrentPageItem");
                        return;
                    }
                    C0M4 c0m4 = montageViewerFragment.A1L;
                    C30290EGu c30290EGu = (C30290EGu) c0m4.get();
                    String string = Boolean.TRUE.toString();
                    C24750yX.A0G(string, 1);
                    c30290EGu.A00.put("open_seen_list", string);
                    C30290EGu c30290EGu2 = (C30290EGu) c0m4.get();
                    MontageCard montageCardA0r = ECF.A0r(montageViewerFragment.A0E.A03);
                    if (montageCardA0r == null || !montageCardA0r.A0Q) {
                        return;
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG c4ggA0e = C18N.A0e(montageCardA0r.A0D);
                    while (c4ggA0e.hasNext()) {
                        String str = ((MontageUser) c4ggA0e.next()).A01.f3830id;
                        C24750yX.A0C(str);
                        arrayListA0t.add(str);
                    }
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put(TraceFieldType.MsgId, montageCardA0r.A0G);
                    mapA0w.put("viewer_ids", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", arrayListA0t, null, -1));
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30290EGu2.A06.A00), C18M.A00(1817));
                    if (c62112rgA0A.isSampled()) {
                        try {
                            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "");
                            String str2 = ConstantsKt.CAMERA_ID_FRONT;
                            String strA17 = AbstractC93734aB.A17(TraceFieldType.MsgId, mapA0w);
                            if (strA17 != null) {
                                str2 = strA17;
                            }
                            c62112rgA0A.A6X(TraceFieldType.MsgId, C18O.A0c(str2));
                            String strA172 = AbstractC93734aB.A17("viewer_ids", mapA0w);
                            c62112rgA0A.A7f("viewer_ids", strA172 != null ? strA172 : "");
                            c62112rgA0A.A7f(C18M.A00(533), "");
                            c62112rgA0A.A7f(C18M.A00(532), "");
                            c62112rgA0A.Beo();
                            return;
                        } catch (NumberFormatException e) {
                            C18960nH.A0H("MontageLogger", "exception = %s", e);
                            return;
                        }
                    }
                    return;
                case 2:
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:215:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x03b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1e(MontageBucket montageBucket) throws Resources.NotFoundException, NumberFormatException {
        boolean z;
        C30280EGi c30280EGiA04;
        String string;
        MontageBucket montageBucket2;
        int i;
        C30318EHz c30318EHz;
        MontageCard montageCard;
        String str;
        MontageCard montageCard2;
        MontageMetadata montageMetadata;
        String strA0x = ECH.A0x(montageBucket);
        A04(this).A0A(strA0x, "media_bind_start");
        String str2 = "media_bind_fail";
        if (this.A17 == null) {
            this.A1A = montageBucket;
            c30280EGiA04 = A04(this);
            string = "null root view";
        } else {
            MontageViewerFragment montageViewerFragment = this.A0V;
            if (montageViewerFragment != null && montageViewerFragment.A0n) {
                C18N.A0I(this.A1Q).DBI(__redex_internal_original_name, "Trying to bind on destroyed MontageViewer");
                c30280EGiA04 = A04(this);
                string = "host was destroyed";
            } else if (this.mView == null) {
                C18N.A0I(this.A1Q).DBI(__redex_internal_original_name, "Binding on fragment without view");
                c30280EGiA04 = A04(this);
                string = "binding without view";
            } else if (Objects.equal(this.A0S, montageBucket)) {
                c30280EGiA04 = A04(this);
                string = "nothing change";
            } else {
                this.A1A = null;
                MontageCard montageCard3 = this.A0T;
                MontageCard montageCardA0r = ECF.A0r(montageBucket);
                if (montageCardA0r != null && this.A0T == null && montageCardA0r.A0Q && getContext() != null) {
                    C0M4 c0m4 = this.A1d;
                    C131226Fj c131226Fj = (C131226Fj) c0m4.get();
                    C0M4 c0m42 = this.A0Q;
                    if (c0m42 == null) {
                        Preconditions.checkNotNull(c0m42);
                        throw C0RU.createAndThrow();
                    }
                    C23K c23k = (C23K) c0m42.get();
                    if (c131226Fj.A02 == null) {
                        c131226Fj.A02 = c23k;
                    }
                    C131226Fj c131226Fj2 = (C131226Fj) c0m4.get();
                    MailboxCallback mailboxCallback = this.A24;
                    if (c131226Fj2.A01 == null) {
                        c131226Fj2.A01 = mailboxCallback;
                    }
                    ((C131226Fj) c0m4.get()).A00();
                }
                if (montageCard3 == null || montageCardA0r == null) {
                    z = false;
                    str2 = "media_bind_end";
                    if (z) {
                        A0f(this);
                        this.A0S = montageBucket;
                        this.A0T = montageCardA0r;
                        if (this.A0y) {
                            this.A01 = C18P.A0D(this.A1O);
                        }
                        MontageCard montageCard4 = this.A0T;
                        if (montageCard4 != null) {
                            MontageAttributionData montageAttributionData = montageCard4.A09;
                            if (montageAttributionData != null) {
                                this.A1a.get();
                                if ("assets_DO_NOT_HARDCODE/facebook_icons/smart-glasses_filled_12_fds-white".equals(C30341EIy.A00(montageAttributionData))) {
                                    MontageCard montageCard5 = this.A0T;
                                    String str3 = montageCard5.A0G;
                                    ImmutableList immutableListA01 = montageCard5.A01();
                                    String str4 = immutableListA01.size() == 1 ? ECF.A0j(immutableListA01, 0).A0K : "";
                                    MontageUser montageUser = this.A0T.A08;
                                    QSj.A00(EnumC52201Pfj.A08, str4, str3, montageUser != null ? montageUser.A01.f3830id : "");
                                }
                            }
                            A04(this).A04(this.A0S, this.A0a);
                            if (this.A0o.A06()) {
                                MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = (MontageViewerReactionsOverlayView) this.A0o.A01();
                                int childCount = montageViewerReactionsOverlayView.getChildCount();
                                for (int i2 = 0; i2 < childCount; i2++) {
                                    View childAt = montageViewerReactionsOverlayView.getChildAt(i2);
                                    C24750yX.A0C(childAt);
                                    if (childAt instanceof HQ4) {
                                        C34011G0b c34011G0b = montageViewerReactionsOverlayView.A02;
                                        HQ4 hq4 = (HQ4) childAt;
                                        C24750yX.A0G(hq4, 0);
                                        hq4.reset();
                                        ((View) hq4).setVisibility(8);
                                        c34011G0b.A00.add(hq4);
                                    } else if (childAt instanceof EOM) {
                                        montageViewerReactionsOverlayView.removeView(childAt);
                                    }
                                }
                                this.A0o.A03();
                            }
                            A0j(this);
                            A0N();
                            A0b(this);
                            A1a();
                            A0J();
                            A0L();
                            A0c(this);
                            if (!A1j() && (montageCard2 = this.A0T) != null && EIF.A02(montageCard2.A0J) && (montageMetadata = montageCard2.A0A) != null && montageMetadata.A0P) {
                                ECG.A0W(this).A03.A05.setText(2132027386);
                            }
                            this.A05.setVisibility(AbstractC165627oS.A01(A0p() ? 1 : 0));
                            this.A03.setVisibility(AbstractC30282EGl.A01(this) ^ true ? 0 : 8);
                            A0g(this);
                            if (A1j()) {
                                C30295EHa c30295EHa = this.A0f;
                                ImmutableMultimap immutableMultimapA00 = ((EIJ) ECG.A0t(this.A0N)).A00(this.A0T);
                                C24750yX.A0G(immutableMultimapA00, 0);
                                LinkedList linkedList = c30295EHa.A00;
                                linkedList.clear();
                                C4GG c4ggA0e = C18N.A0e(immutableMultimapA00.A01.keySet());
                                while (c4ggA0e.hasNext()) {
                                    UserKey userKey = (UserKey) c4ggA0e.next();
                                    C4GG it = immutableMultimapA00.AWR(userKey).iterator();
                                    C24750yX.A0C(it);
                                    while (it.hasNext()) {
                                        MontageMessageReaction montageMessageReaction = (MontageMessageReaction) it.next();
                                        if (userKey == null) {
                                            C24750yX.A0F(userKey);
                                        }
                                        if (montageMessageReaction == null) {
                                            C24750yX.A0F(montageMessageReaction);
                                        }
                                        linkedList.add(new C30352EJk(montageMessageReaction, userKey, (float) ((((Math.random() - 0.0d) / (1.0d - 0.0d)) * (0.3d - 0.05d)) + 0.05d)));
                                    }
                                }
                            }
                            MontageProgressIndicatorView montageProgressIndicatorView = this.A0d;
                            montageProgressIndicatorView.A03 = new InterfaceC44296KuH() { // from class: X.EIK
                                @Override // p000X.InterfaceC44296KuH
                                public final void Ca9(long j, long j2) {
                                    EGJ egj = this.A00;
                                    if (egj.A1j()) {
                                        egj.A0f.A00(j, j2);
                                    }
                                }
                            };
                            C272118f.A01(100778);
                            if (getContext() == null || !AbstractC49292Ff.A00(getContext()) || C22671ApX.A00(this.A0E)) {
                                montageBucket2 = this.A0S;
                                i = montageBucket2.A00;
                            } else {
                                int iA00 = this.A0S.A00();
                                montageBucket2 = this.A0S;
                                i = (iA00 - montageBucket2.A00) - 1;
                            }
                            montageProgressIndicatorView.setPosition(i, montageBucket2.A00());
                            this.A0d.A06(montageCardA0r == null ? 0L : montageCardA0r.A04);
                            this.A00 = A01(this);
                            A0e(this);
                            A0A(this).A03(this.A0T);
                            A04(this).A0A(strA0x, "media_bind_end");
                            C30337EIt c30337EIt = this.A2S;
                            MontageCard montageCard6 = this.A0T;
                            String str5 = montageCard6.A0G;
                            String string2 = montageCard6.A07.toString();
                            AbstractC93754aD.A1N(str5, string2, 1);
                            C273418w.A0C(c30337EIt.A00).markerPoint(13248089, "bind_montage_card", AbstractC10760Rg.A0x("cardId: ", str5, ", montageType: ", string2));
                            if (str5.length() != 0) {
                                str = string2.length() == 0 ? "bind_montage_card montageType is empty" : "bind_montage_card cardId is empty";
                                this.A0W.A01();
                                if (this.A0j != null && (C18N.A1X(this.A23, 72340868605941811L) || (this.A0e != null && this.A28))) {
                                    C30313EHt c30313EHt = this.A0j;
                                    FbUserSession fbUserSession = this.A0E;
                                    Preconditions.checkNotNull(fbUserSession);
                                    c30313EHt.A02(fbUserSession, this.A0S, this.A0T);
                                }
                                c30318EHz = this.A0i;
                                if (c30318EHz != null || (montageCard = this.A0T) == null || montageCard.A0A == null) {
                                    return;
                                }
                                String str6 = montageCard.A0G;
                                C24750yX.A0C(str6);
                                AbstractC18180ln.A0g(str6);
                                c30318EHz.A00();
                                return;
                            }
                            C18960nH.A0E("MontageViewerInboxTrayPlayMediaLogger", str);
                            this.A0W.A01();
                            if (this.A0j != null) {
                                C30313EHt c30313EHt2 = this.A0j;
                                FbUserSession fbUserSession2 = this.A0E;
                                Preconditions.checkNotNull(fbUserSession2);
                                c30313EHt2.A02(fbUserSession2, this.A0S, this.A0T);
                            }
                            c30318EHz = this.A0i;
                            if (c30318EHz != null) {
                                return;
                            } else {
                                return;
                            }
                        }
                        ImmutableList immutableList = montageBucket.A03;
                        if ((immutableList == null || montageBucket.A00() != 0) && !montageBucket.A06) {
                            A04(this).A04(this.A0S, this.A0a);
                            C0M4 c0m43 = this.A1R;
                            AbstractC93734aB.A0I(c0m43).removeCallbacks(this.A26);
                            AbstractC93734aB.A0I(c0m43).postDelayed(this.A27, 500L);
                            A04(this).A0A(strA0x, "viewer_loading_indicator");
                            return;
                        }
                        this.A1I.A04();
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        if (immutableList != null) {
                            boolean z2 = montageBucket.A00() == 0;
                            sbA0k.append(z2);
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                            sbA0k.append(montageBucket.A06);
                            c30280EGiA04 = A04(this);
                            str2 = "viewer_error_message";
                            string = sbA0k.toString();
                        }
                    } else {
                        this.A0S = montageBucket;
                        this.A0T = montageCardA0r;
                        A04(this).A04(this.A0S, this.A0a);
                        MontageProgressIndicatorView montageProgressIndicatorView2 = this.A0d;
                        MontageBucket montageBucket3 = this.A0S;
                        montageProgressIndicatorView2.setPosition(montageBucket3.A00, montageBucket3.A00());
                        MontageProgressIndicatorView montageProgressIndicatorView3 = this.A0d;
                        MontageCard montageCard7 = this.A0T;
                        montageProgressIndicatorView3.A06(montageCard7 == null ? 0L : montageCard7.A04);
                        A0j(this);
                        A0N();
                        A0H();
                        A0b(this);
                        A0J();
                        A0L();
                        this.A0W.A01();
                        A0n(this);
                        if (this.A0j != null && (C18N.A1X(this.A23, 72340868605941811L) || (this.A0e != null && this.A28))) {
                            C30313EHt c30313EHt3 = this.A0j;
                            FbUserSession fbUserSession3 = this.A0E;
                            Preconditions.checkNotNull(fbUserSession3);
                            c30313EHt3.A02(fbUserSession3, this.A0S, this.A0T);
                        }
                        c30280EGiA04 = A04(this);
                        string = "metadata change";
                    }
                } else {
                    z = true;
                    if (!Objects.equal(montageCard3.A0G, montageCardA0r.A0G)) {
                    }
                    str2 = "media_bind_end";
                    if (z) {
                    }
                }
            }
        }
        c30280EGiA04.A0C(strA0x, str2, string);
    }

    public void A1f(String str) throws Resources.NotFoundException {
        MontageViewerFragment montageViewerFragment;
        MontageCard montageCard = this.A0T;
        if (montageCard == null || !str.equals(montageCard.A0G)) {
            return;
        }
        C0M4 c0m4 = this.A29;
        ImmutableList immutableList = ((EJW) c0m4.get()).A02;
        ImmutableList immutableList2 = ((EJW) c0m4.get()).A03;
        if (this.A0T != null) {
            boolean zA00 = C0DB.A00(immutableList);
            boolean zA002 = C0DB.A00(immutableList2);
            if (zA00) {
                boolean zA1X = C18N.A1X(C1CO.A05(this.A0E), 72341693240319480L);
                if (immutableList == null) {
                    C06D.A02(immutableList);
                    throw C0RU.createAndThrow();
                }
                this.A0T = AbstractC30354EJm.A00(this.A0T, immutableList, Boolean.valueOf(zA1X));
                if (this.A0v) {
                    A0c(this);
                }
            }
            if (zA002) {
                C06D.A02(immutableList2);
                C06D.A02(this.A0T);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C4GG it = immutableList2.iterator();
                while (it.hasNext()) {
                    arrayListA0t.add(it.next());
                }
                C4GG it2 = this.A0T.A0D.iterator();
                while (it2.hasNext()) {
                    arrayListA0t.add(it2.next());
                }
                C56582g3 c56582g3 = new C56582g3(this.A0T);
                c56582g3.A0E = ImmutableList.copyOf((Collection) arrayListA0t);
                this.A0T = c56582g3.A00();
            }
            if ((zA00 || zA002) && (montageViewerFragment = this.A0V) != null) {
                long jA1X = A1X();
                MontageCard montageCard2 = this.A0T;
                C30291EGv c30291EGv = montageViewerFragment.A0M;
                if (c30291EGv != null) {
                    c30291EGv.A0A(montageCard2, jA1X, false);
                }
                A0H();
                EHU ehu = this.A0W;
                C02M.A05("MontageViewerPageController.onSeeenSheetDataUpdatedMontageViewerViewControllers", 2131915614);
                try {
                    C4GG c4ggA0e = C18N.A0e(ehu.A03);
                    while (c4ggA0e.hasNext()) {
                        c4ggA0e.next();
                    }
                    C02M.A00(307604110);
                } catch (Throwable th) {
                    C02M.A00(1516475264);
                    throw th;
                }
            }
            MontageViewerFragment montageViewerFragment2 = this.A0V;
            if (montageViewerFragment2 == null || montageViewerFragment2.A0n) {
                C18N.A0I(this.A1Q).DBI(__redex_internal_original_name, "Trying to open seen sheet on destroyed viewer");
            } else if (this.A13) {
                A1d();
                if (A1j()) {
                    this.A13 = false;
                }
            }
        }
    }

    public void A1g(boolean z) {
        EHU ehu = this.A0W;
        EHW ehw = ehu.A02;
        C24750yX.A0F(ehw);
        if (ehw.A02().A07 != z) {
            EHW ehw2 = ehu.A02;
            C24750yX.A0F(ehw2);
            C24750yX.A0F(ehw2);
            EHX ehxA01 = ehw2.A01();
            ehxA01.A07 = z;
            EHW.A00(ehxA01, ehw2);
        }
        if (z) {
            A1b();
            C43961wV c43961wV = this.A0p;
            if (c43961wV.A05()) {
                c43961wV.A00.setVisibility(4);
                InterfaceC76263er interfaceC76263er = c43961wV.A03;
                if (interfaceC76263er != null) {
                    interfaceC76263er.C8L();
                }
            }
            this.A05.setVisibility(8);
            this.A03.setVisibility(8);
            this.A06.setVisibility(8);
            this.A07.setVisibility(8);
            this.A0Z.A02(true);
        } else {
            A0n(this);
            C43961wV c43961wV2 = this.A0p;
            if (c43961wV2.A05()) {
                c43961wV2.A04();
            }
            this.A05.setVisibility(AbstractC165627oS.A01(A0p() ? 1 : 0));
            this.A03.setVisibility(AbstractC30282EGl.A01(this) ^ true ? 0 : 8);
            A0g(this);
            this.A0Z.A02(false);
        }
        A0m(this);
    }

    public void A1h(boolean z) {
        EHU ehu = this.A0W;
        if (ehu != null) {
            EHW ehw = ehu.A02;
            if (ehw == null) {
                C24750yX.A0F(ehw);
            }
            if (ehw.A02().A03 != z) {
                EHW ehw2 = ehu.A02;
                if (ehw2 == null) {
                    C24750yX.A0F(ehw2);
                    C24750yX.A0F(ehw2);
                }
                EHX ehxA01 = ehw2.A01();
                ehxA01.A03 = z;
                ehw2.A03(new MontageViewerPageFragmentModel(ehxA01));
            }
        }
    }

    @NeverInline
    public void A1i(boolean z) {
        FbUserSession fbUserSession = this.A0E;
        Preconditions.checkNotNull(fbUserSession);
        if (C2Pl.A00(fbUserSession)) {
            this.A0X.A00(z);
        }
        if (this.A0T != null) {
            Object objA0A = A0A(this);
            if (objA0A instanceof HSZ) {
                ((HSZ) objA0A).D1b(z);
            }
        }
    }

    public boolean A1j() {
        MontageCard montageCard = this.A0T;
        return montageCard != null && montageCard.A0Q;
    }

    public boolean A1k() {
        return isAdded() && !isHidden() && this.mUserVisibleHint;
    }

    @Override // p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        AbstractC34186GBk abstractC34186GBkA0A;
        if (this.A0T == null || (abstractC34186GBkA0A = A0A(this)) == null) {
            return true;
        }
        FbUserSession fbUserSession = this.A0E;
        if (fbUserSession == null) {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        if (!(abstractC34186GBkA0A instanceof EI4)) {
            return true;
        }
        C43961wV c43961wV = ((EI4) abstractC34186GBkA0A).A03;
        return !c43961wV.A05() || c43961wV.A01().getScrollY() == 0;
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxx(Throwable th) {
        EnumC54922cc enumC54922cc;
        int i;
        String message;
        if (th == null) {
            C18960nH.A0E(__redex_internal_original_name, "Montage viewer content failed to load");
        } else {
            C18960nH.A0Q(__redex_internal_original_name, th, "Montage viewer content failed to load");
        }
        C273418w c273418w = this.A2S.A00;
        C273418w.A0C(c273418w).markerAnnotate(13248089, "marker_end_reason", "content_load_failed");
        C273418w.A0C(c273418w).markerEnd(13248089, (short) 3);
        C18960nH.A0E("MontageViewerInboxTrayPlayMediaLogger", "marker_end_reason: fail content_load_failed");
        A0Z(this);
        MontageCard montageCard = this.A0T;
        if (montageCard != null && (enumC54922cc = montageCard.A07) != null && th != null && ((EnumC54922cc.A06 != enumC54922cc || ((th instanceof RuntimeException) && (message = th.getMessage()) != null && !message.contains("URL_EXPIRED") && !message.contains("ERROR_IO") && !message.contains("ATOM_PARSE_ERROR"))) && (i = this.A14) < 1)) {
            this.A14 = i + 1;
            C30280EGi c30280EGiA04 = A04(this);
            MontageBucket montageBucket = this.A0S;
            c30280EGiA04.A0A(montageBucket != null ? ECH.A0x(montageBucket) : null, "story_load_auto_retry");
            if (this.A0t && C18N.A1X(this.A23, 2378183852052649963L)) {
                this.A0t = false;
            }
            A0A(this).A03(this.A0T);
            if (C18N.A1X(this.A23, 72340842836793293L)) {
                this.A0W.A01();
                return;
            }
            return;
        }
        C30290EGu c30290EGu = (C30290EGu) this.A2I.get();
        MontageCard montageCard2 = this.A0T;
        if (montageCard2 != null) {
            String str = (montageCard2.A01() == null || montageCard2.A01().isEmpty()) ? "" : ECF.A0j(montageCard2.A01(), 0).A0K;
            String strValueOf = String.valueOf(montageCard2.A03);
            String str2 = montageCard2.A0G;
            C24750yX.A0C(str2);
            boolean zA00 = EIF.A00(montageCard2.A0J);
            String str3 = zA00 ? "28790" : "2048";
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30290EGu.A02), C18M.A00(1496));
            C30500EQf c30500EQf = new C30500EQf();
            c30500EQf.A07("media_id", str);
            C30507EQm c30507EQm = new C30507EQm();
            String str4 = montageCard2.A0K;
            if (str4 == null) {
                str4 = "";
            }
            c30507EQm.A07("optimistic_client_id", str4);
            C30508EQn c30508EQn = new C30508EQn();
            c30508EQn.A07("owner_id", "");
            c30508EQn.A07("bucket_id", strValueOf);
            c30508EQn.A07("story_id", str2);
            AbstractC165607oQ.A1I(c30508EQn, "story_source", zA00 ? 1 : 0);
            c30508EQn.A07("sender_fbtype", str3);
            C30506EQl c30506EQl = new C30506EQl();
            c30506EQl.A07("session_id", "");
            Double dA0D = A0D(c30506EQl);
            C30501EQg c30501EQg = new C30501EQg();
            Long lA0s = ECI.A0s();
            c30501EQg.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0s);
            c30501EQg.A06(Property.ICON_TEXT_FIT_WIDTH, lA0s);
            C30504EQj c30504EQj = new C30504EQj();
            c30504EQj.A04("original_bit_rate", dA0D);
            c30504EQj.A04("length_in_sec", dA0D);
            C30503EQi c30503EQi = new C30503EQi();
            c30503EQi.A02(c30504EQj, "video");
            C30502EQh c30502EQh = new C30502EQh();
            c30502EQh.A07("raw_type", C30290EGu.A00(montageCard2));
            c30502EQh.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0s);
            c30502EQh.A06(Property.ICON_TEXT_FIT_WIDTH, lA0s);
            c30502EQh.A02(c30501EQg, "downsized_dimensions");
            c30502EQh.A02(c30503EQi, "subtype_attrs");
            C30505EQk c30505EQk = new C30505EQk();
            c30505EQk.A02(c30502EQh, "client_data");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7h(c30500EQf, "media");
                A0R(c30507EQm, c30508EQn, c30506EQl, c30505EQk, c62112rgA0A);
            }
        }
        if (this.A0S != null) {
            A04(this).A04(this.A0S, this.A0a);
        }
        C30280EGi c30280EGiA042 = A04(this);
        MontageBucket montageBucket2 = this.A0S;
        c30280EGiA042.A08(montageBucket2 != null ? ECH.A0x(montageBucket2) : null, th == null ? "" : th.getMessage());
        EIY eiy = (EIY) ECG.A0t(this.A0M);
        MontageBucket montageBucket3 = this.A0S;
        String message2 = th != null ? th.getMessage() : "";
        synchronized (eiy) {
            if (EIY.A00(eiy, montageBucket3)) {
                AbstractC93744aC.A0O(eiy.A02).flowMarkError(eiy.A01, AbstractC33176FlD.A00(C0RG.A01), message2);
            }
        }
        this.A0t = true;
        this.A0s = false;
        this.A0x = false;
        A0M();
        long jA02 = A02(this);
        A0P(jA02);
        this.A0W.A05(true);
        AbstractC93734aB.A0I(this.A1R).postDelayed(this.A25, jA02);
        this.A0p.A03();
        C30313EHt c30313EHt = this.A0j;
        if (c30313EHt != null) {
            c30313EHt.A01();
        }
        FhG fhG = this.A0c;
        if (fhG != null) {
            fhG.A01();
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxy() {
        this.A0t = false;
    }

    @Override // p000X.InterfaceC36391HQq
    public void By1() {
        if (this.A0T != null) {
            boolean z = C18P.A0D(this.A1O) - 3000 < this.A02;
            int iA01 = A01(this);
            if (iA01 != 0 && this.A00 != iA01 && z) {
                if (this.A0T != null) {
                    A0l(this);
                    A0n(this);
                    return;
                }
                return;
            }
            EIY eiy = (EIY) ECG.A0t(this.A0M);
            MontageBucket montageBucket = this.A0S;
            synchronized (eiy) {
                if (EIY.A00(eiy, montageBucket)) {
                    AbstractC93744aC.A0O(eiy.A02).flowMarkPoint(eiy.A01, AbstractC33176FlD.A00(C0RG.A0j));
                }
            }
            FhG fhG = this.A0c;
            if (fhG != null) {
                fhG.A06(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x00f3  */
    @Override // p000X.InterfaceC36391HQq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void By2() {
        String str;
        MontageViewerFragment montageViewerFragment;
        if (this.A0T == null) {
            A0Z(this);
        }
        this.A0s = true;
        A0M();
        if (this.A0S != null) {
            A04(this).A04(this.A0S, this.A0a);
        }
        boolean zIsResumed = isResumed();
        C30280EGi c30280EGiA04 = A04(this);
        MontageBucket montageBucket = this.A0S;
        if (zIsResumed) {
            c30280EGiA04.A07(montageBucket != null ? ECH.A0x(montageBucket) : null, C0RG.A01);
        } else {
            c30280EGiA04.A0B(montageBucket != null ? ECH.A0x(montageBucket) : null, "backgrounded_viewer", null);
        }
        EIY eiy = (EIY) ECG.A0t(this.A0M);
        MontageBucket montageBucket2 = this.A0S;
        synchronized (eiy) {
            if (EIY.A00(eiy, montageBucket2)) {
                AbstractC93744aC.A0O(eiy.A02).flowMarkPoint(eiy.A01, AbstractC33176FlD.A00(C0RG.A00));
            }
        }
        if (A0A(this) instanceof HSZ) {
            this.A0d.A07(A02(this));
        } else {
            this.A16 = C18P.A0D(this.A1O) - this.A15;
            long jA02 = A02(this);
            A0P(jA02);
            AbstractC93734aB.A0I(this.A1R).postDelayed(this.A25, jA02);
        }
        EHU ehu = this.A0W;
        FbUserSession fbUserSession = this.A0E;
        A02(this);
        ehu.A03(fbUserSession);
        if (this.A0T != null) {
            EIW eiw = (EIW) ECG.A0t(this.A0L);
            String str2 = this.A0T.A0G;
            C24750yX.A0G(str2, 0);
            HashSet hashSet = eiw.A06;
            if (!hashSet.contains(str2)) {
                eiw.A00++;
                hashSet.add(str2);
            }
        }
        FhG fhG = this.A0c;
        if (fhG != null) {
            fhG.A02();
            this.A0c.A07(this, C18P.A0D(this.A1O) - this.A01);
        }
        if (!this.A0t && !this.A0u) {
            MontageCard montageCard = this.A0T;
            if (montageCard == null || (str = montageCard.A0G) == null || (montageViewerFragment = this.A0V) == null || !montageViewerFragment.A1d.contains(str)) {
                MontageCard montageCard2 = this.A0T;
                if (montageCard2 != null) {
                    String str3 = montageCard2.A0J;
                    if (EIF.A02(str3) || EIF.A00(str3)) {
                        A0Z(this);
                        MontageCard montageCard3 = this.A0T;
                        if (montageCard3 != null && montageCard3.A0R && !montageCard3.A0Q) {
                            EKI eki = (EKI) ECG.A0t(this.A0K);
                            MontageCard montageCard4 = this.A0T;
                            HN1 hn1 = eki.A01;
                            if (montageCard4 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            hn1.BiL(montageCard4);
                            Object objA0D = C273418w.A0D(eki.A00);
                            String str4 = montageCard4.A0G;
                            C24750yX.A0C(str4);
                            AbstractC42681u7.A02(null, null, new C22550AnU(objA0D, str4, null, 32), AbstractC93754aD.A10(), 3);
                            this.A0u = true;
                            FhG fhG2 = this.A0c;
                            if (fhG2 != null) {
                                MontageCard montageCard5 = this.A0T;
                                EHS ehs = (EHS) fhG2;
                                switch (ehs.f1662$t) {
                                    case 1:
                                    case 3:
                                        MontageViewerFragment montageViewerFragment2 = (MontageViewerFragment) ehs.A00;
                                        if (MontageViewerFragment.A0m(this, montageViewerFragment2)) {
                                            montageViewerFragment2.A0s = true;
                                            montageViewerFragment2.A1d.add(montageCard5.A0G);
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                    }
                }
            } else {
                this.A0u = true;
            }
        }
        if (this.A0z) {
            A0n(this);
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void By3() {
        if (this.A0T == null) {
            A0Z(this);
        }
        boolean z = !this.A0t;
        if (z) {
            C30290EGu c30290EGu = (C30290EGu) this.A2I.get();
            FbUserSession fbUserSession = this.A0E;
            if (fbUserSession != null) {
                MontageCard montageCard = this.A0T;
                if (montageCard != null) {
                    String str = (montageCard.A01() == null || montageCard.A01().isEmpty()) ? "" : ECF.A0j(montageCard.A01(), 0).A0K;
                    String strValueOf = String.valueOf(montageCard.A03);
                    String str2 = montageCard.A0G;
                    C24750yX.A0C(str2);
                    boolean zA00 = EIF.A00(montageCard.A0J);
                    String str3 = zA00 ? "28790" : "2048";
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c30290EGu.A02), "ls_media_view_load_success");
                    C30509EQo c30509EQo = new C30509EQo();
                    c30509EQo.A07("media_id", str);
                    C30516EQv c30516EQv = new C30516EQv();
                    String str4 = montageCard.A0K;
                    if (str4 == null) {
                        str4 = "";
                    }
                    c30516EQv.A07("optimistic_client_id", str4);
                    C30517EQw c30517EQw = new C30517EQw();
                    c30517EQw.A07("owner_id", "");
                    c30517EQw.A07("bucket_id", strValueOf);
                    c30517EQw.A07("story_id", str2);
                    AbstractC165607oQ.A1I(c30517EQw, "story_source", zA00 ? 1 : 0);
                    c30517EQw.A07("sender_fbtype", str3);
                    C30515EQu c30515EQu = new C30515EQu();
                    c30515EQu.A07("session_id", "");
                    Double dA0D = A0D(c30515EQu);
                    C30510EQp c30510EQp = new C30510EQp();
                    Long lA0s = ECI.A0s();
                    c30510EQp.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0s);
                    c30510EQp.A06(Property.ICON_TEXT_FIT_WIDTH, lA0s);
                    C30513EQs c30513EQs = new C30513EQs();
                    c30513EQs.A04("original_bit_rate", dA0D);
                    c30513EQs.A04("length_in_sec", dA0D);
                    C30512EQr c30512EQr = new C30512EQr();
                    c30512EQr.A02(c30513EQs, "video");
                    C30511EQq c30511EQq = new C30511EQq();
                    c30511EQq.A07("raw_type", C30290EGu.A00(montageCard));
                    c30511EQq.A06(Property.ICON_TEXT_FIT_HEIGHT, lA0s);
                    c30511EQq.A06(Property.ICON_TEXT_FIT_WIDTH, lA0s);
                    c30511EQq.A02(c30510EQp, "downsized_dimensions");
                    c30511EQq.A02(c30512EQr, "subtype_attrs");
                    C30514EQt c30514EQt = new C30514EQt();
                    c30514EQt.A02(c30511EQq, "client_data");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7h(c30509EQo, "media");
                        A0R(c30516EQv, c30517EQw, c30515EQu, c30514EQt, c62112rgA0A);
                    }
                }
                this.A0x = true;
                A0I();
                A0n(this);
                EHW ehw = this.A0W.A02;
                if (ehw == null) {
                    C24750yX.A0F(ehw);
                }
                if (ehw.A02().A0D) {
                    A1i(true);
                }
                if (AbstractC30282EGl.A01(this) && (A0A(this) instanceof HSZ)) {
                    A0o(this, false);
                    return;
                }
                return;
            }
            Preconditions.checkNotNull(fbUserSession);
        } else {
            Preconditions.checkArgument(z);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.HQ5
    public void Cxe(int i) {
        AbstractC165617oR.A11(this.A17, i);
    }

    @Override // p000X.HQ5
    public void Cxf(Drawable drawable) {
        this.A17.setBackground(drawable);
    }

    @Override // p000X.HQ5
    public void DIu(float f) {
        this.A0d.A05(Math.min(Math.max(0.0f, f), 1.0f));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1223750612);
        String strA0E = A0E(this.mArguments);
        C0M4 c0m4 = this.A0J;
        if (c0m4 != null) {
            ((C30280EGi) c0m4.get()).A0A(strA0E, "viewer_page_fragment_on_create_view_start");
            View viewA0C = ECF.A0C(layoutInflater.cloneInContext(requireContext()), viewGroup, C01932._name_removed__res_0x7f1e04d8);
            c0m4 = this.A0J;
            if (c0m4 != null) {
                ((C30280EGi) c0m4.get()).A0A(strA0E, "viewer_page_fragment_on_create_view_end");
                C0DX.A08(-1574905697, iA02);
                return viewA0C;
            }
        }
        Preconditions.checkNotNull(c0m4);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        HRE hre;
        int iA02 = C0DX.A02(-56879200);
        A0l(this);
        AbstractC34186GBk abstractC34186GBk = this.A1F;
        if (abstractC34186GBk != null) {
            if ((abstractC34186GBk instanceof EI6) && (hre = ((EI6) abstractC34186GBk).A06) != null) {
                hre.Cn1();
            }
            this.A1F.A02();
        }
        AbstractC34186GBk abstractC34186GBk2 = this.A1C;
        if (abstractC34186GBk2 != null) {
            abstractC34186GBk2.A02();
        }
        EHU ehu = this.A0W;
        C02M.A05("MontageViewerPageController.onDestroyMontageViewerViewControllers", -2078449680);
        try {
            C4GG c4ggA0e = C18N.A0e(ehu.A03);
            while (c4ggA0e.hasNext()) {
                AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                if (abstractC30302EHh instanceof C30304EHj) {
                    LithoView lithoView = (LithoView) abstractC30302EHh.A00;
                    if (lithoView != null) {
                        lithoView.A0y();
                    }
                } else if (abstractC30302EHh instanceof C30311EHq) {
                    ((C30311EHq) abstractC30302EHh).A03 = true;
                } else if (abstractC30302EHh instanceof C30303EHi) {
                    EHW ehw = abstractC30302EHh.A06;
                    EHX ehx = new EHX(ehw.A02());
                    ehx.A09 = false;
                    EHW.A00(ehx, ehw);
                }
            }
            C02M.A00(2044127531);
            C30313EHt c30313EHt = this.A0j;
            if (c30313EHt != null) {
                c30313EHt.A01 = null;
            }
            C30318EHz c30318EHz = this.A0i;
            if (c30318EHz != null) {
                c30318EHz.A00 = null;
                C22627Aop c22627Aop = (C22627Aop) C273418w.A0D(c30318EHz.A07);
                EI0 ei0 = c30318EHz.A08;
                synchronized (c22627Aop) {
                    C24750yX.A0G(ei0, 0);
                    c22627Aop.A05.remove(ei0);
                }
                InterfaceC880948m interfaceC880948m = c30318EHz.A04;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                InterfaceC880948m interfaceC880948m2 = c30318EHz.A02;
                if (interfaceC880948m2 != null) {
                    interfaceC880948m2.ADv(null);
                }
                InterfaceC880948m interfaceC880948m3 = c30318EHz.A03;
                if (interfaceC880948m3 != null) {
                    interfaceC880948m3.ADv(null);
                }
            }
            MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = this.A0e;
            if (montageViewerQuickRepliesOverlay != null) {
                montageViewerQuickRepliesOverlay.A02 = HKY.A00;
                montageViewerQuickRepliesOverlay.A01 = HKZ.A00;
                montageViewerQuickRepliesOverlay.A03 = C36224HKa.A00;
                montageViewerQuickRepliesOverlay.A00 = null;
            }
            C30281EGj c30281EGjA1Y = A1Y();
            if (c30281EGjA1Y != null) {
                C30317EHx c30317EHxA00 = C30281EGj.A00(c30281EGjA1Y);
                EHF ehf = this.A20;
                C24750yX.A0G(ehf, 0);
                c30317EHxA00.A00.A04(ehf);
                View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1882);
                EGk eGk = (EGk) c30281EGjA1Y.A01(EGk.class);
                C24750yX.A0G(viewA07, 0);
                eGk.A01.remove(viewA07);
            }
            this.A09 = null;
            this.A08 = null;
            this.A19 = null;
            super.onDestroyView();
            C0DX.A08(828331578, iA02);
        } catch (Throwable th) {
            C02M.A00(-291501050);
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1940044490);
        super.onPause();
        A1b();
        this.A0y = false;
        AbstractC34186GBk abstractC34186GBk = this.A1C;
        if (abstractC34186GBk != null) {
            F1R f1r = (F1R) abstractC34186GBk;
            C30371EKd c30371EKd = (C30371EKd) C1C7.A04(f1r.A03, 101160);
            InterfaceC36298HMz interfaceC36298HMz = f1r.A0A;
            C24750yX.A0G(interfaceC36298HMz, 0);
            c30371EKd.A03.remove(interfaceC36298HMz);
        }
        EI1 ei1 = this.A1G;
        if (ei1 != null) {
            ei1.A06 = null;
        }
        this.A0W.A02();
        C0DX.A08(2018742937, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(883633051);
        super.onResume();
        if (!AbstractC30282EGl.A01(this)) {
            ((C46M) this.A1i.get()).A7L(this.A2V);
        }
        A0K();
        if (A0B().A04()) {
            A0i(this);
        }
        C30318EHz c30318EHz = this.A0i;
        if (c30318EHz != null) {
            C43961wV c43961wV = c30318EHz.A09;
            if (c43961wV != null) {
                c43961wV.A03();
            }
            C30318EHz c30318EHz2 = this.A0i;
            MontageCard montageCard = this.A0T;
            if (montageCard != null && montageCard.A0A != null) {
                String str = montageCard.A0G;
                C24750yX.A0C(str);
                AbstractC18180ln.A0g(str);
                c30318EHz2.A00();
            }
        }
        C0DX.A08(-602906108, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1560776436);
        super.onStart();
        A0L();
        C0DX.A08(-2052380202, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x001e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStop() {
        int iA02 = C0DX.A02(424002683);
        if (A1j()) {
            ((EJW) this.A29.get()).A04();
        } else if (this.A0T != null) {
            this.A2C.get();
            if (C6GH.A03(this.A0T)) {
            }
        }
        if (!AbstractC30282EGl.A01(this)) {
            ((C46M) this.A1i.get()).CpP(this.A2V);
        }
        super.onStop();
        C0DX.A08(321513133, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02d0  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        int i;
        int i2;
        ViewStub viewStub;
        C30310EHp c30310EHp;
        int i3;
        long j;
        C30280EGi c30280EGiA04;
        super.onViewCreated(view, bundle);
        String strA0E = A0E(this.mArguments);
        C30337EIt c30337EIt = this.A2S;
        String str = strA0E != null ? strA0E : "";
        C273418w.A0C(c30337EIt.A00).markerPoint(13248089, "view_pager_created", AbstractC10760Rg.A0Z("bucketId: ", str));
        if (str.length() == 0) {
            C18960nH.A0E("MontageViewerInboxTrayPlayMediaLogger", "view_pager_created bucketId is empty");
        }
        A04(this).A0A(strA0E, "viewer_page_fragment_view_created_start");
        this.A17 = (FrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ec2);
        this.A0d = (MontageProgressIndicatorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b122e);
        this.A0Z = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05b0);
        this.A0A = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ccc);
        this.A09 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1818);
        this.A0D = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1803);
        this.A0C = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1704);
        this.A08 = (LinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e9f);
        this.A19 = (ConstraintLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0eba);
        this.A0B = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e9e);
        this.A0m = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b0ea0);
        this.A18 = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0eab);
        this.A0l = (UserTileView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1808);
        this.A05 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0de2);
        this.A03 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0480);
        this.A06 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0f36);
        this.A07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b17d0);
        this.A04 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b096a);
        this.A0p = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b12e5);
        this.A0o = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1293);
        this.A1I = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b16d0);
        this.A1J = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1313);
        this.A0n = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b0853);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b12e4);
        if (!AbstractC30282EGl.A01(this)) {
            i = ((C4IH) C272118f.A01(67605)).A03(C0RG.A0C) ? 8 : 0;
        }
        viewA07.setVisibility(i);
        this.A0X = new C1278160i(requireContext());
        FbUserSession fbUserSession = this.A0E;
        Preconditions.checkNotNull(fbUserSession);
        if (C2Pl.A00(fbUserSession)) {
            C1278160i c1278160i = this.A0X;
            Preconditions.checkNotNull(this.A0E);
            this.A0w = ECG.A1Z(C273418w.A0B(c1278160i.A01), C1DM.A4d);
        }
        if (AbstractC30282EGl.A01(this)) {
            this.A0d.setVisibility(4);
        }
        Context contextRequireContext = requireContext();
        C22617Aoc c22617Aoc = new C22617Aoc(this, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A23;
        this.A0h = new C30296EHb(contextRequireContext, c22617Aoc, Boolean.valueOf(mobileConfigUnsafeContext.Ac4(72340842838366179L)), mobileConfigUnsafeContext.Ac4(72340842836662219L));
        EHU ehu = this.A0W;
        ViewStub viewStub2 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ebb);
        FbUserSession fbUserSession2 = this.A0E;
        Preconditions.checkNotNull(fbUserSession2);
        boolean zA0Q = C24750yX.A0Q(0, viewStub2, fbUserSession2);
        ehu.A00 = viewStub2;
        C273418w.A0G(ehu.A0D);
        EGJ egj = ehu.A0E;
        C30281EGj c30281EGjA1Y = egj.A1Y();
        EHW ehw = ehu.A02;
        if (ehw == null) {
            C24750yX.A0F(ehw);
        }
        ehu.A01 = new C30300EHf(c30281EGjA1Y, ehw);
        C02M.A05("MontageViewerPageController.initMontageViewerViewControllers", -1123544691);
        try {
            viewStub = ehu.A00;
        } catch (Throwable th) {
            th = th;
            i2 = 993484835;
        }
        if (viewStub != null) {
            View viewInflate = viewStub.inflate();
            if (viewInflate == null) {
                C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.resources.ui.FbFrameLayout");
                throw C0RU.createAndThrow();
            }
            FbFrameLayout fbFrameLayout = (FbFrameLayout) viewInflate;
            RoundedCornersFrameLayout roundedCornersFrameLayout = (RoundedCornersFrameLayout) fbFrameLayout.findViewById(R.id._name_removed__res_0x7f0b1353);
            EHT eht = ehu.A0F;
            if (eht.A02 && roundedCornersFrameLayout != null) {
                C113595Um c113595Um = (C113595Um) C272118f.A01(67301);
                int iA07 = c113595Um.A07();
                int i4 = (iA07 * 16) / 9;
                if (i4 <= c113595Um.A05()) {
                    roundedCornersFrameLayout.setLayoutParams(new FrameLayout.LayoutParams(iA07, i4));
                }
                roundedCornersFrameLayout.setCornerRadius(roundedCornersFrameLayout.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
            }
            C273418w.A0G(ehu.A0C);
            C30301EHg c30301EHg = new C30301EHg(fbFrameLayout, fbUserSession2, ehu.A01);
            C30300EHf c30300EHf = ehu.A01;
            AbstractC30282EGl.A00(egj.mArguments);
            F1a f1a = new F1a(fbFrameLayout, c30300EHf, R.id._name_removed__res_0x7f0b0975);
            C273418w.A0G(ehu.A06);
            C30300EHf c30300EHf2 = ehu.A01;
            EnumC143056mU enumC143056mU = egj.A0b;
            if (enumC143056mU == null) {
                enumC143056mU = EnumC143056mU.A0X;
            }
            C30304EHj c30304EHj = new C30304EHj(fbFrameLayout, fbUserSession2, c30300EHf2, enumC143056mU);
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) c30301EHg);
            builder.add((Object) f1a);
            builder.add((Object) c30304EHj);
            HTL htl = (HTL) C273418w.A0D(ehu.A07);
            C30300EHf c30300EHf3 = ehu.A01;
            AbstractC272018e.A0F(htl);
            try {
                C30303EHi c30303EHi = new C30303EHi(fbFrameLayout, fbUserSession2, c30300EHf3, eht);
                AbstractC272018e.A0D();
                builder.add((Object) c30303EHi);
                HTL htl2 = (HTL) C273418w.A0D(ehu.A08);
                C30300EHf c30300EHf4 = ehu.A01;
                EnumC143056mU enumC143056mU2 = egj.A0b;
                AbstractC272018e.A0F(htl2);
                C30306EHl c30306EHl = new C30306EHl(fbFrameLayout, fbUserSession2, c30300EHf4, enumC143056mU2);
                AbstractC272018e.A0D();
                builder.add((Object) c30306EHl);
                C273418w.A0G(ehu.A09);
                C30300EHf c30300EHf5 = ehu.A01;
                if (AbstractC30282EGl.A01(egj)) {
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36322761761836395L);
                    int i5 = R.id._name_removed__res_0x7f0b1311;
                    if (!zA1X) {
                        i5 = R.id._name_removed__res_0x7f0b1312;
                    }
                    builder.add((Object) new C30308EHn(fbFrameLayout, fbUserSession2, c30300EHf5, i5));
                    C273418w.A0G(ehu.A05);
                    builder.add((Object) new C30307EHm(fbFrameLayout, fbUserSession2, ehu.A01));
                    C273418w.A0G(ehu.A04);
                    builder.add((Object) new C30309EHo(fbFrameLayout, fbUserSession2, ehu.A01));
                    if (C18N.A1X(C1CO.A03(), 72340842838300642L)) {
                        HTL htl3 = (HTL) C273418w.A0D(ehu.A0A);
                        C30300EHf c30300EHf6 = ehu.A01;
                        AbstractC272018e.A0F(htl3);
                        c30310EHp = new C30310EHp(fbFrameLayout, fbUserSession2, c30300EHf6, R.id._name_removed__res_0x7f0b0800);
                    } else {
                        HTL htl4 = (HTL) C273418w.A0D(ehu.A0A);
                        C30300EHf c30300EHf7 = ehu.A01;
                        AbstractC272018e.A0F(htl4);
                        c30310EHp = new C30310EHp(fbFrameLayout, fbUserSession2, c30300EHf7, R.id._name_removed__res_0x7f0b1417);
                    }
                    AbstractC272018e.A0D();
                    builder.add((Object) c30310EHp);
                    C273418w.A0G(ehu.A0B);
                    ehu.A03 = ECF.A14(builder, new C30311EHq(fbFrameLayout, fbUserSession2, ehu.A01));
                    i3 = 2052932154;
                }
            } catch (Throwable th2) {
                AbstractC272018e.A0D();
                throw th2;
            }
            C02M.A00(i2);
            throw th;
        }
        i3 = 2021385337;
        C02M.A00(i3);
        MontageViewerQuickRepliesOverlay montageViewerQuickRepliesOverlay = (MontageViewerQuickRepliesOverlay) AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b1275).A01();
        this.A0e = montageViewerQuickRepliesOverlay;
        montageViewerQuickRepliesOverlay.A02 = new C36153HGr(this, 4);
        montageViewerQuickRepliesOverlay.A00 = new RunnableC30312EHs(this);
        this.A2G.get();
        FbUserSession fbUserSession3 = this.A0E;
        Preconditions.checkNotNull(fbUserSession3);
        C30313EHt c30313EHt = new C30313EHt(fbUserSession3, this.A28 ? this.A0e : null, AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b05a2));
        this.A0j = c30313EHt;
        c30313EHt.A01 = new C30316EHw(this);
        C30281EGj c30281EGjA1Y2 = A1Y();
        if (c30281EGjA1Y2 != null) {
            C30317EHx c30317EHxA00 = C30281EGj.A00(c30281EGjA1Y2);
            EHF ehf = this.A20;
            C24750yX.A0G(ehf, 0);
            c30317EHxA00.A00.A02(ehf);
        }
        EHU ehu2 = this.A0W;
        EnumC143056mU enumC143056mU3 = this.A0b;
        boolean z = false;
        if (enumC143056mU3 != null && (EnumC143056mU.A0O.equals(enumC143056mU3) || EnumC143056mU.A0R.equals(enumC143056mU3) || EnumC143056mU.A0S.equals(enumC143056mU3) || EnumC143056mU.A0I.equals(enumC143056mU3))) {
            z = true;
        }
        EHW ehw2 = ehu2.A02;
        if (ehw2 == null) {
            C24750yX.A0F(ehw2);
            C24750yX.A0F(ehw2);
        }
        EHX ehxA01 = ehw2.A01();
        ehxA01.A06 = z;
        EHW.A00(ehxA01, ehw2);
        this.A1J.A02 = new C35866H5e(this, 3);
        this.A0o.A02 = new C35866H5e(this, 4);
        this.A0Z.A00(new C30360EJs(this, 3));
        ViewOnClickListenerC34510Gai.A01(this.A05, this, 73);
        ViewOnClickListenerC34510Gai.A01(this.A03, this, 74);
        ViewOnClickListenerC34510Gai.A01(this.A06, this, 75);
        ViewOnClickListenerC34510Gai.A01(this.A07, this, 69);
        this.A2F.get();
        Context context = view.getContext();
        FbUserSession fbUserSession4 = this.A0E;
        Preconditions.checkNotNull(fbUserSession4);
        C30318EHz c30318EHz = new C30318EHz(context, fbUserSession4, this.A0e, null);
        c30318EHz.A00 = this.A2U;
        this.A0i = c30318EHz;
        View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1882);
        C30281EGj c30281EGjA1Y3 = A1Y();
        if (c30281EGjA1Y3 != null) {
            EGk eGk = (EGk) c30281EGjA1Y3.A01(EGk.class);
            C24750yX.A0G(viewA072, 0);
            eGk.A01.add(viewA072);
        }
        A0B();
        A0C(this);
        A07();
        A08();
        A09();
        A0f(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && bundle2.getParcelable("archived_messages") != null) {
            this.A0v = zA0Q;
            C0M4 c0m4 = this.A0O;
            if (c0m4 != null) {
                ((TVv) c0m4.get()).A0B(this.A0n.A01(), null, false, false);
                this.A0n.A03();
            }
        }
        MontageBucket montageBucket = this.A1A;
        if (montageBucket != null) {
            this.A0a = EIZ.A07;
            A1e(montageBucket);
            A04(this).A0A(ECH.A0x(this.A1A), "viewer_page_fragment_view_created_end");
            this.A1A = null;
            return;
        }
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null) {
            MontageBucket montageBucket2 = (MontageBucket) bundle3.getParcelable("montage_message_info");
            this.mArguments.remove("montage_message_info");
            if (montageBucket2 != null) {
                this.A0a = EIZ.A07;
                A1e(montageBucket2);
                c30280EGiA04 = A04(this);
                j = montageBucket2.A01.A00;
            } else {
                MontageCard montageCard = (MontageCard) this.mArguments.getParcelable("archived_messages");
                if (montageCard != null) {
                    this.A0a = EIZ.A02;
                    C30280EGi c30280EGiA042 = A04(this);
                    j = montageCard.A03;
                    String strValueOf = String.valueOf(j);
                    c30280EGiA042.A0A(strValueOf, "media_bind_start");
                    Preconditions.checkNotNull(montageCard.A07);
                    A0f(this);
                    this.A0T = montageCard;
                    A04(this).A04(this.A0S, this.A0a);
                    A0j(this);
                    A0i(this);
                    A0c(this);
                    this.A05.setVisibility(0);
                    this.A03.setVisibility(AbstractC165627oS.A01(!AbstractC30282EGl.A01(this) ? 1 : 0));
                    A0g(this);
                    this.A0d.setPosition(0, 1);
                    MontageProgressIndicatorView montageProgressIndicatorView = this.A0d;
                    MontageCard montageCard2 = this.A0T;
                    montageProgressIndicatorView.A06(montageCard2 == null ? 0L : montageCard2.A04);
                    EHU ehu3 = this.A0W;
                    C02M.A05("MontageViewerPageController.bindArchiveMontageViewerViewControllers", 570147094);
                    try {
                        C4GG c4ggA0e = C18N.A0e(ehu3.A03);
                        while (c4ggA0e.hasNext()) {
                            AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                            abstractC30302EHh.A07(montageCard);
                            EHU.A00(ehu3, abstractC30302EHh);
                        }
                        C02M.A00(1930974913);
                        this.A00 = A01(this);
                        A0e(this);
                        A0A(this).A03(this.A0T);
                        A04(this).A0A(strValueOf, "media_bind_end");
                        c30280EGiA04 = A04(this);
                    } catch (Throwable th3) {
                        th = th3;
                        i2 = 619079076;
                    }
                }
            }
            c30280EGiA04.A0A(String.valueOf(j), "viewer_page_fragment_view_created_end");
            return;
        }
        if (bundle == null) {
            throw AnonymousClass001.A0P("Invalid data passed to item fragment");
        }
    }
}
