package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.dsp.core.ColorData;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.chatheads.view.ChatHeadsFullView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.util.NotificationScope;
import com.facebook.privacy.e2ee.E2eeQplLogger;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.privacy.e2ee.genericimpl.backup.common.BackupException;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.JsonElement;

/* renamed from: X.RyX */
/* loaded from: classes11.dex */
public abstract class AbstractC56224RyX {
    public static double A00(float f, float f2) {
        return Math.sqrt((f * f) + (f2 * f2));
    }

    public static float A01(float f, float f2, float f3, float f4) {
        return (f * f2) + (f3 * f4);
    }

    public static float A02(float f, float f2, float f3, float f4) {
        return (f * f2) - (f3 * f4);
    }

    public static float A03(long j) {
        return Float.intBitsToFloat((int) (j & KeyPairVersion.UINT32MAX));
    }

    public static float A04(long j, long j2) {
        return Float.intBitsToFloat((int) (j & j2));
    }

    @NeverInline
    public static int A05() {
        if (Execution.getExecutionContext() != 0) {
            return Execution.getExecutionContext();
        }
        return 1;
    }

    public static int A06(int i, int i2) {
        return ((i - i2) ^ (-1)) >>> 31;
    }

    public static int A07(int i, int i2) {
        int i3 = i * i2;
        return i3 ^ (i3 << 16);
    }

    public static int A08(int i, int i2) {
        return Integer.bitCount((i - 1) & i2) * 2;
    }

    public static int A09(int i, int i2) {
        return 8 - (((i - i2) ^ (-1)) >>> 31);
    }

    public static int A0A(long j) {
        return (int) (j >> 32);
    }

    public static int A0B(C11000Sk c11000Sk) {
        long j = c11000Sk.A03;
        return (int) (j ^ (j >>> 32));
    }

    public static int A0C(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static int A0D(Collection collection, int i) {
        return i + collection.size();
    }

    public static int A0E(C0WC c0wc) {
        return ((SUM) c0wc.getValue()).compareTo(SUM.A07);
    }

    public static int A0F(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "rtc_voip";
        return i3;
    }

    public static int A0G(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "facebook_profile";
        return i3;
    }

    public static long A0H(float f) {
        return Float.floatToRawIntBits(f);
    }

    public static long A0I(int i) {
        return i << 32;
    }

    public static long A0J(int i, int i2) {
        return (i << 32) | (i2 & KeyPairVersion.UINT32MAX);
    }

    public static long A0K(int i, int i2) {
        return (i2 & KeyPairVersion.UINT32MAX) | (i << 32);
    }

    @NeverInline
    public static long A0L(long j) {
        return j & (j - 1);
    }

    public static long A0M(long j) {
        return (((-1) ^ j) << 7) & j;
    }

    public static long A0N(long j, int i) {
        return j & ((j ^ (-1)) << i);
    }

    public static long A0O(Object obj, Map map) {
        return AbstractC51127Okb.A01(AbstractC51127Okb.A07((JsonElement) C0NO.A0H(obj, map)));
    }

    public static long A0P(Object obj, Map map) {
        return ((Long) map.get(obj)).longValue();
    }

    public static SQLiteDatabase A0Q(AnonymousClass473 anonymousClass473) {
        return ((C197769Uu) C1C7.A04(anonymousClass473, 69418)).A00.get();
    }

    public static InterfaceC10960Sg A0R(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        ((Number) obj2).intValue();
        return interfaceC10960Sg;
    }

    public static ChatHeadCloseTargetView A0S(C56319S0n c56319S0n) {
        ChatHeadsFullView chatHeadsFullView = c56319S0n.A1G;
        C0CO.A02(chatHeadsFullView);
        ChatHeadCloseTargetView chatHeadCloseTargetView = chatHeadsFullView.A04;
        if (chatHeadCloseTargetView != null) {
            return chatHeadCloseTargetView;
        }
        ChatHeadCloseTargetView chatHeadCloseTargetView2 = (ChatHeadCloseTargetView) chatHeadsFullView.A0J.inflate();
        chatHeadsFullView.A04 = chatHeadCloseTargetView2;
        return chatHeadCloseTargetView2;
    }

    public static UB0 A0T(BubbleView bubbleView) {
        return (UB0) bubbleView.A0M.get(bubbleView.A07);
    }

    public static C06T A0U(Object obj, Object obj2) {
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        C06T.A00(c06tA02, obj, E2eeQplLogger.PRODUCT_USE_CASE_ANNOTATION);
        C06T.A00(c06tA02, obj2, "fbid");
        return c06tA02;
    }

    public static ColorData A0V(int i) {
        return new ColorData(i, i);
    }

    public static C36996Hgl A0W(float f) {
        return new C36996Hgl(f);
    }

    public static C58462jc A0X(TVv tVv) {
        InterfaceC36408HRi interfaceC36408HRi = tVv.A0J;
        Preconditions.checkNotNull(interfaceC36408HRi);
        return AbstractC34428GQz.A01(interfaceC36408HRi).A0w();
    }

    public static C139736gO A0Y(C56319S0n c56319S0n) {
        return (C139736gO) c56319S0n.A0h.get();
    }

    @NeverInline
    public static NotificationScope A0Z(L7B l7b, InterfaceC872544b interfaceC872544b, Object obj) {
        return MailboxFeature.listenForTaskCompletion(l7b, (MailboxFutureImpl) obj, interfaceC872544b);
    }

    public static C58532TMb A0a(String str, String str2) {
        return new C58532TMb(str, str2);
    }

    public static BackupException A0b(BackupException.BackupExceptionType backupExceptionType, String str) {
        return new BackupException(backupExceptionType, new Throwable(str));
    }

    public static SIQ A0c(AbstractC42536KBi abstractC42536KBi) {
        View view = abstractC42536KBi.A00;
        Preconditions.checkNotNull(view);
        return (SIQ) view;
    }

    public static C31732ErX A0d(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.actionbutton.ActionButtonInterfaceSpec", "getXappActionButton");
        c1ye.A00();
        return null;
    }

    public static Boolean A0e(Object obj, Object obj2) {
        return Boolean.valueOf(C24750yX.areEqual(obj, obj2));
    }

    public static Object A0f(List list) {
        return list.get(1);
    }

    public static Object A0g(Object[] objArr, int i, int i2) {
        return objArr[(i << 3) + i2];
    }

    public static String A0h(C1YE c1ye) {
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "createPrivacySettingsRowItem");
        return "createPrivacySettingsRowItem";
    }

    public static String A0i(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.actionbutton.ActionButtonInterfaceSpec", "getActionButton");
        return "getActionButton";
    }

    public static String A0j(C1YE c1ye) {
        c1ye.A02("messaging.notify.mutexapp.threadsettingsaction.MuteUnmuteAction");
        return "com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch";
    }

    public static String A0k(Throwable th) {
        return th.getMessage() != null ? th.getMessage() : "";
    }

    public static ByteBuffer A0l(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }

    public static ArrayList A0m(AbstractCollection abstractCollection) {
        return new ArrayList(abstractCollection.size());
    }

    public static void A0n(InterfaceC10960Sg interfaceC10960Sg, C11000Sk c11000Sk, Function0 function0) {
        interfaceC10960Sg.DCi();
        if (c11000Sk.A0W) {
            interfaceC10960Sg.ALC(function0);
        } else {
            interfaceC10960Sg.DK3();
        }
    }

    public static void A0o(InterfaceC10960Sg interfaceC10960Sg, C11000Sk c11000Sk, Function2 function2, int i) {
        Integer numValueOf = Integer.valueOf(i);
        C11000Sk.A0n(c11000Sk, numValueOf);
        interfaceC10960Sg.A8r(numValueOf, function2);
    }

    public static void A0p(C1SJ c1sj, FbUserSession fbUserSession, C56319S0n c56319S0n, String str) {
        c1sj.A0C(fbUserSession, str);
        ((C35221fa) c56319S0n.A0o.get()).A07("click_point", str);
    }

    public static void A0q(C2R7 c2r7, int i, int i2, boolean z) {
        c2r7.A0C("headcount", i);
        c2r7.A0G("popupspace_open", z);
        c2r7.A0C("device_rotation", i2);
    }

    public static void A0r(AnonymousClass088 anonymousClass088, C0Ma c0Ma, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "thread_type");
        c0Ma.A09(abstractC09640Lv, "poll");
        c0Ma.Beo();
    }

    public static void A0s(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, String str) {
        abstractC09640Lv.A01(anonymousClass088, "entry_point");
        abstractC09640Lv.A07("thread_id", str);
    }

    public static void A0t(C110815Ho c110815Ho) {
        c110815Ho.A02.A03(c110815Ho.A00.now(), false);
    }

    public static void A0u(C0M4 c0m4, int i, short s) {
        ((QuickPerformanceLogger) c0m4.get()).markerEnd(i, s);
    }

    public static void A0v(C1YE c1ye) {
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "subscribe");
        c1ye.A00();
    }

    public static void A0w(C1YE c1ye) {
        c1ye.A05("messaging.messengerprefs.privacysettings.settingitems.PrivacySettingsItemInterfaceSpec", "unsubscribe");
        c1ye.A00();
    }

    public static void A0x(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.rtc.threadsettings.voip.RtcVoipActionButton", str);
    }

    public static void A0y(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.groups.core.threadsettingsmenuitem.changegroupname.ChangeGroupNameMenuItem", str);
    }

    public static void A0z(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.reactions.reactions.reactionsreactorsv1datahandler.ReactionsReactorsV1DataHandlerImplementation", str);
    }

    public static void A10(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.stickerhint.StickerHintSuggestedRow", str);
    }

    public static void A11(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.bugreporter.threadsettings.reportbugmenuitem.ReportBugMenuItemImplementation", str);
    }

    public static void A12(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.rtc.threadsettings.calloptions.RtcCallOptionsActionButton", str);
    }

    public static void A13(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threaddelete.threadsettingsmenuitem.deleteconversation.ThreadSettingsDeleteConversationMenuItem", str);
    }

    public static void A14(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.profile.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton", str);
    }

    public static void A15(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.chatheads.core.threadsettingsmenuitem.OpenChatHeadMenuItem", str);
    }

    public static void A16(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.regularpowerup.RegularPowerUpSuggestedRow", str);
    }

    public static void A17(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.groups.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction", str);
    }

    public static void A18(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.chatheads.core.threadsettingsmenuitem.openfullview.OpenFullViewMenuItem", str);
    }

    public static void A19(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.notify.mutexapp.threadsettingsaction.MuteUnmuteAction", str);
    }

    public static void A1A(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.rtc.threadsettings.videocalling.RtcVideoActionButton", str);
    }

    public static void A1B(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.reactions.reactions.reactionsreactorsv2datahandler.ReactionsReactorsV2DataHandlerImplementation", str);
    }

    public static void A1C(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow", str);
    }

    public static void A1D(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, int i, int i2) {
        lightweightQuickPerformanceLogger.markerAnnotate(i, i2, "failure_reason", str);
    }

    public static void A1E(C113475Ty c113475Ty) {
        c113475Ty.A06(0.0d);
        c113475Ty.A02();
    }

    public static void A1F(C1O1 c1o1, Object obj, Object obj2) {
        c1o1.A00.put(obj, obj2);
    }

    public static void A1G(OutputStream outputStream, ByteBuffer byteBuffer) throws IOException {
        outputStream.write(byteBuffer.array());
    }

    @NeverInline
    public static void A1H(Object obj) {
        View view = (View) obj;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @NeverInline
    public static void A1I(Object obj) {
        ((ViewPropertyAnimator) obj).setListener(null);
    }

    public static void A1J(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new L74(obj, obj2, null, i), c4d0, 3);
    }

    @NeverInline
    public static void A1K(Object obj, AbstractMap abstractMap, int i) {
        abstractMap.put(Integer.valueOf(i), obj);
    }

    public static void A1L(Object obj, Function2 function2, int i) {
        function2.invoke(obj, Integer.valueOf(i));
    }

    public static void A1M(String str, String str2, AbstractCollection abstractCollection) {
        abstractCollection.add(new C58532TMb(str, str2));
    }

    @NeverInline
    public static void A1N(int[] iArr, int i) {
        iArr[i] = iArr[i] + 1;
    }

    public static void A1O(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }

    public static void A1P(Object[] objArr, int i, int i2) {
        if (i != 0) {
            objArr[i2] = "mute_unmute";
        }
    }

    public static void A1Q(Object[] objArr, Object[] objArr2, int i, int i2) {
        C14O.A0P(objArr, objArr2, 0, 0, i);
        C14O.A0P(objArr, objArr2, i, i + 2, i2);
    }

    public static boolean A1R() {
        return !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323629344051558L);
    }

    public static boolean A1S() {
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378186094022829578L);
    }

    public static boolean A1T(C11000Sk c11000Sk, int i) {
        return C24750yX.areEqual(C11000Sk.A0G(c11000Sk), Integer.valueOf(i));
    }

    public static boolean A1U(Object obj, Object[] objArr, int i) {
        return C24750yX.areEqual(obj, objArr[i]);
    }

    public static boolean A1V(String str) {
        return str.equals("mute_unmute");
    }

    public static boolean A1W(int[] iArr, int i) {
        if (i == 0) {
            return false;
        }
        iArr[0] = 1;
        return true;
    }

    public static boolean A1X(Object[] objArr, int i) {
        if (i == 0) {
            return false;
        }
        objArr[0] = "rtc_call_options";
        return true;
    }

    public static byte[] A1Y(byte[] bArr) {
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public static int[] A1Z() {
        return new int[4];
    }

    public static Object[] A1a(Object obj, Object[] objArr, int i, int i2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i);
        C24750yX.A0C(objArrCopyOf);
        objArrCopyOf[i2] = obj;
        return objArrCopyOf;
    }

    public static Object[] A1b(Object[] objArr, int i) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i);
        C24750yX.A0C(objArrCopyOf);
        return objArrCopyOf;
    }
}
