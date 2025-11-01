package p000X;

import android.content.Intent;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.DownloadFileDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.Ghq */
/* loaded from: classes7.dex */
public final class C34937Ghq implements L0J {
    public static final String __redex_internal_original_name = "DownloadFileDialogFragment$onCreate$1";
    public final /* synthetic */ DownloadFileDialogFragment A00;

    public C34937Ghq(DownloadFileDialogFragment downloadFileDialogFragment) {
        this.A00 = downloadFileDialogFragment;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C272118f.A01(148084);
        DownloadFileDialogFragment downloadFileDialogFragment = this.A00;
        String str = "fbUserSession";
        if (downloadFileDialogFragment.A00 != null) {
            Intent intentA0C = AbstractC93734aB.A0C();
            MediaResource mediaResource = downloadFileDialogFragment.A04;
            if (mediaResource == null) {
                str = "fileResource";
            } else {
                intentA0C.setData(mediaResource.A0G);
                if (GPM.A00(downloadFileDialogFragment.getContext(), intentA0C)) {
                    C0M4 c0m4 = downloadFileDialogFragment.A02;
                    if (c0m4 != null) {
                        ((C06I) c0m4.get()).A01().A0B(downloadFileDialogFragment.getContext(), intentA0C);
                        downloadFileDialogFragment.A10();
                        return;
                    }
                    str = "secureContextHelper";
                } else {
                    C0M4 c0m42 = downloadFileDialogFragment.A01;
                    if (c0m42 != null) {
                        C125865w9 c125865w9 = (C125865w9) c0m42.get();
                        GD1 gd1 = new GD1(AbstractC93744aC.A05(downloadFileDialogFragment));
                        gd1.A05 = AbstractC22360AkL.A0q(downloadFileDialogFragment.requireContext());
                        gd1.A00(2132018757);
                        C24750yX.A0C(c125865w9.A01(c125865w9.A00, new GRP(gd1)));
                        downloadFileDialogFragment.A10();
                        return;
                    }
                    str = "errorDialogs";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
