package p000X;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RZ8 implements InterfaceC56074RvO {
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0078, code lost:
    
        if (r15.size() <= 1) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x007a, code lost:
    
        p000X.C0VB.A02(r15, new p000X.C50913Ogt(24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0088, code lost:
    
        if (r15.size() != 1) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x008a, code lost:
    
        r1 = p000X.AbstractC10760Rg.A0F(((p000X.QIC) r15.get(0)).A00, "Position ", ": ", (java.lang.String) ((p000X.QIC) r15.get(0)).A01.invoke());
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x00ad, code lost:
    
        throw new p000X.Pk1(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x00ae, code lost:
    
        r11 = p000X.AnonymousClass001.A0l(r15.size() * 33);
        p000X.AbstractC12100Xa.A12(r11, ", ", "Errors: ", "", r15, p000X.C55366Rgc.A00, -1);
        r1 = p000X.C24750yX.A03(r11);
     */
    @Override // p000X.InterfaceC56074RvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object CgS(CharSequence charSequence) throws Pk1 {
        StringBuilder sbA0n;
        String str;
        try {
            boolean z = this instanceof C55391Rh7;
            QNR qnr = (z ? ((C55391Rh7) this).A00 : this instanceof C55390Rh6 ? ((C55390Rh6) this).A00 : this instanceof C55389Rh5 ? ((C55389Rh5) this).A00 : this instanceof C55388Rh4 ? ((C55388Rh4) this).A00 : ((C55387Rh3) this).A00).A00;
            C24750yX.A0G(qnr, 0);
            Object obj = z ? QDW.A03 : this instanceof C55390Rh6 ? QD2.A01 : this instanceof C55389Rh5 ? QD1.A01 : this instanceof C55388Rh4 ? QVM.A02 : QD0.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C52571Ppe c52571Ppe = new C52571Ppe();
            c52571Ppe.A01 = obj;
            c52571Ppe.A02 = qnr;
            c52571Ppe.A00 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ArrayList arrayListA1E = AbstractC16250gj.A1E(c52571Ppe);
            while (true) {
                C52571Ppe c52571Ppe2 = (C52571Ppe) AbstractC11850Vz.A04(arrayListA1E);
                if (c52571Ppe2 == null) {
                    break;
                }
                InterfaceC55773Rp8 interfaceC55773Rp8 = (InterfaceC55773Rp8) ((InterfaceC55773Rp8) c52571Ppe2.A01).AIY();
                int iA01 = c52571Ppe2.A00;
                QNR qnr2 = c52571Ppe2.A02;
                List list = qnr2.A01;
                int size = list.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object objAHy = ((Rp9) list.get(i)).AHy(charSequence, interfaceC55773Rp8, iA01);
                        if (objAHy instanceof Integer) {
                            iA01 = AnonymousClass001.A01(objAHy);
                            i++;
                        } else {
                            if (!(objAHy instanceof QIC)) {
                                throw C18P.A0d(objAHy, "Unexpected parse result: ", AnonymousClass001.A0k());
                            }
                            arrayListA0t.add(objAHy);
                        }
                    } else {
                        List list2 = qnr2.A00;
                        if (!list2.isEmpty()) {
                            int iA05 = AnonymousClass001.A05(list2);
                            if (iA05 >= 0) {
                                while (true) {
                                    int i2 = iA05 - 1;
                                    QNR qnr3 = (QNR) list2.get(iA05);
                                    C24750yX.A0G(qnr3, 2);
                                    C52571Ppe c52571Ppe3 = new C52571Ppe();
                                    c52571Ppe3.A01 = interfaceC55773Rp8;
                                    c52571Ppe3.A02 = qnr3;
                                    c52571Ppe3.A00 = iA01;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA1E.add(c52571Ppe3);
                                    if (i2 >= 0) {
                                        iA05 = i2;
                                    }
                                }
                            }
                        } else {
                            if (iA01 == charSequence.length()) {
                                try {
                                    if (z) {
                                        RZC rzc = (RZC) interfaceC55773Rp8;
                                        C24750yX.A0G(rzc, 0);
                                        return rzc.A00();
                                    }
                                    if (this instanceof C55390Rh6) {
                                        RZB rzb = (RZB) interfaceC55773Rp8;
                                        C24750yX.A0G(rzb, 0);
                                        return rzb.A00();
                                    }
                                    if (this instanceof C55389Rh5) {
                                        RZ9 rz9 = (RZ9) interfaceC55773Rp8;
                                        C24750yX.A0G(rz9, 0);
                                        LocalDateTime localDateTimeOf = LocalDateTime.of(rz9.A00.A00().A00, rz9.A01.A00().A00);
                                        C24750yX.A0C(localDateTimeOf);
                                        return new RKL(localDateTimeOf);
                                    }
                                    if (this instanceof C55388Rh4) {
                                        RZ7 rz7 = (RZ7) interfaceC55773Rp8;
                                        C24750yX.A0G(rz7, 0);
                                        return rz7.A00();
                                    }
                                    RZA rza = (RZA) interfaceC55773Rp8;
                                    C24750yX.A0G(rza, 0);
                                    return new C53873Qhk(rza);
                                } catch (IllegalArgumentException e) {
                                    String message = e.getMessage();
                                    if (message == null) {
                                        sbA0n = AnonymousClass001.A0k();
                                        sbA0n.append("The value parsed from '");
                                        sbA0n.append((Object) charSequence);
                                        str = "' is invalid";
                                    } else {
                                        sbA0n = AnonymousClass001.A0n(message);
                                        sbA0n.append(" (when parsing '");
                                        sbA0n.append((Object) charSequence);
                                        str = "')";
                                    }
                                    sbA0n.append(str);
                                    String string = sbA0n.toString();
                                    C24750yX.A0G(string, 1);
                                    throw new C52322Pkd(string, e);
                                }
                            }
                            arrayListA0t.add(new QIC(C55320RfJ.A00, iA01));
                        }
                    }
                }
            }
        } catch (Pk1 e2) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to parse value from '");
            sbA0k.append((Object) charSequence);
            String strA0g = AnonymousClass001.A0g(sbA0k, '\'');
            C24750yX.A0G(strA0g, 1);
            throw new C52322Pkd(strA0g, e2);
        }
    }
}
