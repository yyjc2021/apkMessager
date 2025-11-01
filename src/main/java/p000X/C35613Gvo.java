package p000X;

import com.facebook.messaging.send.trigger.NavigationTrigger;

/* renamed from: X.Gvo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35613Gvo implements HOC {
    public final /* synthetic */ C30607EVz A00;

    public C35613Gvo(C30607EVz c30607EVz) {
        this.A00 = c30607EVz;
    }

    @Override // p000X.HOC
    public void CXs(C31417EmI c31417EmI) {
        if (c31417EmI == null || !c31417EmI.hasFieldValue(-1994968158)) {
            return;
        }
        C30607EVz c30607EVz = this.A00;
        int intValue = c31417EmI.getIntValue(-1994968158);
        NavigationTrigger navigationTrigger = C30607EVz.A1A;
        c30607EVz.A00 = intValue;
    }
}
