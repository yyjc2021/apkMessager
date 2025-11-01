package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ngg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49110Ngg implements OW0 {
    public final /* synthetic */ ContactEntryModel A00;
    public final /* synthetic */ NG9 A01;

    public C49110Ngg(ContactEntryModel contactEntryModel, NG9 ng9) {
        this.A01 = ng9;
        this.A00 = contactEntryModel;
    }

    @Override // p000X.OW0
    public void C3X() {
    }

    @Override // p000X.OW0
    public void CYC(List list, boolean z) {
        Object next;
        NG9 ng9 = this.A01;
        C48213Mw2 c48213Mw2 = ng9.A07;
        c48213Mw2.A0K.A01 = list;
        ContactEntryModel contactEntryModel = this.A00;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (AbstractC100254m8.A0A(((ContactEntryModel) next).A00, contactEntryModel.A00)) {
                    break;
                }
            }
        }
        ContactEntryModel contactEntryModel2 = (ContactEntryModel) next;
        if (contactEntryModel2 != null) {
            AbstractC47052MbW.A00(c48213Mw2, contactEntryModel2, ng9.A0D, true);
        }
    }
}
