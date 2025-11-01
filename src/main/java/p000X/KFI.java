package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KFI implements InterfaceC44561Kyh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ J5F A01;
    public final /* synthetic */ C40972Ja1 A02;
    public final /* synthetic */ JQR A03;
    public final /* synthetic */ JQR A04;
    public final /* synthetic */ InterfaceC44560Kyg A05;

    public KFI(FbUserSession fbUserSession, J5F j5f, C40972Ja1 c40972Ja1, JQR jqr, JQR jqr2, InterfaceC44560Kyg interfaceC44560Kyg) {
        this.A01 = j5f;
        this.A00 = fbUserSession;
        this.A02 = c40972Ja1;
        this.A05 = interfaceC44560Kyg;
        this.A03 = jqr;
        this.A04 = jqr2;
    }

    @Override // p000X.InterfaceC44561Kyh
    public void BsC() {
        C46982MZc c46982MZc = this.A01.A02;
        FbUserSession fbUserSession = this.A00;
        C40972Ja1 c40972Ja1 = this.A02;
        c46982MZc.A01(this.A05.getContext(), fbUserSession, ML3.BUBBLE, c40972Ja1, C0RG.A01);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void BsP(Context context, I8B i8b) {
        this.A01.A02.A00(context, this.A00, i8b, null, this.A02, C0RG.A01);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void CMN() {
        J5F j5f = this.A01;
        C41884Jr5 c41884Jr5 = j5f.A01;
        C40972Ja1 c40972Ja1 = this.A02;
        if (c41884Jr5.A03(c40972Ja1)) {
            C46982MZc c46982MZc = j5f.A02;
            FbUserSession fbUserSession = this.A00;
            NvZ nvZ = c46982MZc.A04;
            String str = c40972Ja1.A0H;
            nvZ.A00(fbUserSession, new N2Z(c40972Ja1.A04, null, null, null, c40972Ja1.A0G, null, null, str, null, null, null, null, null), str);
            return;
        }
        j5f.A02.A01(this.A05.getContext(), this.A00, this.A03.A00, c40972Ja1, C0RG.A01);
    }

    @Override // p000X.InterfaceC44561Kyh
    public void CSU() {
        C46982MZc c46982MZc = this.A01.A02;
        FbUserSession fbUserSession = this.A00;
        C40972Ja1 c40972Ja1 = this.A02;
        c46982MZc.A01(this.A05.getContext(), fbUserSession, this.A04.A00, c40972Ja1, C0RG.A01);
    }
}
