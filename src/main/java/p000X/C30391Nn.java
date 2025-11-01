package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Nn */
/* loaded from: classes2.dex */
public final class C30391Nn implements C4BJ {
    public final C273418w A00 = C273518x.A00(65648);
    public final ViewerContext A01;
    public final User A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public C30391Nn() {
        Integer num = C0RG.A00;
        this.A05 = A03(num);
        this.A02 = A00(this, num);
        this.A04 = ((C4BJ) this.A00.A00.get()).BLl();
        this.A03 = ((C4BJ) this.A00.A00.get()).BLk();
        this.A01 = ((C4BJ) this.A00.A00.get()).BLm();
        this.A06 = ((C4BJ) this.A00.A00.get()).BZ1();
    }

    public static final User A00(C30391Nn c30391Nn, Integer num) {
        C24750yX.A0G(num, 0);
        if (num.intValue() == 0) {
            return ((C4BJ) c30391Nn.A00.A00.get()).Awz();
        }
        throw C18N.A16();
    }

    public static final List A01(C30391Nn c30391Nn) {
        Integer[] numArrA00 = C0RG.A00(1);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Integer num : numArrA00) {
            User userA00 = A00(c30391Nn, num);
            if (userA00 != null) {
                arrayListA0t.add(userA00);
            }
        }
        return arrayListA0t;
    }

    public final boolean A02(User user) {
        C24750yX.A0G(user, 0);
        List listA01 = A01(this);
        if (!(listA01 instanceof Collection) || !listA01.isEmpty()) {
            Iterator it = listA01.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(C18N.A0Z(it).A17, user.A17)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean A03(Integer num) {
        C24750yX.A0G(num, 0);
        return ((C4BJ) this.A00.A00.get()).BYw();
    }

    @Override // p000X.C4BJ
    public User Awz() {
        return this.A02;
    }

    @Override // p000X.InterfaceC89084Dk
    public ViewerContext Ax1() {
        C24750yX.A0G(C0RG.A00, 0);
        return ((InterfaceC89084Dk) C273418w.A0D(this.A00)).Ax1();
    }

    @Override // p000X.C4BJ
    public String BLk() {
        return this.A03;
    }

    @Override // p000X.C4BJ
    public String BLl() {
        return this.A04;
    }

    @Override // p000X.C4BJ
    public ViewerContext BLm() {
        return this.A01;
    }

    @Override // p000X.C4BJ
    public boolean BYw() {
        return this.A05;
    }

    @Override // p000X.C4BJ
    public ListenableFuture BYx() {
        return ((C4BJ) C273418w.A0D(this.A00)).BYx();
    }

    @Override // p000X.C4BJ
    public boolean BZ1() {
        return this.A06;
    }
}
