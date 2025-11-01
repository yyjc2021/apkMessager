package p000X;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.groups.create.model.CreateGroupFragmentParams;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsComposerView;
import com.facebook.messaging.montage.viewer.replystatus.MontageViewerReplyStatusView;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.orca.notify.MessagesNotificationManager;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class ECG {
    public static int A00() {
        return AbstractC066106z.A00().hashCode();
    }

    @NeverInline
    public static int A01(TreeJNI treeJNI) {
        return treeJNI.getIntValue(-1106363674);
    }

    @NeverInline
    public static int A02(TreeJNI treeJNI) {
        return treeJNI.getIntValue(-1019779949);
    }

    public static int A03(AbstractC78133k5 abstractC78133k5, String str) {
        abstractC78133k5.A22();
        return str.hashCode();
    }

    public static Notification A04(C1518078k c1518078k) {
        Notification notificationA06 = c1518078k.A06();
        C24750yX.A0C(notificationA06);
        return notificationA06;
    }

    public static Context A05(Fragment fragment, Object obj) {
        Preconditions.checkNotNull(obj);
        return fragment.requireContext();
    }

    public static Uri A06(Uri.Builder builder) {
        Uri uriBuild = builder.build();
        C24750yX.A0C(uriBuild);
        return uriBuild;
    }

    public static Bundle A07() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new Bundle();
    }

    @NeverInline
    public static TextView A08(View view, int i) {
        return (TextView) AbstractC07540Bh.A02(view, i);
    }

    public static C1EZ A09(C1ER c1er, boolean z) {
        C1EZ c1ezA00 = C1ER.A00(c1er, z);
        C24750yX.A0C(c1ezA00);
        return c1ezA00;
    }

    public static C85303yD A0A(FbUserSession fbUserSession, C84793wt c84793wt) {
        return C1O9.A02(fbUserSession).A03(c84793wt);
    }

    @NeverInline
    public static C271818c A0B() {
        return new C271818c(16421);
    }

    public static C271818c A0C() {
        return new C271818c(16422);
    }

    @NeverInline
    public static C271818c A0D() {
        return new C271818c(16436);
    }

    public static C271818c A0E() {
        return new C271818c(16587);
    }

    public static C271918d A0F(int i) {
        return new C271918d((InterfaceC76673fl) null, i);
    }

    public static C273418w A0G() {
        return C273518x.A00(65723);
    }

    public static C273418w A0H() {
        return C273518x.A00(66086);
    }

    public static C273418w A0I() {
        return C273518x.A00(66918);
    }

    public static C273418w A0J() {
        return C273518x.A00(67656);
    }

    public static C273418w A0K() {
        return C273518x.A00(68117);
    }

    public static C273418w A0L() {
        return C273518x.A00(68201);
    }

    public static C273418w A0M() {
        return C273518x.A00(131090);
    }

    public static C273418w A0N() {
        return C273318u.A00(100163);
    }

    @NeverInline
    public static C273418w A0O(Context context) {
        return C27791Ba.A00(context, 49494);
    }

    public static C273418w A0P(Context context) {
        return C27791Ba.A00(context, 65901);
    }

    public static C104234uA A0Q(C0M4 c0m4) {
        return (C104234uA) c0m4.get();
    }

    public static C28N A0R(C0M4 c0m4) {
        return (C28N) c0m4.get();
    }

    public static ThreadKey A0S(C51S c51s, UserKey userKey) {
        C24750yX.A0G(userKey, 0);
        return C51S.A00(c51s, userKey);
    }

    public static ThreadKey A0T(String str) {
        return ThreadKey.A0Q(str, true);
    }

    @NeverInline
    public static C2MQ A0U(ThreadKey threadKey) {
        C2MQ c2mq = new C2MQ();
        c2mq.A02(threadKey);
        return c2mq;
    }

    public static HXO A0V(EGJ egj) {
        return (HXO) egj.A1c.get();
    }

    public static MontageViewerReactionsComposerView A0W(EGJ egj) {
        return (MontageViewerReactionsComposerView) egj.A0p.A01();
    }

    @NeverInline
    public static MontageViewerReplyStatusView A0X(MontageViewerFragment montageViewerFragment) {
        return (MontageViewerReplyStatusView) montageViewerFragment.A0U.A01();
    }

    public static C52 A0Y(EnumC34131dQ enumC34131dQ) {
        return new C52(enumC34131dQ, C29V.A09);
    }

    public static EMV A0Z(ImmutableList immutableList) {
        return new EMV(immutableList, C0RG.A01);
    }

    public static NewMessageResult A0a(Bundle bundle) {
        return (NewMessageResult) bundle.getParcelable("newMessageResult");
    }

    public static NewMessageResult A0b(EnumC94414bQ enumC94414bQ, Message message, long j) {
        return new NewMessageResult(enumC94414bQ, message, null, null, j);
    }

    public static C141006ie A0c(ThreadKey threadKey) {
        C141006ie c141006ie = new C141006ie();
        c141006ie.A08 = threadKey;
        return c141006ie;
    }

    public static InterfaceC90164Io A0d(int i) {
        C272118f.A01(i);
        return C1CO.A08();
    }

    public static InterfaceC90164Io A0e(C271918d c271918d) {
        c271918d.get();
        return C1CO.A08();
    }

    public static MessagesNotificationManager A0f(C52532Vl c52532Vl) {
        return (MessagesNotificationManager) c52532Vl.A03.get();
    }

    public static ContextualProfileLoggingData A0g(ThreadKey threadKey, ImmutableMap immutableMap, String str, String str2) {
        return new ContextualProfileLoggingData(threadKey, immutableMap, str, str2, false);
    }

    public static AbstractC38141kx A0h(C867842a c867842a) {
        c867842a.A03();
        return c867842a.A01();
    }

    public static C77173i9 A0i() {
        return new C77173i9(C38941mF.A00);
    }

    public static ImmutableList.Builder A0j(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return ImmutableList.builder();
    }

    public static ListenableFuture A0k(AnonymousClass469 anonymousClass469, Callable callable) {
        ListenableFuture listenableFutureSubmit = anonymousClass469.submit(callable);
        C24750yX.A0C(listenableFutureSubmit);
        return listenableFutureSubmit;
    }

    public static IllegalStateException A0l() {
        return new IllegalStateException("No valid item to visit!");
    }

    public static Integer A0m() {
        return 22;
    }

    public static Integer A0n(String str) {
        return Integer.valueOf(Integer.parseInt(str));
    }

    @NeverInline
    public static Long A0o(CQLResultSet cQLResultSet, int i, int i2) {
        return Long.valueOf(cQLResultSet.getLong(i, i2));
    }

    public static Object A0p() {
        return C272118f.A01(65574);
    }

    @NeverInline
    public static Object A0q() {
        return C272118f.A01(65733);
    }

    public static Object A0r(Fragment fragment, AnonymousClass473 anonymousClass473, int i) {
        return C1C7.A02(fragment.requireContext(), anonymousClass473, i);
    }

    public static Object A0s(C0M4 c0m4) {
        Object obj = c0m4.get();
        C24750yX.A0C(obj);
        return obj;
    }

    public static Object A0t(C0M4 c0m4) {
        Preconditions.checkNotNull(c0m4);
        return c0m4.get();
    }

    public static Object A0u(Future future) {
        return ((AbstractC1519679d) future.get()).A03;
    }

    public static String A0v(Context context, int i) {
        return context.getResources().getString(i);
    }

    public static String A0w(Resources resources) {
        return resources.getString(2132022450);
    }

    public static String A0x(Resources resources) {
        return resources.getString(2132026101);
    }

    public static String A0y(HT4 ht4) {
        return ht4.A0t(-2061635299);
    }

    public static String A0z(HT4 ht4) {
        return ht4.A0t(-1690722221);
    }

    public static String A10(HT4 ht4, String str, int i) {
        return ht4.A0v(GraphQLStringDefUtil.A00(), str, i);
    }

    public static String A11(AbstractC38141kx abstractC38141kx, String str) {
        return abstractC38141kx.A0G(str).A0L();
    }

    public static String A12(Number number) {
        return String.valueOf(number.longValue());
    }

    public static String A13(Number number) {
        return Long.toString(number.longValue());
    }

    public static String A14(Iterator it) {
        return ((User) it.next()).A17;
    }

    public static ArrayList A15(Object obj) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        return arrayList;
    }

    public static BitSet A16(int i) {
        BitSet bitSet = new BitSet(i);
        bitSet.clear();
        return bitSet;
    }

    public static List A17(Map map) {
        return AbstractC12100Xa.A0m(map.values());
    }

    public static Set A18(Object[] objArr) {
        return AbstractC061004r.A0G(objArr);
    }

    public static void A19(int i) {
        new C271918d(i).get();
    }

    public static void A1A(View view, int i, int i2) {
        view.setLayoutParams(new ViewGroup.LayoutParams(i, i2));
    }

    public static void A1B(TextView textView, MigColorScheme migColorScheme) {
        textView.setTextColor(migColorScheme.BCT());
    }

    public static void A1C(LifecycleOwner lifecycleOwner, LiveData liveData, Function1 function1, int i) {
        liveData.observe(lifecycleOwner, new HUD(function1, i));
    }

    public static void A1D(LiveData liveData, MediatorLiveData mediatorLiveData, Function1 function1, int i) {
        mediatorLiveData.addSource(liveData, new HUD(function1, i));
    }

    public static void A1E(AbstractC09640Lv abstractC09640Lv, String str, long j) {
        abstractC09640Lv.A06(str, Long.valueOf(j));
    }

    public static void A1F(C84783ws c84783ws, String str, int i) {
        c84783ws.A05(Integer.valueOf(i), str);
    }

    public static void A1G(TreeJNI treeJNI, C2L6 c2l6, String str, int i) {
        c2l6.A0l(str, treeJNI.getDoubleValue(i));
    }

    public static void A1H(D8Q d8q, int i) {
        D8Q.A01(d8q, new C22392Aks(d8q, i));
    }

    public static void A1I(C2ME c2me, AbstractCollection abstractCollection) {
        abstractCollection.add(new ThreadParticipant(c2me));
    }

    public static void A1J(MontageViewerFragment montageViewerFragment, Integer num) {
        MontageViewerFragment.A0c(montageViewerFragment, AbstractC1079454y.A00(num));
    }

    public static void A1K(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.graph.contactinfomenu.viewprofilecontactmenuitem.ViewProfileContactMenuItemImplementation", str);
    }

    public static void A1L(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.contactstab.loader.montage.ContactsTabMontageLoader", str);
    }

    public static void A1M(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.communitymessaging.grouppromptaccessory.changetheme.ChangeThemeGroupPromptAccessoryImplementation", str);
    }

    public static void A1N(C1083656w c1083656w, String str) {
        c1083656w.A00 = str.hashCode();
    }

    public static void A1O(C5VS c5vs, ImmutableList.Builder builder) {
        builder.add((Object) new MediaResource(c5vs));
    }

    public static void A1P(ImmutableList.Builder builder, ImmutableList.Builder builder2) {
        builder2.addAll(builder.build());
    }

    public static void A1Q(ImmutableMap.Builder builder, Object obj, Object obj2) {
        builder.put(obj2, obj.toString());
    }

    public static void A1R(C1F6 c1f6, int i) {
        c1f6.A08(Integer.valueOf(i));
    }

    public static void A1S(AbstractC62992t9 abstractC62992t9, boolean z) {
        abstractC62992t9.set(Boolean.valueOf(z));
    }

    public static void A1T(Object obj, Map map, int i) {
        map.put(obj, String.valueOf(i));
    }

    public static boolean A1U(FbUserSession fbUserSession) {
        return GPP.A00().A03(fbUserSession);
    }

    public static boolean A1V(FbUserSession fbUserSession) {
        return GPP.A00().A05(fbUserSession);
    }

    public static boolean A1W(LWD lwd) {
        return C0A8.A01(lwd.A0V());
    }

    public static boolean A1X(CreateGroupFragmentParams createGroupFragmentParams) {
        return !AbstractC29281Ij.A0A(createGroupFragmentParams.A09);
    }

    @NeverInline
    public static boolean A1Y(C40311pR c40311pR, C28051Cd c28051Cd, boolean z) {
        return C40311pR.A02(c40311pR).Ac7(c28051Cd, z);
    }

    @NeverInline
    public static boolean A1Z(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        return fbSharedPreferences.Ac7(c28051Cd, true);
    }

    public static boolean A1a(Object obj, long j) {
        return !((MobileConfigUnsafeContext) obj).Ac4(j);
    }

    public static boolean A1b(String str, Object obj) {
        return str.equals(((FbUserSessionImpl) obj).A00);
    }
}
