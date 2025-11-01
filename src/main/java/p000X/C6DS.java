package p000X;

import android.net.Uri;

/* renamed from: X.6DS */
/* loaded from: classes4.dex */
public final class C6DS implements InterfaceC163147jy {
    public static final C6DS A00 = new C6DS();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163147jy
    public Uri AgS(C6DJ c6dj) {
        ECS ecs = (ECS) c6dj;
        String string = ecs.mResultSet.getString(0, 169);
        if (string == null) {
            return null;
        }
        return ((C123075qq) C273418w.A0D(C1293167i.A00)).A01(C0RG.A0C, string, null, ecs.mResultSet.getLong(0, 168));
    }
}
