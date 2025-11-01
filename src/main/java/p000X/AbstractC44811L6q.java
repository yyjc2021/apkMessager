package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceRequest;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.encryptedbackups.statemanager.model.FetchVirtualDeviceInfoGraphQLException;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.neue.nux.messenger.NeueNuxContactImportFragment;
import com.facebook.papaya.mldw.DataValue;
import com.facebook.payments.auth.pin.model.PaymentPin;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.base.Absent;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.L6q */
/* loaded from: classes9.dex */
public abstract class AbstractC44811L6q {
    public static int A00(Parcel parcel) {
        return AbstractC48712Cu.A01(parcel, 20293);
    }

    public static int A01(Object obj) {
        return Arrays.hashCode(new Object[]{obj});
    }

    public static Context A02(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 0);
        return context;
    }

    public static Uri.Builder A03(String str) {
        return C0C4.A04(str).buildUpon();
    }

    public static View A04(ViewStub viewStub, int i) {
        viewStub.setLayoutResource(i);
        return viewStub.inflate();
    }

    public static C0L4 A05() {
        return (C0L4) AbstractC272018e.A05(131144);
    }

    public static C36701iC A06(Object obj) {
        return new C36701iC(ImmutableList.m411of(obj));
    }

    public static FirstPartySsoSessionInfo A07(C46192Lt2 c46192Lt2, int i) {
        return (FirstPartySsoSessionInfo) c46192Lt2.A02.get(i);
    }

    public static LL8 A08(Fragment fragment, String str) {
        return LL8.A01(fragment.getChildFragmentManager(), str);
    }

    public static BlueServiceOperationFactory A09() {
        return (BlueServiceOperationFactory) AbstractC272018e.A05(65947);
    }

    public static ApiErrorResult A0A(ServiceException serviceException) {
        return (ApiErrorResult) serviceException.result.A0A();
    }

    public static C864740u A0B(C864640t c864640t) {
        c864640t.A06 = C0RG.A01;
        return c864640t.A01();
    }

    public static C271818c A0C() {
        return new C271818c(16397);
    }

    public static C271818c A0D() {
        return new C271818c(16414);
    }

    public static C271818c A0E() {
        return new C271818c(65723);
    }

    public static C271818c A0F() {
        return new C271818c(114698);
    }

    public static C271918d A0G() {
        return new C271918d(132363);
    }

    public static C46107LqW A0H(C46107LqW c46107LqW, Object obj, boolean z) {
        return new C46107LqW(z, c46107LqW.A01, obj);
    }

    public static C46107LqW A0I(Object obj, String str) {
        return new C46107LqW(true, str, obj);
    }

    public static DataValue A0J(ImmutableMap.Builder builder, Object obj, Object obj2, String str) {
        builder.put(obj, obj2);
        return new DataValue(str);
    }

    public static NNb A0K(LT5 lt5) {
        return (NNb) lt5.A0T.get();
    }

    public static Li5 A0L(C45877Llh c45877Llh) {
        return (Li5) c45877Llh.A0w().A0L(-1062319133, Li5.class, -1596060383);
    }

    public static C0FP A0M() {
        return C09a.A00().A0A();
    }

    public static C60942pY A0N(C2pS c2pS, String str) {
        c2pS.A01(str);
        return c2pS.A00();
    }

    public static C2ZU A0O(EnumC34131dQ enumC34131dQ) {
        return new C2ZU(enumC34131dQ);
    }

    public static Boolean A0P(Parcel parcel) {
        return Boolean.valueOf(C51T.A0L(parcel));
    }

    public static Class A0Q(C0M4 c0m4) {
        return c0m4.get().getClass();
    }

    public static Float A0R(Parcel parcel) {
        return Float.valueOf(parcel.readFloat());
    }

    public static Object A0S(int i) {
        return C28231Dh.A01(FbInjector.A00(), i);
    }

    public static String A0T(Cursor cursor, String str) {
        return cursor.getString(cursor.getColumnIndex(str));
    }

    public static String A0U(Uri.Builder builder) {
        return builder.build().toString();
    }

    public static String A0V(WebResourceRequest webResourceRequest) {
        return webResourceRequest.getUrl().toString();
    }

    public static String A0W(C99164kC c99164kC) {
        return C99164kC.A02(c99164kC, "META-INF/FBMETA", false);
    }

    public static String A0X(FbFragmentActivity fbFragmentActivity, String str) {
        return fbFragmentActivity.getIntent().getStringExtra(str);
    }

    public static String A0Y(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        return "getRow";
    }

    public static String A0Z(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getXappRow");
        return "getXappRow";
    }

    public static String A0a(C1YE c1ye) {
        c1ye.A02("messaging.bugreporter.threadsettings.reportbugrow.ReportBugRowImplementation");
        return "com.facebook.messaging.bugreporter.plugins.threadsettings.BugreporterThreadsettingsKillSwitch";
    }

    public static String A0b(C1YE c1ye) {
        c1ye.A02("messaging.sharedcontent.core.threadsettingsrow.ThreadSettingsSharedContentRow");
        return "com.facebook.messaging.sharedcontent.plugins.core.SharedContentCoreKillSwitch";
    }

    public static String A0c(C1YE c1ye) {
        c1ye.A02("messaging.wellbeing.selfremediation.block.threadsettingsrow.blockuser.ThreadSettingsBlockUserRow");
        return "com.facebook.messaging.wellbeing.selfremediation.plugins.block.WellbeingSelfremediationBlockKillSwitch";
    }

    public static String A0d(C1YE c1ye) {
        c1ye.A02("messaging.wellbeing.selfremediation.block.threadsettingsrow.blockgroupmember.ThreadSettingsGroupBlockMemberRow");
        return "com.facebook.messaging.wellbeing.selfremediation.plugins.block.WellbeingSelfremediationBlockKillSwitch";
    }

    public static String A0e(File file) throws IOException {
        String canonicalPath = file.getCanonicalPath();
        C24750yX.A0C(canonicalPath);
        return canonicalPath;
    }

    public static String A0f(Reader reader) throws IOException {
        String strA00 = AnonymousClass063.A00(reader);
        reader.close();
        return strA00;
    }

    public static String A0g(Object obj, AbstractMap abstractMap) {
        return (String) abstractMap.get(obj);
    }

    public static String A0h(String str) {
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
    }

    @NeverInline
    public static String A0i(List list, int i) {
        return (String) list.get(i);
    }

    public static String A0j(Map map) {
        return new JSONObject(map).toString();
    }

    public static String A0k(InterfaceC12750aj interfaceC12750aj) {
        return ((User) interfaceC12750aj.get()).A17;
    }

    public static String A0l(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    public static String A0m(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public static String A0n(byte[] bArr, int i) {
        String strEncodeToString = Base64.encodeToString(bArr, i);
        C24750yX.A0C(strEncodeToString);
        return strEncodeToString;
    }

    public static StringBuilder A0o(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        return sb;
    }

    public static WeakReference A0p() {
        return new WeakReference(null);
    }

    public static HashMap A0q(Object obj, Object obj2) {
        HashMap map = new HashMap();
        map.put(obj, obj2);
        return map;
    }

    public static JSONObject A0r(Object obj, String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put(str, obj);
        return new JSONObject();
    }

    public static void A0s(Context context, ImageView imageView, int i) {
        imageView.setColorFilter(context.getColor(i));
    }

    public static void A0t(Intent intent, Fragment fragment, C10E c10e) {
        c10e.A0B(fragment.getContext(), intent);
    }

    public static void A0u(Intent intent, String str, String str2) {
        intent.setComponent(new ComponentName(str, str2));
    }

    public static void A0v(IBinder iBinder, Parcel parcel) throws RemoteException {
        iBinder.transact(1, parcel, null, 1);
    }

    public static void A0w(Window window, int i) {
        window.setBackgroundDrawable(new ColorDrawable(i));
    }

    public static void A0x(C62112rg c62112rg, String str) {
        c62112rg.A7f("event", str);
        c62112rg.Beo();
    }

    public static void A0y(C62112rg c62112rg, Map map) {
        c62112rg.A6Z("extra_data", map);
        c62112rg.Beo();
    }

    public static void A0z(C28291Dn c28291Dn, String str) {
        c28291Dn.A02(new Intent(str));
    }

    public static void A10(HT4 ht4, Class cls, int i, int i2) {
        ht4.A0M(i, cls, i2);
    }

    public static void A11(NeueNuxContactImportFragment neueNuxContactImportFragment, Object obj) {
        Preconditions.checkNotNull(obj);
        Preconditions.checkNotNull(neueNuxContactImportFragment.A00);
    }

    public static void A12(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingsrow.blockuser.ThreadSettingsBlockUserRow", str);
    }

    public static void A13(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingsrow.blockgroupmember.ThreadSettingsGroupBlockMemberRow", str);
    }

    public static void A14(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.threaddelete.threadsettingsrow.deleteconversation.ThreadSettingsDeleteConversationRow", str);
    }

    public static void A15(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.wellbeing.selfremediation.ignore.core.threadsettingsrow.IgnoreMessagesThreadSettingsRow", str);
    }

    public static void A16(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.groups.leavegroup.threadsettingsrow.ThreadSettingsLeaveGroupRow", str);
    }

    public static void A17(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.sharedcontent.core.threadsettingsrow.ThreadSettingsSharedContentRow", str);
    }

    public static void A18(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.typingindicatorcontrol.core.threadsettingsrow.ThreadSettingsTypingIndicatorRow", str);
    }

    public static void A19(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.aibot.core.threadsettings.aiupdates.ThreadSettingsAIUpdatesRow", str);
    }

    public static void A1A(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.customthreads.core.nicknames.threadsettingsrow.ThreadSettingsNicknamesRow", str);
    }

    public static void A1B(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.customthreads.core.theme.threadsettingsrow.ThreadSettingsChangeThemeRow", str);
    }

    public static void A1C(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.customthreads.core.hotlike.threadsettingsrow.ThreadSettingsEmojiRow", str);
    }

    public static void A1D(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.notify.mutexapp.threadsettingsrow.mute.ThreadSettingsMuteRow", str);
    }

    public static void A1E(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.pinnedmessages.production.threadsettings.ThreadSettingsPinnedMessagesRow", str);
    }

    public static void A1F(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.payments.core.threadsettingsrow.ThreadSettingsPaymentsRow", str);
    }

    public static void A1G(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.search.messages.core.threadsettingsrow.ThreadSettingsSearchInConversationRow", str);
    }

    public static void A1H(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.wellbeing.reportingenforcement.frx.threadsettingsrow.ThreadSettingsFeedbackAndReportingRow", str);
    }

    public static void A1I(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.notify.mutexapp.threadsettingsrow.threadlevelcustomizingenabled.ThreadSettingsThreadLevelCustomizingEnabledNotificationsRow", str);
    }

    public static void A1J(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.msys.advancedcrypto.threadsettingsrow.messagepermissions.MessagePermissionsRow", str);
    }

    public static void A1K(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.msys.advancedcrypto.threadsettingsrow.readreceipt.ThreadSettingsReadReceiptRow", str);
    }

    public static void A1L(C1YE c1ye, String str, AtomicInteger atomicInteger) {
        atomicInteger.getAndIncrement();
        c1ye.A04("messaging.bugreporter.threadsettings.reportbugrow.ReportBugRowImplementation", str);
    }

    public static void A1M(LT8 lt8) {
        if (lt8.A0N == null) {
            LT8.A04(lt8);
        }
    }

    public static void A1N(LT8 lt8) {
        C40294J8p c40294J8p = lt8.A0N;
        if (c40294J8p != null) {
            c40294J8p.A00();
        }
    }

    public static void A1O(String str) {
        new File(str).delete();
    }

    public static void A1P(String str, String str2, String str3, String str4) {
        Log.w(str4, AbstractC10760Rg.A0k(str, str2, str3));
    }

    public static void A1Q(String str, Collection collection, JSONObject jSONObject) throws JSONException {
        jSONObject.put(str, new JSONArray(collection));
    }

    public static void A1R(String str, Function1 function1) {
        function1.invoke(new FetchVirtualDeviceInfoGraphQLException(str));
    }

    public static void A1S(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
    }

    public static void A1T(byte[] bArr) {
        new SecureRandom().nextBytes(bArr);
    }

    public static boolean A1U(Uri uri, String str) {
        return str.equals(uri.getHost());
    }

    public static boolean A1V(C99424kh c99424kh) {
        return c99424kh.A00.Ac6(AbstractC99644l3.A06);
    }

    public static boolean A1W(C99424kh c99424kh, C28471Ev c28471Ev) {
        return c99424kh.A00.AcC(c28471Ev, C1DO.A0A);
    }

    public static boolean A1X(PaymentPin paymentPin) {
        Long l = paymentPin.mPinId;
        return (l != null ? new Present(l) : Absent.INSTANCE).isPresent();
    }

    public static boolean A1Y(CharSequence charSequence, Pattern pattern) {
        return pattern.matcher(charSequence).find();
    }

    public static boolean A1Z(String str, Intent intent) {
        return intent.getBooleanExtra(str, false);
    }

    public static Object[] A1a(Object obj, int i) {
        return Arrays.copyOf(new Object[]{obj}, i);
    }

    public static String[] A1b(Set set, int i) {
        return (String[]) set.toArray(new String[i]);
    }
}
