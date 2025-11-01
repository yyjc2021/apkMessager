package p000X;

import android.net.Uri;

/* renamed from: X.6DN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DN implements InterfaceC164537mL {
    public static final C6DN A00 = new C6DN();
    public static final C5VO A01 = C5VO.A07;

    @Override // p000X.InterfaceC164537mL
    public String AWk(C6DJ c6dj) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164537mL
    public Uri BJX(C6DJ c6dj) {
        C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
        ECS ecs = (ECS) c6dj;
        long j = ecs.mResultSet.getLong(0, 168);
        String string = ecs.mResultSet.getString(0, 170);
        C24750yX.A0C(string);
        return c123075qq.A01(C0RG.A01, string, null, j);
    }

    @Override // p000X.InterfaceC164537mL
    public C5VO BNh() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164537mL
    public Uri BNk(C6DJ c6dj) {
        ECS ecs = (ECS) c6dj;
        String string = ecs.mResultSet.getString(0, 169);
        if (string == null) {
            return null;
        }
        return ((C123075qq) C272118f.A01(68528)).A01(C0RG.A0C, string, null, ecs.mResultSet.getLong(0, 168));
    }
}
