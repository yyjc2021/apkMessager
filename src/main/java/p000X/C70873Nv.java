package p000X;

import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;

/* renamed from: X.3Nv */
/* loaded from: classes2.dex */
public final class C70873Nv implements OXY {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final String A00(ImmutableList immutableList) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String strA0h = AnonymousClass001.A0h(c4ggA0e);
            sbA0k.append("[");
            sbA0k.append(strA0h);
            sbA0k.append("]\n");
        }
        String strA03 = C24750yX.A03(sbA0k);
        int length = strA03.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            int i2 = length;
            if (!z) {
                i2 = i;
            }
            boolean z2 = C24750yX.A00(strA03.charAt(i2), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return strA03.subSequence(i, length + 1).toString();
    }

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        long j;
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListCopyOf2;
        NetworkInfo networkInfo = (NetworkInfo) AbstractC272018e.A08(null, this.A00.A00.A00, 131206);
        C4F2 c4f2 = (C4F2) C272118f.A01(66247);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("MqttConnectionManager.lastConnectionTimeStampMs", String.valueOf(((C27U) C273418w.A0D(this.A01)).A00()));
        C27U c27u = (C27U) C273418w.A0D(this.A01);
        synchronized (c27u) {
            j = c27u.A01;
        }
        builder.put("MqttConnectionManager.lastDisconnectionTimeStampMs", String.valueOf(j));
        builder.put("ChannelConnectivityTracker.connectionState", ((C27U) C273418w.A0D(this.A01)).A01().toString());
        builder.put("FbNetworkManager.getActiveNetworkInfo", C123635rw.A00(((FbNetworkManager) C273418w.A0D(this.A03)).A0B(null, false)));
        builder.put("FbNetworkManager.isDozing", String.valueOf(((FbNetworkManager) C273418w.A0D(this.A03)).A0U()));
        builder.put("ConnectivityManager.getActiveNetworkInfo", C123635rw.A00(networkInfo));
        builder.put("ConnectionStatusMonitor.mqtt", c4f2.Ag3().toString());
        builder.put("ConnectionStatusMonitor.isAirplaneMode", String.valueOf(c4f2.BV9()));
        builder.put("NeckChecker.netCheckState", String.valueOf(((NetChecker) C273418w.A0D(this.A04)).A0C));
        C123635rw c123635rw = (C123635rw) C273418w.A0D(this.A02);
        synchronized (c123635rw) {
            immutableListCopyOf = ImmutableList.copyOf((Collection) c123635rw.A01);
        }
        C24750yX.A0C(immutableListCopyOf);
        builder.put("ConnectivityBannerDebug", A00(immutableListCopyOf));
        C123635rw c123635rw2 = (C123635rw) C273418w.A0D(this.A02);
        synchronized (c123635rw2) {
            immutableListCopyOf2 = ImmutableList.copyOf((Collection) c123635rw2.A00);
        }
        C24750yX.A0C(immutableListCopyOf2);
        builder.put("ConnectivityChangesTriggersDebug", A00(immutableListCopyOf2));
        return builder.build();
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "MessagingConnectivity";
    }
}
