package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.preference.Preference;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.factory.GraphQLServiceFactory;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.dialog.ConfirmActionParams;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes7.dex */
public abstract class ECF {
    public static double A00(TreeJNI treeJNI) {
        return treeJNI.getDoubleValue(-1221029593);
    }

    public static double A01(TreeJNI treeJNI) {
        return treeJNI.getDoubleValue(-40300674);
    }

    public static double A02(TreeJNI treeJNI) {
        return treeJNI.getDoubleValue(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
    }

    public static double A03(TreeJNI treeJNI) {
        return treeJNI.getDoubleValue(121);
    }

    public static double A04(TreeJNI treeJNI) {
        return treeJNI.getDoubleValue(113126854);
    }

    @NeverInline
    public static int A05(MontageViewerFragment montageViewerFragment) {
        return montageViewerFragment.A0O.A0I();
    }

    @NeverInline
    public static int A06(AbstractCollection abstractCollection) {
        return abstractCollection.size() - 1;
    }

    public static long A07(TreeJNI treeJNI, int i) {
        return treeJNI.getIntValue(i);
    }

    public static long A08(ThreadSummary threadSummary) {
        return threadSummary.A0i.A0w();
    }

    public static Context A09(Fragment fragment) {
        Context context = fragment.getContext();
        C24750yX.A0F(context);
        return context;
    }

    @NeverInline
    public static Context A0A(InterfaceC76673fl interfaceC76673fl) {
        return (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
    }

    @NeverInline
    public static View A0B(Activity activity) {
        return activity.findViewById(R.id.content);
    }

    @NeverInline
    public static View A0C(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return layoutInflater.inflate(i, viewGroup, false);
    }

    public static TextView A0D(View view, int i) {
        return (TextView) view.findViewById(i);
    }

    public static C06A A0E(int i) {
        return new C06A(i);
    }

    public static C0A7 A0F(C0X0 c0x0) {
        return new C0A7(c0x0);
    }

    public static AbstractC62122ri A0G(C44U c44u, String str) {
        return c44u.A00.A3q(str);
    }

    public static C2R7 A0H(String str) {
        return new C2R7(str);
    }

    public static C56332fO A0I(C0JZ c0jz, int i) {
        return new C56332fO(c0jz, i);
    }

    public static C29931Lm A0J(AnonymousClass473 anonymousClass473, int i) {
        return new C29931Lm(anonymousClass473, i);
    }

    public static FbUserSession A0K(MontageViewerFragment montageViewerFragment) {
        FbUserSession fbUserSession = montageViewerFragment.A06;
        Preconditions.checkNotNull(fbUserSession);
        return fbUserSession;
    }

    public static FbUserSession A0L(EW4 ew4) {
        FbUserSession fbUserSession = ew4.A06;
        Preconditions.checkNotNull(fbUserSession);
        return fbUserSession;
    }

    public static C1CI A0M(C0M4 c0m4) {
        return (C1CI) c0m4.get();
    }

    public static HT4 A0N(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0Q(cls, i);
    }

    public static HT4 A0O(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0P(cls, i);
    }

    public static HT4 A0P(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0U(cls, i);
    }

    @NeverInline
    public static HT4 A0Q(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0R(cls, i);
    }

    @NeverInline
    public static C64Z A0R(GraphQLServiceFactory graphQLServiceFactory, String str, int i) {
        return (C64Z) graphQLServiceFactory.newTreeBuilder(str, C64Z.class, i);
    }

    public static C58462jc A0S(Iterator it) {
        return (C58462jc) it.next();
    }

    @NeverInline
    public static TreeBuilderJNI A0T(GraphQLServiceFactory graphQLServiceFactory, Class cls, String str, int i) {
        return (TreeBuilderJNI) graphQLServiceFactory.newTreeBuilder(str, cls, i);
    }

    public static C27801Bb A0U(Context context, int i) {
        return new C27801Bb(context, i);
    }

    public static C271918d A0V(C0LR c0lr, int i) {
        return new C271918d(c0lr, i);
    }

    public static C271918d A0W(InterfaceC76673fl interfaceC76673fl, int i) {
        return new C271918d(interfaceC76673fl, i);
    }

    public static C273418w A0X() {
        return C273518x.A00(16397);
    }

    @NeverInline
    public static C273418w A0Y() {
        return C273518x.A00(16414);
    }

    public static C273418w A0Z() {
        return C273518x.A00(16422);
    }

    @NeverInline
    public static C273418w A0a() {
        return C273518x.A00(16437);
    }

    public static C273418w A0b() {
        return C273518x.A00(16587);
    }

    public static C273418w A0c() {
        return C273518x.A00(16709);
    }

    public static C48212Al A0d(C0M4 c0m4) {
        return (C48212Al) c0m4.get();
    }

    public static C1OF A0e(C0M4 c0m4) {
        return (C1OF) c0m4.get();
    }

    public static C1072752b A0f(C0M4 c0m4) {
        return (C1072752b) c0m4.get();
    }

    public static C101144ns A0g(C0M4 c0m4) {
        return (C101144ns) c0m4.get();
    }

    public static FLX A0h(BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment) {
        return baseGroupInviteLinkJoinFragment.A1e().A04;
    }

    public static C40311pR A0i(F4M f4m) {
        C40311pR c40311pR = f4m.A01;
        C24750yX.A0F(c40311pR);
        return c40311pR;
    }

    public static Attachment A0j(List list, int i) {
        return (Attachment) list.get(i);
    }

    public static C5QF A0k(Message message) {
        return new C5QF(message);
    }

    public static C79113lz A0l() {
        return new C79113lz();
    }

    public static ThreadKey A0m(Iterator it) {
        return (ThreadKey) it.next();
    }

    public static C2MQ A0n(InterfaceC89344Er interfaceC89344Er) {
        return new C2MQ(interfaceC89344Er);
    }

    public static ThreadSummary A0o(Bundle bundle, String str) {
        return (ThreadSummary) bundle.getParcelable(str);
    }

    public static ThreadSummary A0p(ThreadKey threadKey, Object obj) {
        return ((C36611i3) obj).A05(threadKey);
    }

    public static ThreadSummary A0q(C2MQ c2mq) {
        return new ThreadSummary(c2mq);
    }

    public static MontageCard A0r(MontageBucket montageBucket) {
        return montageBucket.A02(montageBucket.A00);
    }

    @NeverInline
    public static MontageCard A0s(List list, int i) {
        return (MontageCard) list.get(i);
    }

    @NeverInline
    public static C51b A0t(User user) {
        return C51b.A00.A03(user);
    }

    public static C41321rL A0u(C0M4 c0m4) {
        return (C41321rL) c0m4.get();
    }

    @NeverInline
    public static MigColorScheme A0v(C0M4 c0m4) {
        return (MigColorScheme) c0m4.get();
    }

    public static C4A5 A0w(int i) {
        C272118f.A01(i);
        return C1CO.A03();
    }

    public static MailboxNullable A0x(Object obj) {
        return new MailboxNullable(obj);
    }

    public static UserFlowLogger A0y(C0M4 c0m4) {
        return (UserFlowLogger) c0m4.get();
    }

    public static C58942lE A0z(String str, byte b, short s) {
        return new C58942lE(str, b, s);
    }

    public static C133746Pz A10(C0M4 c0m4) {
        return (C133746Pz) c0m4.get();
    }

    public static User A11(C1CP c1cp) {
        return new User(c1cp);
    }

    public static HeterogeneousMap A12() {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        return C35811gf.A02();
    }

    public static AbstractC38141kx A13(AbstractC38141kx abstractC38141kx) {
        return abstractC38141kx.A0G("title");
    }

    @NeverInline
    public static ImmutableList A14(ImmutableList.Builder builder, Object obj) {
        builder.add(obj);
        return builder.build();
    }

    public static ImmutableMap.Builder A15() {
        return new ImmutableMap.Builder();
    }

    public static ImmutableMap A16(ImmutableMap.Builder builder, Object obj, Object obj2) {
        builder.put(obj, obj2);
        return builder.build();
    }

    public static C1F6 A17() {
        return new C1F6();
    }

    public static ListenableFuture A18(Object obj) {
        ListenableFuture listenableFutureA09 = C1E6.A09(obj);
        C24750yX.A0C(listenableFutureA09);
        return listenableFutureA09;
    }

    public static CharSequence A19(Preference preference) {
        CharSequence title = preference.getTitle();
        C24750yX.A0C(title);
        return title;
    }

    public static Long A1A(ThreadSummary threadSummary) {
        return Long.valueOf(threadSummary.A06);
    }

    public static Object A1B() {
        return AbstractC272018e.A05(66272);
    }

    public static Object A1C(List list) {
        C24750yX.A0C(list);
        return AbstractC12100Xa.A0V(list);
    }

    public static Object A1D(Future future) throws ExecutionException, InterruptedException {
        Object obj = future.get();
        C24750yX.A0C(obj);
        return obj;
    }

    public static String A1E(Resources resources, Object[] objArr, int i) throws Resources.NotFoundException {
        String string = resources.getString(i, objArr);
        C24750yX.A0C(string);
        return string;
    }

    public static String A1F(C1YE c1ye) {
        c1ye.A05("messaging.settings.mesettings.settingsitem.MeSettingsItemInterfaceSpec", "createSettingsRowItem");
        return "createSettingsRowItem";
    }

    public static String A1G(L7B l7b, int i) {
        return (String) l7b.A00(i);
    }

    public static String A1H(User user) {
        String str = user.A17;
        C24750yX.A0C(str);
        return str;
    }

    public static Throwable A1I(String str) {
        return new Throwable(str);
    }

    public static void A1J(Context context, C4N1 c4n1) {
        c4n1.A00 = context.getApplicationContext();
    }

    public static void A1K(Bundle bundle, Parcelable parcelable) {
        bundle.putParcelable("thread_key", parcelable);
    }

    @NeverInline
    public static void A1L(View view, MigColorScheme migColorScheme) {
        view.setBackgroundColor(migColorScheme.BHB());
    }

    public static void A1M(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "major_surface");
    }

    public static void A1N(C62112rg c62112rg, String str) {
        c62112rg.A7f("client_token", str);
    }

    public static void A1O(TreeBuilderJNI treeBuilderJNI, String str) {
        treeBuilderJNI.setString("id", str);
    }

    public static void A1P(C864640t c864640t, String str) {
        c864640t.A0D = str;
        c864640t.A0E = "POST";
    }

    public static void A1Q(C1Ae c1Ae, int i) {
        C273318u.A06(c1Ae.A00.A00, i);
    }

    public static void A1R(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD, AnonymousClass277 anonymousClass277) {
        abstractC88894Cm.A1z(anonymousClass277, enumC45451zD.sizeRes);
    }

    public static void A1S(ConfirmActionDialogFragment confirmActionDialogFragment, G5D g5d) {
        confirmActionDialogFragment.A00 = new ConfirmActionParams(g5d);
    }

    public static void A1T(C79113lz c79113lz, EnumC27841Bf enumC27841Bf, String str) {
        c79113lz.A0A = new UserKey(enumC27841Bf, str);
    }

    public static void A1U(NotificationScope notificationScope, Object obj, String str) {
        ((MailboxFutureImpl) obj).setNotification(str, notificationScope);
    }

    public static void A1V(ImmutableList.Builder builder, List list, int i) {
        builder.add(list.get(i));
    }

    public static void A1W(Object obj) {
        C2N6.A07(obj, "id");
    }

    public static void A1X(Object obj) {
        C2N6.A07(obj, "name");
    }

    public static void A1Y(Object obj) {
        C2N6.A07(obj, "title");
    }

    public static void A1Z(Object obj, Object obj2) {
        ((AbstractC62992t9) obj).set(obj2);
    }

    public static void A1a(String str) {
        C18960nH.A0G(str, "Incorrect usage of query builder. Query should only be built once.");
    }

    public static boolean A1b(ThreadSummary threadSummary) {
        return ThreadKey.A0a(threadSummary.A0i);
    }
}
