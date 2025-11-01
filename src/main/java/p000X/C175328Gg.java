package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.8Gg */
/* loaded from: classes5.dex */
public final class C175328Gg implements InterfaceC22023AeL {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final List A04;

    public C175328Gg(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66876);
        this.A03 = C273318u.A00(66399);
        this.A01 = C273318u.A00(69391);
        this.A04 = new ArrayList();
    }

    public static final void A00(C175328Gg c175328Gg, boolean z) {
        H9M h9m;
        if (c175328Gg.A02()) {
            C273418w.A0G(c175328Gg.A01);
            FbUserSession fbUserSession = c175328Gg.A00;
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36313901248683967L)) {
                String str = ((FbUserSessionImpl) fbUserSession).A02;
                h9m = new H9M();
                h9m.used_avatars = z;
                h9m.__isset_bit_vector.set(0, true);
                h9m.userId = str;
            } else {
                h9m = new H9M();
                h9m.used_avatars = z;
                h9m.__isset_bit_vector.set(0, true);
            }
            ((C201009gD) C273418w.A0D(c175328Gg.A02)).A00(EnumC175938Jd.A06, ((C175928Jc) C273418w.A0D(c175328Gg.A03)).A00(h9m));
        }
    }

    public final synchronized void A01(InterfaceC21962AdL interfaceC21962AdL) {
        C24750yX.A0G(interfaceC21962AdL, 0);
        if (A02()) {
            this.A04.add(interfaceC21962AdL);
        }
    }

    public final boolean A02() {
        if (((C123985sb) this.A01.A00.get()).A03(this.A00)) {
            return C18N.A1V(C1DO.A0A, C1CO.A08(), 36316388029115454L);
        }
        return false;
    }

    @Override // p000X.InterfaceC22023AeL
    public synchronized void Bld(String str, byte[] bArr) {
        if (A02()) {
            try {
                AbstractC30253EFc abstractC30253EFcA00 = AbstractC33482FqL.A00(new C58952lF(), bArr);
                boolean zA16 = false;
                boolean zA162 = false;
                String strA0l = null;
                BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                abstractC30253EFcA00.A0o();
                while (true) {
                    C58942lE c58942lEA0h = abstractC30253EFcA00.A0h();
                    byte b = c58942lEA0h.A00;
                    if (b == 0) {
                        break;
                    }
                    short s = c58942lEA0h.A03;
                    if (s != 1) {
                        if (s != 2) {
                            if (s == 3 && b == 11) {
                                strA0l = abstractC30253EFcA00.A0l();
                            } else {
                                TIF.A00(abstractC30253EFcA00, b);
                            }
                        } else if (b == 2) {
                            zA16 = abstractC30253EFcA00.A16();
                            bitSetA1D.set(1, true);
                        } else {
                            TIF.A00(abstractC30253EFcA00, b);
                        }
                    } else if (b == 2) {
                        zA162 = abstractC30253EFcA00.A16();
                        bitSetA1D.set(0, true);
                    } else {
                        TIF.A00(abstractC30253EFcA00, b);
                    }
                }
                abstractC30253EFcA00.A0p();
                for (InterfaceC21962AdL interfaceC21962AdL : this.A04) {
                    String str2 = null;
                    if (C18N.A1V(C1DO.A0A, C273418w.A09(this.A01), 36313901248683967L)) {
                        str2 = strA0l;
                    }
                    interfaceC21962AdL.CJZ(str2, zA162, zA16);
                }
            } catch (C79233mE e) {
                C78343kV.A03.A02("EnteredAvatarsModeStateSyncMessageHandler", "Unable to deserialize entered avatars mode state update", e, C18N.A1Z());
            }
        }
    }
}
