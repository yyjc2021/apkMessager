package com.facebook.messaging.sharedcontent.plugins.files.tabcontent;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import p000X.AbstractC22354AkF;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C138526eC;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C27791Ba;
import p000X.C34937Ghq;
import p000X.C79Y;
import p000X.ECF;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class DownloadFileDialogFragment extends ConfirmActionDialogFragment {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public MediaResource A04;
    public ThreadKey A05;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        IllegalArgumentException illegalArgumentExceptionA0L;
        int i;
        C0M4 c0m4;
        int iA02 = C0DX.A02(-1500113923);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("thread_key_data_key");
        if (parcelable != null) {
            this.A05 = (ThreadKey) parcelable;
            Parcelable parcelable2 = bundleRequireArguments.getParcelable("file_key");
            if (parcelable2 != null) {
                this.A04 = (MediaResource) parcelable2;
                this.A03 = C273318u.A00(65780);
                this.A01 = C27791Ba.A00(requireContext(), 49309);
                this.A02 = AbstractC22354AkF.A09();
                MediaResource mediaResource = this.A04;
                String str = "fileResource";
                if (mediaResource != null) {
                    G5D g5d = new G5D(mediaResource.A0s, getString(2132018756));
                    MediaResource mediaResource2 = this.A04;
                    if (mediaResource2 != null) {
                        if (mediaResource2.A07 > 0) {
                            C138526eC c138526eC = (C138526eC) C272118f.A01(49496);
                            MediaResource mediaResource3 = this.A04;
                            if (mediaResource3 != null) {
                                g5d.A03 = c138526eC.A00((int) mediaResource3.A07);
                                ECF.A1S(this, g5d);
                                c0m4 = this.A03;
                                if (c0m4 == null) {
                                    ((C79Y) c0m4.get()).A06(new C34937Ghq(this), "download_attachment_interstitial", getString(2132035688));
                                    C0DX.A08(145893234, iA02);
                                    return;
                                }
                                str = "zeroDialogController";
                            }
                        } else {
                            ECF.A1S(this, g5d);
                            c0m4 = this.A03;
                            if (c0m4 == null) {
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Required value was null.");
            i = -1359382483;
        } else {
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Required value was null.");
            i = 1861684130;
        }
        C0DX.A08(i, iA02);
        throw illegalArgumentExceptionA0L;
    }
}
