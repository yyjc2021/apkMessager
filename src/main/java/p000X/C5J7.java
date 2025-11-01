package p000X;

import android.os.IBinder;

/* renamed from: X.5J7 */
/* loaded from: classes4.dex */
public final class C5J7 implements IBinder.DeathRecipient {
    public final /* synthetic */ C104454uu A00;
    public final /* synthetic */ C104434us A01;

    public C5J7(C104454uu c104454uu, C104434us c104434us) {
        this.A01 = c104434us;
        this.A00 = c104454uu;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        this.A01.A01.post(new O8T(this));
    }
}
