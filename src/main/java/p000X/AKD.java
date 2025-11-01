package p000X;

import android.content.Context;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParams;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParamsSpec;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* loaded from: classes5.dex */
public final class AKD implements InterfaceC30531Og {
    public boolean A00;
    public final Context A01;

    public AKD(Context context) {
        C24750yX.A0G(context, 1);
        this.A01 = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        Object objA01;
        MessengerCommunityCoreEventsThreadInitParams messengerCommunityCoreEventsThreadInitParams;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode == -1991585123) {
            if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadOpened")) {
                OnThreadOpened onThreadOpened = (OnThreadOpened) interfaceC872644c;
                C24750yX.A0G(onThreadOpened, 0);
                if (this.A00) {
                    return;
                }
                objA01 = onThreadOpened.A02.A01(MessengerCommunityCoreEventsThreadInitParams.class);
                messengerCommunityCoreEventsThreadInitParams = (MessengerCommunityCoreEventsThreadInitParams) objA01;
                if (messengerCommunityCoreEventsThreadInitParams == null) {
                }
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != 1691120016) {
            if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                this.A00 = false;
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened")) {
            OnThreadReopened onThreadReopened = (OnThreadReopened) interfaceC872644c;
            C24750yX.A0G(onThreadReopened, 0);
            this.A00 = zA0Q;
            HeterogeneousMap heterogeneousMap = onThreadReopened.A00;
            C77j c77j = MessengerCommunityCoreEventsThreadInitParamsSpec.A00;
            objA01 = heterogeneousMap.A00(C77j.A00);
            messengerCommunityCoreEventsThreadInitParams = (MessengerCommunityCoreEventsThreadInitParams) objA01;
            if (messengerCommunityCoreEventsThreadInitParams == null) {
                AbstractC202329im.A00(this.A01, AbstractC136606an.A01(EnumC28021Bz.A1r, messengerCommunityCoreEventsThreadInitParams.A01), messengerCommunityCoreEventsThreadInitParams.A00);
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
