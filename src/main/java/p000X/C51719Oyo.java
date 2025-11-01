package p000X;

import android.os.Message;
import java.util.concurrent.Semaphore;

/* renamed from: X.Oyo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51719Oyo extends C4CV {
    public final /* synthetic */ C54039Qmn A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51719Oyo(C54039Qmn c54039Qmn) {
        super("LightweightAppChoreographerHandler");
        this.A00 = c54039Qmn;
    }

    @Override // p000X.C4CV
    public boolean A00() {
        Semaphore semaphore;
        Message messageObtain = Message.obtain();
        boolean z = true;
        messageObtain.what = 1;
        C54039Qmn c54039Qmn = this.A00;
        c54039Qmn.A05(messageObtain);
        if (c54039Qmn.A0I.get() <= 0 || ((semaphore = c54039Qmn.A0G) != null && semaphore.availablePermits() <= 0)) {
            z = false;
        }
        c54039Qmn.A03 = z;
        return z;
    }
}
