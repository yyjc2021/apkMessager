package p000X;

import android.app.Notification;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class ECI {
    public static int A00(Context context, int i) {
        return C0DE.A01(context, i, context.getColor(C01872._name_removed__res_0x7f1802a5));
    }

    public static int A01(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        return parcel.readInt();
    }

    public static int A02(Parcel parcel, Parcelable.Creator creator, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(creator.createFromParcel(parcel));
        return i + 1;
    }

    public static int A03(Parcel parcel, Object obj) {
        obj.getClass().getClassLoader();
        return parcel.readInt();
    }

    public static int A04(ThreadKey threadKey) {
        return threadKey.A15() ? 1 : 3;
    }

    public static int A05(String str, int i) {
        return C24750yX.A00(str.charAt(i), 32);
    }

    public static long A06(String str) {
        if (str != null) {
            return Long.parseLong(str);
        }
        return -1L;
    }

    public static long A07(Iterator it) {
        return ((Number) it.next()).longValue();
    }

    public static long A08(List list, int i) {
        return ((Number) list.get(i)).longValue();
    }

    public static Context A09(InterfaceC76673fl interfaceC76673fl) {
        return (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
    }

    public static Intent A0A(Context context, Parcelable parcelable, Class cls) {
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra("thread_key", parcelable);
        return intent;
    }

    public static Uri.Builder A0B() {
        return new Uri.Builder().scheme("https");
    }

    public static TextView A0C(View view, int i) {
        View viewRequireViewById = view.requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        return (TextView) viewRequireViewById;
    }

    public static Fragment A0D(LWD lwd) {
        return lwd.A0V().A0a("msys_thread_fragment");
    }

    public static C34421dv A0E() {
        return (C34421dv) C272118f.A01(67655);
    }

    public static FbUserSession A0F(InterfaceC76673fl interfaceC76673fl) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static C0Js A0G() {
        return (C0Js) C272118f.A01(65750);
    }

    public static C06T A0H(AnonymousClass067 anonymousClass067, GraphQlCallInput graphQlCallInput, String str) {
        C06T c06tA02 = anonymousClass067.A02();
        c06tA02.A0I(graphQlCallInput.A03(), str);
        return c06tA02;
    }

    public static HT4 A0I(HT4 ht4, Class cls, int i, int i2) {
        HT4 ht42 = (HT4) ht4.A0L(i, cls, i2);
        C24750yX.A0F(ht42);
        return ht42;
    }

    public static LithoView A0J(Fragment fragment) {
        return new LithoView(fragment.requireContext(), (AttributeSet) null);
    }

    public static AnonymousClass575 A0K(InterfaceC163557ke interfaceC163557ke, Object obj) {
        return new AnonymousClass575(interfaceC163557ke, new C5E4(obj));
    }

    public static C34331dm A0L() {
        return (C34331dm) C272118f.A01(67365);
    }

    public static ThreadKey A0M(Parcel parcel) {
        return (ThreadKey) parcel.readParcelable(ThreadKey.class.getClassLoader());
    }

    public static ThreadKey A0N(FbUserSession fbUserSession, C0M4 c0m4, AbstractC38141kx abstractC38141kx) {
        return ((C126325wx) c0m4.get()).A02(fbUserSession, abstractC38141kx);
    }

    public static ThreadKey A0O(ThreadSummary threadSummary) {
        if (threadSummary != null) {
            return threadSummary.A0i;
        }
        return null;
    }

    @NeverInline
    public static ThreadKey A0P(Object obj, long j) {
        return ThreadKey.A0N(j, Long.parseLong(((FbUserSessionImpl) obj).A00));
    }

    public static ThreadParticipant A0Q(C79113lz c79113lz, C2ME c2me) {
        c2me.A01(c79113lz.A00());
        return new ThreadParticipant(c2me);
    }

    @NeverInline
    public static C30280EGi A0R(MontageViewerFragment montageViewerFragment) {
        C0M4 c0m4 = montageViewerFragment.A09;
        Preconditions.checkNotNull(c0m4);
        return (C30280EGi) c0m4.get();
    }

    public static C30185ECc A0S() {
        return (C30185ECc) C272118f.A01(100340);
    }

    public static EMV A0T() {
        return new EMV(ImmutableList.m410of(), C0RG.A01);
    }

    public static EMV A0U() {
        return new EMV(ImmutableList.m410of(), C0RG.A01);
    }

    public static EMV A0V(Object obj) {
        return new EMV(ImmutableList.m411of(obj), C0RG.A0C);
    }

    public static GLP A0W(C34655Gd8 c34655Gd8) {
        return (GLP) c34655Gd8.A06.A00.get();
    }

    public static GE9 A0X(AnonymousClass473 anonymousClass473) {
        return (GE9) C1C7.A05(anonymousClass473, 81932);
    }

    public static C23061AwO A0Y(Context context, C0M4 c0m4) {
        return ((C93784aG) c0m4.get()).A04(context);
    }

    public static AnonymousClass573 A0Z(ThreadSummary threadSummary, EMC emc) {
        C51332Ox c51332OxA03 = EMC.A03(threadSummary, emc);
        C53292Zf c53292Zf = AbstractC53282Ze.A06;
        C24750yX.A0D(c53292Zf);
        return EMC.A05(emc, c53292Zf, c51332OxA03);
    }

    public static C40461pg A0a() {
        return (C40461pg) C272118f.A01(65982);
    }

    public static InterfaceC90164Io A0b(C0M4 c0m4) {
        return C41321rL.A01((C41321rL) c0m4.get());
    }

    @NeverInline
    public static C0FN A0c(C273418w c273418w) {
        return ((C06I) c273418w.A00.get()).A04();
    }

    public static C072409y A0d(Context context, Intent intent) {
        C072409y c072409y = new C072409y();
        c072409y.A0D(intent, context.getClassLoader());
        return c072409y;
    }

    public static C58962lG A0e() {
        return new C58962lG(new C58952lF());
    }

    public static User A0f(C48332Ba c48332Ba, String str) {
        return c48332Ba.A00(new UserKey(EnumC27841Bf.FACEBOOK, str));
    }

    public static C31788EtO A0g(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getXappRow");
        c1ye.A00();
        return null;
    }

    public static AbstractC38141kx A0h(C273418w c273418w, AbstractC38141kx abstractC38141kx) {
        c273418w.A00.get();
        return abstractC38141kx.A0G("params");
    }

    public static ImmutableList.Builder A0i(Object obj) {
        C24750yX.A0G(obj, 0);
        return ImmutableList.builder();
    }

    public static ImmutableList A0j(Parcel parcel, Class cls) {
        return ImmutableList.copyOf((Collection) parcel.readArrayList(cls.getClassLoader()));
    }

    public static ImmutableList A0k(ImmutableList.Builder builder, Iterable iterable) {
        builder.addAll(iterable);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static C4GG A0l(HT4 ht4, Class cls, int i, int i2) {
        C4GG it = ht4.A0c(i, cls, i2).iterator();
        C24750yX.A0C(it);
        return it;
    }

    public static C4GG A0m(ImmutableCollection immutableCollection) {
        C24750yX.A0C(immutableCollection);
        C4GG it = immutableCollection.iterator();
        C24750yX.A0C(it);
        return it;
    }

    public static C2AC A0n(C0M4 c0m4, InterfaceC878647k interfaceC878647k, ListenableFuture listenableFuture) {
        return C2AA.A00(interfaceC878647k, listenableFuture, (Executor) c0m4.get());
    }

    public static C2AH A0o(C0M4 c0m4, Function function, ListenableFuture listenableFuture) {
        return C2AA.A02(function, listenableFuture, (Executor) c0m4.get());
    }

    public static ListenableFuture A0p(C1OB c1ob, C99824lL c99824lL, long j) {
        c99824lL.A07 = new C53582a8(j);
        return c1ob.A05(c99824lL, C1081055s.A01);
    }

    public static Integer A0q(Intent intent) {
        return AbstractC58222jC.A01(intent.getIntExtra("event", -1));
    }

    public static Integer A0r(AbstractC38141kx abstractC38141kx, String str) {
        return Integer.valueOf(abstractC38141kx.A0G(str).A06());
    }

    @NeverInline
    public static Long A0s() {
        return -1L;
    }

    public static Long A0t(ThreadKey threadKey) {
        if (threadKey != null) {
            return Long.valueOf(threadKey.A04);
        }
        return null;
    }

    public static Object A0u(int i) {
        return new C271818c(i).get();
    }

    @NeverInline
    public static Object A0v(Object obj) {
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        C24750yX.A0G(abstractC1519679d, 0);
        return abstractC1519679d.A03;
    }

    public static String A0w() {
        return C34831en.A00() ? "menu_tab" : "left_nav";
    }

    public static String A0x(Parcel parcel, Object obj) {
        obj.getClass().getClassLoader();
        return parcel.readString();
    }

    public static String A0y(F4L f4l) {
        FbUserSession fbUserSession = f4l.A00;
        Preconditions.checkNotNull(fbUserSession);
        return ((FbUserSessionImpl) fbUserSession).A00;
    }

    public static String A0z(A6P a6p) {
        return Long.toString(a6p.A0A.A02());
    }

    public static String A10(String str, String str2) {
        return (str == null || str.length() == 0) ? str2 : str;
    }

    public static String A11(Iterator it) {
        return ((ThreadParticipant) it.next()).A05.A0G.f3830id;
    }

    public static String A12(Iterator it) {
        return ((HT4) it.next()).A0m();
    }

    public static StringBuilder A13(Object obj) {
        C24750yX.A0G(obj, 0);
        return new StringBuilder();
    }

    public static Date A14(long j) {
        return new Date(j * 1000);
    }

    public static HashMap A15(Object obj, Object obj2) {
        return C05A.A03(new C03R(obj, obj2));
    }

    public static Iterator A16(MessagesNotificationManager messagesNotificationManager) {
        return ((C1073252j) messagesNotificationManager.A0D.get()).iterator();
    }

    @NeverInline
    public static Executor A17() {
        return (Executor) C272118f.A01(16398);
    }

    public static Executor A18() {
        return (Executor) C272118f.A01(16421);
    }

    public static ExecutorService A19() {
        return (ExecutorService) C272118f.A01(16421);
    }

    public static void A1A(long j, int i) {
        C22369AkV.A07(Long.valueOf(j), MapboxConstants.ANIMATION_DURATION_SHORT, i, 19);
    }

    public static void A1B(ContentValues contentValues, SQLiteDatabase sQLiteDatabase, C44n c44n, String str) {
        sQLiteDatabase.update(str, contentValues, c44n.A01(), c44n.A02());
    }

    public static void A1C(View view, ViewGroup viewGroup) {
        viewGroup.addView(view, new LinearLayout.LayoutParams(-1, -2));
    }

    public static void A1D(C1518078k c1518078k, AnonymousClass531 anonymousClass531, MessagingNotification messagingNotification, String str, int i) {
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        anonymousClass531.A08(notificationA06, messagingNotification, str, i);
    }

    public static void A1E(C0Kf c0Kf, Object obj, AbstractCollection abstractCollection) {
        if (c0Kf.test(obj)) {
            abstractCollection.add(obj);
        }
    }

    public static void A1F(C0Ma c0Ma, Enum r3) {
        c0Ma.A0C("entry_point", r3.name());
    }

    public static void A1G(Pj8 pj8, C141006ie c141006ie, int i, boolean z) {
        c141006ie.A0F = new ThreadPreviewParams(pj8, "", i, z);
    }

    public static void A1H(C62112rg c62112rg, Object obj) {
        if (obj != null) {
            c62112rg.A7f("thread_id", obj.toString());
        }
    }

    public static void A1I(C62112rg c62112rg, String str) {
        c62112rg.A7f("profile_event_type", str);
        c62112rg.A7f("profile_surface", "navigation");
    }

    public static void A1J(C84793wt c84793wt) {
        c84793wt.A0C(3600L);
        c84793wt.A0B(3600L);
    }

    public static void A1K(C84793wt c84793wt) {
        c84793wt.A0C(86400L);
        c84793wt.A0B(86400L);
    }

    @NeverInline
    public static void A1L(C0M4 c0m4, C4LW c4lw, ListenableFuture listenableFuture) {
        C1E6.A0E(c4lw, listenableFuture, (Executor) c0m4.get());
    }

    public static void A1M(C273418w c273418w) {
        ((C1CI) c273418w.A00.get()).A01();
    }

    public static void A1N(C1GB c1gb, C41681s6 c41681s6, LithoView lithoView) {
        lithoView.A12(ComponentTree.A01(c1gb, c41681s6).A00());
    }

    public static void A1O(AbstractC63092tJ abstractC63092tJ) {
        abstractC63092tJ.A0D(AbstractC63092tJ.A04(abstractC63092tJ).currentMonotonicTimestamp());
    }

    public static void A1P(GSX gsx, C1518378o c1518378o) {
        c1518378o.A03.add(new MenuDialogItem(gsx));
    }

    public static void A1Q(C1YE c1ye) {
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "init");
        c1ye.A00();
    }

    public static void A1R(C1YE c1ye) {
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "dispose");
        c1ye.A00();
    }

    public static void A1S(C1CP c1cp, String str, int i) {
        c1cp.A0h = new PicSquare(new PicSquareUrlWithSize(i, str));
    }

    public static void A1T(ImmutableList.Builder builder, Object obj, AbstractCollection abstractCollection) {
        if (abstractCollection.contains(obj)) {
            return;
        }
        abstractCollection.add(obj);
        builder.add(obj);
    }

    public static void A1U(String str, JSONObject jSONObject, boolean z) throws JSONException {
        String strValueOf = String.valueOf(z);
        if (strValueOf != null) {
            jSONObject.put(str, strValueOf);
        }
    }

    public static void A1V(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (next != null) {
            abstractCollection.add(next);
        }
    }

    public static boolean A1W() {
        return ((L77) C272118f.A01(65777)).A0B();
    }

    public static boolean A1X(Parcel parcel) {
        return parcel.readInt() == 1;
    }

    public static boolean A1Y(Parcel parcel) {
        return parcel.readInt() == 1;
    }

    public static boolean A1Z(Parcel parcel) {
        return parcel.readInt() == 1;
    }

    public static boolean A1a(C273418w c273418w, ThreadSummary threadSummary) {
        return ((C113355Tl) c273418w.A00.get()).A09(threadSummary);
    }

    public static boolean A1b(Future future) {
        return ((Boolean) future.get()).booleanValue();
    }
}
