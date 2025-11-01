package p000X;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public abstract class ECH {
    @NeverInline
    public static int A00(int i) {
        return i != 0 ? 2 : 1;
    }

    public static int A01(String str) {
        return str.length() - 1;
    }

    public static long A02(Cursor cursor, String str) {
        return cursor.getLong(cursor.getColumnIndexOrThrow(str));
    }

    public static Context A03() {
        return (Context) AbstractC272018e.A06(66026);
    }

    public static Bundle A04(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(str, str2);
        return bundle;
    }

    public static Spannable A05(CharSequence charSequence) {
        return Spannable.Factory.getInstance().newSpannable(charSequence);
    }

    public static LayoutInflater A06(View view) {
        return LayoutInflater.from(view.getContext());
    }

    public static C0A7 A07(LWD lwd) {
        return new C0A7(lwd.A0V());
    }

    public static C35291fi A08(C273418w c273418w) {
        return (C35291fi) c273418w.A00.get();
    }

    public static InterfaceC17960lN A09() {
        return (InterfaceC17960lN) C272118f.A01(131160);
    }

    public static BlueServiceOperationFactory A0A(C273418w c273418w) {
        return (BlueServiceOperationFactory) c273418w.A00.get();
    }

    public static OperationResult A0B(Object obj) {
        OperationResult operationResult = (OperationResult) obj;
        C24750yX.A0G(operationResult, 0);
        return operationResult;
    }

    @NeverInline
    public static Tree A0C(TreeBuilderJNI treeBuilderJNI, String str, String str2, int i) {
        treeBuilderJNI.setString(str, str2);
        return treeBuilderJNI.getResult(C58462jc.class, i);
    }

    public static HT4 A0D(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0L(92645877, cls, i);
    }

    public static LithoView A0E(Fragment fragment) {
        return new LithoView(fragment.getContext(), (AttributeSet) null);
    }

    public static C1CR A0F(TreeJNI treeJNI) {
        return AbstractC65172xI.A00(treeJNI.getTypeName());
    }

    public static MessagingPerformanceLogger A0G(C273418w c273418w) {
        return (MessagingPerformanceLogger) c273418w.A00.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MontageAdsMediaInfo A0H(SingleMontageAd singleMontageAd, int i) {
        return (MontageAdsMediaInfo) singleMontageAd.A04.get(i);
    }

    public static C36611i3 A0I(AnonymousClass473 anonymousClass473) {
        return (C36611i3) C1C7.A04(anonymousClass473, 16671);
    }

    public static HRJ A0J(C273418w c273418w) {
        return (HRJ) c273418w.A00.get();
    }

    @NeverInline
    public static C140926iV A0K(C273418w c273418w) {
        return (C140926iV) c273418w.A00.get();
    }

    public static C5QF A0L(FbUserSession fbUserSession, ThreadKey threadKey, A6P a6p, String str) {
        return A6P.A05(fbUserSession, threadKey, a6p, str, 0L);
    }

    public static ThreadKey A0M(String str) {
        return ThreadKey.A0A(Long.parseLong(str));
    }

    public static C51S A0N(C273418w c273418w) {
        return (C51S) c273418w.A00.get();
    }

    public static ThreadParticipant A0O(Iterator it) {
        ThreadParticipant threadParticipant = (ThreadParticipant) it.next();
        C24750yX.A0F(threadParticipant);
        return threadParticipant;
    }

    public static AnonymousClass531 A0P(C273418w c273418w) {
        return (AnonymousClass531) c273418w.A00.get();
    }

    public static C40321pS A0Q(C273418w c273418w) {
        return (C40321pS) c273418w.A00.get();
    }

    public static C41321rL A0R(C273418w c273418w) {
        return (C41321rL) c273418w.A00.get();
    }

    public static GLA A0S(Context context, EnumC34131dQ enumC34131dQ, CharSequence charSequence, Class cls) {
        return GPK.A00(new Intent(context, (Class<?>) cls), enumC34131dQ, null, charSequence);
    }

    public static C34667GdL A0T(AnonymousClass473 anonymousClass473) {
        return (C34667GdL) C1C7.A04(anonymousClass473, 99468);
    }

    public static C93784aG A0U() {
        return (C93784aG) AbstractC272018e.A05(68401);
    }

    @NeverInline
    public static MigColorScheme A0V(Context context) {
        return (MigColorScheme) AbstractC272018e.A07(context, 66203);
    }

    public static FbSharedPreferences A0W() {
        return (FbSharedPreferences) C272118f.A01(65663);
    }

    public static C58942lE A0X(String str, byte b) {
        return new C58942lE(str, b, (short) 4);
    }

    public static C58942lE A0Y(String str, byte b) {
        return new C58942lE(str, b, (short) 5);
    }

    public static C58942lE A0Z(String str, byte b) {
        return new C58942lE(str, b, (short) 6);
    }

    public static C58942lE A0a(String str, byte b) {
        return new C58942lE(str, b, (short) 7);
    }

    public static C58942lE A0b(String str, byte b) {
        return new C58942lE(str, b, (short) 9);
    }

    public static C58942lE A0c(String str, byte b) {
        return new C58942lE(str, b, (short) 13);
    }

    public static C5LB A0d(C273418w c273418w) {
        return (C5LB) c273418w.A00.get();
    }

    @NeverInline
    public static C133746Pz A0e(C273418w c273418w) {
        return (C133746Pz) c273418w.A00.get();
    }

    public static C48332Ba A0f(AnonymousClass473 anonymousClass473) {
        return (C48332Ba) C1C7.A04(anonymousClass473, 65744);
    }

    public static Name A0g(List list, int i) {
        return ((User) list.get(i)).A0a;
    }

    public static User A0h() {
        return (User) AbstractC272018e.A05(66265);
    }

    public static User A0i(C273418w c273418w) {
        return (User) c273418w.A00.get();
    }

    @NeverInline
    public static C1CP A0j(User user) {
        C1CP c1cp = new C1CP();
        c1cp.A02(user);
        return c1cp;
    }

    public static C23K A0k(C273418w c273418w) {
        return (C23K) c273418w.A00.get();
    }

    public static AbstractC38141kx A0l(C0M4 c0m4, AbstractC38141kx abstractC38141kx) {
        c0m4.get();
        return abstractC38141kx.A0G("params");
    }

    public static AbstractC38141kx A0m(String str) {
        return C37991kY.A00().A0F(str);
    }

    public static ImmutableList A0n(Iterable iterable, Iterable iterable2) {
        return ImmutableList.copyOf(AbstractC88604Ay.A02(iterable, iterable2));
    }

    public static ListenableFuture A0o() {
        return C1E6.A09(ImmutableList.m410of());
    }

    @NeverInline
    public static AnonymousClass469 A0p(C273418w c273418w) {
        return (AnonymousClass469) c273418w.A00.get();
    }

    public static Integer A0q(TreeJNI treeJNI, int i) {
        return Integer.valueOf(treeJNI.getIntValue(i));
    }

    public static Integer A0r(Number number) {
        return Integer.valueOf(number.intValue());
    }

    public static Integer A0s(AbstractCollection abstractCollection) {
        return Integer.valueOf(abstractCollection.size());
    }

    public static Long A0t(C62112rg c62112rg, Long l, String str, int i) {
        c62112rg.A6X(str, l);
        return Long.valueOf(i);
    }

    public static String A0u(Context context, int i) {
        String string = context.getString(i);
        C2N6.A07(string, "title");
        return string;
    }

    public static String A0v(Context context, int i) {
        String string = context.getString(i);
        C2N6.A07(string, "description");
        return string;
    }

    public static String A0w(C273418w c273418w, AbstractC38141kx abstractC38141kx) {
        c273418w.A00.get();
        return C126325wx.A00(abstractC38141kx);
    }

    public static String A0x(MontageBucket montageBucket) {
        return String.valueOf(montageBucket.A01.A00);
    }

    public static String A0y(User user) {
        if (user != null) {
            return user.A17;
        }
        return null;
    }

    public static String A0z(AbstractC78133k5 abstractC78133k5, String str) {
        String strA04 = AbstractC39481nm.A04(abstractC78133k5);
        C2N6.A07(strA04, str);
        return strA04;
    }

    public static String A10(String str, Object obj) {
        return obj != null ? obj.toString() : str;
    }

    @NeverInline
    public static ArrayList A11(Map map) {
        return new ArrayList(map.size());
    }

    public static HashSet A12() {
        HashSet hashSet = new HashSet();
        ImmutableList.m410of();
        return hashSet;
    }

    public static HashSet A13(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return new HashSet();
    }

    public static Iterator A14(InterfaceC36412HRm interfaceC36412HRm) {
        return interfaceC36412HRm.AX6().iterator();
    }

    public static Iterator A15(ImmutableMap immutableMap) {
        return immutableMap.entrySet().iterator();
    }

    @NeverInline
    public static Set A16() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    @NeverInline
    public static Executor A17() {
        return (Executor) C272118f.A01(16398);
    }

    public static ExecutorService A18(C273418w c273418w) {
        return (ExecutorService) c273418w.A00.get();
    }

    public static C03b A19(Object obj, int i) {
        return AnonymousClass016.A01(new C22386Akm(obj, i));
    }

    public static void A1A(Context context, MessagingNotification messagingNotification) {
        ((C45E) C273318u.A05(context, 66317)).BmB(messagingNotification);
    }

    public static void A1B(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        parcel.readInt();
    }

    public static void A1C(View view) {
        C24750yX.A0F(view);
        view.setVisibility(8);
    }

    public static void A1D(AnonymousClass088 anonymousClass088, AnonymousClass088 anonymousClass0882, AbstractC09640Lv abstractC09640Lv, String str) {
        abstractC09640Lv.A01(anonymousClass088, str);
        abstractC09640Lv.A01(anonymousClass0882, "entry_point");
    }

    public static void A1E(C0Ma c0Ma, long j) {
        c0Ma.A0B("other_user_id", Long.valueOf(j));
    }

    public static void A1F(AbstractC09640Lv abstractC09640Lv, boolean z) {
        abstractC09640Lv.A03("has_blue_dot", Boolean.valueOf(z));
    }

    public static void A1G(C62112rg c62112rg, String str, String str2, String str3) {
        c62112rg.A7f(str, str2);
        c62112rg.A7f("thread_id", str3);
    }

    public static void A1H(C864640t c864640t, String str, List list) {
        c864640t.A0F = str;
        c864640t.A0J = list;
        c864640t.A06 = C0RG.A01;
    }

    public static void A1I(C0M4 c0m4) {
        ((C1CI) c0m4.get()).A01();
    }

    public static void A1J(C273418w c273418w, AbstractCollection abstractCollection) {
        abstractCollection.add(c273418w.A00.get());
    }

    public static void A1K(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr) {
        AbstractC88894Cm.A05(bitSet, strArr, 7);
        abstractC88894Cm.A0D();
    }

    public static void A1L(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr) {
        AbstractC88894Cm.A05(bitSet, strArr, 11);
        abstractC88894Cm.A0D();
    }

    public static void A1M(InterfaceC162297iV interfaceC162297iV, C5CH c5ch, ImmutableList.Builder builder, boolean z) {
        builder.add((Object) new C152467Be(interfaceC162297iV, c5ch, z));
    }

    public static void A1N(C5QF c5qf, ImmutableList.Builder builder) {
        builder.add((Object) new Message(c5qf));
    }

    public static void A1O(C5QF c5qf, String str) {
        c5qf.A09(new SecretString(str));
    }

    public static void A1P(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.navigation.drawerfoldersections.morefoldersection.MoreDrawerFolderImplementation", str);
    }

    public static void A1Q(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.contactstab.loader.customstatus.ContactsTabCustomStatusLoader", str);
    }

    public static void A1R(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.contactstab.loader.activenow.ContactsTabActiveNowLoader", str);
    }

    public static void A1S(MigColorScheme migColorScheme, C2HE c2he) {
        c2he.A2U();
        c2he.A2p(migColorScheme);
        c2he.A2Q();
    }

    public static void A1T(C133746Pz c133746Pz, int i) {
        c133746Pz.A02(new C152387Av(i));
    }

    public static void A1U(C1CP c1cp, ImmutableList.Builder builder) {
        builder.add((Object) new User(c1cp));
    }

    public static void A1V(Object obj) {
        Preconditions.checkNotNull(obj);
        C24750yX.A0G(obj, 0);
    }

    public static void A1W(Object obj) {
        ((AbstractC62992t9) obj).set(null);
    }

    public static void A1X(Object obj, int i, Object obj2) {
        System.arraycopy(obj, i, obj2, 27, 5);
    }

    public static void A1Y(Object obj, int i, Object obj2) {
        System.arraycopy(obj, i, obj2, 27, 25);
    }

    public static boolean A1Z(int i) {
        return i <= 0;
    }

    public static boolean A1a(Integer num, Object obj) {
        return C24750yX.areEqual(AbstractC1079454y.A00(num), obj);
    }

    public static boolean A1b(Object obj) {
        return Optional.fromNullable(obj).isPresent();
    }
}
