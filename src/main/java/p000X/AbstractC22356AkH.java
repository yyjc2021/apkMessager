package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.CQLResultSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AkH */
/* loaded from: classes6.dex */
public abstract class AbstractC22356AkH {
    public static double A00(C03R c03r) {
        return ((Number) c03r.second).doubleValue();
    }

    @NeverInline
    public static int A01(C41681s6 c41681s6, long j) {
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        return C2H6.A00(c41731sB, j);
    }

    public static int A02(C49D c49d, long j) {
        return C2H6.A00(c49d.BAl(), j);
    }

    public static int A03(Object obj) {
        C0CN c0cn = (C0CN) obj;
        int i = c0cn.element;
        c0cn.element = i + 1;
        return i;
    }

    @NeverInline
    public static int A04(C03R c03r) {
        return ((Number) c03r.second).intValue();
    }

    public static long A05() {
        return Double.doubleToRawLongBits(18.0d);
    }

    public static long A06() {
        return Double.doubleToRawLongBits(56.0d);
    }

    public static long A07() {
        return Double.doubleToRawLongBits(1.0d);
    }

    public static Context A08(InterfaceC881248q interfaceC881248q) {
        Context context = interfaceC881248q.AgU().A0C;
        C24750yX.A0C(context);
        return context;
    }

    public static Drawable A09(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, MigColorScheme migColorScheme) {
        return c45761zk.A0A(enumC34131dQ, migColorScheme.B7P());
    }

    public static Uri A0A(Uri.Builder builder, String str, String str2) {
        return builder.appendQueryParameter(str, str2).build();
    }

    public static Bundle A0B(FbFragmentActivity fbFragmentActivity) {
        return fbFragmentActivity.getIntent().getExtras();
    }

    public static Bundle A0C(Object obj, int i) {
        C24750yX.A0G(obj, i);
        return new Bundle();
    }

    public static DisplayMetrics A0D() {
        return Resources.getSystem().getDisplayMetrics();
    }

    public static ViewModelStoreOwner A0E(Object obj) {
        return (ViewModelStoreOwner) ((C0K4) obj).getValue();
    }

    @NeverInline
    public static C56332fO A0F(Object obj) {
        C56332fO c56332fO = (C56332fO) obj;
        C24750yX.A0G(c56332fO, 0);
        return c56332fO;
    }

    public static C2ON A0G(EnumC28021Bz enumC28021Bz, String str) {
        return AbstractC70593Md.A00(AbstractC136606an.A01(enumC28021Bz, str));
    }

    public static C2ON A0H(Object obj) {
        if (obj instanceof C2ON) {
            return (C2ON) obj;
        }
        return null;
    }

    public static C27480Cvp A0I(Object obj) {
        C27480Cvp c27480Cvp = (C27480Cvp) obj;
        C24750yX.A0G(c27480Cvp, 0);
        return c27480Cvp;
    }

    public static InterfaceC875145m A0J(Fragment fragment) {
        return AbstractC44921yC.A00(fragment.requireView());
    }

    @NeverInline
    public static C1287564u A0K(C41681s6 c41681s6, int i) {
        C24750yX.A0G(c41681s6, i);
        return new C1287564u(c41681s6);
    }

    public static C1GB A0L(C1GB c1gb) {
        if (c1gb != null) {
            return c1gb.makeShallowCopy();
        }
        return null;
    }

    public static C1GB A0M(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        return c41681s6.A02;
    }

    public static LithoView A0N(Context context) {
        return new LithoView(context, (AttributeSet) null);
    }

    public static C45141yZ A0O(C45131yY c45131yY, AbstractC874845h abstractC874845h) {
        c45131yY.A01(abstractC874845h);
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    public static EnumC45451zD A0P(MigColorScheme migColorScheme, C2HE c2he) {
        c2he.A2p(migColorScheme);
        c2he.A2Q();
        return EnumC45451zD.A05;
    }

    @NeverInline
    public static AiBotImmersivePreviewTabViewModel A0Q(B4l b4l) {
        return (AiBotImmersivePreviewTabViewModel) b4l.A07.getValue();
    }

    public static C22833AsR A0R(C273418w c273418w) {
        return (C22833AsR) c273418w.A00.get();
    }

    @NeverInline
    public static C23142Axt A0S(C23344B4p c23344B4p) {
        return (C23142Axt) c23344B4p.A0A.getValue();
    }

    public static DMR A0T(C273418w c273418w) {
        return (DMR) c273418w.A00.get();
    }

    @NeverInline
    public static C22F A0U(C273418w c273418w) {
        return (C22F) c273418w.A00.get();
    }

    @NeverInline
    public static ThreadKey A0V(Object obj) {
        ThreadKey threadKey = (ThreadKey) obj;
        C24750yX.A0G(threadKey, 0);
        return threadKey;
    }

    @NeverInline
    public static C36571hz A0W(AnonymousClass473 anonymousClass473) {
        return (C36571hz) AbstractC29061Hl.A06(anonymousClass473, 16670);
    }

    @NeverInline
    public static C23093Awz A0X(MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment) {
        return (C23093Awz) msgrQuicksnapComposerFragment.A0P.getValue();
    }

    public static C1DO A0Y(Object obj) {
        C24750yX.A0G(obj, 0);
        return C1DO.A0A;
    }

    @NeverInline
    public static C4GJ A0Z(C273418w c273418w) {
        return (C4GJ) c273418w.A00.get();
    }

    public static C28061Ce A0a(C28081Cg c28081Cg, C28061Ce c28061Ce, Object obj) {
        return c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) obj).A00);
    }

    public static C2HS A0b(long j) {
        return new C2HS(null, j);
    }

    public static AbstractC30254EFd A0c(Context context, View.OnClickListener onClickListener, MigColorScheme migColorScheme, EFW efw, String str) {
        return efw.A00(context, onClickListener, C29V.A07, migColorScheme, C0RG.A00, str);
    }

    @NeverInline
    public static DAV A0d(C28358DWb c28358DWb) {
        return (DAV) c28358DWb.A0O.getValue();
    }

    public static DAV A0e(DWZ dwz) {
        return (DAV) dwz.A0O.getValue();
    }

    @NeverInline
    public static C30501Oc A0f(Object obj) {
        C30501Oc c30501Oc = (C30501Oc) obj;
        C24750yX.A0G(c30501Oc, 0);
        return c30501Oc;
    }

    public static C140706i8 A0g(C23139Axq c23139Axq) {
        return (C140706i8) c23139Axq.A08.getValue();
    }

    @NeverInline
    public static Integer A0h(BaseBundle baseBundle, String str) {
        return Integer.valueOf(baseBundle.getInt(str));
    }

    public static Integer A0i(EnumC34131dQ enumC34131dQ, C45761zk c45761zk) {
        return Integer.valueOf(c45761zk.A04(enumC34131dQ));
    }

    @NeverInline
    public static Long A0j(BaseBundle baseBundle, String str) {
        return Long.valueOf(baseBundle.getLong(str));
    }

    @NeverInline
    public static Long A0k(ThreadKey threadKey) {
        return Long.valueOf(threadKey.A0x());
    }

    @NeverInline
    public static Object A0l(Fragment fragment, int i) {
        return C28231Dh.A01(fragment.requireContext(), i);
    }

    public static Object A0m(C41681s6 c41681s6, int i) {
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        return C28231Dh.A01(context, i);
    }

    public static Object A0n(L7B l7b, Map map, int i) {
        return map.get(l7b.A00(i));
    }

    public static Object A0o(Object obj, C0MS c0ms) {
        C24750yX.A0G(obj, 0);
        return c0ms.receiver;
    }

    public static String A0p(EditText editText) {
        return editText.getText().toString();
    }

    public static String A0q(Fragment fragment, Object obj, int i) {
        return fragment.getString(i, obj);
    }

    public static String A0r(HT4 ht4, int i) {
        String strA0t = ht4.A0t(i);
        return strA0t == null ? "" : strA0t;
    }

    public static String A0s(CQLResultSet cQLResultSet, int i, int i2) {
        return String.valueOf(cQLResultSet.getLong(i, i2));
    }

    public static String A0t(C49D c49d, Object obj, Object obj2, int i) {
        return AbstractC480029j.A0A(c49d, new Object[]{obj, obj2}, i);
    }

    public static String A0u(CharSequence charSequence, int i, int i2) {
        return charSequence.subSequence(i, i2).toString();
    }

    public static String A0v(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        return str;
    }

    @NeverInline
    public static String A0w(Object obj) {
        String str = (String) obj;
        C24750yX.A0G(str, 1);
        return str;
    }

    @NeverInline
    public static String A0x(Object obj) {
        return (String) ((C2JG) obj).A00();
    }

    @NeverInline
    public static ArrayList A0y(Object obj) {
        C24750yX.A0C(obj);
        return new ArrayList();
    }

    public static Iterator A0z(Object[] objArr) {
        return AbstractC16250gj.A1H(objArr).iterator();
    }

    public static List A10(BSR bsr, BSR bsr2, BSR bsr3) {
        return AbstractC16250gj.A1H(bsr, bsr2, bsr3);
    }

    @NeverInline
    public static C122715q4 A11(Function2 function2, C4D0 c4d0) {
        return AbstractC42681u7.A01(C0RG.A00, C0AR.A00, function2, c4d0);
    }

    @NeverInline
    public static C07290Ad A12(C0WF c0wf) {
        return new C07290Ad(null, c0wf);
    }

    public static C43081up A13(LifecycleOwner lifecycleOwner) {
        return AbstractC43061un.A00(lifecycleOwner, AbstractC43031uk.A01());
    }

    public static void A14(Parcel parcel, Iterator it, int i) {
        parcel.writeParcelable((Parcelable) it.next(), i);
    }

    public static void A15(View view, int i) {
        view.setLayoutParams(new FrameLayout.LayoutParams(i, i));
    }

    public static void A16(AnonymousClass088 anonymousClass088, C62112rg c62112rg) {
        c62112rg.A5q(anonymousClass088, "entry_point");
        c62112rg.Beo();
    }

    public static void A17(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str, String str2) {
        c62112rg.A7f(str, str2);
        c62112rg.A5q(anonymousClass088, "entrypoint");
    }

    @NeverInline
    public static void A18(C0Ma c0Ma, Long l) {
        c0Ma.A0B("persona_id", l);
        c0Ma.Beo();
    }

    public static void A19(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str, String str2) {
        abstractC09640Lv.A07(str, str2);
        c62112rg.A7h(abstractC09640Lv, "event_data");
    }

    public static void A1A(EnumC26010CNk enumC26010CNk, CNZ cnz, FbUserSession fbUserSession, C3L1 c3l1) {
        C3L1.A00(enumC26010CNk, c3l1.A00, cnz, fbUserSession, c3l1.A01, c3l1.A02);
    }

    public static void A1B(C53E c53e, C2H4 c2h4) {
        c53e.A0D();
        c2h4.A00(c53e.A00);
    }

    public static void A1C(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0p(24.0f);
        abstractC88894Cm.A0a(24.0f);
    }

    public static void A1D(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0p(32.0f);
        abstractC88894Cm.A0a(32.0f);
    }

    public static void A1E(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0p(36.0f);
        abstractC88894Cm.A0a(36.0f);
    }

    public static void A1F(C2H4 c2h4, C29X c29x, MigColorScheme migColorScheme, int i) {
        c2h4.A00(new C22721AqR(c29x, migColorScheme, i));
    }

    public static void A1G(C94074al c94074al, C2IH c2ih) {
        c94074al.A2Z(c2ih);
        c94074al.A2a(C2I4.A03);
    }

    public static void A1H(B5Q b5q) {
        C34820Gfu c34820Gfu = b5q.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
    }

    public static void A1I(C480129k c480129k, MigColorScheme migColorScheme) {
        c480129k.A2R(new C479829g(migColorScheme));
    }

    public static void A1J(BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment) {
        C24750yX.A0G(baseMigBottomSheetDialogFragment.fbUserSession, 0);
    }

    public static void A1K(C79063lu c79063lu) {
        c79063lu.A2S(EnumC34141dR.A14);
        c79063lu.A2Q();
    }

    public static void A1L(C79063lu c79063lu, Function1 function1) {
        c79063lu.A1a(new C49332Fj(function1));
    }

    public static void A1M(C56842ge c56842ge, List list, List list2) {
        c56842ge.A2V(new C56812gb(list, list2));
    }

    public static void A1N(C2HE c2he, int i) {
        c2he.A2h(i);
        c2he.A2Z();
        c2he.A2V();
    }

    public static void A1O(C2HE c2he, int i) {
        c2he.A2h(i);
        c2he.A2d();
        c2he.A2U();
    }

    public static void A1P(C2HE c2he, CharSequence charSequence) {
        c2he.A2q(charSequence);
        c2he.A2o(C29T.A06);
    }

    public static void A1Q(InterfaceC21907AcR interfaceC21907AcR, AbstractC187598s8 abstractC187598s8, Integer num, String str) {
        abstractC187598s8.A01(interfaceC21907AcR, new C9IS(num, str, 0));
    }

    public static void A1R(Object obj) {
        C24750yX.A0G(obj, 0);
        C272118f.A01(69450);
        C29Y c29y = C29X.A02;
    }

    public static void A1S(Object obj) {
        Function0 function0 = (Function0) obj;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static void A1T(Object obj, int i) {
        C24750yX.A0G(obj, i);
        C272118f.A01(67762);
    }

    @NeverInline
    public static void A1U(Object obj, Object obj2) {
        C0VW.A00(null, obj2, (C0VW) obj);
    }

    public static void A1V(Object obj, Object obj2, AbstractCollection abstractCollection) {
        abstractCollection.add(new C03R(obj, obj2));
    }

    public static void A1W(Future future) {
        if (future != null) {
            future.cancel(true);
        }
    }

    public static void A1X(Function2 function2, C4D0 c4d0, InterfaceC17500kW interfaceC17500kW) {
        C0B1.A03(c4d0, new AnonymousClass189(function2, interfaceC17500kW, 4));
    }

    public static boolean A1Y(Object obj, Object obj2) {
        return C24750yX.areEqual(obj2, ((FbUserSessionImpl) obj).A02);
    }

    public static C1OS[] A1Z(int i) {
        return new C1OS[]{new C1OS(i)};
    }

    public static String[] A1a() {
        return new String[]{"colorScheme", "fbUserSession"};
    }

    public static C03R[] A1b(Object obj, Object obj2, C03R c03r) {
        return new C03R[]{c03r, new C03R(obj, obj2)};
    }
}
