package p000X;

import android.app.Dialog;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.DUd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC28309DUd implements InterfaceC60125U9o {
    @Override // p000X.InterfaceC60125U9o
    public void CVV(C175438Gx c175438Gx) {
        FbProgressBar fbProgressBar;
        FbTextView fbTextView;
        FbProgressBar fbProgressBar2;
        FbTextView fbTextView2;
        if (this instanceof CEK) {
            CEK cek = (CEK) this;
            switch (cek.f1135$t) {
                case 1:
                    Dialog dialog = ((DFZ) cek.A00).A02.mDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                        break;
                    }
                    break;
                case 2:
                    AwE awE = (AwE) cek.A00;
                    C27283Crw c27283Crw = awE.A08;
                    if (c27283Crw != null) {
                        boolean z = awE.A0E;
                        C25694C4p c25694C4p = c27283Crw.A03;
                        C23065AwW c23065AwW = c25694C4p.A0B;
                        if (c23065AwW != null && (fbProgressBar2 = c23065AwW.A0K) != null && (fbTextView2 = c23065AwW.A0L) != null) {
                            fbProgressBar2.setVisibility(z ? 8 : 0);
                            C27459CvT c27459CvT = c23065AwW.A0G;
                            if (c27459CvT.A00()) {
                                fbTextView2.setVisibility(4);
                            } else {
                                fbTextView2.setText(z ? 2132033791 : 2132033792);
                                C0M4 c0m4 = c27459CvT.A00.A00;
                                FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
                                C28051Cd c28051Cd = C1DM.A0D;
                                C18O.A1H(C18P.A0U(c0m4), c28051Cd, C18N.A05(fbSharedPreferencesA0R, c28051Cd));
                            }
                            c23065AwW.A0T = false;
                        }
                        C23064AwU c23064AwU = c25694C4p.A0A;
                        if (c23064AwU != null && (fbProgressBar = c23064AwU.A09) != null && (fbTextView = c23064AwU.A0A) != null) {
                            fbProgressBar.setVisibility(z ? 8 : 0);
                            C27459CvT c27459CvT2 = c23064AwU.A08;
                            if (c27459CvT2.A00()) {
                                fbTextView.setVisibility(8);
                            } else {
                                fbTextView.setText(z ? 2132033791 : 2132033792);
                                C0M4 c0m42 = c27459CvT2.A00.A00;
                                FbSharedPreferences fbSharedPreferencesA0R2 = C18N.A0R(c0m42);
                                C28051Cd c28051Cd2 = C1DM.A0D;
                                C18O.A1H(C18P.A0U(c0m42), c28051Cd2, C18N.A05(fbSharedPreferencesA0R2, c28051Cd2));
                            }
                            c23064AwU.A0E = false;
                            break;
                        }
                    }
                    break;
            }
        }
    }

    @Override // p000X.InterfaceC60125U9o
    public void CVZ(C175438Gx c175438Gx) {
        CEK cek = (CEK) this;
        if (cek.f1135$t == 0) {
            C24750yX.A0G(c175438Gx, 0);
            float f = (float) c175438Gx.A09.A00;
            DFZ dfz = (DFZ) cek.A00;
            DFZ.A02(dfz, f);
            if (Float.compare(f, 0.0f) == 0) {
                dfz.A00 = C0RG.A0N;
            }
            dfz.A01.setTranslationY(f);
        }
    }
}
