package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.messaging.communitymessaging.adminactions.mutememberoptions.MuteMemberOptionsFragment;
import java.util.HashMap;

/* renamed from: X.Byz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25585Byz extends AbstractC64162vT {

    @Comparable(type = 13)
    public String A00;

    @Comparable(type = 13)
    public String A01;

    @Comparable(type = 13)
    public String A02;

    @Comparable(type = 13)
    public HashMap A03;

    @Comparable(type = 3)
    public boolean A04;

    @Comparable(type = 3)
    public boolean A05;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A01 = AbstractC22356AkH.A0w(objArr[0]);
            return;
        }
        if (i == 1) {
            Boolean boolValueOf = Boolean.valueOf(this.A05);
            C26779CjQ c26779CjQ = (C26779CjQ) objArr[0];
            C24750yX.A0G(c26779CjQ, 1);
            if (boolValueOf != null) {
                boolean z = !boolValueOf.booleanValue();
                boolValueOf = Boolean.valueOf(z);
                c26779CjQ.A00.A0D = z;
            }
            this.A05 = boolValueOf.booleanValue();
            return;
        }
        if (i == 2) {
            Boolean boolValueOf2 = Boolean.valueOf(this.A04);
            C26779CjQ c26779CjQ2 = (C26779CjQ) objArr[0];
            C24750yX.A0G(c26779CjQ2, 1);
            if (boolValueOf2 != null) {
                boolean z2 = !boolValueOf2.booleanValue();
                boolValueOf2 = Boolean.valueOf(z2);
                c26779CjQ2.A00.A0C = z2;
            }
            this.A04 = boolValueOf2.booleanValue();
            return;
        }
        if (i != 3) {
            if (i == 4) {
                this.A02 = (String) objArr[0];
                return;
            } else {
                if (i == 5) {
                    String str = (String) objArr[0];
                    C24750yX.A0G(str, 1);
                    this.A00 = str;
                    return;
                }
                return;
            }
        }
        Object obj = objArr[0];
        C26779CjQ c26779CjQ3 = (C26779CjQ) objArr[1];
        C24750yX.A0G(obj, 0);
        C24750yX.A0G(c26779CjQ3, 1);
        MuteMemberOptionsFragment muteMemberOptionsFragment = c26779CjQ3.A00;
        Boolean bool = (Boolean) muteMemberOptionsFragment.A0B.get(obj);
        if (bool != null) {
            muteMemberOptionsFragment.A0B.put(obj, AbstractC22353AkE.A0q(bool.booleanValue()));
        }
    }
}
