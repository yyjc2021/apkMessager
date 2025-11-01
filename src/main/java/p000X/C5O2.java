package p000X;

import android.os.Parcelable;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.5O2 */
/* loaded from: classes4.dex */
public final class C5O2 extends AnonymousClass794 implements InterfaceC165477o2 {
    public final AnonymousClass289 A00;
    public final C61Y A01;
    public final AtomicReference A02;

    public C5O2(String str) {
        this.A02 = new AtomicReference();
        this.A01 = new C61Y(this);
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        this.A00 = new AnonymousClass289(C61Z.class, str);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A00;
    }

    public C5O2() {
        this("");
    }
}
