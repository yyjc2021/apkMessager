package p000X;

import android.os.Build;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class CEU extends FbLinearLayout {
    public Fragment A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C41999JtV A04;
    public FbFrameLayout A05;
    public InterfaceC165107nL A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function1 A0A;

    public final Boolean A00() {
        String[] strArr;
        InterfaceC165107nL interfaceC165107nL = this.A06;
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
}
