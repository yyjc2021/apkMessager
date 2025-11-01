package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.webkit.JavascriptInterface;
import com.facebook.common.dextricks.DexStore;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverClientControlledMessageEnum;
import com.facebook.quicksilver.webviewcommon.api.QuicksilverServerControlledMessageEnum;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NzB implements OZB {
    public Messenger A00;
    public InterfaceC50552OYe A01;
    public final NR6 A02;
    public final M16 A03;
    public final LI9 A04;
    public final Messenger A05;

    public NzB(M16 m16) {
        C24750yX.A0G(m16, 1);
        this.A03 = m16;
        this.A02 = new NR6(this);
        LI9 li9 = new LI9(Looper.getMainLooper());
        li9.A00 = this;
        this.A04 = li9;
        m16.addJavascriptInterface(this, "QuicksilverAndroid");
        m16.A02 = new NzR(this);
        this.A05 = new Messenger(li9);
    }

    public static Bundle A00(JSONObject jSONObject) {
        String strA03 = A03(jSONObject);
        Bundle bundle = new Bundle();
        bundle.putString("promiseID", strA03);
        return bundle;
    }

    public static Bundle A01(JSONObject jSONObject) {
        Bundle bundle = new Bundle();
        bundle.putString("promiseID", A03(jSONObject));
        return bundle;
    }

    public static final String A02(Context context, String str) throws Throwable {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        canonicalPath = null;
        String canonicalPath = null;
        if (str == null) {
            return null;
        }
        try {
            File fileCreateTempFile = File.createTempFile("strToFile", ".txt", context.getCacheDir());
            fileWriter = new FileWriter(fileCreateTempFile);
            try {
                fileWriter.write(str);
                canonicalPath = fileCreateTempFile.getCanonicalPath();
            } catch (IOException unused) {
                if (fileWriter != null) {
                    fileWriter.close();
                }
                return canonicalPath;
            } catch (Throwable th) {
                th = th;
                fileWriter2 = fileWriter;
                if (fileWriter2 != null) {
                    try {
                        fileWriter2.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException unused3) {
            fileWriter = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileWriter.close();
        } catch (IOException unused4) {
        }
        return canonicalPath;
    }

    public static final String A03(JSONObject jSONObject) {
        return AbstractC44810L6p.A0r("promiseID", jSONObject.getJSONObject("content"));
    }

    public static void A04(NzB nzB, Object obj, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(obj);
        nzB.A06("javascript_interface_error", sb.toString());
    }

    private final void A05(String str) {
        A0C(str, "Missing or malformed object data", "INVALID_PARAM");
    }

    private final void A06(String str, String str2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("logTag", str);
        bundleA0G.putString("message", str2);
        A09(bundleA0G, WebViewToServiceMessageEnum.A0X);
    }

    public static final boolean A07(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        C24750yX.A0C(parcelObtain);
        parcelObtain.writeValue(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall.length <= 100000;
    }

    public static boolean A08(Integer num, Object obj) {
        return C24750yX.areEqual(obj, QuicksilverServerControlledMessageEnum.A00(num));
    }

    public final void A09(Bundle bundle, WebViewToServiceMessageEnum webViewToServiceMessageEnum) {
        if (this.A00 != null) {
            Message messageObtain = Message.obtain();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("type", webViewToServiceMessageEnum);
            if (bundle != null) {
                bundleA0G.putParcelable("content", bundle);
            }
            messageObtain.obj = bundleA0G;
            messageObtain.replyTo = this.A05;
            try {
                Messenger messenger = this.A00;
                if (messenger != null) {
                    messenger.send(messageObtain);
                }
            } catch (RemoteException e) {
                C18960nH.A0H("QuicksilverWebViewActivity", "Exception in send message to service", e);
            }
        }
    }

    public final void A0A(MJD mjd, Object obj) {
        try {
            this.A03.A09(mjd, obj);
        } catch (MM1 e) {
            A06("send_message_error", e.toString());
        }
    }

    public final void A0B(String str, Object obj) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            M16 m16 = this.A03;
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("promiseID", str);
                if (obj != null) {
                    jSONObjectA15.put("data", obj);
                } else {
                    jSONObjectA15.put("data", JSONObject.NULL);
                }
                m16.A09(MJD.A0L, jSONObjectA15);
            } catch (JSONException unused) {
                m16.A0A(str, "Internal error while trying to resolve the promise.", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
                MM1 mm1 = new MM1();
                mm1.logMessage = "Unexpected exception while constructing JSONObject to be dispatched toJavascript: resolvePromise";
                throw mm1;
            }
        } catch (MM1 e) {
            A06("send_message_error", e.toString());
        }
    }

    public final void A0C(String str, String str2, String str3) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        try {
            this.A03.A0A(str, str2, str3);
        } catch (MM1 e) {
            A06("send_message_error", e.toString());
        }
    }

    @Override // p000X.OZB
    public void BqX(JSONObject jSONObject) {
        try {
            A09(A01(jSONObject), WebViewToServiceMessageEnum.A03);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onAuthorizeAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Brh(JSONObject jSONObject) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("data", jSONObject.getInt("content"));
            A09(bundleA0G, WebViewToServiceMessageEnum.A0b);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onBeginLoad: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Bsz(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A04);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onCanCreateShortcutAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Bty(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            AbstractC44813L6s.A0q(bundleA08, "contextTokenID", jSONObjectA0y);
            A09(bundleA08, WebViewToServiceMessageEnum.A05);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onContextSwitch: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Bxi(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            String string = jSONObjectA0y.getString("type");
            String string2 = jSONObjectA0y.getString("print");
            if ("error".equals(string)) {
                C18960nH.A0N("QuicksilverAndroid", "Received javascript errors: %s", string2);
            }
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onConsole: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Bxm(JSONObject jSONObject) throws JSONException {
        try {
            String strA03 = A03(jSONObject);
            String string = AbstractC44814L6t.A0y(jSONObject).getString("token");
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            bundleA08.putString("token", string);
            A09(bundleA08, WebViewToServiceMessageEnum.A07);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onConsumePurchaseAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void By7(JSONObject jSONObject) {
        try {
            Bundle bundleA00 = A00(jSONObject);
            AbstractC44814L6t.A13(bundleA00, jSONObject, "message");
            A09(bundleA00, WebViewToServiceMessageEnum.A08);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onContextChoose: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void By9(JSONObject jSONObject) {
        try {
            Bundle bundleA00 = A00(jSONObject);
            AbstractC44814L6t.A13(bundleA00, jSONObject, "message");
            A09(bundleA00, WebViewToServiceMessageEnum.A09);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onContextCreate: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void ByD(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            AbstractC44813L6s.A0q(bundleA08, "id", jSONObjectA0y);
            A09(bundleA08, WebViewToServiceMessageEnum.A0B);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onContextSwitch: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Byk(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0C);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onCreateShortcutAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C2v(JSONObject jSONObject) throws Throwable {
        try {
            Bundle bundleA0G = C18N.A0G();
            JSONObject jSONObjectA13 = AbstractC44810L6p.A13("content", jSONObject);
            AbstractC44814L6t.A13(bundleA0G, jSONObjectA13, "content");
            if (A07(bundleA0G)) {
                A09(bundleA0G, WebViewToServiceMessageEnum.A0c);
                return;
            }
            bundleA0G.remove("content");
            String strOptString = jSONObjectA13.optString("image");
            jSONObjectA13.remove("image");
            jSONObjectA13.put("image", "");
            AbstractC44814L6t.A13(bundleA0G, jSONObjectA13, "content");
            String strA02 = A02(AbstractC93734aB.A0B(this.A03), strOptString);
            if (strA02 != null) {
                bundleA0G.putString("file_path", strA02);
                A09(bundleA0G, WebViewToServiceMessageEnum.A0c);
            }
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onEndGame: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C58(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0F);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onFetchCatalogAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C5A(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0A);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onFetchCatalogAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C5I(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0G);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onFetchPurchasesAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C6P(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0H);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onFlushPlayerDataAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C7O() {
        A09(null, WebViewToServiceMessageEnum.A0d);
        InterfaceC50552OYe interfaceC50552OYe = this.A01;
        if (interfaceC50552OYe != null) {
            interfaceC50552OYe.C7N();
        }
    }

    @Override // p000X.OZB
    public void C7f(JSONObject jSONObject) throws Throwable {
        try {
            String strA03 = A03(jSONObject);
            try {
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                AbstractC44813L6s.A0q(bundleA08, "request", jSONObjectA0y);
                AbstractC44813L6s.A0q(bundleA08, "sdkVersion", jSONObjectA0y);
                String string = jSONObjectA0y.getString("data");
                bundleA08.putString("data", string);
                if (A07(bundleA08)) {
                    A09(bundleA08, WebViewToServiceMessageEnum.A0v);
                    return;
                }
                bundleA08.remove("data");
                bundleA08.putString("data", "");
                String strA02 = A02(AbstractC93734aB.A0B(this.A03), string);
                if (strA02 != null) {
                    bundleA08.putString("file_path", strA02);
                    A09(bundleA08, WebViewToServiceMessageEnum.A0v);
                }
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onGenericActionAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C7h(JSONObject jSONObject) throws Throwable {
        try {
            String strA03 = A03(jSONObject);
            try {
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                AbstractC44813L6s.A0q(bundleA08, "request", jSONObjectA0y);
                AbstractC44813L6s.A0q(bundleA08, "sdkVersion", jSONObjectA0y);
                String string = jSONObjectA0y.getString("data");
                bundleA08.putString("data", string);
                if (A07(bundleA08)) {
                    A09(bundleA08, WebViewToServiceMessageEnum.A0w);
                    return;
                }
                bundleA08.remove("data");
                bundleA08.putString("data", "");
                String strA02 = A02(AbstractC93734aB.A0B(this.A03), string);
                if (strA02 != null) {
                    bundleA08.putString("file_path", strA02);
                    A09(bundleA08, WebViewToServiceMessageEnum.A0w);
                }
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onGenericDialogAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C7p(JSONObject jSONObject) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("data", AbstractC44810L6p.A0r("content", jSONObject));
            A09(bundleA0G, WebViewToServiceMessageEnum.A0K);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onGetClipboardTextAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C7r(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0L);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onGetConnectedPlayersAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C7u(JSONObject jSONObject) {
        try {
            Bundle bundleA01 = A01(jSONObject);
            bundleA01.putString("placementID", AbstractC44810L6p.A0r("placementID", AbstractC44814L6t.A0y(jSONObject)));
            A09(bundleA01, WebViewToServiceMessageEnum.A0M);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onGetInterstitialAdAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C7y(JSONObject jSONObject) throws JSONException {
        try {
            String strA03 = A03(jSONObject);
            try {
                JSONArray jSONArray = jSONObject.getJSONObject("content").getJSONArray(PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE);
                C24750yX.A0C(jSONArray);
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                AbstractC44814L6t.A13(bundleA08, jSONArray, PublicKeyStoreImplKt.DEVICE_TO_DEVICE_KEYS_VALUE);
                A09(bundleA08, WebViewToServiceMessageEnum.A0N);
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onGetPlayerDataAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C80(JSONObject jSONObject) {
        try {
            Bundle bundleA01 = A01(jSONObject);
            bundleA01.putString("placementID", AbstractC44810L6p.A0r("placementID", AbstractC44814L6t.A0y(jSONObject)));
            A09(bundleA01, WebViewToServiceMessageEnum.A0O);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onGetRewardedInterstitialAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C82(JSONObject jSONObject) {
        try {
            Bundle bundleA01 = A01(jSONObject);
            bundleA01.putString("placementID", AbstractC44810L6p.A0r("placementID", AbstractC44814L6t.A0y(jSONObject)));
            A09(bundleA01, WebViewToServiceMessageEnum.A0P);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onRewardedVideoAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C84(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            try {
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                AbstractC44813L6s.A0q(bundleA08, "requestPayload", AbstractC44814L6t.A0y(jSONObject));
                A09(bundleA08, WebViewToServiceMessageEnum.A0Q);
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onGetSignedPlayerInfoAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C8O(JSONObject jSONObject) {
        try {
            A09(A01(jSONObject), WebViewToServiceMessageEnum.A0R);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onLoadAdAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void C9M(JSONObject jSONObject) {
        try {
            Bundle bundleA01 = A01(jSONObject);
            AbstractC44813L6s.A0q(bundleA01, "sdkVersion", AbstractC44814L6t.A0y(jSONObject));
            A09(bundleA01, WebViewToServiceMessageEnum.A0S);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onInitializeAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CBx(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            String strA0r = AbstractC44810L6p.A0r("adInstanceID", AbstractC44814L6t.A0y(jSONObject));
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            bundleA08.putString("adInstanceID", strA0r);
            A09(bundleA08, WebViewToServiceMessageEnum.A0U);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onLoadAdAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CBz(JSONObject jSONObject) throws JSONException {
        try {
            Bundle bundleA01 = A01(jSONObject);
            bundleA01.putString("placementID", AbstractC44810L6p.A0r("placementID", AbstractC44810L6p.A13("content", jSONObject)));
            String string = C0RG.A01.intValue() != 0 ? "BOTTOM" : "TOP";
            try {
                string = AbstractC44810L6p.A13("content", jSONObject).getString("bannerPosition");
            } catch (JSONException e) {
                AbstractC19000nL.A05("QuicksilverServiceBackedJSDelegate", e, "Banner position not found, defaulting to bottom");
            }
            bundleA01.putString("bannerPosition", string);
            A09(bundleA01, WebViewToServiceMessageEnum.A0V);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onShowAdAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CDo(JSONObject jSONObject) {
        try {
            Bundle bundleA00 = A00(jSONObject);
            AbstractC44814L6t.A13(bundleA00, jSONObject, "message");
            A09(bundleA00, WebViewToServiceMessageEnum.A0Z);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onContextChoose: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CGk(JSONObject jSONObject) throws JSONException {
        try {
            String strA03 = A03(jSONObject);
            String string = jSONObject.getJSONObject("content").getString("payload");
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            if (string != null) {
                bundleA08.putString("payload", string);
            }
            AbstractC44813L6s.A0q(bundleA08, "effectID", jSONObject.getJSONObject("content"));
            A09(bundleA08, WebViewToServiceMessageEnum.A0a);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onNavigateToCameraWithEffectAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CJd(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0j);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onPerformHapticFeedbackAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CMx(JSONObject jSONObject) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("data", jSONObject.getInt("content"));
            A09(bundleA0G, WebViewToServiceMessageEnum.A0e);
            InterfaceC50552OYe interfaceC50552OYe = this.A01;
            if (interfaceC50552OYe != null) {
                interfaceC50552OYe.CMw(jSONObject.getInt("content"));
            }
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onProgressLoad: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CNO(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObjectA13 = AbstractC44810L6p.A13(DexStore.CONFIG_FILENAME, jSONObject.getJSONObject("content"));
            String strA03 = A03(jSONObject);
            String string = jSONObjectA13.getString("productID");
            String string2 = null;
            if (!jSONObjectA13.isNull("developerPayload")) {
                try {
                    string2 = jSONObjectA13.getString("developerPayload");
                } catch (JSONException e) {
                    AbstractC19000nL.A05("QuicksilverServiceBackedJSDelegate", e, "Failed to get string from JSON object");
                }
            }
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            bundleA08.putString("productID", string);
            if (string2 != null) {
                bundleA08.putString("developerPayload", string2);
            }
            A09(bundleA08, WebViewToServiceMessageEnum.A0k);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onPurchaseAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CNj() {
        A09(null, WebViewToServiceMessageEnum.A0l);
    }

    @Override // p000X.OZB
    public void COh() {
        A09(null, WebViewToServiceMessageEnum.A0m);
    }

    @Override // p000X.OZB
    public void CRc(JSONObject jSONObject) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putInt("data", jSONObject.getInt("content"));
            A09(bundleA0G, WebViewToServiceMessageEnum.A0f);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onScore: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CTU(JSONObject jSONObject) throws Throwable {
        String str;
        try {
            String strA03 = A03(jSONObject);
            try {
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                AbstractC44813L6s.A0q(bundleA08, "request", jSONObjectA0y);
                AbstractC44813L6s.A0q(bundleA08, "sdkVersion", jSONObjectA0y);
                String string = jSONObjectA0y.getString("data");
                bundleA08.putString("data", string);
                if (jSONObjectA0y.optBoolean("isSecureShieldRequest", false) && (str = this.A03.A03) != null) {
                    String host = new URL(str).getHost();
                    C03L c03lA0y = AbstractC22352AkD.A0y("shield-apps-.*\\.fbsbx\\.com");
                    C24750yX.A0F(host);
                    if (c03lA0y.A08(host)) {
                        bundleA08.putBoolean("isSecureShieldRequest", true);
                    }
                }
                if (A07(bundleA08)) {
                    A09(bundleA08, WebViewToServiceMessageEnum.A0o);
                    return;
                }
                bundleA08.remove("data");
                bundleA08.putString("data", "");
                String strA02 = A02(AbstractC93734aB.A0B(this.A03), string);
                if (strA02 != null) {
                    bundleA08.putString("file_path", strA02);
                    A09(bundleA08, WebViewToServiceMessageEnum.A0o);
                }
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onSendPassThroughAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CTp(JSONObject jSONObject) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("data", AbstractC44810L6p.A0r("content", jSONObject));
            A09(bundleA0G, WebViewToServiceMessageEnum.A0p);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onSetClipboardTextAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CTu(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            try {
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                AbstractC44814L6t.A13(bundleA08, AbstractC44810L6p.A13("data", jSONObject.getJSONObject("content")), "data");
                A09(bundleA08, WebViewToServiceMessageEnum.A0q);
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onSetPlayerDataAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CTy(JSONObject jSONObject) {
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("data", AbstractC44810L6p.A0r("content", jSONObject));
            A09(bundleA0G, WebViewToServiceMessageEnum.A0r);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onSetSessionData: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CU5(JSONObject jSONObject) throws Throwable {
        try {
            String strA03 = A03(jSONObject);
            JSONObject jSONObjectA13 = AbstractC44810L6p.A13("content", jSONObject);
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            AbstractC44814L6t.A13(bundleA08, jSONObjectA13, "content");
            if (A07(bundleA08)) {
                A09(bundleA08, WebViewToServiceMessageEnum.A0s);
                return;
            }
            bundleA08.remove("content");
            String strOptString = jSONObjectA13.optString("image");
            jSONObjectA13.remove("image");
            jSONObjectA13.put("image", "");
            AbstractC44814L6t.A13(bundleA08, jSONObjectA13, "content");
            String strA02 = A02(AbstractC93734aB.A0B(this.A03), strOptString);
            if (strA02 == null) {
                A0C(strA03, "Large image sharing failed to save as temp file", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
            } else {
                bundleA08.putString("file_path", strA02);
                A09(bundleA08, WebViewToServiceMessageEnum.A0s);
            }
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onShareAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CUK(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            String strA0r = AbstractC44810L6p.A0r("adInstanceID", AbstractC44814L6t.A0y(jSONObject));
            Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
            bundleA08.putString("adInstanceID", strA0r);
            A09(bundleA08, WebViewToServiceMessageEnum.A0u);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onShowAdAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CXa(JSONObject jSONObject) {
        try {
            A09(A00(jSONObject), WebViewToServiceMessageEnum.A0g);
        } catch (JSONException unused) {
            A04(this, jSONObject, "Invalid JSON content received by onSubscribeBotAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void CZ2(JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            try {
                Bundle bundleA08 = AbstractC44814L6t.A08(strA03);
                JSONObject jSONObjectA0y = AbstractC44814L6t.A0y(jSONObject);
                AbstractC44813L6s.A0q(bundleA08, "app_id", jSONObjectA0y);
                AbstractC44813L6s.A0q(bundleA08, "payload", jSONObjectA0y);
                A09(bundleA08, WebViewToServiceMessageEnum.A0h);
            } catch (JSONException unused) {
                A05(strA03);
            }
        } catch (JSONException unused2) {
            A04(this, jSONObject, "Invalid JSON content received by onSwitchGameAsync: ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.OZB
    public void Cmh(String str, String str2, JSONObject jSONObject) {
        try {
            String strA03 = A03(jSONObject);
            if (strA03.length() != 0) {
                A0C(strA03, str, str2);
            }
        } catch (JSONException e) {
            AbstractC19000nL.A05("QuicksilverServiceBackedJSDelegate", e, "Failed to reject message due to JSON exception");
        }
    }

    @JavascriptInterface
    public final void postMessage(String str, String str2) throws Throwable {
        C24750yX.A0G(str, 0);
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            String string = jSONObjectA18.getString("type");
            if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0E, string)) {
                C9M(jSONObjectA18);
                return;
            }
            if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0G, string)) {
                Brh(jSONObjectA18);
                return;
            }
            if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0K, string)) {
                CMx(jSONObjectA18);
                return;
            }
            if (!AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0N, string)) {
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0R, string)) {
                    CTy(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0L, string)) {
                    CRc(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0Q, string)) {
                    CTu(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0C, string)) {
                    C7y(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A1G, string)) {
                    CGk(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A03, string)) {
                    C7u(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A04, string)) {
                    C82(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A05, string)) {
                    C80(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A06, string)) {
                    CBx(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A07, string)) {
                    CUK(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A1O, string)) {
                    CBz(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A02, string)) {
                    C8O(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A08, string)) {
                    C58(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A09, string)) {
                    C5I(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0B, string)) {
                    Bxm(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0A, string)) {
                    CNO(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0J, string)) {
                    C7O();
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A08, string)) {
                    C6P(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0B, string)) {
                    C7r(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0O, string)) {
                    CTU(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0Y, string)) {
                    Bsz(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0S, string)) {
                    CU5(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0D, string)) {
                    C84(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0N, string)) {
                    CXa(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0I, string)) {
                    C2v(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0C, string)) {
                    CZ2(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A03, string)) {
                    By7(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A05, string)) {
                    C5A(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0j, string)) {
                    Byk(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0H, string)) {
                    Bxi(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A04, string)) {
                    By9(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0F, string)) {
                    CDo(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A06, string)) {
                    ByD(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A02, string)) {
                    Bty(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0U, string)) {
                    C7h(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0T, string)) {
                    C7f(jSONObjectA18);
                    return;
                }
                if (AbstractC44814L6t.A1W(QuicksilverClientControlledMessageEnum.A0M, string)) {
                    CJd(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A00, string)) {
                    COh();
                    return;
                }
                if (A08(C0RG.A0D, string)) {
                    BqX(jSONObjectA18);
                    return;
                }
                if (A08(C0RG.A0E, string)) {
                    CTp(jSONObjectA18);
                    return;
                } else if (A08(C0RG.A0F, string)) {
                    C7p(jSONObjectA18);
                    return;
                } else if (!A08(C0RG.A0a, string)) {
                    Cmh("Unsupported API", "CLIENT_UNSUPPORTED_OPERATION", jSONObjectA18);
                    return;
                }
            }
            CNj();
        } catch (JSONException unused) {
            A06("javascript_interface_error", AbstractC10760Rg.A0Z("Invalid JSON received via postMessage: ", str));
        }
    }
}
