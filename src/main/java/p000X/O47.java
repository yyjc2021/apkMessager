package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.pytorch.IValue;
import org.pytorch.Tensor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O47 implements Function {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ NDm A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;

    public O47(FbUserSession fbUserSession, NDm nDm, String str, boolean z) {
        this.A01 = nDm;
        this.A00 = fbUserSession;
        this.A02 = str;
        this.A03 = z;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        int iA0A;
        C48121Mu6 c48121Mu6;
        String str = (String) obj;
        if (str == null) {
            C18960nH.A0F("PhishingDetectionBytedocTextPredictor", "Model is not available");
        } else {
            try {
                NDm nDm = this.A01;
                AtomicReference atomicReference = nDm.A05;
                atomicReference.set(AbstractC47462MiW.A00(str));
                try {
                    C0M4 c0m4 = nDm.A04;
                    C18N.A0V(c0m4).markerPoint(48889857, "phishing_bytedoc_inference_start");
                    String str2 = this.A02;
                    boolean z = this.A03;
                    synchronized (nDm) {
                        C46777MPj c46777MPj = (C46777MPj) atomicReference.get();
                        if (c46777MPj == null) {
                            throw AnonymousClass001.A0P("Module not initialized");
                        }
                        ArrayList arrayListA15 = ECG.A15(str2);
                        IValue[] iValueArr = new IValue[arrayListA15.size()];
                        for (int i = 0; i < arrayListA15.size(); i++) {
                            iValueArr[i] = IValue.from(AbstractC44810L6p.A0t(arrayListA15, i));
                        }
                        Tensor[] tensorList = c46777MPj.A00.forward(IValue.listFrom(iValueArr)).toTensorList();
                        if (tensorList.length < 2) {
                            throw AnonymousClass001.A0P("Inference output tensor list should be at least length of two.");
                        }
                        IValue[] list = c46777MPj.A00.runMethod("labels", new IValue[0]).toList();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (IValue iValue : list) {
                            arrayListA0t.add(iValue.toStr());
                        }
                        C48661NFd c48661NFd = (C48661NFd) nDm.A01.get();
                        C48635NDn c48635NDn = (C48635NDn) nDm.A00.get();
                        if (c48635NDn.A01) {
                            iA0A = c48635NDn.A00;
                        } else {
                            iA0A = (int) C18N.A0A(C1DO.A09, c48635NDn.A06, 36591789926187151L);
                            c48635NDn.A00 = iA0A;
                            c48635NDn.A01 = true;
                        }
                        String strA02 = c48661NFd.A02("deceptive_links_phishing_bytedoc", Integer.toString(iA0A));
                        try {
                            JSONObject jSONObject = nDm.A06;
                            AbstractC44811L6q.A1Q("label_values", arrayListA0t, jSONObject);
                            jSONObject.put(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, strA02);
                            jSONObject.put("title_body_text_type", z ? "true" : "false");
                            C48121Mu6 c48121Mu62 = C48121Mu6.A04;
                            float[] dataAsFloatArray = tensorList[0].getDataAsFloatArray();
                            float[] dataAsFloatArray2 = tensorList[1].getDataAsFloatArray();
                            AbstractC22360AkL.A1O(jSONObject, strA02);
                            c48121Mu6 = new C48121Mu6();
                            c48121Mu6.A03 = dataAsFloatArray;
                            c48121Mu6.A02 = dataAsFloatArray2;
                            c48121Mu6.A01 = jSONObject;
                            c48121Mu6.A00 = strA02;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } catch (JSONException unused) {
                            throw AnonymousClass001.A0P("Could not create JSON object for metadata");
                        }
                    }
                    C18N.A0V(c0m4).markerPoint(48889857, "phishing_bytedoc_inference_end");
                    return c48121Mu6;
                } catch (Throwable th) {
                    C18960nH.A0I("PhishingDetectionBytedocTextPredictor", "Model inference failed. ", th);
                    NDm.A00(nDm, th);
                }
            } catch (Throwable th2) {
                C18960nH.A0I("PhishingDetectionBytedocTextPredictor", AbstractC36434HSp.A00(79), th2);
                NDm.A00(this.A01, th2);
            }
        }
        return C48121Mu6.A04;
    }
}
