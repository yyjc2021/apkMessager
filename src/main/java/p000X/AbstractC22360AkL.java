package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AkL */
/* loaded from: classes6.dex */
public abstract class AbstractC22360AkL {
    @NeverInline
    public static float A00(Resources resources, int i) {
        return resources.getDimension(i) / resources.getDisplayMetrics().density;
    }

    public static float A01(Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        C24750yX.A0G(obj2, 0);
        return fFloatValue;
    }

    public static int A02(Context context) {
        return context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19009f);
    }

    public static int A03(C0M4 c0m4) {
        return ((HTD) c0m4.get()).A07();
    }

    public static int A04(C0M4 c0m4) {
        return ((HTD) c0m4.get()).A05();
    }

    public static int A05(C49D c49d, double d) {
        return C2H6.A00(c49d.BAl(), Double.doubleToRawLongBits(d));
    }

    @NeverInline
    public static int A06(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        C24750yX.A0G(obj2, 0);
        return iIntValue;
    }

    public static int A07(Object[] objArr) {
        return ((Number) objArr[0]).intValue();
    }

    public static long A08() {
        return TimeUnit.DAYS.toMillis(1L);
    }

    public static long A09(ThreadKey threadKey) {
        if (threadKey != null) {
            return threadKey.A0w();
        }
        return 0L;
    }

    public static long A0A(String str) {
        if (str != null) {
            return Long.parseLong(str);
        }
        return 0L;
    }

    public static long A0B(InterfaceC23460v8 interfaceC23460v8, C0K8[] c0k8Arr, int i) {
        return ((Number) interfaceC23460v8.BMe(c0k8Arr[i])).longValue();
    }

    @NeverInline
    public static Application A0C() {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0K(contextA00, "null cannot be cast to non-null type android.app.Application");
        return (Application) contextA00;
    }

    public static Canvas A0D(C2D2 c2d2) {
        return new Canvas((Bitmap) c2d2.A09());
    }

    public static Typeface A0E(InterfaceC881248q interfaceC881248q, C29T c29t) {
        return AbstractC49822Hj.A04(c29t).A00(AbstractC480329m.A00(interfaceC881248q));
    }

    public static Parcelable.Creator A0F(Field field) {
        Object obj = field.get(null);
        if (obj instanceof Parcelable.Creator) {
            return (Parcelable.Creator) obj;
        }
        return null;
    }

    public static SpannableString A0G(C0DK c0dk, Object obj, String str) {
        c0dk.A06(obj, "[[learn-more]]", str, 33);
        return c0dk.A00();
    }

    public static C0A7 A0H(Fragment fragment) {
        C0X0 childFragmentManager = fragment.getChildFragmentManager();
        C24750yX.A0C(childFragmentManager);
        return new C0A7(childFragmentManager);
    }

    @NeverInline
    public static ViewModelStore A0I(Object obj) {
        return ((ViewModelStoreOwner) ((C0K4) obj).getValue()).getViewModelStore();
    }

    public static FbUserSession A0J(Activity activity, C273418w c273418w) {
        return ((C19p) c273418w.A00.get()).A03(activity);
    }

    public static C45761zk A0K(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return (C45761zk) C272118f.A01(16710);
    }

    public static C53E A0L(C53F c53f, InterfaceC162197iL interfaceC162197iL, C2H4 c2h4) {
        C53E c53eA06 = C53C.A06(c2h4.A00);
        c53eA06.A2S(interfaceC162197iL);
        c53eA06.A2R(c53f);
        return c53eA06;
    }

    public static C5M2 A0M(int i) {
        return new C5M2(new ColorDrawable(i));
    }

    public static HT4 A0N(HT4 ht4, Class cls, int i, int i2) {
        ImmutableList immutableListA0c = ht4.A0c(i, cls, i2);
        C24750yX.A0C(immutableListA0c);
        return (HT4) AbstractC12100Xa.A0V(immutableListA0c);
    }

    @NeverInline
    public static C2H4 A0O(C1GB c1gb, C41681s6 c41681s6) {
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(c1gb);
        return c2h4;
    }

    public static C2H4 A0P(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4) {
        c2h4.A00(c1gb);
        return new C2H4(c41681s6, new ArrayList());
    }

    public static LithoView A0Q(Fragment fragment) {
        return new LithoView(fragment.requireContext(), (AttributeSet) null);
    }

    public static C52122Sr A0R(Object obj) {
        return new C52122Sr(new Object[]{obj}, 2);
    }

    public static C52122Sr A0S(Object obj) {
        return new C52122Sr(new Object[]{obj}, 0);
    }

    public static C29X A0T(C29X c29x, int i, long j) {
        return new C29X(c29x, new C61682qx(C0RG.A06, i, j));
    }

    public static C29X A0U(C29X c29x, Integer num, int i) {
        return new C29X(c29x, new C61672qw(num, 0.0f, i));
    }

    public static C29X A0V(C29X c29x, Object obj) {
        return new C29X(c29x, new C50192Ix(C0RG.A00, obj));
    }

    public static C29X A0W(C29X c29x, Object obj, int i) {
        return new C29X(c29x, new C61692qy(C0RG.A1G, obj, i));
    }

    public static C2TT A0X(Object obj) {
        C45251ym c45251ym = (C45251ym) obj;
        C24750yX.A0G(c45251ym, 1);
        return C2TZ.A00(c45251ym);
    }

    public static C58G A0Y(C58H c58h, UBW ubw, C1083656w c1083656w) {
        c1083656w.A04 = ubw;
        c58h.A2P(c1083656w.A00());
        return c58h.A2N();
    }

    public static C22456Alw A0Z(C22454Alu c22454Alu, Object obj) {
        C22456Alw c22456Alw = (C22456Alw) obj;
        if (c22456Alw != null) {
            return C22456Alw.A00(null, null, null, c22454Alu, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -1025, 1, false, false, false, false, false, false, false);
        }
        return null;
    }

    public static C113085Ry A0a(C5Rw c5Rw, ThreadKey threadKey) {
        return C5Rw.A00(C2BG.A00, CallerContext.A0B("OpFetchThreadSummary"), c5Rw, threadKey);
    }

    public static GD9 A0b(C135276Vx c135276Vx) {
        GD9 gd9 = new GD9();
        gd9.A00(C135276Vx.A02(c135276Vx));
        return gd9;
    }

    public static C23061AwO A0c(BaseFragment baseFragment) {
        return C93784aG.A02(baseFragment.requireContext(), baseFragment.A1f());
    }

    public static MigColorScheme A0d(C41681s6 c41681s6, int i) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return (MigColorScheme) AbstractC272018e.A07(context, i);
    }

    public static C2HE A0e(C41681s6 c41681s6, C2H4 c2h4, C2HE c2he, int i) {
        c2h4.A00(c2he.A2N());
        return C2H9.A05(c41681s6, i);
    }

    public static C93934aX A0f(C41681s6 c41681s6, MigColorScheme migColorScheme, boolean z) {
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2a(z);
        c93934aXA05.A2P();
        return c93934aXA05;
    }

    public static InterfaceC76703fo A0g(C0M4 c0m4, long j) {
        return ((G7h) c0m4.get()).A00(j);
    }

    public static C2TK A0h(InterfaceC90334Jk interfaceC90334Jk) {
        return new C2TK(C49382Fo.A00, interfaceC90334Jk, 3, true);
    }

    public static MetaAiRsysSdkRealTimeSession A0i(C23332B4b c23332B4b) {
        return (MetaAiRsysSdkRealTimeSession) C23332B4b.A02(c23332B4b).A0R.getValue();
    }

    @NeverInline
    public static ComposerEvent A0j(Object obj) {
        C170877yM c170877yM = (C170877yM) obj;
        C24750yX.A0G(c170877yM, 0);
        return c170877yM.A01();
    }

    public static SettableFuture A0k(FbUserSession fbUserSession, InterfaceC89604Fx interfaceC89604Fx) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C24750yX.A0C(c1obA02);
        return c1obA02.A06(interfaceC89604Fx);
    }

    @NeverInline
    public static Boolean A0l(Object obj) {
        return Boolean.valueOf(!((Boolean) obj).booleanValue());
    }

    public static Integer A0m(Object obj) {
        return Integer.valueOf(((Number) obj).intValue() + 1);
    }

    public static Long A0n(long j) {
        return Long.valueOf(j * 1000);
    }

    public static Object A0o(Context context) {
        Object systemService = context.getSystemService("window");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return systemService;
    }

    public static String A0p() {
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null) {
            return c80113nmA00.A04;
        }
        return null;
    }

    public static String A0q(Context context) {
        return context.getResources().getString(2132026101);
    }

    public static String A0r(Resources resources, int i, int i2) {
        return resources.getQuantityString(i2, i, Integer.valueOf(i));
    }

    public static String A0s(Resources resources, User user, int i) {
        return resources.getString(i, user.A0a.firstName);
    }

    public static String A0t(String str, StringBuilder sb) {
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }

    public static List A0u(long j) {
        List listSingletonList = Collections.singletonList(Long.valueOf(j));
        C24750yX.A0C(listSingletonList);
        return listSingletonList;
    }

    public static C03R A0v(C62112rg c62112rg, Object obj, String str) {
        c62112rg.A7f("event", str);
        return new C03R("flow_type", obj);
    }

    public static C42811uK A0w(InterfaceC09350Kg interfaceC09350Kg) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        return c42811uK;
    }

    @NeverInline
    public static void A0x(int i, int i2, Object obj, Object obj2, Object obj3) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, i2);
        C24750yX.A0G(obj3, 3);
    }

    public static void A0y(Parcel parcel) {
        C24750yX.A0G(parcel, 0);
        parcel.writeInt(1);
    }

    public static void A0z(Parcel parcel, Enum r2) {
        C24750yX.A0G(parcel, 0);
        parcel.writeString(r2.name());
    }

    public static void A10(Parcel parcel, Number number) {
        parcel.writeInt(1);
        parcel.writeLong(number.longValue());
    }

    @NeverInline
    public static void A11(Fragment fragment) {
        fragment.requireActivity().B3B().A03();
    }

    public static void A12(Fragment fragment, FbFragmentActivity fbFragmentActivity) {
        fragment.setArguments(fbFragmentActivity.getIntent().getExtras());
    }

    public static void A13(MutableLiveData mutableLiveData, C273418w c273418w, Object obj) {
        ((C22G) c273418w.A00.get()).A00(mutableLiveData, obj);
    }

    public static void A14(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A01(anonymousClass088, "major_surface");
        abstractC09640Lv.A01(C2KO.A0i, "minor_surface");
    }

    public static void A15(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, C62112rg c62112rg, String str) {
        abstractC09640Lv.A02(abstractC09640Lv2, str);
        c62112rg.A7h(abstractC09640Lv, "target");
        c62112rg.Beo();
    }

    public static void A16(C62112rg c62112rg, boolean z) {
        c62112rg.A5N("is_e2ee", Boolean.valueOf(z));
        c62112rg.Beo();
    }

    public static void A17(C0M4 c0m4, String str, long j) {
        ((UserFlowLogger) c0m4.get()).flowAnnotateWithCrucialData(j, "ENTRY_POINT", str);
    }

    public static void A18(C273418w c273418w) {
        ((C2JA) c273418w.A00.get()).A00();
    }

    public static void A19(C273418w c273418w) {
        ((C37611jp) c273418w.A00.get()).A01();
    }

    public static void A1A(C273418w c273418w, long j) {
        ((UserFlowLogger) c273418w.A00.get()).flowEndSuccess(j);
    }

    @NeverInline
    public static void A1B(C273418w c273418w, Object obj) {
        c273418w.A00.get();
        C24750yX.A0G(obj, 0);
    }

    public static void A1C(C273418w c273418w, String str, long j) {
        ((UserFlowLogger) c273418w.A00.get()).flowMarkPoint(j, str);
    }

    public static void A1D(AbstractC88894Cm abstractC88894Cm, C29X c29x, Integer num, Object obj) {
        AbstractC49322Fi.A00(abstractC88894Cm, new C29X(c29x, new C50192Ix(num, obj)));
    }

    public static void A1E(C1GB c1gb, C41681s6 c41681s6, C44301x5 c44301x5, int i) {
        c1gb.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(i, i), View.MeasureSpec.makeMeasureSpec(i, i), c44301x5);
    }

    public static void A1F(C1GB c1gb, C45131yY c45131yY, C51502Pv c51502Pv) {
        c51502Pv.A05(c1gb);
        c51502Pv.A03();
        c45131yY.A01(c51502Pv.A01());
    }

    public static void A1G(C45441zC c45441zC) {
        c45441zC.A00(new Long(System.currentTimeMillis()));
    }

    public static void A1H(InterfaceC881248q interfaceC881248q, C6G4 c6g4, long j) {
        c6g4.A2V(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
    }

    public static void A1I(MigColorScheme migColorScheme, C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2p(migColorScheme);
        c2he.A2W();
        c2he.A2V();
    }

    public static void A1J(AbstractC62092re abstractC62092re, AbstractC62092re abstractC62092re2, InterfaceExecutorC879147r interfaceExecutorC879147r, MailboxCallback mailboxCallback, boolean z) {
        if (interfaceExecutorC879147r.CtE(mailboxCallback)) {
            return;
        }
        abstractC62092re.cancel(z);
        abstractC62092re2.cancel(z);
    }

    @NeverInline
    public static void A1K(C48c c48c, C29071Hm c29071Hm, String str, boolean z) {
        c48c.putBoolean(c29071Hm.A00(str), z).commit();
    }

    @NeverInline
    public static void A1L(C30501Oc c30501Oc, InterfaceC90574Ko interfaceC90574Ko) {
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
        c30501Oc.A00(interfaceC90574Ko);
    }

    public static void A1M(L02 l02, C36443HSz c36443HSz, InterfaceC44543KyP interfaceC44543KyP, Object obj) {
        C118825ig c118825ig = (C118825ig) obj;
        c36443HSz.A03(c118825ig);
        AbstractC36766Hcw.A01(l02, c118825ig, c36443HSz.A01(), interfaceC44543KyP);
    }

    public static void A1N(Object obj, Object obj2) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, 4);
    }

    public static void A1O(Object obj, Object obj2) {
        C24750yX.A0G(obj, 3);
        C24750yX.A0G(obj2, 4);
    }

    public static void A1P(Object obj, Object obj2) {
        C24750yX.A0G(obj, 6);
        C24750yX.A0G(obj2, 7);
    }

    public static void A1Q(Object obj, Object obj2) {
        C24750yX.A0G(obj, 7);
        C24750yX.A0G(obj2, 8);
    }

    public static void A1R(Object obj, Object obj2) {
        C24750yX.A0G(obj, 13);
        C24750yX.A0G(obj2, 14);
    }

    public static void A1S(Object obj, Object obj2) {
        C24750yX.A0G(obj, 23);
        C24750yX.A0G(obj2, 24);
    }

    public static void A1T(Object obj, AbstractCollection abstractCollection, AbstractCollection abstractCollection2) {
        abstractCollection2.add(Boolean.valueOf(abstractCollection.add(obj)));
    }

    public static void A1U(float[] fArr, float f) {
        fArr[1] = f;
        fArr[2] = f;
        fArr[3] = f;
    }

    public static boolean A1V(GraphQlQueryParamSet graphQlQueryParamSet, String str) {
        C24750yX.A0G(str, 0);
        graphQlQueryParamSet.A06("thread_id", str);
        return false;
    }

    public static boolean A1W(C0M4 c0m4) {
        return ((C46M) c0m4.get()).BZJ();
    }

    @NeverInline
    public static boolean A1X(C1075453g c1075453g) {
        AbstractC42311tU.A00();
        return ((Boolean) c1075453g.A00).booleanValue();
    }

    public static boolean A1Y(C23924BRb c23924BRb, int i) {
        return c23924BRb != null && c23924BRb.A00() == i;
    }

    public static boolean A1Z(Object obj) {
        C24750yX.A0G(obj, 0);
        AbstractC272018e.A05(68418);
        return false;
    }

    @NeverInline
    public static boolean A1a(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C24750yX.A0G(obj2, 0);
        return zBooleanValue;
    }

    public static boolean A1b(String str) {
        C24750yX.A0G(str, 1);
        return str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible");
    }
}
