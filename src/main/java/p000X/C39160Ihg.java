package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.BitSet;

/* renamed from: X.Ihg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39160Ihg extends HZL {
    public int A00;
    public C56521SCc A01;
    public C41681s6 A02;
    public LithoView A03;

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "sotto";
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        AbstractC93754aD.A17(this.A03);
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        if (l6q != null) {
            l6q.D0L(EnumC105054wK.A2A, false);
        }
        this.A00 = Integer.MIN_VALUE;
    }

    @Override // p000X.HZL, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        LithoView lithoView;
        C24750yX.A0G(c6j9, 0);
        ((HZL) this).A00 = c6j9;
        A0m();
        if (((HZL) this).A01 && z && this.A03 != null) {
            C56521SCc c56521SCcA00 = AbstractC41117JcQ.A00(c6j9);
            this.A01 = c56521SCcA00;
            if (c56521SCcA00 != null) {
                FbUserSession fbUserSession = c6j9.A01;
                C24750yX.A0B(fbUserSession);
                int iA0I = AbstractC36435HSq.A0I(getResources());
                if (((AbstractC36482HUz) this).A07 == null || (lithoView = this.A03) == null || iA0I == this.A00) {
                    return;
                }
                this.A00 = iA0I;
                C56521SCc c56521SCc = this.A01;
                if (c56521SCc == null || !AbstractC41117JcQ.A01(c56521SCc)) {
                    return;
                }
                L6Q l6q = ((AbstractC36482HUz) this).A08;
                if (l6q != null) {
                    l6q.D0L(EnumC105054wK.A2A, true);
                }
                C41681s6 c41681s6 = this.A02;
                IJ1 ij1A05 = C38665IUg.A05(c41681s6);
                C38665IUg c38665IUg = ij1A05.A01;
                c38665IUg.A00 = fbUserSession;
                BitSet bitSet = ij1A05.A02;
                bitSet.set(0);
                c38665IUg.A01 = c56521SCc;
                bitSet.set(2);
                c38665IUg.A02 = ((AbstractC36482HUz) this).A08;
                bitSet.set(1);
                AbstractC88894Cm.A03(bitSet, ij1A05.A03);
                ij1A05.A0D();
                C38665IUg c38665IUg2 = ij1A05.A01;
                C24750yX.A0C(c38665IUg2);
                if (C18N.A1X(C1CO.A08(), 36311161054104468L)) {
                    ComponentTree componentTree = lithoView.A00;
                    if (componentTree == null) {
                        AbstractC165627oS.A1J(ComponentTree.A01(c38665IUg2, c41681s6), lithoView, false);
                    } else {
                        componentTree.A0L(c38665IUg2);
                    }
                } else {
                    lithoView.A11(c38665IUg2);
                }
                lithoView.setZ(3.0f);
                lithoView.setVisibility(0);
            }
        }
    }
}
