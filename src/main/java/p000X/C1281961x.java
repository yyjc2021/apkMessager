package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.61x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1281961x extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A08;
    public FbUserSession A00;
    public C140646i2 A01;
    public ThreadKey A02;
    public C123075qq A03;
    public AnonymousClass289 A04;
    public AtomicBoolean A05;
    public AtomicBoolean A06;
    public C0K4 A07;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A08 = new AnonymousClass289(InterfaceC161587hM.class, "PinnedMessagesMsysBannerDataSource");
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A04;
    }
}
