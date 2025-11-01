package p000X;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchEditWithAiEvent;
import com.facebook.xapp.messaging.composer.messagereply.event.SetMessageReplySummaryEvent;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.7oT */
/* loaded from: classes5.dex */
public abstract class AbstractC165637oT {
    public static int A00(Resources resources) throws Resources.NotFoundException {
        return resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190015) + (resources.getDimensionPixelSize(EnumC45451zD.A04.sizeRes) * 2);
    }

    public static int A01(View view) {
        return (int) (((view.getLeft() + view.getRight()) / 2) + view.getTranslationX());
    }

    public static int A02(View view) {
        int i;
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return (layoutParams == null || (i = layoutParams.height) <= 0) ? height : i;
    }

    public static int A03(View view) {
        int i;
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return (layoutParams == null || (i = layoutParams.width) <= 0) ? width : i;
    }

    @NeverInline
    public static int A04(Fragment fragment) {
        return fragment.requireContext().getResources().getConfiguration().orientation;
    }

    @NeverInline
    public static int A05(InterfaceC881248q interfaceC881248q, double d) {
        return C2H6.A00(AbstractC480329m.A01(interfaceC881248q), Double.doubleToRawLongBits(d));
    }

    public static int A06(Object obj, Object obj2, Object obj3) {
        return Arrays.hashCode(new Object[]{obj2, obj3, obj.getClass()});
    }

    public static int A07(Object obj, Object obj2, Object obj3, Object obj4) {
        return Arrays.hashCode(new Object[]{obj2, obj3, obj4, obj.getClass()});
    }

    public static int A08(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return Arrays.hashCode(new Object[]{obj2, obj3, obj4, obj5, obj.getClass()});
    }

    @NeverInline
    public static int A09(Map map, Map map2) {
        map.putAll(map2);
        return new BitSet(0).nextClearBit(0);
    }

    @NeverInline
    public static long A0A(float f) {
        return Float.floatToRawIntBits(f) | 9221683186994511872L;
    }

    public static Activity A0B() {
        return ((C1GO) C272118f.A01(65725)).A0D();
    }

    public static ActivityManager A0C(Context context) {
        Object systemService = context.getSystemService("activity");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        return (ActivityManager) systemService;
    }

    public static GradientDrawable A0D(View view, int[] iArr) {
        int width = view.getWidth();
        int height = view.getHeight();
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (iArr == null) {
            iArr = C91U.A00();
        }
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setShape(0);
        gradientDrawable.setSize(width, height);
        return gradientDrawable;
    }

    @NeverInline
    public static ShapeDrawable A0E(float[] fArr) {
        return new ShapeDrawable(new RoundRectShape(fArr, null, null));
    }

    public static SpannableString A0F(C0DK c0dk, Object obj, String str) {
        c0dk.A06(obj, "%1$s", str, 18);
        return c0dk.A00();
    }

    public static FbUserSession A0G(Context context) {
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static C0DK A0H(Context context) {
        Resources resources = context.getResources();
        C24750yX.A0C(resources);
        return new C0DK(resources);
    }

    public static C29X A0I(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0j, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0J(C29X c29x, double d, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0C, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0K(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A03, i, j));
    }

    public static C29X A0L(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A07, i, j));
    }

    public static C29X A0M(C29X c29x, InterfaceC75743dY interfaceC75743dY, int i, long j) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61682qx(C0RG.A0B, i, j));
    }

    public static C29X A0N(C29X c29x, InterfaceC75743dY interfaceC75743dY, Integer num, Object obj, int i) {
        return new C29X(new C29X(c29x, interfaceC75743dY), new C61692qy(num, obj, i));
    }

    public static C29X A0O(C29X c29x, Integer num, double d, int i) {
        return new C29X(c29x, new C61682qx(num, i, Double.doubleToRawLongBits(d)));
    }

    public static C29X A0P(C29X c29x, Integer num, int i) {
        return new C29X(c29x, new C61672qw(num, 100.0f, i));
    }

    public static C29X A0Q(C29X c29x, Integer num, int i, int i2) {
        return new C29X(c29x, new C61692qy(num, new C480229l(i), i2));
    }

    public static C29X A0R(C29X c29x, Integer num, int i, boolean z) {
        return new C29X(c29x, new C61692qy(num, Boolean.valueOf(z), i));
    }

    public static C29X A0S(C29X c29x, Integer num, Object obj) {
        return new C29X(c29x, new C61692qy(num, obj, 1));
    }

    public static C29X A0T(C29X c29x, Integer num, Object obj) {
        return new C29X(c29x, new C61692qy(num, obj, 2));
    }

    public static C29X A0U(C29X c29x, Object obj, int i) {
        return new C29X(c29x, new C61692qy(C0RG.A0N, obj, i));
    }

    public static C29X A0V(Integer num, Object obj, int i) {
        return new C29X(null, new C61692qy(num, obj, i));
    }

    public static C45111yW A0W(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    public static C49312Fh A0X(Drawable drawable, C41681s6 c41681s6) {
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A2Q();
        c49312FhA05.A2P();
        return c49312FhA05;
    }

    @NeverInline
    public static C2IM A0Y(C41681s6 c41681s6, CharSequence charSequence, int i, int i2) {
        C2IM c2imA05 = C2IK.A05(c41681s6, i);
        c2imA05.A34(charSequence);
        c2imA05.A2z(null);
        c2imA05.A2o(i2);
        return c2imA05;
    }

    public static C113085Ry A0Z(ThreadKey threadKey, Object obj) {
        return C5Rw.A00(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), (C5Rw) obj, threadKey);
    }

    public static C8HQ A0a(C273418w c273418w) {
        return (C8HQ) ((InterfaceC22287Aj7) c273418w.A00.get());
    }

    @NeverInline
    public static C23061AwO A0b(Context context) {
        return ((C93784aG) AbstractC272018e.A05(68401)).A04(context);
    }

    public static C2HE A0c(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return C2H9.A05(c479229a.A06, 0);
    }

    @NeverInline
    public static InterfaceC90164Io A0d() {
        return C53222Yx.A00((C53222Yx) C272118f.A01(68618));
    }

    public static InterfaceC90164Io A0e(C273418w c273418w) {
        return C103434sb.A01((C103434sb) c273418w.A00.get());
    }

    @NeverInline
    public static InterfaceC90164Io A0f(C273418w c273418w) {
        return C461821h.A00((C461821h) c273418w.A00.get());
    }

    public static PrivacyContext A0g() {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "768532487015031");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        return privacyContextNewPrivacyContextNative;
    }

    public static C28051Cd A0h() {
        return (C28051Cd) ((C28991He) AbstractC272018e.A05(69206)).A0Z.getValue();
    }

    @NeverInline
    public static CallModel A0i(HTN htn) {
        return (CallModel) ((C80023nd) htn.AqB().invoke()).A00(CallModel.class);
    }

    public static State A0j(HTN htn) {
        return (State) ((C80023nd) htn.AqB().invoke()).A00(State.class);
    }

    public static AbstractC186988qx A0k(C273418w c273418w) {
        return ((C40561pr) c273418w.A00.get()).A01();
    }

    public static InterfaceC186898qn A0l(C273418w c273418w) {
        return ((C8BY) c273418w.A00.get()).A0Y();
    }

    @NeverInline
    public static C40531pn A0m(C273418w c273418w) {
        return (C40531pn) ((C49W) c273418w.A00.get());
    }

    @NeverInline
    public static C8p4 A0n() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        return (C8p4) AbstractC272018e.A07(contextA00, 67089);
    }

    public static C7YO A0o(String str, String str2, AbstractCollection abstractCollection) {
        abstractCollection.add(new C7YO(16, str));
        return new C7YO(16, str2);
    }

    public static C8MC A0p(C273418w c273418w, String str) {
        return ((C4FH) c273418w.A00.get()).B4a(str);
    }

    @NeverInline
    public static C131016Ek A0q(Capabilities capabilities, C6ER c6er, InterfaceC164647mX interfaceC164647mX) {
        return new C131016Ek(interfaceC164647mX, new C131006Ej(capabilities, C35811gf.A02(), c6er, false, false, false, false));
    }

    public static StickerPackMetadata A0r(Object obj) {
        return (StickerPackMetadata) ((C131016Ek) obj).A00.B09(C5WU.A00);
    }

    public static C46941MXf A0s(OXG oxg, String str, Map map, Map map2) {
        C46941MXf c46941MXfA00 = AbstractC47438Mi8.A00(str);
        c46941MXfA00.A03 = C3K5.A01(map);
        c46941MXfA00.A02 = map2;
        c46941MXfA00.A00 = oxg;
        return c46941MXfA00;
    }

    public static Boolean A0t(Object obj) {
        C24750yX.A0G(obj, 0);
        return Boolean.valueOf(obj instanceof C8CP);
    }

    @NeverInline
    public static Object A0u(Object obj, Map map) {
        Object obj2 = map.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        ArrayList arrayList = new ArrayList();
        map.put(obj, arrayList);
        return arrayList;
    }

    public static String A0v(Object obj, StringBuilder sb) {
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }

    @NeverInline
    public static LinkedHashMap A0w(Object obj, Object obj2, C03R c03r) {
        return C05A.A07(c03r, new C03R(obj, obj2));
    }

    public static LinkedHashMap A0x(Map map) {
        return map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
    }

    public static Locale A0y(C0M4 c0m4) {
        return ((C1D3) c0m4.get()).A04();
    }

    @NeverInline
    public static Map A0z(Object obj, Object obj2, C03R c03r, C03R c03r2) {
        return C05A.A0D(c03r, c03r2, new C03R(obj, obj2));
    }

    @NeverInline
    public static Map A10(Object obj, Object obj2, C03R c03r, C03R c03r2, C03R c03r3) {
        return C05A.A0D(c03r, c03r2, c03r3, new C03R(obj, obj2));
    }

    @NeverInline
    public static void A11(int i, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 2);
        C24750yX.A0G(obj3, 4);
    }

    @NeverInline
    public static void A12(Context context) {
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A13(Bundle bundle, Fragment fragment, String str, String str2, String str3) {
        bundle.putString("page_name", str);
        bundle.putString("channel_name_key", str2);
        bundle.putString("thread_image_url_key", str3);
        fragment.setArguments(bundle);
    }

    public static void A14(InterfaceC90634Ku interfaceC90634Ku, C2H4 c2h4, C29X c29x, C2IM c2im) {
        c2im.A2y(interfaceC90634Ku);
        AbstractC49322Fi.A00(c2im, c29x);
        c2h4.A00(c2im.A2N());
    }

    public static void A15(Fragment fragment, FragmentActivity fragmentActivity) {
        C34163GAb c34163GAb = new C34163GAb(fragmentActivity);
        c34163GAb.A01 = fragment;
        c34163GAb.A00 = 0;
        c34163GAb.A00();
    }

    @NeverInline
    public static void A16(C0Ma c0Ma, ThreadKey threadKey, String str) {
        c0Ma.A0C("thread_type", threadKey.A06.toString());
        c0Ma.A0C("entry_point", str);
    }

    @NeverInline
    public static void A17(C0Ma c0Ma, ThreadKey threadKey, String str) {
        c0Ma.A0C("event_type", str);
        c0Ma.A0C("thread_id", String.valueOf(threadKey.A0w()));
    }

    public static void A18(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, AbstractC09640Lv abstractC09640Lv3, AbstractC09640Lv abstractC09640Lv4, C62112rg c62112rg) {
        c62112rg.A7h(abstractC09640Lv, "click");
        c62112rg.A7h(abstractC09640Lv2, "click_target");
        c62112rg.A7h(abstractC09640Lv3, "thread");
        c62112rg.A7h(abstractC09640Lv4, "message");
    }

    @NeverInline
    public static void A19(C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A7f("thread_id", String.valueOf(threadKey.A0w()));
    }

    public static void A1A(C62112rg c62112rg, C40531pn c40531pn) {
        String str = c40531pn.A0F;
        if (str.length() != 0) {
            c62112rg.A7f("server_info_data", str);
        }
    }

    public static void A1B(C62112rg c62112rg, String str) {
        c62112rg.A7f("links_event_name", str);
        c62112rg.A6X("event_fire_timestamp_client", Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @NeverInline
    public static void A1C(C27632Cyy c27632Cyy) {
        C24750yX.A0G(c27632Cyy, 0);
        c27632Cyy.A01().A0Z(c27632Cyy.A00(), c27632Cyy.A02());
    }

    @NeverInline
    public static void A1D(InterfaceC881248q interfaceC881248q, C2IM c2im, int i, long j) {
        c2im.A2s(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2u(i);
    }

    @NeverInline
    public static void A1E(InterfaceC881248q interfaceC881248q, C2IM c2im, long j) {
        c2im.A32(null);
        c2im.A2Y(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2S();
    }

    public static void A1F(C2IM c2im) {
        c2im.A39(false);
        c2im.A35(false);
        c2im.A38(false);
        c2im.A36(false);
        c2im.A2R();
        c2im.A1m(null);
    }

    public static void A1G(C2IM c2im, C29W c29w, boolean z) {
        c2im.A30(c29w);
        c2im.A2k(z ? 1 : 0);
        c2im.A2X();
        c2im.A2h(1.0f);
        c2im.A37(z);
        c2im.A2m(z ? 1 : 0);
    }

    public static void A1H(C2IM c2im, C49D c49d, long j) {
        c2im.A32(null);
        c2im.A2Y(C2H6.A00(c49d.BAl(), j));
    }

    public static void A1I(C2IM c2im, boolean z) {
        c2im.A39(true);
        c2im.A35(z);
        c2im.A38(z);
        c2im.A36(true);
        c2im.A1m(null);
    }

    public static void A1J(C2IM c2im, boolean z, boolean z2) {
        c2im.A39(z);
        c2im.A35(z2);
        c2im.A38(z2);
        c2im.A36(z);
        c2im.A2R();
        c2im.A1m(null);
    }

    public static void A1K(C56842ge c56842ge) {
        c56842ge.A2R(16.0f);
        c56842ge.A2Q(4.0f);
        c56842ge.A2P(2.0f);
    }

    public static void A1L(AudioApi audioApi, int i, boolean z) {
        audioApi.enableAudio(AbstractC16250gj.A1D(new EnableAudioParameters(null, i, z)));
    }

    public static void A1M(CKZ ckz, C4H5 c4h5, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        LaunchEditWithAiEvent launchEditWithAiEvent = new LaunchEditWithAiEvent();
        launchEditWithAiEvent.A01 = interfaceC164647mX;
        launchEditWithAiEvent.A00 = ckz;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(launchEditWithAiEvent);
    }

    public static void A1N(C4H5 c4h5, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        SetMessageReplySummaryEvent setMessageReplySummaryEvent = new SetMessageReplySummaryEvent();
        setMessageReplySummaryEvent.A00 = interfaceC164647mX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(setMessageReplySummaryEvent);
    }

    @NeverInline
    public static void A1O(Object obj, Object obj2) {
        C24750yX.A0G(obj, 8);
        C24750yX.A0G(obj2, 9);
    }

    public static void A1P(Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, 2);
        C24750yX.A0G(obj3, 4);
    }

    public static void A1Q(Object obj, Object obj2, Object obj3, Map map) {
        C07260Aa.A04(obj2, 1);
        ((List) obj).add(obj2);
        C07260Aa.A04(obj2, 1);
        map.put(obj2, obj3);
    }

    @NeverInline
    public static void A1R(Object obj, AbstractMap abstractMap, Map.Entry entry, Set set) {
        if (set.contains(obj)) {
            abstractMap.put(entry.getKey(), entry.getValue());
        }
    }

    public static void A1S(String str, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(", enable: ");
        sb.append(z);
        sb.append(", is now: ");
    }

    public static void A1T(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(AbstractC18130li.A0A((String) it.next()).toString());
    }

    public static void A1U(float[] fArr, float f) {
        fArr[4] = f;
        fArr[5] = f;
        fArr[6] = f;
        fArr[7] = f;
    }

    public static boolean A1V() {
        return C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    public static boolean A1W(Looper looper) {
        return C24750yX.areEqual(looper.getThread(), Thread.currentThread());
    }

    public static boolean A1X(C273418w c273418w) {
        return ((C40601pw) c273418w.A00.get()).A05();
    }

    public static boolean A1Y(C273418w c273418w) {
        return ((C49W) c273418w.A00.get()).BYq();
    }

    public static boolean A1Z(C34421GQn c34421GQn, String str) {
        c34421GQn.A03(null, str, "not_public_accessscope", false);
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36325673748486874L);
    }

    public static boolean A1a(AnonymousClass473 anonymousClass473) {
        return ((C40531pn) ((C49W) C1C7.A05(anonymousClass473, 65713))).A0N;
    }

    @NeverInline
    public static Integer[] A1b(int i) {
        return new Integer[]{Integer.valueOf(i), 6};
    }
}
