package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;

/* renamed from: X.L8q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44854L8q implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f2658$t;
    public final Object A00;

    public C44854L8q(Object obj, int i) {
        this.f2658$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) throws RemoteException {
        int iA00;
        int i;
        switch (this.f2658$t) {
            case 0:
                iA00 = C0D8.A00(1383344113);
                C117305fL c117305fL = (C117305fL) this.A00;
                C28051Cd c28051Cd = C117305fL.A0D;
                c117305fL.A04 = false;
                c117305fL.A01();
                i = 1175016630;
                break;
            case 1:
                iA00 = C0D8.A00(1831698848);
                C117305fL c117305fL2 = (C117305fL) this.A00;
                C28051Cd c28051Cd2 = C117305fL.A0D;
                c117305fL2.A04 = true;
                AbstractC93754aD.A17(c117305fL2.A00);
                i = 1078744400;
                break;
            case 2:
                iA00 = C0D8.A00(1431472074);
                Message message = (Message) intent.getParcelableExtra(AbstractC93724aA.A00(191));
                if (message != null) {
                    ((C117425fX) this.A00).A03.execute(new OBZ(message, this));
                    i = -1714956805;
                    break;
                } else {
                    i = 1455828485;
                    break;
                }
            case 3:
                iA00 = C0D8.A00(501102514);
                C24750yX.A0G(context, 0);
                C09a.A00().A0B().A0I(context, AnonymousClass001.A08("com.facebook.messaging.stateupdate.SYS_ENTER"));
                i = -192367562;
                break;
            case 4:
                iA00 = C0D8.A00(-988283490);
                C24750yX.A0G(context, 0);
                C09a.A00().A0B().A0I(context, AnonymousClass001.A08("com.facebook.messaging.stateupdate.SYS_EXIT"));
                i = 1899154380;
                break;
            default:
                int iA002 = C0D8.A00(244190063);
                C104434us c104434us = (C104434us) this.A00;
                String str = c104434us.A09;
                if (str.equals(intent.getAction())) {
                    if (c104434us.A0E) {
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) ((FbUserSession) c104434us.A0D.get());
                        if (!fbUserSessionImpl.A04 && Objects.equal(fbUserSessionImpl.A00, intent.getStringExtra("__KEY_LOGGED_USER_ID__"))) {
                            Bundle bundleExtra = intent.getBundleExtra("peer_info");
                            if (bundleExtra == null) {
                                C18N.A0I(c104434us.A06).DBI("PeerProcessManager", AbstractC10760Rg.A0Z("Peer info bundle should be in the broadcast intent with action ", str));
                            } else {
                                try {
                                    C104454uu c104454uuA00 = C104454uu.A00(bundleExtra);
                                    C104454uu c104454uu = c104434us.A07;
                                    int i2 = c104454uuA00.A01;
                                    int i3 = c104454uu.A01;
                                    if (i2 != i3 && !c104434us.A0B.containsKey(Integer.valueOf(i2))) {
                                        Preconditions.checkNotNull(c104454uu.A00, "The mMessenger member should have been set in init()");
                                        android.os.Message messageObtain = android.os.Message.obtain((Handler) null, 0);
                                        Bundle bundleA0G = C18N.A0G();
                                        bundleA0G.putParcelable("key_messenger", c104454uu.A00);
                                        bundleA0G.putInt("key_pid", i3);
                                        bundleA0G.putString("key_process_name", c104454uu.A02.A00);
                                        messageObtain.setData(bundleA0G);
                                        try {
                                            c104454uuA00.A00.send(messageObtain);
                                            C104434us.A01(c104454uuA00, c104434us);
                                        } catch (RemoteException unused) {
                                        }
                                    }
                                } catch (IllegalArgumentException unused2) {
                                    C18N.A0I(c104434us.A06).DBI("PeerProcessManager", AbstractC10760Rg.A0k("Peer info bundle in the broadcast intent with action ", str, " was malformed"));
                                }
                            }
                        }
                    }
                }
                C0D8.A01(-581193301, iA002);
                return;
        }
        C0D8.A01(i, iA00);
    }
}
