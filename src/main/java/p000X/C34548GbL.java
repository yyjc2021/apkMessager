package p000X;

import androidx.fragment.app.Fragment;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.GbL */
/* loaded from: classes7.dex */
public final class C34548GbL implements C0KA {

    /* renamed from: $t */
    public final int f1812$t;
    public final Object A00;
    public final Object A01;

    public C34548GbL(Object obj, Object obj2, int i) {
        this.f1812$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C0KA
    public final void Bpj(Fragment fragment, C0X0 c0x0) {
        Object objPrevious;
        switch (this.f1812$t) {
            case 0:
                C53942QjS c53942QjS = (C53942QjS) this.A00;
                C51529Ouo c51529Ouo = (C51529Ouo) this.A01;
                C24750yX.A0G(fragment, 3);
                ListIterator listIteratorA0z = AbstractC93744aC.A0z((List) c53942QjS.A05.getValue());
                while (true) {
                    if (listIteratorA0z.hasPrevious()) {
                        objPrevious = listIteratorA0z.previous();
                        if (C24750yX.areEqual(((C54193Qy1) objPrevious).A07, fragment.mTag)) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                C54193Qy1 c54193Qy1 = (C54193Qy1) objPrevious;
                if (c54193Qy1 != null) {
                    ECG.A1C(fragment, fragment.mViewLifecycleOwnerLiveData, new C55045RYi(0, fragment, c54193Qy1, c51529Ouo), 0);
                    fragment.getLifecycle().addObserver(c51529Ouo.A03);
                    c51529Ouo.A08(fragment, c54193Qy1, c53942QjS);
                    return;
                }
                return;
            case 1:
                EGJ egj = (EGJ) this.A00;
                ((HRJ) egj.A1P.get()).A5R((InterfaceC36291HMr) this.A01);
                c0x0 = egj.getChildFragmentManager();
                break;
            default:
                C24750yX.A0G(c0x0, 0);
                ((HRJ) this.A01).A5R((C35162Glc) this.A00);
                break;
        }
        c0x0.A0Z.remove(this);
    }
}
