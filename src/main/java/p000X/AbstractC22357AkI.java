package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ShapeDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import dalvik.annotation.optimization.NeverInline;
import java.text.DateFormat;
import java.util.BitSet;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.AkI */
/* loaded from: classes6.dex */
public abstract class AbstractC22357AkI {
    public static double A00(C03R c03r) {
        return ((Number) c03r.first).doubleValue();
    }

    public static int A01(ECS ecs, int i) {
        return ecs.mResultSet.getInteger(i, 2);
    }

    @NeverInline
    public static int A02(ECS ecs, int i) {
        return ecs.mResultSet.getInteger(i, 3);
    }

    public static int A03(Object obj, Object obj2, int i) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 5);
        return 5;
    }

    public static int A04(C03R c03r) {
        return ((Number) c03r.first).intValue();
    }

    public static long A05() {
        return Double.doubleToRawLongBits(5.0d);
    }

    public static long A06() {
        C29Y c29y = C29X.A02;
        return Double.doubleToRawLongBits(16.0d);
    }

    public static long A07() {
        return Double.doubleToRawLongBits(48.0d);
    }

    public static long A08() {
        return Double.doubleToRawLongBits(44.0d);
    }

    public static long A09() {
        return Double.doubleToRawLongBits(100.0d);
    }

    public static long A0A() {
        return Double.doubleToRawLongBits(40.0d);
    }

    @NeverInline
    public static long A0B(Community community) {
        String str = community.A0U;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    public static Bitmap A0C(C2D2 c2d2) {
        return (Bitmap) c2d2.A09();
    }

    public static ShapeDrawable A0D(Context context, float f, int i) {
        return AbstractC50172Iv.A05(C0CS.A00(context, f), i);
    }

    @NeverInline
    public static ViewGroup A0E(Activity activity) {
        return (ViewGroup) activity.findViewById(R.id.content);
    }

    public static C0A7 A0F(FragmentActivity fragmentActivity) {
        return new C0A7(fragmentActivity.BH4());
    }

    @NeverInline
    public static C22G A0G(C273418w c273418w) {
        return (C22G) c273418w.A00.get();
    }

    public static AvatarArtifactRepository A0H(C273418w c273418w) {
        return (AvatarArtifactRepository) c273418w.A00.get();
    }

    public static C41681s6 A0I(Fragment fragment) {
        return new C41681s6(fragment.requireContext());
    }

    public static LithoView A0J(Fragment fragment, int i) {
        return (LithoView) AbstractC07540Bh.A02(fragment.mView, i);
    }

    public static C123295rH A0K(C51932Rw c51932Rw, C51932Rw c51932Rw2) {
        return new C123295rH(c51932Rw, c51932Rw2);
    }

    public static C51932Rw A0L(EnumC51922Rv enumC51922Rv, String str) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, str);
        c51932RwA00.A03(C2IU.A08);
        return c51932RwA00;
    }

    public static C480229l A0M(MigColorScheme migColorScheme) {
        return new C480229l(migColorScheme.BHB());
    }

    public static C27862DAx A0N(C273418w c273418w) {
        return (C27862DAx) c273418w.A00.get();
    }

    @NeverInline
    public static C81093pf A0O(C273418w c273418w) {
        return (C81093pf) c273418w.A00.get();
    }

    @NeverInline
    public static C34781ei A0P(C273418w c273418w) {
        return (C34781ei) c273418w.A00.get();
    }

    @NeverInline
    public static C45401z8 A0Q(C273418w c273418w) {
        return (C45401z8) c273418w.A00.get();
    }

    public static AdminActionsLoggingExtras A0R(ParcelableSecondaryData parcelableSecondaryData) {
        return (AdminActionsLoggingExtras) ParcelableSecondaryData.A01(parcelableSecondaryData, AdminActionsLoggingExtras.class, null);
    }

    public static C22724AqU A0S(C273418w c273418w) {
        return (C22724AqU) c273418w.A00.get();
    }

    public static DMU A0T(C273418w c273418w) {
        return (DMU) c273418w.A00.get();
    }

    @NeverInline
    public static C469124m A0U(C273418w c273418w) {
        return (C469124m) c273418w.A00.get();
    }

    @NeverInline
    public static AnonymousClass223 A0V(C273418w c273418w) {
        return (AnonymousClass223) c273418w.A00.get();
    }

    public static C37601jo A0W(C273418w c273418w) {
        return (C37601jo) c273418w.A00.get();
    }

    public static C27573Cxr A0X(C273418w c273418w) {
        return (C27573Cxr) c273418w.A00.get();
    }

    @NeverInline
    public static C22470AmA A0Y(C273418w c273418w) {
        return (C22470AmA) c273418w.A00.get();
    }

    @NeverInline
    public static MailboxFeature A0Z(C273418w c273418w) {
        return (MailboxFeature) c273418w.A00.get();
    }

    public static C4GJ A0a(AnonymousClass473 anonymousClass473) {
        return (C4GJ) AbstractC29061Hl.A06(anonymousClass473, 16585);
    }

    @NeverInline
    public static C59124Tic A0b(Object obj) {
        return new C59124Tic(Collections.singletonList(obj));
    }

    public static C61692qy A0c() {
        return new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1);
    }

    public static C2J8 A0d(C273418w c273418w) {
        return (C2J8) c273418w.A00.get();
    }

    public static C1OU A0e(C1OT c1ot, C1OT c1ot2) {
        return new C1OU(c1ot, c1ot2);
    }

    @NeverInline
    public static C48272Au A0f(C273418w c273418w) {
        return (C48272Au) c273418w.A00.get();
    }

    public static C39712Ith A0g(String str, String str2) {
        return new C39712Ith(AbstractC10760Rg.A0Z(str, str2));
    }

    public static Long A0h(ECS ecs, int i) {
        return ecs.mResultSet.getNullableLong(i, 8);
    }

    @NeverInline
    public static Long A0i(User user) {
        String str = user.A17;
        C24750yX.A0C(str);
        return AbstractC18180ln.A0g(str);
    }

    public static Object A0j(AbstractC63202tV abstractC63202tV, int i) {
        C24750yX.A0G(abstractC63202tV, i);
        return abstractC63202tV.A00(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY);
    }

    public static Object A0k(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C187438rn(i, c479229a, obj), objArr);
    }

    public static Object A0l(InterfaceC09350Kg interfaceC09350Kg) {
        return AbstractC43451vZ.A01(interfaceC09350Kg, 200L);
    }

    @NeverInline
    public static Object A0m(InterfaceC09350Kg interfaceC09350Kg) {
        return AbstractC43451vZ.A01(interfaceC09350Kg, 1000L);
    }

    @NeverInline
    public static String A0n(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 1);
    }

    public static String A0o(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 2);
    }

    public static String A0p(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 3);
    }

    @NeverInline
    public static String A0q(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 4);
    }

    @NeverInline
    public static String A0r(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 5);
    }

    @NeverInline
    public static String A0s(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 6);
    }

    @NeverInline
    public static String A0t(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 7);
    }

    @NeverInline
    public static String A0u(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 8);
    }

    public static String A0v(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 9);
    }

    @NeverInline
    public static String A0w(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 11);
    }

    @NeverInline
    public static String A0x(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 12);
    }

    public static String A0y(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 14);
    }

    @NeverInline
    public static String A0z(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 15);
    }

    public static String A10(ECS ecs, int i) {
        return ecs.mResultSet.getString(i, 16);
    }

    @NeverInline
    public static String A11(HTZ htz, String str, int i) {
        String string = htz.getString(i);
        return string != null ? string : str;
    }

    public static String A12(DateFormat dateFormat, long j) {
        return dateFormat.format(new Date(j));
    }

    public static C03R A13(Object obj, boolean z) {
        return new C03R(obj, Boolean.valueOf(z));
    }

    public static C03R A14(Object obj, boolean z) {
        return new C03R(obj, String.valueOf(z));
    }

    public static C0PP A15(InterfaceC09350Kg interfaceC09350Kg) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
        return new C0PP(C0AV.A02(interfaceC09350Kg));
    }

    public static C0VW A16(boolean z) {
        return new C0VW(Boolean.valueOf(z));
    }

    public static void A17(Activity activity, AnonymousClass473 anonymousClass473) {
        ((C36453HTn) AbstractC29061Hl.A06(anonymousClass473, 115244)).A01(activity);
    }

    public static void A18(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        dialogInterface.dismiss();
    }

    public static void A19(ImageView.ScaleType scaleType, C29X c29x, C49312Fh c49312Fh) {
        c49312Fh.A2T(scaleType);
        c49312Fh.A2P();
        AbstractC49322Fi.A00(c49312Fh, c29x);
    }

    public static void A1A(C62112rg c62112rg, long j) {
        c62112rg.A6X("consumer_id", Long.valueOf(j));
    }

    public static void A1B(GraphQlQueryParamSet graphQlQueryParamSet, int i) {
        graphQlQueryParamSet.A05("first", Integer.valueOf(i));
    }

    public static void A1C(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0K();
        abstractC88894Cm.A0X(0.0f);
    }

    public static void A1D(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0a(32.0f);
        abstractC88894Cm.A0p(32.0f);
    }

    public static void A1E(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0a(36.0f);
        abstractC88894Cm.A0p(36.0f);
    }

    public static void A1F(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A1A(C01882._name_removed__res_0x7f190015);
        abstractC88894Cm.A1K(C01882._name_removed__res_0x7f190015);
    }

    public static void A1G(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr) {
        AbstractC88894Cm.A05(bitSet, strArr, 8);
        abstractC88894Cm.A0D();
    }

    public static void A1H(AbstractC88894Cm abstractC88894Cm, BitSet bitSet, String[] strArr) {
        AbstractC88894Cm.A05(bitSet, strArr, 9);
        abstractC88894Cm.A0D();
    }

    public static void A1I(C41681s6 c41681s6, List list, int i) {
        C25508Bxk.A08(c41681s6, (C57162hE) list.get(i));
    }

    public static void A1J(C2H4 c2h4, Iterator it) {
        c2h4.A00((C1GB) it.next());
    }

    public static void A1K(EnumC26000CMu enumC26000CMu, EncryptedBackupsBaseFragment encryptedBackupsBaseFragment) {
        encryptedBackupsBaseFragment.A1u(enumC26000CMu.key, encryptedBackupsBaseFragment.A1a());
    }

    public static void A1L(MigColorScheme migColorScheme, C93934aX c93934aX, boolean z) {
        c93934aX.A2T(migColorScheme);
        c93934aX.A2a(z);
        c93934aX.A2Q();
    }

    public static void A1M(MigColorScheme migColorScheme, C93934aX c93934aX, boolean z) {
        c93934aX.A2T(migColorScheme);
        c93934aX.A2a(z);
        c93934aX.A2P();
    }

    public static void A1N(C2HE c2he) {
        c2he.A2V();
        c2he.A2Z();
        c2he.A2Q();
    }

    public static void A1O(C2HE c2he) {
        c2he.A2a();
        c2he.A2U();
        c2he.A2Q();
    }

    public static void A1P(Object obj) {
        C24750yX.A0F(obj);
        C24750yX.A0G(obj, 1);
    }

    public static void A1Q(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 13);
    }

    public static void A1R(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 16);
    }

    public static void A1S(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 22);
    }

    public static void A1T(Object obj, Object obj2, int i) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, i);
    }

    public static void A1U(InterfaceC23460v8 interfaceC23460v8, C0K8[] c0k8Arr, int i, long j) {
        interfaceC23460v8.D61(Long.valueOf(j), c0k8Arr[i]);
    }

    @NeverInline
    public static void A1V(InterfaceC880948m interfaceC880948m) {
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
    }

    public static boolean A1W(int i, int i2) {
        return i < i2;
    }

    public static boolean A1X(C41681s6 c41681s6) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return AbstractC49292Ff.A00(context);
    }

    public static boolean A1Y(Object obj) {
        C24750yX.A0G(obj, 2);
        return false;
    }

    public static boolean A1Z(Object obj) {
        C24750yX.A0G(obj, 2);
        return true;
    }

    @NeverInline
    public static boolean A1a(Object obj) {
        C24750yX.A0G(obj, 3);
        return true;
    }

    public static C113785Vk[] A1b(String str, long[] jArr, long j) {
        return new C113785Vk[]{new C113785Vk(str, jArr, 1, j)};
    }
}
