package com.facebook.messaging.chatheads.service;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.telephony.PhoneStateListener;
import android.view.Display;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ServiceLifecycleDispatcher;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.chatheads.ipc.ChatHeadMessageNotification;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.chatheads.view.ChatHeadForegroundActivity;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewMessagesInitParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$style.C01942;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p000X.AbstractC104354uk;
import p000X.AbstractC272018e;
import p000X.AbstractC33090Fjm;
import p000X.AbstractC33401bw;
import p000X.AbstractC58222jC;
import p000X.AbstractC68673Co;
import p000X.AbstractC70923Ob;
import p000X.AbstractC90444Ka;
import p000X.AbstractC92494Uk;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C03Z;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C113635Ur;
import p000X.C113655Uv;
import p000X.C113675Ux;
import p000X.C122035or;
import p000X.C139736gO;
import p000X.C17X;
import p000X.C18960nH;
import p000X.C19p;
import p000X.C1BV;
import p000X.C1C7;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1Dq;
import p000X.C1Ee;
import p000X.C208529vZ;
import p000X.C24N;
import p000X.C272118f;
import p000X.C273618z;
import p000X.C28231Dh;
import p000X.C28301Dr;
import p000X.C2BR;
import p000X.C30619EWp;
import p000X.C30781Pp;
import p000X.C34668GdM;
import p000X.C35081GkF;
import p000X.C35211fZ;
import p000X.C36171hI;
import p000X.C37893Hzj;
import p000X.C44955LEa;
import p000X.C44B;
import p000X.C44V;
import p000X.C476427v;
import p000X.C476527w;
import p000X.C49Y;
import p000X.C4EB;
import p000X.C4GB;
import p000X.C4GG;
import p000X.C4GI;
import p000X.C4GU;
import p000X.C4J4;
import p000X.C4KB;
import p000X.C4KW;
import p000X.C4M7;
import p000X.C4uf;
import p000X.C51432Pj;
import p000X.C51S;
import p000X.C56319S0n;
import p000X.C56952gp;
import p000X.C58432TFd;
import p000X.C5VH;
import p000X.C5VI;
import p000X.C5VK;
import p000X.C5VM;
import p000X.C5Z2;
import p000X.C63012tB;
import p000X.C63I;
import p000X.C875645t;
import p000X.C97074gd;
import p000X.DialogC37024HhJ;
import p000X.ECm;
import p000X.EnumC28021Bz;
import p000X.G06;
import p000X.HT1;
import p000X.InterfaceC09450Kv;
import p000X.InterfaceC161387h2;
import p000X.InterfaceC162027i4;
import p000X.InterfaceC31981Xl;
import p000X.InterfaceC44140Krk;
import p000X.InterfaceC50403ORb;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90424Jx;
import p000X.InterfaceC93274Yn;
import p000X.L77;
import p000X.MJG;
import p000X.ORO;

/* loaded from: classes.dex */
public class ChatHeadService extends C4KB implements LifecycleOwner, InterfaceC83863v3, C44B, InterfaceC90424Jx, C1Ee, InterfaceC31981Xl, ORO, InterfaceC50403ORb, InterfaceC161387h2, InterfaceC44140Krk {
    public static final ImmutableSet A0x = ImmutableSet.A0B(C24N.A09);
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C49Y A03;
    public AbstractC68673Co A04;
    public C0M4 A05;
    public C56319S0n A06;
    public boolean A08;
    public boolean A09;
    public KeyguardManager A0A;
    public Configuration A0B;
    public PhoneStateListener A0C;
    public WindowManager A0D;
    public C4EB A0E;
    public C4EB A0F;
    public C49Y A0G;
    public C0Js A0I;
    public C63012tB A0J;
    public DialogC37024HhJ A0K;
    public AbstractC70923Ob A0L;
    public C1BV A0M;
    public C4M7 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C113655Uv A0T;
    public C34668GdM A0U;
    public C4GU A0V;
    public HT1 A0W;
    public final C273618z A0h = (C273618z) C272118f.A01(67309);
    public final C0M4 A0k = C272118f.A00(99719);
    public final C0M4 A0l = C272118f.A00(65727);
    public final FbNetworkManager A0X = (FbNetworkManager) C272118f.A01(65824);
    public final C0M4 A0n = C272118f.A00(66895);
    public final C0M4 A0Z = C272118f.A00(131363);
    public final C0M4 A0u = C272118f.A00(3);
    public final C0M4 A0s = C272118f.A00(49159);
    public C56952gp A0H = (C56952gp) C272118f.A01(131193);
    public final L77 A0w = (L77) C272118f.A01(65777);
    public final C0M4 A0q = C272118f.A00(98437);
    public final C0M4 A0i = C272118f.A00(163873);
    public final C0M4 A0m = C272118f.A00(67668);
    public final C0M4 A0v = C28231Dh.A00(this, 65901);
    public final C0M4 A0r = AbstractC272018e.A03(this, 66826);
    public final C0M4 A0b = AbstractC272018e.A02(66265);
    public final C0M4 A0d = C272118f.A00(16398);
    public final C0M4 A0Y = C272118f.A00(68083);
    public final C0M4 A0c = C272118f.A00(67814);
    public final C0M4 A0j = C272118f.A00(163869);
    public final C0M4 A0a = AbstractC272018e.A03(this, 98777);
    public final C0M4 A0p = C1CO.A01();
    public final C0M4 A0t = AbstractC272018e.A02(66696);
    public final ServiceLifecycleDispatcher A0f = new ServiceLifecycleDispatcher(this);
    public Set A07 = new HashSet();
    public final List A0e = new ArrayList();
    public final InterfaceC162027i4 A0g = new InterfaceC162027i4() { // from class: X.0Pd
        @Override // p000X.InterfaceC162027i4
        public final void CRj(boolean z) {
            this.A00.A1N(z);
        }
    };
    public final C0M4 A0o = AbstractC272018e.A02(67786);

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void A0J(Intent intent, FbUserSession fbUserSession, ChatHeadService chatHeadService, ThreadKey threadKey) {
        if (threadKey == null) {
            ((C0NH) chatHeadService.A0l.get()).DBI("ChatHeadService", "Failed to get thread key in handleActionOpenChatHead");
            return;
        }
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON");
        if (stringExtra == null) {
            stringExtra = "";
        }
        chatHeadService.A0r(stringExtra);
        if (intent.getAction() != null && intent.getAction().equals("com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD_FOR_REPLY") && intent.hasExtra("com.facebook.orca.chatheads.EXTRA_REPLY_INTENT")) {
            Intent intent2 = (Intent) intent.getParcelableExtra("com.facebook.orca.chatheads.EXTRA_REPLY_INTENT");
            if (intent2 != null) {
                chatHeadService.A0L(intent2, fbUserSession, threadKey, stringExtra);
                return;
            }
            return;
        }
        EnumC28021Bz enumC28021Bz = intent.hasExtra("extra_thread_view_source") ? (EnumC28021Bz) intent.getSerializableExtra("extra_thread_view_source") : null;
        MessageDeepLinkInfo messageDeepLinkInfo = (MessageDeepLinkInfo) intent.getParcelableExtra("extra_thread_view_message_to_show");
        ThreadViewMessagesInitParams threadViewMessagesInitParams = (ThreadViewMessagesInitParams) intent.getParcelableExtra("thread_view_messages_init_params");
        boolean booleanExtra = intent.getBooleanExtra("extra_msplit_not_consented", false);
        NavigationTrigger navigationTriggerA01 = A01(intent);
        switch (stringExtra.hashCode()) {
            case 1045523402:
                if (stringExtra.equals("M4 group-centric Omnipicker")) {
                    C139736gO c139736gO = (C139736gO) chatHeadService.A0o.get();
                    FbUserSession fbUserSession2 = chatHeadService.A02;
                    Preconditions.checkNotNull(fbUserSession2);
                    c139736gO.A0A(fbUserSession2, threadKey);
                    break;
                }
                break;
            case 1123504639:
                if (stringExtra.equals("group_create_redirect")) {
                    C139736gO c139736gO2 = (C139736gO) chatHeadService.A0o.get();
                    FbUserSession fbUserSession3 = chatHeadService.A02;
                    Preconditions.checkNotNull(fbUserSession3);
                    c139736gO2.A09(fbUserSession3, threadKey);
                    break;
                }
                break;
            case 1217851434:
                if (stringExtra.equals("context_pop_out_selected")) {
                    C139736gO c139736gO3 = (C139736gO) chatHeadService.A0o.get();
                    FbUserSession fbUserSession4 = chatHeadService.A02;
                    Preconditions.checkNotNull(fbUserSession4);
                    c139736gO3.A08(fbUserSession4, threadKey);
                    break;
                }
                break;
        }
        chatHeadService.A0i(fbUserSession, threadKey, navigationTriggerA01, messageDeepLinkInfo, threadViewMessagesInitParams, enumC28021Bz, booleanExtra);
    }

    private void A0N(Intent intent, FbUserSession fbUserSession, String str) {
        this.A09 = true;
        ((C2BR) this.A0r.get()).A00(this, fbUserSession, UserKey.A01(str)).A01(new C35081GkF(intent, fbUserSession, this, str));
    }

    /* renamed from: A0T */
    public void A1K(FbUserSession fbUserSession) {
        A0a(fbUserSession, 1);
        A0p(this);
    }

    private void A0W(FbUserSession fbUserSession) {
        A0b(fbUserSession, 2, true);
    }

    private void A0X(FbUserSession fbUserSession) {
        A0a(fbUserSession, 2);
    }

    private void A0d(FbUserSession fbUserSession, Intent intent) throws Resources.NotFoundException {
        ThreadKey threadKeyA00;
        if (this.A0U == null || (threadKeyA00 = C34668GdM.A00(intent)) == null) {
            ((C0NH) this.A0l.get()).DBI("ChatHeadService", "Failed to get thread key in handleActionOpenChatHeadForThreadSettings");
            return;
        }
        ECm eCmA00 = ThreadViewMessagesInitParams.A00();
        eCmA00.A01(Integer.valueOf(intent.getIntExtra("start_thread_settings_fragment", 0)));
        ThreadViewMessagesInitParams threadViewMessagesInitParamsA00 = eCmA00.A00();
        A0i(fbUserSession, threadKeyA00, A01(intent), (MessageDeepLinkInfo) intent.getParcelableExtra("extra_thread_view_message_to_show"), threadViewMessagesInitParamsA00, EnumC28021Bz.A0Y, intent.getBooleanExtra("extra_msplit_not_consented", false));
    }

    private void A0i(FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, MessageDeepLinkInfo messageDeepLinkInfo, ThreadViewMessagesInitParams threadViewMessagesInitParams, EnumC28021Bz enumC28021Bz, boolean z) throws Resources.NotFoundException {
        EnumC28021Bz enumC28021Bz2 = enumC28021Bz;
        A0P(fbUserSession);
        if (this.A06 != null) {
            A0a(fbUserSession, 0);
            if (enumC28021Bz == null || enumC28021Bz == EnumC28021Bz.A1r) {
                enumC28021Bz2 = EnumC28021Bz.A0Y;
            }
            this.A06.A1T(threadKey, navigationTrigger, messageDeepLinkInfo, threadViewMessagesInitParams, enumC28021Bz2, z);
        }
    }

    public static /* synthetic */ void A0l(C4J4 c4j4, ChatHeadService chatHeadService) {
        synchronized (chatHeadService) {
            if (!chatHeadService.A08) {
                chatHeadService.A07.remove(c4j4);
            }
        }
    }

    @Override // p000X.C1Ee
    public synchronized void CmF(final C4J4 c4j4) {
        Preconditions.checkNotNull(c4j4);
        if (this.A08) {
            C0M4 c0m4 = this.A05;
            if (c0m4 != null) {
                C1CI c1ci = (C1CI) c0m4.get();
                c4j4.getClass();
                c1ci.A04(new Runnable() { // from class: X.0x0
                    public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda20";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c4j4.A04();
                    }
                });
            }
        } else {
            Set setA0x = this.A07;
            if (setA0x == null) {
                setA0x = AnonymousClass001.A0x();
                this.A07 = setA0x;
            }
            setA0x.add(c4j4);
            c4j4.A05(new InterfaceC93274Yn() { // from class: X.0x1
                @Override // p000X.InterfaceC93274Yn
                public final void Bm0(C4J4 c4j42) {
                    ChatHeadService.A0l(c4j42, this.A00);
                }
            });
        }
    }

    public static NavigationTrigger A01(Intent intent) {
        String strA07;
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON");
        NavigationTrigger navigationTriggerA05 = (stringExtra == null || (strA07 = NavigationTrigger.A07(stringExtra)) == null) ? NavigationTrigger.A05(stringExtra) : NavigationTrigger.A01(null, stringExtra, strA07);
        if (navigationTriggerA05 != null) {
            return NavigationTrigger.A02(AbstractC92494Uk.A00(intent.getExtras(), navigationTriggerA05), navigationTriggerA05.A08(), navigationTriggerA05.A0D(), navigationTriggerA05.A0B(), navigationTriggerA05.A09(), navigationTriggerA05.A0E(), navigationTriggerA05.A0F());
        }
        return null;
    }

    /* renamed from: A03 */
    public void A1B() {
        Bundle bundle = new Bundle();
        bundle.putString("log_out_reason", "session_expired");
        C0M4 c0m4 = this.A0Q;
        if (c0m4 != null) {
            ((C30781Pp) c0m4.get()).A02(this, bundle);
        }
        A0m(this);
        stopSelf(this.A01);
    }

    private void A04() {
        C0M4 c0m4 = this.A05;
        if (c0m4 != null) {
            ((C1CI) c0m4.get()).A04(new Runnable() { // from class: X.0Ph
                public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda18";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A19();
                }
            });
        }
    }

    private void A05() {
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A1E();
        }
    }

    private void A06() {
        if ((Build.VERSION.SDK_INT <= 30 || this.A0w.A0B()) && this.A0O != null) {
            C113655Uv c113655Uv = this.A0T;
            if (c113655Uv != null) {
                FbUserSession fbUserSession = this.A02;
                Preconditions.checkNotNull(fbUserSession);
                if (c113655Uv.A02(fbUserSession)) {
                    return;
                }
            }
            C113675Ux c113675Ux = (C113675Ux) this.A0O.get();
            FbUserSession fbUserSession2 = this.A02;
            Preconditions.checkNotNull(fbUserSession2);
            c113675Ux.A02(fbUserSession2, 0);
            C0M4 c0m4 = this.A05;
            if (c0m4 != null) {
                ((C1CI) c0m4.get()).A04(new Runnable() { // from class: X.0Pi
                    public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda16";

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.A00.A1A();
                    }
                });
            }
        }
    }

    private void A07() {
        C0M4 c0m4 = this.A05;
        if (c0m4 != null) {
            ((C1CI) c0m4.get()).A04(new Runnable() { // from class: X.0wz
                public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda19";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A15();
                }
            });
        }
    }

    private void A08() {
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n == null || !c56319S0n.A1c()) {
            return;
        }
        A0o(this);
    }

    private void A09(Intent intent) {
        ThreadKey threadKeyA00;
        if (this.A0U == null || (threadKeyA00 = C34668GdM.A00(intent)) == null) {
            ((C0NH) this.A0l.get()).DBI("ChatHeadService", "Failed to get thread key in handleActionClearUnreadThread");
        } else {
            A0q(threadKeyA00, intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON"));
        }
    }

    private void A0A(Intent intent) {
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON");
        if (stringExtra == null) {
            stringExtra = "from_intent_unknown";
        }
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n == null || !c56319S0n.A1a()) {
            return;
        }
        this.A06.A1W(stringExtra);
    }

    private void A0B(Intent intent) {
        ThreadKey threadKeyA00;
        if (this.A0U == null || (threadKeyA00 = C34668GdM.A00(intent)) == null) {
            ((C0NH) this.A0l.get()).DBI("ChatHeadService", "Failed to get thread key in handleActionRemoveChatHead");
            return;
        }
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON");
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A1V(threadKeyA00, stringExtra);
        }
    }

    private void A0C(Intent intent) {
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n == null || !c56319S0n.A1c()) {
            return;
        }
        if (!intent.getBooleanExtra("com.facebook.orca.chatheads.EXTRA_BLOCKING_IN_FOREGROUND", false)) {
            AbstractC33090Fjm.A00(this, intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_BLOCKING_URL"));
        }
        A0m(this);
        A0p(this);
    }

    /* renamed from: A0D */
    public void A1D(Intent intent) {
        if (this.A02 != null) {
            this.A0a.get();
            if (C113635Ur.A01(this.A02) && intent.hasExtra("EXTRA_BADGE_COUNT") && this.A06 != null) {
                this.A06.A1M(intent.getIntExtra("EXTRA_BADGE_COUNT", 0));
            }
        }
    }

    /* renamed from: A0E */
    public void A1C(Intent intent) {
        if (!intent.hasExtra("EXTRA_BADGE_COUNT") || this.A06 == null) {
            return;
        }
        this.A06.A1N(intent.getIntExtra("EXTRA_BADGE_COUNT", 0));
    }

    private void A0F(Intent intent) {
        if (this.A06 == null || !intent.hasExtra("com.facebook.orca.chatheads.EXTRA_SCREENSHOT_BLOCKED")) {
            return;
        }
        this.A06.A1Z(intent.getBooleanExtra("com.facebook.orca.chatheads.EXTRA_SCREENSHOT_BLOCKED", false));
    }

    private void A0G(Intent intent) {
        C0Js c0Js;
        if (intent.hasExtra("extra_monotonic_start_timestamp_ms")) {
            long longExtra = intent.getLongExtra("extra_monotonic_start_timestamp_ms", -1L);
            if (longExtra < 0 || (c0Js = this.A0I) == null) {
                return;
            }
            long jNow = c0Js.now();
            C35211fZ c35211fZ = (C35211fZ) AbstractC272018e.A05(67794);
            FbUserSession fbUserSession = this.A02;
            Preconditions.checkNotNull(fbUserSession);
            c35211fZ.A05(fbUserSession, intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_FBID"), longExtra - jNow);
        }
    }

    /* renamed from: A0H */
    public void A1F(Intent intent) {
        if (AbstractC58222jC.A01(intent.getIntExtra("event", -1)) == C0RG.A0C) {
            A08();
        }
    }

    public static void A0I(Intent intent, FbUserSession fbUserSession, ChatHeadService chatHeadService, int i) throws Resources.NotFoundException {
        Integer num;
        chatHeadService.A01 = Math.max(chatHeadService.A01, i);
        if (intent == null || intent.getAction() == null) {
            return;
        }
        String action = intent.getAction();
        ((C5VK) chatHeadService.A0k.get()).A01(action, intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON"));
        ((C875645t) chatHeadService.A0i.get()).A02(C44V.A01, action);
        if (action.equals("com.facebook.orca.chatheads.ACTION_NEW_MESSAGE_NOTIFICATION")) {
            chatHeadService.A0f(fbUserSession, intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_OPEN_TOP_CHAT_HEAD")) {
            chatHeadService.A0A(intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD") || action.equals("com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD_FOR_REPLY")) {
            chatHeadService.A0c(fbUserSession, intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD_FOR_THREAD_SETTINGS")) {
            chatHeadService.A0d(fbUserSession, intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_REMOVE_CHAT_HEAD")) {
            chatHeadService.A0B(intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_CLEAR_UNREAD_THREAD")) {
            chatHeadService.A09(intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_CLEAR_ALL_UNSEEN_THREADS")) {
            chatHeadService.A02();
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_SHOW_CHATHEADS")) {
            chatHeadService.A0X(fbUserSession);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_HIDE_CHATHEADS")) {
            chatHeadService.A0W(fbUserSession);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_COLLAPSE_CHATHEADS")) {
            C56319S0n c56319S0n = chatHeadService.A06;
            if (c56319S0n != null) {
                c56319S0n.A17("REASON_MANUAL_CALL");
                return;
            }
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_CLOSE_CHAT_HEADS_FOR_BLOCKING")) {
            chatHeadService.A0C(intent);
            return;
        }
        if (action.equals("com.facebook.orca.chatheads.ACTION_OPEN_DIVE_HEAD") || action.equals("com.facebook.orca.chatheads.ACTION_VIEW_RECENT_THREADS")) {
            num = C0RG.A00;
        } else {
            if (action.equals("com.facebook.orca.chatheads.ACTION_OPEN_MONTAGE_CHATHEAD")) {
                chatHeadService.A0R(fbUserSession);
                return;
            }
            if (action.equals("com.facebook.orca.chatheads.ACTION_VIEW_GROUPS")) {
                num = C0RG.A01;
            } else {
                if (!action.equals("com.facebook.orca.chatheads.ACTION_VIEW_CONTACTS")) {
                    if (action.equals("com.facebook.orca.chatheads.ACTION_HIDE_INBOX_ATTENTION_BADGE")) {
                        chatHeadService.A05();
                        return;
                    }
                    if (action.equals("com.facebook.orca.chatheads.ACTION_POPUP_CHAT_HEAD")) {
                        chatHeadService.A0e(fbUserSession, intent);
                        return;
                    }
                    if (action.equals("com.facebook.orca.chatheads.ACTION_SET_SCREENSHOT_PERMISSION")) {
                        chatHeadService.A0F(intent);
                        return;
                    } else if (action.equals("com.facebook.orca.chatheads.FGS_WHILE_IN_USE_PERMISSIONS")) {
                        chatHeadService.A0s(true);
                        return;
                    } else {
                        if (action.equals("com.facebook.orca.chatheads.FGS_WITHOUT_WHILE_IN_USE_PERMISSIONS")) {
                            chatHeadService.A0s(false);
                            return;
                        }
                        return;
                    }
                }
                num = C0RG.A0C;
            }
        }
        chatHeadService.A0M(intent, fbUserSession, num);
    }

    public static void A0K(Intent intent, FbUserSession fbUserSession, ChatHeadService chatHeadService, String str) {
        A0J(intent, fbUserSession, chatHeadService, ((C51S) chatHeadService.A0v.get()).A04(new UserFbidIdentifier(str)));
    }

    private void A0O(FbUserSession fbUserSession) {
        if (this.A04 == null) {
            C30619EWp c30619EWp = new C30619EWp(fbUserSession, this);
            this.A04 = c30619EWp;
            this.A0h.A03(c30619EWp);
        }
    }

    private void A0P(FbUserSession fbUserSession) throws Resources.NotFoundException {
        if (this.A06 == null) {
            A0V(fbUserSession);
        }
    }

    private void A0Q(FbUserSession fbUserSession) {
        if (((C51432Pj) this.A0q.get()).A01(fbUserSession)) {
            A15();
        }
    }

    private void A0S(FbUserSession fbUserSession) {
        ((C5VK) this.A0k.get()).A01("com.facebook.orca.chatheads.ACTION_HIDE_CHATHEADS", "screen-locked");
        A0b(fbUserSession, 1, false);
    }

    private void A0U(FbUserSession fbUserSession) {
        Preconditions.checkState(this.A0J == null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        C63012tB c63012tB = new C63012tB(new C17X(fbUserSession, this, 2), new C17X(fbUserSession, this, 3), "android.intent.action.CLOSE_SYSTEM_DIALOGS", "android.intent.action.USER_PRESENT");
        this.A0J = c63012tB;
        C03Z.A02(c63012tB, this, intentFilter, true);
        ((C97074gd) this.A0s.get()).A01(this.A0g);
    }

    private void A0V(FbUserSession fbUserSession) throws Resources.NotFoundException {
        C56319S0n c56319S0n;
        Preconditions.checkState(AnonymousClass001.A1T(this.A06));
        C4M7 c4m7 = this.A0N;
        if (c4m7 != null) {
            this.A06 = c4m7.A00(A00(), fbUserSession);
            ((C5VM) this.A0Z.get()).A00(fbUserSession, "COLLAPSED");
            C56319S0n c56319S0n2 = this.A06;
            if (c56319S0n2 != null) {
                c56319S0n2.A1R(new C58432TFd(fbUserSession, this));
                c56319S0n2.A1B();
                C113655Uv c113655Uv = this.A0T;
                if (c113655Uv != null) {
                    c113655Uv.A01(fbUserSession);
                }
                C56319S0n c56319S0n3 = this.A06;
                if (c56319S0n3 != null) {
                    c56319S0n3.A1F();
                    KeyguardManager keyguardManager = this.A0A;
                    if (keyguardManager != null && keyguardManager.inKeyguardRestrictedInputMode()) {
                        A0S(fbUserSession);
                    }
                    if (this.A00 != 0 && (c56319S0n = this.A06) != null) {
                        c56319S0n.A1K(1);
                    }
                    A0Q(fbUserSession);
                }
            }
        }
    }

    private void A0a(FbUserSession fbUserSession, int i) {
        int i2 = (i ^ (-1)) & this.A00;
        this.A00 = i2;
        if (i2 == 0) {
            C56319S0n c56319S0n = this.A06;
            if (c56319S0n == null) {
                ((C4uf) C1C7.A04(fbUserSession, 49198)).A05(AbstractC104354uk.A00, false);
            } else {
                c56319S0n.A1L(1);
                this.A0t.get();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0b(FbUserSession fbUserSession, int i, boolean z) {
        if (this.A00 == 0) {
            C56319S0n c56319S0n = this.A06;
            if (c56319S0n == null) {
                ((C4uf) C1C7.A04(fbUserSession, 49198)).A05(AbstractC104354uk.A00, true);
            } else if (z) {
                c56319S0n.A19();
            } else {
                c56319S0n.A1K(1);
            }
        }
        C56319S0n c56319S0n2 = this.A06;
        if (c56319S0n2 == null || !c56319S0n2.A1a()) {
            this.A0a.get();
            if (!C113635Ur.A00(fbUserSession)) {
                this.A00 = i | this.A00;
            }
        }
        if (A0t()) {
            A0m(this);
            stopSelf(this.A01);
        }
    }

    private void A0c(FbUserSession fbUserSession, Intent intent) {
        KeyguardManager keyguardManager;
        if (intent.getBooleanExtra("com.facebook.orca.chatheads.EXTRA_FOR_AFTER_UNLOCK_KEYGUARD", false) && (keyguardManager = this.A0A) != null && keyguardManager.inKeyguardRestrictedInputMode()) {
            C18960nH.A0F("ChatHeadService", "Received ACTION_OPEN_CHAT_HEAD and expected keyguard to be unlocked but it wasn't. Dropping intent.");
            return;
        }
        A0G(intent);
        if (!intent.hasExtra("com.facebook.orca.chatheads.EXTRA_FBID")) {
            A0J(intent, fbUserSession, this, this.A0U == null ? null : C34668GdM.A00(intent));
            return;
        }
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_FBID");
        if (stringExtra == null) {
            ((C0NH) this.A0l.get()).DBI("ChatHeadService", "Fbid is null in handleActionOpenChatHead");
        } else if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0p.get())).AcD(C1DO.A00().A02(), 36316448160164975L)) {
            A0K(intent, fbUserSession, this, stringExtra);
        } else {
            A0N(intent, fbUserSession, stringExtra);
        }
    }

    private void A0e(FbUserSession fbUserSession, Intent intent) throws Resources.NotFoundException {
        ThreadKey threadKeyA00;
        KeyguardManager keyguardManager;
        if (intent.getBooleanExtra("com.facebook.orca.chatheads.EXTRA_FOR_AFTER_UNLOCK_KEYGUARD", false) && (keyguardManager = this.A0A) != null && keyguardManager.inKeyguardRestrictedInputMode()) {
            C18960nH.A0F("ChatHeadService", "Received ACTION_POPUP_CHAT_HEAD and expected keyguard to be unlocked but it wasn't. Dropping intent.");
            return;
        }
        if (this.A0U == null || (threadKeyA00 = C34668GdM.A00(intent)) == null) {
            ((C0NH) this.A0l.get()).DBI("ChatHeadService", "Failed to get thread key in handleActionPopupChatHead");
            return;
        }
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON");
        Preconditions.checkNotNull(stringExtra);
        A0r(stringExtra);
        A0j(fbUserSession, threadKeyA00, stringExtra);
    }

    private void A0f(FbUserSession fbUserSession, Intent intent) throws Resources.NotFoundException {
        if (intent.hasExtra("com.facebook.orca.chatheads.EXTRA_MESSAGE_NOTIFICATION")) {
            Parcelable parcelableExtra = intent.getParcelableExtra("com.facebook.orca.chatheads.EXTRA_MESSAGE_NOTIFICATION");
            Preconditions.checkNotNull(parcelableExtra);
            A0g(fbUserSession, (ChatHeadMessageNotification) parcelableExtra);
        }
    }

    public static void A0h(FbUserSession fbUserSession, final ChatHeadService chatHeadService) {
        C28301Dr c28301DrA02;
        chatHeadService.A0V = new C4GU() { // from class: X.0Pe
            @Override // p000X.C4GU
            public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
                this.A00.A16();
            }
        };
        chatHeadService.A0L = new C5VH(chatHeadService);
        C0M4 c0m4 = chatHeadService.A0P;
        if (c0m4 != null) {
            ((FbSharedPreferences) c0m4.get()).CmY(chatHeadService.A0V, A0x);
        }
        C1BV c1bv = chatHeadService.A0M;
        if (c1bv != null) {
            c1bv.A00(chatHeadService.A0L, 25);
        }
        C49Y c49y = chatHeadService.A03;
        if (c49y != null) {
            C1Dq c1DqBn0 = c49y.Bn0();
            final int i = 3;
            c1DqBn0.A05(new InterfaceC09450Kv(chatHeadService, i) { // from class: X.17W

                /* renamed from: $t */
                public final int f36$t;
                public final Object A00;

                {
                    this.f36$t = i;
                    this.A00 = chatHeadService;
                }

                @Override // p000X.InterfaceC09450Kv
                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                    int i2 = this.f36$t;
                    ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                    switch (i2) {
                        case 0:
                            chatHeadService2.A1E(intent);
                            break;
                        case 1:
                            chatHeadService2.A1F(intent);
                            break;
                        case 2:
                            chatHeadService2.A15();
                            break;
                        case 3:
                            chatHeadService2.A17();
                            break;
                        case 4:
                            chatHeadService2.A1C(intent);
                            break;
                        default:
                            chatHeadService2.A1D(intent);
                            break;
                    }
                }
            }, "com.facebook.orca.login.AuthStateMachineMonitor.LOGOUT_COMPLETE");
            final int i2 = 4;
            c1DqBn0.A05(new InterfaceC09450Kv(chatHeadService, i2) { // from class: X.17W

                /* renamed from: $t */
                public final int f36$t;
                public final Object A00;

                {
                    this.f36$t = i2;
                    this.A00 = chatHeadService;
                }

                @Override // p000X.InterfaceC09450Kv
                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                    int i22 = this.f36$t;
                    ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                    switch (i22) {
                        case 0:
                            chatHeadService2.A1E(intent);
                            break;
                        case 1:
                            chatHeadService2.A1F(intent);
                            break;
                        case 2:
                            chatHeadService2.A15();
                            break;
                        case 3:
                            chatHeadService2.A17();
                            break;
                        case 4:
                            chatHeadService2.A1C(intent);
                            break;
                        default:
                            chatHeadService2.A1D(intent);
                            break;
                    }
                }
            }, "com.facebook.orca.ACTION_INBOX_BADGE_COUNT_UPDATED");
            final int i3 = 5;
            c1DqBn0.A05(new InterfaceC09450Kv(chatHeadService, i3) { // from class: X.17W

                /* renamed from: $t */
                public final int f36$t;
                public final Object A00;

                {
                    this.f36$t = i3;
                    this.A00 = chatHeadService;
                }

                @Override // p000X.InterfaceC09450Kv
                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                    int i22 = this.f36$t;
                    ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                    switch (i22) {
                        case 0:
                            chatHeadService2.A1E(intent);
                            break;
                        case 1:
                            chatHeadService2.A1F(intent);
                            break;
                        case 2:
                            chatHeadService2.A15();
                            break;
                        case 3:
                            chatHeadService2.A17();
                            break;
                        case 4:
                            chatHeadService2.A1C(intent);
                            break;
                        default:
                            chatHeadService2.A1D(intent);
                            break;
                    }
                }
            }, "com.facebook.orca.ACTION_UNSEEN_FB_NOTIFS_UPDATED");
            final int i4 = 0;
            c1DqBn0.A05(new InterfaceC09450Kv(chatHeadService, i4) { // from class: X.17W

                /* renamed from: $t */
                public final int f36$t;
                public final Object A00;

                {
                    this.f36$t = i4;
                    this.A00 = chatHeadService;
                }

                @Override // p000X.InterfaceC09450Kv
                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                    int i22 = this.f36$t;
                    ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                    switch (i22) {
                        case 0:
                            chatHeadService2.A1E(intent);
                            break;
                        case 1:
                            chatHeadService2.A1F(intent);
                            break;
                        case 2:
                            chatHeadService2.A15();
                            break;
                        case 3:
                            chatHeadService2.A17();
                            break;
                        case 4:
                            chatHeadService2.A1C(intent);
                            break;
                        default:
                            chatHeadService2.A1D(intent);
                            break;
                    }
                }
            }, "com.facebook.orca.ACTION_MULTIPLE_THREADS_READ_FOR_UI");
            final int i5 = 1;
            c1DqBn0.A05(new InterfaceC09450Kv(chatHeadService, i5) { // from class: X.17W

                /* renamed from: $t */
                public final int f36$t;
                public final Object A00;

                {
                    this.f36$t = i5;
                    this.A00 = chatHeadService;
                }

                @Override // p000X.InterfaceC09450Kv
                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                    int i22 = this.f36$t;
                    ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                    switch (i22) {
                        case 0:
                            chatHeadService2.A1E(intent);
                            break;
                        case 1:
                            chatHeadService2.A1F(intent);
                            break;
                        case 2:
                            chatHeadService2.A15();
                            break;
                        case 3:
                            chatHeadService2.A17();
                            break;
                        case 4:
                            chatHeadService2.A1C(intent);
                            break;
                        default:
                            chatHeadService2.A1D(intent);
                            break;
                    }
                }
            }, "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
            final int i6 = 2;
            c1DqBn0.A05(new InterfaceC09450Kv(chatHeadService, i6) { // from class: X.17W

                /* renamed from: $t */
                public final int f36$t;
                public final Object A00;

                {
                    this.f36$t = i6;
                    this.A00 = chatHeadService;
                }

                @Override // p000X.InterfaceC09450Kv
                public final void CO9(Context context, Intent intent, C0NL c0nl) {
                    int i22 = this.f36$t;
                    ChatHeadService chatHeadService2 = (ChatHeadService) this.A00;
                    switch (i22) {
                        case 0:
                            chatHeadService2.A1E(intent);
                            break;
                        case 1:
                            chatHeadService2.A1F(intent);
                            break;
                        case 2:
                            chatHeadService2.A15();
                            break;
                        case 3:
                            chatHeadService2.A17();
                            break;
                        case 4:
                            chatHeadService2.A1C(intent);
                            break;
                        default:
                            chatHeadService2.A1D(intent);
                            break;
                    }
                }
            }, "com.facebook.orca.ACTION_MONTAGE_THREAD_LIST_UPDATED_FOR_UI");
            C28301Dr c28301DrA022 = c1DqBn0.A02();
            chatHeadService.A0F = c28301DrA022;
            c28301DrA022.Cm1();
            C49Y c49y2 = chatHeadService.A0G;
            if (c49y2 == null) {
                c28301DrA02 = null;
            } else {
                C1Dq c1DqBn02 = c49y2.Bn0();
                c1DqBn02.A05(new C17X(fbUserSession, chatHeadService, 0), "ACTION_MQTT_NO_AUTH");
                c1DqBn02.A05(new C17X(fbUserSession, chatHeadService, 1), BlueServiceOperationFactory.BLUESERVICE_NO_AUTH);
                c28301DrA02 = c1DqBn02.A02();
            }
            chatHeadService.A0E = c28301DrA02;
            if (c28301DrA02 != null) {
                c28301DrA02.Cm1();
            }
        }
        chatHeadService.A0U(fbUserSession);
        if (C5VI.A01(chatHeadService)) {
            return;
        }
        PhoneStateListener phoneStateListener = new PhoneStateListener() { // from class: X.5VJ
            @Override // android.telephony.PhoneStateListener
            public void onCallStateChanged(int i7, String str) {
                C56319S0n c56319S0n;
                if (i7 == 1) {
                    ChatHeadService chatHeadService2 = this.A00;
                    if (ChatHeadService.A0v(chatHeadService2) && (c56319S0n = chatHeadService2.A06) != null && c56319S0n.A1g) {
                        c56319S0n.A17("call_in");
                    }
                }
            }
        };
        chatHeadService.A0C = phoneStateListener;
        C56952gp c56952gp = chatHeadService.A0H;
        if (c56952gp != null) {
            c56952gp.A09(phoneStateListener, 32);
        }
    }

    private void A0k(FbUserSession fbUserSession, String str) {
        boolean zEqual = Objects.equal(str, "lock");
        if (A0v(this)) {
            C56319S0n c56319S0n = this.A06;
            if (c56319S0n != null) {
                c56319S0n.A17("close_sys_dialogs");
            }
            if (zEqual) {
                A0S(fbUserSession);
            }
        }
    }

    public static void A0m(ChatHeadService chatHeadService) {
        if (chatHeadService.A06 != null) {
            C113655Uv c113655Uv = chatHeadService.A0T;
            if (c113655Uv != null) {
                c113655Uv.A00();
            }
            chatHeadService.A06.A1G();
            chatHeadService.A06 = null;
        }
    }

    public static void A0n(final ChatHeadService chatHeadService) {
        C56319S0n c56319S0n;
        C0M4 c0m4 = chatHeadService.A05;
        if (c0m4 != null) {
            ((C1CI) c0m4.get()).A01();
        }
        if (AnonymousClass001.A1U(AbstractC272018e.A07(chatHeadService, 98399))) {
            return;
        }
        C0M4 c0m42 = chatHeadService.A0O;
        if (c0m42 != null) {
            ((C113675Ux) c0m42.get()).A01();
        }
        if (A0v(chatHeadService) && (c56319S0n = chatHeadService.A06) != null && c56319S0n.A1c()) {
            c56319S0n.A17("hide_request").addListener(new Runnable() { // from class: X.0x4
                public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda5";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A00.A18();
                }
            }, MoreExecutors.directExecutor());
        } else {
            A0m(chatHeadService);
            A0p(chatHeadService);
        }
    }

    public static void A0o(ChatHeadService chatHeadService) {
        Intent intent = new Intent(chatHeadService, (Class<?>) ChatHeadForegroundActivity.class);
        intent.setFlags(872480768);
        ((C06I) chatHeadService.A0u.get()).A06().A0B(chatHeadService.getApplicationContext(), intent);
    }

    public static void A0p(ChatHeadService chatHeadService) {
        if (!chatHeadService.A0e.isEmpty() || A0v(chatHeadService) || chatHeadService.A00 != 0 || chatHeadService.A09) {
            return;
        }
        C5VM c5vm = (C5VM) chatHeadService.A0Z.get();
        FbUserSession fbUserSession = chatHeadService.A02;
        Preconditions.checkNotNull(fbUserSession);
        c5vm.A00(fbUserSession, "NOT_SHOWN");
        C0M4 c0m4 = chatHeadService.A0O;
        if (c0m4 != null) {
            ((C113675Ux) c0m4.get()).A01();
        }
        chatHeadService.stopSelf(chatHeadService.A01);
    }

    private void A0q(ThreadKey threadKey, String str) {
        C56319S0n c56319S0n;
        C56319S0n c56319S0n2 = this.A06;
        if (c56319S0n2 != null && str != null && "read_on_web".equals(str)) {
            c56319S0n2.A1V(threadKey, str);
        } else {
            if (!A0v(this) || (c56319S0n = this.A06) == null) {
                return;
            }
            c56319S0n.A1S(threadKey);
        }
    }

    private void A0r(String str) {
        C35211fZ c35211fZ;
        FbUserSession fbUserSession;
        String str2;
        if (str.contains("is_from_fb4a")) {
            C35211fZ c35211fZ2 = (C35211fZ) AbstractC272018e.A05(67794);
            FbUserSession fbUserSession2 = this.A02;
            Preconditions.checkNotNull(fbUserSession2);
            c35211fZ2.A04(fbUserSession2, str);
            return;
        }
        if (str.contains("diode")) {
            C35211fZ c35211fZ3 = (C35211fZ) AbstractC272018e.A05(67794);
            FbUserSession fbUserSession3 = this.A02;
            Preconditions.checkNotNull(fbUserSession3);
            c35211fZ3.A04(fbUserSession3, "diode");
            return;
        }
        if (str.contains("shortcut")) {
            c35211fZ = (C35211fZ) AbstractC272018e.A05(67794);
            fbUserSession = this.A02;
            Preconditions.checkNotNull(fbUserSession);
            str2 = "tap_shortcut";
        } else {
            if (!str.contains("notification")) {
                return;
            }
            c35211fZ = (C35211fZ) AbstractC272018e.A05(67794);
            fbUserSession = this.A02;
            Preconditions.checkNotNull(fbUserSession);
            str2 = "tap_system_tray_notification";
        }
        c35211fZ.A04(fbUserSession, str2);
    }

    private void A0s(boolean z) {
        C0M4 c0m4 = this.A0O;
        if (c0m4 != null) {
            ((C113675Ux) c0m4.get()).A03(z);
        }
    }

    private boolean A0u() {
        DialogC37024HhJ dialogC37024HhJ = this.A0K;
        return dialogC37024HhJ != null && dialogC37024HhJ.isShowing();
    }

    public static boolean A0v(ChatHeadService chatHeadService) {
        C56319S0n c56319S0n = chatHeadService.A06;
        return c56319S0n != null && c56319S0n.A1b();
    }

    @Override // p000X.AbstractServiceC09550Lh
    public IBinder A10(Intent intent) {
        if (!((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0p.get())).Ac4(36323887043269454L)) {
            return null;
        }
        this.A0f.onServicePreSuperOnBind();
        return null;
    }

    /* renamed from: A14 */
    public void A15() {
        if (this.A0R == null || this.A0S == null || this.A02 == null || !((C51432Pj) this.A0q.get()).A01(this.A02)) {
            return;
        }
        C4KW c4kw = (C4KW) this.A0R.get();
        C4GB c4gb = new C4GB() { // from class: X.0wy
            @Override // p000X.C4GB
            public final void CBu(C36171hI c36171hI) {
                this.A00.A1M(c36171hI);
            }
        };
        Executor executor = (Executor) this.A0S.get();
        FbUserSession fbUserSession = this.A02;
        Preconditions.checkNotNull(fbUserSession);
        c4kw.BeG(fbUserSession, c4gb, executor);
    }

    public /* synthetic */ void A1A() {
        C113655Uv c113655Uv = this.A0T;
        if (c113655Uv != null) {
            FbUserSession fbUserSession = this.A02;
            Preconditions.checkNotNull(fbUserSession);
            c113655Uv.A01(fbUserSession);
        }
    }

    public /* synthetic */ void A1E(Intent intent) {
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
        if (parcelableArrayListExtra == null) {
            C18960nH.A0E("ChatHeadService", "No thread keys in intent");
            return;
        }
        Iterator it = parcelableArrayListExtra.iterator();
        while (it.hasNext()) {
            A0q((ThreadKey) it.next(), null);
        }
    }

    public /* synthetic */ void A1H(final Intent intent, final Bundle bundle) {
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A17("starting_activity").addListener(new Runnable() { // from class: X.0x2
                public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda3";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A1G(intent, bundle);
                }
            }, MoreExecutors.directExecutor());
        }
    }

    public /* synthetic */ void A1L(FbUserSession fbUserSession, Intent intent) {
        A0k(fbUserSession, intent.getStringExtra("reason"));
    }

    public /* synthetic */ void A1N(boolean z) {
        if (z) {
            return;
        }
        A04();
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        c476527w.A00(45);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "chat_heads";
    }

    @Override // p000X.C44B
    public Map Ail() {
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            return c56319S0n.Ail();
        }
        return null;
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        HT1 ht1 = this.A0W;
        if (ht1 != null) {
            ht1.A03();
        }
        super.attachBaseContext(context);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.A0f.getLifecycle();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        C56319S0n c56319S0n;
        HT1 ht1 = this.A0W;
        if (ht1 != null) {
            ht1.A03();
        }
        if ((configuration.diff(this.A0B) & 128) != 0 && (c56319S0n = this.A06) != null) {
            c56319S0n.A1I();
        }
        this.A0B = new Configuration(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001c  */
    @Override // android.app.Service, android.content.ComponentCallbacks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTrimMemory(int i) {
        int i2;
        if (this.A06 != null) {
            WindowManager windowManager = this.A0D;
            Display defaultDisplay = windowManager == null ? null : windowManager.getDefaultDisplay();
            boolean z = true;
            if (defaultDisplay != null) {
                i2 = ((C208529vZ) this.A0n.get()).A00(defaultDisplay) ? 80 : 60;
            }
            if (i >= i2) {
                this.A06.A1H();
            } else {
                z = false;
            }
            ((C5VK) this.A0k.get()).A00(i, z);
        }
    }

    private Context A00() {
        return new C5Z2(new C5Z2(this, C01942._name_removed__res_0x7f1f04e9), AbstractC33401bw.A00());
    }

    private void A02() {
        C56319S0n c56319S0n;
        if (!A0v(this) || (c56319S0n = this.A06) == null) {
            return;
        }
        c56319S0n.A1A();
    }

    private void A0L(Intent intent, FbUserSession fbUserSession, ThreadKey threadKey, String str) throws Resources.NotFoundException {
        A0P(fbUserSession);
        A0a(fbUserSession, 0);
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A1P(intent, threadKey, str);
        }
    }

    private void A0M(Intent intent, FbUserSession fbUserSession, Integer num) throws Resources.NotFoundException {
        if (A0t()) {
            return;
        }
        A0P(fbUserSession);
        A0X(fbUserSession);
        String stringExtra = intent.getStringExtra("com.facebook.orca.chatheads.EXTRA_REASON");
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A1X(stringExtra, num);
        }
    }

    private void A0R(FbUserSession fbUserSession) throws Resources.NotFoundException {
        if (A0t()) {
            return;
        }
        A0P(fbUserSession);
        A0X(fbUserSession);
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A1J();
        }
    }

    /* renamed from: A0Y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void A1J(FbUserSession fbUserSession) {
        if (A0u()) {
            return;
        }
        A0Z(fbUserSession);
        try {
            C37893Hzj c37893Hzj = new C37893Hzj(this);
            c37893Hzj.A03(2132018817);
            c37893Hzj.A02(2132018815);
            c37893Hzj.A05(new DialogInterface.OnClickListener() { // from class: X.0wx
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.A00.A1B();
                }
            }, 2132018816);
            c37893Hzj.A0C(false);
            this.A0K = c37893Hzj.A01();
        } catch (WindowManager.BadTokenException | SecurityException e) {
            ((C0NH) this.A0l.get()).softReport("ChatHeadService", "failed to show SESSION_EXPIRED dialog", e);
        }
    }

    public static void A0Z(FbUserSession fbUserSession) {
        ((C44955LEa) AbstractC272018e.A05(131282)).A02(MJG.A0Y, fbUserSession.Ax0());
    }

    private void A0g(FbUserSession fbUserSession, ChatHeadMessageNotification chatHeadMessageNotification) throws Resources.NotFoundException {
        Preconditions.checkNotNull(chatHeadMessageNotification);
        Message messageA00 = chatHeadMessageNotification.A00();
        Preconditions.checkNotNull(messageA00);
        ThreadKey threadKeyA09 = messageA00.A09();
        if (messageA00.A05() != null) {
            ((C63I) this.A0j.get()).A00(fbUserSession, messageA00);
            A0P(fbUserSession);
            C56319S0n c56319S0n = this.A06;
            if (c56319S0n != null) {
                if (threadKeyA09 != null && !c56319S0n.A1d(threadKeyA09)) {
                    ((C139736gO) this.A0o.get()).A0B(fbUserSession, threadKeyA09);
                }
                this.A06.A1Q(chatHeadMessageNotification);
            }
        }
    }

    private void A0j(FbUserSession fbUserSession, ThreadKey threadKey, String str) throws Resources.NotFoundException {
        A0P(fbUserSession);
        if (this.A06 != null) {
            A0a(fbUserSession, 0);
            this.A06.A1U(threadKey, EnumC28021Bz.A1r, str);
        }
    }

    private boolean A0t() {
        return (((Boolean) AbstractC272018e.A07(this, 98399)).booleanValue() && this.A0w.A0B()) ? false : true;
    }

    @Override // p000X.C4KB
    public int A11(Intent intent, int i, int i2) {
        int i3;
        int iA04 = C0DX.A04(-1690118047);
        C02M.A05("ChatHeadService.onStartCommand", -1016927588);
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0p.get())).Ac4(36323887043269454L)) {
            this.A0f.onServicePreSuperOnStart();
        }
        C875645t c875645t = (C875645t) this.A0i.get();
        Preconditions.checkNotNull(this.A02);
        c875645t.A04(AbstractC90444Ka.A02);
        A06();
        try {
            if (this.A0h.A04() && this.A0e.isEmpty()) {
                FbUserSession fbUserSession = this.A02;
                Preconditions.checkNotNull(fbUserSession);
                A0I(intent, fbUserSession, this, i2);
                A0p(this);
                C02M.A00(646577718);
                i3 = 139875921;
            } else {
                this.A0e.add(new G06(intent, i2));
                C02M.A00(-87886933);
                i3 = -481551808;
            }
            C0DX.A0A(i3, iA04);
            return 2;
        } catch (Throwable th) {
            C02M.A00(480068388);
            C0DX.A0A(1399057650, iA04);
            throw th;
        }
    }

    @Override // p000X.C4KB
    public void A12() {
        int iA04 = C0DX.A04(1218661445);
        C02M.A05("ChatHeadService.onCreate", 305051123);
        try {
            if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A0p.get())).Ac4(36323887043269454L)) {
                this.A0f.onServicePreSuperOnCreate();
            }
            super.A12();
            setTheme(C01942._name_removed__res_0x7f1f04e9);
            getTheme().applyStyle(AbstractC33401bw.A00(), true);
            this.A05 = C272118f.A00(16424);
            this.A0O = C28231Dh.A00(this, 49442);
            this.A0T = (C113655Uv) AbstractC272018e.A07(this, 49441);
            this.A0U = (C34668GdM) AbstractC272018e.A05(114843);
            this.A0W = (HT1) C272118f.A01(65574);
            this.A0P = C272118f.A00(65663);
            this.A0M = (C1BV) AbstractC272018e.A05(65738);
            this.A0G = (C49Y) C28231Dh.A01(this, 65620);
            this.A0A = (KeyguardManager) C28231Dh.A01(this, 131201);
            this.A0Q = C272118f.A00(67075);
            this.A03 = (C49Y) C28231Dh.A01(this, 65619);
            this.A0I = (C0Js) C272118f.A01(65750);
            this.A0N = (C4M7) AbstractC272018e.A05(32966);
            this.A0D = (WindowManager) C28231Dh.A01(this, 131208);
            this.A0R = AbstractC272018e.A03(this, 65661);
            this.A0S = C272118f.A00(16398);
            this.A02 = ((C19p) C272118f.A01(66011)).A02();
            A06();
            this.A0W.A03();
            this.A0B = new Configuration(getResources().getConfiguration());
            if (this.A0h.A04()) {
                A0h(this.A02, this);
            } else {
                A0O(this.A02);
            }
            ((C476427v) this.A0m.get()).A01(this);
            C02M.A00(1770569592);
            C0DX.A0A(-192943456, iA04);
        } catch (Throwable th) {
            C02M.A00(1137995975);
            C0DX.A0A(473377761, iA04);
            throw th;
        }
    }

    @Override // p000X.C4KB
    public void A13() {
        C56952gp c56952gp;
        C1BV c1bv;
        C0M4 c0m4;
        int iA04 = C0DX.A04(2081197267);
        ((C5VK) this.A0k.get()).A01("DESTROY_SERVICE", null);
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0p.get())).Ac4(36323887043269454L)) {
            this.A0f.onServicePreSuperOnDestroy();
        }
        C5VM c5vm = (C5VM) this.A0Z.get();
        FbUserSession fbUserSession = this.A02;
        Preconditions.checkNotNull(fbUserSession);
        c5vm.A00(fbUserSession, "NOT_SHOWN");
        if (this.A0V != null && (c0m4 = this.A0P) != null) {
            ((FbSharedPreferences) c0m4.get()).DH2(this.A0V, A0x);
            this.A0V = null;
        }
        AbstractC70923Ob abstractC70923Ob = this.A0L;
        if (abstractC70923Ob != null && (c1bv = this.A0M) != null) {
            c1bv.A01(abstractC70923Ob, 25);
            this.A0L = null;
        }
        synchronized (this) {
            try {
                this.A08 = true;
            } catch (Throwable th) {
                C0DX.A0A(-1756476838, iA04);
                throw th;
            }
        }
        super.A13();
        C63012tB c63012tB = this.A0J;
        if (c63012tB != null) {
            unregisterReceiver(c63012tB);
            this.A0J = null;
        }
        C0M4 c0m42 = this.A0s;
        if (c0m42 != null) {
            ((C97074gd) c0m42.get()).A02(this.A0g);
        }
        C4EB c4eb = this.A0F;
        if (c4eb != null) {
            c4eb.DGl();
            this.A0F = null;
        }
        C4EB c4eb2 = this.A0E;
        if (c4eb2 != null) {
            c4eb2.DGl();
            this.A0E = null;
        }
        A0m(this);
        C113655Uv c113655Uv = this.A0T;
        if (c113655Uv != null) {
            c113655Uv.A00();
        }
        PhoneStateListener phoneStateListener = this.A0C;
        if (phoneStateListener != null && (c56952gp = this.A0H) != null) {
            c56952gp.A09(phoneStateListener, 0);
            this.A0C = null;
            this.A0H = null;
        }
        Set set = this.A07;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((C4J4) it.next()).A04();
            }
            this.A07.clear();
        }
        ((C476427v) this.A0m.get()).A02(this);
        C0DX.A0A(1709537527, iA04);
    }

    public /* synthetic */ void A17() {
        A0m(this);
        stopSelf(this.A01);
    }

    public /* synthetic */ void A18() {
        ((C06I) this.A0u.get()).A06().A0B(this, C122035or.A00());
        A0m(this);
        A0p(this);
    }

    public /* synthetic */ void A19() {
        C56319S0n c56319S0n;
        if (!A0v(this) || (c56319S0n = this.A06) == null) {
            return;
        }
        c56319S0n.A17("screen_off");
    }

    public /* synthetic */ void A1M(C36171hI c36171hI) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = c36171hI.A00.iterator();
        while (it.hasNext()) {
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) it.next();
            if (!montageBucketPreview.A0D) {
                arrayListA0t.add(montageBucketPreview);
            }
        }
        C56319S0n c56319S0n = this.A06;
        if (c56319S0n != null) {
            c56319S0n.A1Y(arrayListA0t);
        }
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        if (c4gi.AVp() == 45) {
            A07();
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(final Intent intent, final Bundle bundle) {
        C0M4 c0m4;
        C56319S0n c56319S0n;
        if (A0v(this) && (c56319S0n = this.A06) != null) {
            c56319S0n.A1C();
        }
        intent.setFlags(intent.getFlags() | 268435456 | Constants.LOAD_RESULT_PGO);
        boolean booleanExtra = intent.getBooleanExtra("com.facebook.orca.chatheads.EXTRA_KEEP_CHAT_HEADS_OPEN_FOR_ACTIVITY_START", false);
        if (!A0v(this) || booleanExtra || (c0m4 = this.A05) == null) {
            super.startActivity(intent, bundle);
        } else {
            ((C1CI) c0m4.get()).A06(new Runnable() { // from class: X.0x3
                public static final String __redex_internal_original_name = "ChatHeadService$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    this.A1H(intent, bundle);
                }
            });
        }
    }

    public /* synthetic */ void A16() {
        A0n(this);
    }

    public /* synthetic */ void A1G(Intent intent, Bundle bundle) {
        super.startActivity(intent, bundle);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }
}
