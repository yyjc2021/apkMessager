package p000X;

import android.os.Handler;
import android.os.Looper;
import java.util.List;

/* renamed from: X.5Ju, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Ju implements InterfaceC111315Jt {
    @Override // p000X.InterfaceC111315Jt
    public C6LR AKX(Handler.Callback callback, Looper looper) {
        List list = C6LR.A01;
        return new C6LR(new Handler(looper, callback));
    }
}
