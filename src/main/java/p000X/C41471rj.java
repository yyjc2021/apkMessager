package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.concurrent.Future;

/* renamed from: X.1rj */
/* loaded from: classes2.dex */
public final class C41471rj {
    public Class A00;
    public Object A01;
    public Future A02;
    public final C0M4 A04 = new C271818c(16567);
    public final C0M4 A03 = new C271818c(16424);
    public final C0M4 A05 = new C271818c(16426);

    public void A00(Class cls) {
        if (((C1CI) this.A03.get()).A0A()) {
            if ((this.A00 == null) != (this.A01 == null)) {
                Preconditions.checkState(false);
                throw C0RU.createAndThrow();
            }
            Future future = this.A02;
            if (future != null) {
                future.cancel(false);
                this.A02 = null;
            }
            if (this.A01 != null) {
                ((C30041Ly) this.A04.get()).A02(this.A01);
                this.A01 = null;
                if (!Objects.equal(this.A00, cls)) {
                    C18960nH.A0C(C41471rj.class, "stopTrackingActivityLaunch called for %s while tracking %s.", cls, this.A00);
                }
                this.A00 = null;
            }
        }
    }
}
