package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EvA */
/* loaded from: classes7.dex */
public final class C31883EvA extends C1H4 {
    public FbUserSession A00;
    public ImmutableList A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2Sd c2SdA05 = C2SV.A05(c41681s6A0N);
        AbstractC22358AkJ.A1L(new C2SW(), new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false), c2SdA05);
        AbstractC22352AkD.A1I(c41681s6A0N);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = this.A00;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) this.A01);
        if (immutableListM411of != null) {
            if (c25590Bz4.A01.isEmpty()) {
                c25590Bz4.A01 = immutableListM411of;
            } else {
                c25590Bz4.A01.addAll(immutableListM411of);
            }
        }
        c2SdA05.A2W(c25590Bz4);
        c2SdA05.A2a(true);
        c2SdA05.A01.A0d = false;
        c2SdA05.A2V(new C49332Fj(new C29707Dx0(33, c479229a, this)));
        c2SdA05.A0M();
        return c2SdA05.A2N();
    }
}
