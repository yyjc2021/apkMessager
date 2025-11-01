package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ngh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49111Ngh implements OW0 {

    /* renamed from: $t */
    public final int f2872$t;
    public final Object A00;

    public C49111Ngh(NG9 ng9, int i) {
        this.f2872$t = i;
        this.A00 = ng9;
    }

    @Override // p000X.OW0
    public void C3X() {
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    @Override // p000X.OW0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CYC(List list, boolean z) {
        Object next;
        ContactValuesModel contactValuesModel;
        switch (this.f2872$t) {
            case 0:
                break;
            case 1:
                if (z) {
                    NG9 ng9 = (NG9) this.A00;
                    C48213Mw2 c48213Mw2 = ng9.A07;
                    C24750yX.A0G(c48213Mw2, 1);
                    String str = c48213Mw2.A08.A01;
                    if (str != null) {
                        Iterator itA10 = AbstractC22353AkE.A10(c48213Mw2.A0K.A01);
                        while (true) {
                            if (itA10.hasNext()) {
                                next = itA10.next();
                                if (C24750yX.areEqual(((ContactEntryModel) next).A04, str)) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        ContactEntryModel contactEntryModel = (ContactEntryModel) next;
                        if (contactEntryModel == null || (contactValuesModel = contactEntryModel.A00) == null) {
                            ng9.A0H.A02(ng9);
                            break;
                        } else {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : list) {
                                AbstractC44814L6t.A1Q(((ContactEntryModel) obj).A04, str, obj, arrayListA0t);
                            }
                            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                arrayListA1R.add(((ContactEntryModel) it.next()).A00);
                            }
                            if (!(arrayListA1R instanceof Collection) || !arrayListA1R.isEmpty()) {
                                Iterator it2 = arrayListA1R.iterator();
                                while (it2.hasNext()) {
                                    if (C24750yX.areEqual(it2.next(), contactValuesModel)) {
                                        break;
                                    }
                                }
                                ng9.A0H.A02(ng9);
                            }
                        }
                    }
                }
                break;
            default:
                return;
        }
        ((NG9) this.A00).A07.A0K.A01 = list;
    }
}
