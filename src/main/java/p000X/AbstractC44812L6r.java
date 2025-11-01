package p000X;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.preference.Preference;
import android.util.Base64;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.cameracore.ardelivery.model.SparkVisionCapability;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.dsp.core.ColorData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.papaya.mldw.network_transport.Transport;
import com.facebook.payments.auth.pin.newpin.PaymentPinParams;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.storage.cask.fbapps.FBCask;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.L6r */
/* loaded from: classes9.dex */
public abstract class AbstractC44812L6r {
    @NeverInline
    public static int A00(ColorData colorData, InterfaceC44388Kvr interfaceC44388Kvr) {
        return interfaceC44388Kvr.BWL() ? colorData.A00 : colorData.A01;
    }

    public static int A01(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "notification_row";
        return i3;
    }

    public static int A02(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "typing_indicator_row";
        return i3;
    }

    public static int A03(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "feedback_and_report_row";
        return i3;
    }

    public static int A04(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "ai_bot_updates_row";
        return i3;
    }

    public static int A05(Object[] objArr, int i, int i2) {
        if (i == 0) {
            return i2;
        }
        int i3 = i2 + 1;
        objArr[i2] = "search_in_conversation_row";
        return i3;
    }

    public static long A06(String str) {
        C0CT.A01(1L, str, 537911426);
        return 1L;
    }

    @NeverInline
    public static Activity A07(Context context) {
        return (Activity) AnonymousClass039.A00(context, Activity.class);
    }

    public static Intent A08(Context context, C48205Mvu c48205Mvu) {
        return PaymentPinV2Activity.A1A(context, new PaymentPinParams(c48205Mvu));
    }

    @NeverInline
    public static Intent A09(String str) {
        return new Intent("android.intent.action.VIEW", C0C4.A04(str));
    }

    public static Intent A0A(String str, String str2) {
        return new Intent().putExtra(str, str2);
    }

    public static SQLiteDatabase A0B(C0K4 c0k4) {
        return ((C4F0) c0k4.getValue()).get();
    }

    public static Uri A0C(String str) {
        return C0C4.A01(new AnonymousClass154(), str);
    }

    public static Uri A0D(String str) {
        return C0C4.A02(new AnonymousClass154(), str);
    }

    public static BadParcelableException A0E(int i) {
        return new BadParcelableException(AbstractC10760Rg.A0V("Parcel data not fully consumed, unread size: ", i));
    }

    public static Bundle A0F(Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_activity_result_data", parcelable);
        return bundle;
    }

    public static TextView A0G(Fragment fragment, int i) {
        return (TextView) AbstractC07540Bh.A02(fragment.mView, i);
    }

    public static MIJ A0H(HT4 ht4) {
        return (MIJ) ht4.A0h(MIJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2051744141);
    }

    public static C99164kC A0I(Context context) {
        return (C99164kC) AbstractC272018e.A07(context, 49589);
    }

    public static N06 A0J() {
        return (N06) AbstractC272018e.A05(131617);
    }

    @NeverInline
    public static FbFragmentActivity A0K(Context context) {
        return (FbFragmentActivity) AnonymousClass039.A00(context, FbFragmentActivity.class);
    }

    public static ContactEntryModel A0L(ContactValuesModel contactValuesModel) {
        return new ContactEntryModel(contactValuesModel, null, EnumC99904lX.A03, null, null, null, null, null, null);
    }

    public static C0DK A0M(Context context) {
        return new C0DK(context.getResources());
    }

    public static C02S A0N() {
        return (C02S) C272118f.A01(131140);
    }

    public static C30841Pv A0O() {
        return (C30841Pv) C272118f.A01(65570);
    }

    public static C30851Pw A0P() {
        return (C30851Pw) C272118f.A01(114698);
    }

    public static C51316OqH A0Q() {
        return new C51316OqH(new C51313OqE(EnumC44931LCz.A0f));
    }

    public static C48340Mzb A0R() {
        return (C48340Mzb) AbstractC272018e.A05(131507);
    }

    public static C5RA A0S() {
        return (C5RA) C272118f.A01(65736);
    }

    public static C863740i A0T() {
        C863740i c863740i = new C863740i();
        c863740i.A01(C0RG.A0C);
        return c863740i;
    }

    public static C864740u A0U(C864640t c864640t, Integer num) {
        c864640t.A06 = num;
        c864640t.A02();
        return c864640t.A01();
    }

    public static C864740u A0V(C864640t c864640t, List list) {
        c864640t.A0J = list;
        c864640t.A06 = C0RG.A0C;
        return c864640t.A01();
    }

    public static C1UK A0W() {
        return (C1UK) C272118f.A01(65733);
    }

    public static HTL A0X() {
        return (HTL) AbstractC272018e.A05(448);
    }

    public static C27801Bb A0Y(int i) {
        return new C27801Bb((Context) AbstractC272018e.A09(null, 66026), i);
    }

    public static BTS A0Z(C22571Anq c22571Anq, Object obj) {
        return (BTS) ((Map) c22571Anq.A00).get(obj);
    }

    public static NPK A0a(C0M4 c0m4, C46178Lso c46178Lso) {
        NPK npk = (NPK) c0m4.get();
        AnonymousClass066.A00(c46178Lso.A00);
        return npk;
    }

    public static NPK A0b(C273418w c273418w) {
        return (NPK) c273418w.A00.get();
    }

    public static C2HE A0c(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2v(false);
        return c2heA05;
    }

    public static C2HE A0d(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2p(migColorScheme);
        return c2heA05;
    }

    public static InterfaceC88924Cq A0e(C273418w c273418w) {
        return (InterfaceC88924Cq) c273418w.A00.get();
    }

    public static C46107LqW A0f(Object obj, Throwable th) {
        return new C46107LqW(false, th.getMessage(), obj);
    }

    public static C48700NLm A0g(C0M4 c0m4, MJG mjg) {
        AbstractC272018e.A0F((HTL) c0m4.get());
        try {
            return new C48700NLm(mjg);
        } finally {
            AbstractC272018e.A0D();
        }
    }

    public static Transport A0h(ViewerContext viewerContext, TigonServiceHolder tigonServiceHolder) {
        C118645iN c118645iN = Transport.Companion;
        String str = viewerContext.mAuthToken;
        C24750yX.A0C(str);
        return new Transport(tigonServiceHolder, str, null);
    }

    public static NjG A0i() {
        return (NjG) C272118f.A01(132033);
    }

    public static CurrencyAmount A0j(String str, String str2) {
        return new CurrencyAmount(str2, new BigDecimal(str));
    }

    public static C45903Lm9 A0k(C45877Llh c45877Llh) {
        return (C45903Lm9) ((Li5) c45877Llh.A0w().A0L(-1062319133, Li5.class, -1596060383)).A0L(-286033967, C45903Lm9.class, 2061161726);
    }

    public static FbSharedPreferences A0l(NjO njO) {
        return (FbSharedPreferences) njO.A0g.get();
    }

    public static C28051Cd A0m(Preference preference) {
        String key = preference.getKey();
        C24750yX.A0C(key);
        return new C28051Cd(key);
    }

    public static C10E A0n(C0M4 c0m4) {
        return ((C06I) c0m4.get()).A00();
    }

    public static C070909i A0o(C0M4 c0m4) {
        return ((C06I) c0m4.get()).A06();
    }

    public static C06I A0p() {
        return (C06I) C272118f.A01(3);
    }

    public static FBCask A0q() {
        return (FBCask) C272118f.A01(131131);
    }

    public static C47P A0r() {
        return (C47P) C272118f.A01(98421);
    }

    public static ImmutableList A0s(SparkVisionCapability sparkVisionCapability) {
        List list = sparkVisionCapability.mIdentifiers;
        if (list == null) {
            return null;
        }
        return ImmutableList.copyOf((Collection) list);
    }

    public static ImmutableList A0t(C58462jc c58462jc) {
        return c58462jc.A1K(109761319, 1525500545);
    }

    public static ImmutableMap A0u(ImmutableMap immutableMap) {
        if (immutableMap != null) {
            return immutableMap;
        }
        ImmutableMap immutableMap2 = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap2);
        return immutableMap2;
    }

    @NeverInline
    public static C44871L9k A0v() {
        return new C36443HSz().A01();
    }

    @NeverInline
    public static C44871L9k A0w(Object obj) {
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A04(obj, 0);
        return c36443HSz.A01();
    }

    @NeverInline
    public static C44871L9k A0x(Object obj) {
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(obj);
        return c36443HSz.A01();
    }

    public static BufferedReader A0y(InputStream inputStream) {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    public static IllegalStateException A0z(Object obj, String str) {
        return new IllegalStateException(StringFormatUtil.formatStrLocaleSafe(str, obj));
    }

    public static String A10(int i, String str, String str2) {
        return i != 0 ? str.concat(str2) : new String(str);
    }

    public static String A11(C0M4 c0m4) {
        return ((C59362mL) c0m4.get()).A02();
    }

    public static String A12(C0M4 c0m4) {
        return C30851Pw.A00((C30851Pw) c0m4.get()).A01;
    }

    public static String A13(AbstractC78133k5 abstractC78133k5) {
        String strA02 = AbstractC871143l.A02(abstractC78133k5);
        C24750yX.A0G(strA02, 0);
        return strA02;
    }

    @NeverInline
    public static String A14(C44871L9k c44871L9k, int i) {
        Object objA02 = c44871L9k.A02(i);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        return (String) objA02;
    }

    @NeverInline
    public static String A15(CharSequence charSequence, String str) {
        return new C03L(str).A01(charSequence, "");
    }

    public static String A16(byte[] bArr) {
        String strEncodeToString = Base64.encodeToString(bArr, 11);
        C24750yX.A0C(strEncodeToString);
        return strEncodeToString;
    }

    public static URLConnection A17(String str) {
        return new URL(str).openConnection();
    }

    public static KeyStore A18() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return keyStore;
    }

    public static ArrayList A19(Object obj) {
        C24750yX.A0G(obj, 0);
        return new ArrayList();
    }

    public static Collection A1A(C48699NLj c48699NLj) {
        return c48699NLj.A00.snapshot().values();
    }

    public static Date A1B(int i, int i2, int i3) {
        return new GregorianCalendar(i, i2, i3).getTime();
    }

    public static List A1C(String str) {
        return Arrays.asList(str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
    }

    public static Map A1D() {
        return Collections.synchronizedMap(new HashMap());
    }

    public static void A1E(ContentValues contentValues, SQLiteDatabase sQLiteDatabase, String str, int i) throws SQLException {
        AbstractC058503g.A00(i);
        sQLiteDatabase.insertOrThrow(str, null, contentValues);
    }

    public static void A1F(Context context) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A1G(Context context) {
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
    }

    public static void A1H(Cursor cursor, C0NH c0nh, String str, String str2) {
        c0nh.DBR(str2, AbstractC10760Rg.A0V(str, cursor.getCount()));
    }

    public static void A1I(BaseBundle baseBundle, String str) {
        baseBundle.putStringArray("PTT_UTIL_CAP_NAMES", new String[]{str});
    }

    public static void A1J(IBinder iBinder, Parcel parcel, Parcel parcel2, int i) throws RemoteException {
        iBinder.transact(i, parcel, parcel2, 0);
        parcel2.readException();
    }

    public static void A1K(Parcel parcel, String str, int i) {
        AbstractC48712Cu.A0A(parcel, str, 2);
        AbstractC48712Cu.A05(parcel, i);
    }

    public static void A1L(TextView textView, C41601rw c41601rw) {
        textView.setTextColor(c41601rw.A00(EnumC41571rt.A20));
    }

    public static void A1M(C0A7 c0a7, Fragment fragment, int i) {
        c0a7.A0P(fragment, i);
        c0a7.A0X(null);
        c0a7.A06();
    }

    public static void A1N(Fragment fragment, C0X0 c0x0, String str) {
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0R(fragment, str);
        c0a7.A06();
    }

    public static void A1O(LLK llk) {
        if (llk.A0P() != null) {
            llk.A0P();
        }
    }

    public static void A1P(C26u c26u, C89744Gn c89744Gn, BZL bzl) {
        bzl.A1a(c89744Gn);
        c26u.A2P(bzl.A2N());
    }

    public static void A1Q(CQLResultSet cQLResultSet, AbstractCollection abstractCollection, int i, int i2) {
        String string = cQLResultSet.getString(i, i2);
        if (string != null) {
            abstractCollection.add(string);
        }
    }

    public static void A1R(C36624HaZ c36624HaZ, C36443HSz c36443HSz, InterfaceC44543KyP interfaceC44543KyP, Object obj) {
        c36443HSz.A02(obj);
        AbstractC36680HbT.A00(c36624HaZ, c36443HSz.A01(), interfaceC44543KyP);
    }

    @NeverInline
    public static void A1S(C36624HaZ c36624HaZ, C36443HSz c36443HSz, InterfaceC44543KyP interfaceC44543KyP, Object obj, int i) {
        c36443HSz.A04(obj, i);
        AbstractC36680HbT.A00(c36624HaZ, c36443HSz.A01(), interfaceC44543KyP);
    }

    public static void A1T(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    public static void A1U(Object obj, Object obj2, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(new BTS(i, 42, obj, obj2));
    }

    public static void A1V(String str) {
        Preconditions.checkArgument(!Platform.stringIsNullOrEmpty(str));
    }

    public static boolean A1W(Intent intent, String str, int i) {
        return intent.getBooleanExtra(str, false) == i;
    }

    public static boolean A1X(AbstractC38141kx abstractC38141kx, String str) {
        return C0FA.A0L(abstractC38141kx.A0G(str), false);
    }

    public static boolean A1Y(AtomicBoolean atomicBoolean) {
        return atomicBoolean.compareAndSet(false, true);
    }

    public static byte[] A1Z(String str) {
        byte[] bytes = str.getBytes(AnonymousClass062.A05);
        C24750yX.A0C(bytes);
        return bytes;
    }

    public static C03R[] A1a(Object obj, Object obj2, C03R c03r, C03R c03r2, C03R c03r3) {
        return new C03R[]{c03r, c03r2, c03r3, new C03R(obj, obj2)};
    }

    public static C0K8[] A1b(Class cls, String str, String str2) {
        return new C0K8[]{new C072509z(cls, str, str2)};
    }
}
