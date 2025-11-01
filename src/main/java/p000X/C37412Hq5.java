package p000X;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Hq5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37412Hq5 extends C0VN implements InterfaceC11400Ue {
    public boolean A00;
    public final View A01;
    public final InterfaceC44490KxX A02;
    public final /* synthetic */ KP3 A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37412Hq5(View view, InterfaceC44490KxX interfaceC44490KxX, KP3 kp3) {
        super(1);
        this.A03 = kp3;
        this.A01 = view;
        this.A02 = interfaceC44490KxX;
    }

    private final void A00(C0A1 c0a1) {
        C08290Eo c08290Eo = c0a1.A00;
        int i = c08290Eo.A0C(8).A00 - c08290Eo.A0C(2).A00;
        if (i < 0) {
            i = 0;
        }
        View view = this.A01;
        if (view.getPaddingBottom() != i) {
            view.setPadding(0, 0, 0, i);
        }
    }

    @Override // p000X.C0VN
    public C0A1 A01(C0A1 c0a1, List list) {
        C24750yX.A0I(c0a1, list);
        KP3 kp3 = this.A03;
        if (kp3.A08) {
            A00(c0a1);
            kp3.A07 = c0a1.A00.A0J(8);
        }
        Iterator itA00 = C36838He7.A00(kp3.A02);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).CMu(c0a1, list);
        }
        return c0a1;
    }

    @Override // p000X.C0VN
    public void A02(C0VM c0vm, C0VV c0vv) {
        InterfaceC44490KxX interfaceC44490KxX;
        C24750yX.A0G(c0vm, 1);
        KP3 kp3 = this.A03;
        if (kp3.A08 && (interfaceC44490KxX = this.A02) != null) {
            interfaceC44490KxX.CAv();
        }
        Iterator itA00 = C36838He7.A00(kp3.A02);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).CVm(c0vm, c0vv);
        }
    }

    @Override // p000X.C0VN
    public void A03(C0VV c0vv) {
        KP3 kp3 = this.A03;
        if (kp3.A08) {
            this.A01.post(new RunnableC42998KTy(kp3));
            InterfaceC44490KxX interfaceC44490KxX = this.A02;
            if (interfaceC44490KxX != null) {
                interfaceC44490KxX.CAu();
            }
        }
        Iterator itA00 = C36838He7.A00(kp3.A02);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).C2r(c0vv);
        }
        this.A00 = false;
    }

    @Override // p000X.C0VN
    public void A04(C0VV c0vv) {
        this.A00 = true;
        Iterator itA00 = C36838He7.A00(this.A03.A02);
        while (itA00.hasNext()) {
            ((InterfaceC44565Kyl) itA00.next()).CLg(c0vv);
        }
    }

    @Override // p000X.InterfaceC11400Ue
    public C0A1 BpV(View view, C0A1 c0a1) {
        C24750yX.A0I(view, c0a1);
        if (!this.A00 && this.A03.A08) {
            A00(c0a1);
        }
        C36837He6 c36837He6 = this.A03.A01;
        if (c36837He6 != null) {
            c36837He6.BpV(view, c0a1);
        }
        return c0a1;
    }
}
