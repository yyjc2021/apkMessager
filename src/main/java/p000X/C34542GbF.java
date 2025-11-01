package p000X;

import android.content.Context;
import android.view.MenuItem;
import com.facebook.orca.R;
import java.util.Set;

/* renamed from: X.GbF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34542GbF implements InterfaceC44204Ksm {

    /* renamed from: $t */
    public final int f1808$t;
    public final Object A00;

    public C34542GbF(Object obj, int i) {
        this.f1808$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44204Ksm
    public boolean onMenuItemClick(MenuItem menuItem) {
        C34070G3g c34070G3g;
        int i = this.f1808$t;
        int itemId = menuItem.getItemId();
        if (i == 0) {
            if (itemId != R.id._name_removed__res_0x7f0b173a) {
                return true;
            }
            EVq eVq = (EVq) this.A00;
            eVq.A03.setVisibility(0);
            eVq.A03.onActionViewExpanded();
            eVq.A00.setVisible(false);
            eVq.A03.requestFocus();
            return true;
        }
        if (itemId != R.id._name_removed__res_0x7f0b004e) {
            return false;
        }
        C30606EVx c30606EVx = (C30606EVx) this.A00;
        GLL gll = c30606EVx.A05;
        if (gll != null) {
            boolean zA1W = C18O.A1W(gll.A07, FKO.A02);
            C34677GdV c34677GdV = gll.A06;
            if (zA1W) {
                Set set = gll.A0F;
                Set set2 = gll.A0G;
                C18O.A1K(set, 0, set2);
                for (Object obj : set) {
                    Set set3 = c34677GdV.A09;
                    if (set3.contains(obj)) {
                        set3.remove(obj);
                    } else {
                        c34677GdV.A08.add(obj);
                    }
                }
                for (Object obj2 : set2) {
                    Set set4 = c34677GdV.A08;
                    if (set4.contains(obj2)) {
                        set4.remove(obj2);
                    } else {
                        c34677GdV.A09.add(obj2);
                    }
                }
            } else {
                Set set5 = gll.A0D;
                Set set6 = gll.A0E;
                C18O.A1K(set5, 0, set6);
                for (Object obj3 : set5) {
                    Set set7 = c34677GdV.A07;
                    if (set7.contains(obj3)) {
                        set7.remove(obj3);
                    } else {
                        c34677GdV.A06.add(obj3);
                    }
                }
                for (Object obj4 : set6) {
                    Set set8 = c34677GdV.A06;
                    if (set8.contains(obj4)) {
                        set8.remove(obj4);
                    } else {
                        c34677GdV.A07.add(obj4);
                    }
                }
            }
            gll.A02();
            int iA00 = GLL.A00(gll);
            C30606EVx c30606EVx2 = gll.A0A;
            if (c30606EVx2.A00 < 10 || iA00 >= 10) {
                gll.A08.A00.finish();
            } else {
                Context context = c30606EVx2.getContext();
                if (context == null) {
                    throw AnonymousClass001.A0O();
                }
                C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
                c23061AwOA0b.A0P(AbstractC22360AkL.A0r(AbstractC93744aC.A05(c30606EVx2), iA00, R.plurals._name_removed__res_0x7f12008f));
                c23061AwOA0b.A05(2132027625);
                GUS.A02(c23061AwOA0b, gll, 54, 2132027310);
                c23061AwOA0b.A0B(null, 2132027313);
                c23061AwOA0b.A0K(false);
                c23061AwOA0b.A03();
            }
        }
        MenuItem menuItem2 = c30606EVx.A01;
        if (menuItem2 != null) {
            menuItem2.setEnabled(false);
        }
        if (!FRV.A01 || (c34070G3g = FRV.A00) == null) {
            return true;
        }
        FRV.A01 = false;
        AbstractC36680HbT.A00(c34070G3g.A01, C44871L9k.A01, ((C32996Fgv) C273418w.A0D(c34070G3g.A00)).A01(c34070G3g.A04) ? c34070G3g.A03 : c34070G3g.A02);
        return true;
    }
}
