package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5O6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5O6 extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A09;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public ThreadKey A03;
    public AnonymousClass289 A04;
    public AtomicBoolean A05;
    public C0K4 A06;
    public Function1 A07;
    public boolean A08;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A09 = new AnonymousClass289(InterfaceC161587hM.class, "MarketplaceMsysBannerDataSource");
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A04;
    }
}
