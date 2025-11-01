package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.util.Log;
import android.util.LruCache;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4aB */
/* loaded from: classes4.dex */
public abstract class AbstractC93734aB {
    public static int A00(int i, boolean z) {
        return i + AbstractC56782gY.A02(z);
    }

    @NeverInline
    public static int A01(int i, String[] strArr) {
        return Integer.parseInt(strArr[i]);
    }

    public static int A02(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static int A03(String str) {
        return str.hashCode() * 31;
    }

    public static int A04(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public static int A05(String str, int i) {
        return i + str.hashCode();
    }

    public static int A06(boolean z) {
        return AbstractC56782gY.A02(z) * 31;
    }

    public static long A07(long j) {
        return j / 1000;
    }

    public static long A08(Object obj) {
        return ((Long) obj).longValue();
    }

    @NeverInline
    public static long A09(String str) {
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    public static ContentValues A0A() {
        return new ContentValues();
    }

    public static Context A0B(View view) {
        Context context = view.getContext();
        C24750yX.A0C(context);
        return context;
    }

    public static Intent A0C() {
        return new Intent("android.intent.action.VIEW");
    }

    @NeverInline
    public static Intent A0D(Uri uri) {
        return new Intent("android.intent.action.VIEW", uri);
    }

    public static SQLiteDatabase A0E(C142846m9 c142846m9) {
        return c142846m9.A01.get();
    }

    @NeverInline
    public static Uri A0F(String str) {
        Uri uriA04 = C0C4.A04(str);
        C24750yX.A0C(uriA04);
        return uriA04;
    }

    @NeverInline
    public static Uri A0G(String str) {
        LruCache lruCache = C0C4.A00;
        Uri uri = Uri.parse(str);
        C24750yX.A0C(uri);
        return uri;
    }

    @NeverInline
    public static Uri A0H(String str) {
        LruCache lruCache = C0C4.A00;
        return Uri.parse(str);
    }

    @NeverInline
    public static Handler A0I(C0M4 c0m4) {
        return (Handler) c0m4.get();
    }

    @NeverInline
    public static InterfaceC12540aG A0J(C0M4 c0m4) {
        return (InterfaceC12540aG) c0m4.get();
    }

    @NeverInline
    public static C62112rg A0K(C1OD c1od, Object obj, String str) {
        return C1NF.A00((C1NF) obj, c1od, str);
    }

    public static C29931Lm A0L(AnonymousClass473 anonymousClass473, int i) {
        Integer num = C1C7.A00;
        return new C29931Lm(anonymousClass473, i);
    }

    public static FbUserSession A0M(C6SR c6sr) {
        FbUserSession fbUserSession = c6sr.A0F;
        AnonymousClass066.A00(fbUserSession);
        return fbUserSession;
    }

    public static C28301Dr A0N(C1Dq c1Dq, InterfaceC09450Kv interfaceC09450Kv, String str) {
        c1Dq.A05(interfaceC09450Kv, str);
        return c1Dq.A02();
    }

    @NeverInline
    public static C1GO A0O(C0M4 c0m4) {
        return (C1GO) c0m4.get();
    }

    public static C53582a8 A0P(long j) {
        return new C53582a8(j);
    }

    @NeverInline
    public static C06T A0Q(AnonymousClass067 anonymousClass067, Object obj, String str) {
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, obj, str);
        return c06tA02;
    }

    public static C275219w A0R(String str, String str2) {
        return new C275219w(str, str2);
    }

    @NeverInline
    public static AbstractC90794Lp A0S(C0M4 c0m4) {
        return (AbstractC90794Lp) c0m4.get();
    }

    public static C0LY A0T(AbstractC23570vN abstractC23570vN) {
        return abstractC23570vN.A05(C19Z.class);
    }

    public static GraphQlQueryParamSet A0U() {
        return new GraphQlQueryParamSet();
    }

    @NeverInline
    public static HT4 A0V(Iterator it) {
        return (HT4) it.next();
    }

    @NeverInline
    public static C273418w A0W() {
        return C273518x.A00(16424);
    }

    @NeverInline
    public static C273418w A0X() {
        return C273518x.A00(16518);
    }

    public static C273418w A0Y() {
        return C273518x.A00(65725);
    }

    public static C273418w A0Z() {
        return C273518x.A00(81983);
    }

    public static C273418w A0a() {
        return C273518x.A00(98402);
    }

    public static C273418w A0b() {
        return C273518x.A00(131091);
    }

    public static C273418w A0c() {
        return C273518x.A00(131141);
    }

    public static C273418w A0d() {
        return C273518x.A00(131160);
    }

    public static C273418w A0e(Context context) {
        return C273318u.A01(context, 67054);
    }

    public static MessagingPerformanceLogger A0f(C0M4 c0m4) {
        return (MessagingPerformanceLogger) c0m4.get();
    }

    public static Message A0g(C5QF c5qf) {
        return new Message(c5qf);
    }

    @NeverInline
    public static Message A0h(Iterator it) {
        return (Message) it.next();
    }

    @NeverInline
    public static Message A0i(List list, int i) {
        return (Message) list.get(i);
    }

    @NeverInline
    public static ThreadParticipant A0j(Iterator it) {
        return (ThreadParticipant) it.next();
    }

    @NeverInline
    public static ThreadSummary A0k(C6SR c6sr) {
        return C6SR.A03(c6sr).A02;
    }

    public static C82823sl A0l(C0M4 c0m4) {
        return (C82823sl) c0m4.get();
    }

    public static MigColorScheme A0m(InterfaceC187048r6 interfaceC187048r6) {
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        C24750yX.A0C(migColorSchemeB0P);
        return migColorSchemeB0P;
    }

    public static C28471Ev A0n(long j) {
        return new C28471Ev(j);
    }

    public static C4A5 A0o(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return C1CO.A03();
    }

    public static MediaResource A0p(C5VS c5vs) {
        return new MediaResource(c5vs);
    }

    @NeverInline
    public static MediaResource A0q(Iterator it) {
        return (MediaResource) it.next();
    }

    @NeverInline
    public static MediaResource A0r(List list, int i) {
        return (MediaResource) list.get(i);
    }

    public static AbstractC36482HUz A0s(Iterator it) {
        return (AbstractC36482HUz) it.next();
    }

    public static C40691qE A0t(C0M4 c0m4) {
        return (C40691qE) c0m4.get();
    }

    public static AbstractC38141kx A0u(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(str);
        Preconditions.checkNotNull(abstractC38141kxA0G);
        return abstractC38141kxA0G;
    }

    @NeverInline
    public static C2L6 A0v() {
        return new C2L6(C38941mF.A00);
    }

    public static C2L6 A0w(C38941mF c38941mF) {
        return new C2L6(c38941mF);
    }

    public static ImmutableList.Builder A0x() {
        return new ImmutableList.Builder();
    }

    public static ImmutableList A0y(Object obj) {
        ImmutableList immutableListM411of = ImmutableList.m411of(obj);
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }

    @NeverInline
    public static Class A0z(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return obj.getClass();
    }

    public static Integer A10() {
        return 0;
    }

    public static Object A11() {
        return C272118f.A01(131141);
    }

    public static Object A12(Context context) {
        return C28231Dh.A01(context, 65619);
    }

    public static String A13(Message message) {
        return message.A0F().A00;
    }

    @NeverInline
    public static String A14(ThreadKey threadKey) {
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        return strA0z;
    }

    @NeverInline
    public static String A15(ThreadKey threadKey) {
        return String.valueOf(threadKey.A02);
    }

    @NeverInline
    public static String A16(ECS ecs, int i, int i2) {
        return ecs.mResultSet.getString(i, i2);
    }

    @NeverInline
    public static String A17(Object obj, AbstractMap abstractMap) {
        return (String) abstractMap.get(obj);
    }

    @NeverInline
    public static String A18(String str, int i) {
        String strSubstring = str.substring(i);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    @NeverInline
    public static String A19(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        C24750yX.A0C(strOptString);
        return strOptString;
    }

    @NeverInline
    public static String A1A(StringBuilder sb, int i) {
        sb.append(i);
        return sb.toString();
    }

    @NeverInline
    public static String A1B(Locale locale, String str) {
        String lowerCase = str.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }

    public static WeakReference A1C(Object obj) {
        return new WeakReference(obj);
    }

    public static BitSet A1D(int i) {
        return new BitSet(i);
    }

    public static List A1E(Object[] objArr) {
        return AbstractC061004r.A0C(objArr);
    }

    public static Executor A1F(int i) {
        return (Executor) C272118f.A01(i);
    }

    public static C08O A1G(Class cls) {
        return new C08O(cls);
    }

    public static void A1H(Intent intent, String str) {
        LruCache lruCache = C0C4.A00;
        intent.setData(Uri.parse(str));
    }

    public static void A1I(Handler handler, Object obj, int i) {
        handler.obtainMessage(i, obj).sendToTarget();
    }

    public static void A1J(Parcel parcel, Enum r2) {
        parcel.writeInt(r2.ordinal());
    }

    public static void A1K(AnonymousClass088 anonymousClass088, C62112rg c62112rg) {
        c62112rg.A5q(anonymousClass088, "thread_type");
    }

    public static void A1L(C62112rg c62112rg, String str) {
        c62112rg.A7f("session_id", str);
    }

    public static void A1M(C62112rg c62112rg, String str) {
        c62112rg.A7f("entry_point", str);
    }

    @NeverInline
    public static void A1N(AbstractC91064Mx abstractC91064Mx, long j) {
        abstractC91064Mx.A07 = new C53582a8(j);
    }

    public static void A1O(EEM eem, Object obj, String str) throws JSONException {
        eem.A00.put(str, obj);
    }

    public static void A1P(C6SR c6sr) {
        AnonymousClass066.A00(c6sr.A0F);
    }

    public static void A1Q(ImmutableMap.Builder builder, Object obj, int i) {
        builder.put(obj, String.valueOf(i));
    }

    public static void A1R(ImmutableMap.Builder builder, Object obj, boolean z) {
        builder.put(obj, String.valueOf(z));
    }

    @NeverInline
    public static void A1S(Object obj, Object obj2, Map map) {
        map.put(obj2, obj.toString());
    }

    @NeverInline
    public static void A1T(Object obj, AbstractMap abstractMap, long j) {
        abstractMap.put(obj, Long.valueOf(j));
    }

    public static void A1U(Object obj, AbstractMap abstractMap, boolean z) {
        abstractMap.put(obj, Boolean.valueOf(z));
    }

    public static void A1V(Object obj, AbstractMap abstractMap, boolean z) {
        abstractMap.put(obj, Boolean.toString(z));
    }

    public static void A1W(Runnable runnable, Object obj) {
        ((C6LR) obj).A00.post(runnable);
    }

    public static void A1X(String str, String str2, Throwable th, Object[] objArr) {
        Log.e(str2, String.format(str, objArr), th);
    }

    public static void A1Y(String str, String str2, Object[] objArr) {
        Log.e(str2, String.format(str, objArr));
    }

    public static void A1Z(String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put(str, JSONObject.NULL);
    }

    public static void A1a(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(it.next());
    }

    public static boolean A1b(Object obj) {
        C24750yX.A0G(obj, 0);
        C29Y c29y = C29X.A02;
        return false;
    }
}
