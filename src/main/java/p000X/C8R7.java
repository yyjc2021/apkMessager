package p000X;

import com.facebook.rsys.transport.gen.StatusUpdate;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8R7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8R7 extends C0RQ implements Function1 {
    public static final C8R7 A00 = new C8R7();

    public C8R7() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        StatusUpdate statusUpdate = (StatusUpdate) obj;
        C24750yX.A0G(statusUpdate, 0);
        return Integer.valueOf(statusUpdate.getSessionsCount());
    }
}
