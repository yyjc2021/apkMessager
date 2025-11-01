package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.camera.sizesetter.Size;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.IdCaptureStep;
import com.facebook.smartcapture.logging.SmartCaptureLogger;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Collections;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QRL {
    public int A00;
    public long A01;
    public Context A02;
    public FbVoltronAndNmlModulesDownloader A04;
    public IdCaptureExperimentConfigProvider A05;
    public SmartCaptureLoggerProvider A06;
    public DefaultResourcesProvider A07;
    public StringOverrideFactory A08;
    public DefaultIdCaptureUi A09;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public PeF A03 = PeF.A03;
    public Integer A0A = C0RG.A00;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A00() throws JSONException {
        SmartCaptureLogger smartCaptureLogger;
        String strA0b;
        FixedSizes fixedSizes;
        String str = this.A0E;
        Context context = this.A02;
        if (context == null || this.A09 == null || str == null) {
            throw AnonymousClass001.A0L("All required fields must not be null");
        }
        Pf7 pf7 = Pf7.A03;
        IdCaptureExperimentConfigProvider idCaptureExperimentConfigProvider = this.A05;
        FixedSizes fixedSizes2 = null;
        InterfaceC55939Rsq interfaceC55939RsqAWg = idCaptureExperimentConfigProvider != null ? idCaptureExperimentConfigProvider.AWg() : null;
        DocumentType documentType = DocumentType.ID1;
        String strAp0 = interfaceC55939RsqAWg != null ? interfaceC55939RsqAWg.Ap0() : null;
        if (strAp0 != null) {
            try {
                if (strAp0.length() != 0) {
                    String str2 = Build.MANUFACTURER;
                    String str3 = Build.MODEL;
                    C24750yX.A0F(str3);
                    C24750yX.A0F(str2);
                    if (AbstractC18140lj.A0d(str3, str2, false)) {
                        strA0b = AbstractC93754aD.A0t(str3);
                    } else {
                        Locale locale = Locale.ROOT;
                        strA0b = AbstractC10760Rg.A0b(AbstractC44810L6p.A0u(locale, str2), AbstractC44810L6p.A0u(locale, str3), ' ');
                    }
                    C24750yX.A0G(strA0b, 1);
                    JSONObject jSONObjectA18 = C18N.A18(strAp0);
                    if (jSONObjectA18.has(strA0b)) {
                        JSONObject jSONObject = jSONObjectA18.getJSONObject(strA0b);
                        JSONObject jSONObject2 = jSONObject.getJSONObject("photo_size");
                        int i = jSONObject2.getInt(Property.ICON_TEXT_FIT_WIDTH);
                        int i2 = jSONObject2.getInt(Property.ICON_TEXT_FIT_HEIGHT);
                        Size size = new Size();
                        size.A01 = i;
                        size.A00 = i2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        JSONObject jSONObject3 = jSONObject.getJSONObject(AbstractC93724aA.A00(442));
                        int i3 = jSONObject3.getInt(Property.ICON_TEXT_FIT_WIDTH);
                        int i4 = jSONObject3.getInt(Property.ICON_TEXT_FIT_HEIGHT);
                        Size size2 = new Size();
                        size2.A01 = i3;
                        size2.A00 = i4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        fixedSizes = new FixedSizes(size, size2, jSONObject.optBoolean("auto_capture", false));
                    } else {
                        fixedSizes = null;
                    }
                    fixedSizes2 = fixedSizes;
                }
            } catch (Exception e) {
                SmartCaptureLoggerProvider smartCaptureLoggerProvider = this.A06;
                if (smartCaptureLoggerProvider != null && (smartCaptureLogger = smartCaptureLoggerProvider.get(context)) != null) {
                    smartCaptureLogger.logError("Fixed size config parse error", e);
                }
            }
        }
        Bundle bundleA0G = C18N.A0G();
        QXZ qxz = new QXZ();
        qxz.A05 = pf7;
        QXZ.A00(qxz, "featureLevel");
        PeF peF = this.A03;
        qxz.A04 = peF;
        C2N6.A07(peF, "captureMode");
        QXZ.A00(qxz, "captureMode");
        qxz.A0B = this.A09;
        qxz.A00 = this.A00;
        qxz.A08 = this.A06;
        qxz.A09 = this.A07;
        qxz.A06 = this.A04;
        qxz.A07 = this.A05;
        qxz.A0G = str;
        qxz.A0F = this.A0D;
        qxz.A01 = this.A01;
        qxz.A02 = bundleA0G;
        qxz.A0E = this.A0C;
        qxz.A0D = this.A0B;
        qxz.A0L = this.A0H;
        qxz.A0K = this.A0G;
        Integer num = this.A0A;
        qxz.A0C = num;
        C2N6.A07(num, "designSystem");
        QXZ.A00(qxz, "designSystem");
        qxz.A0I = this.A0F;
        qxz.A03 = fixedSizes2;
        A01(qxz);
        StringOverrideFactory stringOverrideFactory = this.A08;
        if (stringOverrideFactory != null) {
            qxz.A0A = stringOverrideFactory;
            QXZ.A00(qxz, "stringOverrideFactory");
        }
        IdCaptureConfig idCaptureConfig = new IdCaptureConfig();
        idCaptureConfig.A0E = qxz.A0D;
        idCaptureConfig.A05 = qxz.A04;
        idCaptureConfig.A0C = qxz.A0B;
        idCaptureConfig.A0D = qxz.A0C;
        idCaptureConfig.A08 = qxz.A07;
        idCaptureConfig.A06 = qxz.A05;
        idCaptureConfig.A04 = qxz.A03;
        idCaptureConfig.A0F = qxz.A0E;
        idCaptureConfig.A0L = qxz.A0I;
        idCaptureConfig.A0M = qxz.A0J;
        idCaptureConfig.A0N = false;
        idCaptureConfig.A0O = false;
        idCaptureConfig.A0P = false;
        idCaptureConfig.A0Q = qxz.A0K;
        idCaptureConfig.A0R = qxz.A0L;
        idCaptureConfig.A09 = qxz.A08;
        idCaptureConfig.A0G = qxz.A0F;
        idCaptureConfig.A01 = 0L;
        idCaptureConfig.A07 = qxz.A06;
        String str4 = qxz.A0G;
        C2N6.A07(str4, "product");
        idCaptureConfig.A0H = str4;
        idCaptureConfig.A0I = null;
        idCaptureConfig.A0A = qxz.A09;
        idCaptureConfig.A0J = null;
        idCaptureConfig.A0B = qxz.A0A;
        idCaptureConfig.A02 = qxz.A01;
        idCaptureConfig.A03 = qxz.A02;
        idCaptureConfig.A00 = qxz.A00;
        idCaptureConfig.A0K = Collections.unmodifiableSet(qxz.A0H);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!idCaptureConfig.A0M && !idCaptureConfig.A0P) {
            if (this.A0C == null) {
                throw AnonymousClass001.A0L("Front file path must not be null");
            }
            if (this.A03.ordinal() == 1 && this.A0B == null) {
                throw AnonymousClass001.A0L("File paths missing for the requested CaptureMode");
            }
        }
        return IdCaptureActivity.A07.A00(context, documentType, idCaptureConfig, IdCaptureStep.INITIAL);
    }

    public void A01(QXZ qxz) {
    }

    public void A02(Integer num) {
        C24750yX.A0G(num, 0);
        this.A0A = num;
    }
}
