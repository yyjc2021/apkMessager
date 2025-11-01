package com.facebook.payments.contactinfo.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import com.fasterxml.jackson.annotation.JsonCreator;
import p000X.AbstractC44814L6t;
import p000X.MFi;
import p000X.MLG;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public enum ContactInfoType {
    A01(PaymentDetailChangeTypes$Companion.EMAIL, 0),
    A02("NAME", 1),
    /* JADX INFO: Fake field, exist only in values array */
    EF36(PaymentDetailChangeTypes$Companion.PHONE_NUMBER, 2);

    public final MFi mContactInfoFormStyle;
    public final MLG mSectionType;

    ContactInfoType(String str, int i) {
        this.mContactInfoFormStyle = mFi;
        this.mSectionType = mlg;
    }

    @JsonCreator
    public static ContactInfoType forValue(String str) {
        return (ContactInfoType) AbstractC44814L6t.A0h(ContactInfoType.class, A01, str);
    }
}
