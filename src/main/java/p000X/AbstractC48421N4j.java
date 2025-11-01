package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.List;

/* renamed from: X.N4j */
/* loaded from: classes9.dex */
public abstract class AbstractC48421N4j {
    public static final ContactEntryModel A00(NG9 ng9) {
        ContactValuesModel contactValuesModel;
        ContactValuesModel contactValuesModel2;
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        BTK btk = c48213Mw2.A0K;
        ContactValuesModel contactValuesModel3 = (ContactValuesModel) btk.A00;
        if (contactValuesModel3 != null) {
            EnumC99904lX enumC99904lX = EnumC99904lX.A03;
            if (C100314mH.A07(new ContactEntryModel(contactValuesModel3, null, enumC99904lX, null, null, null, null, null, null))) {
                return new ContactEntryModel(contactValuesModel3, null, enumC99904lX, null, null, null, null, null, null);
            }
        }
        ContactValuesModel contactValuesModel4 = c48213Mw2.A02.A00;
        if (contactValuesModel4 != null) {
            EnumC99904lX enumC99904lX2 = EnumC99904lX.A03;
            if (C100314mH.A07(new ContactEntryModel(contactValuesModel4, null, enumC99904lX2, null, null, null, null, null, null))) {
                return new ContactEntryModel(contactValuesModel4, null, enumC99904lX2, null, null, null, null, null, null);
            }
        }
        ContactEntryModel contactEntryModelA01 = NHH.A01(ng9, C0RG.A01);
        if (contactEntryModelA01 != null && (contactValuesModel2 = contactEntryModelA01.A00) != null) {
            return new ContactEntryModel(contactValuesModel2, null, EnumC99904lX.A03, null, null, null, null, null, null);
        }
        ContactValuesModel contactValuesModel5 = (ContactValuesModel) btk.A00;
        if (contactValuesModel5 != null && AbstractC100254m8.A08(contactValuesModel5)) {
            return new ContactEntryModel(contactValuesModel5, null, EnumC99904lX.A03, null, null, null, null, null, null);
        }
        ContactValuesModel contactValuesModel6 = c48213Mw2.A02.A00;
        if (contactValuesModel6 != null && AbstractC100254m8.A08(contactValuesModel6)) {
            return new ContactEntryModel(contactValuesModel6, null, EnumC99904lX.A03, null, null, null, null, null, null);
        }
        ContactEntryModel contactEntryModel = (ContactEntryModel) AbstractC12100Xa.A0V((List) btk.A01);
        if (contactEntryModel == null || !C100314mH.A07(contactEntryModel) || (contactValuesModel = contactEntryModel.A00) == null) {
            return null;
        }
        return new ContactEntryModel(contactValuesModel, null, EnumC99904lX.A03, null, null, null, null, null, null);
    }

    public static final ContactValuesModel A01(NG9 ng9) {
        String str;
        String str2;
        C48213Mw2 c48213Mw2 = ng9.A07;
        ContactValuesModel contactValuesModel = c48213Mw2.A04.A00;
        if ((contactValuesModel == null || (str2 = contactValuesModel.A0D) == null || str2.length() == 0) && ((contactValuesModel = (ContactValuesModel) c48213Mw2.A0K.A00) == null || (str = contactValuesModel.A0D) == null || str.length() == 0)) {
            return null;
        }
        return contactValuesModel;
    }
}
