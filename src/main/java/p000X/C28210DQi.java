package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.users.username.EditUsernameActivity;
import com.facebook.orca.R;

/* renamed from: X.DQi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28210DQi implements InterfaceC36322HNx {

    /* renamed from: $t */
    public final int f1274$t;
    public final Object A00;
    public final Object A01;

    public C28210DQi(Object obj, Object obj2, int i) {
        this.f1274$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36322HNx
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) throws NumberFormatException {
        if (this.f1274$t != 0) {
            C24750yX.A0G(interfaceC36411HRl, 0);
            CVU cvu = (CVU) this.A01;
            int iAs9 = interfaceC36411HRl.As9();
            if (iAs9 != 2132029702) {
                if (iAs9 == 2132029694) {
                    Context context = cvu.A00;
                    C273418w.A0G(cvu.A04);
                    AbstractC18000lS.A02(context, C24750yX.A03(AbstractC22364AkP.A07().appendPath(C27825D8f.A00()).build()), null);
                    return;
                }
                return;
            }
            ((C48396N2n) C273418w.A0D(cvu.A03)).A00();
            Context context2 = cvu.A00;
            Integer num = C0RG.A00;
            C24750yX.A0G(context2, 0);
            C24750yX.A0G(num, 1);
            Intent intentA0E = C18N.A0E(context2, EditUsernameActivity.class);
            intentA0E.putExtra("entrypoint", AbstractC26481CeG.A00(num));
            AbstractC22359AkK.A16(context2, intentA0E);
            D5Q d5q = cvu.A05;
            if (d5q != null) {
                d5q.A01();
            }
            cvu.A05 = null;
            return;
        }
        C24750yX.A0G(interfaceC36411HRl, 0);
        KCP kcp = (KCP) this.A01;
        Object obj = this.A00;
        int iAs92 = interfaceC36411HRl.As9();
        if (iAs92 == R.id._name_removed__res_0x7f0b12df) {
            C22470AmA c22470AmAA0Y = AbstractC22357AkI.A0Y(kcp.A07);
            ThreadKey threadKey = kcp.A0D;
            SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs = kcp.A0B;
            long j = sharedAlbumMediaViewerArgs.A00;
            long j2 = Long.parseLong(C18N.A0w(sharedAlbumMediaViewerArgs.A02, kcp.A00));
            C24750yX.A0G(threadKey, 1);
            C22470AmA.A06(EnumC26024CNy.MEDIA_VIEWER, threadKey, c22470AmAA0Y, "button_remove", "click", AbstractC22360AkL.A0u(j2), j);
            InterfaceC44613KzX interfaceC44613KzX = kcp.A0C;
            if (interfaceC44613KzX != null) {
                interfaceC44613KzX.BQk(C29691Dwk.A01(kcp, obj, 15), kcp.A00);
            }
        } else if (iAs92 == R.id._name_removed__res_0x7f0b12ef) {
            C22470AmA c22470AmAA0Y2 = AbstractC22357AkI.A0Y(kcp.A07);
            ThreadKey threadKey2 = kcp.A0D;
            SharedAlbumMediaViewerArgs sharedAlbumMediaViewerArgs2 = kcp.A0B;
            long j3 = sharedAlbumMediaViewerArgs2.A00;
            long j4 = Long.parseLong(C18N.A0w(sharedAlbumMediaViewerArgs2.A02, kcp.A00));
            C24750yX.A0G(threadKey2, 0);
            C22470AmA.A06(EnumC26024CNy.MEDIA_VIEWER, threadKey2, c22470AmAA0Y2, "button_report", "click", AbstractC22360AkL.A0u(j4), j3);
            InterfaceC44613KzX interfaceC44613KzX2 = kcp.A0C;
            if (interfaceC44613KzX2 != null) {
                interfaceC44613KzX2.BQl(kcp.A00);
            }
        }
        kcp.BjI();
    }
}
