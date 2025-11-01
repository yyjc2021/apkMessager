package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Parcelable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.runtimepermissions.RequestPermissionsConfig;

/* renamed from: X.6dd */
/* loaded from: classes4.dex */
public final class C138216dd {
    public final C273418w A00 = C273518x.A00(16709);
    public final Context A01;
    public final C0M4 A02;
    public final C1Ae A03;

    public C138216dd(C1Ae c1Ae) {
        this.A03 = c1Ae;
        C273318u.A03(c1Ae.A00.A00, 68277);
        Context contextA00 = AbstractC272018e.A00();
        C24750yX.A0C(contextA00);
        Context context = (Context) AbstractC272018e.A07(contextA00, 66026);
        this.A01 = context;
        this.A02 = C27791Ba.A00(context, 131195);
    }

    public static final boolean A00(Parcelable parcelable, Message message) {
        Long l;
        C24750yX.A0G(message, 0);
        if (message.A04() == C2A9.A0N && (parcelable instanceof InterfaceC162317iX) && (((l = message.A1T) == null || l.longValue() == 0) && !ThreadKey.A0k(message.A0V))) {
            return ((InterfaceC162317iX) parcelable).BWY();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final RequestPermissionsConfig A01(Context context) {
        boolean z;
        String strA01 = AbstractC65092x8.A01(context, (C45661za) C273418w.A0D(this.A00));
        C24750yX.A0C(strA01);
        Resources resources = context.getResources();
        if (Build.VERSION.SDK_INT >= 33) {
            z = context.getApplicationInfo().targetSdkVersion >= 33;
        }
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 2;
        c6f3.A05 = true;
        c6f3.A03 = AbstractC93744aC.A0l(resources, strA01, z ? 2132026314 : 2132026325);
        c6f3.A00(AbstractC93744aC.A0l(resources, strA01, z ? 2132026313 : 2132026324));
        return new RequestPermissionsConfig(c6f3);
    }

    public final boolean A02() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.A02.get()).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.isAvailable();
    }
}
