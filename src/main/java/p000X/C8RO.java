package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.rsys.state.gen.State;

/* renamed from: X.8RO */
/* loaded from: classes5.dex */
public final class C8RO implements InterfaceC22105Afn {
    @Override // p000X.InterfaceC22105Afn
    public void BQY(FbUserSession fbUserSession, InterfaceC22266Aim interfaceC22266Aim, AbstractC186988qx abstractC186988qx, final C8BY c8by) {
        C24750yX.A0G(abstractC186988qx, 1);
        C24750yX.A0G(c8by, 2);
        if (interfaceC22266Aim != null) {
            InterfaceC881448s interfaceC881448s = State.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            Object objA05 = abstractC186988qx.A05(interfaceC881448s);
            if (objA05 == null) {
                throw AnonymousClass001.A0O();
            }
            int i = ((State) objA05).callState;
            if (i == 2 || i == 3) {
                InterfaceC881448s interfaceC881448s2 = CryptoE2eeModel.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                Object objA052 = abstractC186988qx.A05(interfaceC881448s2);
                if (objA052 == null) {
                    throw AnonymousClass001.A0O();
                }
                final CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) objA052;
                C24750yX.A0G(cryptoE2eeModel, 1);
                C8BY.A0Q(c8by, new Runnable() { // from class: X.8oe
                    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onE2eeModel$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8BY c8by2 = c8by;
                        CryptoE2eeModel cryptoE2eeModel2 = cryptoE2eeModel;
                        if (c8by2.A1W.A0N) {
                            C8BY.A0F(cryptoE2eeModel2, c8by2);
                        }
                    }
                });
            }
        }
    }

    @Override // p000X.InterfaceC22105Afn
    public void Bnk() {
    }
}
