package p000X;

import com.facebook.contacts.graphql.ContactPhone;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AAM implements InterfaceC21935Acu {
    @Override // p000X.InterfaceC21935Acu
    public /* bridge */ /* synthetic */ Object AIK(C198079Xb c198079Xb, C198089Xc c198089Xc, C9Xh c9Xh) {
        String strA0Y = AbstractC165647oU.A0Y(c198089Xc);
        String strA0Z = AbstractC165647oU.A0Z(c198089Xc, 6);
        String strA0Y2 = AbstractC165647oU.A0Y(c9Xh);
        String strA0Z2 = AbstractC165647oU.A0Z(c9Xh, 6);
        int iA05 = c198079Xb.A05();
        boolean z = false;
        if (iA05 != 0 && AbstractC165647oU.A00(c198079Xb, iA05) != 0) {
            z = true;
        }
        ContactPhone contactPhone = new ContactPhone();
        contactPhone.mId = strA0Y;
        contactPhone.mLabel = strA0Z;
        contactPhone.mDisplayNumber = strA0Y2;
        contactPhone.mUniversalNumber = strA0Z2;
        contactPhone.mIsVerified = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return contactPhone;
    }
}
