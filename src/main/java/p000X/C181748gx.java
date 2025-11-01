package p000X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.quickreply.QuickReplyContainerView;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.UserKey;
import com.facebook.widget.text.BetterTextView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.8gx */
/* loaded from: classes5.dex */
public final class C181748gx {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public ValueAnimator A05;
    public RecyclerView A06;
    public FbUserSession A07;
    public LithoView A08;
    public EBB A09;
    public C137436cH A0A;
    public QuickReplyContainerView A0B;
    public C137466cK A0C;
    public ThreadKey A0D;
    public ThreadKey A0E;
    public ThreadSummary A0F;
    public String A0G;
    public String A0H;
    public String A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public final Context A0M;
    public final View.OnTouchListener A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;

    public C181748gx(Context context) {
        C24750yX.A0G(context, 1);
        this.A0M = context;
        this.A0Q = C273318u.A00(69134);
        this.A0O = C273518x.A00(69133);
        this.A0S = C273318u.A00(69069);
        this.A0P = C273518x.A00(65750);
        this.A0U = C273518x.A00(16426);
        this.A0R = C273318u.A01(context, 69135);
        this.A0T = C273318u.A00(67879);
        this.A04 = -1L;
        this.A0K = true;
        this.A0N = ViewOnTouchListenerC181758gy.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(final View view, final Runnable runnable, boolean z, final boolean z2) {
        C7n9 c7n9;
        int i;
        int i2;
        ValueAnimator valueAnimatorOfInt;
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ValueAnimator valueAnimator3;
        ValueAnimator valueAnimator4;
        ValueAnimator valueAnimator5;
        if (!z) {
            if (view != null) {
                int i3 = z2 ? this.A00 : 0;
                this.A01 = i3;
                view.getLayoutParams().height = i3;
                view.setVisibility(z2 ? 0 : 8);
                view.requestLayout();
                C137436cH c137436cH = this.A0A;
                if (c137436cH != null && (c7n9 = c137436cH.A02.A00.A0G) != null) {
                    c7n9.CIx();
                }
                runnable.run();
                return;
            }
            return;
        }
        if (view != null && view.isShown() == z2) {
            return;
        }
        ValueAnimator valueAnimator6 = this.A05;
        final ViewGroup.LayoutParams layoutParams = null;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
            this.A05 = null;
        }
        int i4 = this.A01;
        if (z2) {
            i = this.A00;
            boolean zA04 = A04(this, this.A0C);
            i2 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            if (zA04) {
            }
            if (view != null) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i4;
                }
                view.setVisibility(0);
                view.setClickable(false);
            }
            TimeInterpolator decelerateInterpolator = !z2 ? new DecelerateInterpolator(1.5f) : new AccelerateInterpolator(1.5f);
            valueAnimatorOfInt = ValueAnimator.ofInt(i4, i);
            this.A05 = valueAnimatorOfInt;
            if (valueAnimatorOfInt != null) {
                valueAnimatorOfInt.setStartDelay(i2);
            }
            valueAnimator = this.A05;
            if (valueAnimator != null) {
                valueAnimator.setDuration(500L);
            }
            valueAnimator2 = this.A05;
            if (valueAnimator2 != null) {
                valueAnimator2.setInterpolator(decelerateInterpolator);
            }
            valueAnimator3 = this.A05;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.95O
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator7) {
                        C7n9 c7n92;
                        C24750yX.A0G(valueAnimator7, 0);
                        Object animatedValue = valueAnimator7.getAnimatedValue();
                        if (animatedValue == null) {
                            C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            throw C0RU.createAndThrow();
                        }
                        int iA01 = AnonymousClass001.A01(animatedValue);
                        C181748gx c181748gx = this;
                        c181748gx.A01 = iA01;
                        ViewGroup.LayoutParams layoutParams2 = layoutParams;
                        if (layoutParams2 != null) {
                            layoutParams2.height = iA01;
                        }
                        View view2 = view;
                        if (view2 != null) {
                            view2.requestLayout();
                        }
                        C137436cH c137436cH2 = c181748gx.A0A;
                        if (c137436cH2 == null || (c7n92 = c137436cH2.A02.A00.A0G) == null) {
                            return;
                        }
                        c7n92.CIx();
                    }
                });
            }
            valueAnimator4 = this.A05;
            if (valueAnimator4 != null) {
                valueAnimator4.addListener(new AnimatorListenerAdapter() { // from class: X.95P
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        this.A05 = null;
                        if (!z2) {
                            AbstractC93754aD.A17(view);
                        }
                        View view2 = view;
                        if (view2 != null) {
                            view2.setClickable(true);
                        }
                        runnable.run();
                    }
                });
            }
            valueAnimator5 = this.A05;
            if (valueAnimator5 == null) {
                C0ID.A00(valueAnimator5);
                return;
            }
            return;
        }
        i = 0;
        i2 = 0;
        if (view != null) {
        }
        if (!z2) {
        }
        valueAnimatorOfInt = ValueAnimator.ofInt(i4, i);
        this.A05 = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
        }
        valueAnimator = this.A05;
        if (valueAnimator != null) {
        }
        valueAnimator2 = this.A05;
        if (valueAnimator2 != null) {
        }
        valueAnimator3 = this.A05;
        if (valueAnimator3 != null) {
        }
        valueAnimator4 = this.A05;
        if (valueAnimator4 != null) {
        }
        valueAnimator5 = this.A05;
        if (valueAnimator5 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C181748gx c181748gx, C137466cK c137466cK, InterfaceC187048r6 interfaceC187048r6, boolean z) {
        LithoView lithoView;
        BetterTextView betterTextView;
        BetterTextView betterTextView2;
        if (c181748gx.A06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C95L c95l = (C95L) C273418w.A0D(c181748gx.A0Q);
        boolean z2 = c181748gx.A0L;
        c95l.A00 = fbUserSession;
        c95l.A02 = c137466cK;
        if (interfaceC187048r6 != null) {
            c95l.A03 = interfaceC187048r6;
        }
        c95l.A04 = z2;
        c95l.A07();
        if (!c181748gx.A0J) {
            c181748gx.A0J = true;
        }
        c181748gx.A0C = c137466cK;
        QuickReplyContainerView quickReplyContainerView = c181748gx.A0B;
        if (quickReplyContainerView != null) {
            quickReplyContainerView.A0U(interfaceC187048r6 != null ? interfaceC187048r6.B0P() : null, ((C96H) C273418w.A0D(c181748gx.A0S)).A00(c181748gx.A0C));
        }
        Runnable runnableC21605ATd = new RunnableC21605ATd(fbUserSession, c181748gx, c137466cK);
        if (!A03(fbUserSession, c181748gx, c137466cK)) {
            RecyclerView recyclerView = c181748gx.A06;
            if (recyclerView != null) {
                recyclerView.A0w(0);
            }
            QuickReplyContainerView quickReplyContainerView2 = c181748gx.A0B;
            c181748gx.A00(quickReplyContainerView2 != null ? quickReplyContainerView2.A02 : null, runnableC21605ATd, z, true);
            return;
        }
        AbstractC93754aD.A17(c181748gx.A06);
        Context context = c181748gx.A0M;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        C271918d c271918dA00 = C271918d.A00(68508);
        ThreadKey threadKey = c181748gx.A0E;
        if ((threadKey == null || !C24750yX.areEqual(c181748gx.A0D, threadKey)) && !((C208469vO) c271918dA00.get()).A00(context, fbUserSession)) {
            ThreadKey threadKey2 = c181748gx.A0E;
            if (threadKey2 != null) {
                UserKey userKeyA0P = AbstractC93744aC.A0P(threadKey2.A02);
                C2BR c2br = (C2BR) C273318u.A05(context, 66826);
                C24750yX.A0F(userKeyA0P);
                c2br.A00(context, fbUserSession, userKeyA0P).A01(new C21189ABt(c181748gx, migColorScheme, 0));
            }
            lithoView = c181748gx.A08;
            if (lithoView != null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C95K c95k = new C95K(c181748gx);
            MigColorScheme migColorScheme2 = (MigColorScheme) C273318u.A05(context, 66203);
            ThreadSummary threadSummary = c181748gx.A0F;
            C24750yX.A0G(migColorScheme2, 1);
            C24991Boi c24991Boi = new C24991Boi();
            c24991Boi.A04 = migColorScheme2;
            c24991Boi.A02 = c137466cK;
            c24991Boi.A01 = c95k;
            c24991Boi.A00 = fbUserSession;
            c24991Boi.A03 = threadSummary;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24991Boi);
            c181748gx.A00(lithoView, runnableC21605ATd, z, true);
            return;
        }
        if (c181748gx.A0D == null) {
            c181748gx.A0D = c181748gx.A0E;
            c271918dA00.get();
            C6XW.A00((C6XW) AbstractC272018e.A07(context, 132832)).A03(fbUserSession, C5U1.A00, true);
        }
        QuickReplyContainerView quickReplyContainerView3 = c181748gx.A0B;
        if (quickReplyContainerView3 != null && (betterTextView2 = quickReplyContainerView3.A03) != null) {
            C27828D8k.A00.A01(context, betterTextView2, "mux_label_automigration_greetings", new C22475AmF(c181748gx, 9), migColorScheme.AwF());
        }
        QuickReplyContainerView quickReplyContainerView4 = c181748gx.A0B;
        if (quickReplyContainerView4 != null && (betterTextView = quickReplyContainerView4.A03) != null) {
            betterTextView.setVisibility(0);
        }
        lithoView = c181748gx.A08;
        if (lithoView != null) {
        }
    }

    public static final void A02(final C181748gx c181748gx, final Runnable runnable, boolean z) {
        BetterTextView betterTextView;
        C137466cK c137466cK = c181748gx.A0C;
        if (c137466cK == null || !c137466cK.A00()) {
            if (c181748gx.A06 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c181748gx.A0C = null;
            Runnable runnable2 = new Runnable() { // from class: X.953
                public static final String __redex_internal_original_name = "QuickReplyController$hideQuickReply$internalEndAction$2";

                @Override // java.lang.Runnable
                public final void run() {
                    C181748gx c181748gx2 = this.A00;
                    C95L c95l = (C95L) C273418w.A0D(c181748gx2.A0Q);
                    boolean z2 = c181748gx2.A0L;
                    FbUserSession fbUserSession = c181748gx2.A07;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c95l.A00 = fbUserSession;
                    c95l.A02 = null;
                    c95l.A04 = z2;
                    c95l.A07();
                    Runnable runnable3 = runnable;
                    if (runnable3 != null) {
                        runnable3.run();
                    }
                }
            };
            QuickReplyContainerView quickReplyContainerView = c181748gx.A0B;
            c181748gx.A00(quickReplyContainerView != null ? quickReplyContainerView.A02 : null, runnable2, z, false);
            return;
        }
        c181748gx.A0C = null;
        LithoView lithoView = c181748gx.A08;
        if (lithoView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c181748gx.A00(lithoView, new RunnableC21561ARl(c181748gx, runnable), z, false);
        QuickReplyContainerView quickReplyContainerView2 = c181748gx.A0B;
        if (quickReplyContainerView2 == null || (betterTextView = quickReplyContainerView2.A03) == null) {
            return;
        }
        betterTextView.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(FbUserSession fbUserSession, C181748gx c181748gx, C137466cK c137466cK) {
        boolean z;
        Capabilities capabilities;
        C1072752b c1072752b = (C1072752b) C1C7.A02(null, fbUserSession, 49244);
        ThreadSummary threadSummary = c181748gx.A0F;
        boolean zA03 = c1072752b.A03(threadSummary != null ? threadSummary.A0i : null);
        boolean zA00 = c137466cK != null ? c137466cK.A00() : false;
        ThreadSummary threadSummary2 = c181748gx.A0F;
        boolean zA1T = AnonymousClass001.A1T(threadSummary2 != null ? threadSummary2.A1p : null);
        if (threadSummary2 == null || (capabilities = threadSummary2.A13) == null) {
            z = false;
        } else {
            z = true;
            if (!capabilities.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
            }
        }
        return zA00 && (zA1T || z) && !zA03;
    }

    public static final boolean A04(C181748gx c181748gx, C137466cK c137466cK) {
        ImmutableList immutableList;
        FbUserSession fbUserSession = c181748gx.A07;
        if (fbUserSession == null || !((C96Q) C1C7.A05(fbUserSession, 67616)).A01 || c137466cK == null || (immutableList = c137466cK.A00) == null) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            if (QuickReplyLoggingType.A07 == ((QuickReplyItem) it.next()).A01) {
                return true;
            }
        }
        return false;
    }
}
