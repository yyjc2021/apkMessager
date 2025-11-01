package p000X;

import android.animation.ValueAnimator;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.keyguard.KeyguardPendingIntentActivity;
import com.facebook.common.p010ui.keyboard.CustomKeyboardLayout;
import com.facebook.device.DeviceConditionHelper;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.analytics.perf.events.events.ChatHeadToggleThread;
import com.facebook.messaging.authapplock.ChatHeadAuthAppLockActivity;
import com.facebook.messaging.chatheads.ipc.ChatHeadMessageNotification;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.facebook.messaging.chatheads.view.ChatHeadsMiniView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.S0n */
/* loaded from: classes11.dex */
public final class C56319S0n implements C44B {
    public static final int A1m = ViewConfiguration.getLongPressTimeout();
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public KeyguardManager A0C;
    public Context A0D;
    public Context A0E;
    public Rect A0F;
    public Rect A0G;
    public Handler A0H;
    public PowerManager A0I;
    public View.OnClickListener A0J;
    public WindowManager A0K;
    public FbUserSession A0L;
    public C4EB A0M;
    public C4EB A0N;
    public C49Y A0O;
    public InterfaceC60144UAm A0P;
    public SAC A0Q;
    public InterfaceC44415KwJ A0R;
    public BubbleView A0S;
    public C0NH A0T;
    public InterfaceC162027i4 A0U;
    public C97074gd A0V;
    public C51832Rj A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C0M4 A0a;
    public C0M4 A0b;
    public C0M4 A0c;
    public C0M4 A0d;
    public C0M4 A0e;
    public C0M4 A0f;
    public C0M4 A0g;
    public C0M4 A0h;
    public C0M4 A0i;
    public C0M4 A0j;
    public C0M4 A0k;
    public C0M4 A0l;
    public C0M4 A0m;
    public C0M4 A0n;
    public C0M4 A0o;
    public C0M4 A0p;
    public C0M4 A0q;
    public C0M4 A0r;
    public C0M4 A0s;
    public C0M4 A0t;
    public C0M4 A0u;
    public C0M4 A0v;
    public C0M4 A0w;
    public C0M4 A0x;
    public C0M4 A0y;
    public MessagingPerformanceLogger A0z;
    public C1NX A10;
    public C113635Ur A11;
    public C113665Uw A12;
    public C63I A13;
    public C4HI A14;
    public C58538TMj A15;
    public C57501Sor A16;
    public C58432TFd A17;
    public TEY A18;
    public C56320S0o A19;
    public C56320S0o A1A;
    public C58330TAe A1B;
    public S3O A1C;
    public C58812Td6 A1D;
    public Ff9 A1E;
    public TCW A1F;
    public ChatHeadsFullView A1G;
    public ChatHeadsMiniView A1H;
    public C56335S1e A1I;
    public SAA A1J;
    public S1A A1K;
    public EGS A1L;
    public EGS A1M;
    public C5PQ A1N;
    public C122035or A1O;
    public C51S A1P;
    public C78773lK A1Q;
    public C4KZ A1R;
    public C4GU A1S;
    public FbSharedPreferences A1T;
    public C06I A1U;
    public C57171Sht A1V;
    public THE A1W;
    public C58399TDb A1X;
    public List A1Y;
    public List A1Z;
    public InterfaceC12750aj A1a;
    public InterfaceC12750aj A1b;
    public boolean A1c;
    public boolean A1d;
    public boolean A1e;
    public boolean A1f;
    public boolean A1g;
    public boolean A1h;
    public boolean A1i;
    public int A1j;
    public int A1k;
    public boolean A1l;

    private int A00(ChatHeadMessageNotification chatHeadMessageNotification, ThreadKey threadKey) {
        int iA00;
        if (A13(this, threadKey)) {
            iA00 = 0;
        } else {
            C4uf c4uf = (C4uf) C1C7.A04(this.A0L, 49198);
            Message message = chatHeadMessageNotification.A02;
            ThreadKey threadKey2 = message.A0V;
            C0CO.A02(threadKey2);
            String strA01 = AbstractC872744d.A01(message);
            C0CO.A02(strA01);
            iA00 = AbstractC872744d.A00(c4uf, threadKey2, strA01);
        }
        A0s(threadKey, iA00);
        return iA00;
    }

    public static int A01(C56319S0n c56319S0n) {
        int iA05 = A05(c56319S0n);
        return AbstractC36435HSq.A0A((((iA05 - r0.right) - c56319S0n.A04) + r1) - r2, c56319S0n.A00) + (c56319S0n.A0G.left - c56319S0n.A02);
    }

    public static int A02(C56319S0n c56319S0n) {
        int iA04 = A04(c56319S0n) - c56319S0n.A03;
        int i = (int) (c56319S0n.A01 * iA04);
        Rect rect = c56319S0n.A0G;
        int i2 = rect.top;
        int i3 = iA04 - rect.bottom;
        return Math.min(Math.max(i2, i3), Math.max(Math.min(i2, i3), i));
    }

    public static int A03(C56319S0n c56319S0n) {
        return c56319S0n.A0G().size() + c56319S0n.A19.A04.size();
    }

    public static int A04(C56319S0n c56319S0n) {
        int height;
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        return (chatHeadsFullView == null || (height = chatHeadsFullView.getHeight()) <= 0) ? C18O.A08(c56319S0n.A0E).heightPixels : height;
    }

    public static int A05(C56319S0n c56319S0n) {
        int width;
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        return (chatHeadsFullView == null || (width = chatHeadsFullView.getWidth()) <= 0) ? C18O.A08(c56319S0n.A0E).widthPixels : width;
    }

    public static SUL A06(C56319S0n c56319S0n, ThreadKey threadKey) {
        C126565xc c126565xc = (C126565xc) AbstractC272018e.A05(100098);
        C24750yX.A0G(c56319S0n.A0L, 0);
        return C126565xc.A00(threadKey, c126565xc) ? SUL.MSYS_CHAT_THREAD : SUL.CHAT_THREAD;
    }

    public static InterfaceC60181UCl A07(C56319S0n c56319S0n, ThreadKey threadKey) {
        BubbleView bubbleView = c56319S0n.A0S;
        if (bubbleView == null) {
            return null;
        }
        UB0 ub0 = (UB0) bubbleView.A0M.get(A06(c56319S0n, threadKey));
        if (ub0 != null) {
            return (InterfaceC60181UCl) ub0;
        }
        return null;
    }

    public static AbstractC62992t9 A08(C56319S0n c56319S0n, ThreadKey threadKey, NavigationTrigger navigationTrigger, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, EnumC28021Bz enumC28021Bz, Long l, boolean z) {
        Fragment fragment;
        SettableFuture settableFutureA0F;
        ListenableFuture listenableFuture;
        C58432TFd c58432TFd;
        InterfaceC60181UCl interfaceC60181UClA07;
        String str = navigationTrigger == null ? null : navigationTrigger.A05;
        if (!c56319S0n.A0C.inKeyguardRestrictedInputMode()) {
            if (!((C1GO) c56319S0n.A0Y.get()).A0J()) {
                c56319S0n.A0w.get();
                if (C82163ra.A00(c56319S0n.A0L)) {
                    ((C1OF) c56319S0n.A0i.get()).A0N(true);
                }
            }
            if (AnonymousClass001.A1U(c56319S0n.A1a.get()) || c56319S0n.A15(z)) {
                if (C18N.A1X((InterfaceC88924Cq) c56319S0n.A0k.get(), 36315009345004877L)) {
                    FbUserSession fbUserSession = c56319S0n.A0L;
                    C24750yX.A0G(fbUserSession, 0);
                    C4UW c4uw = (C4UW) C1C7.A02(null, fbUserSession, 131710);
                    synchronized (c4uw) {
                        c4uw.A01.clear();
                    }
                }
                if (C18N.A1X((InterfaceC88924Cq) c56319S0n.A0k.get(), 36315009345070414L)) {
                    ((LD1) C1C7.A04(c56319S0n.A0L, 49566)).A02();
                }
                C0M4 c0m4 = c56319S0n.A0Z;
                if (!((C461120t) C273418w.A0D(((ViewOnAttachStateChangeListenerC48795Nb8) c0m4.get()).A05)).A05()) {
                    c56319S0n.A0t(threadKey, enumC28021Bz);
                    Intent intentA03 = (c56319S0n.A15(z) || threadKey == null) ? c56319S0n.A1O.A03() : c56319S0n.A1O.A04(threadKey);
                    intentA03.setFlags(67108864);
                    intentA03.putExtra(AbstractC76793hO.A00(40), false);
                    intentA03.putExtra("trigger", C18M.A00(345));
                    ((C10E) c56319S0n.A1U.A05.get()).A0B(c56319S0n.A0E, intentA03);
                    C139736gO c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n);
                    FbUserSession fbUserSession2 = c56319S0n.A0L;
                    C24750yX.A0G(fbUserSession2, 0);
                    if (threadKey != null) {
                        C139736gO.A04(fbUserSession2, c139736gOA0Y, threadKey, "CHAT_HEAD_OPEN_IN_APP_EVENT");
                    }
                } else if (!c56319S0n.A1g) {
                    ViewOnAttachStateChangeListenerC48795Nb8 viewOnAttachStateChangeListenerC48795Nb8 = (ViewOnAttachStateChangeListenerC48795Nb8) c0m4.get();
                    C24750yX.A0I(c56319S0n.A0L, threadKey);
                    ViewOnAttachStateChangeListenerC48795Nb8.A00(viewOnAttachStateChangeListenerC48795Nb8);
                    if (((C461120t) C273418w.A0D(viewOnAttachStateChangeListenerC48795Nb8.A05)).A05() && (fragment = viewOnAttachStateChangeListenerC48795Nb8.A02) != null) {
                        Intent intent = new Intent(fragment.getContext(), (Class<?>) ChatHeadAuthAppLockActivity.class);
                        String strA00 = AnonymousClass000.A00(7);
                        Context context = fragment.getContext();
                        if (context != null) {
                            FiV.A00(context, intent, threadKey, strA00, "auth_flow");
                            AbstractC10200Or.A09(context, intent);
                        }
                    }
                }
            }
            if (navigationTrigger != null && navigationTrigger.toString().contains(AnonymousClass000.A00(317))) {
                C139736gO c139736gOA0Y2 = AbstractC56224RyX.A0Y(c56319S0n);
                FbUserSession fbUserSession3 = c56319S0n.A0L;
                C24750yX.A0I(fbUserSession3, threadKey);
                C139736gO.A04(fbUserSession3, c139736gOA0Y2, threadKey, "CHAT_HEAD_NOTIFICATION_CLICK_EVENT");
            }
            c56319S0n.A1i = false;
            BubbleView bubbleView = c56319S0n.A0S;
            if (bubbleView == null) {
                C0CO.A02(bubbleView);
                throw C0RU.createAndThrow();
            }
            BubbleView.A06(A06(c56319S0n, threadKey), bubbleView);
            if (threadKey != null && (interfaceC60181UClA07 = A07(c56319S0n, threadKey)) != null) {
                if (enumC28021Bz == null) {
                    enumC28021Bz = EnumC28021Bz.A1r;
                }
                interfaceC60181UClA07.D5S(threadKey, navigationTrigger, messageDeepLinkInfo, threadViewMessagesInitParams, enumC28021Bz, l);
            }
            if (str == null || !(str.equals(C18M.A00(193)) || str.equals("is_from_fb4a_timeline_message_button"))) {
                settableFutureA0F = c56319S0n.A0F(A06(c56319S0n, threadKey), threadKey);
            } else {
                SUL sulA06 = A06(c56319S0n, threadKey);
                if (!c56319S0n.A1g && (c58432TFd = c56319S0n.A17) != null) {
                    c58432TFd.A00();
                }
                settableFutureA0F = C18N.A0f();
                if (c56319S0n.A1g) {
                    listenableFuture = C1FJ.A01;
                } else {
                    c56319S0n.A0H();
                    THE the = c56319S0n.A1W;
                    if (the != null) {
                        the.A01();
                    }
                    ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
                    C0CO.A02(chatHeadsFullView);
                    chatHeadsFullView.A0M.setVisibility(0);
                    TF2 tf2 = chatHeadsFullView.A09;
                    C113475Ty c113475Ty = tf2.A02;
                    if (c113475Ty.A01 != 1.0d) {
                        SettableFuture settableFuture = tf2.A03;
                        if (settableFuture != null) {
                            settableFuture.cancel(false);
                            tf2.A03 = null;
                        }
                        tf2.A03 = C18N.A0f();
                        c113475Ty.A07(1.0d);
                    }
                    listenableFuture = tf2.A03;
                    if (listenableFuture == null) {
                        listenableFuture = C1FJ.A01;
                    }
                    C56335S1e c56335S1e = c56319S0n.A1I;
                    if (c56335S1e != null) {
                        AbstractC36439HSu.A1A(c56335S1e);
                        AbstractC56627SMd.A05(c56335S1e, 1.0d);
                    }
                    A0C(c56319S0n);
                    A09(c56319S0n);
                }
                C1E6.A0D(new C56334S1d(3, threadKey, settableFutureA0F, sulA06, c56319S0n), listenableFuture);
            }
            C2AH c2ahA02 = C2AA.A02(new Function() { // from class: X.8pE
                public final /* synthetic */ ThreadKey A01;
                public final /* synthetic */ EnumC28021Bz A02;
                public final /* synthetic */ String A03;

                public /* synthetic */ C185988pE(ThreadKey threadKey2, EnumC28021Bz enumC28021Bz2, String str2) {
                    threadKey = threadKey2;
                    enumC28021Bz = enumC28021Bz2;
                    str = str2;
                }

                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return this.A00.A18(threadKey, enumC28021Bz, str);
                }
            }, settableFutureA0F, ((C185998pF) c56319S0n.A0f.get()).A01);
            C1E6.A0D(new S1W(c56319S0n, 3), c2ahA02);
            return c2ahA02;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC93724aA.A00(73), threadKey2);
        bundleA0G.putString(AnonymousClass000.A00(9), str2);
        bundleA0G.putBoolean("com.facebook.orca.chatheads.EXTRA_FOR_AFTER_UNLOCK_KEYGUARD", true);
        c56319S0n.A0v(AnonymousClass000.A00(7), bundleA0G);
        return C1E6.A06();
    }

    public static C2XC A09(C56319S0n c56319S0n) {
        double d;
        C58538TMj c58538TMj = c56319S0n.A15;
        FbUserSession fbUserSession = c56319S0n.A0L;
        C24750yX.A0G(fbUserSession, 0);
        c58538TMj.A02(fbUserSession);
        SAB sab = c58538TMj.A05;
        if (sab != null) {
            sab.A03();
            c58538TMj.A05 = null;
        }
        InterfaceC60144UAm interfaceC60144UAm = c56319S0n.A1g ? c56319S0n.A0P : c56319S0n.A1D;
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = c56319S0n.A19.A05().iterator();
        while (it.hasNext()) {
            builder.add((Object) ((AbstractC56627SMd) it.next()).A00);
        }
        SAA saa = c56319S0n.A1J;
        if (saa != null) {
            builder.add((Object) ((AbstractC56627SMd) saa).A00);
        }
        C56335S1e c56335S1e = c56319S0n.A1I;
        if (c56335S1e != null) {
            builder.add((Object) ((AbstractC56627SMd) c56335S1e).A00);
        }
        S1A s1a = c56319S0n.A1K;
        if (s1a != null) {
            builder.add((Object) ((AbstractC56627SMd) s1a).A00);
        }
        ImmutableList immutableListBuild = builder.build();
        boolean z = c56319S0n.A1g;
        for (AbstractC56627SMd abstractC56627SMd : c56319S0n.A0G()) {
            if (z) {
                AbstractC36439HSu.A1A(abstractC56627SMd);
                d = 1.0d;
            } else {
                AbstractC36439HSu.A1A(abstractC56627SMd);
                d = 0.0d;
            }
            AbstractC56627SMd.A05(abstractC56627SMd, d);
        }
        A0d(c56319S0n);
        C2XC c2xcDIo = immutableListBuild.size() > 0 ? interfaceC60144UAm.DIo(immutableListBuild) : null;
        BubbleView bubbleView = c56319S0n.A0S;
        if (bubbleView != null) {
            A0R(bubbleView.A07, c56319S0n);
        }
        return c2xcDIo;
    }

    private ListenableFuture A0A(float f) {
        S15 s15;
        C57171Sht c57171Sht = this.A1V;
        if (c57171Sht == null) {
            THE the = this.A1W;
            float f2 = (the == null || (((s15 = the.A04) == null || s15.A09()) && ((s15 = the.A05) == null || s15.A09()))) ? 1.0f : S15.A00(s15).alpha;
            c57171Sht = new C57171Sht();
            c57171Sht.A00 = f2;
            c57171Sht.A01 = MapboxConstants.ANIMATION_DURATION;
            c57171Sht.A02 = new TWP(this, 0);
            this.A1V = c57171Sht;
        }
        if (f == c57171Sht.A00) {
            ListenableFuture listenableFuture = c57171Sht.A04;
            if (listenableFuture != null) {
                return listenableFuture;
            }
            ListenableFuture listenableFuture2 = C1FJ.A01;
            c57171Sht.A04 = listenableFuture2;
            return listenableFuture2;
        }
        ValueAnimator valueAnimator = c57171Sht.A03;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ListenableFuture listenableFuture3 = c57171Sht.A04;
        if (listenableFuture3 != null) {
            listenableFuture3.cancel(false);
        }
        ValueAnimator duration = ValueAnimator.ofFloat(c57171Sht.A00, f).setDuration(c57171Sht.A01);
        c57171Sht.A03 = duration;
        duration.addUpdateListener(c57171Sht.A02);
        SettableFuture settableFutureA0f = C18N.A0f();
        c57171Sht.A03.addListener(new Hh4(c57171Sht, settableFutureA0f, 4));
        c57171Sht.A00 = f;
        c57171Sht.A04 = settableFutureA0f;
        C0ID.A00(c57171Sht.A03);
        return c57171Sht.A04;
    }

    public static ListenableFuture A0B(C56319S0n c56319S0n) {
        THE the = c56319S0n.A1W;
        if (the != null && !the.A04() && !c56319S0n.A1W.A05()) {
            c56319S0n.A1W.A02();
        }
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        C0CO.A02(chatHeadsFullView);
        AbstractC36439HSu.A1A(chatHeadsFullView);
        TF2 tf2 = chatHeadsFullView.A09;
        ListenableFuture listenableFutureA00 = tf2.A00(0.0d);
        if (!chatHeadsFullView.A0B) {
            C113475Ty c113475Ty = tf2.A02;
            if (!c113475Ty.A0C()) {
                c113475Ty.A06(c113475Ty.A01);
                c113475Ty.A08(0.0d);
                SettableFuture settableFuture = tf2.A03;
                if (settableFuture != null) {
                    settableFuture.set(null);
                }
            }
        }
        C1E6.A0C(chatHeadsFullView.A05, new S1W(chatHeadsFullView, 5), listenableFutureA00);
        return listenableFutureA00;
    }

    public static ListenableFuture A0C(C56319S0n c56319S0n) {
        View view;
        SAC sac = c56319S0n.A0Q;
        return (sac == null || (view = ((AbstractC57339Sle) sac).A01) == null) ? C1FJ.A01 : ((C56628SMg) view).A0U();
    }

    private ListenableFuture A0D(EGS egs) {
        ThreadKey threadKey = egs.A03;
        C56320S0o c56320S0o = this.A19;
        int size = c56320S0o.A04.size() - 1;
        c56320S0o.A09(threadKey, size);
        this.A1A.A09(threadKey, size);
        SAA saa = this.A1J;
        if (saa != null) {
            C36748Hcc c36748Hcc = ((AbstractC56627SMd) egs).A00;
            C36748Hcc c36748Hcc2 = ((AbstractC56627SMd) saa).A00;
            c36748Hcc.A06((float) c36748Hcc2.A03.A09.A00, (float) c36748Hcc2.A04.A09.A00);
        }
        return C1FJ.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ListenableFuture A0E(ThreadKey threadKey, EnumC28021Bz enumC28021Bz, Long l) {
        ListenableFuture listenableFutureA0f;
        float f;
        float f2;
        ListenableFuture listenableFutureA04;
        ThreadKey threadKey2;
        int iA05 = A05(this);
        Rect rect = this.A0G;
        Rect rect2 = new Rect(0, 0, (iA05 - rect.left) - rect.right, (A04(this) - rect.top) - rect.bottom);
        if (!Objects.equal(rect2, this.A0F)) {
            this.A0F = rect2;
            A0N();
        }
        if (this.A19.A04.containsKey(threadKey.toString())) {
            C56320S0o c56320S0o = this.A19;
            if (c56320S0o.A02(threadKey) == 0) {
                listenableFutureA0f = C1E6.A09(c56320S0o.A03(0));
            } else {
                THE the = this.A1W;
                if (the != null) {
                    the.A01();
                }
                EGS egsA04 = c56320S0o.A04(threadKey);
                if (egsA04 != null) {
                    A0r(egsA04);
                }
                C2XC c2xcA09 = A09(this);
                listenableFutureA0f = c2xcA09 == null ? null : C2AA.A01(new ECW(egsA04, 7), c2xcA09);
            }
        } else {
            this.A0r.get();
            THE the2 = this.A1W;
            if (the2 != null) {
                the2.A01();
            }
            EGS egs = new EGS(this.A0E);
            egs.setId(R.id._name_removed__res_0x7f0b043d);
            egs.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 51));
            ChatHeadsFullView chatHeadsFullView = this.A1G;
            if (chatHeadsFullView != null) {
                chatHeadsFullView.A0K.addView(egs);
            }
            egs.setOnTouchListener(new TXz(this, egs));
            C36748Hcc c36748Hcc = ((AbstractC56627SMd) egs).A00;
            c36748Hcc.A01 = this.A0R;
            if (enumC28021Bz == EnumC28021Bz.A1p) {
                boolean z = true;
                if (this.A1J == null) {
                    z = false;
                    A0J();
                }
                egs.A02 = threadKey;
                this.A19.A06(egs, threadKey);
                egs.A0X(threadKey);
                if (egs.A00 != 0) {
                    egs.A00 = 0;
                    EGS.A01(egs);
                }
                egs.A0Y(C18O.A1T((this.A00 > 0.5f ? 1 : (this.A00 == 0.5f ? 0 : -1))));
                egs.A09 = l;
                Context context = egs.getContext();
                EGS egs2 = new EGS(context);
                ThreadKey threadKey3 = egs.A03;
                egs2.A02 = threadKey3;
                egs2.A0X(threadKey3);
                int i = egs.A00;
                if (egs2.A00 != i) {
                    egs2.A00 = i;
                    EGS.A01(egs2);
                }
                egs2.A08 = egs.A08;
                egs2.A0F = egs.A0F;
                egs2.A0D = egs.A0D;
                egs2.setId(egs.getId());
                egs2.A09 = egs.A09;
                egs2.A02 = threadKey;
                this.A1A.A06(egs2, threadKey);
                egs2.A0X(threadKey);
                ChatHeadsMiniView chatHeadsMiniView = this.A1H;
                if (chatHeadsMiniView != null) {
                    ((AbstractC56627SMd) egs2).A03 = false;
                    egs2.A0Y(!chatHeadsMiniView.A02);
                    chatHeadsMiniView.addView(egs2);
                } else {
                    C18960nH.A02(C56319S0n.class, "Already torn down window but trying to init new chat head");
                }
                C113665Uw c113665Uw = this.A12;
                FbUserSession fbUserSession = this.A0L;
                C24750yX.A0G(fbUserSession, 0);
                if (ThreadKey.A0q(threadKey)) {
                    F7U f7u = new F7U(fbUserSession, c113665Uw, threadKey);
                    c113665Uw.A07.put(threadKey.toString(), f7u);
                    ((C23K) AbstractC29061Hl.A06(C273418w.A05(c113665Uw.A02), 66145)).A00(f7u);
                }
                if (threadKey.A12()) {
                    ConcurrentMap concurrentMap = c113665Uw.A08;
                    if (concurrentMap.containsKey(threadKey.toString()) && (threadKey2 = (ThreadKey) concurrentMap.get(threadKey.toString())) != null) {
                        ((C5Vq) C273418w.A0D(c113665Uw.A00)).A04(fbUserSession, threadKey2, "Thread has been cutover and avoid duplicated chat head");
                        String string = threadKey2.toString();
                        String string2 = threadKey.toString();
                        c113665Uw.A09.remove(string);
                        concurrentMap.remove(string2);
                        C113665Uw.A01(c113665Uw, threadKey2);
                    }
                }
                Object objPut = c113665Uw.A0A.put(threadKey, true);
                ThreadSummary threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(C273418w.A05(c113665Uw.A02), 16671)).A05(threadKey);
                if (threadSummaryA05 != null) {
                    ((C4uf) AbstractC29061Hl.A06(C273418w.A05(c113665Uw.A02), 49198)).A05(AbstractC104354uk.A00(threadSummaryA05.A0i), true);
                }
                if (objPut == null) {
                    C113665Uw.A00(c113665Uw);
                }
                listenableFutureA0f = C18N.A0f();
                if (((AbstractC56627SMd) egs).A05) {
                    C113475Ty c113475Ty = ((AbstractC56627SMd) egs).A08;
                    c113475Ty.A06(0.3d);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                    if (!((AbstractC56627SMd) egs).A04 && (c113475Ty.A09.A00 != 1.0d || c113475Ty.A01 != 1.0d)) {
                        SettableFuture settableFuture = ((AbstractC56627SMd) egs).A02;
                        if (settableFuture != null) {
                            settableFuture.cancel(false);
                        }
                        ((AbstractC56627SMd) egs).A02 = C18N.A0f();
                        c113475Ty.A07(1.0d);
                    }
                }
                if (!A0y()) {
                    this.A1i = true;
                }
                if (z) {
                    listenableFutureA04 = A0D(egs);
                } else {
                    PointF pointFB36 = (this.A1g ? this.A0P : this.A1D).B36(0);
                    float f3 = pointFB36.y + this.A09;
                    float f4 = this.A0B;
                    float f5 = pointFB36.x;
                    float fA01 = AbstractC36435HSq.A01(A05(this));
                    int i2 = this.A0A;
                    if (f5 < fA01) {
                        f = i2;
                        f2 = pointFB36.x + this.A08;
                    } else {
                        f = -i2;
                        f2 = pointFB36.x - this.A08;
                    }
                    c36748Hcc.A06(f2, f3);
                    listenableFutureA04 = c36748Hcc.A04(pointFB36.x, pointFB36.y, f, f4);
                }
                C1E6.A0D(new C59393Tna(2, this, listenableFutureA0f, egs), listenableFutureA04);
                if (this.A1g) {
                    A09(this);
                }
            }
        }
        if (this.A0I.isScreenOn()) {
            A0U(this);
        }
        return listenableFutureA0f;
    }

    private SettableFuture A0F(SUL sul, ThreadKey threadKey) {
        ListenableFuture listenableFutureA00;
        C58432TFd c58432TFd;
        if (!this.A1g && (c58432TFd = this.A17) != null) {
            c58432TFd.A00();
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        if (this.A1g) {
            listenableFutureA00 = C1FJ.A01;
        } else {
            A0H();
            THE the = this.A1W;
            if (the != null) {
                the.A01();
            }
            ChatHeadsFullView chatHeadsFullView = this.A1G;
            C0CO.A02(chatHeadsFullView);
            chatHeadsFullView.A0M.setVisibility(0);
            AbstractC93764aE.A0i();
            listenableFutureA00 = chatHeadsFullView.A09.A00(1.0d);
            C56335S1e c56335S1e = this.A1I;
            if (c56335S1e != null) {
                AbstractC36439HSu.A1A(c56335S1e);
                AbstractC56627SMd.A05(c56335S1e, 1.0d);
            }
            A0C(this);
            A09(this);
        }
        C126495xU.A01.A00(threadKey);
        C1E6.A0C(this.A0v, new C56334S1d(2, threadKey, settableFutureA0f, sul, this), listenableFutureA00);
        return settableFutureA0f;
    }

    private LinkedList A0G() {
        LinkedList linkedList = new LinkedList();
        C56335S1e c56335S1e = this.A1I;
        if (c56335S1e != null) {
            linkedList.add(c56335S1e);
        }
        SAA saa = this.A1J;
        if (saa != null) {
            linkedList.add(saa);
        }
        S1A s1a = this.A1K;
        if (s1a != null) {
            linkedList.add(s1a);
        }
        return linkedList;
    }

    private void A0H() {
        ThreadKey threadKey;
        EnumC186058pN enumC186058pN;
        if (this.A1g) {
            return;
        }
        this.A18.A00 = true;
        C58432TFd c58432TFd = this.A17;
        if (c58432TFd != null) {
            c58432TFd.A00();
        }
        this.A1g = true;
        THE the = this.A1W;
        if (the != null) {
            the.A01();
        }
        C56335S1e c56335S1e = this.A1I;
        if (c56335S1e != null) {
            AbstractC36439HSu.A1A(c56335S1e);
            AbstractC56627SMd.A05(c56335S1e, 1.0d);
        }
        A0L();
        A09(this);
        if (this.A1c) {
            C1SJ c1sj = (C1SJ) this.A0n.get();
            FbUserSession fbUserSession = this.A0L;
            C96344fG c96344fG = (C96344fG) c1sj.A0L.get();
            if (C18N.A1X(C1CO.A08(), 36326202029792244L)) {
                ((C31331Si) c96344fG.A01.get()).A02(null, fbUserSession);
            } else {
                C0M4 c0m4 = c96344fG.A01;
                c0m4.get();
                boolean zA01 = C31331Si.A01(true);
                Integer num = C0RG.A01;
                C31331Si c31331Si = (C31331Si) c0m4.get();
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c31331Si.A0D.get()), zA01 ? C1OD.A03 : C1OD.A02, "app_state");
                NetworkInfo networkInfoA01 = ((DeviceConditionHelper) c31331Si.A0B.get()).A01();
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A7f("state", AbstractC56312fJ.A00(num));
                    c62112rgA00.A7f(C18M.A00(256), ((C1PD) c31331Si.A0C.get()).A03());
                    c62112rgA00.A7f("connection", networkInfoA01 != null ? networkInfoA01.getTypeName() : StrictModeDI.empty);
                    c62112rgA00.A7f(C18M.A00(220), "");
                    c62112rgA00.A7f(C18M.A00(221), C31331Si.A00(c31331Si, fbUserSession));
                    if (C18N.A1X(C1CO.A08(), 36316220551539535L)) {
                        c31331Si.A04.now();
                        synchronized (c31331Si.A05) {
                        }
                    }
                    c62112rgA00.A7f("launch_source", "chat_heads");
                    ((C4L1) c96344fG.A03.get()).A02();
                    C31331Si c31331Si2 = (C31331Si) c0m4.get();
                    c62112rgA00.Beo();
                    c31331Si2.A00 = Long.valueOf(((InterfaceC17960lN) c31331Si2.A09.get()).now());
                }
            }
        }
        C4GG it = this.A19.A05().iterator();
        while (it.hasNext()) {
            EGS egs = (EGS) it.next();
            C5PQ c5pq = this.A1N;
            FbUserSession fbUserSession2 = this.A0L;
            ThreadKey threadKey2 = egs.A03;
            AbstractC93754aD.A1N(fbUserSession2, threadKey2, 1);
            if (ECG.A1a(C1CO.A08(), 36323629344182632L) && AbstractC56224RyX.A1S()) {
                C5PQ.A01(c5pq);
                C186048pM.A01(EnumC186058pN.THREAD, threadKey2);
            }
        }
        if (this.A1J != null) {
            C5PQ c5pq2 = this.A1N;
            if (AbstractC56225RyY.A1V(this.A0L) && AbstractC56224RyX.A1S()) {
                C5PQ.A01(c5pq2);
                C186048pM.A01(EnumC186058pN.OMNI_PICKER, null);
            }
        }
        if (this.A1I != null) {
            C5PQ c5pq3 = this.A1N;
            if (AbstractC56225RyY.A1V(this.A0L) && AbstractC56224RyX.A1S()) {
                C5PQ.A01(c5pq3);
                C186048pM.A01(EnumC186058pN.INBOX, null);
            }
        }
        if (this.A1K == null || A0z()) {
            return;
        }
        List list = this.A1Z;
        if (list == null || list.isEmpty() || this.A1K.A00 <= 0) {
            C5PQ c5pq4 = this.A1N;
            if (!AbstractC56225RyY.A1V(this.A0L) || !AbstractC56224RyX.A1S()) {
                return;
            }
            C5PQ.A01(c5pq4);
            threadKey = null;
            enumC186058pN = EnumC186058pN.MONTAGE;
        } else {
            C5PQ c5pq5 = this.A1N;
            if (!AbstractC56225RyY.A1V(this.A0L) || !AbstractC56224RyX.A1S()) {
                return;
            }
            C5PQ.A01(c5pq5);
            threadKey = null;
            enumC186058pN = EnumC186058pN.MONTAGE_VIEWER;
        }
        C186048pM.A01(enumC186058pN, threadKey);
    }

    private void A0I() {
        if (this.A1K == null && A10() && C063805w.A00(this.A0E) >= 2013) {
            boolean zA0z = A0z();
            Context context = this.A0E;
            if (zA0z) {
                S1A s1a = new S1A(context, EnumC56733STq.FB_ENTRY);
                this.A1K = s1a;
                s1a.setOnClickListener(new ViewOnClickListenerC34510Gai(this, 14));
            } else {
                S1A s1a2 = new S1A(context, EnumC56733STq.MONTAGE);
                this.A1K = s1a2;
                s1a2.setOnClickListener(new TXt(this, 4));
                List list = this.A1Z;
                if (list != null && !list.isEmpty()) {
                    FWf fWf = (FWf) this.A0l.get();
                    FbUserSession fbUserSession = this.A0L;
                    List list2 = this.A1Z;
                    C24750yX.A0I(fbUserSession, list2);
                    C273418w c273418wA00 = C273518x.A00(68038);
                    ImmutableList immutableListA00 = S1B.A00(list2);
                    if (!immutableListA00.isEmpty()) {
                        ((GK6) AbstractC93744aC.A0f(fWf.A01, 99217)).A00(fbUserSession, new EWn(5, fWf, c273418wA00, fbUserSession), immutableListA00);
                    }
                }
            }
            S1A s1a3 = this.A1K;
            s1a3.A0V();
            ((AbstractC56627SMd) s1a3).A00.A01 = this.A0R;
            Resources resources = this.A0E.getResources();
            s1a3.setLayoutParams(new FrameLayout.LayoutParams(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190085), resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190085), 51));
            ChatHeadsFullView chatHeadsFullView = this.A1G;
            C0CO.A02(chatHeadsFullView);
            chatHeadsFullView.A0K.addView(s1a3, 0);
            A09(this);
        }
    }

    private void A0J() {
        C56335S1e c56335S1e;
        A03(this);
        A05(this);
        A04(this);
        if (A10()) {
            return;
        }
        if (!A11(SUL.MONTAGE, this)) {
            A0c(this);
        }
        if (A03(this) < this.A07 || A03(this) < this.A07) {
            return;
        }
        if (!A11(SUL.OMNI_PICKER, this)) {
            A0Y(this);
        }
        if (A03(this) >= this.A07) {
            if (!A11(SUL.INBOX_HEAD, this) && (c56335S1e = this.A1I) != null) {
                AbstractC36439HSu.A1A(c56335S1e);
                AbstractC56627SMd.A05(c56335S1e, 0.0d);
                ChatHeadsFullView chatHeadsFullView = this.A1G;
                C0CO.A02(chatHeadsFullView);
                chatHeadsFullView.A0K.removeView(this.A1I);
                this.A1I.setOnClickListener(null);
                this.A1I.A0U();
                this.A1I = null;
                A09(this);
            }
            throw AnonymousClass001.A0P("Unable to make room for new chat head");
        }
    }

    private void A0K() {
        SAC sac = this.A0Q;
        if (sac != null) {
            sac.A02();
            this.A0Q = null;
        }
        THE the = this.A1W;
        if (the == null || the.A05() || !this.A0I.isScreenOn()) {
            if (!this.A1e) {
                A1D();
            }
            C58432TFd c58432TFd = this.A17;
            if (c58432TFd != null) {
                c58432TFd.A01();
                return;
            }
            return;
        }
        for (AbstractC56627SMd abstractC56627SMd : A0G()) {
            AbstractC36439HSu.A1A(abstractC56627SMd);
            AbstractC56627SMd.A05(abstractC56627SMd, 0.0d);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        BubbleView bubbleView = this.A0S;
        if (bubbleView != null) {
            arrayListA0t.add(BubbleView.A01(bubbleView, false));
        }
        ChatHeadsFullView chatHeadsFullView = this.A1G;
        if (chatHeadsFullView != null) {
            ChatHeadCloseTargetView chatHeadCloseTargetView = chatHeadsFullView.A04;
            if (chatHeadCloseTargetView == null) {
                chatHeadCloseTargetView = (ChatHeadCloseTargetView) chatHeadsFullView.A0J.inflate();
                chatHeadsFullView.A04 = chatHeadCloseTargetView;
            }
            arrayListA0t.add(chatHeadCloseTargetView.A0U());
            arrayListA0t.add(A0B(this));
        }
        C1E6.A0D(new S1W(this, 4), C1E6.A00(arrayListA0t));
    }

    private void A0L() {
        if (!this.A1l || A14(this, false)) {
            return;
        }
        this.A1l = false;
        this.A1h = false;
        A0d(this);
        A0A(1.0f);
        A0f(this, 500);
        A0X(this);
        ((C4uf) C1C7.A04(this.A0L, 49198)).A05(AbstractC104354uk.A00, false);
    }

    private void A0M() {
        if (this.A1I != null) {
            int iB97 = ((MigColorScheme) this.A0e.get()).B97();
            TextView textView = this.A1I.A01;
            Drawable background = textView.getBackground();
            Drawable gradientDrawable = background == null ? new GradientDrawable() : background.mutate();
            ((GradientDrawable) gradientDrawable).setColor(iB97);
            textView.setBackground(gradientDrawable);
            C56335S1e c56335S1e = this.A1I;
            int i = this.A1k;
            ((S18) c56335S1e.A02.get()).A01(c56335S1e.A01, i);
            if (i > 0) {
                Context context = c56335S1e.getContext();
                c56335S1e.setContentDescription(AbstractC10760Rg.A0k(context.getString(2132019982), " ", context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f12001e, i, AnonymousClass001.A1Z(i))));
                return;
            }
            Context context2 = c56335S1e.getContext();
            AbstractC93744aC.A17(context2);
            c56335S1e.A01.setVisibility(8);
            c56335S1e.setContentDescription(context2.getString(2132019982));
            if (c56335S1e.A07) {
                c56335S1e.A0X();
            }
        }
    }

    private void A0N() {
        this.A0P.DHl();
        this.A1D.DHl();
        BubbleView bubbleView = this.A0S;
        if (bubbleView != null) {
            PointF pointFA00 = BubbleView.A00(bubbleView, bubbleView.A02);
            if (pointFA00.x == bubbleView.getPivotX() - bubbleView.A03 && pointFA00.y == bubbleView.getPivotY() - bubbleView.A04) {
                return;
            }
            BubbleView.A0C(bubbleView, pointFA00.x, pointFA00.y);
        }
    }

    private void A0O() {
        boolean z = this.A1g;
        C56320S0o c56320S0o = this.A19;
        if (!z) {
            A0w(c56320S0o.A05());
            A0w(this.A1A.A05());
            return;
        }
        Iterator<E> it = ImmutableList.copyOf(c56320S0o.A04.values()).iterator();
        while (it.hasNext()) {
            EGS egs = (EGS) it.next();
            if (true != egs.A0E) {
                egs.A0E = true;
                EGS.A01(egs);
            }
        }
        Iterator<E> it2 = ImmutableList.copyOf(this.A1A.A04.values()).iterator();
        while (it2.hasNext()) {
            EGS egs2 = (EGS) it2.next();
            if (true != egs2.A0E) {
                egs2.A0E = true;
                EGS.A01(egs2);
            }
        }
    }

    public static void A0P(Rect rect, WindowManager windowManager) {
        Insets insets = windowManager.getCurrentWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.systemBars());
        rect.left = insets.left;
        rect.top = insets.top;
    }

    private void A0Q(SUL sul) {
        String strAYy;
        UB0 ub0;
        A0i(this, null);
        BubbleView bubbleView = this.A0S;
        C0CO.A02(bubbleView);
        BubbleView.A06(sul, bubbleView);
        C186078pP c186078pP = (C186078pP) this.A0d.get();
        FbUserSession fbUserSession = this.A0L;
        BubbleView bubbleView2 = this.A0S;
        boolean z = this.A1g;
        C24750yX.A0G(fbUserSession, 0);
        String strA00 = C186078pP.A00(bubbleView2, z);
        if (bubbleView2 == null || (ub0 = (UB0) bubbleView2.A0M.get(sul)) == null || (strAYy = ub0.AYy()) == null) {
            strAYy = XplatRemoteAsset.UNKNOWN;
        }
        ((C35211fZ) C273418w.A0D(c186078pP.A00)).A06(fbUserSession, strA00, strAYy, null);
        C59394Tnb.A01(A0F(sul, null), sul, this, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0R(SUL sul, C56319S0n c56319S0n) {
        int iA03;
        BubbleView bubbleView;
        EGS egs;
        BubbleView bubbleView2 = c56319S0n.A0S;
        if (bubbleView2 == null) {
            return;
        }
        int i = c56319S0n.A1K == null ? 0 : 1;
        int iA032 = bubbleView2.A02;
        int iOrdinal = sul.ordinal();
        if (iOrdinal != 4) {
            if (iOrdinal == 1) {
                iA032 = (A03(c56319S0n) - 1) - i;
            } else if (iOrdinal == 3) {
                iA03 = (A03(c56319S0n) - 1) - i;
            } else if ((iOrdinal == 5 || iOrdinal == 2) && (egs = c56319S0n.A1M) != null) {
                iA032 = c56319S0n.A19.A02(egs.A03);
            }
            bubbleView = c56319S0n.A0S;
            if (iA032 == bubbleView.A02) {
                PointF pointFA00 = BubbleView.A00(bubbleView, iA032);
                BubbleView.A0C(bubbleView, pointFA00.x, pointFA00.y);
                bubbleView.A02 = iA032;
                return;
            }
            return;
        }
        iA03 = A03(c56319S0n);
        iA032 = iA03 - 1;
        bubbleView = c56319S0n.A0S;
        if (iA032 == bubbleView.A02) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A0S(SUL sul, C56319S0n c56319S0n) {
        BubbleView bubbleView = c56319S0n.A0S;
        if (bubbleView == null) {
            C0CO.A02(bubbleView);
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(bubbleView);
        if (bubbleView.A0H) {
            bubbleView.A09.A06(0.0f, 0.0f);
        }
        if (!bubbleView.A0I) {
            BubbleView.A05(fbUserSessionA0I, bubbleView, false);
        }
        BubbleView bubbleView2 = c56319S0n.A0S;
        BubbleView.A06(sul, bubbleView2);
        Map map = bubbleView2.A0M;
        UB0 ub0 = (UB0) map.get(sul);
        if (ub0 != 0) {
            if (bubbleView2.A07 != sul) {
                bubbleView2.A07 = sul;
                View view = (View) ub0;
                view.jumpDrawablesToCurrentState();
                view.setFocusable(true);
                view.setVisibility(0);
                view.bringToFront();
                Iterator itA0u = C18O.A0u(map);
                while (itA0u.hasNext()) {
                    UB0 ub02 = (UB0) itA0u.next();
                    if (ub02 != ub0 && ((AbstractC56630SMn) ub02).A02) {
                        RunnableC56336S1f runnableC56336S1f = new RunnableC56336S1f(ub02, bubbleView2);
                        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                        c1i7.A01 = runnableC56336S1f;
                        c1i7.A03("BubbleContentTeardown");
                        c1i7.A02("ForUiThread");
                        bubbleView2.A0L.A03(c1i7.A01(), "KeepExisting");
                    }
                }
                ub0.BrQ();
                ub0.By4();
                BubbleView.A07(ub0, bubbleView2);
                view.setTranslationX(0.0f);
            }
            ub0.Bxz();
        }
        A0R(sul, c56319S0n);
        SAA saa = c56319S0n.A1J;
        if (saa != null) {
            saa.Cwl(C18O.A1W(sul, SUL.OMNI_PICKER));
        }
        S1A s1a = c56319S0n.A1K;
        if (s1a != null) {
            s1a.Cwl(C18O.A1W(sul, SUL.MONTAGE));
        }
        C56335S1e c56335S1e = c56319S0n.A1I;
        if (c56335S1e != null) {
            c56335S1e.Cwl(sul == SUL.INBOX_HEAD);
        }
    }

    public static void A0T(C56319S0n c56319S0n) throws Resources.NotFoundException {
        Resources resources = c56319S0n.A0E.getResources();
        float fA05 = A05(c56319S0n);
        int iFloor = resources.getDimension(R.dimen._name_removed__res_0x7f07000d) > 0.0f ? (int) Math.floor(fA05 / r1) : 0;
        float fA04 = A04(c56319S0n);
        int iMax = Math.max(iFloor, resources.getDimension(R.dimen._name_removed__res_0x7f07000e) > 0.0f ? (int) Math.floor(fA04 / r1) : 0);
        c56319S0n.A07 = iMax;
        if (iMax <= 1) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Max num of chat heads is ");
            sbA0k.append(iMax);
            sbA0k.append(". Debug info:");
            sbA0k.append("\n- ChatHeadsFullView width: ");
            ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
            Object objValueOf = StrictModeDI.empty;
            sbA0k.append(chatHeadsFullView != null ? Integer.valueOf(chatHeadsFullView.getWidth()) : StrictModeDI.empty);
            sbA0k.append("\n- ChatHeadsFullView height: ");
            ChatHeadsFullView chatHeadsFullView2 = c56319S0n.A1G;
            if (chatHeadsFullView2 != null) {
                objValueOf = Integer.valueOf(chatHeadsFullView2.getHeight());
            }
            sbA0k.append(objValueOf);
            sbA0k.append("\n- DisplayMetrics: ");
            AnonymousClass001.A1H(sbA0k, C18O.A08(c56319S0n.A0E));
            ((C0NH) c56319S0n.A0g.get()).DBI("T91158054:SmallMaxNumChatHeads", sbA0k.toString());
            c56319S0n.A07 = 2;
        }
        c56319S0n.A0N();
    }

    public static void A0U(C56319S0n c56319S0n) {
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c56319S0n.A19.A04.values());
        while (c4ggA0p.hasNext()) {
            ((EGS) c4ggA0p.next()).A0F = true;
        }
        C4GG c4ggA0p2 = AbstractC36437HSs.A0p(c56319S0n.A1A.A04.values());
        while (c4ggA0p2.hasNext()) {
            ((EGS) c4ggA0p2.next()).A0F = true;
        }
    }

    public static void A0V(C56319S0n c56319S0n) {
        C58538TMj c58538TMj = c56319S0n.A15;
        if (c58538TMj.A05 != null) {
            C48c c48cEdit = c58538TMj.A07.edit();
            c48cEdit.putBoolean(C1DM.A0W, true);
            c48cEdit.commit();
            C24750yX.A0G(c56319S0n.A0L, 0);
            SAB sab = c58538TMj.A05;
            if (sab != null) {
                sab.A03();
                c58538TMj.A05 = null;
            }
        }
    }

    public static void A0W(C56319S0n c56319S0n) {
        if (c56319S0n.A1a() || A11(SUL.INBOX_HEAD, c56319S0n)) {
            return;
        }
        c56319S0n.A0K();
    }

    public static void A0X(C56319S0n c56319S0n) {
        C58538TMj c58538TMj = c56319S0n.A15;
        FbSharedPreferences fbSharedPreferences = c58538TMj.A07;
        C28051Cd c28051Cd = C1DM.A0W;
        if ((!fbSharedPreferences.Ac7(c28051Cd, false)) && c58538TMj.A09 && !c56319S0n.A1g && c56319S0n.A1a() && !A14(c56319S0n, false)) {
            try {
                FbUserSession fbUserSession = c56319S0n.A0L;
                C24750yX.A0G(fbUserSession, 0);
                if ((!c58538TMj.A07.Ac7(c28051Cd, false)) && c58538TMj.A05 == null) {
                    try {
                        SAB sab = (SAB) c58538TMj.A08.get();
                        sab.A05(2132019980);
                        ((C56626SMb) ((AbstractC57339Sle) sab).A01).A01.setGravity(17);
                        ((C56626SMb) ((AbstractC57339Sle) sab).A01).A07 = false;
                        sab.A01();
                        c58538TMj.A05 = sab;
                        DisplayMetrics displayMetricsA08 = C18O.A08(c58538TMj.A00);
                        sab.A06(C0RG.A0C);
                        sab.A00 = displayMetricsA08.widthPixels / 2;
                        SAB.A00(sab);
                        sab.A01 = 0;
                        SAB.A00(sab);
                        TAZ taz = new TAZ(c58538TMj);
                        Handler handler = sab.A03;
                        handler.removeCallbacksAndMessages(null);
                        handler.postDelayed(new RunnableC59689Tvb(fbUserSession, sab, taz), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        sab.A04();
                    } catch (RemoteException e) {
                        C58538TMj.A01(c58538TMj, e, "T2190668:wm_ex_add_close_nux", "Failed to add chat head close nux window");
                    }
                }
            } catch (WindowManager.BadTokenException e2) {
                c56319S0n.A0T.softReport("ChatHeadWindowManager", "show nux failed", e2);
                c56319S0n.A1W = null;
                c56319S0n.A0K();
            }
        }
    }

    public static void A0Y(C56319S0n c56319S0n) {
        SAA saa = c56319S0n.A1J;
        if (saa != null) {
            AbstractC36439HSu.A1A(saa);
            AbstractC56627SMd.A05(saa, 0.0d);
            ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
            C0CO.A02(chatHeadsFullView);
            chatHeadsFullView.A0K.removeView(c56319S0n.A1J);
            c56319S0n.A1J.setOnClickListener(null);
            c56319S0n.A1J.A0U();
            c56319S0n.A1J = null;
            A09(c56319S0n);
            BubbleView bubbleView = c56319S0n.A0S;
            C0CO.A02(bubbleView);
            bubbleView.A0M.remove(SUL.OMNI_PICKER);
        }
    }

    public static void A0Z(C56319S0n c56319S0n) {
        String strA00 = AbstractC76793hO.A00(6);
        AbstractC56224RyX.A0p((C1SJ) c56319S0n.A0n.get(), c56319S0n.A0L, c56319S0n, C18M.A00(593));
        if (c56319S0n.A0S == null || A11(SUL.INBOX_HEAD, c56319S0n)) {
            c56319S0n.A17(strA00);
        } else {
            c56319S0n.A1X(null, C0RG.A00);
        }
    }

    public static void A0a(C56319S0n c56319S0n) {
        C58399TDb c58399TDb = c56319S0n.A1X;
        Rect rect = c56319S0n.A0G;
        C24750yX.A0G(rect, 0);
        synchronized (c58399TDb.A04) {
            rect.set(c58399TDb.A00);
        }
        if (Build.VERSION.SDK_INT >= 30 && AbstractC165617oR.A0A(c56319S0n.A0E).orientation == 2) {
            A0P(rect, c56319S0n.A0K);
        }
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        C0CO.A02(chatHeadsFullView);
        chatHeadsFullView.A0I.set(rect);
        ChatHeadsFullView.A03(chatHeadsFullView);
        c56319S0n.A0N();
        A09(c56319S0n);
    }

    public static void A0b(C56319S0n c56319S0n) {
        if (c56319S0n.A1J == null) {
            ((C35261ff) C272118f.A01(16661)).A01(C18M.A00(937));
            c56319S0n.A0J();
            SAA saa = new SAA(c56319S0n.A0E);
            saa.A0T(C01932._name_removed__res_0x7f1e010f);
            View viewFindViewById = saa.findViewById(R.id._name_removed__res_0x7f0b0437);
            C0CO.A02(viewFindViewById);
            saa.A00 = (ImageView) viewFindViewById;
            Context context = saa.getContext();
            AbstractC93744aC.A17(context);
            saa.A00.setImageDrawable(((GAV) AbstractC272018e.A07(context, 101183)).A00(EnumC34141dR.A12));
            c56319S0n.A1J = saa;
            saa.A0V();
            SAA saa2 = c56319S0n.A1J;
            ((AbstractC56627SMd) saa2).A00.A01 = c56319S0n.A0R;
            saa2.setOnClickListener(new TXt(c56319S0n, 3));
            c56319S0n.A1J.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 51));
            ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
            C0CO.A02(chatHeadsFullView);
            chatHeadsFullView.A0K.addView(c56319S0n.A1J, 0);
            PointF pointFB36 = (c56319S0n.A1g ? c56319S0n.A0P : c56319S0n.A1D).B36(A03(c56319S0n) - 2);
            ((AbstractC56627SMd) c56319S0n.A1J).A00.A06(pointFB36.x, pointFB36.y);
        }
        c56319S0n.A0Q(SUL.OMNI_PICKER);
    }

    public static void A0c(C56319S0n c56319S0n) {
        S1A s1a = c56319S0n.A1K;
        if (s1a != null) {
            AbstractC36439HSu.A1A(s1a);
            AbstractC56627SMd.A05(s1a, 0.0d);
            ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
            C0CO.A02(chatHeadsFullView);
            chatHeadsFullView.A0K.removeView(c56319S0n.A1K);
            c56319S0n.A1K.setOnClickListener(null);
            c56319S0n.A1K.A0U();
            c56319S0n.A1K = null;
            A09(c56319S0n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0d(C56319S0n c56319S0n) {
        boolean z;
        if (c56319S0n.A1e || c56319S0n.A1W == null) {
            return;
        }
        int iA01 = A01(c56319S0n);
        int i = c56319S0n.A04 + iA01;
        int iMax = Math.max(0, iA01);
        int iMin = Math.min(i, A05(c56319S0n));
        ChatHeadsMiniView chatHeadsMiniView = c56319S0n.A1H;
        C0CO.A02(chatHeadsMiniView);
        chatHeadsMiniView.A00 = iA01 - iMax;
        chatHeadsMiniView.requestLayout();
        THE the = c56319S0n.A1W;
        int iA02 = A02(c56319S0n);
        int i2 = iMin - iMax;
        int i3 = c56319S0n.A03;
        if (iMax < 0) {
            throw C18N.A0k();
        }
        Rect rect = the.A00;
        rect.set(iMax, iA02, i2 + iMax, i3 + iA02);
        C56619SLu c56619SLu = the.A05;
        if (c56619SLu.A09()) {
            c56619SLu.A06();
            c56619SLu.A08(true);
            int i4 = rect.top;
            WindowManager.LayoutParams layoutParamsA00 = S15.A00(c56619SLu);
            if (layoutParamsA00.y != i4) {
                layoutParamsA00.y = i4;
                S15.A01(c56619SLu);
            }
            int iWidth = rect.width();
            WindowManager.LayoutParams layoutParamsA002 = S15.A00(c56619SLu);
            if (((ViewGroup.LayoutParams) layoutParamsA002).width != iWidth) {
                ((ViewGroup.LayoutParams) layoutParamsA002).width = iWidth;
                S15.A01(c56619SLu);
            }
            int iHeight = rect.height();
            WindowManager.LayoutParams layoutParamsA003 = S15.A00(c56619SLu);
            if (((ViewGroup.LayoutParams) layoutParamsA003).height != iHeight) {
                ((ViewGroup.LayoutParams) layoutParamsA003).height = iHeight;
                S15.A01(c56619SLu);
            }
            c56619SLu.A04();
        } else {
            c56619SLu.A07(rect);
        }
        if (c56319S0n.A1h) {
            THE the2 = c56319S0n.A1W;
            the2.A01.removeCallbacksAndMessages(null);
            C56618SLt c56618SLt = the2.A04;
            c56618SLt.A06();
            InputMethodManager inputMethodManager = c56618SLt.A02;
            if (inputMethodManager != null) {
                AbstractC22359AkK.A1A(c56618SLt.A00, inputMethodManager);
            }
            S15.A02(c56618SLt, 8, true);
            S15.A02(c56618SLt, 16, true);
            c56618SLt.A08(true);
            c56618SLt.A04();
            the2.A05.A08(true);
            return;
        }
        if (c56319S0n.A1g) {
            c56319S0n.A1W.A01();
            return;
        }
        if (!(!c56319S0n.A1C.A01.isEmpty())) {
            z = A12(c56319S0n);
        }
        THE the3 = c56319S0n.A1W;
        if (!z) {
            the3.A02();
            return;
        }
        if (the3.A05()) {
            return;
        }
        if (the3.A04()) {
            THE.A00(the3);
            return;
        }
        the3.A02();
        the3.A01.removeCallbacksAndMessages(null);
        the3.A01.postDelayed(the3.A06, 500L);
    }

    public static void A0e(C56319S0n c56319S0n, float f, float f2) {
        int iA05 = A05(c56319S0n);
        int iA04 = A04(c56319S0n);
        int i = iA05 - c56319S0n.A04;
        int i2 = iA04 - c56319S0n.A03;
        boolean z = false;
        float f3 = 0.0f;
        if (f >= AbstractC36435HSq.A01(i)) {
            z = true;
            f3 = 1.0f;
        }
        c56319S0n.A00 = f3;
        C56320S0o c56320S0o = c56319S0n.A19;
        C4GG it = c56320S0o.A05().iterator();
        while (it.hasNext()) {
            ((EGS) it.next()).A0Y(z);
        }
        ChatHeadsMiniView chatHeadsMiniView = c56319S0n.A1H;
        C0CO.A02(chatHeadsMiniView);
        chatHeadsMiniView.A00(!z);
        C56335S1e c56335S1e = c56319S0n.A1I;
        if (c56335S1e != null) {
            c56335S1e.A02.get();
            S18.A00(c56335S1e.A01, z);
        }
        S1A s1a = c56319S0n.A1K;
        if (s1a != null) {
            s1a.A01.get();
            S18.A00(s1a.A02, z);
        }
        c56319S0n.A01 = AbstractC18590mV.A00((f2 - 0.0f) / (i2 - 0.0f), 0.0f, 1.0f);
        C48c c48cEdit = c56319S0n.A1T.edit();
        c48cEdit.Ck6(C24N.A00, c56319S0n.A00);
        c48cEdit.Ck6(C24N.A01, c56319S0n.A01);
        c48cEdit.commit();
        C5PQ c5pq = c56319S0n.A1N;
        FbUserSession fbUserSession = c56319S0n.A0L;
        float f4 = c56319S0n.A00;
        float f5 = c56319S0n.A01;
        int size = c56320S0o.A04.size();
        boolean z2 = c56319S0n.A1g;
        int i3 = c56319S0n.A05;
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36323629343986021L)) {
            TTn tTn = new TTn(fbUserSession, C5PQ.A00(c5pq), "dock", "");
            TTn.A00(tTn, size, i3, z2);
            Float fValueOf = Float.valueOf(f4);
            if (fValueOf != null) {
                tTn.A05("x", fValueOf.toString());
            }
            Float fValueOf2 = Float.valueOf(f5);
            if (fValueOf2 != null) {
                tTn.A05("y", fValueOf2.toString());
            }
            tTn.A05("device_model", Build.MODEL);
            Integer numValueOf = Integer.valueOf(iA05);
            if (numValueOf != null) {
                tTn.A05("device_width", numValueOf.toString());
            }
            Integer numValueOf2 = Integer.valueOf(iA04);
            if (numValueOf2 != null) {
                tTn.A05("device_height", numValueOf2.toString());
            }
            tTn.A03();
        }
        if (AbstractC56224RyX.A1R()) {
            LCG lcg = (LCG) C273418w.A0D(c5pq.A00);
            C2R7 c2r7A00 = S1Y.A00(ImmutableList.m410of(), "dock");
            AbstractC56224RyX.A0q(c2r7A00, size, i3, z2);
            c2r7A00.A0B("x", f4);
            c2r7A00.A0B("y", f5);
            c2r7A00.A0E("device_model", Build.MODEL);
            c2r7A00.A0C("device_width", iA05);
            c2r7A00.A0C("device_height", iA04);
            c2r7A00.A0E(C18M.A00(32), "chat_heads");
            if (C18960nH.A01.BYv(2)) {
                C2R7.A01(c2r7A00);
            }
            lcg.A00.A03(c2r7A00);
        }
    }

    public static void A0f(C56319S0n c56319S0n, int i) {
        int iA01;
        int iA02;
        Integer num;
        if (c56319S0n.A19.A04.isEmpty()) {
            return;
        }
        C58538TMj c58538TMj = c56319S0n.A15;
        FbUserSession fbUserSession = c56319S0n.A0L;
        if (!c58538TMj.A03(fbUserSession) || A14(c56319S0n, false)) {
            return;
        }
        if (c56319S0n.A00 > 0.5f) {
            iA01 = (A05(c56319S0n) - A01(c56319S0n)) - c56319S0n.A04;
            iA02 = A02(c56319S0n);
            num = C0RG.A00;
        } else {
            iA01 = A01(c56319S0n);
            iA02 = A02(c56319S0n);
            num = C0RG.A01;
        }
        Resources resources = c56319S0n.A0E.getResources();
        Point point = new Point(iA01 + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19004e), iA02 + (resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190085) / 2));
        C24750yX.A0H(fbUserSession, 0, num);
        Handler handler = c58538TMj.A01;
        handler.removeCallbacksAndMessages(null);
        if (i > 0) {
            handler.postDelayed(new RunnableC59717TwB(point, fbUserSession, c58538TMj, num), i);
        } else {
            C58538TMj.A00(point, fbUserSession, c58538TMj, num);
        }
    }

    public static void A0g(C56319S0n c56319S0n, EGS egs) {
        ThreadKey threadKey = egs.A03;
        C56320S0o c56320S0o = c56319S0n.A19;
        int iA02 = c56320S0o.A02(threadKey);
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        C0CO.A02(chatHeadsFullView);
        FrameLayout frameLayout = chatHeadsFullView.A0K;
        EGS egsA03 = c56320S0o.A03(iA02);
        C0CO.A02(egsA03);
        EGS egsA032 = c56319S0n.A1A.A03(iA02);
        C0CO.A02(egsA032);
        frameLayout.bringChildToFront(egsA03);
        ChatHeadsMiniView chatHeadsMiniView = c56319S0n.A1H;
        C0CO.A02(chatHeadsMiniView);
        chatHeadsMiniView.bringChildToFront(egsA032);
    }

    public static void A0h(C56319S0n c56319S0n, EGS egs) {
        if (egs.A0D) {
            c56319S0n.A0M();
        }
        egs.setOnTouchListener(null);
        ((AbstractC56627SMd) egs).A00.A01 = null;
        egs.A0U();
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        C0CO.A02(chatHeadsFullView);
        chatHeadsFullView.A0K.removeView(egs);
    }

    public static void A0i(C56319S0n c56319S0n, EGS egs) {
        EGS egs2 = c56319S0n.A1M;
        if (egs2 != null) {
            egs2.A0C = false;
            EGS egsA04 = c56319S0n.A1A.A04(egs2.A03);
            if (egsA04 != null) {
                egsA04.A0C = false;
            }
        }
        c56319S0n.A1M = egs;
        if (egs != null) {
            egs.A0C = true;
            EGS egsA042 = c56319S0n.A1A.A04(egs.A03);
            if (egsA042 != null) {
                egsA042.A0C = true;
            }
        }
        A09(c56319S0n);
        if (C18N.A1X(C1CO.A05(c56319S0n.A0L), 72343677514688644L)) {
            return;
        }
        c56319S0n.A0O();
    }

    public static void A0j(C56319S0n c56319S0n, EGS egs, String str) {
        if (!A13(c56319S0n, egs.A03) || c56319S0n.A0S == null) {
            return;
        }
        c56319S0n.A0u(str);
        A0i(c56319S0n, null);
        C1E6.A0D(new H8G(str, c56319S0n, 2), BubbleView.A01(c56319S0n.A0S, false));
    }

    public static void A0k(C56319S0n c56319S0n, ThreadKey threadKey) {
        InterfaceC60181UCl interfaceC60181UClA07;
        C56320S0o c56320S0o = c56319S0n.A19;
        SUL sulA06 = A06(c56319S0n, threadKey);
        Map map = c56320S0o.A03;
        if ((!map.containsKey(sulA06) || AbstractC50866Og1.A0A(sulA06, map) == 0) && (interfaceC60181UClA07 = A07(c56319S0n, threadKey)) != null) {
            interfaceC60181UClA07.CZZ();
        }
    }

    public static void A0l(C56319S0n c56319S0n, ThreadKey threadKey, NavigationTrigger navigationTrigger, EnumC28021Bz enumC28021Bz, Long l) {
        String str = navigationTrigger == null ? null : navigationTrigger.A05;
        C5PQ c5pq = c56319S0n.A1N;
        FbUserSession fbUserSession = c56319S0n.A0L;
        C56320S0o c56320S0o = c56319S0n.A19;
        int size = c56320S0o.A04.size();
        boolean z = c56319S0n.A1g;
        int i = c56319S0n.A05;
        C24750yX.A0I(fbUserSession, threadKey);
        if (C18N.A1X(C1CO.A08(), 36323629343986021L)) {
            C58365TBr c58365TBrA00 = C5PQ.A00(c5pq);
            String str2 = str;
            if (str == null) {
                str2 = "NULL_TRIGGER";
            }
            TTn tTn = new TTn(fbUserSession, c58365TBrA00, "pop", str2);
            TTn.A00(tTn, size, i, z);
            tTn.A04(threadKey);
            tTn.A03();
        }
        if (AbstractC56224RyX.A1R()) {
            LCG lcg = (LCG) C273418w.A0D(c5pq.A00);
            C2R7 c2r7A00 = S1Y.A00(ImmutableList.m411of((Object) threadKey), "pop");
            AbstractC56224RyX.A0q(c2r7A00, size, i, z);
            if (str != null) {
                c2r7A00.A0E("reason", str);
            }
            LCG.A01(c2r7A00, lcg);
        }
        if (c56320S0o.A04.containsKey(threadKey.toString())) {
            return;
        }
        c56319S0n.A0E(threadKey, enumC28021Bz, l);
    }

    public static void A0m(C56319S0n c56319S0n, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, Long l, String str, long j, boolean z) {
        A08(c56319S0n, threadKey, NavigationTrigger.A05(str), j != -1 ? new MessageDeepLinkInfo(null, null, null, "", AnonymousClass001.A0x(), 1L, j, false) : null, null, enumC28021Bz, l, z);
    }

    public static void A0n(C56319S0n c56319S0n, ThreadKey threadKey, String str) {
        c56319S0n.A0p.get();
        FbUserSession fbUserSession = c56319S0n.A0L;
        if (C18N.A1X(C1CO.A05(fbUserSession), 72342062607376565L)) {
            ((C29321Iv) c56319S0n.A0X.get()).A04(937170214);
        }
        C25W.A00(fbUserSession, c56319S0n.A0E);
        boolean zA00 = C126565xc.A00(threadKey, (C126565xc) c56319S0n.A0x.get());
        int iHashCode = threadKey.A0z().hashCode();
        boolean zA15 = threadKey.A15();
        String strA00 = AbstractC141016ig.A00(((C2B0) c56319S0n.A0y.get()).A05);
        ChatHeadToggleThread chatHeadToggleThread = new ChatHeadToggleThread(iHashCode);
        chatHeadToggleThread.A01 = str;
        chatHeadToggleThread.A02 = zA15;
        chatHeadToggleThread.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C140056gy c140056gyA00 = AbstractC141026ih.A00();
        c140056gyA00.A0C = threadKey.A06.name();
        c140056gyA00.A09 = "chat_head";
        c140056gyA00.A0K = zA00;
        C25W.A01(c140056gyA00, chatHeadToggleThread);
    }

    public static void A0o(C56319S0n c56319S0n, ImmutableList immutableList, String str) {
        if (immutableList.isEmpty()) {
            return;
        }
        A0p(c56319S0n, immutableList, str);
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            EGS egs = (EGS) it.next();
            C0CO.A02(egs);
            ThreadKey threadKey = egs.A03;
            C56320S0o c56320S0o = c56319S0n.A19;
            if (!c56320S0o.A04.isEmpty()) {
                EGS egsA03 = c56320S0o.A03(0);
                C0CO.A02(egsA03);
                if (Objects.equal(threadKey, egsA03.A03)) {
                    A0C(c56319S0n);
                }
            }
            c56320S0o.A07(threadKey);
            A0h(c56319S0n, egs);
            A0k(c56319S0n, egs.A03);
            C56320S0o c56320S0o2 = c56319S0n.A1A;
            EGS egsA04 = c56320S0o2.A04(threadKey);
            if (egsA04 != null) {
                ChatHeadsMiniView chatHeadsMiniView = c56319S0n.A1H;
                C0CO.A02(chatHeadsMiniView);
                egsA04.A0U();
                chatHeadsMiniView.removeView(egsA04);
            }
            c56320S0o2.A07(threadKey);
            c56319S0n.A12.A02(c56319S0n.A0L, threadKey);
            if ("drop_to_close".equals(str)) {
                C139736gO c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n);
                FbUserSession fbUserSession = c56319S0n.A0L;
                ThreadKey threadKey2 = egs.A03;
                C24750yX.A0I(fbUserSession, threadKey2);
                C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey2, "CHAT_HEAD_DISMISS_EVENT");
            }
            C126495xU c126495xU = C126495xU.A01;
            ThreadKey threadKey3 = egs.A03;
            synchronized (c126495xU) {
                if (C126495xU.A00 == threadKey3) {
                    C126495xU.A00 = null;
                }
            }
        }
        if (!(!c56319S0n.A19.A04.isEmpty())) {
            A0j(c56319S0n, (EGS) C18N.A0p(immutableList), str);
            A09(c56319S0n);
            A0W(c56319S0n);
        } else if (c56319S0n.A1g) {
            if (immutableList.contains(c56319S0n.A1M)) {
                A0q(c56319S0n, str);
            } else {
                A09(c56319S0n);
            }
        }
    }

    public static void A0p(C56319S0n c56319S0n, ImmutableList immutableList, String str) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            EGS egs = (EGS) it.next();
            ThreadKey threadKey = egs.A03;
            C2N6.A07(threadKey, "threadKey");
            int i = egs.A00;
            C46963MYi c46963MYi = new C46963MYi();
            C2N6.A07(threadKey, "threadKey");
            c46963MYi.A01 = threadKey;
            c46963MYi.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c46963MYi);
        }
        C5PQ c5pq = c56319S0n.A1N;
        FbUserSession fbUserSession = c56319S0n.A0L;
        ImmutableList immutableListBuild = builder.build();
        C56320S0o c56320S0o = c56319S0n.A19;
        int size = c56320S0o.A04.size();
        boolean z = c56319S0n.A1g;
        int i2 = c56319S0n.A05;
        boolean zA0V = C24750yX.A0V(fbUserSession, immutableListBuild);
        if (C18N.A1X(C1CO.A08(), 36323629343986021L)) {
            C58365TBr c58365TBrA00 = C5PQ.A00(c5pq);
            String str2 = str;
            if (str == null) {
                str2 = "NULL_TRIGGER";
            }
            TTn tTn = new TTn(fbUserSession, c58365TBrA00, "remove", str2);
            TTn.A00(tTn, size, i2, z);
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListBuild);
            Iterator<E> it2 = immutableListBuild.iterator();
            while (it2.hasNext()) {
                arrayListA1R.add(((C46963MYi) it2.next()).A01);
            }
            ImmutableList immutableListA0d = C18N.A0d(AbstractC12100Xa.A0m(arrayListA1R));
            ArrayList arrayListA0m = AbstractC56224RyX.A0m(immutableListA0d);
            ArrayList arrayListA0m2 = AbstractC56224RyX.A0m(immutableListA0d);
            C4GG c4ggA0e = C18N.A0e(immutableListA0d);
            while (c4ggA0e.hasNext()) {
                Object next = c4ggA0e.next();
                C24750yX.A0C(next);
                ThreadKey threadKey2 = (ThreadKey) next;
                if (ThreadKey.A0m(threadKey2) || threadKey2.A1P()) {
                    arrayListA0m.add(String.valueOf(threadKey2.A04));
                } else {
                    arrayListA0m2.add(String.valueOf(threadKey2.A02));
                }
            }
            if (!arrayListA0m.isEmpty()) {
                tTn.A05("thread_fbids", AbstractC56225RyY.A0z(arrayListA0m));
            }
            if (!arrayListA0m2.isEmpty()) {
                tTn.A05("user_keys", AbstractC56225RyY.A0z(arrayListA0m2));
            }
            C273418w.A0G(c5pq.A00);
            tTn.A05(AbstractC76793hO.A00(45), LCG.A00(immutableListBuild));
            tTn.A03();
        }
        if (AbstractC56224RyX.A1R()) {
            LCG lcg = (LCG) C273418w.A0D(c5pq.A00);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            C4GG c4ggA0e2 = C18N.A0e(immutableListBuild);
            while (c4ggA0e2.hasNext()) {
                builder2.add((Object) ((C46963MYi) c4ggA0e2.next()).A01);
            }
            ImmutableList immutableListA01 = C1C4.A01(builder2);
            C2R7 c2r7A00 = S1Y.A00(immutableListA01, "remove");
            c2r7A00.A0C("gesture_headcount", immutableListA01.size());
            AbstractC56224RyX.A0q(c2r7A00, size, i2, z);
            if (str != null) {
                c2r7A00.A0E("reason", str);
            }
            c2r7A00.A0E(AbstractC76793hO.A00(45), LCG.A00(immutableListBuild));
            LCG.A01(c2r7A00, lcg);
        }
        if (c56319S0n.A0y() && c56320S0o.A04.size() == zA0V) {
            ((C57254Sjl) c56319S0n.A0t.get()).A00();
        }
    }

    public static void A0q(C56319S0n c56319S0n, String str) {
        if (!(!c56319S0n.A19.A04.isEmpty())) {
            c56319S0n.A0K();
        } else {
            A0i(c56319S0n, null);
            c56319S0n.A1W(str);
        }
    }

    private void A0r(EGS egs) {
        ThreadKey threadKey = egs.A03;
        C56320S0o c56320S0o = this.A19;
        if (!c56320S0o.A04.containsKey(threadKey.toString())) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC165597oP.A00(110));
            AnonymousClass001.A1H(sbA0k, threadKey);
            sbA0k.append("chatHeadViews_size=");
            sbA0k.append(c56320S0o.A04.size());
            EGS egs2 = this.A1M;
            if (egs2 != null) {
                sbA0k.append("selectedChatHeadThreadKey=");
                sbA0k.append(egs2.A03);
            }
            this.A0T.DBI("ChatHeadWindowManager: moveChatHeadToFront attempting to move invalid chat head", sbA0k.toString());
            return;
        }
        if (c56320S0o.A09(threadKey, 0)) {
            ViewParent parent = egs.getParent();
            if (parent != null) {
                parent.bringChildToFront(egs);
            }
            C56320S0o c56320S0o2 = this.A1A;
            c56320S0o2.A09(threadKey, 0);
            EGS egsA04 = c56320S0o2.A04(threadKey);
            if (egsA04 != null) {
                ChatHeadsMiniView chatHeadsMiniView = this.A1H;
                C0CO.A02(chatHeadsMiniView);
                chatHeadsMiniView.bringChildToFront(egsA04);
            }
        }
    }

    private void A0s(ThreadKey threadKey, int i) {
        EGS egsA04 = this.A19.A04(threadKey);
        if (egsA04 != null) {
            if (egsA04.A00 != i && i <= 1 && ((this.A1g || (!this.A1C.A01.isEmpty()) || !A12(this)) && C18N.A1X(C1CO.A0A(this.A0L), 36320975054717994L))) {
                ((ScheduledExecutorService) this.A0s.get()).schedule(new TtH(this), ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36602450031548673L), TimeUnit.MILLISECONDS);
            }
            if (egsA04.A00 != i) {
                egsA04.A00 = i;
                EGS.A01(egsA04);
            }
            EGS egsA042 = this.A1A.A04(threadKey);
            if (egsA042 != null && egsA042.A00 != i) {
                egsA042.A00 = i;
                EGS.A01(egsA042);
            }
        }
        if (C18N.A1X(C1CO.A05(this.A0L), 72343677514688644L)) {
            return;
        }
        A0O();
    }

    private void A0t(ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        C57254Sjl c57254Sjl = (C57254Sjl) this.A0t.get();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC93744aC.A0f(c57254Sjl.A01, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        Intent intentA08 = AnonymousClass001.A08("chat_heads_status_change");
        intentA08.putExtra("chat_heads", "open");
        ((C49Y) C273418w.A0D(c57254Sjl.A02)).Cur(intentA08);
        C5PQ c5pq = this.A1N;
        FbUserSession fbUserSession2 = this.A0L;
        boolean zA0V = C24750yX.A0V(fbUserSession2, threadKey);
        if (C18N.A1X(C1CO.A0B(enumC28021Bz, 2), 36323629344117095L)) {
            if (threadKey.A15()) {
                return;
            }
            C58365TBr c58365TBrA00 = C5PQ.A00(c5pq);
            C5PQ.A01(c5pq);
            int iA00 = C186048pM.A00(enumC28021Bz);
            TTn tTn = new TTn(fbUserSession2, c58365TBrA00, "uncollapse", iA00 != zA0V ? iA00 != 2 ? iA00 != 3 ? XplatRemoteAsset.UNKNOWN : "open_from_thread_details" : "open_from_inbox" : AnonymousClass000.A00(250));
            tTn.A05("legacy_table_source", "messenger_chat_head_events");
            tTn.A05("uncollapse_landing", "thread");
            Long lValueOf = Long.valueOf(threadKey.A04);
            if (lValueOf != null) {
                tTn.A05("thread_fbid", lValueOf.toString());
            }
            tTn.A05("thread_key", threadKey.A0y());
            tTn.A05("thread_type", AbstractC77253iK.A00(threadKey).toString());
            tTn.A03();
        }
        if (ECG.A1a(C1CO.A08(), 36323629344182632L)) {
            C5PQ.A01(c5pq);
            C186048pM.A02(EnumC186058pN.THREAD, threadKey, !threadKey.A15() ? C186048pM.A00(enumC28021Bz) : 0);
        }
    }

    private void A0u(String str) {
        ThreadKey threadKey;
        C5PQ c5pq = this.A1N;
        FbUserSession fbUserSession = this.A0L;
        if (A0y()) {
            EGS egs = this.A1M;
            C0CO.A02(egs);
            threadKey = egs.A03;
        } else {
            threadKey = null;
        }
        int size = this.A19.A04.size();
        boolean z = this.A1g;
        int i = this.A05;
        if (C18N.A1X(C1CO.A0A(fbUserSession), 36323629343986021L)) {
            C58365TBr c58365TBrA00 = C5PQ.A00(c5pq);
            String str2 = str;
            if (str == null) {
                str2 = "NULL_TRIGGER";
            }
            TTn tTn = new TTn(fbUserSession, c58365TBrA00, "collapse", str2);
            TTn.A00(tTn, size, i, z);
            tTn.A04(threadKey);
            tTn.A03();
        }
        if (AbstractC56224RyX.A1R()) {
            LCG lcg = (LCG) C273418w.A0D(c5pq.A00);
            C2R7 c2r7A00 = S1Y.A00(threadKey == null ? ImmutableList.m410of() : ImmutableList.m411of((Object) threadKey), "close");
            AbstractC56224RyX.A0q(c2r7A00, size, i, z);
            if (str != null) {
                c2r7A00.A0E("reason", str);
            }
            LCG.A01(c2r7A00, lcg);
        }
        if (A0y()) {
            ((C57254Sjl) this.A0t.get()).A00();
        }
    }

    private void A0v(String str, Bundle bundle) {
        Context context = this.A0E;
        Intent intent = new Intent(context, (Class<?>) ChatHeadService.class);
        intent.setAction(str);
        intent.putExtras(bundle);
        C072409y c072409y = new C072409y();
        c072409y.A0D(intent, context.getClassLoader());
        PendingIntent pendingIntentA03 = c072409y.A03(context, 0, 1342177280);
        Intent intent2 = new Intent(context, (Class<?>) KeyguardPendingIntentActivity.class);
        intent2.putExtra(AbstractC44809L6o.A00(225), pendingIntentA03);
        intent2.addFlags(268435456);
        this.A1U.A06().A0B(context, intent2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0w(List list) {
        boolean z;
        boolean z2;
        Iterator it = list.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            EGS egs = (EGS) it.next();
            if (!z3) {
                z2 = true;
                z = true;
                if (egs.A00 <= 0) {
                    z = z3;
                    z2 = false;
                }
            }
            if (z2 != egs.A0E) {
                egs.A0E = z2;
                EGS.A01(egs);
            }
            z3 = z;
        }
    }

    private void A0x(boolean z) {
        if (this.A1l || !A14(this, z)) {
            return;
        }
        this.A1l = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        C4GG c4ggA0p = AbstractC36437HSs.A0p(this.A19.A04.values());
        while (c4ggA0p.hasNext()) {
            ((View) c4ggA0p.next()).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(A0A(0.0f));
        arrayListA0t.add(A0C(this));
        C58538TMj c58538TMj = this.A15;
        FbUserSession fbUserSession = this.A0L;
        C24750yX.A0G(fbUserSession, 0);
        c58538TMj.A02(fbUserSession);
        SAB sab = c58538TMj.A05;
        if (sab != null) {
            sab.A03();
            c58538TMj.A05 = null;
        }
        C1E6.A0D(new S1W(this, 2), C1E6.A00(arrayListA0t));
        A17("hide_request");
        ((C4uf) C1C7.A04(fbUserSession, 49198)).A05(AbstractC104354uk.A00, true);
    }

    private boolean A0y() {
        BubbleView bubbleView;
        if (!this.A1g || (bubbleView = this.A0S) == null) {
            return false;
        }
        SUL sul = bubbleView.A07;
        return (sul == SUL.CHAT_THREAD || sul == SUL.MSYS_CHAT_THREAD) && this.A1M != null;
    }

    private boolean A0z() {
        C51432Pj c51432Pj = (C51432Pj) this.A0m.get();
        FbUserSession fbUserSession = this.A0L;
        return !c51432Pj.A01(fbUserSession) && C113635Ur.A01(fbUserSession);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A10() {
        boolean z;
        EGS egsA03;
        while (A03(this) >= this.A07) {
            if (!this.A1g) {
                z = this.A19.A04.size() <= 1;
            }
            if (z) {
                return false;
            }
            C56320S0o c56320S0o = this.A19;
            int size = c56320S0o.A04.size();
            do {
                size--;
                if (size < 0) {
                    return false;
                }
                egsA03 = c56320S0o.A03(size);
                C0CO.A02(egsA03);
            } while (A13(this, egsA03.A03));
            ThreadKey threadKey = egsA03.A03;
            C139736gO c139736gOA0Y = AbstractC56224RyX.A0Y(this);
            FbUserSession fbUserSession = this.A0L;
            C18O.A1K(fbUserSession, 0, threadKey);
            C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, "CHAT_HEAD_DROP_EVENT");
            A0o(this, ImmutableList.m411of((Object) egsA03), "max_chathead_limit");
        }
        return true;
    }

    public static boolean A11(SUL sul, C56319S0n c56319S0n) {
        BubbleView bubbleView;
        return c56319S0n.A1g && (bubbleView = c56319S0n.A0S) != null && bubbleView.A07 == sul;
    }

    public static boolean A12(C56319S0n c56319S0n) {
        C56320S0o c56320S0o = c56319S0n.A19;
        int size = c56320S0o.A04.size();
        for (int i = 0; i < size; i++) {
            EGS egsA03 = c56320S0o.A03(i);
            C0CO.A02(egsA03);
            C36748Hcc c36748Hcc = ((AbstractC56627SMd) egsA03).A00;
            if (!c36748Hcc.A03.A0C() || !c36748Hcc.A04.A0C()) {
                return false;
            }
        }
        Iterator it = c56319S0n.A0G().iterator();
        while (it.hasNext()) {
            C36748Hcc c36748Hcc2 = ((AbstractC56627SMd) it.next()).A00;
            if (!c36748Hcc2.A03.A0C() || !c36748Hcc2.A04.A0C()) {
                return false;
            }
        }
        return true;
    }

    public static boolean A13(C56319S0n c56319S0n, ThreadKey threadKey) {
        if (!c56319S0n.A0y()) {
            return false;
        }
        EGS egs = c56319S0n.A1M;
        C0CO.A02(egs);
        return Objects.equal(threadKey, egs.A03);
    }

    public static boolean A14(C56319S0n c56319S0n, boolean z) {
        return ((z || !c56319S0n.A1g) && c56319S0n.A1j != 0) || (c56319S0n.A1j & 4) != 0;
    }

    private boolean A15(boolean z) {
        C0M4 c0m4 = this.A0k;
        if (C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36323259976798324L)) {
            z = C82O.A00;
        }
        return z || C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36322585667193988L);
    }

    public ChatHeadsFullView A16() {
        return this.A1G;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public ListenableFuture A17(String str) {
        BubbleView bubbleView;
        C139736gO c139736gOA0Y;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        String str2;
        if (!this.A1g) {
            return C1FJ.A01;
        }
        if (str != null && this.A1M != null) {
            switch (str.hashCode()) {
                case -1804889733:
                    if (str.equals("chathead_click_expended")) {
                        c139736gOA0Y = AbstractC56224RyX.A0Y(this);
                        fbUserSession = this.A0L;
                        threadKey = this.A1M.A03;
                        C18O.A1K(fbUserSession, 0, threadKey);
                        str2 = "CHAT_HEAD_CLICK_BUBBLE_MINIMIZE_EVENT";
                        C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, str2);
                        break;
                    }
                    break;
                case -1610416910:
                    if (str.equals("close_sys_dialogs")) {
                        c139736gOA0Y = AbstractC56224RyX.A0Y(this);
                        fbUserSession = this.A0L;
                        threadKey = this.A1M.A03;
                        C18O.A1K(fbUserSession, 0, threadKey);
                        str2 = "CHAT_HEAD_CLICK_HOME_BUTTON_MINIMIZE_EVENT";
                        C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, str2);
                        break;
                    }
                    break;
                case -893580357:
                    if (str.equals(ECE.A00(707))) {
                        c139736gOA0Y = AbstractC56224RyX.A0Y(this);
                        fbUserSession = this.A0L;
                        threadKey = this.A1M.A03;
                        C18O.A1K(fbUserSession, 0, threadKey);
                        str2 = "CHAT_HEAD_SWIPE_UP_MINIMIZE_EVENT";
                        C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, str2);
                        break;
                    }
                    break;
                case 200103665:
                    if (str.equals("click_popupspace")) {
                        c139736gOA0Y = AbstractC56224RyX.A0Y(this);
                        fbUserSession = this.A0L;
                        threadKey = this.A1M.A03;
                        C18O.A1K(fbUserSession, 0, threadKey);
                        str2 = "CHAT_HEAD_CLICK_EMPTY_SPACE_MINIMIZE_EVENT";
                        C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, str2);
                        break;
                    }
                    break;
            }
        }
        C0M4 c0m4 = this.A0b;
        C0M4 c0m42 = ((TAQ) c0m4.get()).A00.A00;
        ((QuickPerformanceLogger) c0m42.get()).markerStart(937171283);
        ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(937171283, "collapse_reason", str);
        if (str != null && str.equals("chathead_click_expended") && this.A1M != null) {
            TAQ taq = (TAQ) c0m4.get();
            ThreadKey threadKey2 = this.A1M.A03;
            C24750yX.A0G(threadKey2, 1);
            C273418w.A0C(taq.A00).markerAnnotate(937171283, "thread_type", threadKey2.A06.name());
        }
        this.A18.A00 = false;
        A0u(str);
        C126495xU.A01.A00(null);
        this.A1g = false;
        for (AbstractC56627SMd abstractC56627SMd : A0G()) {
            if (abstractC56627SMd instanceof U88) {
                ((U88) abstractC56627SMd).Cwl(false);
            }
            AbstractC36439HSu.A1A(abstractC56627SMd);
            AbstractC56627SMd.A05(abstractC56627SMd, 0.0d);
        }
        EGS egs = this.A1M;
        if (egs != null) {
            A0r(egs);
        }
        A09(this);
        this.A1M = null;
        A0x(false);
        SettableFuture settableFutureA0f = C18N.A0f();
        if (this.A0S != null) {
            if (this.A19.A04.isEmpty()) {
                bubbleView = this.A0S;
            } else {
                float fA01 = A01(this) + (this.A04 / 2);
                float fA02 = A02(this) + (this.A03 / 2);
                bubbleView = this.A0S;
                if (bubbleView.A0H) {
                    C36748Hcc c36748Hcc = bubbleView.A09;
                    C36748Hcc.A00(c36748Hcc, fA01 - (bubbleView.getPivotX() - bubbleView.A03), fA02 - (bubbleView.getPivotY() - bubbleView.A04));
                    C36748Hcc.A02(c36748Hcc);
                }
            }
            C59394Tnb.A01(BubbleView.A01(bubbleView, false), settableFutureA0f, this, 3);
            return settableFutureA0f;
        }
        ChatHeadsFullView chatHeadsFullView = this.A1G;
        if (chatHeadsFullView == null || chatHeadsFullView.A09 == null) {
            THE the = this.A1W;
            if (the != null && !the.A04() && !this.A1W.A05()) {
                this.A1W.A02();
            }
            ChatHeadsFullView chatHeadsFullView2 = this.A1G;
            if (chatHeadsFullView2 != null) {
                View view = chatHeadsFullView2.A03;
                if (view != null) {
                    view.setAlpha(0.0f);
                }
                chatHeadsFullView2.A0M.setVisibility(8);
            }
        } else {
            A0B(this);
        }
        settableFutureA0f.set(null);
        C273418w.A0C(((TAQ) c0m4.get()).A00).markerEnd(937171283, (short) 2);
        return settableFutureA0f;
    }

    public /* synthetic */ Void A18(ThreadKey threadKey, EnumC28021Bz enumC28021Bz, String str) {
        EGS egsA04 = this.A19.A04(threadKey);
        if (Build.VERSION.SDK_INT >= 34 && C18N.A1X(C1CO.A0A(this.A0L), 36322469702880144L)) {
            ((C24K) C272118f.A01(65681)).A03();
        }
        if (egsA04 == null) {
            return null;
        }
        A0i(this, egsA04);
        egsA04.A0D = false;
        A0R(A06(this, threadKey), this);
        A0t(threadKey, enumC28021Bz);
        if (EnumC28021Bz.A1p == enumC28021Bz) {
            A0D(egsA04);
            A09(this);
        }
        ((C186078pP) this.A0d.get()).A01(this.A0L, this.A0S, threadKey, str, this.A1g);
        return null;
    }

    public void A19() {
        this.A1j |= 1;
        A0x(true);
    }

    public void A1A() {
        Iterator<E> it = ImmutableList.copyOf(this.A19.A04.values()).iterator();
        while (it.hasNext()) {
            EGS egs = (EGS) it.next();
            if (!egs.A0F) {
                A0o(this, ImmutableList.m411of((Object) egs), "clean_unread");
            }
        }
    }

    public void A1B() throws Resources.NotFoundException {
        THE the;
        FbSharedPreferences fbSharedPreferences = this.A1T;
        this.A00 = fbSharedPreferences.Ap8(C24N.A00, 1.0f);
        this.A01 = fbSharedPreferences.Ap8(C24N.A01, 0.17f);
        Resources resources = this.A0E.getResources();
        this.A04 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190085);
        this.A03 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190085);
        this.A02 = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190079);
        this.A08 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19008a);
        this.A09 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
        this.A0A = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190088);
        this.A0B = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190089);
        this.A06 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190074);
        this.A0q.get();
        C0CO.A04(AnonymousClass001.A1T(this.A1G));
        ChatHeadsFullView chatHeadsFullView = new ChatHeadsFullView(this.A0E);
        this.A1G = chatHeadsFullView;
        chatHeadsFullView.A06 = new C58326TAa(this);
        chatHeadsFullView.A07 = new C58327TAb(this);
        chatHeadsFullView.A08 = new C58328TAc(this);
        this.A1G.setAccessibilityDelegate(new HW7(this, 1));
        ChatHeadsMiniView chatHeadsMiniView = new ChatHeadsMiniView(this.A0E);
        Resources resources2 = chatHeadsMiniView.getResources();
        chatHeadsMiniView.A01 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
        chatHeadsMiniView.setContentDescription(resources2.getString(2132019996));
        chatHeadsMiniView.setId(R.id._name_removed__res_0x7f0b043a);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1H = chatHeadsMiniView;
        ViewOnAttachStateChangeListenerC48795Nb8 viewOnAttachStateChangeListenerC48795Nb8 = (ViewOnAttachStateChangeListenerC48795Nb8) this.A0Z.get();
        ChatHeadsMiniView chatHeadsMiniView2 = this.A1H;
        C24750yX.A0G(chatHeadsMiniView2, 0);
        viewOnAttachStateChangeListenerC48795Nb8.A01 = chatHeadsMiniView2;
        chatHeadsMiniView2.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC48795Nb8);
        this.A1H.A00(!C18O.A1T((this.A00 > 0.5f ? 1 : (this.A00 == 0.5f ? 0 : -1))));
        try {
            Context context = this.A0D;
            InputMethodManager inputMethodManager = (InputMethodManager) C28231Dh.A01(context, 131209);
            WindowManager windowManager = (WindowManager) C28231Dh.A01(context, 131208);
            ChatHeadsFullView chatHeadsFullView2 = this.A1G;
            C0CO.A02(chatHeadsFullView2);
            ChatHeadsMiniView chatHeadsMiniView3 = this.A1H;
            C0CO.A02(chatHeadsMiniView3);
            boolean z = !this.A1d;
            C18Q.A0J(1, inputMethodManager, windowManager, chatHeadsFullView2, chatHeadsMiniView3);
            THE the2 = new THE();
            the2.A02 = chatHeadsFullView2;
            the2.A03 = chatHeadsMiniView3;
            the2.A01 = AnonymousClass001.A09();
            the2.A00 = AbstractC36435HSq.A0Y();
            the2.A06 = new RunnableC59615Ttu(the2);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 65816, -3);
            if (z) {
                layoutParams.flags |= EditorInfoCompat.IME_FLAG_NO_PERSONALIZED_LEARNING;
            }
            layoutParams.gravity = 51;
            layoutParams.softInputMode = 16;
            layoutParams.layoutInDisplayCutoutMode = 1;
            C56618SLt c56618SLt = new C56618SLt();
            c56618SLt.A00 = chatHeadsFullView2;
            c56618SLt.A02 = inputMethodManager;
            c56618SLt.A01 = windowManager;
            c56618SLt.A03 = true;
            chatHeadsFullView2.setLayoutParams(layoutParams);
            c56618SLt.A08(true);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            the2.A04 = c56618SLt;
            c56618SLt.A03();
            C56619SLu c56619SLu = new C56619SLu(chatHeadsMiniView3, windowManager);
            the2.A05 = c56619SLu;
            ((S15) c56619SLu).A00.setOnTouchListener(new TXy(the2, 0));
            c56619SLu.A03();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A1W = the2;
        } catch (WindowManager.BadTokenException e) {
            this.A0T.softReport("ChatHeadWindowManager", "init failed", e);
            this.A1W = null;
        }
        if (AnonymousClass001.A1U(this.A1b.get()) && (the = this.A1W) != null) {
            the.A03(true);
        }
        this.A1D = new C58812Td6(this);
        this.A0P = new C58813Td7(this);
        if (this.A0S == null) {
            ChatHeadsFullView chatHeadsFullView3 = this.A1G;
            C0CO.A02(chatHeadsFullView3);
            BubbleView bubbleView = chatHeadsFullView3.A0M;
            this.A0S = bubbleView;
            bubbleView.A08 = this.A0P;
            Ff9 ff9 = this.A1E;
            bubbleView.A0D = ff9;
            ff9.A02 = new C33721FuV(this);
            ff9.A03 = new C56333S1c(this);
        }
        A0T(this);
        this.A05 = this.A0K.getDefaultDisplay().getRotation();
        C0CO.A04(AnonymousClass001.A1T(this.A1I));
        Context context2 = this.A0E;
        C56335S1e c56335S1e = new C56335S1e(context2);
        c56335S1e.A04 = C271818c.A00(131098);
        c56335S1e.A02 = C271918d.A00(114842);
        c56335S1e.A06 = (ExecutorService) C272118f.A01(16421);
        c56335S1e.A05 = (ExecutorService) C272118f.A01(16437);
        c56335S1e.A03 = new C271918d(context2, 98777);
        c56335S1e.A0T(C01932._name_removed__res_0x7f1e0110);
        c56335S1e.setId(R.id._name_removed__res_0x7f0b0439);
        c56335S1e.A01 = (TextView) AbstractC07540Bh.A02(c56335S1e, R.id._name_removed__res_0x7f0b01ef);
        View viewFindViewById = c56335S1e.findViewById(R.id._name_removed__res_0x7f0b0a00);
        C0CO.A02(viewFindViewById);
        c56335S1e.A00 = (ImageView) viewFindViewById;
        AbstractC93744aC.A17(context2);
        c56335S1e.A00.setImageDrawable(((GAV) AbstractC272018e.A07(c56335S1e.getContext(), 101183)).A00(EnumC34141dR.A27));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1I = c56335S1e;
        c56335S1e.A0V();
        C56335S1e c56335S1e2 = this.A1I;
        ((AbstractC56627SMd) c56335S1e2).A00.A01 = this.A0R;
        c56335S1e2.setOnClickListener(new TXt(this, 5));
        Resources resources3 = context2.getResources();
        this.A1I.setLayoutParams(new FrameLayout.LayoutParams(resources3.getDimensionPixelOffset(C01882._name_removed__res_0x7f190085), resources3.getDimensionPixelOffset(C01882._name_removed__res_0x7f190085), 51));
        ChatHeadsFullView chatHeadsFullView4 = this.A1G;
        C0CO.A02(chatHeadsFullView4);
        chatHeadsFullView4.A0K.addView(this.A1I);
        PointF pointFB36 = (this.A1g ? this.A0P : this.A1D).B36(0);
        ((AbstractC56627SMd) this.A1I).A00.A06(pointFB36.x, pointFB36.y);
        if (A0z()) {
            A0I();
        }
        try {
            C58399TDb c58399TDb = this.A1X;
            C58330TAe c58330TAe = this.A1B;
            C24750yX.A0G(c58330TAe, 0);
            Set set = c58399TDb.A05;
            boolean zIsEmpty = set.isEmpty();
            set.add(c58330TAe);
            if (zIsEmpty) {
                S3T s3t = c58399TDb.A02;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, 0, 2038, 65816, -1);
                layoutParams2.gravity = 53;
                layoutParams2.layoutInDisplayCutoutMode = 1;
                C58399TDb.A00(s3t, layoutParams2, c58399TDb);
                S3U s3u = c58399TDb.A03;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(0, -1, 2038, 65816, -1);
                layoutParams3.gravity = 53;
                layoutParams3.layoutInDisplayCutoutMode = 1;
                C58399TDb.A00(s3u, layoutParams3, c58399TDb);
            }
        } catch (WindowManager.BadTokenException e2) {
            this.A0T.softReport("ChatHeadWindowManager", "init failed", e2);
            this.A1W = null;
        }
        if (this.A1W != null) {
            A0a(this);
        }
        this.A1T.CmX(this.A1S, C24N.A04);
        Object systemService = this.A0E.getSystemService("uimode");
        C0CO.A02(systemService);
        if (((UiModeManager) systemService).getCurrentModeType() == 3) {
            A1K(4);
        } else {
            A1L(4);
        }
        if (this.A1W == null) {
            A0K();
        }
        ((C35301fk) C1C7.A04(this.A0L, 68397)).A00(this.A1R);
    }

    public void A1C() {
        BubbleView bubbleView = this.A0S;
        if (bubbleView != null) {
            bubbleView.A0M.get(bubbleView.A07);
        }
    }

    public void A1D() {
        if (this.A1c) {
            C1SJ c1sj = (C1SJ) this.A0n.get();
            FbUserSession fbUserSession = this.A0L;
            C96344fG c96344fG = (C96344fG) c1sj.A0L.get();
            if (C18N.A1X(C1CO.A08(), 36326202029792244L)) {
                ((C31331Si) c96344fG.A01.get()).A03(null, fbUserSession);
                return;
            }
            C0M4 c0m4 = c96344fG.A01;
            c0m4.get();
            boolean zA01 = C31331Si.A01(false);
            Integer num = C0RG.A0C;
            C31331Si c31331Si = (C31331Si) c0m4.get();
            C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) c31331Si.A0D.get()), zA01 ? C1OD.A03 : C1OD.A02, "app_state");
            NetworkInfo networkInfoA01 = ((DeviceConditionHelper) c31331Si.A0B.get()).A01();
            if (c62112rgA00.isSampled()) {
                c62112rgA00.A7f("state", AbstractC56312fJ.A00(num));
                c62112rgA00.A7f(C18M.A00(256), ((C1PD) c31331Si.A0C.get()).A03());
                c62112rgA00.A7f("connection", networkInfoA01 != null ? networkInfoA01.getTypeName() : StrictModeDI.empty);
                c62112rgA00.A7f(C18M.A00(220), "");
                c62112rgA00.A7f(C18M.A00(221), C31331Si.A00(c31331Si, fbUserSession));
                if (C18N.A1X(C1CO.A08(), 36316220551539535L)) {
                    double dNow = c31331Si.A04.now() / 1000.0d;
                    C31371Sm c31371Sm = c31331Si.A05;
                    synchronized (c31371Sm) {
                    }
                    double d = dNow - 0.0d;
                    if (d <= 15.0d) {
                        c62112rgA00.A5g(AbstractC93724aA.A00(1215), Double.valueOf(d));
                        synchronized (c31371Sm) {
                        }
                        c62112rgA00.A7f(AbstractC93724aA.A00(1214), null);
                        synchronized (c31371Sm) {
                        }
                        synchronized (c31371Sm) {
                        }
                    }
                }
                c62112rgA00.A7f("launch_source", "chat_heads");
                ((C4L1) c96344fG.A03.get()).A01();
                C31331Si c31331Si2 = (C31331Si) c0m4.get();
                c62112rgA00.Beo();
                c31331Si2.A00 = null;
            }
        }
    }

    public void A1E() {
        C56335S1e c56335S1e = this.A1I;
        if (c56335S1e != null) {
            c56335S1e.A07 = false;
            TextView textView = c56335S1e.A01;
            if (textView.getVisibility() == 0 && AbstractC29281Ij.A0A(textView.getText())) {
                textView.setVisibility(8);
            }
        }
    }

    public void A1F() {
        this.A0M.Cm1();
        this.A0N.Cm1();
        ChatHeadsFullView chatHeadsFullView = this.A1G;
        C0CO.A02(chatHeadsFullView);
        LifecycleRegistry lifecycleRegistry = chatHeadsFullView.A0L;
        if (lifecycleRegistry != null) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        }
    }

    public void A1G() {
        ValueAnimator valueAnimator;
        this.A1e = true;
        this.A1C.A06.A01();
        this.A0V.A02(this.A0U);
        Handler handler = this.A0H;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.A0H = null;
        this.A1T.DH1(this.A1S, C24N.A04);
        C56320S0o c56320S0o = this.A19;
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c56320S0o.A04.values());
        while (c4ggA0p.hasNext()) {
            A0h(this, (EGS) c4ggA0p.next());
        }
        List list = this.A1Y;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A0h(this, (EGS) it.next());
        }
        ChatHeadsMiniView chatHeadsMiniView = this.A1H;
        C0CO.A02(chatHeadsMiniView);
        int childCount = chatHeadsMiniView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = chatHeadsMiniView.getChildAt(i);
            if (childAt instanceof EGS) {
                ((AbstractC56627SMd) childAt).A0U();
            }
        }
        chatHeadsMiniView.removeAllViewsInLayout();
        c56320S0o.A01.A01();
        c56320S0o.A02.clear();
        c56320S0o.A04.clear();
        c56320S0o.A03.clear();
        list.clear();
        C56320S0o c56320S0o2 = this.A1A;
        c56320S0o2.A01.A01();
        c56320S0o2.A02.clear();
        c56320S0o2.A04.clear();
        c56320S0o2.A03.clear();
        C113665Uw c113665Uw = this.A12;
        ConcurrentMap concurrentMap = c113665Uw.A0A;
        boolean zIsEmpty = concurrentMap.isEmpty();
        concurrentMap.clear();
        c113665Uw.A07.clear();
        c113665Uw.A09.clear();
        c113665Uw.A08.clear();
        ((C4uf) AbstractC29061Hl.A06(C273418w.A05(c113665Uw.A02), 49198)).A05(AbstractC104354uk.A01, null);
        if (!zIsEmpty) {
            C113665Uw.A00(c113665Uw);
        }
        SAC sac = this.A0Q;
        if (sac != null) {
            ((C56628SMg) ((AbstractC57339Sle) sac).A01).A02 = null;
            sac.A02();
            this.A0Q = null;
        }
        BubbleView bubbleView = this.A0S;
        if (bubbleView != null) {
            C4GG c4ggA0p2 = AbstractC36437HSs.A0p(bubbleView.A0M.values());
            while (c4ggA0p2.hasNext()) {
                c4ggA0p2.next();
            }
            bubbleView.A0M.clear();
            BubbleView bubbleView2 = this.A0S;
            AbstractC36439HSu.A1A(bubbleView2);
            C113475Ty c113475Ty = bubbleView2.A0F;
            if (c113475Ty != null) {
                c113475Ty.A01();
                bubbleView2.A0F = null;
            }
            SettableFuture settableFuture = bubbleView2.A0G;
            if (settableFuture != null) {
                settableFuture.cancel(false);
                bubbleView2.A0G = null;
            }
            C36748Hcc c36748Hcc = bubbleView2.A09;
            C36748Hcc.A01(c36748Hcc);
            C36748Hcc.A03(c36748Hcc);
            c36748Hcc.A03.A01();
            c36748Hcc.A04.A01();
            this.A0S = null;
        }
        for (AbstractC56627SMd abstractC56627SMd : A0G()) {
            abstractC56627SMd.setOnClickListener(null);
            abstractC56627SMd.A0U();
        }
        this.A1I = null;
        this.A1J = null;
        this.A1K = null;
        ChatHeadsFullView chatHeadsFullView = this.A1G;
        if (chatHeadsFullView != null) {
            chatHeadsFullView.A07 = null;
            chatHeadsFullView.A08 = null;
            TF2 tf2 = chatHeadsFullView.A09;
            tf2.A02.A01();
            SettableFuture settableFuture2 = tf2.A03;
            if (settableFuture2 != null) {
                settableFuture2.cancel(false);
                tf2.A03 = null;
            }
            LifecycleRegistry lifecycleRegistry = chatHeadsFullView.A0L;
            if (lifecycleRegistry != null && lifecycleRegistry.state.isAtLeast(Lifecycle.State.CREATED)) {
                lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
            ChatHeadCloseTargetView chatHeadCloseTargetView = chatHeadsFullView.A04;
            if (chatHeadCloseTargetView != null) {
                chatHeadCloseTargetView.A0G.A01();
                chatHeadCloseTargetView.A0H.A01();
                chatHeadCloseTargetView.A0F.A01();
                chatHeadCloseTargetView.A0E.A01();
                SettableFuture settableFuture3 = chatHeadCloseTargetView.A03;
                if (settableFuture3 != null) {
                    settableFuture3.cancel(false);
                }
                chatHeadsFullView.A04 = null;
            }
            this.A1G = null;
        }
        C126495xU.A01.A00(null);
        ChatHeadsMiniView chatHeadsMiniView2 = this.A1H;
        if (chatHeadsMiniView2 != null) {
            int childCount2 = chatHeadsMiniView2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = chatHeadsMiniView2.getChildAt(i2);
                if (childAt2 instanceof EGS) {
                    ((AbstractC56627SMd) childAt2).A0U();
                }
            }
            chatHeadsMiniView2.removeAllViewsInLayout();
            this.A1H = null;
        }
        C57171Sht c57171Sht = this.A1V;
        if (c57171Sht != null && (valueAnimator = c57171Sht.A03) != null) {
            valueAnimator.cancel();
        }
        THE the = this.A1W;
        if (the != null) {
            the.A01.removeCallbacksAndMessages(null);
            the.A04.A05();
            the.A05.A05();
        }
        C58399TDb c58399TDb = this.A1X;
        C58330TAe c58330TAe = this.A1B;
        C24750yX.A0G(c58330TAe, 0);
        Set set = c58399TDb.A05;
        if (set.remove(c58330TAe) && set.isEmpty()) {
            try {
                c58399TDb.A01.removeView(c58399TDb.A02);
            } catch (IllegalArgumentException e) {
                C18960nH.A0Q("ScreenInsetsManager", e, "Failed to remove horizontal detector.");
            }
            try {
                c58399TDb.A01.removeView(c58399TDb.A03);
            } catch (IllegalArgumentException e2) {
                C18960nH.A0Q("ScreenInsetsManager", e2, "Failed to remove vertical detector.");
            }
        }
        C58538TMj c58538TMj = this.A15;
        SAB sab = c58538TMj.A06;
        if (sab != null) {
            sab.A02();
            c58538TMj.A06 = null;
        }
        SAB sab2 = c58538TMj.A05;
        if (sab2 != null) {
            sab2.A02();
            c58538TMj.A05 = null;
        }
        this.A0M.DGl();
        this.A0N.DGl();
        this.A18.A00 = false;
        FbUserSession fbUserSession = this.A0L;
        ((C4uf) C1C7.A04(fbUserSession, 49198)).A05(AbstractC104354uk.A00, false);
        this.A0O.Cur(AnonymousClass001.A08("chat_head_collapsed"));
        ((C35301fk) C1C7.A04(fbUserSession, 68397)).A01(this.A1R);
    }

    public void A1H() {
        InputMethodManager inputMethodManager;
        BubbleView bubbleView = this.A0S;
        if (bubbleView != null) {
            C4GG c4ggA0p = AbstractC36437HSs.A0p(bubbleView.A0M.values());
            while (c4ggA0p.hasNext()) {
                c4ggA0p.next();
            }
            Map map = bubbleView.A0M;
            map.clear();
            bubbleView.A05.removeAllViews();
            map.clear();
        }
        THE the = this.A1W;
        if (the != null) {
            C56618SLt c56618SLt = the.A04;
            if (c56618SLt.A04) {
                boolean zA09 = c56618SLt.A09();
                if (c56618SLt.A04) {
                    if ((S15.A00(c56618SLt).flags & 8) == 8 && (inputMethodManager = c56618SLt.A02) != null) {
                        AbstractC22359AkK.A1A(c56618SLt.A00, inputMethodManager);
                    }
                    c56618SLt.A01.removeViewImmediate(c56618SLt.A00);
                    c56618SLt.A04 = false;
                }
                if (!zA09) {
                    THE.A00(the);
                }
            }
            if (this.A1g) {
                A17(AbstractC165597oP.A00(588));
            }
        }
    }

    public void A1I() {
        this.A05 = this.A0K.getDefaultDisplay().getRotation();
        A0N();
        A09(this);
        A0d(this);
        ChatHeadsFullView chatHeadsFullView = this.A1G;
        C0CO.A02(chatHeadsFullView);
        CustomKeyboardLayout customKeyboardLayout = chatHeadsFullView.A0N;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) customKeyboardLayout.getLayoutParams();
        Resources resources = chatHeadsFullView.getResources();
        marginLayoutParams.rightMargin = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f070013);
        customKeyboardLayout.setLayoutParams(marginLayoutParams);
        chatHeadsFullView.A00 = resources.getDimensionPixelOffset(R.dimen._name_removed__res_0x7f07000a);
        if (resources.getConfiguration().orientation == 2) {
            chatHeadsFullView.A0A = C0RG.A00;
            ChatHeadsFullView.A02(chatHeadsFullView);
        }
        FbUserSession fbUserSessionA0I = AbstractC36439HSu.A0I(chatHeadsFullView);
        BubbleView bubbleView = chatHeadsFullView.A0M;
        boolean z = bubbleView.A0I;
        if (z) {
            SUL sul = bubbleView.A07;
            Map map = bubbleView.A0M;
            if (map.get(sul) != null) {
                map.get(bubbleView.A07);
            }
        }
        BubbleView.A01(bubbleView, true);
        Map map2 = bubbleView.A0M;
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map2);
        map2.clear();
        BubbleView.A04(fbUserSessionA0I, bubbleView);
        int i = bubbleView.A02;
        PointF pointFA00 = BubbleView.A00(bubbleView, i);
        BubbleView.A0C(bubbleView, pointFA00.x, pointFA00.y);
        bubbleView.A02 = i;
        if (z) {
            Iterator it = immutableMapCopyOf.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                Object key = entryA13.getKey();
                UB0 ub0 = (UB0) entryA13.getValue();
                AbstractC56630SMn abstractC56630SMn = (AbstractC56630SMn) ub0;
                AbstractC22355AkG.A15(abstractC56630SMn, -1);
                abstractC56630SMn.A01 = bubbleView.A0A;
                bubbleView.A05.addView(abstractC56630SMn);
                map2.put(key, ub0);
                ((UB0) entryA13.getValue()).By0();
            }
            BubbleView.A05(fbUserSessionA0I, bubbleView, true);
        }
        BubbleView.A07((UB0) map2.get(bubbleView.A07), bubbleView);
    }

    public void A1J() {
        C51432Pj c51432Pj = (C51432Pj) this.A0m.get();
        FbUserSession fbUserSession = this.A0L;
        if (c51432Pj.A01(fbUserSession)) {
            A0I();
            C5PQ c5pq = this.A1N;
            if (AbstractC56225RyY.A1V(fbUserSession) && AbstractC56224RyX.A1S()) {
                C5PQ.A01(c5pq);
                C186048pM.A02(EnumC186058pN.MONTAGE, null, 7);
            }
            A0Q(SUL.MONTAGE);
        }
    }

    public void A1K(int i) {
        this.A1j = i | this.A1j;
        A0x(false);
    }

    public void A1L(int i) {
        this.A1j = (i ^ (-1)) & this.A1j;
        A0L();
    }

    public void A1M(int i) {
        if (this.A1K != null) {
            boolean zA1X = C18N.A1X(C1CO.A05(this.A0L), 72343793478740163L);
            S1A s1a = this.A1K;
            if (!zA1X) {
                s1a.A0X(i);
                return;
            }
            int iB97 = ((MigColorScheme) this.A0e.get()).B97();
            TextView textView = s1a.A02;
            Drawable background = textView.getBackground();
            Drawable drawable = background == null ? s1a.getContext().getDrawable(C01903.orca_chat_badge) : background.mutate();
            if (drawable != null) {
                ((GradientDrawable) drawable).setColor(iB97);
                textView.setBackground(drawable);
                s1a.A00 = i;
                ((S18) s1a.A01.get()).A01(textView, s1a.A00);
            }
        }
    }

    public void A1N(int i) {
        this.A1k = i;
        A0M();
    }

    @NeverInline
    public void A1O(int i) {
        THE the = this.A1W;
        if (the != null) {
            C56618SLt c56618SLt = the.A04;
            WindowManager.LayoutParams layoutParamsA00 = S15.A00(c56618SLt);
            if (layoutParamsA00.screenOrientation != i) {
                layoutParamsA00.screenOrientation = i;
                S15.A01(c56618SLt);
            }
        }
    }

    public void A1P(Intent intent, ThreadKey threadKey, String str) {
        A1T(threadKey, NavigationTrigger.A05(str), null, null, EnumC28021Bz.A0Y, false);
        InterfaceC60181UCl interfaceC60181UClA07 = A07(this, threadKey);
        intent.putExtra(AbstractC93724aA.A00(723), this.A1d);
        C0CO.A02(interfaceC60181UClA07);
        interfaceC60181UClA07.AVP(intent);
    }

    public void A1Q(ChatHeadMessageNotification chatHeadMessageNotification) {
        BubbleView bubbleView;
        Message message = chatHeadMessageNotification.A02;
        ThreadKey threadKey = message.A0V;
        C0CO.A02(threadKey);
        C0M4 c0m4 = this.A0c;
        C875645t c875645t = (C875645t) c0m4.get();
        FbUserSession fbUserSession = this.A0L;
        c875645t.A04(AbstractC90444Ka.A01);
        if (chatHeadMessageNotification.A03) {
            int iA00 = A00(chatHeadMessageNotification, threadKey);
            C875645t c875645t2 = (C875645t) c0m4.get();
            C23962BSz c23962BSz = C44V.A02;
            C24750yX.A0G(c23962BSz, 0);
            C875645t.A01(c875645t2, c23962BSz.A00, String.valueOf(iA00));
            c875645t2.A03(AbstractC90444Ka.A03);
            this.A13.A02(fbUserSession, message, "chat_head_notification_muted");
            return;
        }
        EGS egsA04 = this.A19.A04(threadKey);
        TCW tcw = this.A1F;
        if (!tcw.A02 && AbstractC879047q.A00(tcw.A00) && tcw.A01.Ac7(C24N.A03, true)) {
            tcw.A02 = true;
            C37893Hzj c37893Hzj = new C37893Hzj(tcw.A00);
            c37893Hzj.A03(2132019979);
            c37893Hzj.A02(2132019978);
            c37893Hzj.A0C(true);
            c37893Hzj.A05(new GUR(tcw, fbUserSession, 1), 2132019977);
            c37893Hzj.A04(new TWU(tcw, 1), 2132019976);
            ((C41804Jnv) c37893Hzj).A01.A06 = new TWV(tcw, 0);
            c37893Hzj.A01();
        }
        S3O s3o = this.A1C;
        if (s3o == null || egsA04 == null || !Objects.equal(egsA04, s3o.A01())) {
            S3O s3o2 = this.A1C;
            if (egsA04 != null && !s3o2.A01.isEmpty() && s3o2.A01.contains(egsA04)) {
                Integer num = C0RG.A00;
                if (egsA04.A08 != num) {
                    egsA04.A08 = num;
                    egsA04.refreshDrawableState();
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC1072852c.A00(new Predicates.NotPredicate(new Predicates.IsEqualToPredicate(egsA04)), s3o2.A01));
                s3o2.A01 = immutableListCopyOf;
                C56319S0n c56319S0n = s3o2.A0A;
                EGS egs = (EGS) C18N.A0p(immutableListCopyOf);
                c56319S0n.A1L = egs;
                s3o2.A00 = c56319S0n.A19.A02(egs.A03);
            }
        }
        ListenableFuture listenableFutureA0E = A0E(threadKey, null, null);
        if (listenableFutureA0E != null) {
            C1E6.A0D(new C59393Tna(1, this, threadKey, chatHeadMessageNotification), listenableFutureA0E);
        }
        if (egsA04 != null) {
            egsA04.A01 = chatHeadMessageNotification.A01;
        }
        A1N(this.A1k);
        A00(chatHeadMessageNotification, threadKey);
        EGS egsA042 = this.A19.A04(threadKey);
        long j = chatHeadMessageNotification.A00;
        if (egsA042 != null && j > 0) {
            Long lValueOf = Long.valueOf(j);
            egsA042.A09 = lValueOf;
            EGS egsA043 = this.A1A.A04(threadKey);
            if (egsA043 != null) {
                egsA043.A09 = lValueOf;
            }
        }
        if (!A11(SUL.INBOX_HEAD, this) || (bubbleView = this.A0S) == null) {
            return;
        }
        bubbleView.A0M.get(bubbleView.A07);
    }

    public void A1R(C58432TFd c58432TFd) {
        this.A17 = c58432TFd;
    }

    public void A1S(ThreadKey threadKey) {
        ThreadKey threadKey2;
        EGS egsA04 = this.A19.A04(threadKey);
        if (egsA04 != null) {
            if (egsA04.A0F) {
                A0s(egsA04.A03, 0);
            } else {
                A0o(this, ImmutableList.m411of((Object) egsA04), "clean_unread");
            }
            EGS egsA042 = this.A1A.A04(threadKey);
            if (egsA042 != null) {
                if (egsA042.A0F) {
                    A0s(egsA042.A03, 0);
                } else {
                    A0o(this, ImmutableList.m411of((Object) egsA042), "clean_unread");
                }
                SAC sac = this.A0Q;
                if (sac == null || (threadKey2 = ((C56628SMg) ((AbstractC57339Sle) sac).A01).A05) == null || !threadKey2.equals(threadKey)) {
                    return;
                }
                ((C56628SMg) ((AbstractC57339Sle) sac).A01).A0U();
            }
        }
    }

    public void A1T(ThreadKey threadKey, NavigationTrigger navigationTrigger, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, EnumC28021Bz enumC28021Bz, boolean z) {
        if (navigationTrigger != null && navigationTrigger.toString().equals(AnonymousClass000.A00(225))) {
            A0n(this, threadKey, "open_from_long_press_in_app_inbox");
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        A0l(this, threadKey, navigationTrigger, enumC28021Bz, null);
        ((C30041Ly) this.A0a.get()).A01(A08(this, threadKey, navigationTrigger, messageDeepLinkInfo, threadViewMessagesInitParams, enumC28021Bz, null, boolValueOf.booleanValue()));
    }

    public void A1U(ThreadKey threadKey, EnumC28021Bz enumC28021Bz, String str) {
        A0l(this, threadKey, NavigationTrigger.A07(str) != null ? NavigationTrigger.A01(null, str, NavigationTrigger.A07(str)) : NavigationTrigger.A05(str), enumC28021Bz, null);
    }

    public void A1V(ThreadKey threadKey, String str) {
        EGS egsA04 = this.A19.A04(threadKey);
        if (egsA04 != null) {
            A0o(this, ImmutableList.m411of((Object) egsA04), str);
        }
    }

    public void A1W(String str) {
        C56320S0o c56320S0o = this.A19;
        if (c56320S0o.A04.isEmpty()) {
            return;
        }
        if (this.A1g && A0y()) {
            return;
        }
        EGS egsA03 = c56320S0o.A03(0);
        C0CO.A02(egsA03);
        ThreadKey threadKey = egsA03.A03;
        EGS egsA04 = this.A19.A04(threadKey);
        A0m(this, threadKey, EnumC28021Bz.A0Y, egsA03.A09, str, egsA04 != null ? egsA04.A01 : -1L, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1X(String str, Integer num) {
        String strAYy;
        if (this.A0C.inKeyguardRestrictedInputMode()) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString(AnonymousClass000.A00(9), str);
            String strA00 = AnonymousClass000.A00(62);
            if (num == C0RG.A00) {
                strA00 = AnonymousClass000.A00(221);
            } else if (num == C0RG.A01) {
                strA00 = "com.facebook.orca.chatheads.ACTION_VIEW_GROUPS";
            } else if (num == C0RG.A0C) {
                strA00 = "com.facebook.orca.chatheads.ACTION_VIEW_CONTACTS";
            }
            A0v(strA00, bundleA0G);
            return;
        }
        C186078pP c186078pP = (C186078pP) this.A0d.get();
        FbUserSession fbUserSession = this.A0L;
        BubbleView bubbleView = this.A0S;
        boolean z = this.A1g;
        C24750yX.A0G(fbUserSession, 0);
        String strA002 = C186078pP.A00(bubbleView, z);
        if (bubbleView != null) {
            UB0 ub0 = (UB0) bubbleView.A0M.get(SUL.INBOX_HEAD);
            if (ub0 == null || (strAYy = ub0.AYy()) == null) {
                strAYy = "thread_list";
            }
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        if (str != null) {
            mapA0w.put("trigger", str);
        }
        ((C35211fZ) C273418w.A0D(c186078pP.A00)).A06(fbUserSession, strA002, strAYy, mapA0w);
        A0i(this, null);
        C59394Tnb.A01(A0F(SUL.INBOX_HEAD, null), num, this, 5);
    }

    public void A1Y(List list) {
        this.A1Z = list;
        if (((C51432Pj) this.A0m.get()).A01(this.A0L)) {
            if (C0DB.A01(this.A1Z) && !A11(SUL.MONTAGE, this)) {
                A0c(this);
                return;
            }
            if (this.A1K == null) {
                A0I();
            }
            if (this.A1K != null) {
                this.A1K.A0X(S1B.A00(this.A1Z).size());
            }
        }
    }

    public void A1Z(boolean z) {
        THE the = this.A1W;
        if (the != null) {
            S15.A02(the.A04, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED, z);
        }
    }

    public boolean A1a() {
        return (this.A19.A04.isEmpty() ^ true) || !this.A1Y.isEmpty();
    }

    public boolean A1b() {
        return A1a() || this.A1g;
    }

    public boolean A1c() {
        return this.A1g;
    }

    public boolean A1d(ThreadKey threadKey) {
        C56320S0o c56320S0o = this.A19;
        if (c56320S0o != null) {
            return c56320S0o.A04.containsKey(threadKey.toString());
        }
        return false;
    }

    @Override // p000X.C44B
    public Map Ail() {
        BubbleView bubbleView = this.A0S;
        if (bubbleView != null) {
            return bubbleView.Ail();
        }
        return null;
    }
}
