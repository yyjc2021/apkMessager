package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;

/* renamed from: X.FfP */
/* loaded from: classes7.dex */
public final class C32934FfP {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C33918Fy7 A04;
    public InterfaceC165107nL A05;

    /* JADX WARN: Removed duplicated region for block: B:40:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SettableFuture A00(String str, List list) {
        String[] strArr;
        String strA00;
        C24750yX.A0G(list, 1);
        if (Build.VERSION.SDK_INT >= 33 && this.A00.getApplicationInfo().targetSdkVersion >= 33) {
            String strA002 = AbstractC93724aA.A00(28);
            if (str == null || !C24750yX.A0W("audio", 1, str)) {
                strA00 = "android.permission.READ_MEDIA_VIDEO";
                if (str == null || !(C24750yX.A0W("video", 1, str) || C24750yX.A0W("image", 1, str))) {
                    strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", strA002};
                } else {
                    strArr = new String[2];
                    strArr[0] = "android.permission.READ_MEDIA_IMAGES";
                }
            } else {
                strArr = new String[]{strA002};
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            if (!((L77) C273418w.A0D(this.A03)).A09(strArr)) {
                ECG.A1S(settableFutureA0f, true);
                return settableFutureA0f;
            }
            this.A05.AHe(ECJ.A0V(this.A00.getResources(), new C6F3(), 2132026323, 2, false), new FDQ(0, list, this, settableFutureA0f), strArr);
            return settableFutureA0f;
        }
        strArr = new String[2];
        strArr[0] = "android.permission.READ_EXTERNAL_STORAGE";
        strA00 = AnonymousClass000.A00(113);
        strArr[1] = strA00;
        SettableFuture settableFutureA0f2 = C18N.A0f();
        if (!((L77) C273418w.A0D(this.A03)).A09(strArr)) {
        }
    }
}
