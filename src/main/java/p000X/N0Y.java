package p000X;

import com.fbpay.w3c.Contact;
import com.fbpay.w3c.Email;
import com.fbpay.w3c.Phone;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N0Y {
    public C48368N0l A00;
    public C48629NDd A01;
    public OXD A02;
    public OXD A03;
    public AbstractC48235Mx0 A04;

    public static final Contact A00(ImmutableList immutableList, ImmutableList immutableList2) {
        ArrayList arrayListA1S;
        ImmutableList.m410of();
        ImmutableList.m410of();
        ArrayList arrayListA1S2 = null;
        if (immutableList != null) {
            arrayListA1S = AnonymousClass177.A1S(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                InterfaceC50809Oed interfaceC50809Oed = (InterfaceC50809Oed) it.next();
                String strB2M = interfaceC50809Oed.B2M();
                String id = interfaceC50809Oed.getId();
                Boolean boolValueOf = Boolean.valueOf(interfaceC50809Oed.BWQ());
                Email email = new Email();
                email.A01 = strB2M;
                email.A02 = id;
                email.A00 = boolValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1S.add(email);
            }
        } else {
            arrayListA1S = null;
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1S);
        C2N6.A07(immutableListCopyOf, "emails");
        if (immutableList2 != null) {
            arrayListA1S2 = AnonymousClass177.A1S(immutableList2);
            Iterator<E> it2 = immutableList2.iterator();
            while (it2.hasNext()) {
                InterfaceC50810Oee interfaceC50810Oee = (InterfaceC50810Oee) it2.next();
                String strB2O = interfaceC50810Oee.B2O();
                String id2 = interfaceC50810Oee.getId();
                Boolean boolValueOf2 = Boolean.valueOf(interfaceC50810Oee.BWQ());
                Phone phone = new Phone();
                phone.A01 = id2;
                phone.A00 = boolValueOf2;
                phone.A02 = strB2O;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA1S2.add(phone);
            }
        }
        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA1S2);
        C2N6.A07(immutableListCopyOf2, "phones");
        Contact contact = new Contact();
        C2N6.A07(immutableListCopyOf, "emails");
        contact.A00 = immutableListCopyOf;
        contact.A02 = null;
        C2N6.A07(immutableListCopyOf2, "phones");
        contact.A01 = immutableListCopyOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return contact;
    }

    public OXD A01(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        String str;
        C46081Lpi c46081Lpi;
        String str2 = null;
        if (c48213Mw2 == null || (c46081Lpi = c48213Mw2.A03) == null) {
            str = null;
            if (c48213Mw2 != null) {
            }
            C48629NDd c48629NDd = this.A01;
            C24750yX.A0C(Collections.singleton(SU5.CREDIT_CARD));
            return new C49870O1w(new C49869O1v(C1BN.A03(), c48629NDd, str, str2), new C36872Heh(new C36646Hav(1, this, c99424kh), 19));
        }
        str = c46081Lpi.A03;
        C46081Lpi c46081Lpi2 = c48213Mw2.A03;
        if (c46081Lpi2 != null) {
            str2 = c46081Lpi2.A02;
        }
        C48629NDd c48629NDd2 = this.A01;
        C24750yX.A0C(Collections.singleton(SU5.CREDIT_CARD));
        return new C49870O1w(new C49869O1v(C1BN.A03(), c48629NDd2, str, str2), new C36872Heh(new C36646Hav(1, this, c99424kh), 19));
    }
}
