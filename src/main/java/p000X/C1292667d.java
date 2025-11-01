package p000X;

import android.content.Context;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.util.Set;

/* renamed from: X.67d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1292667d {
    public static final Set A03;
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;

    static {
        Integer[] numArr = new Integer[45];
        System.arraycopy(new Integer[]{2000, 2004, 2002, Integer.valueOf(SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE), 2016, Integer.valueOf(SnAppManagerProtos.SNAPP_STOP_RESPONSE_MSGTYPE), 2005, 2007, 2009, 2008, 2015, 2013, 3043, 3049, Integer.valueOf(MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS), 3007, 3002, 3003, 3006, 3010, 3014, Integer.valueOf(ProcessErrorMonitorANRDetector.START_DELAY_MS), 4001, 3001, 3044, 4002, 4003}, 0, numArr, 0, 27);
        System.arraycopy(new Integer[]{4004, 4005, 4006, 4007, 4008, 4009, 3004, 3005, 3008, 3009, 3023, 3040, 3015, 3016, 3017, 2014, 3048, 3046}, 0, numArr, 27, 18);
        A03 = AbstractC061004r.A0G(numArr);
    }

    public C1292667d(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A02 = C273518x.A00(67737);
    }
}
