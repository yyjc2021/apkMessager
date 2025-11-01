package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197989Wk extends C4HG {
    @Override // p000X.C4HG
    public /* bridge */ /* synthetic */ C1GB A00(C41681s6 c41681s6, C3d3 c3d3, Object obj) {
        C2Z4 c2z4 = (C2Z4) obj;
        boolean zA0V = C24750yX.A0V(c41681s6, c2z4);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        String str = c2z4.A01;
        Integer num = c2z4.A00;
        AbstractC93764aE.A0j(zA0V ? 1 : 0, fbUserSessionA09, str, num);
        C195589Kf c195589Kf = new C195589Kf();
        c195589Kf.A00 = fbUserSessionA09;
        c195589Kf.A01 = str;
        c195589Kf.A02 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195589Kf;
    }
}
