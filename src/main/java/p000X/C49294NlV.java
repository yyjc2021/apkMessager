package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.NlV, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49294NlV implements InterfaceC93294Yp {
    public final C0M4 A00 = C271818c.A00(49268);
    public final C0M4 A01 = C271818c.A00(32877);
    public final C0M4 A02 = C271818c.A00(131157);

    @Override // p000X.InterfaceC93294Yp
    public void Bu4(FbUserSession fbUserSession, C1QO c1qo) {
        ImmutableSet immutableSetA08;
        L8V l8v = (L8V) this.A02.get();
        synchronized (l8v) {
            immutableSetA08 = ImmutableSet.A08(l8v.A00);
        }
        C4GG it = immutableSetA08.iterator();
        while (it.hasNext()) {
            InterfaceC50539OXn interfaceC50539OXn = (InterfaceC50539OXn) it.next();
            EnumC32161Yh enumC32161YhBDM = interfaceC50539OXn.BDM();
            if (((C83233tX) this.A01.get()).A05(enumC32161YhBDM)) {
                ((C5JA) this.A00.get()).A09(fbUserSession, interfaceC50539OXn.AdO(), enumC32161YhBDM);
            }
        }
    }
}
