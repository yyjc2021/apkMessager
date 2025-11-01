package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.initparams.metadataprovider.navigationtrigger.model.NavigationTriggerMetadata;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.6q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C145136q1 implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final HeterogeneousMap A02;

    public C145136q1(FbUserSession fbUserSession, ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(heterogeneousMap, 3);
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = heterogeneousMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        HeterogeneousMap heterogeneousMap;
        C145146q2 c145146q2;
        NavigationTrigger navigationTrigger;
        NavigationTriggerMetadata navigationTriggerMetadata;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -1027586847) {
            if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                heterogeneousMap = this.A02;
                c145146q2 = (C145146q2) AbstractC29061Hl.A06(this.A00, 67411);
                ThreadKey threadKey = this.A01;
                c145146q2.A02 = false;
                navigationTrigger = null;
                c145146q2.A00 = null;
                c145146q2.A01 = null;
                c145146q2.A00 = threadKey;
                navigationTriggerMetadata = (NavigationTriggerMetadata) heterogeneousMap.A00(NavigationTriggerMetadata.A01);
                if (navigationTriggerMetadata != null) {
                }
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != 1691120016) {
            if (iHashCode == 1956440992 && str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                c145146q2 = (C145146q2) AbstractC29061Hl.A06(this.A00, 67411);
                c145146q2.A02 = false;
                navigationTrigger = null;
                c145146q2.A00 = null;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadReopened")) {
            OnThreadReopened onThreadReopened = (OnThreadReopened) interfaceC872644c;
            C24750yX.A0G(onThreadReopened, 0);
            heterogeneousMap = onThreadReopened.A00;
            c145146q2 = (C145146q2) AbstractC29061Hl.A06(this.A00, 67411);
            ThreadKey threadKey2 = this.A01;
            c145146q2.A02 = false;
            navigationTrigger = null;
            c145146q2.A00 = null;
            c145146q2.A01 = null;
            c145146q2.A00 = threadKey2;
            navigationTriggerMetadata = (NavigationTriggerMetadata) heterogeneousMap.A00(NavigationTriggerMetadata.A01);
            if (navigationTriggerMetadata != null) {
                navigationTrigger = navigationTriggerMetadata.A00;
            }
        }
        throw C18P.A0c(str);
        c145146q2.A01 = navigationTrigger;
    }
}
