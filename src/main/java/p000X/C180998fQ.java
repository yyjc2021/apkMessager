package p000X;

import com.facebook.user.model.User;

/* renamed from: X.8fQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180998fQ implements InterfaceC21949Ad8 {
    public static final C180998fQ A00 = new C180998fQ();

    @Override // p000X.InterfaceC21949Ad8
    public final void CQH(C177968Xu c177968Xu) {
        if (c177968Xu != null) {
            C4GG it = c177968Xu.A00.A02.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                if (((User) it.next()).A02() != C2MA.NOT_BLOCKED) {
                    GLG.A00((GLG) C272118f.A01(101072), true);
                    return;
                }
            }
        }
    }
}
