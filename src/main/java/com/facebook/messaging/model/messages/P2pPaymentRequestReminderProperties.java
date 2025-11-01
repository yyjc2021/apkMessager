package com.facebook.messaging.model.messages;

import android.os.Parcel;
import com.google.common.base.Platform;
import p000X.C34471GUa;
import p000X.InterfaceC36415HRq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class P2pPaymentRequestReminderProperties extends GenericAdminMessageExtensibleData {
    public static final InterfaceC36415HRq CREATOR = new C34471GUa(13);
    public String A00;

    public static P2pPaymentRequestReminderProperties A00(String str) {
        if (Platform.stringIsNullOrEmpty(str)) {
            return null;
        }
        P2pPaymentRequestReminderProperties p2pPaymentRequestReminderProperties = new P2pPaymentRequestReminderProperties();
        p2pPaymentRequestReminderProperties.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p2pPaymentRequestReminderProperties;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.A00);
    }
}
