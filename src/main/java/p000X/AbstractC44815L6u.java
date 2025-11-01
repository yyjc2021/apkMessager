package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PointF;
import android.graphics.RectF;
import android.location.Location;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.util.Base64;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.webkit.WebSettings;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.account.recovery.common.protocol.AccountRecoverySearchAccountMethodParams;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.inspiration.model.movableoverlay.common.InspirationOverlayPosition;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSSOFacebook;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.odin.model.Type;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.p093ui.titlebar.PaymentsTitleBarViewStub;
import com.facebook.photos.creativeediting.model.RelativeImageOverlayParams;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearlistener.DataLayerListenerService;
import com.facebookpay.logging.LoggingContext;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.BuildConfig;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.L6u */
/* loaded from: classes9.dex */
public abstract class AbstractC44815L6u {
    public static float A00(C6G4 c6g4, C6G3 c6g3, C41731sB c41731sB, float f, int i) {
        c6g3.A03 = i;
        c6g4.A0q(100.0f);
        c6g4.A0a(80.0f);
        c6g4.A2S(16.0f);
        c6g4.A0l(4.0f);
        c6g3.A07 = c41731sB.A03(C01872._name_removed__res_0x7f1802ba);
        c6g4.A0s(f);
        return 100.0f;
    }

    public static float A01(C2IM c2im, int i) {
        c2im.A2q(C01872._name_removed__res_0x7f180003);
        c2im.A0a(22.0f);
        c2im.A0h(22.0f);
        return i > 9 ? 6.0f : 0.0f;
    }

    public static int A02(int i, int i2) {
        int i3 = i + (i >> 1) + 1;
        if (i3 >= i2) {
            return i3;
        }
        int iHighestOneBit = Integer.highestOneBit(i2 - 1);
        int i4 = iHighestOneBit + iHighestOneBit;
        if (i4 < 0) {
            return Integer.MAX_VALUE;
        }
        return i4;
    }

    @NeverInline
    public static int A03(int i, int i2, String str) {
        int iCharAt = str.charAt((i - 1) - i2) - '0';
        return (i2 % 2 == 0 || (iCharAt = iCharAt * 2) <= 9) ? iCharAt : (iCharAt - 10) + 1;
    }

    public static int A04(Object obj) {
        C24750yX.A0G(obj, 0);
        return ReqContextTypeResolver.resolveName("graphql_java");
    }

    public static long A05(UserFlowLogger userFlowLogger, long j) {
        return userFlowLogger.generateFlowId(30554356, (int) (j % 1000000));
    }

    public static Intent A06(C34368GKe c34368GKe, String str) {
        c34368GKe.A02("_op_redirect", str, null);
        return new Intent("com.facebook.messaging.accountswitch.PASWORD_REENTRY_REQUIRED");
    }

    public static PointF A07(RelativeImageOverlayParams relativeImageOverlayParams) {
        return new PointF(relativeImageOverlayParams.A01 + (relativeImageOverlayParams.A04 / 2.0f), relativeImageOverlayParams.A03 + (relativeImageOverlayParams.A00 / 2.0f));
    }

    public static Uri A08(C0M4 c0m4, String str) {
        return C0C4.A02(new C83953vD((C0NH) c0m4.get(), "SecureUriParser"), str);
    }

    public static ContextThemeWrapper A09(Fragment fragment) {
        return C0DE.A06(fragment.getContext(), R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f);
    }

    public static C2R7 A0A(String str) {
        C2R7 c2r7 = new C2R7("phone_reconfirmation_action_event");
        c2r7.A0E("action_name", str);
        return c2r7;
    }

    public static FbUserSession A0B(Fragment fragment) {
        return AbstractC35491g3.A00(fragment, (InterfaceC90234Iy) AbstractC272018e.A07(fragment.requireContext(), 65552));
    }

    public static C056302e A0C(Context context) {
        C24750yX.A0G(context, 1);
        return new C056102c(context).A00();
    }

    public static OperationResult A0D(InterfaceC93664a3 interfaceC93664a3, C5RA c5ra, Object obj) {
        return OperationResult.A05(c5ra.A00(interfaceC93664a3, null, obj));
    }

    public static C2GG A0E(C41681s6 c41681s6, int i) {
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(i);
        c2ggA05.A0a(30.0f);
        c2ggA05.A0p(30.0f);
        c2ggA05.A2P(EnumC22631Aot.BLUE.colorInt);
        return c2ggA05;
    }

    public static C58472je A0F(Location location) {
        C58472je c58472je = new C58472je(111);
        c58472je.A08(com.facebook.location.platform.api.Location.LATITUDE, Double.valueOf(location.getLatitude()));
        c58472je.A08("longitude", Double.valueOf(location.getLongitude()));
        return c58472je;
    }

    public static EZI A0G(int i) {
        EZI ezi = new EZI(i);
        ezi.A0A("client_mutation_id", AbstractC066106z.A00().toString());
        return ezi;
    }

    public static C2IM A0H(C41681s6 c41681s6, C29T c29t, CharSequence charSequence) {
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A34(charSequence);
        c2imA05.A2K(new Object[]{charSequence}, 2132017812);
        c2imA05.A28("android.view.View");
        c2imA05.A2t(AbstractC49822Hj.A03(c29t).textSizeResId);
        return c2imA05;
    }

    public static BZL A0I(FbUserSession fbUserSession, C41681s6 c41681s6) {
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A2R(EnumC46575MGc.PRIMARY);
        return bzlA05;
    }

    public static BZL A0J(FbUserSession fbUserSession, C41681s6 c41681s6) {
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A2R(EnumC46575MGc.FLAT);
        return bzlA05;
    }

    public static HO0 A0K(C1YE c1ye) {
        c1ye.A05("messaging.threadsettings.row.RowInterfaceSpec", "getRow");
        c1ye.A00();
        return null;
    }

    public static C2H9 A0L(C2HE c2he) {
        c2he.A2o(C29T.A05);
        c2he.A2n(C29V.A06);
        c2he.A2O(Layout.Alignment.ALIGN_NORMAL);
        return c2he.A2N();
    }

    public static C4A5 A0M() {
        ((C19p) C272118f.A01(66011)).A02();
        return C1CO.A03();
    }

    public static L7K A0N(Iterator it) {
        L7K l7k = (L7K) it.next();
        C24750yX.A0F(l7k);
        C24750yX.A0G(l7k, 1);
        return l7k;
    }

    public static C48719NNc A0O(Context context, C0M4 c0m4) {
        Preconditions.checkNotNull(c0m4);
        return ((HTL) c0m4.get()).A1C(context);
    }

    public static C48719NNc A0P(View view, C0M4 c0m4) {
        Preconditions.checkNotNull(c0m4);
        return ((HTL) c0m4.get()).A1C(view.getContext());
    }

    public static C48719NNc A0Q(Fragment fragment, C0M4 c0m4) {
        return ((HTL) c0m4.get()).A1C(fragment.requireContext());
    }

    public static PaymentsTitleBarViewStub A0R(Fragment fragment) {
        return (PaymentsTitleBarViewStub) AbstractC07540Bh.A02(fragment.mView, R.id._name_removed__res_0x7f0b171f);
    }

    public static C51q A0S(NNZ nnz) {
        C51q c51q = nnz.A0B;
        if (c51q != null) {
            return c51q;
        }
        C51q c51qA0C = ((C186188pa) nnz.A07.get()).A0C(nnz.A00);
        nnz.A0B = c51qA0C;
        return c51qA0C;
    }

    public static C09370Kj A0T(Context context, Uri uri) {
        C0MD c0md = new C0MD();
        c0md.A0E(C0P9.A02.A00(context), context.getCacheDir(), AbstractC10760Rg.A0u("temp__", ".", uri == null ? "jpg" : MimeTypeMap.getFileExtensionFromUrl(uri.toString()), System.currentTimeMillis()));
        return c0md.A0A();
    }

    public static C29051Hk A0U(C0M4 c0m4) {
        return (C29051Hk) ((C51H) c0m4.get()).A00.get();
    }

    public static AnonymousClass277 A0V(AbstractC88894Cm abstractC88894Cm, EnumC45451zD enumC45451zD, AnonymousClass277 anonymousClass277, int i) {
        abstractC88894Cm.A1t(anonymousClass277, enumC45451zD.A00());
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        abstractC88894Cm.A1t(anonymousClass2772, enumC45451zD.A00());
        abstractC88894Cm.A10(enumC45451zD.A00());
        abstractC88894Cm.A1F(i);
        return anonymousClass2772;
    }

    public static EnumC100534mn A0W(C89174Dt c89174Dt) {
        return (EnumC100534mn) c89174Dt.A00.A08(EnumC100534mn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -892481550);
    }

    public static SXT A0X(C89174Dt c89174Dt) {
        return (SXT) c89174Dt.A00.A08(SXT.A01, 831846208);
    }

    public static C63272te A0Y() {
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A05(2073600000L, TimeUnit.MILLISECONDS);
        return c31701Wa.A02();
    }

    public static ImmutableList A0Z(Collection collection) {
        return collection == null ? ImmutableList.m410of() : ImmutableList.copyOf(collection);
    }

    public static InputStreamReader A0a(Context context, String str) throws FileNotFoundException {
        FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
        C24750yX.A0F(fileInputStreamOpenFileInput);
        return new InputStreamReader(fileInputStreamOpenFileInput, AnonymousClass062.A05);
    }

    public static Boolean A0b(C867842a c867842a) {
        c867842a.A03();
        return Boolean.valueOf(c867842a.A01().A0R());
    }

    public static CharSequence A0c(Object obj, Object obj2) {
        obj.getClass();
        return obj instanceof CharSequence ? (CharSequence) obj2 : obj.toString();
    }

    public static IllegalArgumentException A0d(int i, int i2) {
        StringBuilder sb = new StringBuilder(i);
        sb.append("negative size: ");
        sb.append(i2);
        return new IllegalArgumentException(sb.toString());
    }

    public static IllegalStateException A0e(String str, Object[] objArr) {
        return new IllegalStateException(String.format(null, str, objArr));
    }

    public static Object A0f(Object obj, C0K4 c0k4) {
        Object value = c0k4.getValue();
        C24750yX.A0C(value);
        return ((Map) value).get(obj);
    }

    public static String A0g(Parcel parcel, String str, int i, int i2) {
        if (i == 2) {
            return C2HF.A05(parcel, i2);
        }
        C2HF.A09(parcel, i2);
        return str;
    }

    public static String A0h(C99424kh c99424kh) {
        String strBGU = ((MobileConfigUnsafeContext) c99424kh.A00).BGU(C1DO.A0A, 36874677963194793L);
        C24750yX.A0F(strBGU);
        return strBGU;
    }

    public static String A0i(AbstractC38141kx abstractC38141kx, String str) {
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(str);
        Preconditions.checkNotNull(abstractC38141kxA0G);
        return C0FA.A0J(abstractC38141kxA0G, null);
    }

    public static String A0j(Number number) {
        return String.valueOf(TimeUnit.MILLISECONDS.toSeconds(number.longValue()));
    }

    public static String A0k(String str, int i) {
        byte[] bArrDecode = Base64.decode(str, i);
        C24750yX.A0C(bArrDecode);
        return new String(bArrDecode, AnonymousClass062.A05);
    }

    public static StringBuilder A0l(int i) {
        StringBuilder sb = new StringBuilder((int) Math.min(i * 8, 1073741824L));
        sb.append('{');
        return sb;
    }

    public static KeyStoreException A0m(String str, Object[] objArr) {
        C18960nH.A0N("DefaultAuthTicketManager", "No public key found for alias %s", objArr);
        return new KeyStoreException(AbstractC10760Rg.A0Z("No public key found for alias ", str));
    }

    public static HashMap A0n(Object obj) {
        C24750yX.A0G(obj, 0);
        return new HashMap();
    }

    public static HashSet A0o(C48643NDz c48643NDz) {
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, c48643NDz);
        return hashSet;
    }

    public static HashSet A0p(Object obj, String str, HashSet hashSet) {
        C2N6.A07(obj, str);
        if (hashSet.contains(str)) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.add(str);
        return hashSet2;
    }

    public static Iterator A0q(Parcel parcel, AbstractCollection abstractCollection) {
        parcel.writeInt(abstractCollection.size());
        return abstractCollection.iterator();
    }

    public static Set A0r(DataLayerListenerService dataLayerListenerService) {
        dataLayerListenerService.A04 = AbstractC272018e.A0A(148);
        dataLayerListenerService.A05 = AbstractC272018e.A0A(149);
        return AbstractC272018e.A0A(MapboxConstants.ANIMATION_DURATION_SHORT);
    }

    public static void A0s(Context context, TextView textView) {
        textView.setTextColor(new C41601rw(context, null).A00(EnumC41571rt.A1X));
    }

    public static void A0t(Intent intent, Parcelable parcelable, C34425GQr c34425GQr, String str) {
        intent.putExtra("user_id", str);
        intent.putExtra("login_error", parcelable);
        c34425GQr.A05(intent);
    }

    public static void A0u(RectF rectF, Parcel parcel) {
        parcel.writeFloat(rectF.left);
        parcel.writeFloat(rectF.top);
        parcel.writeFloat(rectF.right);
        parcel.writeFloat(rectF.bottom);
    }

    public static void A0v(Location location, GraphQlCallInput graphQlCallInput) {
        graphQlCallInput.A08(com.facebook.location.platform.api.Location.ACCURACY, Double.valueOf(location.getAccuracy()));
        if (location.hasSpeed()) {
            graphQlCallInput.A08(com.facebook.location.platform.api.Location.SPEED, Double.valueOf(location.getSpeed()));
        }
    }

    public static void A0w(Parcel parcel, Parcelable parcelable, int i) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeParcelable(parcelable, i);
        }
    }

    public static void A0x(Parcel parcel, InterfaceC39441nf interfaceC39441nf) {
        if (interfaceC39441nf == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            NQ3.A09(parcel, interfaceC39441nf);
        }
    }

    public static void A0y(Parcel parcel, InspirationOverlayPosition inspirationOverlayPosition, int i) {
        if (inspirationOverlayPosition == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationOverlayPosition.writeToParcel(parcel, i);
        }
    }

    public static void A0z(Parcel parcel, InspirationOverlayPosition inspirationOverlayPosition, int i) {
        if (inspirationOverlayPosition == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationOverlayPosition.writeToParcel(parcel, i);
        }
    }

    public static void A10(Parcel parcel, Number number) {
        if (number == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(number.doubleValue());
        }
    }

    public static void A11(Parcel parcel, AbstractList abstractList, int i) {
        Parcelable parcelable = (Parcelable) abstractList.get(i);
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 1);
        }
    }

    public static void A12(View view, ImageView imageView, InterfaceC44638Kzx interfaceC44638Kzx) {
        Context context = view.getContext();
        C24750yX.A0C(context);
        imageView.setContentDescription(interfaceC44638Kzx.AkF(context));
        imageView.setImageDrawable(interfaceC44638Kzx.As5(context));
        imageView.setOnClickListener(interfaceC44638Kzx.B3D());
    }

    public static void A13(View view, EnumC41571rt enumC41571rt, C41601rw c41601rw) {
        view.setBackgroundTintList(ColorStateList.valueOf(c41601rw.A00(enumC41571rt)));
    }

    public static void A14(WebSettings webSettings) {
        webSettings.setAllowFileAccess(false);
        webSettings.setDomStorageEnabled(false);
        webSettings.setDatabaseEnabled(false);
        webSettings.setSaveFormData(false);
        webSettings.setSupportZoom(false);
        webSettings.setUseWideViewPort(true);
    }

    public static void A15(C0X0 c0x0, String str) {
        LifecycleOwner lifecycleOwnerA0a = c0x0.A0a(str);
        if (lifecycleOwnerA0a == null || !(lifecycleOwnerA0a instanceof InterfaceC876245z)) {
            return;
        }
        ((InterfaceC876245z) lifecycleOwnerA0a).Bqr();
    }

    public static void A16(AccountRecoverySearchAccountMethodParams accountRecoverySearchAccountMethodParams) {
        accountRecoverySearchAccountMethodParams.A0M = false;
        accountRecoverySearchAccountMethodParams.A0J = false;
        accountRecoverySearchAccountMethodParams.A0K = false;
        accountRecoverySearchAccountMethodParams.A08 = "";
        accountRecoverySearchAccountMethodParams.A09 = "";
        accountRecoverySearchAccountMethodParams.A00 = -1;
        accountRecoverySearchAccountMethodParams.A01 = "";
        accountRecoverySearchAccountMethodParams.A0F = null;
        accountRecoverySearchAccountMethodParams.A0L = false;
        accountRecoverySearchAccountMethodParams.A0H = null;
        accountRecoverySearchAccountMethodParams.A0G = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A17(C44U c44u, C2R7 c2r7, long j) {
        c2r7.A0E(TraceFieldType.RequestID, String.valueOf(j));
        c44u.A03(c2r7);
    }

    public static void A18(C2R7 c2r7, String str, String str2) {
        c2r7.A0E("app_id", str);
        c2r7.A0E("type", str2);
        c2r7.A0C("num_photos", 0);
    }

    public static void A19(C0Ma c0Ma, ML2 ml2, String str) {
        c0Ma.A0C("event_type", "client");
        c0Ma.A0C("flow_name", ml2.mString);
        c0Ma.A0C("flow_step", str);
        c0Ma.A0C("invoice_type", "");
    }

    public static void A1A(AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A06("product_id", 8226720310697253L);
    }

    public static void A1B(AbstractC09640Lv abstractC09640Lv, LoggingContext loggingContext) {
        abstractC09640Lv.A06("product_id", Long.valueOf(loggingContext.A00));
    }

    public static void A1C(C62112rg c62112rg, long j, long j2) {
        c62112rg.A5q(EnumC56828SXq.CONFIRM_ORDER, "suggestion_type");
        c62112rg.A6X("page_or_business_id", Long.valueOf(j));
        c62112rg.A6X("consumer_id", Long.valueOf(j2));
    }

    public static void A1D(FbFragmentActivity fbFragmentActivity, Serializable serializable) {
        Intent intent = new Intent();
        intent.putExtra("nux_action", serializable);
        AbstractC21730s9.A00(fbFragmentActivity, intent, -1);
        fbFragmentActivity.finish();
    }

    public static void A1E(GraphQlCallInput graphQlCallInput, String str, String str2, String str3, Map map) {
        graphQlCallInput.A0A(str, str2);
        graphQlCallInput.A0A("payment_type", str3);
        graphQlCallInput.A0A("logging_id", AbstractC104534v3.A03(map));
    }

    public static void A1F(C0M4 c0m4, QuickPerformanceLogger quickPerformanceLogger, int i) {
        quickPerformanceLogger.markerStart(i);
        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(i, "flow", BuildConfig.KEYSTORE_TYPE);
    }

    public static void A1G(C58402jW c58402jW, boolean z) {
        C58412jX c58412jX = new C58412jX();
        c58412jX.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58402jW.A00(c58412jX);
    }

    public static void A1H(C26u c26u, C1GB c1gb, C41681s6 c41681s6) {
        c26u.A2P(c1gb);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0K();
        c26u.A2P(c26uA01.A00);
    }

    public static void A1I(C46192Lt2 c46192Lt2, int i) {
        ((AccountLoginSegueSSOFacebook) ((AbstractC44967LEr) c46192Lt2).A02).A02 = (FirstPartySsoSessionInfo) c46192Lt2.A02.get(i);
        C46192Lt2.A04(c46192Lt2);
    }

    public static void A1J(C33511cA c33511cA, Object obj, Map map, Set set, Set set2) {
        map.put(c33511cA, obj);
        L7I l7i = c33511cA.A00;
        C1ZW.A03(l7i, "Base client builder must not be null");
        List listA00 = l7i.A00(obj);
        set.addAll(listA00);
        set2.addAll(listA00);
    }

    public static void A1K(Object obj, Object obj2, Object obj3, Object obj4, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        abstractCollection.add(obj2);
        abstractCollection.add(obj3);
        abstractCollection.add(obj4);
    }

    public static void A1L(String str, String str2) {
        C18960nH.A0E("BROWSER_LITE_TABS_DB_HELPER", AbstractC10760Rg.A0a(str, str2, '.'));
    }

    public static void A1M(String str, C2WO c2wo) {
        c2wo.A01(str);
        c2wo.A01("longMap");
        c2wo.A01("doubleMap");
        c2wo.A01("stringMap");
    }

    public static void A1N(String str, C2WO c2wo) {
        c2wo.A00(str);
        c2wo.A00("generatorName");
        c2wo.A00("mediaType");
        c2wo.A00("mediaSource");
    }

    public static void A1O(StringBuilder sb, Map.Entry entry) {
        sb.append(entry.getKey());
        sb.append('=');
        sb.append(entry.getValue());
    }

    public static void A1P(Key key, AlgorithmParameterSpec algorithmParameterSpec, Cipher cipher, byte[] bArr, int i) throws InvalidKeyException, InvalidAlgorithmParameterException {
        cipher.init(i, key, algorithmParameterSpec);
        if (bArr == null || bArr.length == 0) {
            return;
        }
        cipher.updateAAD(bArr);
    }

    public static void A1Q(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(Double.valueOf(((Number) it.next()).floatValue()));
    }

    public static void A1R(Iterator it) {
        AbstractC63852ut abstractC63852ut = (AbstractC63852ut) it.next();
        abstractC63852ut.A00();
        AbstractC59872nh.A00(abstractC63852ut, 0, abstractC63852ut.A01 << 8);
        throw C0RU.createAndThrow();
    }

    public static void A1S(Future future) {
        if (AbstractC85763z2.A02(future)) {
            future.cancel(true);
        }
    }

    public static boolean A1T(Activity activity) {
        return C07950Cz.A03().A04(activity, activity.getIntent(), activity);
    }

    public static boolean A1U(Parcel parcel) {
        return Boolean.valueOf(parcel.readString()).booleanValue();
    }

    public static boolean A1V(Parcel parcel, boolean z) {
        int i = parcel.readInt();
        if (((char) i) == 1) {
            return C2HF.A0E(parcel, i);
        }
        C2HF.A09(parcel, i);
        return z;
    }

    public static boolean A1W(C22571Anq c22571Anq) {
        List list = (List) c22571Anq.A00;
        C24750yX.A0G(list, 0);
        return NQC.A03(list).isEmpty();
    }

    public static byte[] A1X(String str, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString(str);
        if (string == null) {
            return null;
        }
        return Base64.decode(string, 11);
    }

    public static byte[] A1Y(UUID uuid) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        byte[] bArrArray = byteBufferWrap.array();
        C24750yX.A0C(bArrArray);
        return bArrArray;
    }

    public static Object[] A1Z(Object obj, int i, int i2) {
        return new Object[]{obj, Integer.valueOf(i), Integer.valueOf(i2)};
    }

    public static C47R[] A1a() {
        return new C47R[]{null, null, (C47R) BugReportAttachmentMediaType.A00.getValue(), (C47R) BugReportAttachmentMediaSource.A00.getValue(), null};
    }

    public static C47R[] A1b() {
        C2WW c2wwA00 = C2WV.A00("com.facebook.odin.model.Type", Type.values());
        C5IV c5iv = C5IV.A01;
        return new C47R[]{null, c2wwA00, new C111075It(c5iv, C5IY.A01), new C111075It(c5iv, C55084RZx.A00), new C111075It(c5iv, c5iv)};
    }
}
