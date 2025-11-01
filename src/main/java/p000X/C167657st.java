package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.7st, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167657st implements InterfaceC22181AhA {
    public final InterfaceC22181AhA[] A00;

    public C167657st(InterfaceC22181AhA... interfaceC22181AhAArr) {
        this.A00 = interfaceC22181AhAArr;
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        for (InterfaceC22181AhA interfaceC22181AhA : this.A00) {
            if (interfaceC22181AhA.BVO(interfaceC21908AcS)) {
                return interfaceC22181AhA.AX0(interfaceC21908AcS);
            }
        }
        return 0;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        for (InterfaceC22181AhA interfaceC22181AhA : this.A00) {
            if (interfaceC22181AhA.BVO(interfaceC21908AcS)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93764aE.A13(context, view, interfaceC21908AcS);
        for (InterfaceC22181AhA interfaceC22181AhA : this.A00) {
            if (interfaceC22181AhA.BVO(interfaceC21908AcS)) {
                interfaceC22181AhA.Bud(context, view, interfaceC21908AcS);
                return;
            }
        }
    }
}
