package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent.DownloadFileDialogFragment;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ghp */
/* loaded from: classes7.dex */
public final class C34936Ghp implements L0J {
    public static final String __redex_internal_original_name = "DownloadFileDialogFragment$onCreate$1";
    public final /* synthetic */ DownloadFileDialogFragment A00;

    public C34936Ghp(DownloadFileDialogFragment downloadFileDialogFragment) {
        this.A00 = downloadFileDialogFragment;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C272118f.A01(148084);
        DownloadFileDialogFragment downloadFileDialogFragment = this.A00;
        FbUserSession fbUserSession = downloadFileDialogFragment.A01;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            Context context = downloadFileDialogFragment.A00;
            if (context == null) {
                str = "context";
            } else {
                C48654NEs c48654NEs = new C48654NEs();
                c48654NEs.A00 = context;
                c48654NEs.A01 = C273318u.A00(67727);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Doc doc = downloadFileDialogFragment.A02;
                if (doc != null) {
                    c48654NEs.A02(fbUserSession, doc, 2132018757, false);
                    downloadFileDialogFragment.A10();
                    return;
                }
                str = "fileResource";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
