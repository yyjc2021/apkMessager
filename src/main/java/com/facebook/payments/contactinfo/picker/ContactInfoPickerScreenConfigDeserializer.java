package com.facebook.payments.contactinfo.picker;

import com.facebook.common.json.FbJsonDeserializer;
import com.facebook.common.json.FbJsonField;
import com.facebook.payments.contactinfo.model.ContactInfoType;
import com.google.common.base.Throwables;
import java.util.EnumSet;
import java.util.Map;
import p000X.AbstractC64452vz;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18Q;
import p000X.ECJ;

/* loaded from: classes9.dex */
public class ContactInfoPickerScreenConfigDeserializer extends FbJsonDeserializer {
    public static Map A00;

    public ContactInfoPickerScreenConfigDeserializer() {
        this.A00 = ContactInfoPickerScreenConfig.class;
    }

    @Override // com.facebook.common.json.FbJsonDeserializer
    public FbJsonField A0Z(String str) {
        FbJsonField fbJsonFieldA0B;
        synchronized (ContactInfoPickerScreenConfigDeserializer.class) {
            Map map = A00;
            try {
                if (map == null) {
                    A00 = AnonymousClass001.A0w();
                } else {
                    fbJsonFieldA0B = ECJ.A0B(str, map);
                    if (fbJsonFieldA0B == null) {
                    }
                }
                int iHashCode = str.hashCode();
                if (iHashCode == -1174838124) {
                    if (str.equals("picker_screen_common_config")) {
                        fbJsonFieldA0B = C18Q.A0A(ContactInfoPickerScreenConfig.class, "pickerScreenCommonParams");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else if (iHashCode != 482258217) {
                    if (iHashCode == 1434997576 && str.equals("row_item_launch_mode")) {
                        fbJsonFieldA0B = C18Q.A0A(ContactInfoPickerScreenConfig.class, "rowItemLaunchMode");
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                } else {
                    if (str.equals("contact_info_types_to_show")) {
                        fbJsonFieldA0B = FbJsonField.jsonField(ContactInfoPickerScreenConfig.class.getDeclaredMethod("setContactInfoTypesToShow", EnumSet.class), ContactInfoType.class, (AbstractC64452vz) null);
                        A00.put(str, fbJsonFieldA0B);
                    }
                    fbJsonFieldA0B = null;
                }
            } catch (Exception e) {
                Throwables.propagate(e);
                throw C0RU.createAndThrow();
            }
        }
        return fbJsonFieldA0B;
    }
}
