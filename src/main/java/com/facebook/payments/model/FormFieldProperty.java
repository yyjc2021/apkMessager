package com.facebook.payments.model;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonCreator;
import p000X.AbstractC44814L6t;

@AutoGenJsonDeserializer
/* loaded from: classes9.dex */
public enum FormFieldProperty {
    REQUIRED,
    OPTIONAL,
    HIDDEN;

    @JsonCreator
    public static FormFieldProperty forValue(String str) {
        return (FormFieldProperty) AbstractC44814L6t.A0h(FormFieldProperty.class, REQUIRED, str);
    }
}
