package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class D3U {
    public Context A00;
    public LiveData A01;
    public MutableLiveData A02;
    public FbUserSession A03;
    public C273418w A04;
    public ThreadSummary A05;
    public MigColorScheme A06;
    public String A07;

    public static final Bitmap A00(D3U d3u, String str) {
        A01(d3u);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put(SU8.CHARACTER_SET, "UTF-8");
        mapA0w.put(SU8.QR_VERSION, 6);
        return TRa.A00(d3u.A06, TRX.A00(C0RG.A01, str, mapA0w), 400, 400);
    }

    public static final void A01(D3U d3u) {
        MutableLiveData mutableLiveData = d3u.A02;
        BSf bSfA0T = AbstractC22364AkP.A0T(mutableLiveData);
        C22G c22gA0G = AbstractC22357AkI.A0G(d3u.A04);
        String str = bSfA0T.A06;
        String str2 = bSfA0T.A05;
        Bitmap bitmap = bSfA0T.A00;
        UserKey userKey = bSfA0T.A01;
        String str3 = bSfA0T.A07;
        String str4 = bSfA0T.A08;
        boolean z = bSfA0T.A0A;
        boolean z2 = bSfA0T.A0C;
        String str5 = bSfA0T.A04;
        c22gA0G.A00(mutableLiveData, new BSf(bitmap, userKey, bSfA0T.A02, bSfA0T.A03, str, str2, str3, str4, str5, true, z, z2, bSfA0T.A0B));
    }
}
