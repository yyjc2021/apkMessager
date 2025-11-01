package p000X;

/* renamed from: X.6DP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6DP implements InterfaceC164397m6 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164397m6
    public String B0Q(C6DJ c6dj, int i) {
        return ((ECS) c6dj).mResultSet.getString(i, 21);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164397m6
    public String B5W(C6DJ c6dj, int i) {
        C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
        ECS ecs = (ECS) c6dj;
        long j = ecs.mResultSet.getLong(i, 168);
        String string = ecs.mResultSet.getString(i, 169);
        if (string == null) {
            string = ecs.mResultSet.getString(i, 170);
        }
        C24750yX.A0F(string);
        String string2 = c123075qq.A01(ecs.mResultSet.getString(i, 169) != null ? C0RG.A0C : C0RG.A01, string, null, j).toString();
        C24750yX.A0C(string2);
        return string2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164397m6
    public String BJW(C6DJ c6dj, int i) {
        C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
        String strB0Q = B0Q(c6dj, i);
        ECS ecs = (ECS) c6dj;
        long j = ecs.mResultSet.getLong(i, 168);
        String string = ecs.mResultSet.getString(i, 170);
        C24750yX.A0C(string);
        String string2 = c123075qq.A01(C0RG.A01, string, C24750yX.areEqual(strB0Q, "video/mp4") ? null : ecs.mResultSet.getString(i, 169), j).toString();
        C24750yX.A0C(string2);
        return string2;
    }
}
