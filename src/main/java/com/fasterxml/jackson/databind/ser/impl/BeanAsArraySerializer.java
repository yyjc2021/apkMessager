package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import p000X.AbstractC111145Jc;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C51892PKv;
import p000X.C79333mP;
import p000X.EnumC39391nP;
import p000X.QY7;

/* loaded from: classes10.dex */
public class BeanAsArraySerializer extends BeanSerializerBase {
    public static final long serialVersionUID = 1;
    public BeanSerializerBase _defaultSerializer;

    private final void A00(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        C51892PKv[] c51892PKvArr = this._filteredProps;
        if (c51892PKvArr == null || abstractC90784Lo._serializationView == null) {
            c51892PKvArr = this._props;
        }
        int i = 0;
        try {
            int length = c51892PKvArr.length;
            while (i < length) {
                C51892PKv c51892PKv = c51892PKvArr[i];
                if (c51892PKv == null) {
                    c4mk.A0k();
                } else {
                    c51892PKv.A07(c4mk, abstractC90784Lo, obj);
                }
                i++;
            }
        } catch (Exception e) {
            StdSerializer.A03(abstractC90784Lo, obj, c51892PKvArr[i]._name._value, e);
            throw C0RU.createAndThrow();
        } catch (StackOverflowError e2) {
            C79333mP c79333mP = new C79333mP(c4mk, "Infinite recursion (StackOverflowError)", e2);
            c79333mP.A08(obj, c51892PKvArr[i]._name._value);
            throw c79333mP;
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public JsonSerializer A09(QY7 qy7) {
        return this._defaultSerializer.A09(qy7);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.BeanSerializerBase, com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        if (this._objectIdWriter != null) {
            A0L(c4mk, abstractC90784Lo, abstractC111145Jc, obj);
            return;
        }
        C4UL c4ulA0J = A0J(EnumC39391nP.A05, abstractC111145Jc, obj);
        abstractC111145Jc.A01(c4mk, c4ulA0J);
        c4mk.A11(obj);
        A00(c4mk, abstractC90784Lo, obj);
        abstractC111145Jc.A02(c4mk, c4ulA0J);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public final void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        if (JsonSerializer.A08(abstractC90784Lo)) {
            C51892PKv[] c51892PKvArr = this._filteredProps;
            if (c51892PKvArr == null || abstractC90784Lo._serializationView == null) {
                c51892PKvArr = this._props;
            }
            if (c51892PKvArr.length == 1) {
                A00(c4mk, abstractC90784Lo, obj);
                return;
            }
        }
        c4mk.A12(obj);
        A00(c4mk, abstractC90784Lo, obj);
        c4mk.A0i();
    }

    public String toString() {
        return AbstractC50864Ofz.A14(this._handledType, "BeanAsArraySerializer for ");
    }
}
