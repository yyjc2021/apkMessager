package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.Execution;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.MapMakerInternalMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.18P */
/* loaded from: classes2.dex */
public abstract class C18P {
    @NeverInline
    public static int A00(long j) {
        return (int) ((j >>> 48) & 63);
    }

    @NeverInline
    public static int A01(ECQ ecq, int i, int i2) {
        int iA09 = ecq.A09(i) + (i2 * 4);
        return iA09 + ecq.A01.getInt(iA09);
    }

    @NeverInline
    public static int A02(Number number) {
        C24750yX.A0G(number, 0);
        return number.intValue();
    }

    @NeverInline
    public static int A03(Number number) {
        if (number != null) {
            return number.intValue();
        }
        return 0;
    }

    @NeverInline
    public static int A04(Object obj, int i) {
        int iA00 = C0D8.A00(i);
        C24750yX.A0G(obj, 1);
        return iA00;
    }

    public static int A05(String str) {
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NeverInline
    public static int A06(String str) {
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public static int A07(StringBuilder sb, Object[] objArr, long j) {
        sb.append(j);
        sb.append(", with arg count ");
        int length = objArr.length;
        sb.append(length);
        sb.append(", and arg types: ");
        return length;
    }

    @NeverInline
    public static int A08(Iterator it) {
        return ((Number) it.next()).intValue();
    }

    public static int A09(ListIterator listIterator) {
        return ((String) listIterator.previous()).length();
    }

    @NeverInline
    public static int A0A(C0K4 c0k4) {
        return ((Number) c0k4.getValue()).intValue();
    }

    public static long A0B(long j) {
        return (((-1) ^ j) + (j >>> 7)) & (-72340172838076674L);
    }

    public static long A0C(long j) {
        return ((-1) ^ j) << 7;
    }

    public static long A0D(C0M4 c0m4) {
        return ((InterfaceC17960lN) c0m4.get()).now();
    }

    @NeverInline
    public static long A0E(C0M4 c0m4) {
        return ((C0Js) c0m4.get()).now();
    }

    @NeverInline
    public static long A0F(C0M4 c0m4) {
        return ((InterfaceC17960lN) c0m4.get()).now();
    }

    public static long A0G(long[] jArr, int i) {
        return (jArr[i >> 3] >> ((i & 7) << 3)) & 255;
    }

    @NeverInline
    public static Context A0H() {
        return FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public static View A0I(AnonymousClass488 anonymousClass488, Object obj) {
        C24750yX.A0G(obj, 0);
        return C2IU.A02(anonymousClass488, obj);
    }

    public static InterfaceC12540aG A0J(Object obj) {
        C24750yX.A0G(obj, 0);
        return AbstractC187008qz.A00();
    }

    @NeverInline
    public static FbUserSession A0K() {
        return ((C19p) C272118f.A01(66011)).A02();
    }

    @NeverInline
    public static FbUserSession A0L(Fragment fragment) {
        return ((C19p) C272118f.A01(66011)).A05(fragment);
    }

    @NeverInline
    public static C1I7 A0M() {
        return (C1I7) AbstractC272018e.A05(67032);
    }

    @NeverInline
    public static C16390h0 A0N(Context context) {
        C24750yX.A0G(context, 0);
        return C16320gt.A01(context);
    }

    @NeverInline
    public static C0NH A0O() {
        return (C0NH) C272118f.A01(65727);
    }

    @NeverInline
    public static InterfaceC17960lN A0P() {
        return (InterfaceC17960lN) C272118f.A01(131160);
    }

    public static C4JC A0Q(C4JC c4jc, String str, String str2) {
        return c4jc.A06(AbstractC10760Rg.A0Z(str, "/")).A06(AbstractC10760Rg.A0Z(str2, "/"));
    }

    public static C35701gQ A0R(Object obj) {
        C24750yX.A0G(obj, 0);
        return (C35701gQ) C272118f.A01(163937);
    }

    @NeverInline
    public static C36711iD A0S(Object obj) {
        C24750yX.A0G(obj, 0);
        return (C36711iD) AbstractC272018e.A05(68092);
    }

    @NeverInline
    public static MigColorScheme A0T(Context context) {
        return (MigColorScheme) AbstractC272018e.A08(context, null, 66203);
    }

    @NeverInline
    public static C48c A0U(C0M4 c0m4) {
        return ((FbSharedPreferences) c0m4.get()).edit();
    }

    @NeverInline
    public static C48c A0V(C0M4 c0m4) {
        return ((FbSharedPreferences) c0m4.get()).edit();
    }

    @NeverInline
    public static FbSharedPreferences A0W() {
        return (FbSharedPreferences) C272118f.A01(65663);
    }

    @NeverInline
    public static C0NX A0X() {
        return (C0NX) AbstractC272018e.A05(66216);
    }

    public static User A0Y() {
        return (User) AbstractC272018e.A05(66265);
    }

    public static C78553kt A0Z(C1YE c1ye) {
        c1ye.A05("messaging.threadlist.threadtimestamp.ThreadTimestampInterfaceSpec", "getTimestampTextConfig");
        c1ye.A00();
        return null;
    }

    public static C4GG A0a(Parcel parcel, ImmutableCollection immutableCollection) {
        parcel.writeInt(immutableCollection.size());
        return immutableCollection.iterator();
    }

    public static Boolean A0b(Object obj, long j) {
        return Boolean.valueOf(((MobileConfigUnsafeContext) obj).Ac4(j));
    }

    @NeverInline
    public static IllegalArgumentException A0c(String str) {
        return new IllegalArgumentException(AbstractC10760Rg.A0Z("Internal error, event not handled by this handler: ", str));
    }

    @NeverInline
    public static IllegalStateException A0d(Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        return new IllegalStateException(sb.toString());
    }

    @NeverInline
    public static NullPointerException A0e(Iterator it) {
        it.next();
        return new NullPointerException("getEndpoint");
    }

    @NeverInline
    public static Object A0f(Object obj, Map map) {
        return map.get(Integer.valueOf(obj.hashCode()));
    }

    @NeverInline
    public static Object A0g(Iterator it) {
        return ((Map.Entry) it.next()).getValue();
    }

    public static RuntimeException A0h(String str) {
        return new RuntimeException(AbstractC10760Rg.A0k("Invalid registry name \"", str, "\"!"));
    }

    public static String A0i() {
        String string = AbstractC066106z.A00().toString();
        C24750yX.A0C(string);
        return string;
    }

    public static String A0j(Parcel parcel) {
        if (parcel.readInt() != 0) {
            return parcel.readString();
        }
        return null;
    }

    public static String A0k(ThreadKey threadKey, GTG gtg) {
        return ((C112785Qg) gtg.A0S.get()).A01(threadKey);
    }

    public static String A0l(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A02("messaging.threadlist.core.threadsnippet.lastmessage.LastMessageSnippetImpl");
        return "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch";
    }

    public static String A0m(C1YE c1ye, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A02("messaging.threadlist.core.threadname.standard.StandardThreadNameImplementation");
        return "com.facebook.messaging.threadlist.plugins.core.ThreadlistCoreKillSwitch";
    }

    @NeverInline
    public static String A0n(String str, String str2, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    @NeverInline
    public static String A0o(StringBuilder sb) {
        sb.append(')');
        return sb.toString();
    }

    @NeverInline
    public static String A0p(StringBuilder sb) {
        sb.append(']');
        return sb.toString();
    }

    @NeverInline
    public static StringBuilder A0q(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("Surface ");
        sb.append(obj);
        return sb;
    }

    public static UnsupportedOperationException A0r(ThreadKey threadKey, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(threadKey.A06);
        return new UnsupportedOperationException(sb.toString());
    }

    @NeverInline
    public static HashSet A0s(Object obj, HashSet hashSet, Set set) {
        if (set.contains(obj)) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(set);
        hashSet2.add(obj);
        return hashSet2;
    }

    public static List A0t(Iterable iterable, ListIterator listIterator) {
        return AbstractC12100Xa.A0p(iterable, listIterator.nextIndex() + 1);
    }

    @NeverInline
    public static void A0u() {
        if (ComponentsSystrace.A00.Bc3()) {
            ComponentsSystrace.A00();
        }
    }

    @NeverInline
    public static void A0v() {
        ((C19p) C272118f.A01(66011)).A02();
    }

    public static void A0w(Parcel parcel, Parcelable parcelable, int i) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(parcelable, i);
        }
    }

    public static void A0x(Parcel parcel, Enum r3) {
        if (r3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(r3.ordinal());
        }
    }

    public static void A0y(Parcel parcel, Number number) {
        if (number == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(number.intValue());
        }
    }

    public static void A0z(Parcel parcel, Number number) {
        if (number == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(number.longValue());
        }
    }

    public static void A10(Parcel parcel, String str) {
        if (str == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(str);
        }
    }

    public static void A11(View view, MigColorScheme migColorScheme) {
        view.setBackground(new ColorDrawable(migColorScheme.BHB()));
    }

    public static void A12(C0NH c0nh, String str, String str2) {
        c0nh.DBH(new C09D(C09D.A01(str, str2)));
    }

    @NeverInline
    public static void A13(C0M4 c0m4, C48c c48c, C28051Cd c28051Cd) {
        c48c.CkB(c28051Cd, ((InterfaceC17960lN) c0m4.get()).now());
        c48c.commit();
    }

    @NeverInline
    public static void A14(C0M4 c0m4, C28051Cd c28051Cd, boolean z) {
        ((FbSharedPreferences) c0m4.get()).edit().putBoolean(c28051Cd, z).commit();
    }

    @NeverInline
    public static void A15(C1GB c1gb, String str) {
        ComponentsSystrace.A01(AbstractC10760Rg.A0Z(str, c1gb.getSimpleName()));
    }

    public static void A16(InterfaceC88804Cb interfaceC88804Cb, NavigationTrigger navigationTrigger, C29B c29b, C141006ie c141006ie) {
        c141006ie.A09 = navigationTrigger;
        c141006ie.A02(EnumC28021Bz.A2V);
        interfaceC88804Cb.Cg9(c29b, new ThreadViewParams(c141006ie));
    }

    @NeverInline
    public static void A17(C1YE c1ye) {
        long j = c1ye.A00;
        if (Systrace.A0F(j)) {
            C0CT.A00(j, -1763805368);
        }
    }

    @NeverInline
    public static void A18(C1YE c1ye) {
        long j = c1ye.A00;
        if (Systrace.A0F(j)) {
            C0CT.A00(j, 820237276);
        }
    }

    @NeverInline
    public static void A19(AbstractC62092re abstractC62092re, InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback) {
        if (interfaceExecutorC879147r.CtE(mailboxCallback)) {
            return;
        }
        abstractC62092re.A08();
    }

    @NeverInline
    public static void A1A(AbstractC62092re abstractC62092re, InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback, boolean z) {
        if (interfaceExecutorC879147r.CtE(mailboxCallback)) {
            return;
        }
        abstractC62092re.cancel(z);
    }

    public static void A1B(AbstractRunnableC50869Og6 abstractRunnableC50869Og6) {
        Execution.executeOnMainContext(abstractRunnableC50869Og6, 0, 0L, true);
    }

    public static void A1C(UserFlowLoggerImpl userFlowLoggerImpl, Object obj, Set set) {
        set.remove(obj);
        userFlowLoggerImpl.mOngoingBgCancellableFlows.remove(obj);
        userFlowLoggerImpl.mFlowMetadata.remove(obj);
    }

    @NeverInline
    public static void A1D(C4BG c4bg, InterfaceC88734Bq interfaceC88734Bq, String str) {
        String strA0k;
        Class<?> cls = c4bg.getClass();
        String name = cls.getName();
        if (name.length() > 80) {
            strA0k = cls.getSimpleName();
            C24750yX.A0C(strA0k);
        } else {
            strA0k = AbstractC10760Rg.A0k("<cls>", name, "</cls>");
        }
        interfaceC88734Bq.ABK(AbstractC10760Rg.A0Z(str, strA0k));
    }

    public static void A1E(EnumC681738u enumC681738u, Object[] objArr, Object[] objArr2, int i) {
        objArr2[i] = new EmojiSet.Metadata(enumC681738u, Collections.unmodifiableList(Arrays.asList(objArr)));
    }

    @NeverInline
    public static void A1F(InterfaceC461320w interfaceC461320w, MapMakerInternalMap.Segment segment, Object obj) {
        segment.modCount++;
        segment.map.A05.D63(interfaceC461320w, segment, obj);
    }

    @NeverInline
    public static void A1G(Class cls, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(cls.getName());
    }

    @NeverInline
    public static void A1H(Number number) {
        C1H9.A02(number.intValue(), C05A.A0E());
    }

    public static void A1I(Object obj, Object obj2) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, 2);
    }

    public static void A1J(Object obj, Object obj2) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, 3);
    }

    @NeverInline
    public static void A1K(Object obj, Object obj2) {
        C24750yX.A0G(obj, 4);
        C24750yX.A0G(obj2, 5);
    }

    public static void A1L(String str, Object obj) {
        if (Log.isLoggable(str, 3)) {
            String.valueOf(String.valueOf(obj));
        }
    }

    @NeverInline
    public static void A1M(String str, String str2, StringBuilder sb, int i, int i2) {
        sb.append(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
    }

    @NeverInline
    public static void A1N(String str, AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(((C81963r9) it.next()).A02(str));
    }

    @NeverInline
    public static boolean A1O() {
        return ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
    }

    @NeverInline
    public static boolean A1P(int i) {
        return ((Boolean) AbstractC272018e.A05(i)).booleanValue();
    }

    @NeverInline
    public static boolean A1Q(int i) {
        return ((Boolean) AbstractC272018e.A05(i)).booleanValue();
    }

    @NeverInline
    public static boolean A1R(Rect rect, MotionEvent motionEvent) {
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    @NeverInline
    public static boolean A1S(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    public static boolean A1T(Parcel parcel) {
        return parcel.readInt() == 1;
    }

    @NeverInline
    public static boolean A1U(InterfaceC90384Js interfaceC90384Js) {
        return ((Boolean) interfaceC90384Js.get()).booleanValue();
    }

    @NeverInline
    public static boolean A1V(AbstractC62092re abstractC62092re, InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback, boolean z) {
        boolean zCtE = interfaceExecutorC879147r.CtE(mailboxCallback);
        if (!zCtE) {
            abstractC62092re.cancel(z);
        }
        return zCtE;
    }

    @NeverInline
    public static boolean A1W(UserFlowLoggerImpl userFlowLoggerImpl, long j) {
        return userFlowLoggerImpl.mOngoingFlows.contains(Long.valueOf(j));
    }

    @NeverInline
    public static boolean A1X(Object obj, Map map) {
        return map.containsKey(Integer.valueOf(obj.hashCode()));
    }

    public static boolean A1Y(InterfaceC12750aj interfaceC12750aj) {
        return ((Boolean) interfaceC12750aj.get()).booleanValue();
    }

    public static boolean A1Z(C0K4 c0k4) {
        return ((Boolean) c0k4.getValue()).booleanValue();
    }

    @NeverInline
    public static Object[] A1a(Object obj, Object obj2, String str) {
        return new Object[]{obj, obj2, AbstractC10760Rg.A0k("`StreamReadConstraints.", str, "()`")};
    }

    public static Object[] A1b(AbstractList abstractList) {
        return new Object[]{abstractList.get(0), abstractList.get(1)};
    }
}
