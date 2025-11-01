package p000X;

import com.facebook.browser.lite.extensions.autofill.model.AutofillSettings;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L9K implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2664$t;
    public final Object A00;

    public L9K(Object obj, int i) {
        this.f2664$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) throws Exception {
        InterfaceC50812Oeg interfaceC50812OegAaV;
        Object next;
        Object next2;
        int iAg6;
        boolean z;
        InterfaceC50674OcS interfaceC50674OcSAaa;
        InterfaceC50676OcU interfaceC50676OcUAaX;
        InterfaceC50678OcW interfaceC50678OcWAaZ;
        InterfaceC50680OcY interfaceC50680OcYAaW;
        HT4 ht4A0J;
        HT4 ht4;
        HT4 ht4A0F;
        HT4 ht4A0J2;
        Enum enumA0h;
        InterfaceC50783OeD interfaceC50783OeDAaY;
        switch (this.f2664$t) {
            case 0:
                String strA03 = "";
                if (interfaceC50532OXf != null && (ht4 = (HT4) interfaceC50532OXf.BAr()) != null && (ht4A0F = AbstractC165607oQ.A0F(ht4, C45508Lf5.class, 337066404)) != null && (ht4A0J2 = C18N.A0J(ht4A0F, C45507Lf4.class, 2103389828, -1746719925)) != null && (enumA0h = ht4A0J2.A0h(MIT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -922565263)) != null) {
                    strA03 = C24750yX.A03(enumA0h);
                }
                AbstractC22352AkD.A1V(this.A00, strA03);
                break;
            case 1:
                InterfaceC50671OcP interfaceC50671OcP = (InterfaceC50671OcP) interfaceC50532OXf.BAr();
                if (interfaceC50671OcP != null && (interfaceC50812OegAaV = interfaceC50671OcP.AaV()) != null) {
                    LA4 la4 = (LA4) this.A00;
                    Iterator<E> it = interfaceC50812OegAaV.Aac().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((InterfaceC50781OeB) next).Aab() == C5UZ.CONTACT_AUTOFILL) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    InterfaceC50781OeB interfaceC50781OeB = (InterfaceC50781OeB) next;
                    InterfaceC50811Oef interfaceC50811OefBDR = interfaceC50781OeB != null ? interfaceC50781OeB.BDR() : null;
                    Iterator<E> it2 = interfaceC50812OegAaV.Aac().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (((InterfaceC50781OeB) next2).Aab() == C5UZ.PAYMENT_AUTOFILL) {
                            }
                        } else {
                            next2 = null;
                        }
                    }
                    InterfaceC50781OeB interfaceC50781OeB2 = (InterfaceC50781OeB) next2;
                    InterfaceC50811Oef interfaceC50811OefBDR2 = interfaceC50781OeB2 != null ? interfaceC50781OeB2.BDR() : null;
                    if (interfaceC50811OefBDR != null) {
                        iAg6 = interfaceC50811OefBDR.Ag6();
                        z = true;
                    } else {
                        iAg6 = 0;
                        z = false;
                    }
                    int iAg62 = interfaceC50811OefBDR2 != null ? interfaceC50811OefBDR2.Ag6() : 0;
                    boolean zBZt = interfaceC50812OegAaV.BZt();
                    boolean zBV6 = interfaceC50812OegAaV.BV6();
                    boolean zB00 = interfaceC50811OefBDR != null ? interfaceC50811OefBDR.B00() : false;
                    boolean zBWq = interfaceC50811OefBDR2 != null ? interfaceC50811OefBDR2.BWq() : false;
                    boolean zBWq2 = interfaceC50811OefBDR != null ? interfaceC50811OefBDR.BWq() : false;
                    boolean zBBg = interfaceC50812OegAaV.BBg();
                    int iAg5 = interfaceC50811OefBDR2 != null ? interfaceC50811OefBDR2.Ag5() : 0;
                    AutofillSettings autofillSettings = new AutofillSettings();
                    autofillSettings.A01 = iAg6;
                    autofillSettings.A03 = z;
                    autofillSettings.A02 = iAg62;
                    autofillSettings.A09 = zBZt;
                    autofillSettings.A04 = zBV6;
                    autofillSettings.A05 = zB00;
                    autofillSettings.A07 = zBWq;
                    autofillSettings.A08 = zBWq2;
                    autofillSettings.A06 = zBBg;
                    autofillSettings.A00 = iAg5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    la4.A02(autofillSettings);
                    break;
                }
                break;
            case 2:
                InterfaceC50675OcT interfaceC50675OcT = (InterfaceC50675OcT) interfaceC50532OXf.BAr();
                EnumC100534mn enumC100534mnBFY = (interfaceC50675OcT == null || (interfaceC50674OcSAaa = interfaceC50675OcT.Aaa()) == null) ? null : interfaceC50674OcSAaa.BFY();
                EnumC100534mn enumC100534mn = EnumC100534mn.SUCCESS;
                LA4 la42 = (LA4) this.A00;
                if (enumC100534mnBFY != enumC100534mn) {
                    AbstractC44810L6p.A1P("GraphQL result is null");
                    la42.A00();
                    break;
                }
                break;
            case 3:
                InterfaceC50677OcV interfaceC50677OcV = (InterfaceC50677OcV) interfaceC50532OXf.BAr();
                EnumC100534mn enumC100534mnBFY2 = (interfaceC50677OcV == null || (interfaceC50676OcUAaX = interfaceC50677OcV.AaX()) == null) ? null : interfaceC50676OcUAaX.BFY();
                EnumC100534mn enumC100534mn2 = EnumC100534mn.SUCCESS;
                LA4 la43 = (LA4) this.A00;
                if (enumC100534mnBFY2 != enumC100534mn2) {
                    AbstractC44810L6p.A1P("GraphQL result is null");
                    la43.A00();
                    break;
                }
                break;
            case 4:
                InterfaceC50682Oca interfaceC50682Oca = (InterfaceC50682Oca) interfaceC50532OXf.BAr();
                EnumC100534mn enumC100534mnBFY3 = null;
                if (interfaceC50682Oca != null) {
                    interfaceC50783OeDAaY = interfaceC50682Oca.AaY();
                    if (interfaceC50783OeDAaY != null) {
                        enumC100534mnBFY3 = interfaceC50783OeDAaY.BFY();
                    }
                } else {
                    interfaceC50783OeDAaY = null;
                }
                EnumC100534mn enumC100534mn3 = EnumC100534mn.SUCCESS;
                LA4 la44 = (LA4) this.A00;
                if (enumC100534mnBFY3 != enumC100534mn3) {
                    AbstractC44810L6p.A1P("GraphQL result is null");
                    la44.A00();
                    break;
                } else {
                    la44.A01(interfaceC50783OeDAaY.getCount());
                    break;
                }
            case 5:
                InterfaceC50679OcX interfaceC50679OcX = (InterfaceC50679OcX) interfaceC50532OXf.BAr();
                EnumC100534mn enumC100534mnBFY4 = (interfaceC50679OcX == null || (interfaceC50678OcWAaZ = interfaceC50679OcX.AaZ()) == null) ? null : interfaceC50678OcWAaZ.BFY();
                EnumC100534mn enumC100534mn4 = EnumC100534mn.SUCCESS;
                LA4 la45 = (LA4) this.A00;
                if (enumC100534mnBFY4 != enumC100534mn4) {
                    AbstractC44810L6p.A1P("GraphQL result is null");
                    la45.A00();
                    break;
                }
                break;
            case 6:
                InterfaceC50681OcZ interfaceC50681OcZ = (InterfaceC50681OcZ) interfaceC50532OXf.BAr();
                EnumC100534mn enumC100534mnBFY5 = (interfaceC50681OcZ == null || (interfaceC50680OcYAaW = interfaceC50681OcZ.AaW()) == null) ? null : interfaceC50680OcYAaW.BFY();
                EnumC100534mn enumC100534mn5 = EnumC100534mn.SUCCESS;
                LA4 la46 = (LA4) this.A00;
                if (enumC100534mnBFY5 != enumC100534mn5) {
                    AbstractC44810L6p.A1P("GraphQL result is null");
                    la46.A00();
                    break;
                }
                break;
            case 7:
                ECF.A1Z(this.A00, interfaceC50532OXf);
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            default:
                ((C4LW) this.A00).onSuccess(interfaceC50532OXf);
                break;
            case 12:
                Object objBAr = interfaceC50532OXf.BAr();
                if (objBAr != null) {
                    HT4 ht42 = (HT4) objBAr;
                    if (ht42.A0L(1937821959, C45861LlQ.class, -751321834) != null && (ht4A0J = C18N.A0J(ht42, C45861LlQ.class, 1937821959, -751321834)) != null && ht4A0J.getBooleanValue(-934426595) && ht4A0J.A0p() != null) {
                        ht4A0J.A0t(954925063);
                        break;
                    }
                }
                break;
        }
    }
}
