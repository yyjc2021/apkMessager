package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes8.dex */
public abstract class JB8 {
    public int A00() {
        return this instanceof C37878HzU ? ((C37878HzU) this).A00 : this instanceof C37877HzT ? ((C37877HzT) this).A00 : ((C37879HzV) this).A00;
    }

    public int A01() {
        return this instanceof C37878HzU ? C01932._name_removed__res_0x7f1e039b : this instanceof C37877HzT ? C01932._name_removed__res_0x7f1e01b7 : C01932._name_removed__res_0x7f1e0099;
    }

    public void A02(C44C c44c, int i) {
        InterfaceC162197iL interfaceC162197iLA01;
        C53F c53fA0G;
        if (this instanceof C37878HzU) {
            return;
        }
        if (!(this instanceof C37877HzT)) {
            C37879HzV c37879HzV = (C37879HzV) this;
            View viewFindViewById = c44c.A0I.findViewById(R.id._name_removed__res_0x7f0b1564);
            viewFindViewById.setContentDescription(c37879HzV.A02.A05.A01);
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC42234Jzr(i, 1, c37879HzV));
            viewFindViewById.setOnLongClickListener(new K0M(c37879HzV, i));
            ViewOnTouchListenerC42255K0m.A00(viewFindViewById, c37879HzV, 11);
            J0T j0t = c37879HzV.A06;
            if (j0t instanceof C39055IfR) {
                interfaceC162197iLA01 = C5LL.A01(((C39055IfR) j0t).A00, null);
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A0J = true;
                c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
            } else {
                if (!(j0t instanceof C39056IfS)) {
                    throw C18N.A16();
                }
                interfaceC162197iLA01 = C5LL.A01(((C39056IfS) j0t).A00, null);
                c53fA0G = C53F.A0P;
            }
            AbstractC1286864n.A04(viewFindViewById, c37879HzV.A03, c53fA0G, interfaceC162197iLA01, C37879HzV.A07);
            return;
        }
        C37877HzT c37877HzT = (C37877HzT) this;
        View view = c44c.A0I;
        LithoView lithoViewA0R = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b073e);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(view.getContext());
        C1GB c1gbA2N = c37877HzT.A02;
        if (c1gbA2N == null) {
            IJZ ijzA05 = C38698IVn.A05(c41681s6A0L);
            FbUserSession fbUserSession = c37877HzT.A01;
            C38698IVn c38698IVn = ijzA05.A01;
            c38698IVn.A00 = fbUserSession;
            ijzA05.A02.set(0);
            c38698IVn.A03 = EnumC39946IxT.A03;
            c38698IVn.A02 = C42670KGo.A00;
            c38698IVn.A01 = c37877HzT.A03;
            c38698IVn.A04 = Boolean.valueOf(c37877HzT.A04);
            c1gbA2N = ijzA05.A2N();
            c37877HzT.A02 = c1gbA2N;
            if (c1gbA2N == null) {
                return;
            }
        }
        lithoViewA0R.A10(c1gbA2N);
    }

    public boolean A03() {
        return (this instanceof C37878HzU) || (this instanceof C37877HzT);
    }

    public boolean A04(JB8 jb8) {
        Object obj;
        Object obj2;
        if (this instanceof C37878HzU) {
            return jb8 instanceof C37878HzU;
        }
        if (this instanceof C37877HzT) {
            C37877HzT c37877HzT = (C37877HzT) this;
            if (!(jb8 instanceof C37877HzT)) {
                return false;
            }
            obj = c37877HzT.A03;
            obj2 = ((C37877HzT) jb8).A03;
        } else {
            C37879HzV c37879HzV = (C37879HzV) this;
            if (!(jb8 instanceof C37879HzV)) {
                return false;
            }
            C22641Ap3 c22641Ap3 = ((C37879HzV) jb8).A02;
            Uri uri = c22641Ap3.A02;
            C22641Ap3 c22641Ap32 = c37879HzV.A02;
            if (!C24750yX.areEqual(uri, c22641Ap32.A02) || !C24750yX.areEqual(c22641Ap3.A03, c22641Ap32.A03)) {
                return false;
            }
            obj = c22641Ap3.A01;
            obj2 = c22641Ap32.A01;
        }
        return C24750yX.areEqual(obj, obj2);
    }

    public boolean A05(JB8 jb8) {
        if (this instanceof C37878HzU) {
            return jb8 instanceof C37878HzU;
        }
        if (this instanceof C37877HzT) {
            return jb8 instanceof C37877HzT;
        }
        return (jb8 instanceof C37879HzV) && C24750yX.areEqual(((C37879HzV) jb8).A02.A05.A02, ((C37879HzV) this).A02.A05.A02);
    }
}
