package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ngi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49112Ngi implements OW0 {
    public final /* synthetic */ int A00;
    public final /* synthetic */ ContactEntryModel A01;
    public final /* synthetic */ NG9 A02;

    public C49112Ngi(ContactEntryModel contactEntryModel, NG9 ng9, int i) {
        this.A02 = ng9;
        this.A01 = contactEntryModel;
        this.A00 = i;
    }

    @Override // p000X.OW0
    public void C3X() {
        NG9 ng9 = this.A02;
        ContactEntryModel contactEntryModel = this.A01;
        int i = this.A00;
        Integer num = C0RG.A00;
        AbstractC48722NNi.A03(contactEntryModel, ng9, new BTK(EnumC99524kr.A03, num, num), i, false);
    }

    @Override // p000X.OW0
    public void CYC(List list, boolean z) {
        Object next;
        NG9 ng9 = this.A02;
        ng9.A07.A0K.A01 = list;
        ContactEntryModel contactEntryModel = this.A01;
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
        if (contactEntryModel2 == null) {
            contactEntryModel2 = contactEntryModel;
        }
        int i = this.A00;
        Integer num = C0RG.A00;
        AbstractC48722NNi.A03(contactEntryModel2, ng9, new BTK(EnumC99524kr.A03, num, num), i, true);
    }
}
