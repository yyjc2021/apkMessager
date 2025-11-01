package androidx.lifecycle;

import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C29009Dkz;
import p000X.C42651u4;
import p000X.C44832L7p;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;
import p000X.L74;

/* loaded from: classes9.dex */
public final class CoroutineLiveData extends MediatorLiveData {
    public BlockRunner blockRunner;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearSource$lifecycle_livedata_release(InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(11, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(this, interfaceC09350Kg, 11);
            }
        }
        Object obj = c29009Dkz.A01;
        int i2 = c29009Dkz.A00;
        if (i2 != 0 && i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        return C0Es.A00;
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onActive() {
        super.onActive();
        BlockRunner blockRunner = this.blockRunner;
        if (blockRunner != null) {
            InterfaceC880948m interfaceC880948m = blockRunner.cancellationJob;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            blockRunner.cancellationJob = null;
            if (blockRunner.runningJob == null) {
                blockRunner.runningJob = AbstractC42681u7.A02(null, null, new L74(blockRunner, (InterfaceC09350Kg) null, 17), blockRunner.scope, 3);
            }
        }
    }

    @Override // androidx.lifecycle.MediatorLiveData, androidx.lifecycle.LiveData
    public void onInactive() {
        super.onInactive();
        BlockRunner blockRunner = this.blockRunner;
        if (blockRunner != null) {
            if (blockRunner.cancellationJob != null) {
                throw AnonymousClass001.A0P("Cancel call cannot happen without a maybeRun");
            }
            C4D0 c4d0 = blockRunner.scope;
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            blockRunner.cancellationJob = AbstractC42681u7.A02(null, ((C42651u4) AbstractC42631u1.A00).A01, new C44832L7p(blockRunner, null, 25), c4d0, 2);
        }
    }
}
