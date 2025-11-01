package p000X;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.credentials.playservices.controllers.CredentialProviderBaseController;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.papaya.mldw.DataValue;
import com.facebook.papaya.mldw.type.NullType;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2p.messenger.common.idv.IdvPhaseLifecycleData;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.L6s */
/* loaded from: classes9.dex */
public abstract class AbstractC44813L6s {
    public static int A00(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }

    public static int A01(Parcel parcel, int i) {
        C2HF.A0A(parcel, i);
        return parcel.readInt();
    }

    public static int A02(Parcel parcel, int i) {
        int iA01 = AbstractC48712Cu.A01(parcel, 20293);
        AbstractC48712Cu.A06(parcel, 1, i);
        return iA01;
    }

    public static int A03(C0Ma c0Ma, Boolean bool, Number number, String str) {
        c0Ma.A0C(TraceFieldType.AdhocEventName, str);
        c0Ma.A0A("is_meta_ai_app_installed", bool);
        c0Ma.A0B("media_id", null);
        c0Ma.A0B("media_index", null);
        c0Ma.A0B("mobile_app_id", null);
        c0Ma.A0B("quick_promotion_id", null);
        c0Ma.A0B("total_num_candidates", null);
        return number.intValue();
    }

    public static Intent A04(String str, Serializable serializable) {
        Intent intent = new Intent();
        intent.putExtra("auth_result_type", serializable);
        intent.putExtra("auth_token_extra", str);
        intent.setAction("com.facebook.payments.auth.ACTION_AUTH_COMPLETE");
        return intent;
    }

    public static Uri A05(String str) {
        return MjQ.A00.buildUpon().appendPath("package").appendPath(str).build();
    }

    public static Bundle A06(String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("can_use_alley_oop", z);
        bundle.putString("url", str);
        bundle.putString("package_name", str2);
        return bundle;
    }

    public static Parcelable A07(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }

    public static RemoteException A08(Object obj) {
        return new RemoteException(String.valueOf(obj).concat(" : Binder has died."));
    }

    public static KeyGenParameterSpec A09() {
        return new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
    }

    public static C2R7 A0A(String str) {
        C2R7 c2r7 = new C2R7("click");
        c2r7.A0E("pigeon_reserved_keyword_obj_type", str);
        return c2r7;
    }

    public static FbUserSession A0B(Fragment fragment) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(fragment.requireContext(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static ViewerContext A0C(C273418w c273418w) {
        return ((InterfaceC89084Dk) c273418w.A00.get()).Ax1();
    }

    public static NMI A0D(C0M4 c0m4) {
        return (NMI) c0m4.get();
    }

    public static C864740u A0E(C864640t c864640t, String str, List list) {
        c864640t.A0F = str;
        c864640t.A0J = list;
        c864640t.A06 = C0RG.A01;
        c864640t.A02();
        return c864640t.A01();
    }

    public static C864640t A0F(Object obj, AbstractCollection abstractCollection) {
        abstractCollection.add(obj);
        C864640t c864640t = new C864640t();
        c864640t.A0D = "authenticate";
        c864640t.A0E = "POST";
        return c864640t;
    }

    public static C273418w A0G() {
        return C273518x.A00(132785);
    }

    public static C57162hE A0H(C479229a c479229a, Function0 function0, Object[] objArr) {
        return (C57162hE) C2J4.A00(c479229a, function0, objArr);
    }

    public static NPK A0I(C46192Lt2 c46192Lt2) {
        NPK npk = (NPK) c46192Lt2.A06.get();
        AnonymousClass066.A00(c46192Lt2.A00);
        return npk;
    }

    public static NavigationLogs A0J(ImmutableMap.Builder builder, Object obj, Object obj2) {
        C24750yX.A0G(obj, 1);
        builder.put(obj2, obj);
        NavigationLogs navigationLogs = new NavigationLogs();
        navigationLogs.A00 = builder.build();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return navigationLogs;
    }

    public static OZM A0K(C0M4 c0m4) {
        return (OZM) c0m4.get();
    }

    public static PaymentsFlowStep A0L(String str, String str2, int i) {
        return new PaymentsFlowStep(str, i, str2);
    }

    public static Amount A0M(HT4 ht4) {
        return new Amount(ht4.A0t(575402001), ht4.getIntValue(-1019779949), ht4.getIntValue(-565489467));
    }

    public static PaymentPhaseWrapper A0N(C58462jc c58462jc, IdvPhaseLifecycleData idvPhaseLifecycleData) {
        C58462jc c58462jc2;
        TreeBuilderJNI treeBuilderJNI;
        Tree result;
        Object obj = HTY.A01;
        if (c58462jc == null) {
            c58462jc2 = null;
        } else {
            if (c58462jc.isValidGraphServicesJNIModel()) {
                result = c58462jc.reinterpret(C58462jc.class, -1637705107);
            } else {
                if ((c58462jc instanceof Tree) && c58462jc.isValidGraphServicesJNIModel() && (treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("PaymentPhase", C64Z.class, -1637705107, c58462jc)) != null) {
                    result = treeBuilderJNI.getResult(C58462jc.class, -1637705107);
                }
                c58462jc2 = null;
            }
            c58462jc2 = (C58462jc) result;
        }
        C2N6.A07(c58462jc2, "phase");
        PaymentPhaseWrapper paymentPhaseWrapper = new PaymentPhaseWrapper();
        paymentPhaseWrapper.A01 = idvPhaseLifecycleData;
        C2N6.A07(c58462jc2, "phase");
        paymentPhaseWrapper.A00 = c58462jc2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentPhaseWrapper;
    }

    public static WebViewToServiceMessageEnum A0O(String str, String str2, int i) {
        return new WebViewToServiceMessageEnum(str, i, str2);
    }

    public static FbTextView A0P(View view, int i) {
        return (FbTextView) view.requireViewById(i);
    }

    public static SafeParcelable A0Q(Intent intent, Parcelable.Creator creator, String str) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        return SafeParcelableSerializer.A00(creator, byteArrayExtra);
    }

    public static ImmutableList A0R(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public static ImmutableList A0S(List list) {
        return list.isEmpty() ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) list);
    }

    public static ListenableFuture A0T(FbUserSession fbUserSession, C99824lL c99824lL) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        c99824lL.A07 = new C53582a8(515262072463507L);
        return c1obA02.A04(c99824lL);
    }

    public static C44871L9k A0U(Object obj, Object obj2) {
        return new C44871L9k(AbstractC16250gj.A1H(obj, obj2));
    }

    public static InputStreamReader A0V(Resources resources, int i) throws Resources.NotFoundException {
        InputStream inputStreamOpenRawResource = resources.openRawResource(i);
        C24750yX.A0C(inputStreamOpenRawResource);
        return new InputStreamReader(inputStreamOpenRawResource, AnonymousClass062.A05);
    }

    public static Object A0W(C0X0 c0x0) {
        List listA0B = c0x0.A0U.A0B();
        C24750yX.A0C(listA0B);
        return AbstractC12100Xa.A0X(listA0B);
    }

    public static Object A0X(InterfaceC93664a3 interfaceC93664a3, C863740i c863740i, C1UK c1uk, Object obj, Object obj2) {
        return c1uk.A05(CallerContext.A09(obj.getClass(), NjO.__redex_internal_original_name), interfaceC93664a3, c863740i, obj2);
    }

    public static Object A0Y(InterfaceC93664a3 interfaceC93664a3, C1UK c1uk, Object obj, Object obj2) {
        return c1uk.A05(CallerContext.A09(obj.getClass(), NjO.__redex_internal_original_name), interfaceC93664a3, null, obj2);
    }

    public static String A0Z(BaseBundle baseBundle) {
        return baseBundle.getString("promiseID");
    }

    public static String A0a(NjO njO) {
        return ((C59362mL) njO.A0f.get()).A02();
    }

    public static String A0b(C4JC c4jc, FbSharedPreferences fbSharedPreferences, String str) {
        return fbSharedPreferences.BGI((C28051Cd) c4jc.A06(str), null);
    }

    public static String A0c(C89174Dt c89174Dt) {
        return c89174Dt.A00.A0A();
    }

    public static String A0d(C273418w c273418w) {
        return C30851Pw.A00((C30851Pw) c273418w.A00.get()).A01;
    }

    public static String A0e(MoreObjects.ToStringHelper toStringHelper, Object obj, String str) {
        toStringHelper.add(str, obj);
        return toStringHelper.toString();
    }

    public static String A0f(String str) {
        return AbstractC10760Rg.A0q("UID: [", "]  PID: [", "] ", Process.myUid(), Process.myPid()).concat(str);
    }

    public static String A0g(String str, StringBuilder sb) {
        sb.append("BLF.plugins.");
        sb.append(str);
        return AbstractC10760Rg.A0Z("BLF.plugins.", str);
    }

    public static String A0h(String str, Throwable th, Object[] objArr) {
        Log.e("PlayCore", "Unable to format ".concat(str), th);
        return AbstractC10760Rg.A0x(str, " [", TextUtils.join(", ", objArr), "]");
    }

    public static String A0i(String str, Map map) {
        return (String) AbstractC104534v3.A00(str, map);
    }

    public static String A0j(byte[] bArr, String str) {
        Charset charsetForName = Charset.forName(str);
        C24750yX.A0C(charsetForName);
        return new String(bArr, charsetForName);
    }

    public static StringBuilder A0k(int i, int i2) {
        return new StringBuilder(i + i2);
    }

    public static ByteBuffer A0l(int i) {
        return ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
    }

    @NeverInline
    public static LinkedHashMap A0m(Object obj, Object obj2, Map map) {
        return C05A.A05(map, C03S.A01(new C03R(obj, obj2)));
    }

    public static Set A0n(C0K4 c0k4) {
        return (Set) c0k4.getValue();
    }

    public static C03L A0o(String str, Set set) {
        return new C03L(str, set);
    }

    public static void A0p() {
        if (C17950lL.A01()) {
            return;
        }
        C17950lL.A00(new C17730ku());
    }

    public static void A0q(BaseBundle baseBundle, String str, JSONObject jSONObject) {
        baseBundle.putString(str, jSONObject.getString(str));
    }

    public static void A0r(Parcelable parcelable, C49Y c49y, String str, double d) {
        Intent intent = new Intent(str);
        intent.putExtra("resource", parcelable);
        intent.putExtra(MDo.__redex_internal_original_name, d);
        c49y.Cur(intent);
    }

    public static void A0s(TextWatcher textWatcher, PaymentFormEditTextView paymentFormEditTextView) {
        paymentFormEditTextView.A02.addTextChangedListener(textWatcher);
    }

    public static void A0t(TextView textView, C0DK c0dk) {
        textView.setText(c0dk.A00());
    }

    public static void A0u(AccountCandidateModel accountCandidateModel) {
        accountCandidateModel.A03 = new ArrayList();
        accountCandidateModel.A01 = new ArrayList();
        accountCandidateModel.A05 = new ArrayList();
        accountCandidateModel.A00 = new ArrayList();
        accountCandidateModel.A04 = new ArrayList();
        accountCandidateModel.A02 = new ArrayList();
        accountCandidateModel.A06 = new ArrayList();
    }

    public static void A0v(AccountCandidateModel accountCandidateModel, Boolean bool) {
        accountCandidateModel.recoveryAssistiveIdFlow = "none";
        accountCandidateModel.arCodeEntryLithoMigration = "";
        accountCandidateModel.shouldCallLaraEndpoint = bool;
        accountCandidateModel.laraArUpdateMsgrSsoUI = bool;
        accountCandidateModel.laraArUpdateInitiateViewUI = bool;
        accountCandidateModel.laraArEnableRandomRec = bool;
        accountCandidateModel.laraArEnableStrongRec = bool;
        accountCandidateModel.laraArDecision = "default";
        accountCandidateModel.uidForOAuth = "";
        accountCandidateModel.canShowProfilePicAndName = false;
        accountCandidateModel.enableMsgrSsoArBypassOtherAuthMethods = false;
        accountCandidateModel.enableAutoConf = false;
        accountCandidateModel.shouldSkipResetPasswordAfterArBypass = false;
        accountCandidateModel.shouldShowPNSeparateChoices = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A0w(C2R7 c2r7, C34144G8w c34144G8w, StickerStoreFragment stickerStoreFragment, String str, String str2) {
        c2r7.A0E(str, str2);
        c2r7.A0E("store_tab", stickerStoreFragment.A08.toString());
        AnonymousClass066.A00(stickerStoreFragment.A04);
        c34144G8w.A00(c2r7);
    }

    public static void A0x(AnonymousClass088 anonymousClass088, C62112rg c62112rg) {
        c62112rg.A5q(anonymousClass088, "product_type");
        c62112rg.A5q(MKL.ANDROID, "platform");
        c62112rg.A6X("actual_event_time", Long.valueOf(System.currentTimeMillis()));
    }

    public static void A0y(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, Map map) {
        c62112rg.A7h(abstractC09640Lv, "event_payload");
        c62112rg.A6Z("extra_data", map);
        c62112rg.Beo();
    }

    public static void A0z(C62112rg c62112rg, String str, Map map) {
        c62112rg.A7f("event", str);
        c62112rg.A6Z("extra", map);
        c62112rg.Beo();
    }

    public static void A10(LLK llk, String str, boolean z) {
        FragmentActivity activity = llk.getActivity();
        NOT not = llk.A0R;
        if (activity != null) {
            activity.getLifecycle().addObserver(new C48879Nca(llk, not, str, z));
        }
    }

    public static void A11(GraphQlCallInput graphQlCallInput, String str) {
        graphQlCallInput.A0A("payment_type", str);
    }

    public static void A12(C0M4 c0m4, int i) {
        ((QuickPerformanceLogger) c0m4.get()).markerEnd(i, (short) 3);
    }

    public static void A13(LTR ltr, int i, int i2) {
        ltr.A01.setVisibility(i);
        ltr.A02.setVisibility(i2);
        ltr.A03.setVisibility(i2);
    }

    public static void A14(BaseLoadingActionDialogFragment baseLoadingActionDialogFragment, C2OL c2ol, String str) {
        c2ol.A02(str);
        BaseLoadingActionDialogFragment.A0B(baseLoadingActionDialogFragment);
        TraceLogger.broadcastEvent(10000008, 0, null);
    }

    public static void A15(DataValue dataValue) {
        dataValue.mDataType = new NullType();
        dataValue.mIntValue = null;
        dataValue.mFloatValue = null;
        dataValue.mStringValue = null;
    }

    public static void A16(PaymentFormEditTextView paymentFormEditTextView, int i) {
        paymentFormEditTextView.A02.setInputType(i);
    }

    @NeverInline
    public static void A17(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, Object obj) {
        C36443HSz c36443HSz = new C36443HSz();
        c36443HSz.A02(obj);
        AbstractC36680HbT.A00(c36624HaZ, c36443HSz.A01(), interfaceC44543KyP);
    }

    public static void A18(Object obj) {
        C5IB c5ib = (C5IB) obj;
        C24750yX.A0G(c5ib, 0);
        c5ib.A0C = true;
    }

    public static void A19(Object obj, String str, String str2) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) obj, C1OD.A02, str);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("legal_screen_entry_source", str2);
            c62112rgA00.Beo();
        }
    }

    public static void A1A(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static void A1B(AbstractCollection abstractCollection, JSONArray jSONArray, int i) {
        abstractCollection.add(jSONArray.getString(i));
    }

    public static void A1C(Iterator it, JSONObject jSONObject) {
        Map.Entry entry = (Map.Entry) it.next();
        jSONObject.put((String) entry.getKey(), entry.getValue());
    }

    public static boolean A1D(C99424kh c99424kh) {
        return ((MobileConfigUnsafeContext) c99424kh.A00).Ac4(36311728008335157L);
    }

    public static boolean A1E(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC182628ie.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC182628ie.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1F(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC182148hd.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC182148hd.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1G(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = C5TK.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : C5TK.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1H(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC182668ik.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC182668ik.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1I(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC182698in.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC182698in.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1J(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC182678il.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC182678il.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1K(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = AbstractC182518iQ.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : AbstractC182518iQ.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1L(C1YE c1ye, AtomicInteger atomicInteger) {
        Boolean bool;
        int i = C1Y5.A00;
        int i2 = AbstractC46734MNo.A00;
        if (i2 != i || (bool = AbstractC46734MNo.A01) == null) {
            if (AbstractC46734MNo.A01 == null || i2 != i) {
                atomicInteger.getAndIncrement();
                c1ye.A03("messaging.notify.mutexapp.NotifyMutexappKillSwitch");
                try {
                    try {
                        AbstractC46734MNo.A01 = true;
                        AbstractC46734MNo.A00 = i;
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    c1ye.A01();
                }
            }
            bool = AbstractC46734MNo.A01;
        }
        return bool.booleanValue();
    }

    public static boolean A1M(C1YE c1ye, AtomicInteger atomicInteger) {
        int i = C1Y5.A00;
        Boolean boolA00 = C8YY.A00(i);
        return boolA00 != null ? boolA00.booleanValue() : C8YY.A01(c1ye, atomicInteger, i);
    }

    public static boolean A1N(StickerPack stickerPack, StickerStoreFragment stickerStoreFragment) {
        return stickerPack.A06.A01((EnumC147146tj) stickerStoreFragment.A0F.get());
    }

    public static boolean A1O(Capabilities capabilities) {
        C24750yX.A0G(capabilities, 0);
        return capabilities.A00(119);
    }

    public static boolean A1P(Object obj) {
        return CredentialProviderBaseController.retryables.contains(Integer.valueOf(((C682739i) obj).mStatus.A00));
    }

    public static boolean A1Q(Object obj, C03L c03l) {
        return c03l.A07((CharSequence) obj);
    }

    public static boolean A1R(String str) {
        return str.equals("overlay_position");
    }

    public static boolean A1S(Set set) {
        return set.contains("overlayPosition");
    }

    public static boolean A1T(Object[] objArr, int i) {
        if (i == 0) {
            return false;
        }
        objArr[0] = "read_receipt_row";
        return true;
    }

    public static boolean A1U(Object[] objArr, int i) {
        if (i == 0) {
            return false;
        }
        objArr[0] = "shared_media";
        return true;
    }

    public static boolean A1V(Object[] objArr, int i) {
        if (i == 0) {
            return false;
        }
        objArr[0] = "message_permissions_row";
        return true;
    }

    public static boolean A1W(Object[] objArr, int i) {
        if (i == 0) {
            return false;
        }
        objArr[0] = "group_block_member_row";
        return true;
    }

    public static boolean A1X(Object[] objArr, int i) {
        if (i == 0) {
            return false;
        }
        objArr[0] = "mute_row";
        return true;
    }

    @NeverInline
    public static byte[] A1Y(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] A1Z(String str, String str2) {
        Charset charsetForName = Charset.forName(str);
        C24750yX.A0C(charsetForName);
        byte[] bytes = str2.getBytes(charsetForName);
        C24750yX.A0C(bytes);
        return bytes;
    }

    public static byte[] A1a(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    public static Object[] A1b(int i, int i2) {
        return new Object[]{Integer.valueOf(i), Integer.valueOf(i2)};
    }
}
