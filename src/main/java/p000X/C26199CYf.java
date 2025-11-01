package p000X;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.CYf */
/* loaded from: classes6.dex */
public final class C26199CYf {
    public Context A00;
    public Fragment A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public EAT A05;
    public C41999JtV A06;
    public C6HV A07;
    public FbFrameLayout A08;
    public InterfaceC165107nL A09;

    public final Boolean A00() {
        String[] strArr;
        InterfaceC165107nL interfaceC165107nL = this.A09;
        if (interfaceC165107nL == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        String strA00 = "android.permission.READ_MEDIA_IMAGES";
        if (i < 34) {
            if (i < 33) {
                strArr = new String[1];
                strA00 = AnonymousClass000.A00(40);
            }
            strArr[0] = strA00;
            return Boolean.valueOf(interfaceC165107nL.BRi(strArr));
        }
        if (!GM1.A02(interfaceC165107nL)) {
            strArr = new String[]{"android.permission.READ_MEDIA_VISUAL_USER_SELECTED", "android.permission.READ_MEDIA_IMAGES"};
            return Boolean.valueOf(interfaceC165107nL.BRi(strArr));
        }
        strArr = new String[1];
        strArr[0] = strA00;
        return Boolean.valueOf(interfaceC165107nL.BRi(strArr));
    }

    public final void A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (this.A06 == null) {
            FbFrameLayout fbFrameLayout = this.A08;
            AbstractC22364AkP.A0B(fbFrameLayout).setBackground(null);
            C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
            c147906v1.A07 = false;
            c147906v1.A0L = true;
            c147906v1.A04 = AbstractC22354AkF.A0s();
            c147906v1.A06 = false;
            c147906v1.A0H = true;
            c147906v1.A0N = false;
            c147906v1.A0O = false;
            c147906v1.A0J = true;
            c147906v1.A0M = false;
            c147906v1.A03 = 2132031074;
            c147906v1.A02 = 2132031073;
            C41999JtV c41999JtVA0d = ((HTL) C273418w.A0D(this.A03)).A0d(fbFrameLayout, fbUserSession, new MediaPickerEnvironment(c147906v1), this.A07);
            c41999JtVA0d.A05();
            c41999JtVA0d.A0R = new DO3(this);
            try {
                InterfaceC165107nL interfaceC165107nLA01 = ((C51p) C273418w.A0D(this.A04)).A01(this.A01);
                this.A09 = interfaceC165107nLA01;
                c41999JtVA0d.A0A(interfaceC165107nLA01);
            } catch (IllegalArgumentException unused) {
            }
            c41999JtVA0d.A0Q = new C28149DNz(this);
            c41999JtVA0d.A08(fbUserSession);
            this.A06 = c41999JtVA0d;
        }
    }
}
