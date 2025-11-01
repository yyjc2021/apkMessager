package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.privacy.zone.api.ZonedValue;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Present;
import java.util.Stack;

/* renamed from: X.2TX */
/* loaded from: classes2.dex */
public final class C2TX {
    public C56022ep A00;
    public ZonedValue A01;
    public final Object A05 = new Object();
    public InterfaceC883149n[] A03 = null;
    public Stack A02 = new Stack();
    public final C0M4 A04 = new C271818c(67292);

    public Optional A00() {
        Optional present;
        synchronized (this.A05) {
            C56022ep c56022ep = this.A00;
            present = c56022ep != null ? new Present(c56022ep) : this.A02.isEmpty() ? Absent.INSTANCE : Optional.fromNullable((C56022ep) this.A02.peek());
        }
        return present;
    }

    public Optional A01() {
        Optional optionalFromNullable;
        synchronized (this.A05) {
            optionalFromNullable = this.A02.isEmpty() ? Absent.INSTANCE : Optional.fromNullable((C56022ep) this.A02.peek());
        }
        return optionalFromNullable;
    }

    public String A02() {
        String str;
        Optional optionalA00 = A00();
        return (!optionalA00.isPresent() || (str = ((C56022ep) optionalA00.get()).A02) == null) ? XplatRemoteAsset.UNKNOWN : str;
    }
}
