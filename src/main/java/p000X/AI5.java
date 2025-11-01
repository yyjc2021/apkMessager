package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class AI5 implements InterfaceC22127AgD {
    public FbUserSession A00;
    public ThreadKey A01;
    public C2J8 A02;
    public InterfaceC90084Ig A03;
    public ImmutableList A04;
    public boolean A05;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, c6ba, interfaceC21908AcS, c209489xe);
        this.A02.A0t(this.A01, "message_long_press_meta_ai_l2_menu");
        C0X0 c0x0BjJ = this.A03.BjJ();
        if (c0x0BjJ != null) {
            C1518378o c1518378o = new C1518378o();
            c1518378o.A00 = c209489xe.A04;
            ImmutableList immutableList = this.A04;
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                C209489xe c209489xe2 = (C209489xe) it.next();
                GSX gsx = new GSX();
                gsx.A02 = c209489xe2.A06.ordinal();
                String str = c209489xe2.A08;
                if (str.length() == 0) {
                    gsx.A03 = c209489xe2.A04;
                } else {
                    gsx.A05 = str;
                }
                c1518378o.A03.add(new MenuDialogItem(gsx));
            }
            c1518378o.A04 = this.A05;
            MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
            menuDialogFragmentA06.A02 = new ACA(0, c41681s6, this, c6ba, interfaceC21908AcS);
            menuDialogFragmentA06.A1G(new C0A7(c0x0BjJ), "META_AI_L2_MENU_DIALOG_TAG", true);
            Iterator<E> it2 = immutableList.iterator();
            while (it2.hasNext()) {
                ((C209489xe) it2.next()).A05.CEq(this.A00, interfaceC21908AcS);
            }
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        this.A02.A0u(this.A01, "message_long_press_meta_ai_l2_menu");
    }
}
