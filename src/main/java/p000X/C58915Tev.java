package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.fragment.HomeDrawerSwipeStateController$DrawerSwipeAction;
import com.facebook.messaging.navigation.home.drawer.model.AiHomeDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: X.Tev, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58915Tev implements InterfaceC36388HQn, C4ZV, InterfaceC36333HOi {
    public ViewGroup A00;
    public FbUserSession A01;
    public TBH A02;
    public TGP A03;
    public Set A04;
    public C0K4 A05;
    public float A06;
    public float A07;

    private final void A00(int i) {
        TGP tgp = this.A03;
        ViewGroup viewGroup = this.A00;
        if (viewGroup == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        tgp.A01(viewGroup, i);
        this.A00 = null;
    }

    @Override // p000X.C4ZV
    public Set BHx() {
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    @Override // p000X.InterfaceC36333HOi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bc1(float f, float f2) {
        HomeDrawerSwipeStateController$DrawerSwipeAction homeDrawerSwipeStateController$DrawerSwipeAction;
        View viewA0h;
        DrawerFolderKey drawerFolderKeyAhe;
        C58424TEs c58424TEs = this.A02.A00.A01;
        boolean z = false;
        if (c58424TEs != null) {
            boolean z2 = c58424TEs.A01 ? AbstractC58294T8f.A00 : c58424TEs.A00;
            TRr tRr = c58424TEs.A02;
            C22560Anf c22560AnfA00 = TRr.A00(tRr);
            if (c22560AnfA00 == null) {
                MSU msu = (MSU) C273418w.A0D(tRr.A04);
                C22560Anf c22560AnfA002 = TRr.A00(tRr);
                if (c22560AnfA002 == null || (homeDrawerSwipeStateController$DrawerSwipeAction = c22560AnfA002.A0C.A03) == null) {
                    homeDrawerSwipeStateController$DrawerSwipeAction = HomeDrawerSwipeStateController$DrawerSwipeAction.A03;
                }
                if (homeDrawerSwipeStateController$DrawerSwipeAction == HomeDrawerSwipeStateController$DrawerSwipeAction.A02) {
                    if (z2) {
                        z = true;
                    }
                } else if (((C8B4) C273418w.A0D(msu.A01)).A01 && (viewA0h = AbstractC36435HSq.A0h(((C8B4) C273418w.A0D(msu.A01)).A00)) != null && viewA0h.isShown()) {
                    viewA0h.getLocationInWindow((int[]) msu.A02.getValue());
                    int[] iArr = (int[]) msu.A02.getValue();
                    C24750yX.A0G(iArr, 0);
                    int length = iArr.length;
                    if (length == 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    float f3 = iArr[length - 1];
                    float fA05 = AbstractC36435HSq.A05(viewA0h) + f3;
                    if (f3 > f2 || f2 > fA05) {
                    }
                    z = true;
                } else if (f < 75.0f) {
                }
            } else {
                if (!c22560AnfA00.A03) {
                    C4CP c4cp = ((AbstractC140106h3) c22560AnfA00).A0A;
                    if (c4cp == null || (drawerFolderKeyAhe = c4cp.Ahe()) == null) {
                        drawerFolderKeyAhe = AbstractC140106h3.A0U;
                    }
                    if ((drawerFolderKeyAhe instanceof AiHomeDrawerFolderKey) || !(c22560AnfA00.A0C.A04 instanceof COE)) {
                    }
                }
                z = true;
            }
        }
        return !z;
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1v() {
        A00(0);
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1w() {
        A00(0);
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1x(Integer num, int i) {
        A00(i);
    }

    @Override // p000X.InterfaceC36388HQn
    public void C1y(Integer num, float f, float f2) {
        float f3 = this.A06 - this.A07;
        TGP tgp = this.A03;
        ViewGroup viewGroup = this.A00;
        if (viewGroup == null) {
            throw AnonymousClass001.A0L("Required value was null.");
        }
        tgp.A02(viewGroup, f3);
    }

    @Override // p000X.InterfaceC36388HQn
    public boolean C1z(Integer num, float f, float f2) throws Throwable {
        this.A07 = f;
        this.A03.A00();
        return true;
    }

    @Override // p000X.C4ZV
    public boolean C9m(MotionEvent motionEvent) {
        Set setA00;
        this.A06 = motionEvent.getRawX();
        if (motionEvent.getAction() == 0) {
            C58424TEs c58424TEs = this.A02.A00.A01;
            if (c58424TEs == null || (setA00 = c58424TEs.A00()) == null) {
                setA00 = C18170lm.A00;
            }
            D5I(setA00);
        }
        return C30288EGs.A01(motionEvent, (C30288EGs) this.A05.getValue());
    }

    @Override // p000X.C4ZV
    public boolean Cae(MotionEvent motionEvent, ViewGroup viewGroup) {
        this.A06 = motionEvent.getRawX();
        this.A00 = viewGroup;
        return C30288EGs.A02(motionEvent, (C30288EGs) this.A05.getValue());
    }

    @Override // p000X.C4ZV
    public void D5I(Set set) {
        Integer num;
        C24750yX.A0G(set, 0);
        if (!set.equals(this.A04)) {
            ((C30288EGs) this.A05.getValue()).A04 = 0;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                EnumC56753SUn enumC56753SUn = (EnumC56753SUn) it.next();
                C30288EGs c30288EGs = (C30288EGs) this.A05.getValue();
                int iOrdinal = enumC56753SUn.ordinal();
                if (iOrdinal == 0) {
                    num = C0RG.A0C;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    num = C0RG.A0N;
                }
                Integer num2 = new Integer[]{num}[0];
                if (num2 != null) {
                    c30288EGs.A04 = AbstractC30289EGt.A00(num2) | c30288EGs.A04;
                }
            }
        }
        this.A04 = set;
    }

    @Override // p000X.InterfaceC36333HOi
    public boolean D7z() {
        return false;
    }
}
