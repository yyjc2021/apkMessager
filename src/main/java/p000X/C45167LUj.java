package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.LUj */
/* loaded from: classes9.dex */
public final class C45167LUj extends AbstractC48413N3w {
    public final int A00;
    public final ContactEntryModel A01;
    public final NG9 A02;
    public final C1GB A03;

    public C45167LUj(ContactEntryModel contactEntryModel, NG9 ng9, int i) {
        this.A02 = ng9;
        this.A00 = i;
        this.A01 = contactEntryModel;
        L9C l9c = new L9C(this, 49);
        L72 l72 = new L72(this, 45);
        C46145Lrz c46145Lrz = new C46145Lrz();
        c46145Lrz.A01 = ng9;
        c46145Lrz.A03 = l9c;
        c46145Lrz.A02 = l72;
        c46145Lrz.A00 = contactEntryModel;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c46145Lrz;
    }
}
