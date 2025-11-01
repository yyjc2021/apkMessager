package p000X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Point;
import android.os.SystemClock;
import android.os.Vibrator;
import android.util.Base64;
import android.view.ContextThemeWrapper;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.orca.R;
import com.facebook.smartcapture.components.ContourView;
import com.facebook.smartcapture.diagnostic.DiagnosticInfo;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.docauth.CreditCardScannerResult;
import com.facebook.smartcapture.docauth.DocAuthManager;
import com.facebook.smartcapture.docauth.DocAuthManagerDelegate;
import com.facebook.smartcapture.docauth.DocAuthResult;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.flow.FbCardScannerExperimentConfig;
import com.facebook.smartcapture.flow.IdCaptureConfig;
import com.facebook.smartcapture.logging.FederatedAnalyticsCardData;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.logging.IdCaptureStep;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.view.IdCaptureActivity;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Collections;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public final class R8C implements InterfaceC55914RsG, DocAuthManagerDelegate {
    public int A00;
    public int A01;
    public long A02;
    public EnumC52163Pdr A03;
    public CaptureState A04;
    public DocAuthManager A05;
    public DocumentType A06;
    public DocumentType A07;
    public C53725QZo A08;
    public IdCaptureConfig A09;
    public IdCaptureLogger A0A;
    public InMemoryLogger A0B;
    public TDJ A0C;
    public C51374Oru A0D;
    public QFn A0E;
    public C53397QFo A0F;
    public String A0G;
    public WeakReference A0H;
    public WeakReference A0I;
    public Map A0J;
    public AbstractC63382tr A0K;
    public AbstractC63382tr A0L;
    public boolean A0M;
    public boolean A0N;
    public Point[] A0O;

    public static final String A00(IdCaptureLogger idCaptureLogger, String str, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        String strEncodeToString = null;
        if (str != null) {
            try {
                if (str.length() != 0 && publicKey != null) {
                    Cipher cipher = Cipher.getInstance(AbstractC44809L6o.A00(263));
                    cipher.init(1, publicKey);
                    strEncodeToString = Base64.encodeToString(cipher.doFinal(AbstractC44812L6r.A1Z(str)), 0);
                    return strEncodeToString;
                }
            } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                idCaptureLogger.logError("Error in encrypting results", e);
                return strEncodeToString;
            }
        }
        return null;
    }

    private final void A01(DocAuthResult docAuthResult) {
        CreditCardScannerResult creditCardScannerResult = docAuthResult.creditCardScannerResult;
        if (creditCardScannerResult != null) {
            this.A0A.logFederatedAnalyticsCardData(new FederatedAnalyticsCardData(this.A0G, creditCardScannerResult.isFound, creditCardScannerResult.number, creditCardScannerResult.expiryDate, creditCardScannerResult.name, docAuthResult.detectedCorners, false, creditCardScannerResult.processingTime, creditCardScannerResult.ocrResult, creditCardScannerResult.digitOcrResult, creditCardScannerResult.textOcrResult, creditCardScannerResult.mergedOcrResult));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x032c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(DocAuthResult docAuthResult, R8C r8c, boolean z) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        CaptureState captureState;
        DocumentType documentType;
        CaptureState captureState2;
        C39017Iep c39017Iep;
        int i;
        TDJ tdj;
        CreditCardScannerResult creditCardScannerResult;
        boolean z2;
        String str;
        String strA00;
        String str2;
        InterfaceC55868RrM interfaceC55868RrM = (InterfaceC55868RrM) r8c.A0I.get();
        if (interfaceC55868RrM != 0) {
            r8c.A0B.addEntry(r8c.A04.getText()).submit();
            switch (r8c.A04.ordinal()) {
                case 0:
                case 8:
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE && captureState != CaptureState.ID_TYPE_DETECTION && docAuthResult != null) {
                        documentType = docAuthResult.documentType;
                    } else if (captureState == CaptureState.CAPTURING_AUTOMATIC || (documentType = r8c.A06) == null) {
                        documentType = r8c.A07;
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr, 1);
                    P4d p4d = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d);
                    c39017Iep = (C39017Iep) p4d;
                    switch (captureState2.ordinal()) {
                        case 1:
                            i = R.string._name_removed__res_0x7f1401cf;
                            break;
                        case 2:
                        default:
                            interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                            return;
                        case 3:
                        case 4:
                        case 7:
                            if (((P4h) c39017Iep).A05) {
                                i = R.string._name_removed__res_0x7f1401c2;
                                break;
                            } else {
                                if (!((P4h) c39017Iep).A04) {
                                    if (((P4h) c39017Iep).A00 == PeF.A04) {
                                        int iOrdinal = enumC52163Pdr.ordinal();
                                        if (iOrdinal == 0) {
                                            i = R.string._name_removed__res_0x7f1401c3;
                                            break;
                                        } else {
                                            i = R.string._name_removed__res_0x7f1401c1;
                                            if (iOrdinal != 1) {
                                            }
                                        }
                                    } else {
                                        i = R.string._name_removed__res_0x7f1401c4;
                                        break;
                                    }
                                    if (r8c.A04 == CaptureState.HOLDING_STEADY) {
                                        break;
                                    }
                                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                                    return;
                                }
                                i = R.string._name_removed__res_0x7f1401c5;
                                break;
                            }
                        case 5:
                            i = R.string._name_removed__res_0x7f1401c8;
                            break;
                        case 6:
                            i = R.string._name_removed__res_0x7f1401c7;
                            break;
                        case 8:
                            i = R.string._name_removed__res_0x7f1401cc;
                            break;
                        case 9:
                        case 10:
                            i = R.string._name_removed__res_0x7f1401d1;
                            break;
                        case 11:
                        case 12:
                            i = R.string._name_removed__res_0x7f1401d3;
                            break;
                    }
                    if (c39017Iep.isAdded()) {
                        CharSequence text = c39017Iep.getText(i);
                        C24750yX.A0C(text);
                        c39017Iep.A02(text);
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 1:
                    interfaceC55868RrM.D4h(false, z);
                    r8c.A05.isImageProcessingRunning = false;
                    IdCaptureActivity idCaptureActivity = (IdCaptureActivity) interfaceC55868RrM;
                    InterfaceC55967RtP interfaceC55967RtP = idCaptureActivity.A02;
                    C24750yX.A0F(interfaceC55967RtP);
                    interfaceC55967RtP.Cx3(4);
                    interfaceC55868RrM.CyX(true);
                    P4d p4d2 = idCaptureActivity.A04;
                    C24750yX.A0F(p4d2);
                    C39017Iep c39017Iep2 = (C39017Iep) p4d2;
                    ContourView contourView = c39017Iep2.A0A;
                    C24750yX.A0F(contourView);
                    contourView.setVisibility(0);
                    LinearLayout linearLayout = c39017Iep2.A05;
                    C24750yX.A0F(linearLayout);
                    linearLayout.setVisibility(8);
                    if (!((P4h) c39017Iep2).A05 && !((P4h) c39017Iep2).A04) {
                        ImageButton imageButton = c39017Iep2.A03;
                        C24750yX.A0F(imageButton);
                        imageButton.setVisibility(0);
                    }
                    r8c.A08.A02();
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                        if (captureState == CaptureState.CAPTURING_AUTOMATIC) {
                            documentType = r8c.A07;
                            break;
                        }
                        break;
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr2 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr2, 1);
                    P4d p4d3 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d3);
                    c39017Iep = (C39017Iep) p4d3;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 2:
                    IdCaptureActivity idCaptureActivity2 = (IdCaptureActivity) interfaceC55868RrM;
                    InterfaceC55967RtP interfaceC55967RtP2 = idCaptureActivity2.A02;
                    C24750yX.A0F(interfaceC55967RtP2);
                    interfaceC55967RtP2.Cx3(4);
                    interfaceC55868RrM.CyX(false);
                    P4d p4d4 = idCaptureActivity2.A04;
                    C24750yX.A0F(p4d4);
                    C39017Iep c39017Iep3 = (C39017Iep) p4d4;
                    ContourView contourView2 = c39017Iep3.A0A;
                    C24750yX.A0F(contourView2);
                    contourView2.setVisibility(8);
                    ImageButton imageButton2 = c39017Iep3.A03;
                    C24750yX.A0F(imageButton2);
                    imageButton2.setVisibility(8);
                    ProgressBar progressBar = c39017Iep3.A07;
                    C24750yX.A0F(progressBar);
                    progressBar.setVisibility(8);
                    LinearLayout linearLayout2 = c39017Iep3.A05;
                    C24750yX.A0F(linearLayout2);
                    linearLayout2.setVisibility(0);
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr22 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr22, 1);
                    P4d p4d32 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d32);
                    c39017Iep = (C39017Iep) p4d32;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 3:
                    InterfaceC55967RtP interfaceC55967RtP3 = ((IdCaptureActivity) interfaceC55868RrM).A02;
                    C24750yX.A0F(interfaceC55967RtP3);
                    interfaceC55967RtP3.Cx3(0);
                    interfaceC55868RrM.CyX(false);
                    interfaceC55868RrM.D4h(true, z);
                    r8c.A0M = false;
                    r8c.A05.isImageProcessingRunning = true;
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr222 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr222, 1);
                    P4d p4d322 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d322);
                    c39017Iep = (C39017Iep) p4d322;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 4:
                    if (!r8c.A0M) {
                        r8c.A0M = true;
                        r8c.A02 = SystemClock.elapsedRealtime();
                    }
                    r8c.A0H.get();
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr2222 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr2222, 1);
                    P4d p4d3222 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d3222);
                    c39017Iep = (C39017Iep) p4d3222;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 5:
                case 6:
                    r8c.A0M = false;
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr22222 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr22222, 1);
                    P4d p4d32222 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d32222);
                    c39017Iep = (C39017Iep) p4d32222;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 7:
                    InterfaceC55967RtP interfaceC55967RtP4 = ((IdCaptureActivity) interfaceC55868RrM).A02;
                    C24750yX.A0F(interfaceC55967RtP4);
                    interfaceC55967RtP4.Cx3(0);
                    interfaceC55868RrM.CyX(false);
                    interfaceC55868RrM.D4h(true, z);
                    r8c.A0M = false;
                    r8c.A05.isImageProcessingRunning = false;
                    r8c.A0H.get();
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr222222 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr222222, 1);
                    P4d p4d322222 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d322222);
                    c39017Iep = (C39017Iep) p4d322222;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 9:
                    if (docAuthResult != null && docAuthResult.creditCardScannerResult != null) {
                        r8c.A01(docAuthResult);
                    }
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr2222222 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr2222222, 1);
                    P4d p4d3222222 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d3222222);
                    c39017Iep = (C39017Iep) p4d3222222;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 10:
                    r8c.A05.isImageProcessingRunning = false;
                    if (docAuthResult != null && (creditCardScannerResult = docAuthResult.creditCardScannerResult) != null) {
                        IdCaptureActivity idCaptureActivity3 = (IdCaptureActivity) interfaceC55868RrM;
                        InterfaceC55939Rsq interfaceC55939Rsq = ((IdCaptureBaseActivity) idCaptureActivity3).A02;
                        if (interfaceC55939Rsq instanceof FbCardScannerExperimentConfig) {
                            C24750yX.A0K(interfaceC55939Rsq, "null cannot be cast to non-null type com.facebook.smartcapture.experimentation.CardScannerExperimentConfig");
                            z2 = true;
                            if (!((FbCardScannerExperimentConfig) interfaceC55939Rsq).A03) {
                            }
                            str = idCaptureActivity3.A2e().A0I;
                            IdCaptureLogger idCaptureLoggerA2f = idCaptureActivity3.A2f();
                            PublicKey publicKeyGeneratePublic = null;
                            if (str != null) {
                                X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(Base64.decode(str, 2));
                                try {
                                    KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                                    if (keyFactory != null) {
                                        publicKeyGeneratePublic = keyFactory.generatePublic(x509EncodedKeySpec);
                                    }
                                } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
                                    idCaptureLoggerA2f.logError("Error in generating RSA public key", e);
                                }
                            }
                            strA00 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.number, publicKeyGeneratePublic);
                            String strA002 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.name, publicKeyGeneratePublic);
                            String strA003 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.expiryDate, publicKeyGeneratePublic);
                            String strA004 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.issueDate, publicKeyGeneratePublic);
                            if (strA00 == null) {
                                Intent intent = new Intent();
                                intent.putExtra("credit_card_number", strA00);
                                intent.putExtra("credit_card_name", strA002);
                                intent.putExtra("credit_card_expiry_date", strA003);
                                intent.putExtra("credit_card_issue_date", strA004);
                                R8C r8c2 = idCaptureActivity3.A03;
                                if (r8c2 != null) {
                                    intent.putExtra("card_scanner_session_id", r8c2.A0G);
                                    idCaptureActivity3.setResult(-1, intent);
                                    if (z2) {
                                        Object systemService = idCaptureActivity3.getSystemService("vibrator");
                                        C24750yX.A0K(systemService, C18M.A00(13));
                                        ((Vibrator) systemService).vibrate(80L);
                                        idCaptureActivity3.finish();
                                        idCaptureActivity3.A2f().logFlowEnd();
                                    } else {
                                        AbstractC22355AkG.A0B(idCaptureActivity3).postDelayed(new RNS(idCaptureActivity3), 1500L);
                                    }
                                }
                                AbstractC165607oQ.A1C();
                                throw C0RU.createAndThrow();
                            }
                            new AlertDialog.Builder(new ContextThemeWrapper(idCaptureActivity3, idCaptureActivity3.A2e().A00)).setTitle(2132032631).setPositiveButton(2132032632, (DialogInterface.OnClickListener) null).setOnDismissListener(new DialogInterfaceOnDismissListenerC54105QpH(idCaptureActivity3, 2)).show();
                            r8c.A01(docAuthResult);
                            InMemoryLogger.LogEntryBuilder logEntryBuilderAddEntry = r8c.A0B.addEntry("parsed_credit_card_fields");
                            str2 = creditCardScannerResult.number;
                            if (str2 == null) {
                                boolean z3 = str2.length() != 0;
                                logEntryBuilderAddEntry.put("credit_card_number", z3);
                                String str3 = creditCardScannerResult.name;
                                if (str3 != null) {
                                    boolean z4 = str3.length() != 0;
                                    logEntryBuilderAddEntry.put("credit_card_name", z4);
                                    String str4 = creditCardScannerResult.expiryDate;
                                    if (str4 != null) {
                                        boolean z5 = str4.length() != 0;
                                        logEntryBuilderAddEntry.put("credit_card_expiry_date", z5);
                                        String str5 = creditCardScannerResult.issueDate;
                                        if (str5 != null) {
                                            boolean z6 = str5.length() != 0;
                                            logEntryBuilderAddEntry.put("credit_card_issue_date", z6);
                                            logEntryBuilderAddEntry.submit();
                                        }
                                    }
                                }
                            }
                        }
                        z2 = false;
                        P4d p4d5 = idCaptureActivity3.A04;
                        C24750yX.A0F(p4d5);
                        C39017Iep c39017Iep4 = (C39017Iep) p4d5;
                        TextView textView = c39017Iep4.A09;
                        C24750yX.A0F(textView);
                        textView.post(new RRH(creditCardScannerResult, c39017Iep4));
                        str = idCaptureActivity3.A2e().A0I;
                        IdCaptureLogger idCaptureLoggerA2f2 = idCaptureActivity3.A2f();
                        PublicKey publicKeyGeneratePublic2 = null;
                        if (str != null) {
                        }
                        strA00 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.number, publicKeyGeneratePublic2);
                        String strA0022 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.name, publicKeyGeneratePublic2);
                        String strA0032 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.expiryDate, publicKeyGeneratePublic2);
                        String strA0042 = A00(idCaptureActivity3.A2f(), creditCardScannerResult.issueDate, publicKeyGeneratePublic2);
                        if (strA00 == null) {
                        }
                        r8c.A01(docAuthResult);
                        InMemoryLogger.LogEntryBuilder logEntryBuilderAddEntry2 = r8c.A0B.addEntry("parsed_credit_card_fields");
                        str2 = creditCardScannerResult.number;
                        if (str2 == null) {
                        }
                    }
                    captureState = r8c.A04;
                    if (captureState == CaptureState.MANUAL_CAPTURE) {
                    }
                    AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                    r8c.A06 = documentType;
                    captureState2 = r8c.A04;
                    EnumC52163Pdr enumC52163Pdr22222222 = r8c.A03;
                    C24750yX.A0G(captureState2, 0);
                    C24750yX.A0G(enumC52163Pdr22222222, 1);
                    P4d p4d32222222 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                    C24750yX.A0F(p4d32222222);
                    c39017Iep = (C39017Iep) p4d32222222;
                    switch (captureState2.ordinal()) {
                    }
                    if (c39017Iep.isAdded()) {
                    }
                    interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                    return;
                case 11:
                case 12:
                    IdCaptureActivity idCaptureActivity4 = (IdCaptureActivity) interfaceC55868RrM;
                    InterfaceC55967RtP interfaceC55967RtP5 = idCaptureActivity4.A02;
                    if (interfaceC55967RtP5 != null) {
                        R8C r8c3 = idCaptureActivity4.A03;
                        if (r8c3 != null) {
                            if (interfaceC55967RtP5.DEe(r8c3)) {
                                interfaceC55868RrM.D4h(false, z);
                                r8c.A0M = false;
                                r8c.A05.isImageProcessingRunning = false;
                                captureState = r8c.A04;
                                if (captureState == CaptureState.MANUAL_CAPTURE) {
                                }
                                AbstractC22355AkG.A0B((Activity) interfaceC55868RrM).post(new RunnableC54924RTd(documentType, r8c, z));
                                r8c.A06 = documentType;
                                captureState2 = r8c.A04;
                                EnumC52163Pdr enumC52163Pdr222222222 = r8c.A03;
                                C24750yX.A0G(captureState2, 0);
                                C24750yX.A0G(enumC52163Pdr222222222, 1);
                                P4d p4d322222222 = ((IdCaptureActivity) interfaceC55868RrM).A04;
                                C24750yX.A0F(p4d322222222);
                                c39017Iep = (C39017Iep) p4d322222222;
                                switch (captureState2.ordinal()) {
                                }
                                if (c39017Iep.isAdded()) {
                                }
                                interfaceC55868RrM.D4i((r8c.A04 == CaptureState.HOLDING_STEADY || (tdj = r8c.A0C) == null || !tdj.A02) ? false : true);
                                return;
                            }
                        }
                        AbstractC165607oQ.A1C();
                        throw C0RU.createAndThrow();
                    }
                    r8c.A05();
                    return;
                default:
                    throw C18N.A16();
            }
        }
    }

    public static final void A03(R8C r8c, Throwable th) {
        r8c.A0A.logError("Photo save error", th);
        InterfaceC55868RrM interfaceC55868RrM = (InterfaceC55868RrM) r8c.A0I.get();
        if (interfaceC55868RrM != null) {
            IdCaptureActivity idCaptureActivity = (IdCaptureActivity) interfaceC55868RrM;
            idCaptureActivity.runOnUiThread(new RNT(idCaptureActivity));
        }
    }

    public final void A04() {
        PeF peFA00 = this.A09.A00();
        C24750yX.A0C(peFA00);
        Object obj = (InterfaceC55868RrM) this.A0I.get();
        if (obj != null) {
            if (this.A03 == EnumC52163Pdr.A03 && peFA00 == PeF.A04) {
                this.A03 = EnumC52163Pdr.A02;
                IdCaptureBaseActivity idCaptureBaseActivity = (IdCaptureBaseActivity) obj;
                idCaptureBaseActivity.A06 = IdCaptureStep.FIRST_PHOTO_CONFIRMATION;
                idCaptureBaseActivity.A2f().logStepChange(idCaptureBaseActivity.A06, IdCaptureStep.SECOND_PHOTO_CAPTURE);
                return;
            }
            IdCaptureActivity idCaptureActivity = (IdCaptureActivity) obj;
            Intent intent = new Intent();
            intent.setData(idCaptureActivity.A00);
            R8C r8c = idCaptureActivity.A03;
            if (r8c == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(r8c.A0J);
            C24750yX.A0C(mapUnmodifiableMap);
            intent.putExtra(AbstractC44809L6o.A00(429), idCaptureActivity.A2e().A0F);
            intent.putExtra(AbstractC44809L6o.A00(428), (Serializable) mapUnmodifiableMap.get(MHS.A03));
            PeF peFA002 = idCaptureActivity.A2e().A00();
            C24750yX.A0C(peFA002);
            MHS mhs = MHS.A02;
            if (peFA002 == PeF.A04) {
                intent.putExtra(AbstractC44809L6o.A00(334), idCaptureActivity.A2e().A0E);
                intent.putExtra(AbstractC44809L6o.A00(333), (Serializable) mapUnmodifiableMap.get(mhs));
            }
            idCaptureActivity.setResult(-1, intent);
            idCaptureActivity.finish();
            idCaptureActivity.A2f().logFlowEnd();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0021, code lost:
    
        if (r1 != com.facebook.smartcapture.docauth.CaptureState.DOWNLOAD_FAILED) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05() throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        CaptureState captureState;
        boolean zA1W = C18O.A1W(this.A09.A01(), Pf7.A02);
        CaptureState captureState2 = this.A04;
        if (captureState2 != CaptureState.INITIAL && captureState2 != CaptureState.DOWNLOADING_DEPS) {
            if (captureState2 == CaptureState.MANUAL_CAPTURE || captureState2 == CaptureState.CAPTURING_MANUAL) {
            }
            this.A04 = captureState;
            this.A0M = false;
            A02(null, this, false);
        }
        if (this.A0N && !this.A08.A03()) {
            captureState = CaptureState.DOWNLOADING_DEPS;
        }
        this.A04 = captureState;
        this.A0M = false;
        A02(null, this, false);
        captureState = zA1W ? CaptureState.MANUAL_CAPTURE : CaptureState.ID_TYPE_DETECTION;
        this.A04 = captureState;
        this.A0M = false;
        A02(null, this, false);
    }

    @Override // p000X.InterfaceC55914RsG
    public void Btj() {
        this.A01 = this.A00;
    }

    @Override // p000X.InterfaceC55914RsG
    public void C3K(Exception exc) {
        C24750yX.A0G(exc, 0);
        A03(this, exc);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CJu(C53732QZv c53732QZv) {
        C24750yX.A0G(c53732QZv, 0);
        AbstractC42681u7.A02(null, this.A0K, new C22416AlG(c53732QZv, this, null, 30), C102934rL.A00, 2);
    }

    @Override // p000X.InterfaceC55914RsG
    public void CaR(C53732QZv c53732QZv) {
    }

    @Override // com.facebook.smartcapture.docauth.DocAuthManagerDelegate
    public void onDiagnosticInfoAvailable(DiagnosticInfo diagnosticInfo) {
        if (this.A0I.get() != null) {
            C24750yX.A0F(null);
            C24750yX.A0F(diagnosticInfo);
            throw AnonymousClass001.A0R("setDiagnosticInfo");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0081  */
    @Override // com.facebook.smartcapture.docauth.DocAuthManagerDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDocAuthResultAvailable(DocAuthResult docAuthResult, int i) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        CaptureState captureState;
        C24750yX.A0G(docAuthResult, 0);
        CaptureState captureState2 = this.A04;
        if (captureState2 == CaptureState.MANUAL_CAPTURE || captureState2 == CaptureState.CAPTURING_MANUAL || captureState2 == CaptureState.CAPTURING_AUTOMATIC) {
            return;
        }
        Point[] pointArr = docAuthResult.detectedCorners;
        if (pointArr != null) {
            C09U c09u = new C09U(pointArr);
            while (true) {
                if (!c09u.hasNext()) {
                    this.A0O = docAuthResult.detectedCorners;
                    break;
                }
                Point point = (Point) c09u.next();
                if (point.x == 0 && point.y == 0) {
                    break;
                }
            }
        }
        if (!docAuthResult.isFound) {
            captureState = CaptureState.ID_TYPE_DETECTION;
        } else if (!docAuthResult.isAligned) {
            captureState = CaptureState.ID_FOUND;
        } else if (docAuthResult.isBlurry) {
            captureState = CaptureState.BLUR_DETECTED;
        } else if (docAuthResult._hasGlare) {
            captureState = CaptureState.GLARE_DETECTED;
        } else if (this.A09.A0M) {
            CreditCardScannerResult creditCardScannerResult = docAuthResult.creditCardScannerResult;
            captureState = (creditCardScannerResult == null || !creditCardScannerResult.isFound) ? CaptureState.SCANNING_CREDIT_CARD : CaptureState.CREDIT_CARD_SCANNED;
        } else if (this.A0M && SystemClock.elapsedRealtime() - this.A02 >= 800) {
            captureState = this.A0C != null ? CaptureState.HOLDING_STEADY : CaptureState.CAPTURING_AUTOMATIC;
        }
        if (captureState != this.A04) {
            this.A04 = captureState;
            A02(docAuthResult, this, true);
        }
    }
}
