package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.common.json.FbJsonField;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pando.TreeWithGraphQL;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.widget.CustomLinearLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.io.File;
import java.lang.reflect.Field;
import java.net.URI;
import java.text.NumberFormat;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.L6t */
/* loaded from: classes9.dex */
public abstract class AbstractC44814L6t {
    public static char A00(String str, StringBuilder sb) {
        sb.append(str);
        sb.append('\'');
        return '\'';
    }

    public static int A01(Parcel parcel, int i) {
        C2HF.A0D(parcel, i, 4);
        return parcel.readInt();
    }

    public static int A02(NOW now) {
        return now.A05.capacity() - now.A03;
    }

    public static int A03(Object obj, Object obj2, Object obj3, Object obj4) {
        return Arrays.hashCode(new Object[]{obj, obj2, obj3, obj4});
    }

    public static int A04(String str, StringBuilder sb, Object[] objArr, int i) {
        sb.append(str);
        int i2 = i + 1;
        sb.append(objArr[i]);
        return i2;
    }

    public static long A05(int i, long j) {
        if (i != 0) {
            return 0L;
        }
        return j;
    }

    public static long A06(Parcel parcel, int i) {
        C2HF.A0B(parcel, i);
        return parcel.readLong();
    }

    public static Bundle A07(Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("passwordCredentials", parcelable);
        return bundle;
    }

    public static Bundle A08(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("promiseID", str);
        return bundle;
    }

    public static Bundle A09(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("callbackID", str);
        return bundle;
    }

    public static C22X A0A(C463021w c463021w, Object obj) {
        c463021w.A00();
        return new C22X(obj);
    }

    public static C22X A0B(Object obj) {
        return new C22X(((C22X) obj).A00);
    }

    public static C35291fi A0C() {
        return (C35291fi) C272118f.A01(65723);
    }

    public static FbJsonField A0D(Class cls, String str) {
        return FbJsonField.jsonFieldWithCreator(cls.getDeclaredField(str));
    }

    public static FbJsonField A0E(Field field, Class cls) {
        return FbJsonField.jsonField(field, cls, (AbstractC64452vz) null);
    }

    public static L9S A0F() {
        return (L9S) C272118f.A01(131280);
    }

    public static C271918d A0G() {
        return new C271918d(49277);
    }

    public static C271918d A0H() {
        return new C271918d(115481);
    }

    public static C271918d A0I() {
        return new C271918d(132039);
    }

    public static C271918d A0J(C0LR c0lr) {
        return new C271918d(c0lr, 66203);
    }

    public static C271918d A0K(C0LR c0lr) {
        return new C271918d(c0lr, 66205);
    }

    public static InspirationOverlayPosition A0L() {
        return new InspirationOverlayPosition(0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public static InspirationOverlayPosition A0M(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return (InspirationOverlayPosition) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationOverlayPosition.class);
    }

    public static C26u A0N(C41681s6 c41681s6) {
        return C26D.A01(c41681s6, null, 0);
    }

    public static C22826AsK A0O(InterfaceC44205Ksn interfaceC44205Ksn, C41681s6 c41681s6) {
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A01.A01 = interfaceC44205Ksn;
        return c22826AsKA05;
    }

    public static C22827AsL A0P(C26u c26u, C22826AsK c22826AsK) {
        c22826AsK.A2R(c26u.A00);
        return c22826AsK.A2N();
    }

    public static InterfaceC90164Io A0Q(BugReportFragment bugReportFragment) {
        AnonymousClass066.A00(bugReportFragment.A01);
        return C1CO.A08();
    }

    public static L7K A0R(Object obj) {
        L7K l7k = (L7K) obj;
        C24750yX.A0G(l7k, 0);
        return l7k;
    }

    public static TreeWithGraphQL A0S(L7K l7k, int i) {
        TreeWithGraphQL treeWithGraphQLA01 = l7k.A01(i);
        C24750yX.A0G(treeWithGraphQLA01, 1);
        return treeWithGraphQLA01;
    }

    public static NNb A0T() {
        return (NNb) AbstractC272018e.A05(132010);
    }

    public static MWE A0U() {
        return (MWE) AbstractC272018e.A06(132286);
    }

    public static NOF A0V() {
        return (NOF) AbstractC272018e.A05(115302);
    }

    public static NOr A0W() {
        return (NOr) AbstractC272018e.A05(132039);
    }

    public static NMB A0X() {
        return (NMB) C272118f.A01(132002);
    }

    public static PaymentItemType A0Y(Parcel parcel) {
        return PaymentItemType.values()[parcel.readInt()];
    }

    public static M1Z A0Z(AnonymousClass473 anonymousClass473) {
        return (M1Z) C1C7.A04(anonymousClass473, 69419);
    }

    public static C7BY A0a(C0M4 c0m4) {
        return ((C6UO) c0m4.get()).A00;
    }

    public static NjN A0b() {
        return (NjN) C272118f.A01(132068);
    }

    public static N1Z A0c() {
        return (N1Z) C272118f.A01(132079);
    }

    public static C5LB A0d() {
        return (C5LB) AbstractC272018e.A05(49277);
    }

    public static AbstractC78133k5 A0e(C867842a c867842a) {
        c867842a.A03();
        return c867842a.A00();
    }

    public static PMQ A0f(byte[] bArr) {
        C1ZW.A02(bArr);
        return RKU.A01(bArr, bArr.length);
    }

    public static File A0g(String str) {
        return new File(new URI(str));
    }

    public static Enum A0h(Class cls, Enum r1, String str) {
        Enum enumA00 = AbstractC18040lW.A00(cls, str);
        return enumA00 == null ? r1 : enumA00;
    }

    public static String A0i(Intent intent, String str) {
        String stringExtra = intent.getStringExtra(str);
        return stringExtra == null ? "" : stringExtra;
    }

    public static String A0j(Parcel parcel, String str, int i, int i2, int i3) {
        if (i == i2) {
            return C2HF.A05(parcel, i3);
        }
        C2HF.A09(parcel, i3);
        return str;
    }

    public static String A0k(SparseArray sparseArray, int i) {
        return String.valueOf(sparseArray.get(i));
    }

    public static String A0l(C7S5 c7s5) {
        return ((ViewerContext) c7s5.A05.get()).mUserId;
    }

    public static String A0m(C89174Dt c89174Dt) {
        return c89174Dt.A00.A0B(3355);
    }

    public static String A0n(C1DO c1do, Object obj, long j) {
        String strBGU = ((MobileConfigUnsafeContext) obj).BGU(c1do, j);
        C24750yX.A0C(strBGU);
        return strBGU;
    }

    public static String A0o(AbstractC48239Mxg abstractC48239Mxg, RKU rku) {
        byte[] bArrA05 = rku.A05();
        return abstractC48239Mxg.A00(bArrA05, bArrA05.length);
    }

    public static String A0p(Enum r0) {
        return r0.name().toLowerCase();
    }

    public static String A0q(Object obj) {
        return C0FA.A06(obj).toString();
    }

    public static String A0r(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public static UnsupportedOperationException A0s(String str, String str2) {
        return new UnsupportedOperationException(AbstractC10760Rg.A0Z(str, str2));
    }

    public static List A0t(Integer num, Integer num2) {
        return AbstractC16250gj.A1H(num, num2);
    }

    public static Set A0u(ImmutableMap.Builder builder, Object obj, Object obj2, C0K4 c0k4) {
        builder.put(obj, obj2);
        return (Set) c0k4.getValue();
    }

    public static Function1 A0v(C479229a c479229a, Object obj, int i) {
        return AbstractC76923hg.A01(c479229a, new C43985Koc(obj, i));
    }

    public static Function1 A0w(C479229a c479229a, Object obj, Object obj2, int i) {
        return AbstractC76923hg.A01(c479229a, new C43772Kku(i, obj, obj2));
    }

    public static JSONArray A0x(String str, JSONObject jSONObject) {
        return new JSONArray(jSONObject.getString(str));
    }

    public static JSONObject A0y(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject("content");
        C24750yX.A0C(jSONObject2);
        return jSONObject2;
    }

    public static void A0z(Context context, TextView textView) {
        textView.setTextColor(C41601rw.A02.A02(context));
    }

    public static void A10(Intent intent, Context context) {
        intent.addFlags(268435456);
        AbstractC10200Or.A09(context, intent);
    }

    public static void A11(Intent intent, String str) {
        intent.setData(Uri.parse(str));
    }

    public static void A12(Resources resources, TextInputLayout textInputLayout, int i) {
        textInputLayout.A0Z(resources.getString(i));
    }

    public static void A13(BaseBundle baseBundle, Object obj, String str) {
        baseBundle.putString(str, obj.toString());
    }

    public static void A14(BaseBundle baseBundle, String str, String str2, int i) {
        baseBundle.putString(AbstractC10760Rg.A0h(str, "#", i), str2);
    }

    public static void A15(Parcel parcel, Boolean bool) {
        parcel.writeInt(bool.booleanValue() ? 1 : 0);
    }

    public static void A16(Parcel parcel, Number number) {
        parcel.writeInt(number.intValue());
    }

    public static void A17(Parcel parcel, Object obj, AbstractMap abstractMap) {
        abstractMap.put(obj, parcel.readString());
    }

    public static void A18(ViewGroup viewGroup, PaymentsDecoratorParams paymentsDecoratorParams, PaymentsTitleBarViewStub paymentsTitleBarViewStub, OV0 ov0) {
        paymentsTitleBarViewStub.A01(viewGroup, paymentsDecoratorParams.paymentsDecoratorAnimation.mTitleBarNavIconStyle, paymentsDecoratorParams.paymentsTitleBarStyle, ov0);
    }

    public static void A19(ViewGroup viewGroup, Iterator it) {
        viewGroup.addView((View) it.next());
    }

    public static void A1A(REH reh, String str) {
        reh.A04(new RuntimeException(str));
    }

    public static void A1B(FbFragmentActivity fbFragmentActivity) {
        fbFragmentActivity.setResult(-1);
        fbFragmentActivity.finish();
    }

    public static void A1C(C0NH c0nh, C09E c09e, Throwable th) {
        c09e.A04 = th;
        c0nh.DBH(new C09D(c09e));
    }

    public static void A1D(C867842a c867842a) {
        C24750yX.A0G(c867842a, 1);
        c867842a.A03();
    }

    public static void A1E(C0M4 c0m4) {
        ((C5LB) c0m4.get()).A02();
    }

    public static void A1F(C26u c26u, C1GB c1gb, AnonymousClass273 anonymousClass273) {
        c26u.A2P(c1gb);
        anonymousClass273.A2P(c26u.A00);
    }

    public static void A1G(ConfirmPhoneFragment confirmPhoneFragment, Object obj) {
        AnonymousClass066.A00(obj);
        AnonymousClass066.A00(confirmPhoneFragment.A03);
    }

    public static void A1H(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.groups.core.threadsettingsrow.showgroupmembers.ThreadSettingsSeeGroupMembersGroupRow", str);
    }

    public static void A1I(EventBuilder eventBuilder, String str, String str2) {
        eventBuilder.annotate(str, str2).report();
    }

    public static void A1J(MarkerEditor markerEditor, String str, String str2) {
        markerEditor.annotate(str, true);
        markerEditor.point(str2);
        markerEditor.markerEditingCompleted();
    }

    public static void A1K(CustomLinearLayout customLinearLayout, int i) {
        customLinearLayout.A0E(i);
        customLinearLayout.setOrientation(0);
    }

    public static void A1L(CustomLinearLayout customLinearLayout, int i) {
        customLinearLayout.A0E(i);
        customLinearLayout.setOrientation(1);
    }

    public static void A1M(C4MK c4mk, String str, float f) {
        c4mk.A16(str);
        c4mk.A0p(f);
        c4mk.A0j();
    }

    public static void A1N(AbstractC38141kx abstractC38141kx, String str) {
        Preconditions.checkArgument(abstractC38141kx.A0d(str));
    }

    public static void A1O(ImmutableMap.Builder builder, Object obj, int i) {
        builder.put(Integer.valueOf(i), obj);
    }

    public static void A1P(CharSequence charSequence) {
        Preconditions.checkArgument(!AbstractC29281Ij.A0A(charSequence));
    }

    public static void A1Q(Object obj, Object obj2, Object obj3, AbstractCollection abstractCollection) {
        if (C24750yX.areEqual(obj, obj2)) {
            abstractCollection.add(obj3);
        }
    }

    public static void A1R(Object obj, String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put(str, obj.toString());
    }

    public static void A1S(StringBuilder sb, NumberFormat numberFormat, double d) {
        sb.append(numberFormat.format(d));
    }

    public static boolean A1T(Parcel parcel, int i, int i2, int i3, boolean z) {
        if (i == i2) {
            return C2HF.A0E(parcel, i3);
        }
        C2HF.A09(parcel, i3);
        return z;
    }

    public static boolean A1U(C2JG c2jg) {
        return AbstractC18130li.A0Q((CharSequence) c2jg.A00());
    }

    public static boolean A1V(Iterable iterable, Iterable iterable2) {
        return !AbstractC12100Xa.A0y(iterable, iterable2).isEmpty();
    }

    public static boolean A1W(Object obj, Object obj2) {
        return C24750yX.areEqual(obj2, obj.toString());
    }

    public static boolean A1X(Object obj, List list, int i) {
        return obj.equals(list.get(i));
    }

    public static boolean A1Y(String str) {
        return TextUtils.isEmpty(str.trim());
    }

    public static byte[] A1Z(RKU rku) {
        if (rku == null) {
            return null;
        }
        return rku.A05();
    }

    public static byte[] A1a(byte[] bArr) {
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        C24750yX.A0C(bArrCopyOf);
        return bArrCopyOf;
    }

    public static Object[] A1b(long[] jArr) {
        return new Object[]{Arrays.toString(jArr)};
    }
}
