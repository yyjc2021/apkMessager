package p000X;

import android.content.Context;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LER implements InterfaceC44569Kyp, DefaultLifecycleObserver {
    public static final NED A07 = new NED();
    public Context A00;
    public C48951Ndv A01;
    public C36768Hcy A02;
    public Integer A03;
    public List A04;
    public N04 A05;
    public Integer A06;

    public final void A00() {
        Integer num = this.A03;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            this.A03 = num2;
            if (num != C0RG.A00) {
                num2 = C0RG.A0C;
            }
            C36687Hba.A03.A06(this);
            N04 n04 = this.A05;
            if (n04 != null) {
                n04.A00(num2);
            } else {
                this.A06 = num2;
            }
        }
    }

    public final void A01(N04 n04) {
        this.A05 = n04;
        if (n04 != null) {
            Integer num = this.A06;
            this.A06 = null;
            if (num != null) {
                n04.A00(num);
            } else {
                A00();
            }
        }
    }

    public final void A02(Integer num) {
        InterfaceC44543KyP interfaceC44543KyP;
        C24750yX.A0G(num, 0);
        Integer num2 = this.A03;
        Integer num3 = C0RG.A01;
        if (num2 == num3) {
            this.A03 = C0RG.A0C;
            N04 n04 = this.A05;
            if (n04 == null || (interfaceC44543KyP = n04.A03) == null) {
                return;
            }
            HTZ htz = n04.A01;
            C118825ig c118825ig = n04.A00;
            String str = num == num3 ? "forward" : "back";
            C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
            c36443HSzA0Y.A04(c118825ig, 0);
            c36443HSzA0Y.A03(str);
            AbstractC22353AkE.A1S(htz, c118825ig, c36443HSzA0Y, interfaceC44543KyP);
        }
    }

    @Override // p000X.InterfaceC44569Kyp
    public void A7V(InterfaceC50443OSw interfaceC50443OSw) {
        this.A04.add(interfaceC50443OSw);
    }

    @Override // p000X.InterfaceC44569Kyp
    public Context AZ5() {
        return this.A00;
    }

    @Override // p000X.InterfaceC44569Kyp
    public C118825ig Abs() {
        C118825ig c118825igA02 = this.A02.A02();
        C24750yX.A0C(c118825igA02);
        return c118825igA02;
    }

    @Override // p000X.InterfaceC44569Kyp
    public Integer AgB() {
        InterfaceC50500OVr interfaceC50500OVr = this.A01.A02;
        if (interfaceC50500OVr != null) {
            return Integer.valueOf(interfaceC50500OVr.BC9());
        }
        return null;
    }

    @Override // p000X.InterfaceC44569Kyp
    public String BC8() {
        return this.A01.A07;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        Iterator it = this.A01.A08.iterator();
        while (it.hasNext()) {
            AbstractC42008Jth.A04(Integer.valueOf(C18P.A08(it)));
        }
        this.A02.A03();
        Iterator it2 = this.A04.iterator();
        while (it2.hasNext()) {
            ((InterfaceC50443OSw) it2.next()).CRd(this);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
    }
}
