package com.facebook.surveyplatform.remix.p113ui;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165617oR;
import p000X.AbstractC35491g3;
import p000X.C0DX;
import p000X.InterfaceC90234Iy;

/* loaded from: classes8.dex */
public class RemixDismissibleFooterFragment extends RemixFooterFragment {
    public FbUserSession A00;

    @Override // com.facebook.surveyplatform.remix.p113ui.RemixFooterFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(542485641);
        super.onCreate(bundle);
        this.A00 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        C0DX.A08(-398051403, iA02);
    }
}
