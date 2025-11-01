package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.AdvancedCryptoSharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.DownloadFileDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;

/* loaded from: classes6.dex */
public final class DQR implements InterfaceC30125E9l {
    public final /* synthetic */ C109095Ae A00;
    public final /* synthetic */ Doc A01;

    public DQR(C109095Ae c109095Ae, Doc doc) {
        this.A00 = c109095Ae;
        this.A01 = doc;
    }

    @Override // p000X.InterfaceC30125E9l
    public void Bpm() {
        C109095Ae c109095Ae = this.A00;
        C27313CsT c27313CsT = c109095Ae.A01;
        InterfaceC164647mX interfaceC164647mX = c109095Ae.A03;
        int i = this.A01.A00;
        C24750yX.A0G(interfaceC164647mX, 0);
        if (i != 3) {
            AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = c27313CsT.A03.A00;
            ThreadKey threadKey = advancedCryptoSharedFilesTabContentImplementation.A0A;
            C6BV c6bv = (C6BV) interfaceC164647mX;
            C18O.A1K(threadKey, 0, c6bv);
            DownloadFileDialogFragment downloadFileDialogFragment = new DownloadFileDialogFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("thread_key_data_key", threadKey);
            bundleA0G.putParcelable("file_key", (Parcelable) AbstractC12100Xa.A0U(c6bv.A00));
            downloadFileDialogFragment.setArguments(bundleA0G);
            downloadFileDialogFragment.A0x(advancedCryptoSharedFilesTabContentImplementation.A00, "download_file_dialog");
            advancedCryptoSharedFilesTabContentImplementation.A0C.A05(advancedCryptoSharedFilesTabContentImplementation.A02, AdvancedCryptoSharedFilesTabContentImplementation.A0G);
            return;
        }
        FbUserSession fbUserSession = c27313CsT.A01;
        Context context = c27313CsT.A00;
        MigColorScheme migColorScheme = c27313CsT.A04;
        AbstractC272018e.A05(68401);
        C273418w c273418wA00 = C273318u.A00(66261);
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        AbstractC22354AkF.A12(context, c23061AwO, 2132025053);
        AbstractC22354AkF.A11(context, c23061AwO, 2132025052);
        c23061AwO.A0G(DD7.A00, context.getString(2132021612));
        c23061AwO.A0E(new DBX(10, context, fbUserSession, c273418wA00), context.getString(2132024630));
        c23061AwO.A03();
    }

    @Override // p000X.InterfaceC30125E9l
    public void Bpo() {
        C109095Ae c109095Ae = this.A00;
        C27313CsT c27313CsT = c109095Ae.A01;
        C24750yX.A0G(c109095Ae.A03, 0);
        AdvancedCryptoSharedFilesTabContentImplementation advancedCryptoSharedFilesTabContentImplementation = c27313CsT.A03.A00;
        ((C209259xE) C273418w.A0D(advancedCryptoSharedFilesTabContentImplementation.A04)).A00(FOX.A0b, advancedCryptoSharedFilesTabContentImplementation.A02, advancedCryptoSharedFilesTabContentImplementation.A0A, 8);
    }
}
