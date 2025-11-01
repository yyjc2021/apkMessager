package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KFH implements InterfaceC44561Kyh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ J4Z A01;
    public final /* synthetic */ C40972Ja1 A02;
    public final /* synthetic */ JQR A03;
    public final /* synthetic */ InterfaceC44560Kyg A04;

    public KFH(FbUserSession fbUserSession, J4Z j4z, C40972Ja1 c40972Ja1, JQR jqr, InterfaceC44560Kyg interfaceC44560Kyg) {
        this.A01 = j4z;
        this.A00 = fbUserSession;
        this.A02 = c40972Ja1;
        this.A04 = interfaceC44560Kyg;
        this.A03 = jqr;
    }

    @Override // p000X.InterfaceC44561Kyh
    public void BsC() {
        C46982MZc c46982MZc = this.A01.A02;
        FbUserSession fbUserSession = this.A00;
        C40972Ja1 c40972Ja1 = this.A02;
        c46982MZc.A01(this.A04.getContext(), fbUserSession, ML3.BUBBLE, c40972Ja1, C0RG.A00);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void BsP(Context context, I8B i8b) {
        this.A01.A02.A00(context, this.A00, i8b, null, this.A02, C0RG.A00);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void CMN() {
        C46982MZc c46982MZc = this.A01.A02;
        FbUserSession fbUserSession = this.A00;
        C40972Ja1 c40972Ja1 = this.A02;
        c46982MZc.A01(this.A04.getContext(), fbUserSession, this.A03.A00, c40972Ja1, C0RG.A00);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void CSU() {
    }
}
