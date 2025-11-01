package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import java.util.BitSet;

/* renamed from: X.EHj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30304EHj extends AbstractC30302EHh {
    public C1GB A00;
    public EH0 A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final EnumC143056mU A08;

    public C30304EHj(ViewGroup viewGroup, FbUserSession fbUserSession, C30300EHf c30300EHf, EnumC143056mU enumC143056mU) {
        super(viewGroup, c30300EHf, R.id._name_removed__res_0x7f0b1054);
        this.A05 = fbUserSession;
        this.A08 = enumC143056mU;
        this.A04 = AbstractC93734aB.A0B(viewGroup);
        this.A03 = true;
        this.A07 = C273318u.A00(147849);
        this.A06 = C273518x.A00(68586);
    }

    public static final void A00(FbUserSession fbUserSession, EH0 eh0, C30304EHj c30304EHj) {
        LithoView lithoView = (LithoView) ((AbstractC30302EHh) c30304EHj).A00;
        InterfaceC36408HRi interfaceC36408HRiA02 = c30304EHj.A02();
        C30300EHf c30300EHf = ((AbstractC30302EHh) c30304EHj).A05;
        C30281EGj c30281EGj = c30300EHf == null ? null : c30300EHf.A00;
        if (lithoView == null || interfaceC36408HRiA02 == null || c30281EGj == null || eh0 == null) {
            return;
        }
        Context context = c30304EHj.A04;
        EKQ ekq = (EKQ) C273318u.A05(context, 101152);
        EKP ekp = new EKP(lithoView.A0A, new EKO());
        EKO eko = ekp.A01;
        eko.A00 = fbUserSession;
        BitSet bitSet = ekp.A02;
        bitSet.set(4);
        eko.A01 = c30281EGj;
        bitSet.set(12);
        ekp.A0K();
        eko.A06 = eh0;
        bitSet.set(1);
        eko.A07 = interfaceC36408HRiA02;
        bitSet.set(11);
        eko.A04 = (C27501CwE) c30281EGj.A01(C27501CwE.class);
        bitSet.set(0);
        eko.A03 = (C33828FwT) c30281EGj.A01(C33828FwT.class);
        bitSet.set(8);
        bitSet.set(5);
        eko.A09 = new EKN(fbUserSession, c30300EHf);
        bitSet.set(3);
        eko.A08 = (C33194FlV) c30281EGj.A01(C33194FlV.class);
        bitSet.set(7);
        eko.A0B = AbstractC879047q.A00(context);
        bitSet.set(10);
        eko.A0A = new C33195FlW();
        bitSet.set(2);
        eko.A02 = ekq;
        bitSet.set(9);
        eko.A05 = c30304EHj.A08;
        bitSet.set(6);
        AbstractC165627oS.A1F(ekp, bitSet, ekp.A03, 13);
        C273418w.A0G(c30304EHj.A06);
        if (!C18N.A1X(C1CO.A08(), 36325549195614823L)) {
            lithoView.A10(eko);
            return;
        }
        if (!c30304EHj.A03) {
            if (c30304EHj.A02) {
                lithoView.A11(eko);
                return;
            } else {
                c30304EHj.A00 = eko;
                return;
            }
        }
        c30304EHj.A00 = eko;
        lithoView.A10(new C479929i());
        ComponentTree componentTree = lithoView.A00;
        C03G c03g = new C03G();
        C30368EKa c30368EKa = new C30368EKa(componentTree, c30304EHj, c03g);
        c03g.element = c30368EKa;
        if (componentTree != null) {
            componentTree.A0N(c30368EKa);
        }
        c30304EHj.A03 = false;
    }
}
