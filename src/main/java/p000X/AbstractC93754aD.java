package p000X;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.view.View;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.reliability.AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.systrace.Systrace;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.facebook.zero.zerobalance.ping.ZeroBalancePingController;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* renamed from: X.4aD */
/* loaded from: classes4.dex */
public abstract class AbstractC93754aD {
    public static int A00(int i, float f) {
        return (int) Math.ceil(i * f);
    }

    @NeverInline
    public static int A01(AbstractC187648sH abstractC187648sH) {
        return abstractC187648sH.A0B("__typename").hashCode();
    }

    public static int A02(AbstractC38141kx abstractC38141kx, String str) {
        return C0FA.A02(abstractC38141kx.A0G(str), 0);
    }

    public static int A03(Number number) {
        if (number == null) {
            return 0;
        }
        return number.intValue();
    }

    @NeverInline
    public static int A04(Object obj, Object obj2, int i) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 2);
        return 2;
    }

    public static int A05(String str, int i, int i2) {
        return (i2 + str.hashCode() + i) * 31;
    }

    public static int A06(List list, int i) {
        return ((Number) list.get(i)).intValue();
    }

    public static long A07(int i) {
        return i != 0 ? 1L : 0L;
    }

    public static long A08(AbstractC38141kx abstractC38141kx, String str) {
        return C0FA.A03(abstractC38141kx.A0G(str), 0L);
    }

    @NeverInline
    public static long A09(Number number) {
        if (number != null) {
            return number.longValue();
        }
        return -1L;
    }

    @NeverInline
    public static long A0A(Number number) {
        if (number != null) {
            return number.longValue();
        }
        return 0L;
    }

    public static Activity A0B(C0M4 c0m4) {
        return ((C1GO) c0m4.get()).A0C();
    }

    public static Activity A0C(C0M4 c0m4) {
        return ((AbstractC90794Lp) c0m4.get()).A0B();
    }

    public static Intent A0D(Uri.Builder builder, String str) {
        Intent intent = new Intent(str);
        intent.setData(builder.build());
        return intent;
    }

    @NeverInline
    public static Resources A0E() {
        return (Resources) C272118f.A01(65574);
    }

    public static SQLiteDatabase A0F(C0M4 c0m4) {
        return ((C44A) c0m4.get()).A00.AVx();
    }

    public static Rect A0G(Bitmap bitmap, int i) {
        return new Rect(i, i, bitmap.getWidth(), bitmap.getHeight());
    }

    @NeverInline
    public static Uri A0H(String str, C0K4 c0k4) {
        return C0C4.A01((C83953vD) c0k4.getValue(), str);
    }

    @NeverInline
    public static Handler A0I(C273418w c273418w) {
        return (Handler) c273418w.A00.get();
    }

    @NeverInline
    public static C1SJ A0J() {
        return (C1SJ) C272118f.A01(16618);
    }

    @NeverInline
    public static InterfaceC12540aG A0K() {
        return (InterfaceC12540aG) C272118f.A01(16518);
    }

    public static FbUserSession A0L() {
        return C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
    }

    @NeverInline
    public static FbUserSession A0M(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static FbUserSession A0N(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    @NeverInline
    public static C45761zk A0O() {
        return (C45761zk) C272118f.A01(16710);
    }

    public static C46980MZa A0P(C0M4 c0m4, AnonymousClass473 anonymousClass473) {
        c0m4.get();
        return (C46980MZa) C1C7.A04(anonymousClass473, 132734);
    }

    public static C273418w A0Q(int i) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        return C273318u.A01(contextA00, i);
    }

    public static C1GB A0R(C1GB c1gb) {
        if (c1gb != null) {
            return c1gb.makeShallowCopy();
        }
        return null;
    }

    public static C29X A0S(Integer num, float f, int i) {
        return new C29X(null, new C61672qw(num, f, i));
    }

    public static AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo A0T(C104134tx c104134tx, Object obj) {
        C0CO.A02(c104134tx.A00);
        return (AggregatedRichMediaReliabilityLogger$RichMediaReliabilityInfo) c104134tx.A00.get(obj);
    }

    @NeverInline
    public static C866241k A0U(C136646ar c136646ar) {
        return ((OneLineComposerView) c136646ar.A0B).A0Z.A0P;
    }

    public static C122035or A0V(C273418w c273418w) {
        return (C122035or) c273418w.A00.get();
    }

    @NeverInline
    public static ThreadKey A0W(C136646ar c136646ar) {
        C180208df c180208df = c136646ar.A0I;
        if (c180208df != null) {
            return c180208df.A01;
        }
        return null;
    }

    public static ThreadSummary A0X(FbUserSession fbUserSession, C0M4 c0m4, ThreadKey threadKey) {
        return ((C876846i) c0m4.get()).A06(fbUserSession, threadKey);
    }

    public static MigColorScheme A0Y(Context context) {
        return (MigColorScheme) AbstractC272018e.A07(context, 66203);
    }

    public static MigColorScheme A0Z(Context context, int i) {
        C24750yX.A0C(context);
        return (MigColorScheme) AbstractC272018e.A07(context, i);
    }

    @NeverInline
    public static C28061Ce A0a(C273418w c273418w, C28061Ce c28061Ce) {
        return AbstractC462821t.A01((C462721s) c273418w.A00.get(), c28061Ce);
    }

    public static QuickPerformanceLogger A0b(C271918d c271918d) {
        return C41572Jjo.A00((C41572Jjo) c271918d.get());
    }

    @NeverInline
    public static C070909i A0c(C273418w c273418w) {
        return ((C06I) c273418w.A00.get()).A06();
    }

    public static C115585c8 A0d() {
        return (C115585c8) C272118f.A01(66242);
    }

    public static C43961wV A0e(View view, int i) {
        return C43961wV.A00((ViewStub) AbstractC07540Bh.A02(view, i));
    }

    public static C134166Rq A0f() {
        return (C134166Rq) C272118f.A01(69022);
    }

    public static ZeroBalancePingController A0g(C0M4 c0m4, C45K c45k, ZeroBalancePingController zeroBalancePingController) {
        zeroBalancePingController.A06(c45k);
        return (ZeroBalancePingController) c0m4.get();
    }

    @NeverInline
    public static C4GG A0h(HT4 ht4, Class cls, int i, int i2) {
        ImmutableList immutableListA0c = ht4.A0c(i, cls, i2);
        C24750yX.A0C(immutableListA0c);
        return immutableListA0c.iterator();
    }

    public static Class A0i(Object obj) {
        if (obj != null) {
            return obj.getClass();
        }
        return null;
    }

    @NeverInline
    public static Enum A0j(Enum r1, String str, JSONObject jSONObject) {
        Enum enumA00 = EnumHelper.A00(jSONObject.optString(str), r1);
        C24750yX.A0C(enumA00);
        return enumA00;
    }

    public static IllegalArgumentException A0k(String str, long j) {
        return new IllegalArgumentException(AbstractC10760Rg.A0W(str, j));
    }

    @NeverInline
    public static Object A0l(int i) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        return AbstractC272018e.A07(contextA00, i);
    }

    @NeverInline
    public static Object A0m(C1Ae c1Ae, AnonymousClass473 anonymousClass473, int i) {
        return C1C7.A03(c1Ae.A00.A00, anonymousClass473, i);
    }

    public static Object A0n(Class cls) {
        return cls.getMethod("create", null).invoke(null, null);
    }

    public static String A0o(int i, int i2, String str) {
        return str.subSequence(i2, i + 1).toString();
    }

    public static String A0p(C137606cY c137606cY) {
        String str = c137606cY.A06.A01().A00;
        Preconditions.checkNotNull(str);
        return str;
    }

    @NeverInline
    public static String A0q(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        String strBGH = fbSharedPreferences.BGH(c28051Cd);
        return strBGH == null ? "" : strBGH;
    }

    public static String A0r(AbstractC38141kx abstractC38141kx, String str) {
        return C0FA.A0J(abstractC38141kx.A0G(str), null);
    }

    @NeverInline
    public static String A0s(Object obj) {
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    @NeverInline
    public static String A0t(String str) {
        String upperCase = str.toUpperCase(Locale.ROOT);
        C24750yX.A0C(upperCase);
        return upperCase;
    }

    @NeverInline
    public static String A0u(Locale locale, String str) {
        C24750yX.A0D(locale);
        String lowerCase = str.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }

    public static Iterator A0v(Parcel parcel, Set set) {
        parcel.writeInt(set.size());
        return set.iterator();
    }

    public static List A0w() {
        return AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.activate.event.ActivateEvent", "com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    public static List A0x() {
        return AbstractC16250gj.A1H("com.facebook.xapp.messaging.composer.event.ComposerEvent");
    }

    @NeverInline
    public static Map A0y(Object obj, Object obj2, C03R c03r) {
        return C05A.A0D(c03r, new C03R(obj, obj2));
    }

    @NeverInline
    public static ScheduledExecutorService A0z(C273418w c273418w) {
        return (ScheduledExecutorService) c273418w.A00.get();
    }

    @NeverInline
    public static C43081up A10() {
        return AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00));
    }

    public static void A11(long j) {
        if (Systrace.A0F(j)) {
            C0CT.A00(j, 820237276);
        }
    }

    public static void A12(ContentValues contentValues, TriState triState, String str) {
        contentValues.put(str, Integer.valueOf(triState.getDbValue()));
    }

    public static void A13(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A14(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A15(Context context, Intent intent, C072409y c072409y) {
        c072409y.A0D(intent, context.getClassLoader());
        c072409y.A00 = AbstractC061404v.A00();
    }

    public static void A16(SQLiteDatabase sQLiteDatabase, C44n c44n, String str) {
        sQLiteDatabase.delete(str, c44n.A01(), c44n.A02());
    }

    @NeverInline
    public static void A17(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @NeverInline
    public static void A18(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg) {
        c62112rg.A5q(anonymousClass088, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
        c62112rg.A7h(abstractC09640Lv, "thread");
    }

    public static void A19(C62112rg c62112rg, ThreadKey threadKey) {
        c62112rg.A6X("user_id", Long.valueOf(threadKey.A05));
    }

    public static void A1A(InterfaceC17960lN interfaceC17960lN, C48c c48c, C28051Cd c28051Cd) {
        c48c.CkB(c28051Cd, interfaceC17960lN.now());
        c48c.commit();
    }

    @NeverInline
    public static void A1B(C84793wt c84793wt, boolean z) {
        c84793wt.A04 = 0L;
        c84793wt.A0F(z);
    }

    @NeverInline
    public static void A1C(C64Z c64z, Object obj) {
        c64z.A05(ImmutableList.m411of(obj), "style_list");
    }

    public static void A1D(C0M4 c0m4) {
        synchronized (((C1NX) c0m4.get())) {
        }
    }

    public static void A1E(C273418w c273418w) {
        C1BN.A06((InterfaceC90234Iy) c273418w.A00.get());
    }

    public static void A1F(MJX mjx, Map map, int i) {
        map.put(mjx.value, String.valueOf(i));
    }

    @NeverInline
    public static void A1G(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C48c c48cEdit = fbSharedPreferences.edit();
        c48cEdit.Co4(c28051Cd);
        c48cEdit.commit();
    }

    @NeverInline
    public static void A1H(C0NX c0nx, String str, Throwable th, int i) {
        InterfaceC09250Jq interfaceC09250JqACl = c0nx.ACl(str, i);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.report();
    }

    @NeverInline
    public static void A1I(C137236bs c137236bs, C80L c80l) {
        Integer num = C0RG.A00;
        AbstractC167517se.A02(c137236bs, new ComposeMessageUserFlowEvent(c80l, num, num));
    }

    @NeverInline
    public static void A1J(Object obj) {
        C24750yX.A0F(obj);
        C24750yX.A0G(obj, 0);
    }

    public static void A1K(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 2);
    }

    public static void A1L(Object obj, Object obj2) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, 3);
    }

    public static void A1M(Object obj, Object obj2) {
        C24750yX.A0G(obj, 5);
        C24750yX.A0G(obj2, 6);
    }

    @NeverInline
    public static void A1N(Object obj, Object obj2, int i) {
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(obj2, i);
    }

    public static void A1O(StringBuilder sb) {
        if (sb.length() > 0) {
            sb.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
    }

    @NeverInline
    public static void A1P(AbstractMap abstractMap, Map.Entry entry) {
        abstractMap.put(entry.getKey(), entry.getValue());
    }

    @NeverInline
    public static void A1Q(Map.Entry entry, Map map) {
        map.put(entry.getKey(), entry.getValue());
    }

    @NeverInline
    public static boolean A1R(int i) {
        return i == 1;
    }

    public static boolean A1S(int i) {
        return i < 0;
    }

    @NeverInline
    public static boolean A1T(int i, int i2) {
        return i == i2;
    }

    @NeverInline
    public static boolean A1U(int i, int i2) {
        return i != i2;
    }

    public static boolean A1V(Parcel parcel) {
        return parcel.readByte() != 0;
    }

    public static boolean A1W(C0M4 c0m4) {
        return ((C4BJ) c0m4.get()).BYw();
    }

    public static boolean A1X(C273418w c273418w) {
        return ((C1GO) c273418w.A00.get()).A0J();
    }

    @NeverInline
    public static boolean A1Y(C273418w c273418w) {
        return ((C1YA) c273418w.A00.get()).A00();
    }

    public static boolean A1Z(Object obj, long j) {
        return ((MobileConfigUnsafeContext) obj).Ac4(j);
    }

    @NeverInline
    public static Object[] A1a(long j, long j2) {
        return new Object[]{Long.valueOf(j), Long.valueOf(j2)};
    }

    @NeverInline
    public static C03R[] A1b(Object obj, Object obj2) {
        return new C03R[]{new C03R(obj, obj2)};
    }
}
