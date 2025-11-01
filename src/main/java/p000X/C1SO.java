package p000X;

import android.os.Looper;
import com.facebook.distribgw.client.DGWClient;
import com.facebook.distribgw.client.DGWClientConfig;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.1SO */
/* loaded from: classes2.dex */
public final class C1SO {
    public C39871oY A00;
    public final C273418w A03 = C273518x.A00(65938);
    public final C273418w A02 = C273518x.A00(66098);
    public final C273418w A01 = C273518x.A00(16635);
    public final C0K4 A06 = AnonymousClass016.A00(C0RG.A0C, new C61772r7(this, 30));
    public final LinkedList A04 = new LinkedList();
    public final Map A05 = new LinkedHashMap();

    public final int A00(String str) {
        C39871oY c39871oY;
        int iIntValue;
        C24750yX.A0G(str, 0);
        DGWClient dGWClientA01 = ((C1VO) this.A03.A00.get()).A01();
        if (dGWClientA01 != null) {
            C0K4 c0k4 = this.A06;
            if (!((DGWClientConfig) c0k4.getValue()).retryableLayerConfig.useStreamGroupsForConnectivity || (c39871oY = this.A00) == null) {
                return dGWClientA01.getConnectionState();
            }
            if (((DGWClientConfig) c0k4.getValue()).useCachedStreamGroupsStatus || C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                Map map = this.A05;
                synchronized (map) {
                    Integer num = (Integer) map.get(str);
                    iIntValue = num != null ? num.intValue() : 2;
                }
            } else {
                iIntValue = c39871oY.A00.A00.getConnectionState(str);
            }
            if (iIntValue == 0 && !((DGWClientConfig) c0k4.getValue()).useCachedStreamGroupsStatus) {
                C0M4 c0m4 = this.A01.A00;
                if (!((C1XB) c0m4.get()).A04.mAppForegroundStateGetter.isAppForegrounded() || !((C1XB) c0m4.get()).A04.mAppNetworkStateGetter.isNetworkConnected()) {
                }
            }
            return iIntValue;
        }
        return 2;
    }

    public final C1SP A01(C46Z c46z, Executor executor) {
        C24750yX.A0G(c46z, 0);
        C1SP c1sp = new C1SP(c46z, this, executor);
        LinkedList linkedList = this.A04;
        synchronized (linkedList) {
            linkedList.add(c1sp);
        }
        return c1sp;
    }
}
