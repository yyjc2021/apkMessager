package p000X;

import android.animation.Animator;
import android.content.Context;
import com.facebook.orca.R;

/* renamed from: X.KFo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42645KFo implements InterfaceC89214Ea {
    public final /* synthetic */ C118825ig A00;
    public final /* synthetic */ HTZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;

    public C42645KFo(C118825ig c118825ig, HTZ htz, InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = c118825ig;
        this.A02 = interfaceC44543KyP;
        this.A01 = htz;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        C36585HZv c36585HZv = (C36585HZv) obj;
        C24750yX.A0G(c36585HZv, 1);
        C118825ig c118825ig = this.A00;
        String str = (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b025a);
        if (str != null) {
            InterfaceC44543KyP interfaceC44543KyP = this.A02;
            JIG.A00.put(str, new C36871Heg(AbstractC36765Hcv.A00(c118825ig, interfaceC44543KyP, this.A01.A0A), interfaceC44543KyP));
            c36585HZv.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC42267K0y(c36585HZv, c118825ig, str));
        }
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return false;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        Animator animator;
        String str = (String) this.A00.A01.get(R.id._name_removed__res_0x7f0b025a);
        if (str != null) {
            JIG.A00.remove(str);
            C40339JAi c40339JAiA00 = C36822Hdq.A00(str);
            if ((c40339JAiA00 == null && (c40339JAiA00 = (C40339JAi) C36822Hdq.A02.get(str)) == null) || (animator = c40339JAiA00.A00) == null) {
                return;
            }
            animator.cancel();
        }
    }
}
