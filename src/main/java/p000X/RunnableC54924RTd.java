package p000X;

import android.graphics.Rect;
import android.widget.FrameLayout;
import com.facebook.smartcapture.components.ContourView;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.docauth.DocumentType;
import com.facebook.smartcapture.view.IdCaptureActivity;

/* renamed from: X.RTd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54924RTd implements Runnable {
    public static final String __redex_internal_original_name = "CapturePresenter$updateContour$1";
    public final /* synthetic */ DocumentType A00;
    public final /* synthetic */ R8C A01;
    public final /* synthetic */ boolean A02;

    public RunnableC54924RTd(DocumentType documentType, R8C r8c, boolean z) {
        this.A01 = r8c;
        this.A00 = documentType;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        R8C r8c = this.A01;
        InterfaceC55868RrM interfaceC55868RrM = (InterfaceC55868RrM) r8c.A0I.get();
        if (interfaceC55868RrM != null) {
            IdCaptureActivity idCaptureActivity = (IdCaptureActivity) interfaceC55868RrM;
            float fA05 = AbstractC36438HSt.A05(idCaptureActivity);
            DocumentType documentType = this.A00;
            FrameLayout frameLayout = idCaptureActivity.A01;
            C24750yX.A0F(frameLayout);
            int width = frameLayout.getWidth();
            FrameLayout frameLayout2 = idCaptureActivity.A01;
            C24750yX.A0F(frameLayout2);
            int height = frameLayout2.getHeight();
            C24750yX.A0G(documentType, 1);
            int i = (int) (16.0f * fA05);
            int widthToHeightRatio = (int) ((height / 2.0f) - (((width - (i * 2)) * (1.0f / documentType.getWidthToHeightRatio())) / 2.0f));
            Rect rect = new Rect(i, widthToHeightRatio, width - i, height - widthToHeightRatio);
            CaptureState captureState = r8c.A04;
            boolean z = this.A02;
            C24750yX.A0G(captureState, 0);
            P4d p4d = idCaptureActivity.A04;
            C24750yX.A0F(p4d);
            ContourView contourView = ((C39017Iep) p4d).A0A;
            C24750yX.A0F(contourView);
            contourView.post(new RunnableC43192Kaa(rect, contourView, captureState, z));
        }
    }
}
