package p000X;

import com.facebook.rtcactivity.RtcActivityCoordinatorImpl;
import java.util.Iterator;

/* renamed from: X.ASv, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class RunnableC21597ASv implements Runnable {
    public static final String __redex_internal_original_name = "RtcActivityCoordinatorImpl$$ExternalSyntheticLambda2";
    public final /* synthetic */ EnumC198169Xw A00;
    public final /* synthetic */ RtcActivityCoordinatorImpl A01;

    public /* synthetic */ RunnableC21597ASv(EnumC198169Xw enumC198169Xw, RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl) {
        this.A01 = rtcActivityCoordinatorImpl;
        this.A00 = enumC198169Xw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RtcActivityCoordinatorImpl rtcActivityCoordinatorImpl = this.A01;
        int iOrdinal = this.A00.ordinal();
        Iterator it = rtcActivityCoordinatorImpl.mActivityCoordinatorEventListeners.iterator();
        boolean zHasNext = it.hasNext();
        if (iOrdinal != 0) {
            if (zHasNext) {
                it.next();
                throw AnonymousClass001.A0R("onFinish");
            }
        } else if (zHasNext) {
            it.next();
            throw AnonymousClass001.A0R("onAcceptStartRequest");
        }
    }
}
