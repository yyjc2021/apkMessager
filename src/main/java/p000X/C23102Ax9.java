package p000X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashMap;

/* renamed from: X.Ax9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23102Ax9 extends AndroidViewModel {
    public Application A00;
    public LiveData A01;
    public MutableLiveData A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public MigColorScheme A08;

    public static final Bitmap A00(C23102Ax9 c23102Ax9, String str) {
        C272118f.A01(66946);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(SU8.CHARACTER_SET, "UTF-8");
        mapA0w.put(SU8.QR_VERSION, AbstractC22359AkK.A0v(C1CO.A05(c23102Ax9.A03), 72622962058331360L));
        return TRa.A00(c23102Ax9.A08, TRX.A00(C0RG.A01, str, mapA0w), 200, 200);
    }

    public static final void A01(C23102Ax9 c23102Ax9, String str) {
        MutableLiveData mutableLiveData = c23102Ax9.A02;
        BSf bSfA0T = AbstractC22364AkP.A0T(mutableLiveData);
        String strA02 = ((C27825D8f) C273418w.A0D(c23102Ax9.A07)).A02(str, "qr");
        AbstractC22357AkI.A0G(c23102Ax9.A04).A00(mutableLiveData, BSf.A00(A00(c23102Ax9, strA02), bSfA0T, strA02, str));
    }
}
