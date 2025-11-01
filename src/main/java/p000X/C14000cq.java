package p000X;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0cq */
/* loaded from: classes.dex */
public final class C14000cq {
    public final List A01 = AnonymousClass001.A0u(4);
    public boolean A00 = false;

    public void A02(String... strArr) {
        if (strArr.length == 0) {
            throw AnonymousClass001.A0L("Cannot set 0 domains");
        }
        List list = this.A01;
        C13950cl c13950cl = new C13950cl();
        c13950cl.A01 = strArr;
        c13950cl.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c13950cl);
    }

    public AbstractC18500mL A00() {
        AbstractC18500mL abstractC18500mL;
        List list = this.A01;
        int size = list.size();
        if (size == 0) {
            abstractC18500mL = AbstractC13030bB.A00;
        } else if (size != 1) {
            AbstractC18500mL[] abstractC18500mLArr = (AbstractC18500mL[]) list.toArray(new AbstractC18500mL[size]);
            C14390dW c14390dW = new C14390dW();
            c14390dW.A00 = abstractC18500mLArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC18500mL = c14390dW;
        } else {
            abstractC18500mL = (AbstractC18500mL) list.get(0);
        }
        if (!this.A00) {
            return abstractC18500mL;
        }
        C14260dJ c14260dJ = new C14260dJ();
        c14260dJ.A00 = abstractC18500mL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c14260dJ;
    }

    public void A03(String... strArr) {
        List list = this.A01;
        C13950cl c13950cl = new C13950cl();
        c13950cl.A01 = strArr;
        c13950cl.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c13950cl);
    }

    public void A04(String... strArr) {
        List list = this.A01;
        List listAsList = Arrays.asList(strArr);
        C14080cy c14080cy = new C14080cy();
        if (listAsList.isEmpty()) {
            throw AnonymousClass001.A0L("You need to pass at least one path");
        }
        c14080cy.A00 = listAsList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c14080cy);
    }

    public void A01(Collection collection) {
        if (collection.isEmpty()) {
            throw AnonymousClass001.A0L("Cannot set 0 schemes");
        }
        List list = this.A01;
        Integer num = C0RG.A00;
        C14270dK c14270dK = new C14270dK();
        c14270dK.A00 = num;
        c14270dK.A01 = collection;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c14270dK);
    }

    public void A05(String... strArr) {
        A01(Arrays.asList(strArr));
    }
}
