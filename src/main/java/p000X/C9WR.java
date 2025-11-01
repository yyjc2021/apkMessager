package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.9WR */
/* loaded from: classes5.dex */
public final class C9WR extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A08;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;
    public AtomicBoolean A06;
    public AtomicReference A07;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A08 = new AnonymousClass289(InterfaceC161587hM.class, "ManagingKidBannerDataSource");
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        AbstractC165617oR.A0L(this.A03).A00(this.A00, this.A01, AbstractC93744aC.A0P(this.A05.A02)).A02(new C21195ABz(this, 0));
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        if (this.A06.getAndSet(false)) {
            InterfaceC44248KtU interfaceC44248KtU = (InterfaceC44248KtU) this.A07.getAndSet(null);
            if (interfaceC44248KtU != null) {
                interfaceC44248KtU.cancel();
            }
            ((C95214d3) C273418w.A0D(this.A02)).A0C();
        }
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return A08;
    }
}
