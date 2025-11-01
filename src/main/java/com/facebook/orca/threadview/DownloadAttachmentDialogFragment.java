package com.facebook.orca.threadview;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.messaging.dialog.ConfirmActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.Executor;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C125865w9;
import p000X.C138526eC;
import p000X.C18P;
import p000X.C1D3;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C34938Ghr;
import p000X.C47g;
import p000X.C79Y;
import p000X.ECF;
import p000X.ECI;
import p000X.G5D;

/* loaded from: classes7.dex */
public final class DownloadAttachmentDialogFragment extends ConfirmActionDialogFragment implements CallerContextable {
    public Context A00;
    public FbUserSession A01;
    public C1D3 A02;
    public C47g A03;
    public BlueServiceOperationFactory A04;
    public C79Y A05;
    public OtherAttachmentData A06;
    public ThreadKey A07;
    public C06I A08;
    public C125865w9 A09;
    public String A0A;
    public Executor A0B;
    public int A0C;
    public C138526eC A0D;

    /* JADX WARN: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b2  */
    @Override // com.facebook.messaging.dialog.ConfirmActionDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        String str;
        C79Y c79y;
        int iA02 = C0DX.A02(-1368478190);
        super.onCreate(bundle);
        this.A02 = (C1D3) C272118f.A01(16469);
        this.A0D = (C138526eC) C272118f.A01(49496);
        this.A00 = requireContext();
        this.A05 = (C79Y) AbstractC272018e.A05(65780);
        this.A04 = AbstractC22359AkK.A0J();
        this.A0B = ECI.A17();
        this.A09 = (C125865w9) AbstractC22356AkH.A0l(this, 49309);
        this.A08 = AbstractC22359AkK.A0q();
        this.A01 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        this.A07 = AbstractC22352AkD.A0a(bundleRequireArguments, "threadkey_data");
        OtherAttachmentData otherAttachmentData = (OtherAttachmentData) bundleRequireArguments.getParcelable("attachment_data");
        this.A06 = otherAttachmentData;
        if (otherAttachmentData == null) {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("DownloadAttachmentDialogFragment needs an attachment or file in its argument Bundle");
            C0DX.A08(-37291988, iA02);
            throw illegalStateExceptionA0P;
        }
        String str2 = otherAttachmentData.A02;
        this.A0C = otherAttachmentData.A00;
        this.A0A = otherAttachmentData.A06;
        String strA00 = otherAttachmentData.A03;
        if (str2 == null) {
            str = "fileName";
        } else {
            G5D g5d = new G5D(str2, getString(2132018756));
            if (strA00 == null || strA00.length() == 0) {
                int i = this.A0C;
                if (i <= 0) {
                    ECF.A1S(this, g5d);
                    c79y = this.A05;
                    if (c79y == null) {
                        str = "zeroDialogController";
                    } else {
                        Context context = this.A00;
                        if (context != null) {
                            c79y.A06(new C34938Ghr(this), "download_attachment_interstitial", context.getString(2132035688));
                            C0DX.A08(450249499, iA02);
                            return;
                        }
                        str = "context";
                    }
                } else {
                    C138526eC c138526eC = this.A0D;
                    if (c138526eC == null) {
                        str = "fileSizeUtil";
                    } else {
                        strA00 = c138526eC.A00(i);
                        g5d.A03 = strA00;
                        ECF.A1S(this, g5d);
                        c79y = this.A05;
                        if (c79y == null) {
                        }
                    }
                }
            } else {
                g5d.A03 = strA00;
                ECF.A1S(this, g5d);
                c79y = this.A05;
                if (c79y == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
