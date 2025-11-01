package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;
import com.facebook.messaging.encryptedbackups.appjob.EncryptedBackupOmnistoreRegisterJob;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.fragment.GDriveSetupRestoreFragment;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbSetupRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsResetYourRecoveryCodeFragment;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLConnection;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.DwW */
/* loaded from: classes6.dex */
public final class C29677DwW extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1507$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29677DwW(int i, Object obj, Object obj2) {
        super(0);
        this.f1507$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static C29677DwW A00(Object obj, Object obj2, int i) {
        return new C29677DwW(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v38, types: [int, java.io.Closeable] */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws COz, IOException {
        String str;
        InterfaceC89104Dm interfaceC89104Dm;
        Object objA00;
        Function1 function1;
        Object obj;
        InterfaceC89104Dm interfaceC89104Dm2;
        Object objA002;
        boolean z;
        C23160AyC c23160AyC;
        Object objInvoke;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        ParticipantInfo participantInfo;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        switch (this.f1507$t) {
            case 0:
                return AbstractC22358AkJ.A0u((AbstractC90674Kz) this.A00, 67384);
            case 1:
                C479229a c479229a = (C479229a) this.A00;
                C25101BqU c25101BqU = (C25101BqU) this.A01;
                int i = c25101BqU.A02;
                long j = c25101BqU.A04;
                C24750yX.A0G(c479229a, 0);
                float fA01 = AbstractC22358AkJ.A01(c479229a, j);
                float[] fArr = new float[8];
                int i2 = 0;
                do {
                    fArr[i2] = fA01;
                    i2++;
                } while (i2 < 8);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(i);
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setShape(0);
                return gradientDrawable;
            case 2:
                EY5 ey5 = (EY5) this.A01;
                C35296Gpd c35296Gpd = new C35296Gpd(ey5);
                C273418w.A0G(ey5.A01);
                return new EFP((Context) AbstractC93744aC.A0f((C1Ae) this.A00, 66026), c35296Gpd, C0RG.A00);
            case 3:
                ((C4CP) this.A00).Cg8((ThreadViewParams) this.A01);
                return C0Es.A00;
            case 4:
                C25074Bq3 c25074Bq3 = (C25074Bq3) this.A01;
                BOE boe = c25074Bq3.A05;
                if (boe != null && boe.A0m() != null) {
                    return null;
                }
                ((C22539AnJ) AbstractC165617oR.A0o(this.A00)).A02(CO6.A06, c25074Bq3.A04).A01();
                return null;
            case 5:
                ((C8II) AbstractC165617oR.A0o(this.A00)).A04(((C24724BkP) this.A01).A04);
                return C0Es.A00;
            case 6:
                function1 = ((C25017Bp8) this.A01).A04;
                obj = this.A00;
                function1.invoke(obj);
                return C0Es.A00;
            case 7:
            case 8:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 26:
            case 27:
            case 28:
            case 29:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 45:
            case 47:
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 9:
                ThreadNameSettingDialogFragment threadNameSettingDialogFragment = (ThreadNameSettingDialogFragment) this.A01;
                C1OF c1of = (C1OF) C273418w.A0D(threadNameSettingDialogFragment.A08);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                ThreadKey threadKey = threadNameSettingDialogFragment.A02;
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("broadcast_cause", EnumC114065Wr.THREAD_RENAME);
                c1of.A08(bundleA0G, fbUserSession, threadKey, "ThreadNameSettingDialogFragment");
                threadNameSettingDialogFragment.A10();
                return C0Es.A00;
            case 10:
                C120685mW c120685mW = new C120685mW();
                Iterator it = ((C24350BeN) this.A01).A03.iterator();
                while (it.hasNext()) {
                    c120685mW.A03(AbstractC480029j.A08((C479229a) this.A00, ((CLW) it.next()).titleRes));
                }
                return c120685mW.A00();
            case 11:
                return Boolean.valueOf(C25185Brq.A06((C113975Wi) this.A00, (C25185Brq) this.A01));
            case 12:
                Runnable runnableA10 = AbstractC22359AkK.A10(this.A00);
                if (runnableA10 != null) {
                    ((C24351BeO) this.A01).A00.removeCallbacks(runnableA10);
                }
                return C0Es.A00;
            case 13:
                function1 = (Function1) this.A00;
                obj = this.A01;
                function1.invoke(obj);
                return C0Es.A00;
            case 14:
                A0Q a0q = (A0Q) this.A00;
                C9NV c9nv = (C9NV) this.A01;
                FbUserSession fbUserSession2 = c9nv.A00;
                Message message = c9nv.A02;
                ThreadSummary threadSummary = c9nv.A03;
                C24750yX.A0I(fbUserSession2, message);
                if (message.A1f == null || (participantInfo = message.A0L) == null || participantInfo.A0G.f3830id == null || threadSummary == null) {
                    return null;
                }
                A0Q.A00(fbUserSession2, a0q, message, threadSummary, "edit_history_impression", "message_actions");
                return null;
            case 15:
                C5H1 c5h1 = (C5H1) C273418w.A0D(((EncryptedBackupOmnistoreRegisterJob) this.A01).A01);
                C48c c48cA0A = C273418w.A0A(c5h1.A01);
                c48cA0A.CkB(AbstractC93754aD.A0a(c5h1.A02, C1DM.A5V), C273418w.A00(c5h1.A00));
                c48cA0A.commitImmediately();
                return C0Es.A00;
            case 21:
                C19p c19pA0L = AbstractC165627oS.A0L();
                Fragment fragment = (Fragment) this.A01;
                FbUserSession fbUserSessionA05 = c19pA0L.A05(fragment);
                GoogleAuthController googleAuthController = (GoogleAuthController) AbstractC272018e.A05(82338);
                GoogleDriveViewData googleDriveViewData = new GoogleDriveViewData(AbstractC22354AkF.A02(fragment, 147753), fbUserSessionA05, (EnumC25963CLj) this.A00, C0RG.A00);
                AbstractC272018e.A05(147754);
                Application applicationA07 = AbstractC22355AkG.A07(fragment);
                AbstractC165637oT.A1P(applicationA07, fbUserSessionA05, googleAuthController);
                C23167AyJ c23167AyJ = new C23167AyJ(applicationA07);
                c23167AyJ.A00 = applicationA07;
                c23167AyJ.A01 = fbUserSessionA05;
                c23167AyJ.A03 = googleDriveViewData;
                c23167AyJ.A02 = googleAuthController;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23167AyJ;
            case 22:
                GDriveSetupRestoreFragment gDriveSetupRestoreFragment = (GDriveSetupRestoreFragment) this.A01;
                GoogleDriveViewData.A05(gDriveSetupRestoreFragment.A1b(), "GDRIVE_ERROR_DIALOG_CLICK_RETRY");
                gDriveSetupRestoreFragment.A1i(true);
                return C0Es.A00;
            case 23:
                C26203CYk c26203CYk = (C26203CYk) this.A00;
                C463021w c463021w = new C463021w();
                try {
                    try {
                        URLConnection uRLConnectionOpenConnection = URI.create("https://www.googleapis.com/oauth2/v1/userinfo").toURL().openConnection();
                        C24750yX.A0K(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setDoOutput(false);
                        httpURLConnection.setConnectTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                        httpURLConnection.setReadTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                        C24750yX.A0D(EBE.A00);
                        C24750yX.A0G(c26203CYk, 0);
                        C53072Yi c53072Yi = c26203CYk.A00;
                        C53072Yi c53072Yi2 = C53072Yi.A01;
                        String str2 = c53072Yi.A00;
                        if (str2 == null) {
                            AnonymousClass066.A00(str2);
                            throw C0RU.createAndThrow();
                        }
                        httpURLConnection.setRequestProperty("Authorization", AbstractC10760Rg.A0Z("Bearer ", str2));
                        httpURLConnection.getResponseCode();
                        ?? responseCode = httpURLConnection.getResponseCode();
                        try {
                            if (!(responseCode == 200)) {
                                int responseCode2 = httpURLConnection.getResponseCode();
                                InputStream errorStream = httpURLConnection.getErrorStream();
                                C24750yX.A0C(errorStream);
                                Reader inputStreamReader = new InputStreamReader(errorStream, AnonymousClass062.A05);
                                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                                String strA00 = AnonymousClass063.A00(bufferedReader);
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                c463021w.Cka(new IOException(AbstractC10760Rg.A0Q(strA00, ':', responseCode2)));
                                throw C0RU.createAndThrow();
                            }
                            Reader inputStreamReader2 = new InputStreamReader(C0F9.A00(httpURLConnection, 989319770), AnonymousClass062.A05);
                            BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                            String strA002 = AnonymousClass063.A00(bufferedReader2);
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            JSONObject jSONObject = new JSONObject(strA002);
                            String string = jSONObject.getString("email");
                            String string2 = jSONObject.getString("id");
                            httpURLConnection.disconnect();
                            CTK ctk = new CTK();
                            ctk.A00 = c26203CYk;
                            ctk.A01 = string;
                            ctk.A02 = string2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c463021w.A00();
                            return new C22X(ctk);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                C0GM.A00(responseCode, th);
                                throw th2;
                            }
                        }
                    } catch (IOException | JSONException e) {
                        c463021w.Cka(e);
                        throw C0RU.createAndThrow();
                    }
                } catch (AbstractC79343mQ e2) {
                    return AbstractC63672uT.A00(c463021w, e2);
                } catch (Throwable th3) {
                    c463021w.A00();
                    Ma7.A00(th3);
                    throw th3;
                }
            case 24:
                GoogleDriveViewData googleDriveViewData2 = (GoogleDriveViewData) this.A01;
                C273418w.A0G(googleDriveViewData2.A0E);
                C26203CYk c26203CYk2 = (C26203CYk) this.A00;
                String str3 = googleDriveViewData2.A01;
                boolean zA0Q = C24750yX.A0Q(0, c26203CYk2, str3);
                String strA003 = C27841D9g.A00(c26203CYk2, str3);
                if (strA003.length() <= 0) {
                    throw new COz();
                }
                HttpURLConnection httpURLConnectionA12 = AbstractC22362AkN.A12(AbstractC10760Rg.A0k("https://www.googleapis.com/drive/v3/files/", strA003, "?alt=media"));
                httpURLConnectionA12.setRequestMethod("GET");
                httpURLConnectionA12.setUseCaches(false);
                httpURLConnectionA12.setDoInput(zA0Q);
                AbstractC26371CcN.A00(c26203CYk2, httpURLConnectionA12, false);
                String strA02 = C27841D9g.A02(httpURLConnectionA12, httpURLConnectionA12.getResponseCode());
                httpURLConnectionA12.disconnect();
                return strA02;
            case 25:
                GoogleDriveViewData googleDriveViewData3 = (GoogleDriveViewData) this.A01;
                ((C27841D9g) C273418w.A0D(googleDriveViewData3.A0E)).A03((C26203CYk) this.A00, googleDriveViewData3.A01);
                return C0Es.A00;
            case 30:
                ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(this.A00);
                if (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null || (objInvoke = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) {
                    return ((Fragment) this.A01).getDefaultViewModelProviderFactory();
                }
                return objInvoke;
            case 32:
                EbSetupRecoveryCodeFragment.A09((EbSetupRecoveryCodeFragment) this.A01, "GENERATE_NEW_RECOVERY_CODE_ERROR_DIALOG_RETRY", "SETUP_ADVANCED_SETUP_40DIGIT_CODE_ERROR_DIALOG_RETRY");
                if (!r2.A04) {
                    AbstractC22352AkD.A1R(this.A00);
                }
                return C0Es.A00;
            case 34:
            case 36:
                Function0 function02 = (Function0) this.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    return AbstractC22359AkK.A0H(this.A01);
                }
                return objInvoke;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                BaseFragment baseFragment = (BaseFragment) this.A01;
                Application applicationA072 = AbstractC22355AkG.A07(baseFragment);
                C24750yX.A0C(applicationA072);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                boolean zA1n = baseFragment.A1n();
                C24750yX.A0G(fbUserSession3, 2);
                C27956DGe c27956DGe = new C27956DGe();
                c27956DGe.A00 = applicationA072;
                c27956DGe.A01 = fbUserSession3;
                c27956DGe.A02 = zA1n;
                c23160AyC = c27956DGe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23160AyC;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                interfaceC89104Dm2 = (InterfaceC89104Dm) this.A00;
                if (!interfaceC89104Dm2.BV1()) {
                    return null;
                }
                C27583Cy1 c27583Cy1 = (C27583Cy1) this.A01;
                if (c27583Cy1 != null) {
                    c27583Cy1.A00("BLOKS_ASSERTION_FLOW_NO_AVAILABLE_CREDENTIALS");
                }
                z = false;
                objA002 = Boolean.valueOf(z);
                interfaceC89104Dm2.resumeWith(objA002);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                interfaceC89104Dm2 = (InterfaceC89104Dm) this.A00;
                if (!interfaceC89104Dm2.BV1()) {
                    return null;
                }
                C27583Cy1 c27583Cy12 = (C27583Cy1) this.A01;
                if (c27583Cy12 != null) {
                    c27583Cy12.A00("BLOKS_ASSERTION_FLOW_SUCCESS");
                }
                z = true;
                objA002 = Boolean.valueOf(z);
                interfaceC89104Dm2.resumeWith(objA002);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                interfaceC89104Dm2 = (InterfaceC89104Dm) this.A00;
                if (!interfaceC89104Dm2.BV1()) {
                    return null;
                }
                C27583Cy1 c27583Cy13 = (C27583Cy1) this.A01;
                if (c27583Cy13 != null) {
                    c27583Cy13.A00("BLOKS_ASSERTION_FLOW_CANCEL");
                }
                objA002 = C0AX.A00(new CP0());
                interfaceC89104Dm2.resumeWith(objA002);
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm.BV1()) {
                    C27583Cy1 c27583Cy14 = (C27583Cy1) this.A01;
                    if (c27583Cy14 != null) {
                        c27583Cy14.A00("BLOKS_ASSERTION_FLOW_CANCEL");
                        c27583Cy14.A00("BLOKS_ASSERTION_FLOW_CANCEL_CONTEXT_HACK");
                    }
                    objA00 = C18N.A0g();
                    interfaceC89104Dm.resumeWith(objA00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                interfaceC89104Dm = (InterfaceC89104Dm) this.A00;
                if (interfaceC89104Dm.BV1()) {
                    C27583Cy1 c27583Cy15 = (C27583Cy1) this.A01;
                    if (c27583Cy15 != null) {
                        c27583Cy15.A00("BLOKS_CREATION_FLOW_CANCEL");
                        c27583Cy15.A00("BLOKS_CREATION_FLOW_CANCEL_CONTEXT_HACK");
                    }
                    objA00 = C0AX.A00(new CP1());
                    interfaceC89104Dm.resumeWith(objA00);
                }
                return C0Es.A00;
            case 44:
                CSV csv = ((EncryptedBackupsResetYourRecoveryCodeFragment) this.A01).A00;
                if (csv == null) {
                    str = "resetYourRecoveryCodeViewData";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0G(this.A00, 0);
                AbstractC22356AkH.A0T(csv.A01).A08("RESTORE_BACKUP_LEARN_MORE_HYPERLINK_CLICK");
                return C0Es.A00;
            case 46:
                Application applicationA073 = AbstractC22355AkG.A07((Fragment) this.A01);
                C24750yX.A0C(applicationA073);
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                C24750yX.A0G(fbUserSession4, 2);
                C23160AyC c23160AyC2 = new C23160AyC(applicationA073);
                c23160AyC2.A00 = applicationA073;
                c23160AyC2.A01 = fbUserSession4;
                c23160AyC = c23160AyC2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23160AyC;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C25714C6l c25714C6l = (C25714C6l) this.A01;
                D9I d9i = c25714C6l.A04;
                str = "messageExpirationLogger";
                if (d9i != null) {
                    d9i.A07("SETTINGS_TOGGLE_DISABLED");
                    D9I d9i2 = c25714C6l.A04;
                    if (d9i2 != null) {
                        d9i2.A03();
                        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = c25714C6l.A03;
                        if (encryptedBackupsSettingFragmentViewData != null) {
                            c25714C6l.requireContext();
                            encryptedBackupsSettingFragmentViewData.A04((FbUserSession) this.A00);
                            return C0Es.A00;
                        }
                        str = "viewData";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}
