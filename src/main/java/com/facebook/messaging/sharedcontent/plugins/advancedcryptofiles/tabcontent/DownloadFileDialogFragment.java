package com.facebook.messaging.sharedcontent.plugins.advancedcryptofiles.tabcontent;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C138526eC;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34936Ghp;
import p000X.C79Y;
import p000X.ECF;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class DownloadFileDialogFragment extends ConfirmActionDialogFragment {
    public Context A00;
    public FbUserSession A01;
    public Doc A02;
    public ThreadKey A03;
    public final C273418w A04 = C273318u.A00(65780);

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = context.getApplicationContext();
    }

    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalArgumentException illegalArgumentExceptionA0L;
        int i;
        int iA02 = C0DX.A02(1937941611);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("thread_key_data_key");
        if (parcelable != null) {
            this.A03 = (ThreadKey) parcelable;
            Parcelable parcelable2 = bundleRequireArguments.getParcelable("file_key");
            if (parcelable2 != null) {
                Doc doc = (Doc) parcelable2;
                this.A02 = doc;
                if (doc != null) {
                    G5D g5d = new G5D(doc.A03, getString(2132018756));
                    Doc doc2 = this.A02;
                    if (doc2 != null) {
                        if (doc2.A01 > 0) {
                            C138526eC c138526eC = (C138526eC) C272118f.A01(49496);
                            Doc doc3 = this.A02;
                            if (doc3 != null) {
                                g5d.A03 = c138526eC.A00((int) doc3.A01);
                            }
                        }
                        ECF.A1S(this, g5d);
                        ((C79Y) C273418w.A0D(this.A04)).A06(new C34936Ghp(this), "download_attachment_interstitial", getString(2132035688));
                        C0DX.A08(-1016117600, iA02);
                        return;
                    }
                }
                C24750yX.A0O("fileResource");
                throw C0RU.createAndThrow();
            }
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Required value was null.");
            i = 10769337;
        } else {
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Required value was null.");
            i = 1755749160;
        }
        C0DX.A08(i, iA02);
        throw illegalArgumentExceptionA0L;
    }
}
