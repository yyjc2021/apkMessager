package p000X;

import android.os.Build;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class THI {
    public View A00;
    public Object A01;

    public static THI A00(View view, ContentCaptureSession contentCaptureSession) {
        THI thi = new THI();
        thi.A01 = contentCaptureSession;
        thi.A00 = view;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return thi;
    }

    public AutofillId A01(long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.A01;
        AutofillId autofillId = this.A00.getAutofillId();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC58568TUa.A01(autofillId, contentCaptureSession, j);
    }

    public C57101Sds A02(AutofillId autofillId, long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ViewStructure viewStructureA00 = AbstractC58568TUa.A00(autofillId, (ContentCaptureSession) this.A01, j);
        C57101Sds c57101Sds = new C57101Sds();
        c57101Sds.A00 = viewStructureA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57101Sds;
    }

    public void A03() {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSession = (ContentCaptureSession) this.A01;
            AutofillId autofillId = this.A00.getAutofillId();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC58568TUa.A05(autofillId, contentCaptureSession, new long[]{Long.MIN_VALUE});
        }
    }

    public void A04(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC58568TUa.A02(viewStructure, (ContentCaptureSession) this.A01);
        }
    }

    public void A05(AutofillId autofillId) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC58568TUa.A03(autofillId, (ContentCaptureSession) this.A01);
        }
    }

    public void A06(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC58568TUa.A04(autofillId, (ContentCaptureSession) this.A01, charSequence);
        }
    }
}
