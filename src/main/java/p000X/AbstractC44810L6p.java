package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Binder;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.account.common.logging.AccountSwitchPerfLogger;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.model.XplatAssetType;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.google.android.gms.common.Feature;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.Reference;
import java.security.GeneralSecurityException;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.L6p */
/* loaded from: classes9.dex */
public abstract class AbstractC44810L6p {
    public static int A00(Context context, L7F l7f) {
        return l7f.A05(context, 12451000);
    }

    public static int A01(String str) {
        C24750yX.A0C(str);
        return str.length();
    }

    @NeverInline
    public static int A02(String str, int i) {
        C24750yX.A0G(str, i);
        return str.length();
    }

    @NeverInline
    public static int A03(String str, int i) {
        return str.length() - i;
    }

    public static Context A04(Fragment fragment, Object obj) {
        AnonymousClass066.A00(obj);
        return fragment.getContext();
    }

    public static Context A05(C0M4 c0m4) {
        return (Context) c0m4.get();
    }

    public static View A06(LayoutInflater layoutInflater, int i) {
        return layoutInflater.inflate(i, (ViewGroup) null);
    }

    @NeverInline
    public static Window A07(Activity activity) {
        Window window = activity.getWindow();
        C24750yX.A0C(window);
        return window;
    }

    public static AccountSwitchPerfLogger A08(C0M4 c0m4) {
        return (AccountSwitchPerfLogger) c0m4.get();
    }

    @NeverInline
    public static C35291fi A09(C0M4 c0m4) {
        return (C35291fi) c0m4.get();
    }

    public static FbUserSession A0A(Object obj) {
        return C1BN.A06((InterfaceC90234Iy) obj);
    }

    public static C48409N3p A0B(C0M4 c0m4) {
        return (C48409N3p) c0m4.get();
    }

    public static NGl A0C(C0M4 c0m4) {
        return (NGl) c0m4.get();
    }

    public static VersionedCapability A0D(MFZ mfz, XplatAssetType xplatAssetType, String str, int i, int i2) {
        return new VersionedCapability(str, i, mfz, i2, xplatAssetType);
    }

    public static C1EZ A0E(C1ER c1er) {
        return C1ER.A00(c1er, true);
    }

    public static InterfaceC93664a3 A0F(C0M4 c0m4) {
        return (InterfaceC93664a3) c0m4.get();
    }

    public static C864640t A0G() {
        return new C864640t();
    }

    public static HTL A0H(C0M4 c0m4) {
        return (HTL) c0m4.get();
    }

    public static C273418w A0I() {
        return C273518x.A00(65570);
    }

    public static NPK A0J(C0M4 c0m4) {
        return (NPK) c0m4.get();
    }

    public static NPK A0K(C0M4 c0m4) {
        return (NPK) c0m4.get();
    }

    public static C48703NLp A0L(C0M4 c0m4) {
        return (C48703NLp) c0m4.get();
    }

    public static NLV A0M(C0M4 c0m4) {
        return (NLV) c0m4.get();
    }

    public static C41796Jnj A0N(Object obj) {
        return NNI.A00((NNI) obj);
    }

    public static L7B A0O(int i) {
        AbstractC1070851f.A06(i);
        return C877146l.A00;
    }

    public static C46107LqW A0P(Object obj, String str, boolean z) {
        return new C46107LqW(z, str, obj);
    }

    @NeverInline
    public static NP2 A0Q(C0M4 c0m4) {
        return (NP2) c0m4.get();
    }

    public static NPc A0R(C0M4 c0m4) {
        return (NPc) c0m4.get();
    }

    public static C51270Op4 A0S(int i) {
        return new C51270Op4(i);
    }

    public static C37893Hzj A0T(Context context) {
        return new C37893Hzj(context);
    }

    public static C60962pa A0U(C60942pY c60942pY) {
        return (C60962pa) c60942pY.A04();
    }

    public static AbstractC38141kx A0V(Iterator it) {
        return (AbstractC38141kx) it.next();
    }

    public static C77173i9 A0W(C38941mF c38941mF) {
        return new C77173i9(c38941mF);
    }

    public static Feature A0X(String str, long j) {
        return new Feature(str, j);
    }

    public static C36443HSz A0Y() {
        return new C36443HSz();
    }

    public static C44871L9k A0Z(C36443HSz c36443HSz, Object obj) {
        c36443HSz.A02(obj);
        return c36443HSz.A01();
    }

    @NeverInline
    public static C44871L9k A0a(C36443HSz c36443HSz, Object obj, int i) {
        c36443HSz.A04(obj, i);
        return c36443HSz.A01();
    }

    public static FileOutputStream A0b(File file) {
        return new FileOutputStream(file);
    }

    @NeverInline
    public static Object A0c(CallerContext callerContext, InterfaceC93664a3 interfaceC93664a3, C1UK c1uk, Object obj) {
        return c1uk.A05(callerContext, interfaceC93664a3, null, obj);
    }

    public static Object A0d(C0M4 c0m4) {
        AnonymousClass066.A00(c0m4);
        return c0m4.get();
    }

    @NeverInline
    public static Object A0e(C44871L9k c44871L9k, int i) {
        return c44871L9k.A00.get(i);
    }

    public static Object A0f(Object[] objArr, int i) {
        Object obj = objArr[i];
        obj.getClass();
        return obj;
    }

    @NeverInline
    public static Runnable A0g(Iterator it) {
        return (Runnable) it.next();
    }

    public static String A0h(BaseBundle baseBundle, String str) {
        String string = baseBundle.getString(str);
        C06D.A02(string);
        return string;
    }

    public static String A0i(BaseBundle baseBundle, String str, String str2) {
        String string = baseBundle.getString(str, str2);
        C24750yX.A0C(string);
        return string;
    }

    public static String A0j(C30851Pw c30851Pw) {
        return C30851Pw.A00(c30851Pw).A01;
    }

    public static String A0k(HT4 ht4) {
        return ht4.A0t(-481040315);
    }

    public static String A0l(HT4 ht4) {
        return ht4.A0t(575402001);
    }

    public static String A0m(C1YE c1ye) {
        c1ye.A02("messaging.threaddelete.threadsettingsrow.deleteconversation.ThreadSettingsDeleteConversationRow");
        return "com.facebook.messaging.threaddelete.plugins.threadsettingsrow.ThreaddeleteThreadsettingsrowKillSwitch";
    }

    public static String A0n(C1YE c1ye) {
        c1ye.A02("messaging.msys.advancedcrypto.threadsettingsrow.readreceipt.ThreadSettingsReadReceiptRow");
        return "com.facebook.messaging.msys.advancedcrypto.plugins.MsysAdvancedcryptoKillSwitch";
    }

    public static String A0o(C1YE c1ye) {
        c1ye.A02("messaging.search.messages.core.threadsettingsrow.ThreadSettingsSearchInConversationRow");
        return "com.facebook.messaging.search.messages.plugins.core.MessageSearchCoreKillSwitch";
    }

    public static String A0p(C1YE c1ye) {
        c1ye.A02("messaging.wellbeing.reportingenforcement.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow");
        return "com.facebook.messaging.wellbeing.reportingenforcement.plugins.frx.WellbeingReportingenforcementFrxKillSwitch";
    }

    @NeverInline
    public static String A0q(AbstractC78133k5 abstractC78133k5) {
        String strA1q = abstractC78133k5.A1q();
        abstractC78133k5.A22();
        return strA1q;
    }

    @NeverInline
    public static String A0r(String str, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString(str);
        C24750yX.A0C(string);
        return string;
    }

    public static String A0s(Reference reference) {
        return (String) reference.get();
    }

    public static String A0t(AbstractList abstractList, int i) {
        return (String) abstractList.get(i);
    }

    public static String A0u(Locale locale, String str) {
        String upperCase = str.toUpperCase(locale);
        C24750yX.A0C(upperCase);
        return upperCase;
    }

    public static String A0v(byte[] bArr) {
        return new String(bArr, AnonymousClass062.A05);
    }

    public static GeneralSecurityException A0w(String str) {
        return new GeneralSecurityException(str);
    }

    public static Iterator A0x(Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        return abstractCollection.iterator();
    }

    public static List A0y(Object obj, Map map) {
        return (List) map.get(obj);
    }

    public static Map.Entry A0z(Iterator it) {
        return (Map.Entry) it.next();
    }

    public static ScheduledExecutorService A10(int i) {
        return (ScheduledExecutorService) C272118f.A01(i);
    }

    public static SecretKeySpec A11(byte[] bArr) {
        return new SecretKeySpec(bArr, "AES");
    }

    public static JSONArray A12() {
        return new JSONArray();
    }

    public static JSONObject A13(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        C24750yX.A0C(jSONObject2);
        return jSONObject2;
    }

    public static void A14() {
        C24750yX.A0O("webView");
        throw C0RU.createAndThrow();
    }

    public static void A15(Intent intent, Fragment fragment) {
        AbstractC10200Or.A09(fragment.getContext(), intent);
    }

    public static void A16(Binder binder, Parcel parcel) {
        parcel.enforceInterface(binder.getInterfaceDescriptor());
    }

    public static void A17(Bundle bundle, Class cls) {
        bundle.setClassLoader(cls.getClassLoader());
    }

    public static void A18(IInterface iInterface, Parcel parcel) {
        parcel.writeStrongBinder(iInterface.asBinder());
    }

    public static void A19(Observer observer, Object obj) {
        ((LiveData) obj).removeObserver(observer);
    }

    public static void A1A(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg) {
        c62112rg.A7h(abstractC09640Lv, "event_payload");
    }

    public static void A1B(AbstractC09640Lv abstractC09640Lv, String str) {
        abstractC09640Lv.A07("view_name", str);
    }

    public static void A1C(LLK llk, IABEvent iABEvent) {
        Bundle bundle = llk.A0A;
        ZonePolicy zonePolicy = llk.A0g;
        NOT notA00 = NOT.A00();
        NOT.A01(new LU7(bundle, notA00, iABEvent, zonePolicy), notA00);
    }

    public static void A1D(C99544kt c99544kt, C99434ki c99434ki) {
        c99434ki.A00(c99544kt.A00());
    }

    public static void A1E(C41804Jnv c41804Jnv) {
        c41804Jnv.A00().show();
    }

    public static void A1F(C864640t c864640t, String str) {
        c864640t.A0D = str;
        c864640t.A0E = "GET";
    }

    public static void A1G(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        AbstractC36680HbT.A00(c36624HaZ, C44871L9k.A01, interfaceC44543KyP);
    }

    public static void A1H(C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP, Object obj) {
        AbstractC36680HbT.A00((C36624HaZ) obj, c44871L9k, interfaceC44543KyP);
    }

    public static void A1I(Object obj) {
        C1BN.A06((InterfaceC90234Iy) obj);
    }

    public static void A1J(Object obj) {
        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.String");
    }

    public static void A1K(Object obj, long j) {
        ((MobileConfigUnsafeContext) obj).Ac4(j);
    }

    public static void A1L(Object obj, AbstractMap abstractMap, float f) {
        abstractMap.put(obj, Float.valueOf(f));
    }

    public static void A1M(Object obj, AbstractMap abstractMap, int i) {
        abstractMap.put(obj, String.valueOf(i));
    }

    public static void A1N(Object obj, AbstractMap abstractMap, long j) {
        abstractMap.put(obj, String.valueOf(j));
    }

    public static void A1O(Object obj, AbstractMap abstractMap, boolean z) {
        abstractMap.put(obj, String.valueOf(z));
    }

    public static void A1P(String str) {
        new Throwable(str);
    }

    public static void A1Q(AbstractCollection abstractCollection, Object[] objArr) {
        abstractCollection.addAll(AbstractC16250gj.A1H(objArr));
    }

    public static void A1R(Object[] objArr, int i, int i2) {
        if (i != 0) {
            objArr[i2] = "delete_conversation_row";
        }
    }

    public static boolean A1S(BaseBundle baseBundle, String str) {
        return baseBundle.getBoolean(str, false);
    }

    public static boolean A1T(C99424kh c99424kh, C28471Ev c28471Ev) {
        return c99424kh.A00.Ac6(c28471Ev);
    }

    public static boolean A1U(CharSequence charSequence) {
        return !AbstractC29281Ij.A0A(charSequence);
    }

    public static boolean A1V(String str) {
        return str.equals("id");
    }

    public static boolean A1W(String str) {
        return str.equals("shared_media");
    }

    public static boolean A1X(String str) {
        return str.equals("notification_row");
    }

    public static boolean A1Y(String str) {
        return str.equals("feedback_and_report_row");
    }

    public static boolean A1Z(String str) {
        return str.equals("search_in_conversation_row");
    }

    public static boolean A1a(String str, String str2) {
        return str2.endsWith(str);
    }

    public static byte[] A1b(String str, int i) {
        byte[] bArrDecode = Base64.decode(str, i);
        C24750yX.A0C(bArrDecode);
        return bArrDecode;
    }
}
