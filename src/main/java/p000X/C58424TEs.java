package p000X;

import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;
import java.util.Set;

/* renamed from: X.TEs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58424TEs {
    public boolean A00;
    public boolean A01;
    public final /* synthetic */ TRr A02;

    public C58424TEs(TRr tRr) {
        this.A02 = tRr;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341890808553348L);
        this.A01 = zA1X;
        if (zA1X) {
            return;
        }
        C58343TAr c58343TAr = new C58343TAr(this);
        AbstractC58294T8f.A01.add(c58343TAr);
        c58343TAr.A00.A00 = AbstractC58294T8f.A00;
    }

    public Set A00() {
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction;
        int iOrdinal;
        TRr tRr = this.A02;
        C22560Anf c22560AnfA00 = TRr.A00(tRr);
        if (c22560AnfA00 == null || (homeDrawerSwipeStateController$DrawerSwipeAction = c22560AnfA00.A0C.A03) == null || (iOrdinal = homeDrawerSwipeStateController$DrawerSwipeAction.ordinal()) == 0) {
            return tRr.A05.A01;
        }
        if (iOrdinal == 1) {
            return tRr.A05.A00;
        }
        throw C18N.A16();
    }
}
