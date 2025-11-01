package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.7TU, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7TU {
    public abstract int A00();

    public abstract long A01();

    public abstract BT1 A02();

    public abstract OYk A03();

    public abstract Integer A04();

    public abstract String A05();

    public abstract String A06();

    public abstract String A07();

    public abstract String A08();

    public abstract String A09();

    public abstract String A0A();

    public abstract void A0B(OYk oYk);

    public abstract boolean A0C();

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DcpPurchase(orderId='");
        sbA0k.append(A06());
        sbA0k.append("', purchaseState='");
        Integer numA04 = A04();
        if (numA04 != null) {
            switch (numA04.intValue()) {
                case 1:
                    str = "PURCHASED";
                    break;
                case 2:
                    str = "UNSPECIFIED_STATE";
                    break;
                default:
                    str = "PENDING";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append("',) accountIdentifiers='");
        sbA0k.append(A02());
        sbA0k.append("', purchaseTime='");
        sbA0k.append(A01());
        sbA0k.append("', sku='");
        sbA0k.append(A0A());
        sbA0k.append("', billingClientVersion='");
        sbA0k.append(A00());
        return AnonymousClass001.A0g(sbA0k, '\'');
    }
}
