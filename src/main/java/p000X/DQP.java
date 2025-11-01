package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.SharedFilesTabContentImplementation;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* loaded from: classes6.dex */
public final class DQP implements InterfaceC30125E9l {
    public final /* synthetic */ C109055Aa A00;

    public DQP(C109055Aa c109055Aa) {
        this.A00 = c109055Aa;
    }

    @Override // p000X.InterfaceC30125E9l
    public void Bpm() {
        C109055Aa c109055Aa = this.A00;
        C27009CnL c27009CnL = c109055Aa.A00;
        MediaResource mediaResource = c109055Aa.A02;
        C24750yX.A0G(mediaResource, 0);
        SharedFilesTabContentImplementation sharedFilesTabContentImplementation = c27009CnL.A00.A00;
        ThreadKey threadKey = sharedFilesTabContentImplementation.A0B;
        C24750yX.A0G(threadKey, 0);
        DownloadFileDialogFragment downloadFileDialogFragment = new DownloadFileDialogFragment();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("thread_key_data_key", threadKey);
        bundleA0G.putParcelable("file_key", mediaResource);
        downloadFileDialogFragment.setArguments(bundleA0G);
        downloadFileDialogFragment.A0x(sharedFilesTabContentImplementation.A00, "download_file_dialog");
        sharedFilesTabContentImplementation.A0D.A05(sharedFilesTabContentImplementation.A02, SharedFilesTabContentImplementation.A0G);
    }

    @Override // p000X.InterfaceC30125E9l
    public void Bpo() {
        C109055Aa c109055Aa = this.A00;
        C27009CnL c27009CnL = c109055Aa.A00;
        MediaResource mediaResource = c109055Aa.A02;
        C24750yX.A0G(mediaResource, 0);
        SharedFilesTabContentImplementation sharedFilesTabContentImplementation = c27009CnL.A00.A00;
        ((C209259xE) C273418w.A0D(sharedFilesTabContentImplementation.A06)).A01(FOX.A0b, sharedFilesTabContentImplementation.A02, sharedFilesTabContentImplementation.A0B, mediaResource);
    }
}
