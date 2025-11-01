package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.List;
import java.util.Set;

/* renamed from: X.MbZ */
/* loaded from: classes9.dex */
public abstract class AbstractC47055MbZ {
    public static final String A00(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        ContactEntryModel contactEntryModel = (ContactEntryModel) AbstractC12100Xa.A0a((List) c48213Mw2.A0K.A01, C24750yX.A0U(c99424kh, c48213Mw2) ? 1 : 0);
        Set setKeySet = contactEntryModel == null ? C18170lm.A00 : C100314mH.A04(contactEntryModel).keySet();
        return !NQC.A05(c48213Mw2, c99424kh).isEmpty() ? AbstractC47057Mbb.A00(AbstractC061104s.A00(NMz.A0G, setKeySet)) : AbstractC47057Mbb.A00(setKeySet);
    }
}
