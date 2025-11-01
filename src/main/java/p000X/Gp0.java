package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.MessengerGenericTincanMessage;
import com.facebook.push.constants.PushProperty;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gp0 implements InterfaceC162447ik {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        String strA0r;
        C24750yX.A0I(abstractC38141kx, pushProperty);
        if (C273418w.A0D(this.A03) != C02P.A0Q || (strA0r = AbstractC93754aD.A0r(abstractC38141kx, "target_uid")) == null) {
            return;
        }
        String strA0t = C18N.A0t(this.A00, 2132032734);
        MessengerGenericTincanMessage messengerGenericTincanMessage = new MessengerGenericTincanMessage(EnumC83273tb.A2Y, pushProperty);
        messengerGenericTincanMessage.A00 = strA0t;
        messengerGenericTincanMessage.A01 = strA0r;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((C45E) C273418w.A0D(this.A02)).BmB(messengerGenericTincanMessage);
    }
}
