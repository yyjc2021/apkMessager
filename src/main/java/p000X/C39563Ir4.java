package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;

/* renamed from: X.Ir4, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39563Ir4 extends AbstractC37452Hqt {
    public int A00;
    public Application A01;
    public EnumC40068Izi A02;
    public AnonymousClass473 A03;
    public C41916Jrg A04;
    public MEmuDataRepository A05;
    public C41907JrW A06;
    public MEmuNetworkService A07;
    public C40816JTr A08;
    public C40961JZq A09;
    public ImagineMEmuParams A0A;
    public String A0B;
    public String A0C;
    public C0K4 A0D;
    public InterfaceC60216UDy A0E;
    public InterfaceC880948m A0F;
    public InterfaceC880948m A0G;
    public InterfaceC880948m A0H;
    public InterfaceC880948m A0I;
    public C0WC A0J;
    public C0WC A0K;
    public C0WF A0L;
    public C0WF A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public InterfaceC880948m A0Q;

    public static final void A00(C39563Ir4 c39563Ir4) {
        String str;
        C40816JTr c40816JTr = c39563Ir4.A08;
        if (c40816JTr == null) {
            str = "bottomSheetConfigProvider";
        } else {
            C0WC c0wc = c40816JTr.A04;
            while (!c0wc.AH4(c0wc.getValue(), c40816JTr.A02)) {
            }
            C0WC c0wc2 = c39563Ir4.A0J;
            while (!c0wc2.AH4(c0wc2.getValue(), C41729Jma.A00)) {
            }
            C40961JZq c40961JZq = c39563Ir4.A09;
            if (c40961JZq != null) {
                c40961JZq.A02(KNY.A00);
                return;
            }
            str = "navigationManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A01(C39563Ir4 c39563Ir4) {
        C40961JZq c40961JZq = c39563Ir4.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        InterfaceC44177KsL interfaceC44177KsL = c40961JZq.A00;
        c39563Ir4.A02 = interfaceC44177KsL instanceof KNT ? EnumC40068Izi.DISMISS_CONSENT : interfaceC44177KsL instanceof KNV ? EnumC40068Izi.DISMISS_CAMERA : interfaceC44177KsL instanceof C42830KNb ? EnumC40068Izi.DISMISS_UPLOADING : interfaceC44177KsL instanceof C42829KNa ? EnumC40068Izi.DISMISS_MEMU_PREVIEW : interfaceC44177KsL instanceof KNW ? EnumC40068Izi.DISMISS_PHOTO_PICKER : c39563Ir4.A02;
    }

    public static final void A02(C39563Ir4 c39563Ir4, Long l) {
        InterfaceC880948m interfaceC880948m = c39563Ir4.A0Q;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        if (l != null) {
            c39563Ir4.A0Q = AbstractC42681u7.A02(null, AbstractC42501to.A00, new C36564HYr(l, c39563Ir4, (InterfaceC09350Kg) null, 2), ViewModelKt.getViewModelScope(c39563Ir4), 2);
            return;
        }
        C40961JZq c40961JZq = c39563Ir4.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        c40961JZq.A00();
    }

    public static final void A03(C39563Ir4 c39563Ir4, short s) {
        AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C22587Ao6(c39563Ir4, null, s, 13), AbstractC36435HSq.A1O(c39563Ir4), 2);
    }

    public static final void A04(C39563Ir4 c39563Ir4, boolean z) {
        C40961JZq c40961JZq = c39563Ir4.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        if (c40961JZq.A00 instanceof C42830KNb) {
            c39563Ir4.A06 = new C41907JrW(null, null, null, null, 7);
            AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C22438Alc(c39563Ir4, null, 22, z), AbstractC36435HSq.A1O(c39563Ir4), 2);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        InterfaceC880948m interfaceC880948m = this.A0H;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        InterfaceC880948m interfaceC880948m2 = this.A0G;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
    }
}
