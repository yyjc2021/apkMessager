package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannedString;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.primitive.textinput.TextInputView;
import com.facebook.push.constants.PushProperty;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.ended.gen.EndedModel;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.rtc.plugins.calllifecycle.logging.LoggingCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.missedcall.MissedCallLifecycle;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerTag;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.facebook.xapp.messaging.polls.model.PollVoter;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Am1 */
/* loaded from: classes6.dex */
public final class C22461Am1 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f932$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22461Am1(Object obj, int i) {
        super(2);
        this.f932$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0128 A[PHI: r5
      0x0128: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v16 java.lang.String) binds: [B:174:0x0123, B:176:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x026e A[PHI: r5
      0x026e: PHI (r5v15 java.lang.String) = (r5v4 java.lang.String), (r5v16 java.lang.String) binds: [B:178:0x012c, B:176:0x0126] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0295  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(CallModel callModel, EndedModel endedModel, MissedCallLifecycle missedCallLifecycle, HTN htn) throws NumberFormatException {
        int i;
        String strA0f;
        Integer num;
        C185368ng c185368ng;
        UserProfile userProfile;
        boolean z = false;
        if (((C40321pS) C273418w.A0D(((C78773lK) C273418w.A0D(missedCallLifecycle.A08)).A06)).A00().A02()) {
            CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC165607oQ.A0u(htn).A00(CryptoE2eeModel.class);
            AbstractC191478zr abstractC191478zrA00 = AbstractC176918Pr.A00(AbstractC165607oQ.A0u(htn));
            if (cryptoE2eeModel == null || cryptoE2eeModel.mode != 2 || abstractC191478zrA00.A00 != null) {
                String str = callModel.callContext.selfActorId;
                if (str == null || str.length() == 0) {
                    ThreadKey threadKeyA0N = abstractC191478zrA00.A00;
                    boolean z2 = threadKeyA0N == null && (cryptoE2eeModel == null || cryptoE2eeModel.mode != 2);
                    boolean zA0h = ThreadKey.A0h(threadKeyA0N);
                    if (endedModel != null && endedModel.reason == 4) {
                        z = true;
                    }
                    if (!zA0h || z || !C18N.A1X(C273418w.A09(missedCallLifecycle.A05), 36316598482578698L)) {
                        ArrayList arrayListA04 = null;
                        String str2 = null;
                        boolean z3 = false;
                        String str3 = null;
                        String str4 = "";
                        String str5 = C8R2.A01(callModel).userId;
                        C24750yX.A0B(str5);
                        long j = Long.parseLong(str5);
                        if (z2) {
                            String str6 = C8R2.A01(callModel).userId;
                            C24750yX.A0B(str6);
                            threadKeyA0N = ThreadKey.A0N(Long.parseLong(str6), AbstractC76803hP.A01(missedCallLifecycle.A02));
                        }
                        String strA00 = zA0h ? "multiway_join_ongoing_missed_notif" : ECE.A00(74);
                        long jA00 = C273418w.A00(missedCallLifecycle.A04);
                        CallParticipant callParticipant = callModel.selfParticipant;
                        String strA03 = null;
                        String str7 = callParticipant != null ? callParticipant.representativeId : null;
                        String str8 = (callParticipant == null || (userProfile = callParticipant.userProfile) == null) ? null : userProfile.name;
                        if (zA0h) {
                            if ((abstractC191478zrA00 instanceof C185368ng) && (c185368ng = (C185368ng) abstractC191478zrA00) != null) {
                                strA03 = ((C8BU) C273418w.A0D(missedCallLifecycle.A07)).A03(missedCallLifecycle.A02, c185368ng.A00);
                            }
                            str2 = strA03;
                            str3 = callModel.sharedCallId;
                            z3 = z;
                            arrayListA04 = C8R2.A04(callModel);
                        } else {
                            String str9 = C8R2.A01(callModel).userProfile.name;
                            if (str9 == null) {
                                str9 = "";
                            }
                            str4 = str9;
                        }
                        C8KX c8kx = (C8KX) C273418w.A0D(missedCallLifecycle.A06);
                        if (zA0h) {
                            str4 = str2;
                            if (str2 != null) {
                                String string = str4.length() != 0 ? str4 : c8kx.A00.getString(2132032211);
                                C24750yX.A0F(string);
                                Context context = c8kx.A00;
                                String strA0q = AbstractC22360AkL.A0q(context);
                                C24750yX.A0C(strA0q);
                                if (!zA0h) {
                                    if (str != null && str.length() != 0) {
                                        strA0f = (str8 == null || str8.length() == 0) ? context.getString(2132030036) : C18O.A0f(context, str8, 2132030035);
                                    } else if (str4 == null || str4.length() == 0) {
                                        i = 2132032210;
                                        strA0f = C18O.A0f(context, strA0q, i);
                                    } else {
                                        strA0f = C18O.A0f(context, str4, 2132035496);
                                    }
                                    C24750yX.A0F(strA0f);
                                    if (zA0h) {
                                    }
                                    boolean zA1T = AnonymousClass001.A1T(str7);
                                    String strValueOf = String.valueOf(j);
                                    C4MI c4mi = new C4MI();
                                    if (threadKeyA0N == null) {
                                    }
                                } else if (z3) {
                                    strA0f = context.getString(2132032213);
                                    C24750yX.A0F(strA0f);
                                    Integer num2 = zA0h ? z3 ? C0RG.A01 : C0RG.A0C : C0RG.A00;
                                    boolean zA1T2 = AnonymousClass001.A1T(str7);
                                    String strValueOf2 = String.valueOf(j);
                                    C4MI c4mi2 = new C4MI();
                                    if (threadKeyA0N == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    MissedCallNotification missedCallNotification = new MissedCallNotification(MessengerAccountType.A0A, threadKeyA0N, c4mi2, null, num2, string, strA0f, strValueOf2, str7, str7, str8, null, str3, strA00, arrayListA04, jA00, zA1T2);
                                    C45E c45e = (C45E) AbstractC93754aD.A0l(66317);
                                    c45e.BmP(missedCallNotification);
                                    if (threadKeyA0N.A12() && (num = missedCallNotification.A04) == C0RG.A00) {
                                        AnonymousClass535 anonymousClass535 = (AnonymousClass535) C272118f.A01(83289);
                                        C4MI c4mi3 = new C4MI();
                                        c4mi3.A05();
                                        MissedCallNotification missedCallNotification2 = new MissedCallNotification(missedCallNotification.A01, threadKeyA0N, c4mi3, new PushProperty(EnumC110885Ia.A03, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, 0L, 0L, false), num, missedCallNotification.A0D, missedCallNotification.A0C, missedCallNotification.A07, missedCallNotification.A0B, missedCallNotification.A08, missedCallNotification.A09, missedCallNotification.A06, missedCallNotification.A0A, missedCallNotification.A05, missedCallNotification.A0E, missedCallNotification.A00, missedCallNotification.A0F);
                                        if (anonymousClass535.A03(c8kx.A01, missedCallNotification2) && C18N.A1X(C1CO.A08(), 36314743059587867L)) {
                                            c45e.BmP(missedCallNotification2);
                                        }
                                    }
                                } else {
                                    i = 2132032212;
                                    strA0f = C18O.A0f(context, strA0q, i);
                                    C24750yX.A0F(strA0f);
                                    if (zA0h) {
                                    }
                                    boolean zA1T22 = AnonymousClass001.A1T(str7);
                                    String strValueOf22 = String.valueOf(j);
                                    C4MI c4mi22 = new C4MI();
                                    if (threadKeyA0N == null) {
                                    }
                                }
                            }
                        }
                    }
                } else {
                    C273418w.A0G(missedCallLifecycle.A03);
                    C1BN.A0A();
                    if (!C18N.A1X(C1CO.A08(), 36313570533645685L)) {
                    }
                }
            }
        } else {
            C78343kV.A03.A05("MissedCallLifecycle", "Skipping showing missed call notification due to notification preferences", new Object[0]);
        }
        Function0 function0 = missedCallLifecycle.A01;
        if (function0 != null) {
            function0.invoke();
        }
        missedCallLifecycle.A01 = null;
        missedCallLifecycle.A00 = null;
        return C0Es.A00;
    }

    public static Object A01(Object obj, Object obj2, C22461Am1 c22461Am1) {
        Sticker sticker = (Sticker) obj2;
        int iA06 = AbstractC22360AkL.A06(obj, sticker);
        GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) c22461Am1.A00;
        ThreadKey threadKey = generatedStickersSearchFragment.A03;
        if (threadKey != null) {
            D3A d3a = (D3A) C273418w.A0D(generatedStickersSearchFragment.A0I);
            if (generatedStickersSearchFragment.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            String str = generatedStickersSearchFragment.A08;
            if (str == null) {
                str = "";
            }
            C24750yX.A0G(str, 4);
            String str2 = sticker.A0D;
            Set set = d3a.A02;
            if (!set.contains(str2)) {
                set.add(str2);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d3a.A00), AbstractC36434HSp.A00(22));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("creation_session_id", str);
                    c62112rgA0A.A5q(CO5.A03, "send_source");
                    c62112rgA0A.A6X("absolute_position", C18N.A0l(iA06));
                    c62112rgA0A.A0E("is_download");
                    if (threadKey.A15()) {
                        str2 = ConstantsKt.CAMERA_ID_FRONT;
                    }
                    c62112rgA0A.A7f("item_id", str2);
                    c62112rgA0A.A5q(EnumC198459Zb.PAIR_AI_GENERATED, "sticker_type");
                    EnumC77263iL enumC77263iL = null;
                    if (threadKey.A12()) {
                        enumC77263iL = EnumC77263iL.A03;
                    } else if (threadKey.A11()) {
                        enumC77263iL = EnumC77263iL.A02;
                    }
                    AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A);
                    c62112rgA0A.Beo();
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, Object obj2, C22461Am1 c22461Am1) {
        C41681s6 c41681s6 = (C41681s6) obj2;
        String str = (String) obj;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, str);
        String strA00 = Cg0.A00(str);
        GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) c22461Am1.A00;
        if (strA00 == null) {
            C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
            if (c27615Cyf != null) {
                c27615Cyf.A07 = "";
                c27615Cyf.A02(zA0Q);
                return C0Es.A00;
            }
            C24750yX.A0O("viewData");
            throw C0RU.createAndThrow();
        }
        if (((C146606sq) C273418w.A0D(generatedStickersSearchFragment.A0H)).A02()) {
            C27615Cyf c27615Cyf2 = generatedStickersSearchFragment.A05;
            if (c27615Cyf2 != null) {
                c27615Cyf2.A01(strA00);
                return C0Es.A00;
            }
            C24750yX.A0O("viewData");
            throw C0RU.createAndThrow();
        }
        C27615Cyf c27615Cyf3 = generatedStickersSearchFragment.A05;
        if (c27615Cyf3 != null) {
            c27615Cyf3.A02(false);
            ScheduledFuture scheduledFuture = generatedStickersSearchFragment.A09;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(zA0Q);
            }
            ScheduledExecutorService scheduledExecutorServiceA0z = AbstractC93754aD.A0z(generatedStickersSearchFragment.A0J);
            RunnableC28837Dha runnableC28837Dha = new RunnableC28837Dha(c41681s6, generatedStickersSearchFragment, str);
            C273418w.A0D(generatedStickersSearchFragment.A0H);
            generatedStickersSearchFragment.A09 = scheduledExecutorServiceA0z.schedule(runnableC28837Dha, 200L, TimeUnit.MILLISECONDS);
            return C0Es.A00;
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x000f A[PHI: r0
      0x000f: PHI (r0v68 kotlin.jvm.functions.Function1) = (r0v54 kotlin.jvm.functions.Function1), (r0v61 kotlin.jvm.functions.Function1), (r0v72 kotlin.jvm.functions.Function1) binds: [B:90:0x009a, B:86:0x0071, B:76:0x0005] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj, Object obj2, C22461Am1 c22461Am1, int i) {
        Function0 c187728sQ;
        CH3 ch3;
        Context context;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        boolean zA1Y;
        C0X0 childFragmentManager;
        LifecycleOwner viewLifecycleOwner;
        C6XG c6xg;
        C22405Al5 c22405Al5;
        Function1 function1;
        switch (i) {
            case 24:
                final Function1 function12 = (Function1) obj2;
                ((EglRenderer) c22461Am1.A00).addFrameListener(new EglRenderer.FrameListener() { // from class: X.DW9
                    @Override // com.facebook.wearable.common.comms.rtc.hera.video.core.EglRenderer.FrameListener
                    public final /* synthetic */ void onFrame(Bitmap bitmap) {
                        function12.invoke(bitmap);
                    }
                }, AbstractC22360AkL.A01(obj, function12));
                return C0Es.A00;
            case 25:
                Chronometer chronometer = (Chronometer) obj;
                C25275Btc c25275Btc = (C25275Btc) A04(chronometer, c22461Am1);
                chronometer.setBase(c25275Btc.A02);
                if (c25275Btc.A03) {
                    chronometer.start();
                }
                c187728sQ = C29675DwU.A00(chronometer, 5);
                return new C2K7(c187728sQ);
            case 26:
                C24750yX.A0I(obj2, obj);
                CVk cVk = (CVk) c22461Am1.A00;
                cVk.A07 = (C46117Lql) obj2;
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (ecs == null || C18N.A04(ecs) <= 0) {
                    return CH4.A00;
                }
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it = c066307bA14.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    long jA07 = AbstractC22353AkE.A07(ecs, iA03, 0);
                    long jA0A = AbstractC22358AkJ.A0A(ecs, iA03);
                    long j = ecs.mResultSet.getLong(iA03, 2);
                    long j2 = ecs.mResultSet.getLong(iA03, 3);
                    String strA0q = AbstractC22357AkI.A0q(ecs, iA03);
                    String strA0r = AbstractC22357AkI.A0r(ecs, iA03);
                    PollVoter pollVoter = new PollVoter();
                    pollVoter.A00 = j;
                    pollVoter.A04 = strA0q;
                    pollVoter.A01 = jA0A;
                    pollVoter.A02 = jA07;
                    pollVoter.A05 = strA0r;
                    pollVoter.A03 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) pollVoter);
                }
                ImmutableList immutableListA01 = C1C4.A01(builder);
                if (cVk.A07.A02) {
                    CH2 ch2 = new CH2();
                    ch2.A00 = immutableListA01;
                    ch3 = ch2;
                } else {
                    CH3 ch32 = new CH3();
                    ch32.A00 = immutableListA01;
                    ch3 = ch32;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ch3;
            case 27:
                BQA bqa = (BQA) obj;
                C24750yX.A0G(bqa, 1);
                String str = bqa.A03;
                C24306Bdf c24306Bdf = (C24306Bdf) c22461Am1.A00;
                Function1 function13 = c24306Bdf.A01;
                Function1 function14 = c24306Bdf.A02;
                C24750yX.A0J(function13, function14);
                C24928Bnh c24928Bnh = new C24928Bnh();
                c24928Bnh.A00 = bqa;
                c24928Bnh.A01 = function13;
                c24928Bnh.A02 = function14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC138016dJ.A01(c24928Bnh, str);
                return c24928Bnh;
            case 28:
                String str2 = (String) obj2;
                String str3 = (String) obj;
                C24750yX.A0I(str2, str3);
                return ((C0C9) AbstractC165617oR.A0o(c22461Am1.A00)).A04(null, str2, str3, false);
            case 29:
                return A06(obj2, c22461Am1);
            case 30:
                Emoji emoji = (Emoji) obj;
                C24655BjI c24655BjI = (C24655BjI) A04(emoji, c22461Am1);
                return new C25053Bpi(c24655BjI.A01, emoji, c24655BjI.A03, null, c24655BjI.A00, c24655BjI.A02.CsH(C0RG.A01), c24655BjI.A05);
            case 31:
                StickerTag stickerTag = (StickerTag) obj;
                C24840BmH c24840BmH = (C24840BmH) A04(stickerTag, c22461Am1);
                InterfaceC22548AnS interfaceC22548AnS = c24840BmH.A06;
                Function2 function2 = c24840BmH.A0A;
                C24750yX.A0J(interfaceC22548AnS, function2);
                C24307Bdg c24307Bdg = new C24307Bdg();
                c24307Bdg.A00 = stickerTag;
                c24307Bdg.A01 = interfaceC22548AnS;
                c24307Bdg.A02 = function2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24307Bdg;
            case 32:
                context = (Context) obj2;
                C24750yX.A0G(context, 0);
                AbstractC272018e.A05(83302);
                C24861Bmc c24861Bmc = (C24861Bmc) c22461Am1.A00;
                fbUserSession = c24861Bmc.A08;
                threadKey = c24861Bmc.A09;
                zA1Y = AbstractC22359AkK.A1Y(c24861Bmc.A0H);
                Fragment fragment = c24861Bmc.A07;
                childFragmentManager = fragment.getChildFragmentManager();
                viewLifecycleOwner = fragment.getViewLifecycleOwner();
                c22405Al5 = new C22405Al5(c24861Bmc, 0);
                c6xg = null;
                D1E.A00(context, childFragmentManager, viewLifecycleOwner, fbUserSession, threadKey, c6xg, c22405Al5, zA1Y);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(obj2, 0);
                function1 = ((C24861Bmc) c22461Am1.A00).A0L;
                function1.invoke(obj2);
                return C0Es.A00;
            case 34:
                C24750yX.A0G(obj2, 0);
                function1 = (Function1) c22461Am1.A00;
                if (function1 != null) {
                    function1.invoke(obj2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                C25259BtF c25259BtF = (C25259BtF) A04(lottieAnimationView, c22461Am1);
                lottieAnimationView.setImageDrawable(c25259BtF.A02);
                lottieAnimationView.A07(-1);
                lottieAnimationView.A09(c25259BtF.A03.toString());
                lottieAnimationView.A05();
                lottieAnimationView.A01 = new DH5(c25259BtF, 2);
                c187728sQ = new C187248rS(lottieAnimationView, 12);
                return new C2K7(c187728sQ);
            case 36:
                C24750yX.A0G(obj2, 0);
                function1 = ((C24856BmX) c22461Am1.A00).A0A;
                if (function1 != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24750yX.A0G(obj2, 0);
                function1 = ((C24856BmX) c22461Am1.A00).A0B;
                if (function1 != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                context = (Context) obj2;
                C24750yX.A0G(context, 0);
                AbstractC272018e.A05(83302);
                C25237Bso c25237Bso = (C25237Bso) c22461Am1.A00;
                fbUserSession = c25237Bso.A05;
                threadKey = c25237Bso.A09;
                zA1Y = AbstractC22359AkK.A1Y(c25237Bso.A0R);
                Fragment fragment2 = c25237Bso.A04;
                childFragmentManager = null;
                if (fragment2 != null) {
                    childFragmentManager = fragment2.getChildFragmentManager();
                    viewLifecycleOwner = fragment2.getViewLifecycleOwner();
                } else {
                    viewLifecycleOwner = null;
                }
                c6xg = c25237Bso.A0Q;
                c22405Al5 = new C22405Al5(c25237Bso, 37);
                D1E.A00(context, childFragmentManager, viewLifecycleOwner, fbUserSession, threadKey, c6xg, c22405Al5, zA1Y);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            default:
                C24750yX.A0G(obj2, 0);
                function1 = ((C25237Bso) c22461Am1.A00).A0X;
                function1.invoke(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return A02(obj, obj2, c22461Am1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A01(obj, obj2, c22461Am1);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C59272TlG) c22461Am1.A00).BPd();
                return C0Es.A00;
            case 44:
                ((C59272TlG) c22461Am1.A00).BeZ();
                return C0Es.A00;
            case 45:
                ((C59272TlG) c22461Am1.A00).Bqq();
                return C0Es.A00;
            case 46:
                return A05(obj2, c22461Am1);
            case 47:
                RelativeLayout relativeLayout = (RelativeLayout) obj;
                ((C196659Ok) A04(relativeLayout, c22461Am1)).A00.A01(relativeLayout);
                c187728sQ = new C187728sQ(relativeLayout, 3);
                return new C2K7(c187728sQ);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                long jA072 = AnonymousClass001.A07(obj2);
                boolean zA1U = AnonymousClass001.A1U(obj);
                Set set = (Set) AbstractC22352AkD.A0n(c22461Am1.A00);
                Long lValueOf = Long.valueOf(jA072);
                if (zA1U) {
                    set.add(lValueOf);
                } else {
                    set.remove(lValueOf);
                }
                return C0Es.A00;
            case 49:
                return A08(obj, c22461Am1);
        }
    }

    @NeverInline
    public static Object A04(Object obj, C22461Am1 c22461Am1) {
        C24750yX.A0G(obj, 1);
        return c22461Am1.A00;
    }

    public static Object A05(Object obj, C22461Am1 c22461Am1) {
        C479229a c479229a = (C479229a) obj;
        C24750yX.A0G(c479229a, 0);
        C44301x5 c44301x5 = new C44301x5();
        C41681s6 c41681s6 = c479229a.A06;
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C24895BnA c24895BnA = (C24895BnA) c22461Am1.A00;
        c2goA00.A2P(c24895BnA.A01);
        float f = c24895BnA.A00;
        c2goA00.A0k(f);
        C2GM c2gmA2N = c2goA00.A2N();
        int i = AbstractC44311x6.A00;
        c2gmA2N.measure(c41681s6, i, i, c44301x5);
        float f2 = c44301x5.A01;
        float f3 = c44301x5.A00;
        float f4 = -((f2 - (f2 * f)) / 2.0f);
        float f5 = -((f3 - (f3 * f)) / 2.0f);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A0C;
        C29X c29xA0R = AbstractC165637oT.A0R(C61682qx.A00(C61682qx.A00(null, C0RG.A00, 0, ((int) r5) | 9221401712017801216L), num, 0, ((int) r8) | 9221401712017801216L), num, 2, false);
        C41681s6 c41681s6AgU = c479229a.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        C2GO c2goA0e = AbstractC165607oQ.A0e(c2gmA2N, c2h4A0V.A00);
        AbstractC49322Fi.A00(c2goA0e, C61682qx.A00(C61682qx.A00(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), num, 1, ((int) f4) | 9221401712017801216L), C0RG.A0N, 1, ((int) f5) | 9221401712017801216L));
        return AbstractC165617oR.A0J(c2goA0e.A2N(), c41681s6AgU, c2h4A0V, c29xA0R);
    }

    public static Object A06(Object obj, C22461Am1 c22461Am1) {
        C479229a c479229a = (C479229a) obj;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        C2SW c2sw = new C2SW();
        c2sw.A01 = 1;
        AbstractC22358AkJ.A1L(c2sw, new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false), c2SdA05);
        AbstractC22352AkD.A1I(c41681s6);
        C25600BzE c25600BzE = new C25600BzE();
        c25600BzE.A00 = fbUserSessionA0G;
        C24159BbI c24159BbI = (C24159BbI) c22461Am1.A00;
        C9A9 c9a9 = c24159BbI.A00;
        c25600BzE.A01 = c9a9;
        List<C27318CsY> list = c24159BbI.A01;
        c25600BzE.A02 = list;
        c2SdA05.A2W(c25600BzE);
        c2SdA05.A2a(true);
        int i = 0;
        if (!list.isEmpty()) {
            C27318CsY c27318CsY = (C27318CsY) list.get(0);
            C18P.A1I(c27318CsY, c9a9);
            C24160BbJ c24160BbJ = new C24160BbJ();
            c24160BbJ.A01 = c27318CsY;
            c24160BbJ.A00 = c9a9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C44301x5 c44301x5 = new C44301x5();
            AbstractC22360AkL.A1E(c24160BbJ, c41681s6, c44301x5, 0);
            i = c44301x5.A01;
        }
        for (C27318CsY c27318CsY2 : list) {
            C18P.A1I(c27318CsY2, c9a9);
            C24160BbJ c24160BbJ2 = new C24160BbJ();
            c24160BbJ2.A01 = c27318CsY2;
            c24160BbJ2.A00 = c9a9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C44301x5 c44301x52 = new C44301x5();
            AbstractC22360AkL.A1E(c24160BbJ2, c41681s6, c44301x52, 0);
            int i2 = c44301x52.A01;
            if (i < i2) {
                i = i2;
            }
        }
        c2SdA05.A1J(i);
        return c2SdA05.A2N();
    }

    public static Object A07(Object obj, C22461Am1 c22461Am1) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean bool2 = (Boolean) obj;
        C27372Ctf c27372Ctf = (C27372Ctf) c22461Am1.A00;
        if (!c27372Ctf.A03 || (bool = c27372Ctf.A01) == null || C24750yX.areEqual(bool2, bool)) {
            if (bool2 != null && c27372Ctf.A03) {
                c27372Ctf.A03 = false;
            }
            InterfaceC880948m interfaceC880948m = c27372Ctf.A02;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            c27372Ctf.A02 = null;
            C0WC c0wc = c27372Ctf.A05;
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                Boolean bool3 = c27372Ctf.A01;
                zBooleanValue = bool3 != null ? bool3.booleanValue() : c27372Ctf.A09;
            }
            AbstractC22355AkG.A1W(c0wc, zBooleanValue);
            c27372Ctf.A00 = bool2;
            C78333kU.A00.A04("SessionAudioStateProvider", AnonymousClass001.A0Z(bool2, "rsys bot audio state update: ", AnonymousClass001.A0k()), null);
        }
        return C0Es.A00;
    }

    public static Object A08(Object obj, C22461Am1 c22461Am1) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
        BtT btT = (BtT) A04(lottieAnimationView, c22461Am1);
        lottieAnimationView.setAlpha(btT.A00);
        int i = btT.A01;
        if (i != 0) {
            lottieAnimationView.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        } else {
            lottieAnimationView.setColorFilter((ColorFilter) null);
        }
        lottieAnimationView.A07(-1);
        String str = btT.A05;
        if (str != null) {
            LottieAnimationView.A02(lottieAnimationView, AbstractC54061QnR.A04(new ByteArrayInputStream(str.getBytes()), btT.A04));
        } else {
            String str2 = btT.A03;
            if (str2 != null) {
                lottieAnimationView.A09(str2);
            }
        }
        lottieAnimationView.A01 = new DH5(btT, 3);
        lottieAnimationView.A05();
        return new C2K7(new C187728sQ(lottieAnimationView, 35));
    }

    @NeverInline
    private final void A09(String str, String str2) {
        if (str != null) {
            C0WC c0wc = ((C27333Csr) this.A00).A01;
            C23894BPw c23894BPw = new C23894BPw();
            c23894BPw.A00 = str;
            c23894BPw.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22356AkH.A1U(c0wc, c23894BPw);
        }
    }

    private final void A0A(ArrayList arrayList) {
        Object next;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str = ((CallParticipant) next).userId;
                if (str != null && !str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                    break;
                }
            }
            CallParticipant callParticipant = (CallParticipant) next;
            if (callParticipant != null) {
                String str2 = callParticipant.userId;
                UserProfile userProfile = callParticipant.userProfile;
                String str3 = userProfile != null ? userProfile.name : null;
                if (str2 != null) {
                    C0WC c0wc = ((C27333Csr) this.A00).A00;
                    C23894BPw c23894BPw = new C23894BPw();
                    c23894BPw.A00 = str2;
                    c23894BPw.A01 = str3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22356AkH.A1U(c0wc, c23894BPw);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Function0 c22688Apo;
        int iIntValue;
        String str;
        InterfaceC30132E9s interfaceC30132E9s;
        int i;
        int i2;
        ViewGroup viewGroup;
        ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU;
        CharSequence charSequenceFilter;
        int iIntValue2;
        Object obj3;
        Object obj4 = obj2;
        int i3 = this.f932$t;
        switch (i3) {
            case 0:
                View view = (View) obj4;
                C24750yX.A0G(view, 1);
                View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b11c0);
                String str2 = ((C25256BtC) this.A00).A02;
                if (str2 != null && viewFindViewById != null) {
                    viewFindViewById.setContentDescription(str2);
                    viewFindViewById.setImportantForAccessibility(0);
                }
                i2 = 22;
                obj3 = viewFindViewById;
                c22688Apo = new C22464Am4(obj3, i2);
                return new C2K7(c22688Apo);
            case 1:
                C120955my c120955my = (C120955my) obj;
                Map.Entry entry = (Map.Entry) obj4;
                boolean zA0V = C24750yX.A0V(c120955my, entry);
                String strA0j = AnonymousClass001.A0j(entry);
                String strA0i = AnonymousClass001.A0i(entry);
                C29Y c29y = C29X.A02;
                new HKA(null, c120955my, strA0j, strA0i, 3);
                C24750yX.A0G(C0RG.A03, zA0V ? 1 : 0);
                new C2H4(c120955my.A00, AnonymousClass001.A0t());
                throw AnonymousClass001.A0R("colorScheme");
            case 2:
                EditText editText = (EditText) obj4;
                C24750yX.A0G(editText, 1);
                C03G c03g = new C03G();
                Integer num = ((C22893AtQ) this.A00).A0K;
                if (num != null && (iIntValue2 = num.intValue()) > -1) {
                    c03g.element = new InputFilter.LengthFilter(iIntValue2);
                    InputFilter[] filters = editText.getFilters();
                    C24750yX.A0C(filters);
                    Object obj5 = c03g.element;
                    int length = filters.length;
                    Object[] objArrCopyOf = Arrays.copyOf(filters, length + 1);
                    objArrCopyOf[length] = obj5;
                    editText.setFilters((InputFilter[]) objArrCopyOf);
                }
                InputFilter inputFilter = (InputFilter) c03g.element;
                if (inputFilter != null && (charSequenceFilter = inputFilter.filter(editText.getText(), 0, editText.getText().length(), new SpannedString(""), 0, 0)) != null && !charSequenceFilter.equals(editText.getText())) {
                    editText.setText(charSequenceFilter);
                }
                i = 5;
                viewOnAttachStateChangeListenerC54165QxU = c03g;
                viewGroup = editText;
                c22688Apo = new C22688Apo(i, viewOnAttachStateChangeListenerC54165QxU, viewGroup);
                return new C2K7(c22688Apo);
            case 3:
                View view2 = (View) obj4;
                C24750yX.A0G(view2, 1);
                View.OnFocusChangeListener onFocusChangeListener = view2.getOnFocusChangeListener();
                ViewOnFocusChangeListenerC22900AtY viewOnFocusChangeListenerC22900AtY = onFocusChangeListener instanceof ViewOnFocusChangeListenerC22900AtY ? (ViewOnFocusChangeListenerC22900AtY) onFocusChangeListener : 0;
                C03G c03g2 = new C03G();
                if (viewOnFocusChangeListenerC22900AtY != 0) {
                    C22893AtQ c22893AtQ = (C22893AtQ) this.A00;
                    if (c22893AtQ.A0O != null || c22893AtQ.A0P != null) {
                        DFK dfk = new DFK(c22893AtQ, 3);
                        c03g2.element = dfk;
                        viewOnFocusChangeListenerC22900AtY.A00.add(dfk);
                    }
                }
                i = 6;
                viewOnAttachStateChangeListenerC54165QxU = c03g2;
                viewGroup = viewOnFocusChangeListenerC22900AtY;
                c22688Apo = new C22688Apo(i, viewOnAttachStateChangeListenerC54165QxU, viewGroup);
                return new C2K7(c22688Apo);
            case 4:
                TextView textView = (TextView) obj4;
                C24750yX.A0G(textView, 1);
                C22893AtQ c22893AtQ2 = (C22893AtQ) this.A00;
                textView.setOnEditorActionListener(c22893AtQ2.A02 != null ? new C42274K1f(c22893AtQ2, 5) : null);
                c22688Apo = C22918Atq.A00;
                return new C2K7(c22688Apo);
            case 5:
                TextView textView2 = (TextView) obj4;
                C24750yX.A0G(textView2, 1);
                C03G c03g3 = new C03G();
                Function2 function2 = ((C22893AtQ) this.A00).A0R;
                if (function2 != null) {
                    c03g3.element = new DES(function2);
                    InputFilter[] filters2 = textView2.getFilters();
                    C24750yX.A0C(filters2);
                    Object obj6 = c03g3.element;
                    int length2 = filters2.length;
                    Object[] objArrCopyOf2 = Arrays.copyOf(filters2, length2 + 1);
                    objArrCopyOf2[length2] = obj6;
                    textView2.setFilters((InputFilter[]) objArrCopyOf2);
                }
                i = 7;
                viewOnAttachStateChangeListenerC54165QxU = c03g3;
                viewGroup = textView2;
                c22688Apo = new C22688Apo(i, viewOnAttachStateChangeListenerC54165QxU, viewGroup);
                return new C2K7(c22688Apo);
            case 6:
                C24750yX.A0G(obj4, 1);
                i2 = 26;
                obj3 = obj4;
                c22688Apo = new C22464Am4(obj3, i2);
                return new C2K7(c22688Apo);
            case 7:
                TextView textView3 = (TextView) obj4;
                C24750yX.A0G(textView3, 1);
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                CharSequence charSequence = c36894Hf4.A04;
                if (charSequence != null) {
                    textView3.setText(charSequence);
                    c36894Hf4.A04 = null;
                }
                return new C2K7(C22921Att.A00);
            case 8:
                TextInputView textInputView = (TextInputView) obj4;
                C24750yX.A0G(textInputView, 1);
                C36894Hf4 c36894Hf42 = (C36894Hf4) this.A00;
                c36894Hf42.A00 = textInputView.getKeyListener();
                C03R c03r = c36894Hf42.A06;
                Editable text = textInputView.getText();
                if (c03r != null) {
                    if (text != null) {
                        int iMin = Math.min(AbstractC22356AkH.A04(c03r), text.length());
                        textInputView.setSelection(Math.min(AbstractC22357AkI.A04(c03r), iMin), iMin);
                    }
                } else if (text != null) {
                    textInputView.setSelection(text.length());
                }
                if (!textInputView.isFocused() && AbstractC22922Atu.A00.A04(textInputView) && C22895AtT.A03(textInputView)) {
                    C22895AtT.A00(TextUtils.TruncateAt.END, c36894Hf42, textInputView);
                }
                i = 10;
                viewOnAttachStateChangeListenerC54165QxU = c36894Hf42;
                viewGroup = textInputView;
                c22688Apo = new C22688Apo(i, viewOnAttachStateChangeListenerC54165QxU, viewGroup);
                return new C2K7(c22688Apo);
            case 9:
                TextView textView4 = (TextView) obj4;
                C24750yX.A0G(textView4, 1);
                C22901AtZ c22901AtZ = ((C22893AtQ) this.A00).A04;
                if (c22901AtZ != null) {
                    textView4.setShadowLayer(c22901AtZ.A02, c22901AtZ.A00, c22901AtZ.A01, c22901AtZ.A03);
                }
                return new C2K7(C22910Ati.A00);
            case 10:
                ViewGroup viewGroup2 = (ViewGroup) obj4;
                ViewOnAttachStateChangeListenerC54165QxU viewOnAttachStateChangeListenerC54165QxU2 = (ViewOnAttachStateChangeListenerC54165QxU) A04(viewGroup2, this);
                viewOnAttachStateChangeListenerC54165QxU2.A04(viewGroup2);
                i = 12;
                viewOnAttachStateChangeListenerC54165QxU = viewOnAttachStateChangeListenerC54165QxU2;
                viewGroup = viewGroup2;
                c22688Apo = new C22688Apo(i, viewOnAttachStateChangeListenerC54165QxU, viewGroup);
                return new C2K7(c22688Apo);
            case 11:
                Boolean bool = (Boolean) obj4;
                C27372Ctf c27372Ctf = (C27372Ctf) this.A00;
                AbstractC22355AkG.A1W(c27372Ctf.A06, bool != null ? bool.booleanValue() : c27372Ctf.A0A);
                return C0Es.A00;
            case 12:
                return A07(obj4, this);
            case 13:
                A0A((ArrayList) obj4);
                return C0Es.A00;
            case 14:
                A09((String) obj, (String) obj4);
                return C0Es.A00;
            case 15:
                if (AbstractC22359AkK.A1Y(obj4)) {
                    ConnectFunnel.CProxy.markPoint(((D3V) this.A00).A05, 24, null);
                }
                return C0Es.A00;
            case 16:
                C24750yX.A0G(obj, 0);
                ((AtomicReference) this.A00).set(obj);
                return obj;
            case 17:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                C24750yX.A0G(obj4, 1);
                int[] iArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
                Object obj7 = this.A00;
                ArrayMap arrayMap = null;
                int i4 = 0;
                do {
                    int i5 = iArr[i4];
                    switch (i5) {
                        case 0:
                            C24750yX.A0G(obj7, 0);
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326176259660772L)) {
                                interfaceC30132E9s = C22569Ano.A00;
                                break;
                            } else {
                                interfaceC30132E9s = AbstractC204619nP.A00;
                                break;
                            }
                        case 1:
                            interfaceC30132E9s = C93E.A00;
                            break;
                        case 2:
                            interfaceC30132E9s = AbstractC22703Aq3.A00;
                            break;
                        case 3:
                            interfaceC30132E9s = AbstractC22704Aq4.A00;
                            break;
                        case 4:
                            interfaceC30132E9s = C93N.A00;
                            break;
                        case 5:
                            interfaceC30132E9s = C93I.A00;
                            break;
                        case 6:
                            interfaceC30132E9s = AbstractC22702Aq2.A00;
                            break;
                        case 7:
                            interfaceC30132E9s = C93K.A00;
                            break;
                        case 8:
                            interfaceC30132E9s = C93J.A00;
                            break;
                        case 9:
                            interfaceC30132E9s = C93M.A00;
                            break;
                        case 10:
                            interfaceC30132E9s = C93S.A00;
                            break;
                        case 11:
                            interfaceC30132E9s = AbstractC22706Aq6.A00;
                            break;
                        case 12:
                            interfaceC30132E9s = C93V.A00;
                            break;
                        case 13:
                            interfaceC30132E9s = C93P.A00;
                            break;
                        case 14:
                            interfaceC30132E9s = C93U.A00;
                            break;
                        case 15:
                            interfaceC30132E9s = C93Q.A00;
                            break;
                        default:
                            throw AbstractC22362AkN.A0v(i5);
                    }
                    Class clsBFS = interfaceC30132E9s.BFS();
                    Object objA00 = c80023nd.A00(clsBFS);
                    Object objClm = interfaceC30132E9s.Clm(objA00, obj4);
                    if (!C24750yX.areEqual(objA00, objClm)) {
                        if (arrayMap == null) {
                            arrayMap = new ArrayMap();
                        }
                        arrayMap.put(clsBFS, objClm);
                    }
                    i4++;
                } while (i4 < 16);
                if (arrayMap == null) {
                    return c80023nd;
                }
                LinkedHashMap linkedHashMapA05 = C05A.A05(c80023nd.A01, arrayMap);
                AbstractC186988qx abstractC186988qx = c80023nd.A00;
                C24750yX.A0G(linkedHashMapA05, 1);
                return new C80023nd(abstractC186988qx, linkedHashMapA05);
            case 18:
                ((C0BN) this.A00).element = C1GT.A00(AbstractC79973nY.A00, obj4, null);
                return AbstractC79973nY.A02;
            case 19:
                ((C174278Bu) ((LoggingCallLifecycle) this.A00).A02.A00.get()).A01().A00(AbstractC10760Rg.A0Z("call_state_change_to: ", C24750yX.areEqual(obj4, true) ? "video_call" : C24750yX.areEqual(obj4, false) ? "audio_call" : null));
                return C0Es.A00;
            case 20:
                Number number = (Number) obj4;
                if (number != null && ((iIntValue = number.intValue()) == 4 || iIntValue == 0)) {
                    MissedCallLifecycle missedCallLifecycle = (MissedCallLifecycle) this.A00;
                    C80113nm c80113nm = missedCallLifecycle.A00;
                    if (c80113nm != null) {
                        CallModel callModel = (CallModel) ((C80023nd) c80113nm.getState()).A00(CallModel.class);
                        if (callModel != null && callModel.initialDirection != 0) {
                            EndedModel endedModel = (EndedModel) ((C80023nd) c80113nm.getState()).A00(EndedModel.class);
                            if (endedModel != null && (str = c80113nm.A04) != null) {
                                C80113nm c80113nmA02 = missedCallLifecycle.A00;
                                if (c80113nmA02 == null) {
                                    c80113nmA02 = AbstractC79973nY.A02(str);
                                }
                                EndedModel endedModel2 = (EndedModel) ((C80023nd) c80113nmA02.getState()).A00(EndedModel.class);
                                if (endedModel2 != null) {
                                    if (endedModel2.wasConnected) {
                                        C78343kV.A03.A05("MissedCallLifecycle", "Skip showing missed call notification since call was connected", new Object[0]);
                                    } else {
                                        int i6 = endedModel2.reason;
                                        if (Integer.valueOf(i6) != null) {
                                            if (i6 == 1) {
                                                break;
                                            }
                                        }
                                    }
                                    C78343kV.A03.A05("MissedCallLifecycle", "Skip showing missed call notification due to EndCallReason", new Object[0]);
                                }
                            }
                            return A00(callModel, endedModel, missedCallLifecycle, c80113nm);
                        }
                    } else {
                        C78343kV.A03.A08("MissedCallLifecycle", "rpStore is null; not showing missed call notification", C18N.A1Z());
                    }
                    Function0 function0 = missedCallLifecycle.A01;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    missedCallLifecycle.A01 = null;
                    missedCallLifecycle.A00 = null;
                }
                return C0Es.A00;
            case 21:
                InterfaceC30094E8g interfaceC30094E8g = (InterfaceC30094E8g) this.A00;
                if (interfaceC30094E8g != null) {
                    interfaceC30094E8g.C39();
                }
                return C0Es.A00;
            case 22:
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj4;
                abstractC36482HUz.A04 = ((BtX) A04(abstractC36482HUz, this)).A03;
                c22688Apo = new C50888OgQ(abstractC36482HUz, 39);
                return new C2K7(c22688Apo);
            case 23:
                AbstractC36482HUz abstractC36482HUz2 = (AbstractC36482HUz) obj4;
                BtX btX = (BtX) A04(abstractC36482HUz2, this);
                C6J9 c6j9 = btX.A04;
                if (c6j9.A03.A2C) {
                    C6IC c6ic = btX.A05.A00;
                    if (c6ic != null) {
                        abstractC36482HUz2.A0T(btX.A01, btX.A02, btX.A03, c6j9, c6ic, btX.A06, btX.A07);
                    }
                } else {
                    abstractC36482HUz2.A0V(btX.A01, btX.A02, c6j9, btX.A06);
                }
                c22688Apo = new C22688Apo(36, abstractC36482HUz2, btX);
                return new C2K7(c22688Apo);
            default:
                return A03(obj4, obj, this, i3);
        }
    }
}
