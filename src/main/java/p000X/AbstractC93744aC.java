package p000X;

import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Parcel;
import android.util.LruCache;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.media3.common.Timeline;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.nio.charset.Charset;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.4aC */
/* loaded from: classes4.dex */
public abstract class AbstractC93744aC {
    @NeverInline
    public static int A00(Context context) {
        return GoogleApiAvailability.A00.A05(context, 12451000);
    }

    public static int A01(AbstractC187648sH abstractC187648sH) {
        return abstractC187648sH.A0B("__typename").hashCode();
    }

    public static int A02(AbstractC38141kx abstractC38141kx, String str, int i) {
        return C0FA.A02(abstractC38141kx.A0G(str), i);
    }

    @NeverInline
    public static int A03(Object obj, Object obj2) {
        return Arrays.hashCode(new Object[]{obj, obj2});
    }

    public static Intent A04(Intent intent, String str) {
        LruCache lruCache = C0C4.A00;
        return intent.setData(Uri.parse(str));
    }

    @NeverInline
    public static Resources A05(Fragment fragment) {
        return fragment.requireContext().getResources();
    }

    @NeverInline
    public static Resources A06(C273418w c273418w) {
        return (Resources) c273418w.A00.get();
    }

    public static Uri A07(C53607QRo c53607QRo, AbstractC54000QlN abstractC54000QlN) {
        return c53607QRo.A00(abstractC54000QlN.A08());
    }

    @NeverInline
    public static HandlerThread A08(String str, int i) {
        HandlerThread handlerThread = new HandlerThread(str, i);
        AbstractC11190Tg.A00(handlerThread);
        return handlerThread;
    }

    @NeverInline
    public static View A09(C43961wV c43961wV) {
        View viewA01 = c43961wV.A01();
        C24750yX.A0C(viewA01);
        return viewA01;
    }

    @NeverInline
    public static C0SN A0A() {
        return new C0SN(0);
    }

    public static C6LW A0B(C6LW c6lw, Timeline timeline, int i) {
        return timeline.A0F(c6lw, i, 0L);
    }

    public static CallerContext A0C(Object obj) {
        return CallerContext.A06(obj.getClass());
    }

    public static TriState A0D(TreeJNI treeJNI, int i) {
        return TriState.valueOf(treeJNI.getBooleanValue(i));
    }

    @NeverInline
    public static GraphQlQueryParamSet A0E(C06T c06t, Object obj, String str) {
        C06T.A00(c06t, obj, str);
        return new GraphQlQueryParamSet();
    }

    @NeverInline
    public static C271818c A0F() {
        return new C271818c(65663);
    }

    @NeverInline
    public static C271818c A0G() {
        return new C271818c(65727);
    }

    @NeverInline
    public static C271818c A0H() {
        return new C271818c(131160);
    }

    public static C271918d A0I(int i) {
        return new C271918d(FbInjector.A00(), i);
    }

    @NeverInline
    public static C137416cF A0J(C136646ar c136646ar) {
        return (C137416cF) c136646ar.A14.get();
    }

    public static C82823sl A0K(C273418w c273418w) {
        return (C82823sl) c273418w.A00.get();
    }

    public static InterfaceC90164Io A0L(C273418w c273418w) {
        return (InterfaceC90164Io) c273418w.A00.get();
    }

    public static CQLResultSet A0M(Object obj) {
        C24750yX.A0G(obj, 0);
        return ((ECS) obj).mResultSet;
    }

    @NeverInline
    public static C28061Ce A0N(C28081Cg c28081Cg, C28061Ce c28061Ce, String str, String str2) {
        return c28081Cg.A03(c28061Ce.A06(str), str2);
    }

    @NeverInline
    public static UserFlowLogger A0O(C273418w c273418w) {
        return (UserFlowLogger) c273418w.A00.get();
    }

    @NeverInline
    public static UserKey A0P(long j) {
        return UserKey.A00(Long.valueOf(j));
    }

    public static QXX A0Q(QOF qof, int i) {
        return (QXX) qof.A03.get(i);
    }

    @NeverInline
    public static ImmutableMap A0R(ImmutableMap.Builder builder) {
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }

    public static C4GG A0S(ImmutableMap immutableMap) {
        return immutableMap.entrySet().iterator();
    }

    @NeverInline
    public static SettableFuture A0T(FbUserSession fbUserSession, InterfaceC89604Fx interfaceC89604Fx) {
        return C1O9.A02(fbUserSession).A06(interfaceC89604Fx);
    }

    public static Float A0U(String str, JSONObject jSONObject) {
        return Float.valueOf((float) jSONObject.optDouble(str));
    }

    @NeverInline
    public static IllegalArgumentException A0V() {
        return new IllegalArgumentException("Failed requirement.");
    }

    public static Integer A0W(Parcel parcel) {
        return Integer.valueOf(parcel.readInt());
    }

    @NeverInline
    public static Integer A0X(String str, JSONObject jSONObject) {
        return Integer.valueOf(jSONObject.optInt(str));
    }

    @NeverInline
    public static Long A0Y(Number number) {
        return Long.valueOf(number.longValue());
    }

    @NeverInline
    public static Long A0Z(String str, JSONObject jSONObject) {
        return Long.valueOf(jSONObject.optLong(str));
    }

    @NeverInline
    public static Object A0a(int i) {
        return new C271918d(i).get();
    }

    public static Object A0b(int i) {
        return AbstractC272018e.A07(FbInjector.A00(), i);
    }

    @NeverInline
    public static Object A0c(Context context, int i, int i2) {
        C24750yX.A0G(context, i);
        return C28231Dh.A01(context, i2);
    }

    public static Object A0d(Parcel parcel, Class cls) {
        return parcel.readValue(cls.getClassLoader());
    }

    @NeverInline
    public static Object A0e(AbstractC90674Kz abstractC90674Kz, int i) {
        C24750yX.A0G(abstractC90674Kz, 1);
        return abstractC90674Kz.A00(i);
    }

    @NeverInline
    public static Object A0f(C1Ae c1Ae, int i) {
        return AbstractC272018e.A09(c1Ae.A00.A00, i);
    }

    @NeverInline
    public static Object A0g(List list, int i) {
        Object obj = list.get(i);
        C24750yX.A0C(obj);
        return obj;
    }

    @NeverInline
    public static Object A0h(Map map, int i) {
        return map.get(Integer.valueOf(i));
    }

    public static RuntimeException A0i() {
        return new RuntimeException("Stub!");
    }

    @NeverInline
    public static String A0j() {
        return String.valueOf(AbstractC09130Jc.A00());
    }

    @NeverInline
    public static String A0k(Resources resources, int i) throws Resources.NotFoundException {
        String string = resources.getString(i);
        C24750yX.A0C(string);
        return string;
    }

    @NeverInline
    public static String A0l(Resources resources, Object obj, int i) {
        return resources.getString(i, obj);
    }

    public static String A0m(Cursor cursor, String str) {
        return cursor.getString(cursor.getColumnIndexOrThrow(str));
    }

    public static String A0n(ThreadKey threadKey) {
        return String.valueOf(threadKey.A0x());
    }

    @NeverInline
    public static String A0o(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 91);
    }

    public static String A0p(AbstractC38141kx abstractC38141kx, String str) {
        return abstractC38141kx.A0G(str).A0K();
    }

    @NeverInline
    public static String A0q(AbstractC38141kx abstractC38141kx, String str, String str2) {
        return C0FA.A0J(abstractC38141kx.A0G(str), str2);
    }

    @NeverInline
    public static String A0r(CharSequence charSequence) {
        return AbstractC18130li.A0A(charSequence).toString();
    }

    public static String A0s(Object obj) {
        return String.valueOf(obj.hashCode());
    }

    public static String A0t(Object obj, Map map) {
        return (String) map.get(obj);
    }

    @NeverInline
    public static String A0u(String str, Object obj) {
        return AbstractC10760Rg.A0Z(str, obj.toString());
    }

    public static String A0v(String str, Object[] objArr) {
        String str2 = String.format(str, objArr);
        C24750yX.A0C(str2);
        return str2;
    }

    public static String A0w(Throwable th) {
        return th.getCause().getMessage();
    }

    public static List A0x(CharSequence charSequence, String str, int i) {
        return new C03L(str).A04(charSequence, i);
    }

    public static List A0y(String str) {
        return Arrays.asList(str);
    }

    public static ListIterator A0z(List list) {
        return list.listIterator(list.size());
    }

    public static AtomicBoolean A10() {
        return new AtomicBoolean(false);
    }

    @NeverInline
    public static JSONObject A11(Iterator it) {
        return ((AbstractC187648sH) it.next()).A00;
    }

    public static void A12(int i, Object obj, boolean z) {
        new C8t9(z, i).invoke(obj);
    }

    public static void A13(ValueAnimator valueAnimator, Object obj, int i) {
        valueAnimator.addUpdateListener(new C36460HTz(obj, i));
    }

    public static void A14(ContentValues contentValues, Object obj, String str) {
        contentValues.put(str, obj.toString());
    }

    public static void A15(ContentValues contentValues, String str, long j) {
        contentValues.put(str, Long.valueOf(j));
    }

    public static void A16(ContentValues contentValues, String str, boolean z) {
        contentValues.put(str, Boolean.valueOf(z));
    }

    public static void A17(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A18(View view, Object obj, int i) {
        view.setOnClickListener(new ViewOnClickListenerC34479Ga9(obj, i));
    }

    public static void A19(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg) {
        c62112rg.A7h(abstractC09640Lv, "thread");
        c62112rg.Beo();
    }

    public static void A1A(C62112rg c62112rg, long j) {
        c62112rg.A6X("page_id", Long.valueOf(j));
    }

    public static void A1B(C62112rg c62112rg, String str, String str2, String str3) {
        c62112rg.A7f(str, str2);
        c62112rg.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str3);
    }

    public static void A1C(AbstractC187938sp abstractC187938sp, String str, String str2) {
        abstractC187938sp.A03(new C38171l0(str, str2));
    }

    public static void A1D(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A10(enumC45451zD.A00());
    }

    @NeverInline
    public static void A1E(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD) {
        abstractC88894Cm.A0s(enumC45451zD.A00());
    }

    public static void A1F(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr, int i) {
        bitSet.set(i);
        AbstractC88894Cm.A00(bitSet, strArr);
        abstractC88894Cm.A0D();
    }

    public static void A1G(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr, int i, int i2) {
        bitSet.set(i);
        AbstractC88894Cm.A05(bitSet, strArr, i2);
        abstractC88894Cm.A0D();
    }

    @NeverInline
    public static void A1H(C2H4 c2h4, C2HE c2he) {
        c2h4.A00(c2he.A2N());
    }

    public static void A1I(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.audio.voiceclip.instructions.listener.InstructionsVoiceClipListenerImplementation", str);
    }

    public static void A1J(C1ZI c1zi, String str, String str2, String str3, String str4) {
        c1zi.Bet("notif_processing", AbstractC10760Rg.A0x(str, str2, str3, str4));
    }

    @NeverInline
    public static void A1K(C137236bs c137236bs, int i) {
        AbstractC167517se.A02(c137236bs, new UpdateSoftInputMode(i));
    }

    public static void A1L(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 10);
    }

    public static void A1M(Object obj, Object obj2, AbstractMap abstractMap) {
        abstractMap.put(obj2, obj.toString());
    }

    public static void A1N(Object obj, String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        sb.append(str2);
    }

    public static void A1O(Object obj, AbstractMap abstractMap, int i) {
        abstractMap.put(obj, Integer.toString(i));
    }

    public static void A1P(Object obj, boolean z, Map map) {
        map.put(obj, String.valueOf(z));
    }

    public static void A1Q(String str, String str2, StringBuilder sb, long j) {
        sb.append(str);
        sb.append(j);
        sb.append(str2);
    }

    public static boolean A1R(C0Kf c0Kf, boolean z) {
        return c0Kf.test(Boolean.valueOf(z));
    }

    public static boolean A1S(Fragment fragment) {
        return AbstractC31971Xk.A00(fragment.getContext());
    }

    public static boolean A1T(AbstractC38141kx abstractC38141kx, String str, boolean z) {
        return C0FA.A0L(abstractC38141kx.A0G(str), z);
    }

    public static boolean A1U(Class cls, Object obj) {
        return obj.equals(new C08O(cls));
    }

    public static boolean A1V(Integer num, Object obj) {
        return C24750yX.areEqual(AbstractC47202MeB.A00(num), obj);
    }

    @NeverInline
    public static boolean A1W(Object obj) {
        C24750yX.A0G(obj, 1);
        return false;
    }

    public static boolean A1X(Object obj, Object obj2) {
        return obj != obj2;
    }

    public static boolean A1Y(Object obj, boolean z) {
        return Objects.equal(obj, Boolean.valueOf(z));
    }

    @NeverInline
    public static byte[] A1Z(String str, Charset charset) {
        byte[] bytes = str.getBytes(charset);
        C24750yX.A0C(bytes);
        return bytes;
    }

    @NeverInline
    public static Object[] A1a(boolean z) {
        return new Object[]{Boolean.valueOf(z)};
    }

    public static String[] A1b() {
        return new String[]{"fbUserSession", "model"};
    }
}
