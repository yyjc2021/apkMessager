package p000X;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment$Companion$ShareReceiver;
import java.util.Set;

/* renamed from: X.DPk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28186DPk implements InterfaceC30149EAj {
    public final /* synthetic */ QrCodeFragment A00;

    public C28186DPk(QrCodeFragment qrCodeFragment) {
        this.A00 = qrCodeFragment;
    }

    @Override // p000X.InterfaceC30149EAj
    public void Bvr() {
        Set set = QrCodeFragment.A0E;
        QrCodeFragment qrCodeFragment = this.A00;
        if (set.contains(qrCodeFragment.A04)) {
            GRh gRh = (GRh) C273418w.A0D(qrCodeFragment.A09);
            FbUserSession fbUserSession = qrCodeFragment.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            gRh.A05(fbUserSession, C0RG.A04, true);
        }
        QrCodeFragment.A02(qrCodeFragment);
    }

    @Override // p000X.InterfaceC30149EAj
    public void CPv() throws Resources.NotFoundException {
        C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
        QrCodeFragment qrCodeFragment = this.A00;
        Object objA0l = AbstractC165617oR.A0l(qrCodeFragment, 66203);
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(qrCodeFragment, c93784aGA0l);
        AbstractC22355AkG.A14(AbstractC93744aC.A05(qrCodeFragment), c23061AwOA0V, 2132031256);
        AbstractC22354AkF.A13(AbstractC93744aC.A05(qrCodeFragment), c23061AwOA0V, 2132031258);
        c23061AwOA0V.A04();
        DDF.A01(c23061AwOA0V, AbstractC93744aC.A05(qrCodeFragment).getString(2132031259), qrCodeFragment, 116);
        c23061AwOA0V.A0E(DD3.A00, AbstractC93744aC.A05(qrCodeFragment).getString(2132031257));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0V.A0L();
        dialogInterfaceC37358HogA0L.setOnShowListener(new DDK(objA0l, dialogInterfaceC37358HogA0L, 3));
        dialogInterfaceC37358HogA0L.show();
    }

    @Override // p000X.InterfaceC30149EAj
    public void CRJ() {
    }

    @Override // p000X.InterfaceC30149EAj
    public void CRX() {
        QrCodeFragment qrCodeFragment = this.A00;
        BSf bSf = (BSf) ((C23102Ax9) qrCodeFragment.A0C.getValue()).A01.getValue();
        String str = bSf != null ? bSf.A05 : null;
        GLO glo = (GLO) C273418w.A0D(qrCodeFragment.A0A);
        if (qrCodeFragment.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        String str2 = qrCodeFragment.A04;
        String str3 = str == null ? "" : str;
        C24750yX.A0G(str2, 1);
        C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), C18M.A00(1065));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("qr_unique_id", str3);
            AbstractC93734aB.A1M(c62112rgA0A, str2);
            c62112rgA0A.Beo();
        }
        qrCodeFragment.A1X(str);
    }

    @Override // p000X.InterfaceC30149EAj
    public void CU7() {
        QrCodeFragment qrCodeFragment = this.A00;
        Intent intentA0E = C18N.A0E(qrCodeFragment.requireContext(), QrCodeFragment$Companion$ShareReceiver.class);
        C23102Ax9 c23102Ax9 = (C23102Ax9) qrCodeFragment.A0C.getValue();
        MutableLiveData mutableLiveData = c23102Ax9.A02;
        BSf bSf = (BSf) mutableLiveData.getValue();
        String strA02 = ((C27825D8f) C273418w.A0D(c23102Ax9.A07)).A02(bSf != null ? bSf.A05 : null, "qr_link_share");
        Intent intentA06 = AbstractC22362AkN.A06();
        intentA06.putExtra("android.intent.extra.TEXT", strA02);
        BSf bSf2 = (BSf) mutableLiveData.getValue();
        intentA0E.putExtra("hash", bSf2 != null ? bSf2.A05 : null);
        C072409y c072409y = new C072409y();
        Application application = c23102Ax9.A00;
        c072409y.A0D(intentA0E, application.getApplicationContext().getClassLoader());
        c072409y.A08();
        PendingIntent pendingIntentA02 = c072409y.A02(application.getApplicationContext(), 0, 1342177280);
        C0FP c0fpA0A = C09a.A00().A0A();
        BSf bSf3 = (BSf) mutableLiveData.getValue();
        c0fpA0A.A0B(application.getApplicationContext(), Intent.createChooser(intentA06, bSf3 != null ? bSf3.A07 : null, pendingIntentA02 != null ? pendingIntentA02.getIntentSender() : null));
    }
}
