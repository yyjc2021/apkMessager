package p000X;

import com.facebook.messaging.search.messages.repository.MessageSearchRepositoryImpl;
import com.facebook.messaging.search.messages.repository.UniversalMessageSearchRepositoryImpl;

/* renamed from: X.GDo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34228GDo {
    public InterfaceC17500kW A00;
    public InterfaceC17500kW A01;
    public InterfaceC17500kW A02;
    public InterfaceC17500kW A03;
    public final InterfaceC17500kW A04;
    public final InterfaceC17500kW A05;
    public final C0WC A06;
    public final C0WC A07;
    public final C0WC A08;
    public final C0WC A09;
    public final C0WC A0A;
    public final C0WC A0B;

    public AbstractC34228GDo() {
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A0B = c0vwA00;
        this.A03 = c0vwA00;
        Boolean boolA0g = C18N.A0g();
        C0VW c0vw = new C0VW(boolA0g);
        this.A06 = c0vw;
        this.A00 = c0vw;
        C0VW c0vw2 = new C0VW(boolA0g);
        this.A08 = c0vw2;
        this.A02 = c0vw2;
        C0VW c0vw3 = new C0VW(boolA0g);
        this.A07 = c0vw3;
        this.A01 = c0vw3;
        C17700kr c17700kr = C17700kr.A00;
        C0VW c0vwA002 = AbstractC07270Ab.A00(c17700kr);
        this.A09 = c0vwA002;
        this.A04 = c0vwA002;
        C0VW c0vwA003 = AbstractC07270Ab.A00(c17700kr);
        this.A0A = c0vwA003;
        this.A05 = c0vwA003;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(InterfaceC09350Kg interfaceC09350Kg) {
        InterfaceC36409HRj interfaceC36409HRj;
        if (this instanceof UniversalMessageSearchRepositoryImpl) {
            UniversalMessageSearchRepositoryImpl universalMessageSearchRepositoryImpl = (UniversalMessageSearchRepositoryImpl) this;
            if (AbstractC22359AkK.A1a(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A07)) {
                AbstractC22355AkG.A1W(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A08, true);
                InterfaceC36409HRj interfaceC36409HRj2 = universalMessageSearchRepositoryImpl.A03;
                universalMessageSearchRepositoryImpl.A07 = interfaceC36409HRj2.Ar5();
                universalMessageSearchRepositoryImpl.A08 = universalMessageSearchRepositoryImpl.A04.Ar5();
                interfaceC36409HRj2.BeA();
                universalMessageSearchRepositoryImpl.A04.BeA();
                Object objA00 = UniversalMessageSearchRepositoryImpl.A00(universalMessageSearchRepositoryImpl, interfaceC09350Kg);
                if (objA00 == C0AY.A02) {
                    return objA00;
                }
            }
        } else {
            MessageSearchRepositoryImpl messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) this;
            if (C28995Dkl.A00(6, interfaceC09350Kg)) {
                C28995Dkl c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                int i = c28995Dkl.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c28995Dkl.A00 = i - Integer.MIN_VALUE;
                } else {
                    c28995Dkl = new C28995Dkl(messageSearchRepositoryImpl, interfaceC09350Kg, 6);
                }
                Object objA01 = c28995Dkl.A02;
                C0AY c0ay = C0AY.A02;
                int i2 = c28995Dkl.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) c28995Dkl.A01;
                            C0AX.A01(objA01);
                            if (AnonymousClass001.A1U(objA01)) {
                                InterfaceC36409HRj interfaceC36409HRj3 = messageSearchRepositoryImpl.A04;
                                if (interfaceC36409HRj3 != null) {
                                    interfaceC36409HRj3.BeA();
                                    interfaceC36409HRj = messageSearchRepositoryImpl.A04;
                                    if (interfaceC36409HRj != null) {
                                        c28995Dkl.A01 = null;
                                        c28995Dkl.A00 = 3;
                                        if (MessageSearchRepositoryImpl.A00(interfaceC36409HRj, messageSearchRepositoryImpl, c28995Dkl) == c0ay) {
                                            return c0ay;
                                        }
                                    }
                                }
                                C24750yX.A0O("serverMessageSearchDatasource");
                                throw C0RU.createAndThrow();
                            }
                        } else if (i2 != 3) {
                            throw AnonymousClass001.A0N();
                        }
                    }
                    C0AX.A01(objA01);
                } else {
                    C0AX.A01(objA01);
                    if (!AbstractC22359AkK.A1a(((AbstractC34228GDo) messageSearchRepositoryImpl).A06)) {
                        AbstractC22355AkG.A1W(messageSearchRepositoryImpl.A08, true);
                        Integer num = messageSearchRepositoryImpl.A05;
                        if (num == C0RG.A0C || num == C0RG.A01) {
                            interfaceC36409HRj = messageSearchRepositoryImpl.A03;
                            interfaceC36409HRj.BeA();
                            c28995Dkl.A00 = 1;
                            if (MessageSearchRepositoryImpl.A00(interfaceC36409HRj, messageSearchRepositoryImpl, c28995Dkl) == c0ay) {
                            }
                        } else {
                            c28995Dkl.A01 = messageSearchRepositoryImpl;
                            c28995Dkl.A00 = 2;
                            objA01 = MessageSearchRepositoryImpl.A01(messageSearchRepositoryImpl, c28995Dkl);
                            if (objA01 == c0ay) {
                                return c0ay;
                            }
                            if (AnonymousClass001.A1U(objA01)) {
                            }
                        }
                    }
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bd, code lost:
    
        if (r2 == null) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        Object objA00;
        InterfaceC36409HRj interfaceC36409HRj;
        int i;
        if (this instanceof UniversalMessageSearchRepositoryImpl) {
            UniversalMessageSearchRepositoryImpl universalMessageSearchRepositoryImpl = (UniversalMessageSearchRepositoryImpl) this;
            if (AbstractC22359AkK.A1a(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A07)) {
                AbstractC22355AkG.A1W(((AbstractC34228GDo) universalMessageSearchRepositoryImpl).A08, true);
                InterfaceC36409HRj interfaceC36409HRj2 = universalMessageSearchRepositoryImpl.A03;
                universalMessageSearchRepositoryImpl.A07 = interfaceC36409HRj2.Ar5();
                universalMessageSearchRepositoryImpl.A08 = universalMessageSearchRepositoryImpl.A04.Ar5();
                interfaceC36409HRj2.BeH();
                universalMessageSearchRepositoryImpl.A04.BeH();
                Object objA002 = UniversalMessageSearchRepositoryImpl.A00(universalMessageSearchRepositoryImpl, interfaceC09350Kg);
                if (objA002 == C0AY.A02) {
                    return objA002;
                }
            }
        } else {
            MessageSearchRepositoryImpl messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) this;
            if (C28995Dkl.A00(7, interfaceC09350Kg)) {
                C28995Dkl c28995Dkl = (C28995Dkl) interfaceC09350Kg;
                int i2 = c28995Dkl.A00;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c28995Dkl.A00 = i2 - Integer.MIN_VALUE;
                } else {
                    c28995Dkl = new C28995Dkl(messageSearchRepositoryImpl, interfaceC09350Kg, 7);
                }
                Object objA01 = c28995Dkl.A02;
                C0AY c0ay = C0AY.A02;
                switch (c28995Dkl.A00) {
                    case 0:
                        C0AX.A01(objA01);
                        C0WC c0wc = ((AbstractC34228GDo) messageSearchRepositoryImpl).A06;
                        if (!AbstractC22359AkK.A1a(c0wc)) {
                            AbstractC22355AkG.A1W(messageSearchRepositoryImpl.A08, true);
                            int iIntValue = messageSearchRepositoryImpl.A05.intValue();
                            if (iIntValue != 1) {
                                if (iIntValue != 0) {
                                    i = 3;
                                    if (iIntValue != 2) {
                                        throw C18N.A16();
                                    }
                                    interfaceC36409HRj = messageSearchRepositoryImpl.A03;
                                    if (interfaceC36409HRj.Ar5()) {
                                        interfaceC36409HRj.BeH();
                                        c28995Dkl.A00 = 2;
                                        objA00 = MessageSearchRepositoryImpl.A00(interfaceC36409HRj, messageSearchRepositoryImpl, c28995Dkl);
                                    } else {
                                        InterfaceC36409HRj interfaceC36409HRj3 = messageSearchRepositoryImpl.A04;
                                        if (interfaceC36409HRj3 != null) {
                                            if (interfaceC36409HRj3.Ar5()) {
                                                interfaceC36409HRj3.BeH();
                                                interfaceC36409HRj = messageSearchRepositoryImpl.A04;
                                                break;
                                            }
                                            AbstractC22355AkG.A1W(c0wc, true);
                                            break;
                                        } else {
                                            c28995Dkl.A01 = messageSearchRepositoryImpl;
                                            c28995Dkl.A00 = 4;
                                            objA01 = MessageSearchRepositoryImpl.A01(messageSearchRepositoryImpl, c28995Dkl);
                                            if (objA01 == c0ay) {
                                                return c0ay;
                                            }
                                            if (!AnonymousClass001.A1U(objA01)) {
                                                InterfaceC36409HRj interfaceC36409HRj4 = messageSearchRepositoryImpl.A04;
                                                if (interfaceC36409HRj4 != null) {
                                                    interfaceC36409HRj4.BeA();
                                                    InterfaceC36409HRj interfaceC36409HRj5 = messageSearchRepositoryImpl.A04;
                                                    if (interfaceC36409HRj5 != null) {
                                                        c28995Dkl.A01 = null;
                                                        c28995Dkl.A00 = 5;
                                                        objA00 = MessageSearchRepositoryImpl.A00(interfaceC36409HRj5, messageSearchRepositoryImpl, c28995Dkl);
                                                    }
                                                }
                                                C24750yX.A0O("serverMessageSearchDatasource");
                                                throw C0RU.createAndThrow();
                                            }
                                            c0wc = ((AbstractC34228GDo) messageSearchRepositoryImpl).A06;
                                            AbstractC22355AkG.A1W(c0wc, true);
                                        }
                                    }
                                } else {
                                    InterfaceC36409HRj interfaceC36409HRj6 = messageSearchRepositoryImpl.A04;
                                    if (interfaceC36409HRj6 != null && interfaceC36409HRj6.Ar5()) {
                                        interfaceC36409HRj6.BeH();
                                        interfaceC36409HRj = messageSearchRepositoryImpl.A04;
                                        if (interfaceC36409HRj != null) {
                                            i = 6;
                                            c28995Dkl.A00 = i;
                                            objA00 = MessageSearchRepositoryImpl.A00(interfaceC36409HRj, messageSearchRepositoryImpl, c28995Dkl);
                                        }
                                        C24750yX.A0O("serverMessageSearchDatasource");
                                        throw C0RU.createAndThrow();
                                    }
                                    AbstractC22355AkG.A1W(c0wc, true);
                                }
                                if (objA00 == c0ay) {
                                    return c0ay;
                                }
                            } else {
                                interfaceC36409HRj = messageSearchRepositoryImpl.A03;
                                if (interfaceC36409HRj.Ar5()) {
                                    interfaceC36409HRj.BeH();
                                    c28995Dkl.A00 = 1;
                                    objA00 = MessageSearchRepositoryImpl.A00(interfaceC36409HRj, messageSearchRepositoryImpl, c28995Dkl);
                                    if (objA00 == c0ay) {
                                    }
                                }
                                AbstractC22355AkG.A1W(c0wc, true);
                            }
                        }
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                        C0AX.A01(objA01);
                        break;
                    case 4:
                        messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) c28995Dkl.A01;
                        C0AX.A01(objA01);
                        if (!AnonymousClass001.A1U(objA01)) {
                        }
                        break;
                    default:
                        throw AnonymousClass001.A0N();
                }
            }
        }
        return C0Es.A00;
    }

    public void A04() {
        InterfaceC36409HRj interfaceC36409HRj;
        if (this instanceof UniversalMessageSearchRepositoryImpl) {
            UniversalMessageSearchRepositoryImpl universalMessageSearchRepositoryImpl = (UniversalMessageSearchRepositoryImpl) this;
            universalMessageSearchRepositoryImpl.A03.AFt();
            interfaceC36409HRj = universalMessageSearchRepositoryImpl.A04;
        } else {
            MessageSearchRepositoryImpl messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) this;
            messageSearchRepositoryImpl.A03.AFt();
            interfaceC36409HRj = messageSearchRepositoryImpl.A04;
            if (interfaceC36409HRj == null) {
                return;
            }
        }
        interfaceC36409HRj.AFt();
    }
}
