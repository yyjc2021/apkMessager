package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KFG implements InterfaceC44561Kyh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ J2I A01;
    public final /* synthetic */ C40972Ja1 A02;
    public final /* synthetic */ InterfaceC44560Kyg A03;

    public KFG(FbUserSession fbUserSession, J2I j2i, C40972Ja1 c40972Ja1, InterfaceC44560Kyg interfaceC44560Kyg) {
        this.A01 = j2i;
        this.A02 = c40972Ja1;
        this.A00 = fbUserSession;
        this.A03 = interfaceC44560Kyg;
    }

    @Override // p000X.InterfaceC44561Kyh
    public void BsC() {
        C40972Ja1 c40972Ja1 = this.A02;
        I8B i8b = c40972Ja1.A03;
        C46982MZc c46982MZc = this.A01.A00;
        FbUserSession fbUserSession = this.A00;
        if (i8b != null) {
            c46982MZc.A00(this.A03.getContext(), fbUserSession, i8b, null, c40972Ja1, C0RG.A0C);
            return;
        }
        c46982MZc.A01(this.A03.getContext(), fbUserSession, ML3.BUBBLE, c40972Ja1, C0RG.A0C);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void BsP(Context context, I8B i8b) {
        this.A01.A00.A00(context, this.A00, i8b, null, this.A02, C0RG.A0C);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void CMN() {
    }

    @Override // p000X.InterfaceC44561Kyh
    public void CSU() {
    }
}
