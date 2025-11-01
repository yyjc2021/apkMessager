package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;

/* renamed from: X.MbW */
/* loaded from: classes9.dex */
public abstract class AbstractC47052MbW {
    public static final void A00(C48213Mw2 c48213Mw2, ContactEntryModel contactEntryModel, C99424kh c99424kh, boolean z) {
        String strA03;
        C24750yX.A0I(c99424kh, c48213Mw2);
        if (AbstractC44811L6q.A1V(c99424kh)) {
            C46097Lq7 c46097Lq7 = c48213Mw2.A08;
            if (NQJ.A0H(c48213Mw2, (Integer) c46097Lq7.A00.A00)) {
                c46097Lq7.A06 = z;
                return;
            }
        }
        String str = c48213Mw2.A0O.A01;
        if (str == null || (strA03 = NQ1.A03(str)) == null) {
            return;
        }
        C46097Lq7 c46097Lq72 = c48213Mw2.A08;
        c46097Lq72.A04 = C05A.A0B(c46097Lq72.A04, AbstractC22357AkI.A13(strA03, z));
        c46097Lq72.A05 = z;
        c46097Lq72.A02 = contactEntryModel != null ? contactEntryModel.A05 : null;
        c46097Lq72.A01 = contactEntryModel != null ? contactEntryModel.A04 : null;
        c46097Lq72.A03 = C05A.A0B(c46097Lq72.A03, C18N.A17(str, contactEntryModel != null ? contactEntryModel.A04 : null));
    }
}
