package p000X;

import android.view.MenuItem;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import org.json.JSONException;

/* renamed from: X.DFo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27941DFo implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f1201$t;
    public final Object A00;

    public C27941DFo(Object obj, int i) {
        this.f1201$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) throws JSONException {
        C26909ClY c26909ClY;
        C34491e2 c34491e2;
        C34491e2 c34491e22;
        switch (this.f1201$t) {
            case 0:
                C24750yX.A0G(menuItem, 0);
                CIV civ = CIV.values()[menuItem.getItemId()];
                C24173BbW c24173BbW = (C24173BbW) this.A00;
                c24173BbW.A01.invoke(civ);
                AbstractC165617oR.A1Z(c24173BbW.A02, false);
                return true;
            case 1:
                if (menuItem.getItemId() == 0) {
                    C26909ClY c26909ClY2 = (C26909ClY) this.A00;
                    if (c26909ClY2 == null) {
                        return false;
                    }
                    DeletionFlowFragment deletionFlowFragment = c26909ClY2.A00;
                    AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "thread_list_select_all_click");
                    c34491e22 = deletionFlowFragment.A06;
                    if (c34491e22 != null) {
                        c34491e22.A1d();
                    }
                } else {
                    if (menuItem.getItemId() != 1 || (c26909ClY = (C26909ClY) this.A00) == null) {
                        return false;
                    }
                    DeletionFlowFragment deletionFlowFragment2 = c26909ClY.A00;
                    AbstractC93744aC.A0O(deletionFlowFragment2.A0B).flowMarkPoint(deletionFlowFragment2.A01, "thread_list_unselect_all_click");
                    c34491e2 = deletionFlowFragment2.A06;
                    if (c34491e2 != null) {
                        C37311jI c37311jI = c34491e2.A0S;
                        c37311jI.A02.clear();
                        C37311jI.A01(c37311jI);
                    }
                }
                return true;
            default:
                C27293Cs7 c27293Cs7 = (C27293Cs7) this.A00;
                if (c27293Cs7.A00 == null) {
                    return false;
                }
                if (menuItem.getItemId() == 0) {
                    C27028Cne c27028Cne = c27293Cs7.A00;
                    if (c27028Cne != null) {
                        C34491e2 c34491e23 = c27028Cne.A00.A05;
                        if (c34491e23 == null) {
                            return false;
                        }
                        c34491e23.A1Y();
                        return true;
                    }
                    C24750yX.A0O("listener");
                    throw C0RU.createAndThrow();
                }
                if (menuItem.getItemId() == 1) {
                    C27028Cne c27028Cne2 = c27293Cs7.A00;
                    if (c27028Cne2 != null) {
                        C34491e2 c34491e24 = c27028Cne2.A00.A05;
                        if (c34491e24 == null) {
                            return false;
                        }
                        c34491e24.A1b();
                        return true;
                    }
                } else if (menuItem.getItemId() == 2) {
                    C27028Cne c27028Cne3 = c27293Cs7.A00;
                    if (c27028Cne3 != null) {
                        MessageRequestsHomeFragment messageRequestsHomeFragment = c27028Cne3.A00;
                        MessageRequestsHomeFragment.A07(messageRequestsHomeFragment, 12);
                        c34491e22 = messageRequestsHomeFragment.A05;
                        if (c34491e22 == null) {
                            return false;
                        }
                        c34491e22.A1d();
                        return true;
                    }
                } else {
                    if (menuItem.getItemId() != 3) {
                        return false;
                    }
                    C27028Cne c27028Cne4 = c27293Cs7.A00;
                    if (c27028Cne4 != null) {
                        c34491e2 = c27028Cne4.A00.A05;
                        if (c34491e2 == null) {
                            return false;
                        }
                        C37311jI c37311jI2 = c34491e2.A0S;
                        c37311jI2.A02.clear();
                        C37311jI.A01(c37311jI2);
                        return true;
                    }
                }
                C24750yX.A0O("listener");
                throw C0RU.createAndThrow();
        }
    }
}
