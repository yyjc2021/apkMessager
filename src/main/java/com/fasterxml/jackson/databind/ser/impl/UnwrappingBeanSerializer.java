package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import java.io.IOException;
import java.io.Serializable;
import p000X.AbstractC111145Jc;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C51892PKv;
import p000X.EnumC38901mB;
import p000X.QY7;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class UnwrappingBeanSerializer extends BeanSerializerBase implements Serializable {
    public static final long serialVersionUID = 1;
    public QY7 _nameTransformer;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnwrappingBeanSerializer(BeanSerializerBase beanSerializerBase, QY7 qy7) {
        int length;
        int length2;
        C51892PKv[] c51892PKvArr = beanSerializerBase._props;
        if (c51892PKvArr != null && (length2 = c51892PKvArr.length) != 0 && qy7 != null && qy7 != QY7.A00) {
            C51892PKv[] c51892PKvArr2 = new C51892PKv[length2];
            int i = 0;
            do {
                C51892PKv c51892PKv = c51892PKvArr[i];
                if (c51892PKv != null) {
                    c51892PKvArr2[i] = c51892PKv.A06(qy7);
                }
                i++;
            } while (i < length2);
            c51892PKvArr = c51892PKvArr2;
        }
        C51892PKv[] c51892PKvArr3 = beanSerializerBase._filteredProps;
        if (c51892PKvArr3 != null && (length = c51892PKvArr3.length) != 0 && qy7 != null && qy7 != QY7.A00) {
            C51892PKv[] c51892PKvArr4 = new C51892PKv[length];
            int i2 = 0;
            do {
                C51892PKv c51892PKv2 = c51892PKvArr3[i2];
                if (c51892PKv2 != null) {
                    c51892PKvArr4[i2] = c51892PKv2.A06(qy7);
                }
                i2++;
            } while (i2 < length);
            c51892PKvArr3 = c51892PKvArr4;
        }
        super(beanSerializerBase, c51892PKvArr, c51892PKvArr3);
        this._nameTransformer = qy7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public JsonSerializer A09(QY7 qy7) {
        return new UnwrappingBeanSerializer(this, qy7);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase, com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws IOException {
        if (abstractC90784Lo._config.A0I(EnumC38901mB.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            abstractC90784Lo.A0D("Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`", this._handledType);
        } else {
            c4mk.A11(obj);
            if (this._objectIdWriter != null) {
                A0L(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
                return;
            }
            Object obj2 = this._propertyFilterId;
            if (obj2 == null) {
                A0M(c4mk, abstractC90784Lo, obj);
                return;
            }
            A0I(abstractC90784Lo, obj2);
        }
        throw C0RU.createAndThrow();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public final void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A11(obj);
        if (this._objectIdWriter != null) {
            A0N(c4mk, abstractC90784Lo, obj, false);
            return;
        }
        Object obj2 = this._propertyFilterId;
        if (obj2 != null) {
            A0I(abstractC90784Lo, obj2);
            throw C0RU.createAndThrow();
        }
        A0M(c4mk, abstractC90784Lo, obj);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0E() {
        return true;
    }

    public String toString() {
        return AbstractC50864Ofz.A14(this._handledType, "UnwrappingBeanSerializer for ");
    }
}
