package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.staggeredgrid.HorizontalStaggeredLayoutManager;
import com.facebook.orca.R$dimen.C01882;
import redex.C$StoreFenceHelper;

/* renamed from: X.DUn */
/* loaded from: classes6.dex */
public final class C28319DUn implements InterfaceC90334Jk {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C25255BtB A02;

    public C28319DUn(FbUserSession fbUserSession, C25255BtB c25255BtB, int i) {
        this.A01 = fbUserSession;
        this.A00 = i;
        this.A02 = c25255BtB;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        int i = this.A00;
        C25255BtB c25255BtB = this.A02;
        boolean z = c25255BtB.A04;
        long j = c25255BtB.A00;
        C22542AnM c22542AnM = new C22542AnM(context);
        c22542AnM.A02 = z;
        c22542AnM.A00 = j;
        c22542AnM.A1G(new HorizontalStaggeredLayoutManager(context, new C51286OpT(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190004), context.getResources().getDimensionPixelSize(2132344832)), i, false, true));
        c22542AnM.A0w(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22542AnM;
    }
}
