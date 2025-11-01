package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4h */
/* loaded from: classes6.dex */
public final class C23337B4h extends C62082rd implements InterfaceC83863v3, C4AH {
    public static final int A0i = View.generateViewId();
    public static final String __redex_internal_original_name = "ChannelEditingFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public CXr A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public CommunityCategory A07;
    public CommunityCategory A08;
    public Long A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public C57162hE A0U;
    public E6N A0V;
    public CR4 A0W;
    public boolean A0X;
    public ImmutableList A09 = C18N.A0c();
    public String A0I = "";
    public boolean A0T = true;
    public String A0H = "";
    public final C273418w A0b = AbstractC22354AkF.A0V(this);
    public final C273418w A0e = C273518x.A00(100340);
    public final C273418w A0c = C273518x.A00(82551);
    public final C273418w A0d = AbstractC22354AkF.A0S();
    public final C273418w A0Y = C273318u.A00(83069);
    public final C273418w A0a = C273318u.A00(82395);
    public final C273418w A0f = C27791Ba.A01(this, 131209);
    public final C273418w A0Z = C273318u.A02(this, 82570);
    public EnumC25891CIl A03 = EnumC25891CIl.A02;
    public final C27437Cv5 A0h = new C27437Cv5(this);
    public final DLR A0g = new DLR(this);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0040 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(C23337B4h c23337B4h) {
        String str;
        String str2;
        String str3 = c23337B4h.A0E;
        if (str3 == null) {
            C24750yX.A0O("channelEditingVersion");
            throw C0RU.createAndThrow();
        }
        switch (str3.hashCode()) {
            case -1451107878:
                str = "CREATION_TEMPLATE";
                if (str3.equals(str)) {
                    return "create_chat";
                }
                throw AnonymousClass001.A0L("Unrecognized ChannelEditingVersion");
            case -1228768494:
                str = "CREATION_CLASSIC";
                if (str3.equals(str)) {
                }
                throw AnonymousClass001.A0L("Unrecognized ChannelEditingVersion");
            case -980911797:
                if (str3.equals("CHAT_SUGGESTION")) {
                    return "suggest_chat";
                }
                throw AnonymousClass001.A0L("Unrecognized ChannelEditingVersion");
            case 2123274:
                str2 = "EDIT";
                if (str3.equals(str2)) {
                    return "edit_chat";
                }
                throw AnonymousClass001.A0L("Unrecognized ChannelEditingVersion");
            case 1710393951:
                str2 = "CREATION_TWO_STEP";
                if (str3.equals(str2)) {
                }
                throw AnonymousClass001.A0L("Unrecognized ChannelEditingVersion");
            default:
                throw AnonymousClass001.A0L("Unrecognized ChannelEditingVersion");
        }
    }

    public static final void A02(Bundle bundle, C23337B4h c23337B4h) {
        int[] intArray;
        c23337B4h.A0B = bundle != null ? bundle.getString("ARG_CHANNEL_CREATION_EMOJI") : null;
        c23337B4h.A09 = ImmutableList.copyOf((bundle == null || (intArray = bundle.getIntArray("ARG_CHANNEL_CREATION_GRADIENT")) == null) ? ImmutableList.m410of() : AbstractC061004r.A0B(intArray));
        FbUserSession fbUserSession = c23337B4h.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        E6N e6nA02 = TMW.A00(c23337B4h.requireContext(), fbUserSession, CJM.A02, c23337B4h.A06, false).A02();
        if (e6nA02 == null) {
            throw AnonymousClass001.A0O();
        }
        c23337B4h.A0V = e6nA02;
    }

    public static final void A03(Bundle bundle, C23337B4h c23337B4h) {
        String string;
        String string2;
        ThreadSummary threadSummary;
        GroupThreadData groupThreadDataAqk;
        Bundle bundleRequireArguments = c23337B4h.requireArguments();
        ThreadSummary threadSummary2 = c23337B4h.A06;
        String string3 = bundleRequireArguments.getString("channel_name");
        String str = "";
        if (string3 == null && (threadSummary2 == null || (string3 = threadSummary2.A1s) == null)) {
            string3 = "";
        }
        c23337B4h.A0I = string3;
        String string4 = bundleRequireArguments.getString("channel_description");
        if (string4 != null || ((threadSummary = c23337B4h.A06) != null && (groupThreadDataAqk = threadSummary.Aqk()) != null && (string4 = groupThreadDataAqk.A0A) != null)) {
            str = string4;
        }
        c23337B4h.A0H = str;
        if (c23337B4h.A0F == null) {
            if (bundle == null || (string2 = bundle.getString("channel_name")) == null) {
                string2 = c23337B4h.A0I;
            }
            c23337B4h.A0F = string2;
        }
        if (c23337B4h.A0D == null) {
            if (bundle == null || (string = bundle.getString("channel_description")) == null) {
                string = c23337B4h.A0H;
            }
            c23337B4h.A0D = string;
        }
    }

    public static final void A04(C23337B4h c23337B4h) {
        InterfaceC875145m interfaceC875145m = c23337B4h.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) C273418w.A0D(c23337B4h.A0f);
            View view = c23337B4h.mView;
            inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
            InterfaceC875145m interfaceC875145m2 = c23337B4h.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                if (C24750yX.areEqual(c23337B4h.A0K, "chat_suggestion_nux")) {
                    C0X0 c0x0 = c23337B4h.mFragmentManager;
                    if (c0x0.A0T() > 0) {
                        c0x0.A0v();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A05(C23337B4h c23337B4h) {
        Long lValueOf;
        ThreadKey threadKey;
        long jA0w = c23337B4h.requireArguments().getLong("community_id");
        if (jA0w != 0) {
            lValueOf = Long.valueOf(jA0w);
        } else {
            ThreadSummary threadSummary = c23337B4h.A06;
            if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
                lValueOf = null;
            } else {
                jA0w = threadKey.A0w();
                lValueOf = Long.valueOf(jA0w);
            }
        }
        c23337B4h.A0A = lValueOf;
    }

    public static final void A06(C23337B4h c23337B4h) {
        String string = c23337B4h.requireArguments().getString("group_id");
        if (string == null || string.length() == 0) {
            ThreadSummary threadSummary = c23337B4h.A06;
            string = threadSummary != null ? AbstractC165617oR.A0r(threadSummary.A06) : null;
        }
        c23337B4h.A0G = string;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(C23337B4h c23337B4h) {
        boolean z;
        String str;
        Bundle bundleRequireArguments = c23337B4h.requireArguments();
        if (c23337B4h.A0A == null) {
            A05(c23337B4h);
        }
        long jA0A = AbstractC93754aD.A0A(c23337B4h.A0A);
        if (bundleRequireArguments.getBoolean("show_thread_image_field")) {
            if (!C2TH.A04(c23337B4h.A06)) {
                FbUserSession fbUserSession = c23337B4h.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
                    String str2 = c23337B4h.A0E;
                    if (str2 == null) {
                        str = "channelEditingVersion";
                    } else {
                        if (((C52712Wn) c29931LmA0L.get()).A00(str2.equals("CHAT_SUGGESTION") ? 32 : 0, jA0A)) {
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            z = true;
        } else {
            z = false;
        }
        c23337B4h.A0X = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:330:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x03d3 A[PHI: r4 r5 r19
      0x03d3: PHI (r4v0 X.1YE) = (r4v51 X.1YE), (r4v52 X.1YE), (r4v53 X.1YE), (r4v54 X.1YE), (r4v55 X.1YE), (r4v56 X.1YE) binds: [B:338:0x01a5, B:392:0x0297, B:509:0x0512, B:506:0x0504, B:465:0x03e5, B:459:0x03d1] A[DONT_GENERATE, DONT_INLINE]
      0x03d3: PHI (r5v0 X.1YE) = (r5v10 X.1YE), (r5v11 X.1YE), (r5v19 X.1YE), (r5v20 X.1YE), (r5v15 X.1YE), (r5v16 X.1YE) binds: [B:338:0x01a5, B:392:0x0297, B:509:0x0512, B:506:0x0504, B:465:0x03e5, B:459:0x03d1] A[DONT_GENERATE, DONT_INLINE]
      0x03d3: PHI (r19v1 java.lang.String) = 
      (r19v0 java.lang.String)
      (r19v0 java.lang.String)
      (r19v0 java.lang.String)
      (r19v2 java.lang.String)
      (r19v3 java.lang.String)
      (r19v4 java.lang.String)
      (r19v5 java.lang.String)
     binds: [B:272:0x0015, B:338:0x01a5, B:392:0x0297, B:509:0x0512, B:506:0x0504, B:465:0x03e5, B:459:0x03d1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:463:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x041d A[PHI: r4 r23
      0x041d: PHI (r4v12 X.1YE) = (r4v42 X.1YE), (r4v43 X.1YE), (r4v44 X.1YE), (r4v45 X.1YE) binds: [B:334:0x0130, B:336:0x0138, B:469:0x0405, B:474:0x041b] A[DONT_GENERATE, DONT_INLINE]
      0x041d: PHI (r23v1 java.lang.String) = (r23v0 java.lang.String), (r23v0 java.lang.String), (r23v2 java.lang.String), (r23v3 java.lang.String) binds: [B:334:0x0130, B:336:0x0138, B:469:0x0405, B:474:0x041b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x048d  */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.BitSet] */
    /* JADX WARN: Type inference failed for: r4v17, types: [X.BwQ] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.util.BitSet] */
    /* JADX WARN: Type inference failed for: r4v19, types: [java.util.BitSet] */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(C23337B4h c23337B4h) {
        C1YE c1ye;
        C1YE c1ye2;
        long j;
        LithoView lithoView;
        int i;
        long j2;
        CR4 cr4;
        String strA0t;
        long j3;
        String str;
        C1YE c1ye3;
        C1YE c1ye4;
        if (c23337B4h.A05 == null || c23337B4h.A06 != null || A0A(c23337B4h)) {
            CR4 cr42 = c23337B4h.A0W;
            String str2 = "channelEditingContentInterface";
            if (cr42 != null) {
                ?? r4 = c23337B4h.A0E;
                C1YE c1ye5 = r4;
                if (r4 != 0) {
                    DAG dag = cr42.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye6 = dag.A07;
                    c1ye6.A05("messaging.communitymessaging.channeleditingcontent.ChannelEditingContentInterfaceSpec", "getNameInputPlaceholderText");
                    C51332Ox c51332OxA0I = null;
                    try {
                        try {
                            try {
                                if (r4.equals("EDIT") && DAG.A04(dag)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye6.A04("messaging.communitymessaging.channelediting.channeleditingcontent.ChannelEditingContentImplementation", "getNameInputPlaceholderText");
                                    ?? A0t = C18N.A0t(dag.A06.A00, 2132020013);
                                    j = c1ye6.A00;
                                    c1ye4 = A0t;
                                    c1ye3 = A0t;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                        c1ye3 = c1ye4;
                                    }
                                    c1ye6 = null;
                                    c1ye6 = null;
                                    c1ye = null;
                                    c1ye = null;
                                    c1ye6 = null;
                                     = 0;
                                    ?? r5 = 0;
                                    c1ye = null;
                                    C1YE c1ye7 = null;
                                    if (c1ye2 != null) {
                                    }
                                } else if (r4.equals("CREATION_TWO_STEP") && DAG.A03(dag)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye6.A04("messaging.communitymessaging.channelcreation.chat.twostepcreation.channeleditingcontent.TwoStepCreationContentImplementation", "getNameInputPlaceholderText");
                                    ?? A0t2 = C18N.A0t(dag.A05.A00, 2132020013);
                                    j = c1ye6.A00;
                                    c1ye3 = A0t2;
                                    if (Systrace.A0F(j)) {
                                        c1ye4 = A0t2;
                                        C0CT.A00(j, 820237276);
                                        c1ye3 = c1ye4;
                                    }
                                    c1ye6 = null;
                                    c1ye6 = null;
                                    c1ye7 = null;
                                    c1ye7 = null;
                                    c1ye6 = null;
                                    r5 = 0;
                                    ?? r52 = 0;
                                    c1ye7 = null;
                                    C1YE c1ye72 = null;
                                    if (c1ye2 != null) {
                                    }
                                } else if (r4.equals("CREATION_CLASSIC") && DAG.A01(dag)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye6.A04("messaging.communitymessaging.channelcreation.chat.onestepcreation.channeleditingcontent.OneStepCreationContentImplementation", "getNameInputPlaceholderText");
                                    ?? A0t3 = C18N.A0t(dag.A03.A00, 2132020013);
                                    j = c1ye6.A00;
                                    c1ye3 = A0t3;
                                    if (Systrace.A0F(j)) {
                                        c1ye4 = A0t3;
                                        C0CT.A00(j, 820237276);
                                        c1ye3 = c1ye4;
                                    }
                                    c1ye6 = null;
                                    c1ye6 = null;
                                    c1ye72 = null;
                                    c1ye72 = null;
                                    c1ye6 = null;
                                    r52 = 0;
                                    ?? r522 = 0;
                                    c1ye72 = null;
                                    C1YE c1ye722 = null;
                                    if (c1ye2 != null) {
                                    }
                                } else if (r4.equals("CREATION_TEMPLATE") && DAG.A02(dag)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye6.A04("messaging.communitymessaging.channelcreation.chat.templatecreation.channeleditingcontent.TemplateCreationContentImplementation", "getNameInputPlaceholderText");
                                    ?? A0t4 = C18N.A0t(dag.A04.A00, 2132020013);
                                    j = c1ye6.A00;
                                    c1ye3 = A0t4;
                                    if (Systrace.A0F(j)) {
                                        c1ye4 = A0t4;
                                        C0CT.A00(j, 820237276);
                                        c1ye3 = c1ye4;
                                    }
                                    c1ye6 = null;
                                    c1ye6 = null;
                                    c1ye722 = null;
                                    c1ye722 = null;
                                    c1ye6 = null;
                                    r522 = 0;
                                    ?? r5222 = 0;
                                    c1ye722 = null;
                                    C1YE c1ye7222 = null;
                                    if (c1ye2 != null) {
                                    }
                                } else if (r4.equals("CHAT_SUGGESTION") && DAG.A00(dag)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye6.A04("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingcontent.ChatSuggestionContentImplementation", "getNameInputPlaceholderText");
                                    ?? A0t5 = C18N.A0t(dag.A02.A00, 2132025488);
                                    j = c1ye6.A00;
                                    c1ye3 = A0t5;
                                    if (Systrace.A0F(j)) {
                                        c1ye4 = A0t5;
                                        C0CT.A00(j, 820237276);
                                        c1ye3 = c1ye4;
                                    }
                                    c1ye6 = null;
                                    c1ye6 = null;
                                    c1ye7222 = null;
                                    c1ye7222 = null;
                                    c1ye6 = null;
                                    r5222 = 0;
                                    ?? r52222 = 0;
                                    c1ye7222 = null;
                                    C1YE c1ye72222 = null;
                                    if (c1ye2 != null) {
                                    }
                                } else {
                                    c1ye6.A00();
                                    c1ye2 = null;
                                    c1ye6 = null;
                                    c1ye6 = null;
                                    c1ye72222 = null;
                                    c1ye72222 = null;
                                    c1ye6 = null;
                                    r52222 = 0;
                                    ?? r522222 = 0;
                                    c1ye72222 = null;
                                    C1YE c1ye722222 = null;
                                    if (c1ye2 != null) {
                                        String str3 = c23337B4h.A0E;
                                        c1ye5 = c1ye2;
                                        if (str3 != null) {
                                            C18960nH.A0P(__redex_internal_original_name, "Result of getNameInputPlaceholderText() for '%s' is null", str3);
                                            lithoView = c23337B4h.A02;
                                            String str4 = "lithoView";
                                            C1YE c1ye8 = c1ye2;
                                            if (lithoView == null) {
                                                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                                                LithoView lithoView2 = c23337B4h.A02;
                                                c1ye8 = c1ye2;
                                                if (lithoView2 != null) {
                                                    C25426BwQ c25426BwQ = new C25426BwQ();
                                                    BXC bxc = new BXC(c25426BwQ, c41681s6A0O, 0, 0);
                                                    str4 = "channelName";
                                                    bxc.A03 = new String[]{"actionButtonText", "channelCategory", "channelDescription", "channelName", "colorScheme", "communityId", "defaultChannelImage", "emoji", "fbUserSession", "gradientColors", "groupId", "hasFieldChanged", "isChannelCreation", "isFromTemplate", "isMemberSuggestionOrCreation", "listener", "nameInputPlaceholderText", "showCategorySelectionField", "showNameAndDescriptionFields", "showThreadImageField", "threadTileViewData", "threadType", "titleRes", "upListener"};
                                                    BitSet bitSetA1D = AbstractC93734aB.A1D(24);
                                                    bxc.A02 = bitSetA1D;
                                                    bxc.A01 = c25426BwQ;
                                                    bxc.A00 = c41681s6A0O;
                                                    bitSetA1D.clear();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    C0M4 c0m4 = c23337B4h.A0b.A00;
                                                    bxc.A01.A06 = AbstractC22354AkF.A0i(c0m4);
                                                    bxc.A02.set(4);
                                                    CR4 cr43 = c23337B4h.A0W;
                                                    C1YE c1ye9 = c1ye2;
                                                    if (cr43 != null) {
                                                        String str5 = c23337B4h.A0E;
                                                        c1ye5 = c1ye2;
                                                        if (str5 != null) {
                                                            DAG dag2 = cr43.A00.A00;
                                                            atomicIntegerA15.getAndIncrement();
                                                            C1YE c1ye10 = dag2.A07;
                                                            c1ye10.A05("messaging.communitymessaging.channeleditingcontent.ChannelEditingContentInterfaceSpec", "getTitleRes");
                                                            try {
                                                                if (str5.equals("EDIT") && DAG.A04(dag2)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye10.A04("messaging.communitymessaging.channelediting.channeleditingcontent.ChannelEditingContentImplementation", "getTitleRes");
                                                                    try {
                                                                        try {
                                                                            i = dag2.A06.A01 ? 2132021911 : 2132021916;
                                                                            j2 = c1ye10.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            C25426BwQ c25426BwQ2 = bxc.A01;
                                                                            c25426BwQ2.A00 = i;
                                                                            BitSet bitSet = bxc.A02;
                                                                            bitSet.set(22);
                                                                            ?? r42 = c1ye2;
                                                                            if (c1ye2 == null) {
                                                                            }
                                                                            c25426BwQ2.A0H = r42;
                                                                            bitSet.set(16);
                                                                            cr4 = c23337B4h.A0W;
                                                                            c1ye9 = r42;
                                                                            if (cr4 == null) {
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            C18P.A18(c1ye10);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        throw e;
                                                                    }
                                                                } else if (str5.equals("CREATION_TWO_STEP") && DAG.A03(dag2)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye10.A04("messaging.communitymessaging.channelcreation.chat.twostepcreation.channeleditingcontent.TwoStepCreationContentImplementation", "getTitleRes");
                                                                    i = 2132021295;
                                                                    j2 = c1ye10.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                    C25426BwQ c25426BwQ22 = bxc.A01;
                                                                    c25426BwQ22.A00 = i;
                                                                    BitSet bitSet2 = bxc.A02;
                                                                    bitSet2.set(22);
                                                                    ?? r422 = c1ye2;
                                                                    if (c1ye2 == null) {
                                                                    }
                                                                    c25426BwQ22.A0H = r422;
                                                                    bitSet2.set(16);
                                                                    cr4 = c23337B4h.A0W;
                                                                    c1ye9 = r422;
                                                                    if (cr4 == null) {
                                                                    }
                                                                } else if (str5.equals("CREATION_CLASSIC") && DAG.A01(dag2)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye10.A04("messaging.communitymessaging.channelcreation.chat.onestepcreation.channeleditingcontent.OneStepCreationContentImplementation", "getTitleRes");
                                                                    i = 2132029065;
                                                                    j2 = c1ye10.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                    C25426BwQ c25426BwQ222 = bxc.A01;
                                                                    c25426BwQ222.A00 = i;
                                                                    BitSet bitSet22 = bxc.A02;
                                                                    bitSet22.set(22);
                                                                    ?? r4222 = c1ye2;
                                                                    if (c1ye2 == null) {
                                                                    }
                                                                    c25426BwQ222.A0H = r4222;
                                                                    bitSet22.set(16);
                                                                    cr4 = c23337B4h.A0W;
                                                                    c1ye9 = r4222;
                                                                    if (cr4 == null) {
                                                                    }
                                                                } else if (str5.equals("CREATION_TEMPLATE") && DAG.A02(dag2)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye10.A04("messaging.communitymessaging.channelcreation.chat.templatecreation.channeleditingcontent.TemplateCreationContentImplementation", "getTitleRes");
                                                                    i = 2132029065;
                                                                    j2 = c1ye10.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                    C25426BwQ c25426BwQ2222 = bxc.A01;
                                                                    c25426BwQ2222.A00 = i;
                                                                    BitSet bitSet222 = bxc.A02;
                                                                    bitSet222.set(22);
                                                                    ?? r42222 = c1ye2;
                                                                    if (c1ye2 == null) {
                                                                    }
                                                                    c25426BwQ2222.A0H = r42222;
                                                                    bitSet222.set(16);
                                                                    cr4 = c23337B4h.A0W;
                                                                    c1ye9 = r42222;
                                                                    if (cr4 == null) {
                                                                    }
                                                                } else if (str5.equals("CHAT_SUGGESTION") && DAG.A00(dag2)) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye10.A04("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingcontent.ChatSuggestionContentImplementation", "getTitleRes");
                                                                    i = 2132020032;
                                                                    j2 = c1ye10.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                    C25426BwQ c25426BwQ22222 = bxc.A01;
                                                                    c25426BwQ22222.A00 = i;
                                                                    BitSet bitSet2222 = bxc.A02;
                                                                    bitSet2222.set(22);
                                                                    ?? r422222 = c1ye2;
                                                                    if (c1ye2 == null) {
                                                                    }
                                                                    c25426BwQ22222.A0H = r422222;
                                                                    bitSet2222.set(16);
                                                                    cr4 = c23337B4h.A0W;
                                                                    c1ye9 = r422222;
                                                                    if (cr4 == null) {
                                                                    }
                                                                } else {
                                                                    c1ye10.A00();
                                                                    i = 0;
                                                                    C25426BwQ c25426BwQ222222 = bxc.A01;
                                                                    c25426BwQ222222.A00 = i;
                                                                    BitSet bitSet22222 = bxc.A02;
                                                                    bitSet22222.set(22);
                                                                    ?? r4222222 = c1ye2;
                                                                    if (c1ye2 == null) {
                                                                        r4222222 = "";
                                                                    }
                                                                    c25426BwQ222222.A0H = r4222222;
                                                                    bitSet22222.set(16);
                                                                    cr4 = c23337B4h.A0W;
                                                                    c1ye9 = r4222222;
                                                                    if (cr4 == null) {
                                                                        String str6 = c23337B4h.A0E;
                                                                        c1ye5 = r4222222;
                                                                        if (str6 != null) {
                                                                            DAG dag3 = cr4.A00.A00;
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye = dag3.A07;
                                                                            c1ye.A05("messaging.communitymessaging.channeleditingcontent.ChannelEditingContentInterfaceSpec", "getActionButtonText");
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (str6.equals("EDIT") && DAG.A04(dag3)) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.communitymessaging.channelediting.channeleditingcontent.ChannelEditingContentImplementation", "getActionButtonText");
                                                                                            strA0t = C18N.A0t(dag3.A06.A00, 2132032567);
                                                                                            j3 = c1ye.A00;
                                                                                            if (Systrace.A0F(j3)) {
                                                                                                C0CT.A00(j3, 820237276);
                                                                                            }
                                                                                            c1ye.A00();
                                                                                            C25426BwQ c25426BwQ3 = bxc.A01;
                                                                                            c25426BwQ3.A0C = strA0t;
                                                                                            BitSet bitSet3 = bxc.A02;
                                                                                            bitSet3.set(0);
                                                                                            c25426BwQ3.A07 = C28261DSh.A00(c23337B4h, 52);
                                                                                            bitSet3.set(23);
                                                                                            AbstractC22353AkE.A1G(bxc, AbstractC22354AkF.A0i(c0m4));
                                                                                            C27437Cv5 c27437Cv5 = c23337B4h.A0h;
                                                                                            C25426BwQ c25426BwQ4 = bxc.A01;
                                                                                            c25426BwQ4.A04 = c27437Cv5;
                                                                                            ?? r43 = bxc.A02;
                                                                                            r43.set(15);
                                                                                            str = c23337B4h.A0F;
                                                                                            if (str == null) {
                                                                                            }
                                                                                            C24750yX.A0O(str2);
                                                                                            c1ye = c1ye9;
                                                                                            c1ye6 = c1ye722222;
                                                                                        } else if (str6.equals("CREATION_TWO_STEP") && DAG.A03(dag3)) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.communitymessaging.channelcreation.chat.twostepcreation.channeleditingcontent.TwoStepCreationContentImplementation", "getActionButtonText");
                                                                                            strA0t = C18N.A0t(dag3.A05.A00, 2132029123);
                                                                                            j3 = c1ye.A00;
                                                                                            if (Systrace.A0F(j3)) {
                                                                                                C0CT.A00(j3, 820237276);
                                                                                            }
                                                                                            c1ye.A00();
                                                                                            C25426BwQ c25426BwQ32 = bxc.A01;
                                                                                            c25426BwQ32.A0C = strA0t;
                                                                                            BitSet bitSet32 = bxc.A02;
                                                                                            bitSet32.set(0);
                                                                                            c25426BwQ32.A07 = C28261DSh.A00(c23337B4h, 52);
                                                                                            bitSet32.set(23);
                                                                                            AbstractC22353AkE.A1G(bxc, AbstractC22354AkF.A0i(c0m4));
                                                                                            C27437Cv5 c27437Cv52 = c23337B4h.A0h;
                                                                                            C25426BwQ c25426BwQ42 = bxc.A01;
                                                                                            c25426BwQ42.A04 = c27437Cv52;
                                                                                            ?? r432 = bxc.A02;
                                                                                            r432.set(15);
                                                                                            str = c23337B4h.A0F;
                                                                                            if (str == null) {
                                                                                            }
                                                                                            C24750yX.A0O(str2);
                                                                                            c1ye = c1ye9;
                                                                                            c1ye6 = c1ye722222;
                                                                                        } else if (str6.equals("CREATION_CLASSIC") && DAG.A01(dag3)) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.communitymessaging.channelcreation.chat.onestepcreation.channeleditingcontent.OneStepCreationContentImplementation", "getActionButtonText");
                                                                                            strA0t = C18N.A0t(dag3.A03.A00, 2132021181);
                                                                                            j3 = c1ye.A00;
                                                                                            if (Systrace.A0F(j3)) {
                                                                                                C0CT.A00(j3, 820237276);
                                                                                            }
                                                                                            c1ye.A00();
                                                                                            C25426BwQ c25426BwQ322 = bxc.A01;
                                                                                            c25426BwQ322.A0C = strA0t;
                                                                                            BitSet bitSet322 = bxc.A02;
                                                                                            bitSet322.set(0);
                                                                                            c25426BwQ322.A07 = C28261DSh.A00(c23337B4h, 52);
                                                                                            bitSet322.set(23);
                                                                                            AbstractC22353AkE.A1G(bxc, AbstractC22354AkF.A0i(c0m4));
                                                                                            C27437Cv5 c27437Cv522 = c23337B4h.A0h;
                                                                                            C25426BwQ c25426BwQ422 = bxc.A01;
                                                                                            c25426BwQ422.A04 = c27437Cv522;
                                                                                            ?? r4322 = bxc.A02;
                                                                                            r4322.set(15);
                                                                                            str = c23337B4h.A0F;
                                                                                            if (str == null) {
                                                                                            }
                                                                                            C24750yX.A0O(str2);
                                                                                            c1ye = c1ye9;
                                                                                            c1ye6 = c1ye722222;
                                                                                        } else if (str6.equals("CREATION_TEMPLATE") && DAG.A02(dag3)) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.communitymessaging.channelcreation.chat.templatecreation.channeleditingcontent.TemplateCreationContentImplementation", "getActionButtonText");
                                                                                            strA0t = C18N.A0t(dag3.A04.A00, 2132021181);
                                                                                            j3 = c1ye.A00;
                                                                                            if (Systrace.A0F(j3)) {
                                                                                                C0CT.A00(j3, 820237276);
                                                                                            }
                                                                                            c1ye.A00();
                                                                                            C25426BwQ c25426BwQ3222 = bxc.A01;
                                                                                            c25426BwQ3222.A0C = strA0t;
                                                                                            BitSet bitSet3222 = bxc.A02;
                                                                                            bitSet3222.set(0);
                                                                                            c25426BwQ3222.A07 = C28261DSh.A00(c23337B4h, 52);
                                                                                            bitSet3222.set(23);
                                                                                            AbstractC22353AkE.A1G(bxc, AbstractC22354AkF.A0i(c0m4));
                                                                                            C27437Cv5 c27437Cv5222 = c23337B4h.A0h;
                                                                                            C25426BwQ c25426BwQ4222 = bxc.A01;
                                                                                            c25426BwQ4222.A04 = c27437Cv5222;
                                                                                            ?? r43222 = bxc.A02;
                                                                                            r43222.set(15);
                                                                                            str = c23337B4h.A0F;
                                                                                            if (str == null) {
                                                                                            }
                                                                                            C24750yX.A0O(str2);
                                                                                            c1ye = c1ye9;
                                                                                            c1ye6 = c1ye722222;
                                                                                        } else {
                                                                                            if (!str6.equals("CHAT_SUGGESTION") || !DAG.A00(dag3)) {
                                                                                                c1ye.A00();
                                                                                                throw AnonymousClass001.A0O();
                                                                                            }
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingcontent.ChatSuggestionContentImplementation", "getActionButtonText");
                                                                                            strA0t = C18N.A0t(dag3.A02.A00, 2132033625);
                                                                                            j3 = c1ye.A00;
                                                                                            if (Systrace.A0F(j3)) {
                                                                                                C0CT.A00(j3, 820237276);
                                                                                            }
                                                                                            c1ye.A00();
                                                                                            C25426BwQ c25426BwQ32222 = bxc.A01;
                                                                                            c25426BwQ32222.A0C = strA0t;
                                                                                            BitSet bitSet32222 = bxc.A02;
                                                                                            bitSet32222.set(0);
                                                                                            c25426BwQ32222.A07 = C28261DSh.A00(c23337B4h, 52);
                                                                                            bitSet32222.set(23);
                                                                                            AbstractC22353AkE.A1G(bxc, AbstractC22354AkF.A0i(c0m4));
                                                                                            C27437Cv5 c27437Cv52222 = c23337B4h.A0h;
                                                                                            C25426BwQ c25426BwQ42222 = bxc.A01;
                                                                                            c25426BwQ42222.A04 = c27437Cv52222;
                                                                                            ?? r432222 = bxc.A02;
                                                                                            r432222.set(15);
                                                                                            str = c23337B4h.A0F;
                                                                                            if (str == null) {
                                                                                                str2 = "channelName";
                                                                                                c1ye9 = r432222;
                                                                                            } else {
                                                                                                c25426BwQ42222.A0E = str;
                                                                                                r432222.set(3);
                                                                                                String str7 = c23337B4h.A0D;
                                                                                                if (str7 == null) {
                                                                                                    str2 = "channelDescription";
                                                                                                    c1ye9 = r432222;
                                                                                                } else {
                                                                                                    c25426BwQ42222.A0D = str7;
                                                                                                    r432222.set(2);
                                                                                                    CommunityCategory communityCategory = c23337B4h.A07;
                                                                                                    c25426BwQ42222.A09 = communityCategory;
                                                                                                    r432222.set(1);
                                                                                                    if (C24750yX.areEqual(c23337B4h.A08, communityCategory)) {
                                                                                                        String strA0r = AbstractC93744aC.A0r(c23337B4h.A0I);
                                                                                                        String str8 = c23337B4h.A0F;
                                                                                                        c1ye8 = r432222;
                                                                                                        if (str8 != null) {
                                                                                                            if (C24750yX.areEqual(strA0r, AbstractC93744aC.A0r(str8))) {
                                                                                                                String strA0r2 = AbstractC93744aC.A0r(c23337B4h.A0H);
                                                                                                                String str9 = c23337B4h.A0D;
                                                                                                                if (str9 == null) {
                                                                                                                    str4 = "channelDescription";
                                                                                                                    c1ye8 = r432222;
                                                                                                                } else {
                                                                                                                    boolean z = C24750yX.areEqual(strA0r2, AbstractC93744aC.A0r(str9)) ? false : true;
                                                                                                                    ?? r44 = bxc.A01;
                                                                                                                    r44.A0J = z;
                                                                                                                    BitSet bitSet4 = bxc.A02;
                                                                                                                    bitSet4.set(11);
                                                                                                                    r44.A0T = c23337B4h.A0T;
                                                                                                                    bitSet4.set(18);
                                                                                                                    r44.A0U = c23337B4h.A0X;
                                                                                                                    bitSet4.set(19);
                                                                                                                    if (!C2TH.A04(c23337B4h.A06)) {
                                                                                                                        C273418w.A0G(c23337B4h.A0Y);
                                                                                                                        ThreadSummary threadSummary = c23337B4h.A06;
                                                                                                                        if (threadSummary != null) {
                                                                                                                            ImmutableSet immutableSet = threadSummary.A1K;
                                                                                                                            C24750yX.A0C(immutableSet);
                                                                                                                            if (!AbstractC26448Cdf.A00(immutableSet)) {
                                                                                                                                boolean z2 = !A0A(c23337B4h) || A0B(c23337B4h);
                                                                                                                                bxc.A01.A0S = z2;
                                                                                                                                bxc.A02.set(17);
                                                                                                                                if (c23337B4h.A06 != null) {
                                                                                                                                    FbUserSession fbUserSession = c23337B4h.A00;
                                                                                                                                    if (fbUserSession == null) {
                                                                                                                                        C24750yX.A0O("fbUserSession");
                                                                                                                                        c1ye = r44;
                                                                                                                                    } else {
                                                                                                                                        c51332OxA0I = ((C36571hz) C1C7.A02(null, fbUserSession, 16670)).A0I(c23337B4h.A06, true);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                C25426BwQ c25426BwQ5 = bxc.A01;
                                                                                                                                c25426BwQ5.A08 = c51332OxA0I;
                                                                                                                                ?? r45 = bxc.A02;
                                                                                                                                r45.set(20);
                                                                                                                                String str10 = c23337B4h.A0E;
                                                                                                                                c1ye5 = r45;
                                                                                                                                if (str10 != null) {
                                                                                                                                    c25426BwQ5.A0L = str10.equals("CREATION_TEMPLATE");
                                                                                                                                    r45.set(13);
                                                                                                                                    if (!str10.equals("EDIT") && !A0A(c23337B4h)) {
                                                                                                                                        r522222 = 1;
                                                                                                                                    }
                                                                                                                                    bxc.A01.A0K = r522222;
                                                                                                                                    bxc.A02.set(12);
                                                                                                                                    boolean zA0A = A0A(c23337B4h);
                                                                                                                                    C25426BwQ c25426BwQ6 = bxc.A01;
                                                                                                                                    c25426BwQ6.A0O = zA0A;
                                                                                                                                    ?? r46 = bxc.A02;
                                                                                                                                    r46.set(14);
                                                                                                                                    c25426BwQ6.A0G = c23337B4h.A0G;
                                                                                                                                    r46.set(10);
                                                                                                                                    c25426BwQ6.A0B = c23337B4h.A0A;
                                                                                                                                    r46.set(5);
                                                                                                                                    c25426BwQ6.A0F = c23337B4h.A0B;
                                                                                                                                    r46.set(7);
                                                                                                                                    c25426BwQ6.A0A = c23337B4h.A09;
                                                                                                                                    r46.set(9);
                                                                                                                                    E6N e6n = c23337B4h.A0V;
                                                                                                                                    if (e6n == null) {
                                                                                                                                        str2 = "defaultCreationChannelImage";
                                                                                                                                        c1ye9 = r46;
                                                                                                                                        c1ye722222 = r522222;
                                                                                                                                    } else {
                                                                                                                                        c25426BwQ6.A05 = e6n;
                                                                                                                                        r46.set(6);
                                                                                                                                        FbUserSession fbUserSession2 = c23337B4h.A00;
                                                                                                                                        if (fbUserSession2 != null) {
                                                                                                                                            c25426BwQ6.A01 = fbUserSession2;
                                                                                                                                            r46.set(8);
                                                                                                                                            c25426BwQ6.A0I = c23337B4h.A0N;
                                                                                                                                            c25426BwQ6.A0Q = c23337B4h.A0S;
                                                                                                                                            c25426BwQ6.A03 = c23337B4h.A03;
                                                                                                                                            r46.set(21);
                                                                                                                                            c25426BwQ6.A0R = c23337B4h.A0R;
                                                                                                                                            c25426BwQ6.A0P = c23337B4h.A0O;
                                                                                                                                            c25426BwQ6.A02 = c23337B4h.A0U;
                                                                                                                                            bxc.A01.A0N = C24750yX.areEqual(c23337B4h.A0K, "ia_inbox");
                                                                                                                                            bxc.A01.A0M = C24750yX.areEqual(c23337B4h.A0K, "chat_suggestion_nux");
                                                                                                                                            AbstractC88894Cm.A05(bxc.A02, bxc.A03, 24);
                                                                                                                                            bxc.A0D();
                                                                                                                                            lithoView2.A10(bxc.A01);
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        str2 = "fbUserSession";
                                                                                                                                        c1ye9 = r46;
                                                                                                                                        c1ye722222 = r522222;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                        C24750yX.A0O(str4);
                                                                                                        c1ye = c1ye8;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            C24750yX.A0O(str2);
                                                                                            c1ye = c1ye9;
                                                                                            c1ye6 = c1ye722222;
                                                                                        }
                                                                                    } catch (Exception e2) {
                                                                                        throw e2;
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    C18P.A18(c1ye);
                                                                                    throw th2;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                c1ye.A00();
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        C24750yX.A0O(str2);
                                                                        c1ye = c1ye9;
                                                                        c1ye6 = c1ye722222;
                                                                    }
                                                                }
                                                            } finally {
                                                                c1ye10.A00();
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    C24750yX.A0O(str4);
                                                    c1ye = c1ye8;
                                                }
                                            }
                                        }
                                        C24750yX.A0O("channelEditingVersion");
                                        c1ye = c1ye5;
                                    } else {
                                        lithoView = c23337B4h.A02;
                                        String str42 = "lithoView";
                                        C1YE c1ye82 = c1ye2;
                                        if (lithoView == null) {
                                        }
                                    }
                                }
                            } finally {
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    } catch (Throwable th4) {
                        c1ye6.A00();
                        throw th4;
                    }
                } else {
                    C24750yX.A0O("channelEditingVersion");
                    c1ye = c1ye5;
                }
            }
            throw C0RU.createAndThrow();
        }
    }

    public static final boolean A09(C23337B4h c23337B4h) {
        String str = c23337B4h.A0E;
        if (str == null) {
            C24750yX.A0O("channelEditingVersion");
            throw C0RU.createAndThrow();
        }
        if (str.equals("EDIT")) {
            return false;
        }
        C22937Au9 c22937Au9 = (C22937Au9) C273418w.A0D(c23337B4h.A0c);
        String str2 = c23337B4h.A0G;
        return c22937Au9.A04(str2 != null ? C18O.A0c(str2) : null);
    }

    public static final boolean A0A(C23337B4h c23337B4h) {
        String str = c23337B4h.A0E;
        if (str != null) {
            return str.equals("CHAT_SUGGESTION");
        }
        C24750yX.A0O("channelEditingVersion");
        throw C0RU.createAndThrow();
    }

    public static final boolean A0B(C23337B4h c23337B4h) {
        Long lA0g;
        String str = c23337B4h.A0E;
        if (str == null) {
            C24750yX.A0O("channelEditingVersion");
            throw C0RU.createAndThrow();
        }
        if (!str.equals("CHAT_SUGGESTION")) {
            return false;
        }
        String str2 = c23337B4h.A0G;
        return C1289065j.A01(c23337B4h.A0A, (str2 == null || (lA0g = AbstractC18180ln.A0g(str2)) == null) ? 0L : lA0g.longValue());
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        A08(this);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        String string = bundleRequireArguments.getString("ARG_OPERATION_ID", null);
        this.A0J = string;
        if (string == null) {
            String string2 = toString();
            this.A0J = string2;
            bundleRequireArguments.putString("ARG_OPERATION_ID", string2);
        }
        this.A0Q = requireArguments().getBoolean("should_open_thread");
        this.A0P = requireArguments().getBoolean("should_close_on_success");
        this.A0T = requireArguments().getBoolean("show_name_and_description_fields");
        String string3 = requireArguments().getString("channel_editing_version");
        if (string3 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A0E = string3;
        ThreadKey threadKey = (ThreadKey) AbstractC22359AkK.A0B(this);
        this.A05 = threadKey;
        if (threadKey == null) {
            A03(bundle, this);
        } else {
            E9N e9nA0Z = AbstractC22359AkK.A0Z();
            ThreadKey threadKey2 = this.A05;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0O();
            }
            DGL.A00(this, e9nA0Z.AU7(threadKey2), new C29971E3m(25, bundle, this), 11);
        }
        this.A0L = requireArguments().getString(Property.SYMBOL_Z_ORDER_SOURCE);
        A06(this);
        A05(this);
        A07(this);
        this.A0K = requireArguments().getString("parent_surface");
        this.A0M = requireArguments().getString("surface");
        this.A0C = requireArguments().getString(AbstractC76793hO.A00(7));
        this.A0S = requireArguments().getBoolean("should_show_delete_option");
        Bundle bundleRequireArguments2 = requireArguments();
        this.A0R = bundleRequireArguments2.getBoolean("should_show_request_to_join_toggle", false);
        this.A0O = bundle != null ? bundle.getBoolean("is_request_to_join_selected") : bundleRequireArguments2.getBoolean("is_request_to_join_selected", false);
        String string4 = requireArguments().getString("thread_type", "COMMUNITY_CHAT");
        C24750yX.A0C(string4);
        this.A03 = EnumC25891CIl.valueOf(string4);
        this.A0N = requireArguments().getString("zero_chat_community_name");
        A02(bundle, this);
        this.A0U = AbstractC22352AkD.A0Q();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        if (this.A03 != EnumC25891CIl.A02) {
            return "channel_editor";
        }
        String str = this.A0E;
        if (str != null) {
            return str.equals("CHAT_SUGGESTION") ? "community_chat_suggestions" : str.equals("EDIT") ? "community_channel_editor" : "community_chat_creation";
        }
        C24750yX.A0O("channelEditingVersion");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (getChildFragmentManager().A0T() <= 0) {
            return false;
        }
        getChildFragmentManager().A0v();
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        B4E b4e;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (!(fragment instanceof B4E) || (b4e = (B4E) fragment) == null) {
            return;
        }
        b4e.A01 = new C28073DKs(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1850285692);
        this.A02 = AbstractC22360AkL.A0Q(this);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        frameLayoutA0K.setId(A0i);
        AbstractC22363AkO.A0z(frameLayoutA0K);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        frameLayoutA0K.addView(lithoView);
        C0DX.A08(-759675368, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        if (this.A0F == null) {
            A03(null, this);
        }
        String str2 = this.A0F;
        if (str2 == null) {
            str = "channelName";
        } else {
            bundle.putString("channel_name", str2);
            String str3 = this.A0D;
            if (str3 != null) {
                bundle.putString("channel_description", str3);
                bundle.putParcelable("channel_category", this.A07);
                bundle.putBoolean("is_request_to_join_selected", this.A0O);
                bundle.putString("ARG_CHANNEL_CREATION_EMOJI", this.A0B);
                bundle.putIntArray("ARG_CHANNEL_CREATION_GRADIENT", AbstractC12100Xa.A18(this.A09));
                return;
            }
            str = "channelDescription";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:187:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        long j;
        boolean zA0F;
        long j2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C26709CiI c26709CiI = (C26709CiI) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_channeleditingcontent_ChannelEditingContentInterfaceSpec", "All", new Object[]{requireContext(), Boolean.valueOf(C18O.A1W(this.A03, EnumC25891CIl.A03))});
        CR4 cr4 = new CR4();
        cr4.A00 = c26709CiI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0W = cr4;
        Context contextRequireContext = requireContext();
        boolean z = this.A0Q;
        DLR dlr = this.A0g;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            C26710CiJ c26710CiJ = (C26710CiJ) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_channeleditingoperation_ChannelEditingOperationInterfaceSpec", "All", new Object[]{contextRequireContext, Boolean.valueOf(z), dlr, viewLifecycleOwner, fbUserSession});
            CXr cXr = new CXr();
            cXr.A00 = c26710CiJ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A04 = cXr;
            cXr.A01(A01(this), this.A0J);
            this.A01 = AbstractC44921yC.A00(view);
            if (A0A(this) || A09(this)) {
                this.mFragmentManager.A1M(new DG6(this, 2), getViewLifecycleOwner(), "emoji_selection_request_key");
            }
            if (A0B(this)) {
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 82579);
                    if (this.A0A != null) {
                        C29046Dm8.A00(c273418wA02, this, AbstractC22356AkH.A13(getViewLifecycleOwner()), 23);
                    }
                }
                str = "fbUserSession";
            } else if (this.A0A != null && this.A03 == EnumC25891CIl.A02) {
                long j3 = requireArguments().getLong("channel_category_id", -1L);
                if (this.A05 != null || j3 != -1) {
                    AbstractC42681u7.A02(null, null, new C29047Dm9(this, bundle, null, 3, j3), AbstractC22356AkH.A13(getViewLifecycleOwner()), 3);
                }
            }
            CXr cXr2 = this.A04;
            if (cXr2 == null) {
                str = "channelEditingOperationInterface";
            } else {
                String strA01 = A01(this);
                ThreadKey threadKey = this.A05;
                String strValueOf = String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
                String str2 = this.A0G;
                Long l = this.A0A;
                String str3 = this.A0K;
                String str4 = this.A0L;
                C27823D8a c27823D8a = cXr2.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c27823D8a.A08;
                c1ye.A05("messaging.communitymessaging.channeleditingoperation.ChannelEditingOperationInterfaceSpec", "logImpression");
                try {
                    if (strA01.equals("create_chat") && C27823D8a.A00(c27823D8a)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation", "logImpression");
                        try {
                            try {
                                AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(l), str2, null, null, str4, "chat_creation_sheet", "chat_creation_sheet_rendered", str3, null, null));
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                                c1ye.A00();
                                if (this.A0R) {
                                }
                            } finally {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } else {
                        if (strA01.equals("suggest_chat") && C27823D8a.A01(c27823D8a)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation", "logImpression");
                            try {
                                try {
                                    AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(l), str2, strValueOf, null, null, "chat_suggestion_bottom_sheet", "chat_suggestion_bottom_sheet_rendered", null, null, null));
                                    if (zA0F) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        }
                        c1ye.A00();
                        if (this.A0R) {
                            return;
                        }
                        DAX dax = (DAX) C272118f.A01(83060);
                        if (this.A00 != null) {
                            String strValueOf2 = String.valueOf(this.A0A);
                            String str5 = this.A0G;
                            String str6 = this.A0K;
                            String str7 = this.A0E;
                            if (str7 != null) {
                                dax.A0A(strValueOf2, str5, str6, str7.equals("CHAT_SUGGESTION") ? "chat_suggestion_bottom_sheet" : "chat_creation_sheet");
                                return;
                            }
                            str = "channelEditingVersion";
                        } else {
                            str = "fbUserSession";
                        }
                    }
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
