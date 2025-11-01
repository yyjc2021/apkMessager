package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class AEU implements InterfaceC163787l1, InterfaceC163777l0, InterfaceC183898l1 {
    public C181488gO A00;
    public final Deque A01 = new ArrayDeque();
    public final Map A02 = AnonymousClass001.A0w();

    public void A01(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(jo0, 1);
        this.A00 = c181488gO;
        InterfaceC22304AjR interfaceC22304AjR = c181488gO.A03.A09;
        if (interfaceC22304AjR == null) {
            throw AnonymousClass001.A0O();
        }
        A04(fbUserSession, interfaceC187048r6, interfaceC22304AjR, jo0, interfaceC187018r0);
    }

    public void A02(FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, JO0 jo0) {
    }

    public JO0 A03(ViewGroup viewGroup) {
        return this instanceof C9SH ? new C9SF(new C39222Ijf(((C9SH) this).A00)) : new C9SE(new C39222Ijf(((C9SG) this).A00));
    }

    public void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        String strA0k;
        I8V i8vBHs;
        boolean booleanValue;
        if (this instanceof C9SH) {
            AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
            C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
            strA0k = null;
            if (c118265hNBG0 != null && (i8vBHs = c118265hNBG0.BHs()) != null) {
                HT4 ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, 213529792, 2145568369);
                if (ht4A0J != null) {
                    ht4A0J.A0t(3556653);
                }
                HT4 ht4A0J2 = C18N.A0J(i8vBHs, C58462jc.class, -1402760092, 98767912);
                if (ht4A0J2 != null) {
                    strA0k = ht4A0J2.A0k();
                }
                booleanValue = i8vBHs.getBooleanValue(-1686479426);
            }
            booleanValue = false;
        } else {
            if (!(this instanceof C9SG)) {
                return;
            }
            AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
            C118265hN c118265hNBG02 = interfaceC22304AjR.BG0();
            strA0k = null;
            if (c118265hNBG02 != null && (i8vBHs = c118265hNBG02.BHs()) != null) {
                HT4 ht4A0J3 = C18N.A0J(i8vBHs, C58462jc.class, 213529792, 2145568369);
                if (ht4A0J3 != null) {
                    ht4A0J3.A0t(3556653);
                }
                HT4 ht4A0J4 = C18N.A0J(i8vBHs, C58462jc.class, -1402760092, 98767912);
                if (ht4A0J4 != null) {
                    strA0k = ht4A0J4.A0k();
                }
                booleanValue = i8vBHs.getBooleanValue(-1686479426);
            }
            booleanValue = false;
        }
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.socialgood.xmashare.FundraiserAttachmentView");
        ((C39222Ijf) view).A0F(fbUserSession, interfaceC187048r6, interfaceC22304AjR, strA0k, booleanValue);
    }

    @Override // p000X.InterfaceC163787l1
    public void ABx(View view, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0I(fbUserSession, view);
        C24750yX.A0G(interfaceC22305AjS, 3);
        JO0 jo0 = (JO0) this.A02.get(view);
        if (jo0 == null) {
            Object tag = view.getTag(R.id._name_removed__res_0x7f0b14a3);
            C24750yX.A0K(tag, "null cannot be cast to non-null type VH of com.facebook.messaging.xma.SimpleStyleRenderer");
            jo0 = (JO0) tag;
        }
        A02(fbUserSession, interfaceC22305AjS, jo0);
    }

    @Override // p000X.InterfaceC183898l1
    public void AC3(View view, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        AbstractC93754aD.A1K(fbUserSession, c181488gO);
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b14a3);
        C24750yX.A0K(tag, "null cannot be cast to non-null type VH of com.facebook.messaging.xma.SimpleStyleRenderer");
        A01(fbUserSession, interfaceC187048r6, c181488gO, (JO0) tag, interfaceC187018r0);
    }

    @Override // p000X.InterfaceC163777l0
    public void AFM() {
        this.A01.clear();
        this.A02.clear();
    }

    @Override // p000X.InterfaceC183898l1
    public View AMC(ViewGroup viewGroup) {
        JO0 jo0A03 = A03(viewGroup);
        View view = jo0A03.A00;
        view.setTag(R.id._name_removed__res_0x7f0b14a3, jo0A03);
        return view;
    }

    @Override // p000X.InterfaceC163787l1
    public View BGc(ViewGroup viewGroup) {
        Deque deque = this.A01;
        JO0 jo0A03 = deque.isEmpty() ? A03(viewGroup) : (JO0) deque.pop();
        Map map = this.A02;
        View view = jo0A03.A00;
        map.put(view, jo0A03);
        return view;
    }

    @Override // p000X.InterfaceC163777l0
    public void Csm(View view) {
        Object objRemove = this.A02.remove(view);
        if (objRemove != null) {
            this.A01.push(objRemove);
        } else {
            String strA0k = AbstractC10760Rg.A0k("Tried to return a view ", view.toString(), " that was not lent out by this StyleRenderer");
            C24750yX.A0C(strA0k);
            throw AnonymousClass001.A0P(strA0k);
        }
    }
}
