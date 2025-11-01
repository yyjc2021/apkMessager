package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.AHy, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21342AHy implements InterfaceC22127AgD {
    public C4H5 A00;
    public InterfaceC90084Ig A01;
    public ImmutableList A02;
    public boolean A03;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, c6ba, interfaceC21908AcS, c209489xe);
        AbstractC165607oQ.A1U(C9ZB.A0c, this.A00, ((C131016Ek) interfaceC21908AcS).A00);
        C0X0 c0x0BjJ = this.A01.BjJ();
        if (c0x0BjJ != null) {
            C1518378o c1518378o = new C1518378o();
            c1518378o.A00 = c209489xe.A04;
            Iterator<E> it = this.A02.iterator();
            while (it.hasNext()) {
                C209489xe c209489xe2 = (C209489xe) it.next();
                GSX gsx = new GSX();
                gsx.A02 = c209489xe2.A06.ordinal();
                C1518378o.A00(gsx, c1518378o, c209489xe2.A04);
            }
            c1518378o.A04 = this.A03;
            MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
            menuDialogFragmentA06.A02 = new ACA(1, c41681s6, this, c6ba, interfaceC21908AcS);
            menuDialogFragmentA06.A1G(new C0A7(c0x0BjJ), "MORE_ACTION_DRAWER_MENU_DIALOG_TAG", true);
            FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
            Iterator<E> it2 = this.A02.iterator();
            while (it2.hasNext()) {
                ((C209489xe) it2.next()).A05.CEq(fbUserSessionA09, interfaceC21908AcS);
            }
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
