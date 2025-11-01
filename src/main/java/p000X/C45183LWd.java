package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;

/* renamed from: X.LWd */
/* loaded from: classes9.dex */
public final class C45183LWd extends AbstractC90684La implements C4HL {
    public boolean A00;
    public final /* synthetic */ NQ2 A01;

    public C45183LWd(NQ2 nq2) {
        this.A01 = nq2;
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void C05(Fragment fragment) {
        NQ2 nq2 = this.A01;
        NQ2.A07(nq2);
        NQ2.A06(nq2);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CU0(Fragment fragment, boolean z, boolean z2) {
        Integer num;
        AbstractC120455m1 abstractC120455m1;
        ComponentTree componentTree;
        boolean z3 = this.A00;
        this.A00 = z;
        NQ2 nq2 = this.A01;
        LithoView lithoView = nq2.A09.A03;
        InterfaceC78153k7 interfaceC78153k7 = null;
        if (lithoView != null && (componentTree = lithoView.A00) != null) {
            interfaceC78153k7 = componentTree.A08;
        }
        if (z3) {
            if (z) {
                return;
            }
            NQ2.A02(fragment.requireContext());
            nq2.A06.get();
            C1BN.A0A();
            if (C18N.A1X(C1CO.A08(), 36311242662874053L) && ((abstractC120455m1 = nq2.A0A) == null || !Boolean.TRUE.equals(abstractC120455m1.A02(AbstractC93724aA.A00(720))))) {
                NQ2.A09(nq2, "set_user_visible_hint");
            }
            if (interfaceC78153k7 == null) {
                return;
            } else {
                num = C0RG.A01;
            }
        } else {
            if (!z) {
                return;
            }
            NQ2.A04(fragment.requireContext(), nq2);
            if (interfaceC78153k7 == null) {
                return;
            } else {
                num = C0RG.A00;
            }
        }
        NQ2.A08(nq2, num);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CVk(Fragment fragment) {
        NQ2 nq2 = this.A01;
        nq2.A0D();
        this.A00 = true;
        NQ2.A04(fragment.requireContext(), nq2);
    }

    @Override // p000X.AbstractC90684La, p000X.C4GK, p000X.C4HL
    public void CWv(Fragment fragment) {
        NQ2 nq2 = this.A01;
        nq2.A0B();
        NQ2.A09(nq2, "fragment_stop");
        this.A00 = false;
        NQ2.A02(fragment.requireContext());
    }
}
