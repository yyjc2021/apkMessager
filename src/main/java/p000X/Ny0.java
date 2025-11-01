package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes9.dex */
public final class Ny0 implements C46D {
    public final C0M4 A01 = C271818c.A00(49268);
    public final C0M4 A02 = C271818c.A00(32877);
    public final C0M4 A03 = C271818c.A00(131157);
    public final C0M4 A00 = C271818c.A00(67309);

    public static void A00(FbUserSession fbUserSession, Ny0 ny0, ImmutableSet immutableSet) {
        C4GG it = immutableSet.iterator();
        while (it.hasNext()) {
            InterfaceC50539OXn interfaceC50539OXn = (InterfaceC50539OXn) it.next();
            EnumC32161Yh enumC32161YhBDM = interfaceC50539OXn.BDM();
            if (((C83233tX) ny0.A02.get()).A05(enumC32161YhBDM)) {
                ((C5JA) ny0.A01.get()).A09(fbUserSession, interfaceC50539OXn.AdO(), enumC32161YhBDM);
            }
        }
    }

    @Override // p000X.C46D
    public void CcT(C1G8 c1g8, C1G8 c1g82, Integer num, String str) {
        ImmutableSet immutableSetA08;
        L8V l8v = (L8V) this.A03.get();
        synchronized (l8v) {
            immutableSetA08 = ImmutableSet.A08(l8v.A00);
        }
        FbUserSession fbUserSessionA01 = C1BN.A01();
        if (((C273618z) this.A00.get()).A04()) {
            A00(fbUserSessionA01, this, immutableSetA08);
        } else {
            new Thread(new RunnableC50134ODu(fbUserSessionA01, this, immutableSetA08), "FamilyDeviceIdChangedTokenRefresher").start();
        }
    }
}
