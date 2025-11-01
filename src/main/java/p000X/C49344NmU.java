package p000X;

import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.io.File;

/* renamed from: X.NmU */
/* loaded from: classes9.dex */
public final class C49344NmU implements InterfaceC55930Rsg {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C49023NfD A01;
    public final /* synthetic */ BSX A02;
    public final /* synthetic */ File A03;

    public C49344NmU(FbUserSession fbUserSession, C49023NfD c49023NfD, BSX bsx, File file) {
        this.A01 = c49023NfD;
        this.A02 = bsx;
        this.A03 = file;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        C49023NfD c49023NfD = this.A01;
        Looper looper = c49023NfD.A00;
        if (looper == null) {
            C24750yX.A0O("currentLooper");
            throw C0RU.createAndThrow();
        }
        new Handler(looper).post(new O76(this.A02));
        ((SmartCaptureQpl) C273418w.A0D(c49023NfD.A03)).scpUploadFail(this.A00);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        C49023NfD c49023NfD = this.A01;
        Looper looper = c49023NfD.A00;
        if (looper == null) {
            C24750yX.A0O("currentLooper");
            throw C0RU.createAndThrow();
        }
        new Handler(looper).post(new OES(this.A00, c49023NfD, c53928Qj7, this.A02));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        C49023NfD c49023NfD = this.A01;
        C273418w.A06(c49023NfD.A02).softReport("AuthenticityUploader", C18M.A00(715), c52312PkR);
        Looper looper = c49023NfD.A00;
        if (looper == null) {
            C24750yX.A0O("currentLooper");
            throw C0RU.createAndThrow();
        }
        new Handler(looper).post(new O77(this.A02));
        ((SmartCaptureQpl) C273418w.A0D(c49023NfD.A03)).scpUploadFail(this.A00);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
        Looper looper = this.A01.A00;
        if (looper == null) {
            C24750yX.A0O("currentLooper");
            throw C0RU.createAndThrow();
        }
        new Handler(looper).post(new RunnableC28688DfB(this.A02, f));
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
        SmartCaptureQpl smartCaptureQpl = (SmartCaptureQpl) C273418w.A0D(this.A01.A03);
        BSX bsx = this.A02;
        smartCaptureQpl.scpUploadStart("upload_service", bsx.A05, "bloks", this.A03, bsx.A07);
    }
}
