package p000X;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messenger.neue.MainActivity;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Type;
import java.util.AbstractCollection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.3hP */
/* loaded from: classes3.dex */
public abstract class AbstractC76803hP {
    public static int A00(int i) {
        return ((int) (C4VX.A00((i + 1) << 28, 193428131138340668L) >>> 20)) - 1;
    }

    @NeverInline
    public static long A01(Object obj) {
        return Long.parseLong(((FbUserSessionImpl) obj).A00);
    }

    public static ContentValues A02() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("initial_fetch_complete", (Integer) 0);
        return contentValues;
    }

    public static Intent A03() {
        return new Intent();
    }

    public static Intent A04(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setExtrasClassLoader(MainActivity.class.getClassLoader());
        return intent;
    }

    public static Intent A05(Context context, Intent intent) {
        Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
        intent2.setExtrasClassLoader(MainActivity.class.getClassLoader());
        intent2.setData(intent.getData());
        return intent2;
    }

    @NeverInline
    public static C44827L7j A06() {
        return (C44827L7j) AbstractC272018e.A05(131714);
    }

    @NeverInline
    public static N3I A07(String str, String str2, String str3) {
        N3I n3i = new N3I(str);
        n3i.A02(str2, str3);
        return n3i;
    }

    public static C101184nw A08(String str, String str2) {
        return new C101184nw(str, str2, null, null, null, null, null, null, null, null, true, false, false, false, false);
    }

    public static HyperThriftBase A09(HyperThriftBase hyperThriftBase, int i) {
        return (HyperThriftBase) hyperThriftBase.A00(i);
    }

    public static ThreadKey A0A(String str, String str2) {
        return ThreadKey.A0N(Long.parseLong(str), Long.parseLong(str2));
    }

    public static InterfaceC90164Io A0B(InterfaceC90234Iy interfaceC90234Iy) {
        C1BN.A06(interfaceC90234Iy);
        return C1CO.A08();
    }

    @NeverInline
    public static C113475Ty A0C(C865541d c865541d) {
        C113475Ty c113475Ty = new C113475Ty((C113465Tw) c865541d.A0K.get());
        c113475Ty.A09(C865541d.A0W);
        c113475Ty.A05 = true;
        return c113475Ty;
    }

    @NeverInline
    public static AbstractC38111ku A0D(AbstractC63372to abstractC63372to, Type type) {
        return abstractC63372to._base._typeFactory.A0A(type);
    }

    @NeverInline
    public static C1FJ A0E(boolean z) {
        return new C1FJ(Boolean.valueOf(z));
    }

    public static Boolean A0F(Uri uri, String str) {
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter != null) {
            return Boolean.valueOf(Boolean.parseBoolean(queryParameter));
        }
        return null;
    }

    @NeverInline
    public static Object A0G(Context context) {
        return AbstractC272018e.A07(context, 65552);
    }

    public static RuntimeException A0H(XmlPullParser xmlPullParser) {
        return new RuntimeException(AbstractC10760Rg.A0V("XML parser error must be within a Constraint ", xmlPullParser.getLineNumber()));
    }

    @NeverInline
    public static String A0I(String str) {
        Locale locale = Locale.getDefault();
        C24750yX.A0C(locale);
        String lowerCase = str.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }

    public static String A0J(char[] cArr, int i, int i2) {
        return new String(cArr, i, i2);
    }

    public static HashMap A0K(Object obj) {
        return C05A.A03(new C03R("caller_class", obj));
    }

    public static List A0L() {
        return AbstractC16250gj.A1H("com.facebook.xapp.messaging.pre.event.PRELoggingEvent");
    }

    public static void A0M(Intent intent, Intent intent2, String str) {
        if (intent.hasExtra(str)) {
            intent2.putExtra(str, intent.getBooleanExtra(str, false));
        }
    }

    public static void A0N(Intent intent, Intent intent2, String str) {
        intent2.putExtra(str, intent.getStringExtra(str));
    }

    public static void A0O(Intent intent, Intent intent2, String str) {
        if (intent.hasExtra(str)) {
            intent2.putExtra(str, intent.getStringExtra(str));
        }
    }

    public static void A0P(Intent intent, String str, String str2) {
        intent.putExtra("group_id", str);
        intent.putExtra("community_id", str2);
    }

    public static void A0Q(ConstraintLayout constraintLayout, int i) {
        constraintLayout.A03 = i;
        constraintLayout.A02 = Integer.MAX_VALUE;
        constraintLayout.A01 = Integer.MAX_VALUE;
        constraintLayout.A0E = true;
        constraintLayout.A05 = 257;
    }

    public static void A0R(AnonymousClass088 anonymousClass088, AnonymousClass088 anonymousClass0882, AnonymousClass088 anonymousClass0883, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "major_surface");
        abstractC09640Lv.A01(anonymousClass0882, "minor_surface");
        abstractC09640Lv.A01(anonymousClass0883, "entry_point");
    }

    public static void A0S(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str) {
        c62112rg.A7f("client_token", null);
        c62112rg.A7f("ig_token", str);
        c62112rg.A7f("session_id", null);
        c62112rg.A5q(anonymousClass088, "on_feed_messaging_surface");
    }

    @NeverInline
    public static void A0T(C62112rg c62112rg, String str, String str2) {
        c62112rg.A6X(str2, Long.valueOf(Long.parseLong(str)));
    }

    @NeverInline
    public static void A0U(C62112rg c62112rg, String str, Map map) {
        c62112rg.A7f(str, (String) map.get(str));
    }

    public static void A0V(C0M4 c0m4, String str) {
        C186958qt c186958qt = (C186958qt) c0m4.get();
        C8oM.A01(C186958qt.A01(c186958qt)).BKZ(((C40531pn) ((C49W) c186958qt.A03.get())).A0A).ATA(str);
    }

    @NeverInline
    public static void A0W(C0G0 c0g0, AbstractCollection abstractCollection, long j) {
        abstractCollection.add(new C10460Pt(c0g0, j));
    }

    public static void A0X(AbstractC78133k5 abstractC78133k5, C4MV c4mv, EnumC38731lu enumC38731lu, StdDeserializer stdDeserializer, Class cls) {
        stdDeserializer.A11(c4mv, enumC38731lu, cls, abstractC78133k5.A1n(), AbstractC10760Rg.A0k("Integer value (", abstractC78133k5.A24(), ")"));
    }

    public static void A0Y(AbstractC78133k5 abstractC78133k5, String str) {
        abstractC78133k5.A1A().A03(str.length());
    }

    public static void A0Z(AbstractC63372to abstractC63372to, AbstractC65042x3 abstractC65042x3) {
        if (abstractC63372to.A07()) {
            C38991mN.A0J(abstractC65042x3.A0D(), abstractC63372to.A09(EnumC38841m5.A0L));
        }
    }

    public static boolean A0a(int i, int i2, boolean z) {
        if ((i & i2) != 0) {
            return false;
        }
        return z;
    }

    public static C101194nx[] A0b(String str) {
        return new C101194nx[]{new C101194nx(new String[]{str}, new String[]{""}, true)};
    }
}
