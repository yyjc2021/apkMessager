package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.622, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass622 extends AnonymousClass794 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A07;
    public FbUserSession A00;
    public ThreadKey A01;
    public AnonymousClass289 A02;
    public HeterogeneousMap A03;
    public C0K4 A04;
    public Function1 A05;
    public boolean A06;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A07 = new AnonymousClass289(InterfaceC161587hM.class, "AiStudioReviewDataSource");
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A02;
    }
}
