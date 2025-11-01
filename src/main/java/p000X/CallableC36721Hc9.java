package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerDoodleFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.http.interfaces.RequestPriority;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;
import com.facebook.smartcapture.logging.SelfieCaptureLoggerActivity;
import com.facebook.smartcapture.p109ui.consent.ResolvedConsentTextsProvider;
import com.facebook.smartcapture.view.SelfieOnboardingActivity;
import com.facebook.stash.core.Stash;
import com.instagram.common.bloks.componentquery.cache.DiskCacheMetadata;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hc9 */
/* loaded from: classes8.dex */
public final class CallableC36721Hc9 implements Callable {

    /* renamed from: $t */
    public final int f2168$t;
    public final Object A00;

    public CallableC36721Hc9(Object obj, int i) {
        this.f2168$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0025  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Exception {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Bitmap drawingCache;
        Map mapA0E;
        Object object;
        String str6;
        boolean z;
        Drawable drawableA06;
        J64 j64;
        ResolvedConsentTextsProvider resolvedConsentTextsProvider;
        InterfaceC44340Kv1 interfaceC44340Kv1;
        try {
            switch (this.f2168$t) {
                case 0:
                    JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) this.A00;
                    JKA jka = new JKA();
                    jka.A00 = jsReplyProxyBoundaryInterface;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return jka;
                case 1:
                    C36722HcA c36722HcA = (C36722HcA) this.A00;
                    AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", "clear");
                    c36722HcA.A01.A00.removeAll();
                    C36722HcA.A01(c36722HcA, C05A.A0E());
                    AbstractC40851qU.A00();
                    return C0Es.A00;
                case 2:
                    C36722HcA c36722HcA2 = (C36722HcA) this.A00;
                    AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", "initialize_metadata");
                    Stash stash = c36722HcA2.A01.A00;
                    byte[] resourceToMemory = stash.readResourceToMemory("__disk_metadata");
                    if (resourceToMemory == null) {
                        mapA0E = C05A.A0E();
                    } else {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(resourceToMemory);
                        try {
                            try {
                                object = new ObjectInputStream(byteArrayInputStream).readObject();
                                str6 = "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>";
                            } finally {
                            }
                        } catch (ClassCastException unused) {
                            stash.remove("__disk_metadata");
                            mapA0E = C05A.A0E();
                        }
                        if (object != null) {
                            Map map = (Map) object;
                            mapA0E = AbstractC36438HSt.A10(map);
                            Iterator itA12 = AnonymousClass001.A12(map);
                            while (itA12.hasNext()) {
                                Map.Entry entry = (Map.Entry) itA12.next();
                                Object key = entry.getKey();
                                object = entry.getValue();
                                str6 = "null cannot be cast to non-null type com.instagram.common.bloks.componentquery.cache.DiskCacheMetadata";
                                if (object != null) {
                                    mapA0E.put(key, (DiskCacheMetadata) object);
                                }
                            }
                            byteArrayInputStream.close();
                        }
                        C24750yX.A0K(object, str6);
                        throw C0RU.createAndThrow();
                    }
                    long jNow = c36722HcA2.A02.now();
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator itA122 = AnonymousClass001.A12(mapA0E);
                    while (itA122.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) itA122.next();
                        if (jNow - ((DiskCacheMetadata) entry2.getValue()).responseCreatedTimestampMs < 604800000) {
                            linkedHashMapA10.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    c36722HcA2.A05.set(linkedHashMapA10);
                    AbstractC40851qU.A00();
                    return C0Es.A00;
                case 3:
                    BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment = (BugReporterImagePickerDoodleFragment) this.A00;
                    CallerContext callerContext = BugReporterImagePickerDoodleFragment.A0C;
                    FrameLayout frameLayout = bugReporterImagePickerDoodleFragment.A00;
                    if (frameLayout != null) {
                        frameLayout.setDrawingCacheEnabled(true);
                        frameLayout.buildDrawingCache();
                        drawingCache = frameLayout.getDrawingCache();
                    } else {
                        drawingCache = null;
                    }
                    if (drawingCache == null) {
                        throw new Exception("Failed to get drawing cache.");
                    }
                    AbstractC11090Sv.A00(drawingCache);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawingCache);
                    C24750yX.A0C(bitmapCreateBitmap);
                    FrameLayout frameLayout2 = bugReporterImagePickerDoodleFragment.A00;
                    if (frameLayout2 != null) {
                        frameLayout2.setDrawingCacheEnabled(false);
                    }
                    File fileA08 = ((L9S) C273418w.A0D(bugReporterImagePickerDoodleFragment.A08)).A08(C0RG.A00, "bugreporter-doodle-", ".png");
                    if (fileA08 == null) {
                        throw new Exception("Failed to create temporary file.");
                    }
                    Uri uriFromFile = Uri.fromFile(fileA08);
                    String path = uriFromFile.getPath();
                    if (path == null) {
                        throw new Exception("Failed to get path from Uri.");
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(path);
                    try {
                        ((InterfaceC44429KwX) C273418w.A0D(bugReporterImagePickerDoodleFragment.A07)).AHG(bitmapCreateBitmap, fileOutputStream);
                        return uriFromFile;
                    } finally {
                        fileOutputStream.close();
                    }
                case 4:
                    InterfaceC55930Rsg interfaceC55930Rsg = (InterfaceC55930Rsg) this.A00;
                    interfaceC55930Rsg.onStart();
                    C53928Qj7 c53928Qj7 = K66.A01;
                    interfaceC55930Rsg.Bwf(c53928Qj7);
                    return c53928Qj7;
                case 5:
                    C64352vo c64352voA00 = C64352vo.A00(92);
                    C37770HxA c37770HxA = (C37770HxA) this.A00;
                    int dimensionPixelSize = AbstractC93744aC.A05(c37770HxA).getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
                    c64352voA00.A08("appointment_id", c37770HxA.A05);
                    c64352voA00.A09("page_service_image_height", dimensionPixelSize);
                    c64352voA00.A09("page_service_image_width", dimensionPixelSize);
                    c64352voA00.A09(C18M.A00(545), AbstractC93744aC.A05(c37770HxA).getDimensionPixelSize(C01882._name_removed__res_0x7f190028));
                    FbUserSession fbUserSession = c37770HxA.A00;
                    if (fbUserSession != null) {
                        c37770HxA.requireContext();
                        C1OB c1obA02 = C1O9.A02(fbUserSession);
                        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
                        c84793wtA0e.A0F(false);
                        c84793wtA0e.A03.A01 = RequestPriority.INTERACTIVE;
                        AbstractC93734aB.A1N(c84793wtA0e, 719088512172496L);
                        return c1obA02.A03(c84793wtA0e);
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                case 6:
                    RejectAppointmentActivity rejectAppointmentActivity = (RejectAppointmentActivity) this.A00;
                    C178148Ze c178148Ze = rejectAppointmentActivity.A0D;
                    if (rejectAppointmentActivity.A02 != null) {
                        C178148Ze.A00(c178148Ze, "profservices_booking_admin_decline_request", rejectAppointmentActivity.A03, rejectAppointmentActivity.A04, rejectAppointmentActivity.A06);
                        return rejectAppointmentActivity.A3F();
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                case 7:
                    RejectAppointmentActivity rejectAppointmentActivity2 = (RejectAppointmentActivity) this.A00;
                    C178148Ze c178148Ze2 = rejectAppointmentActivity2.A0D;
                    str = "fbUserSession";
                    if (rejectAppointmentActivity2.A02 != null) {
                        C178148Ze.A00(c178148Ze2, "booking_admin_tapped_cancel_appointment", rejectAppointmentActivity2.A03, rejectAppointmentActivity2.A04, rejectAppointmentActivity2.A06);
                        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, rejectAppointmentActivity2.A06, "appointment_id");
                        EditText editText = rejectAppointmentActivity2.A00;
                        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, String.valueOf(editText != null ? editText.getText() : null), "cancel_reason");
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                        FbUserSession fbUserSession2 = rejectAppointmentActivity2.A02;
                        if (fbUserSession2 != null) {
                            C1OB c1ob = (C1OB) C1C7.A02(null, fbUserSession2, 16586);
                            C99824lL c99824lLA0C = ECJ.A0C(graphQlQueryParamSetA0E, new C84803wu(C38037I5e.class, "FOAMerchantCancelAppointment", null, "input", "fbandroid", -1483038010, 96, 263263979L, 263263979L, false, true));
                            AbstractC93734aB.A1N(c99824lLA0C, 719088512172496L);
                            return c1ob.A04(c99824lLA0C);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                case 8:
                    RejectAppointmentActivity rejectAppointmentActivity3 = (RejectAppointmentActivity) this.A00;
                    boolean zAreEqual = C24750yX.areEqual(rejectAppointmentActivity3.A05, "ADMIN_CANCEL");
                    str = "fbUserSession";
                    C178148Ze c178148Ze3 = rejectAppointmentActivity3.A0D;
                    FbUserSession fbUserSession3 = rejectAppointmentActivity3.A02;
                    if (zAreEqual) {
                        if (fbUserSession3 != null) {
                            str2 = rejectAppointmentActivity3.A03;
                            str3 = rejectAppointmentActivity3.A06;
                            str4 = rejectAppointmentActivity3.A04;
                            str5 = "booking_admin_tapped_cancel_appointment";
                            C178148Ze.A00(c178148Ze3, str5, str2, str4, str3);
                            return rejectAppointmentActivity3.A3F();
                        }
                        C24750yX.A0O(str);
                    } else {
                        if (fbUserSession3 != null) {
                            str2 = rejectAppointmentActivity3.A03;
                            str3 = rejectAppointmentActivity3.A06;
                            str4 = rejectAppointmentActivity3.A04;
                            str5 = "booking_consumer_tapped_cancel_appointment";
                            C178148Ze.A00(c178148Ze3, str5, str2, str4, str3);
                            return rejectAppointmentActivity3.A3F();
                        }
                        C24750yX.A0O(str);
                    }
                    throw C0RU.createAndThrow();
                case 9:
                    RejectAppointmentActivity rejectAppointmentActivity4 = (RejectAppointmentActivity) this.A00;
                    C178148Ze c178148Ze4 = rejectAppointmentActivity4.A0D;
                    str = "fbUserSession";
                    if (rejectAppointmentActivity4.A02 != null) {
                        C178148Ze.A00(c178148Ze4, "profservices_booking_admin_decline_request", rejectAppointmentActivity4.A03, rejectAppointmentActivity4.A04, rejectAppointmentActivity4.A06);
                        C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, rejectAppointmentActivity4.A06, "appointment_id");
                        EditText editText2 = rejectAppointmentActivity4.A00;
                        GraphQlQueryParamSet graphQlQueryParamSetA0E2 = AbstractC93744aC.A0E(c06tA0Q2, String.valueOf(editText2 != null ? editText2.getText() : null), "decline_reason");
                        GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0E2, "input");
                        FbUserSession fbUserSession4 = rejectAppointmentActivity4.A02;
                        if (fbUserSession4 != null) {
                            C1OB c1ob2 = (C1OB) C1C7.A02(null, fbUserSession4, 16586);
                            C99824lL c99824lLA0C2 = ECJ.A0C(graphQlQueryParamSetA0E2, new C84803wu(C38038I5f.class, "FOAMerchantDeclineAppointment", null, "input", "fbandroid", -1544544620, 96, 1083263611L, 1083263611L, false, true));
                            AbstractC93734aB.A1N(c99824lLA0C2, 719088512172496L);
                            return c1ob2.A04(c99824lLA0C2);
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                case 10:
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    RejectAppointmentActivity rejectAppointmentActivity5 = (RejectAppointmentActivity) this.A00;
                    String str7 = rejectAppointmentActivity5.A06;
                    if (str7 == null) {
                        str7 = "";
                    }
                    graphQlQueryParamSetA0U.A06("appointment_id", str7);
                    FbUserSession fbUserSession5 = rejectAppointmentActivity5.A02;
                    if (fbUserSession5 != null) {
                        C1OB c1ob3 = (C1OB) C1C7.A02(null, fbUserSession5, 16586);
                        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38040I5h.class, null, "FetchAppointmentCancelFlowQuery", null, "fbandroid", null, -1664839793, 0, 749013640L, 749013640L, false, true));
                        c84793wtA0F.A03.A01 = RequestPriority.INTERACTIVE;
                        AbstractC93754aD.A1B(c84793wtA0F, false);
                        AbstractC93734aB.A1N(c84793wtA0F, 719088512172496L);
                        return c1ob3.A06(c84793wtA0F);
                    }
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                default:
                    AbstractC39019Ier abstractC39019Ier = (AbstractC39019Ier) this.A00;
                    FragmentActivity activity = abstractC39019Ier.getActivity();
                    if (activity == 0) {
                        return AnonymousClass001.A0t();
                    }
                    Bundle bundle = abstractC39019Ier.mArguments;
                    if (bundle != null) {
                        z = bundle.getBoolean("no_face_tracker");
                    }
                    Object obj = bundle != null ? bundle.get("training_consent") : null;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C41788JnZ c41788JnZ = ((AbstractC39022Ieu) abstractC39019Ier).A00;
                    if (c41788JnZ == null) {
                        drawableA06 = AbstractC22352AkD.A06(0);
                    } else if (z) {
                        Context contextRequireContext = abstractC39019Ier.requireContext();
                        Drawable drawableA00 = C41788JnZ.A00(contextRequireContext, AbstractC93764aE.A08(contextRequireContext), c41788JnZ, C01903.sc_anim_selfie_head_movement_sequence);
                        if (drawableA00 == null) {
                            drawableA06 = AbstractC22352AkD.A06(0);
                        } else {
                            Property property = C37103Hia.A0C;
                            Context contextRequireContext2 = abstractC39019Ier.requireContext();
                            EnumC39886IwV enumC39886IwV = EnumC39886IwV.A03;
                            C37103Hia c37103Hia = new C37103Hia(contextRequireContext2, C0RG.A00, new EnumC39886IwV[]{enumC39886IwV, EnumC39886IwV.A02, EnumC39886IwV.A05, enumC39886IwV});
                            C37122Hit c37122Hit = new C37122Hit();
                            c37122Hit.A00 = drawableA00;
                            drawableA00.setCallback(c37122Hit);
                            c37122Hit.A01 = c37103Hia;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            drawableA06 = c37122Hit;
                        }
                    } else {
                        Drawable drawableA002 = C41788JnZ.A00(activity, AbstractC93764aE.A08(activity), c41788JnZ, C01903.sc_anim_selfie_direction);
                        C24750yX.A0F(drawableA002);
                        drawableA06 = drawableA002;
                    }
                    if (obj == null || abstractC39019Ier.A00.get() == null) {
                        C41788JnZ c41788JnZ2 = ((AbstractC39022Ieu) abstractC39019Ier).A00;
                        Drawable drawableA062 = c41788JnZ2 == null ? AbstractC22352AkD.A06(0) : c41788JnZ2.A04().A02(activity, SY2.AFv);
                        Integer numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f14016a);
                        j64 = new J64();
                        j64.A01 = R.string._name_removed__res_0x7f14016b;
                        j64.A00 = R.string._name_removed__res_0x7f140165;
                        j64.A03 = drawableA06;
                        j64.A06 = true;
                        j64.A02 = drawableA062;
                        j64.A05 = numValueOf;
                        j64.A04 = null;
                    } else {
                        Parcelable parcelable = bundle != null ? bundle.getParcelable("texts_provider") : null;
                        if (!(parcelable instanceof ResolvedConsentTextsProvider) || (resolvedConsentTextsProvider = (ResolvedConsentTextsProvider) parcelable) == null) {
                            throw AnonymousClass001.A0L("Missing consent texts provider");
                        }
                        abstractC39019Ier.requireContext();
                        C40242J6f c40242J6f = resolvedConsentTextsProvider.A00;
                        C41788JnZ c41788JnZ3 = ((AbstractC39022Ieu) abstractC39019Ier).A00;
                        Drawable drawableA063 = c41788JnZ3 == null ? AbstractC22352AkD.A06(0) : c41788JnZ3.A04().A02(activity, SY2.AFv);
                        Object obj2 = abstractC39019Ier.A00.get();
                        C24750yX.A0F(obj2);
                        Pds pds = Pds.A02;
                        boolean zA1W = C18O.A1W(obj, pds);
                        C24750yX.A0G(c40242J6f, 2);
                        C37296Hmi c37296Hmi = new C37296Hmi(activity);
                        c37296Hmi.A04 = c40242J6f;
                        c37296Hmi.A03 = (InterfaceC44340Kv1) obj2;
                        if (activity instanceof SelfieCaptureLoggerActivity) {
                            c37296Hmi.A02 = ((SelfieCaptureLoggerActivity) activity).getLogger();
                        }
                        View.inflate(activity, C01932._name_removed__res_0x7f1e06ed, c37296Hmi);
                        ImageView imageView = (ImageView) AbstractC165617oR.A0B(c37296Hmi, R.id._name_removed__res_0x7f0b1395);
                        c37296Hmi.A01 = AbstractC165607oQ.A0B(c37296Hmi, R.id._name_removed__res_0x7f0b1396);
                        c37296Hmi.A00 = AbstractC165607oQ.A0B(c37296Hmi, R.id._name_removed__res_0x7f0b1393);
                        if (drawableA063 != null) {
                            imageView.setColorFilter(AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040b9f));
                            imageView.setImageDrawable(drawableA063);
                        }
                        TextView textView = c37296Hmi.A01;
                        C24750yX.A0F(textView);
                        textView.setTextColor(AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040ba0));
                        TextView textView2 = c37296Hmi.A00;
                        C24750yX.A0F(textView2);
                        textView2.setTextColor(AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040ba0));
                        if (zA1W) {
                            c37296Hmi.A00();
                            interfaceC44340Kv1 = c37296Hmi.A03;
                            if (interfaceC44340Kv1 != null) {
                                C53398QFp c53398QFp = ((SelfieOnboardingActivity) interfaceC44340Kv1).A00;
                                C24750yX.A0F(c53398QFp);
                                c53398QFp.A00.edit().putString("consent_decision", pds.name()).apply();
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            j64 = new J64();
                            j64.A01 = R.string._name_removed__res_0x7f14016b;
                            j64.A00 = R.string._name_removed__res_0x7f140165;
                            j64.A03 = drawableA06;
                            j64.A06 = true;
                            j64.A02 = null;
                            j64.A05 = null;
                            j64.A04 = c37296Hmi;
                        } else {
                            c37296Hmi.A01();
                            interfaceC44340Kv1 = c37296Hmi.A03;
                            if (interfaceC44340Kv1 != null) {
                                pds = Pds.A03;
                                C53398QFp c53398QFp2 = ((SelfieOnboardingActivity) interfaceC44340Kv1).A00;
                                C24750yX.A0F(c53398QFp2);
                                c53398QFp2.A00.edit().putString("consent_decision", pds.name()).apply();
                            }
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            j64 = new J64();
                            j64.A01 = R.string._name_removed__res_0x7f14016b;
                            j64.A00 = R.string._name_removed__res_0x7f140165;
                            j64.A03 = drawableA06;
                            j64.A06 = true;
                            j64.A02 = null;
                            j64.A05 = null;
                            j64.A04 = c37296Hmi;
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(j64);
                    C41788JnZ c41788JnZ4 = ((AbstractC39022Ieu) abstractC39019Ier).A00;
                    Drawable drawableA064 = c41788JnZ4 == null ? AbstractC22352AkD.A06(0) : C41788JnZ.A00(activity, AbstractC93764aE.A08(activity), c41788JnZ4, C01903.sc_anim_selfie_take);
                    J64 j642 = new J64();
                    j642.A01 = R.string._name_removed__res_0x7f14016c;
                    j642.A00 = R.string._name_removed__res_0x7f140166;
                    j642.A03 = drawableA064;
                    j642.A06 = true;
                    j642.A02 = null;
                    j642.A05 = null;
                    j642.A04 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(j642);
                    return arrayListA0t;
            }
        } catch (Throwable th) {
            AbstractC40851qU.A00();
            throw th;
        }
    }
}
