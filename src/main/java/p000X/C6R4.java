package p000X;

import android.net.Uri;

/* renamed from: X.6R4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6R4 implements InterfaceC164397m6 {
    public static final C6R4 A00 = new C6R4();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164397m6
    public String B0Q(C6DJ c6dj, int i) {
        ECS ecs = (ECS) c6dj;
        String string = ecs.mResultSet.getString(i, 29);
        return !AbstractC130786Dh.A00(string) ? ecs.mResultSet.getString(i, 21) : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164397m6
    public String B5W(C6DJ c6dj, int i) {
        C134166Rq c134166RqA0f = AbstractC93754aD.A0f();
        Uri uriA04 = AbstractC130786Dh.A00(((ECS) c6dj).mResultSet.getString(i, 29)) ? c134166RqA0f.A04(c6dj, i) : c134166RqA0f.A03(c6dj, i);
        if (uriA04 != null) {
            return uriA04.toString();
        }
        return null;
    }

    @Override // p000X.InterfaceC164397m6
    public String BJW(C6DJ c6dj, int i) {
        Uri uriA04 = AbstractC93754aD.A0f().A04(c6dj, i);
        if (uriA04 != null) {
            return uriA04.toString();
        }
        return null;
    }
}
