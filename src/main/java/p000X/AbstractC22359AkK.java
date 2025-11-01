package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStore;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.presence.api.model.Note;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AkK */
/* loaded from: classes6.dex */
public abstract class AbstractC22359AkK {
    public static int A00(C479229a c479229a, Function0 function0, Object[] objArr) {
        return ((Number) C2J4.A00(c479229a, function0, objArr)).intValue();
    }

    public static int A01(C112665Pu c112665Pu) {
        C24750yX.A0G(c112665Pu, 0);
        return c112665Pu.A00().getAction();
    }

    public static int A02(C33331bj c33331bj, MigColorScheme migColorScheme) {
        return ((Number) migColorScheme.CsK(c33331bj)).intValue();
    }

    @NeverInline
    public static int A03(Enum r1) {
        C24750yX.A0G(r1, 0);
        return r1.ordinal();
    }

    @NeverInline
    public static int A04(AbstractCollection abstractCollection) {
        if (abstractCollection != null) {
            return abstractCollection.size();
        }
        return 0;
    }

    @NeverInline
    public static int A05(List list) {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public static long A06() {
        return Double.doubleToRawLongBits(EnumC45451zD.A05.A00());
    }

    public static long A07() {
        return Double.doubleToRawLongBits(EnumC45451zD.A03.A00());
    }

    public static long A08(EnumC45451zD enumC45451zD) {
        return Double.doubleToRawLongBits(enumC45451zD.A00());
    }

    public static Context A09(Object obj) {
        Context context = ((InterfaceC881248q) obj).AgU().A0C;
        C24750yX.A0C(context);
        return context;
    }

    public static Bundle A0A(Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("thread_key", parcelable);
        return bundle;
    }

    public static Parcelable A0B(Fragment fragment) {
        return fragment.requireArguments().getParcelable("thread_key");
    }

    public static SpannableString A0C(C0DK c0dk, CharSequence charSequence) {
        c0dk.A03(charSequence);
        c0dk.A01();
        return c0dk.A00();
    }

    public static SpannableString A0D(C0DK c0dk, Object obj, String str, String str2) {
        c0dk.A06(obj, str, str2, 33);
        return c0dk.A00();
    }

    public static ImageView A0E(Context context) {
        C24750yX.A0G(context, 0);
        return new ImageView(context);
    }

    public static LiveData A0F(InterfaceC17500kW interfaceC17500kW) {
        return FlowLiveDataConversions.asLiveData(interfaceC17500kW, C0AR.A00, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    @NeverInline
    public static ViewModelStore A0G(Object obj) {
        return ((Fragment) obj).requireActivity().getViewModelStore();
    }

    @NeverInline
    public static AbstractC63202tV A0H(Object obj) {
        return ((Fragment) obj).requireActivity().getDefaultViewModelCreationExtras();
    }

    public static FbUserSession A0I(Fragment fragment) {
        return ((C19p) C272118f.A01(66011)).A05(fragment);
    }

    public static BlueServiceOperationFactory A0J() {
        return (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
    }

    @NeverInline
    public static C186188pa A0K() {
        return (C186188pa) AbstractC272018e.A05(65538);
    }

    public static C49332Fj A0L(Object obj, int i) {
        return new C49332Fj(new ECa(obj, i));
    }

    public static C52122Sr A0M() {
        return new C52122Sr(new Object[0], 1);
    }

    public static C52122Sr A0N() {
        return new C52122Sr(new Object[0], 0);
    }

    public static C29X A0O(C45441zC c45441zC, C29X c29x, Integer num) {
        return new C29X(c29x, new C120675mV(c45441zC, num));
    }

    public static C51932Rw A0P(String str) {
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, str);
        c51932RwA00.A03(C2IU.A00);
        return c51932RwA00;
    }

    public static C6G3 A0Q(C1GB c1gb, C29X c29x, C6G4 c6g4) {
        c6g4.A2d(c1gb);
        AbstractC49322Fi.A00(c6g4, c29x);
        return c6g4.A2N();
    }

    public static C58G A0R(C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(interfaceC163557ke);
        return c58hA05.A2N();
    }

    public static C33331bj A0S(C33291be c33291be, int i) {
        c33291be.A00 = Integer.valueOf(i);
        return c33291be.A00();
    }

    public static D9f A0T() {
        return (D9f) C272118f.A01(69450);
    }

    public static C34781ei A0U() {
        return (C34781ei) C272118f.A01(67762);
    }

    public static C22833AsR A0V() {
        return (C22833AsR) C272118f.A01(82512);
    }

    @NeverInline
    public static GTB A0W() {
        return (GTB) AbstractC272018e.A05(101283);
    }

    public static D8d A0X() {
        return (D8d) AbstractC272018e.A05(83070);
    }

    @NeverInline
    public static C23151Ay3 A0Y(Object obj) {
        return (C23151Ay3) ((C6H) obj).A06.getValue();
    }

    @NeverInline
    public static E9N A0Z() {
        return (E9N) C272118f.A01(65894);
    }

    public static DMR A0a() {
        return (DMR) C272118f.A01(82196);
    }

    public static NL1 A0b() {
        return (NL1) AbstractC272018e.A05(82131);
    }

    @NeverInline
    public static C27776D3o A0c() {
        return (C27776D3o) AbstractC272018e.A05(82857);
    }

    public static C140926iV A0d() {
        return (C140926iV) C272118f.A01(100027);
    }

    public static C118315hS A0e() {
        return (C118315hS) C272118f.A01(68126);
    }

    @NeverInline
    public static GQ3 A0f() {
        return (GQ3) AbstractC272018e.A05(68400);
    }

    public static C93834aM A0g(Context context) {
        return (C93834aM) AbstractC272018e.A07(context, 67082);
    }

    public static C2HE A0h(C41681s6 c41681s6, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        C2HE c2heA05 = C2H9.A05(c41681s6, i);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2q(charSequence);
        return c2heA05;
    }

    public static C2HE A0i(C41681s6 c41681s6, CharSequence charSequence, boolean z) {
        C2HE c2heA05 = C2H9.A05(c41681s6, z ? 1 : 0);
        c2heA05.A2v(z);
        c2heA05.A2q(charSequence);
        return c2heA05;
    }

    public static C2HE A0j(C41681s6 c41681s6, boolean z) {
        C2HE c2heA05 = C2H9.A05(c41681s6, z ? 1 : 0);
        c2heA05.A2v(z);
        c2heA05.A2Q();
        return c2heA05;
    }

    public static C4A5 A0k(C34781ei c34781ei, Object obj) {
        C24750yX.A0G(obj, 0);
        C34781ei.A02(c34781ei);
        return C1CO.A03();
    }

    public static C4GJ A0l(AnonymousClass473 anonymousClass473) {
        return (C4GJ) C1C7.A05(anonymousClass473, 16585);
    }

    public static QuickPerformanceLogger A0m() {
        return (QuickPerformanceLogger) C272118f.A01(16494);
    }

    public static C61672qw A0n(Integer num) {
        return new C61672qw(num, 1.0f, 1);
    }

    public static C41731sB A0o(C1287564u c1287564u, InterfaceC881248q interfaceC881248q, AnonymousClass277 anonymousClass277, Object obj, int i) {
        C41731sB c41731sBA01 = AbstractC480329m.A01(interfaceC881248q);
        if (obj != null) {
            c1287564u.A08(anonymousClass277, i);
        }
        return c41731sBA01;
    }

    public static C51p A0p() {
        return (C51p) AbstractC272018e.A05(49243);
    }

    @NeverInline
    public static C06I A0q() {
        return (C06I) C272118f.A01(3);
    }

    @NeverInline
    public static C112715Pz A0r(AnonymousClass473 anonymousClass473) {
        return (C112715Pz) C1C7.A05(anonymousClass473, 66406);
    }

    public static C133746Pz A0s(Context context) {
        return (C133746Pz) C28231Dh.A01(context, 49494);
    }

    public static ListenableFuture A0t(FbUserSession fbUserSession, C99824lL c99824lL) {
        return C1O9.A02(fbUserSession).A05(c99824lL, C1081055s.A01);
    }

    public static Integer A0u(Parcel parcel, int i) {
        return C0RG.A00(i)[parcel.readInt()];
    }

    public static Integer A0v(Object obj, long j) {
        return Integer.valueOf((int) ((MobileConfigUnsafeContext) obj).AxI(j));
    }

    public static Long A0w(C1DO c1do, Object obj, long j) {
        return Long.valueOf(((MobileConfigUnsafeContext) obj).AxU(c1do, j));
    }

    public static Object A0x(Parcelable parcelable) {
        Parcelable.Creator creator = ThreadKey.CREATOR;
        C24750yX.A0D(creator);
        return AbstractC08260Ek.A01(creator, parcelable, ThreadKey.class);
    }

    public static Object A0y(AnonymousClass473 anonymousClass473, int i) {
        return AbstractC29061Hl.A02(anonymousClass473, i).A00.get();
    }

    @NeverInline
    public static Object A0z(Object obj) {
        MailboxNullable mailboxNullable = (MailboxNullable) obj;
        C24750yX.A0G(mailboxNullable, 0);
        return mailboxNullable.value;
    }

    @NeverInline
    public static Runnable A10(Object obj) {
        AbstractC42311tU.A00();
        return (Runnable) ((C1075453g) obj).A00;
    }

    public static String A11(Resources resources, Object obj, int i) throws Resources.NotFoundException {
        String string = resources.getString(i, obj);
        C24750yX.A0C(string);
        return string;
    }

    public static Iterator A12(Parcel parcel, List list) {
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static List A13(Object[] objArr) {
        return AbstractC061004r.A0C(objArr);
    }

    @NeverInline
    public static C066307b A14(ECS ecs) {
        return AbstractC066207a.A09(0, ecs.mResultSet.getCount());
    }

    @NeverInline
    public static InterfaceC17500kW A15(InterfaceC17500kW interfaceC17500kW) {
        return C0B4.A01(AbstractC43031uk.A02(C0RG.A00), interfaceC17500kW);
    }

    @NeverInline
    public static void A16(Context context, Intent intent) {
        C09a.A00().A05().A0B(context, intent);
    }

    @NeverInline
    public static void A17(Context context, View view, MigColorScheme migColorScheme, C93834aM c93834aM, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        c93834aM.A03(view, migColorScheme, string);
    }

    public static void A18(MenuItem menuItem, EnumC34131dQ enumC34131dQ, C45761zk c45761zk, MigColorScheme migColorScheme) {
        menuItem.setIcon(c45761zk.A0A(enumC34131dQ, migColorScheme.B7P()));
    }

    public static void A19(View view) {
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
    }

    public static void A1A(View view, InputMethodManager inputMethodManager) {
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    @NeverInline
    public static void A1B(C09Z c09z, C0X0 c0x0, String str) {
        if (c0x0.A0a(str) == null) {
            c09z.A0x(c0x0, str);
        }
    }

    @NeverInline
    public static void A1C(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static void A1D(Fragment fragment, C0X0 c0x0) {
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0L(fragment);
        c0a7.A06();
    }

    @NeverInline
    public static void A1E(AnonymousClass088 anonymousClass088, C0Ma c0Ma, String str) {
        c0Ma.A0C("event", str);
        c0Ma.A08(anonymousClass088, "entrypoint");
    }

    public static void A1F(AbstractC09640Lv abstractC09640Lv, int i) {
        abstractC09640Lv.A06("relative_position", Long.valueOf(i));
    }

    public static void A1G(C62112rg c62112rg) {
        c62112rg.A7f("canonical_nav_chain", AbstractC55752eO.A00);
        c62112rg.Beo();
    }

    public static void A1H(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0T(c41681s6, c2h4));
    }

    public static void A1I(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0V(c41681s6, c2h4));
    }

    public static void A1J(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0W(c41681s6, c2h4, c29x));
    }

    public static void A1K(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C2H4 c2h42, C29X c29x) {
        c2h4.A00(c1gb);
        c2h42.A00(C2H5.A0E(c41681s6, c2h4, c29x));
    }

    public static void A1L(C2H4 c2h4, InterfaceC163557ke interfaceC163557ke, C58H c58h) {
        c58h.A2P(interfaceC163557ke);
        c2h4.A00(c58h.A2N());
    }

    public static void A1M(C2H4 c2h4, C93934aX c93934aX, AbstractC93944aY abstractC93944aY) {
        c93934aX.A2W(abstractC93944aY);
        c2h4.A00(c93934aX.A2N());
    }

    @NeverInline
    public static void A1N(C1075453g c1075453g) {
        AbstractC42311tU.A00();
        ((Timer) c1075453g.A00).cancel();
    }

    public static void A1O(EW8 ew8) {
        ew8.A1f(ew8.A1X() - ew8.A00);
    }

    public static void A1P(MigColorScheme migColorScheme, C94034ah c94034ah, float f) {
        c94034ah.A2P(f);
        c94034ah.A2R(migColorScheme.B7P());
    }

    public static void A1Q(C48c c48c, C28051Cd c28051Cd) {
        c48c.putBoolean(c28051Cd, true).commit();
    }

    @NeverInline
    public static void A1R(UserFlowLogger userFlowLogger, String str, long j) {
        userFlowLogger.flowStartIfNotOngoing(j, new UserFlowConfig(str, false));
    }

    public static void A1S(Object obj, AbstractCollection abstractCollection) {
        if (abstractCollection.contains(obj)) {
            abstractCollection.remove(obj);
        }
    }

    public static void A1T(Object obj, AbstractCollection abstractCollection) {
        if (abstractCollection.contains(obj)) {
            return;
        }
        abstractCollection.add(obj);
    }

    @NeverInline
    public static boolean A1U(LiveData liveData) {
        return ((Boolean) liveData.getValue()).booleanValue();
    }

    public static boolean A1V(FbUserSession fbUserSession, C34781ei c34781ei) {
        return C24750yX.areEqual(c34781ei.A0m(fbUserSession), "bloks");
    }

    public static boolean A1W(Note note) {
        return !note.A0F.A00(6);
    }

    public static boolean A1X(Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean A1Y(Object obj) {
        return C24750yX.areEqual(obj, true);
    }

    public static boolean A1Z(Object obj, Object obj2) {
        C24750yX.A0G(obj, 1);
        return C2HV.A03(obj2, obj);
    }

    public static boolean A1a(C0WC c0wc) {
        return ((Boolean) c0wc.getValue()).booleanValue();
    }

    @NeverInline
    public static boolean A1b(C0WF c0wf) {
        return ((Boolean) c0wf.getValue()).booleanValue();
    }
}
