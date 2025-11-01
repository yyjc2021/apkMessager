package com.fasterxml.jackson.databind;

import java.util.Set;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C39201n4;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C57Q;
import p000X.EnumC38901mB;
import p000X.EnumC39391nP;
import p000X.QY7;

/* loaded from: classes10.dex */
public abstract class JsonSerializer {

    /* loaded from: classes2.dex */
    public abstract class None extends JsonSerializer {
        public None() {
            throw C0RU.createAndThrow();
        }
    }

    public static C4UL A06(C4MK c4mk, EnumC39391nP enumC39391nP, AbstractC111145Jc abstractC111145Jc, Object obj) {
        return abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(enumC39391nP, obj));
    }

    public static Object A07(AbstractC38111ku abstractC38111ku) {
        Object objA00 = C57Q.A00(abstractC38111ku);
        return (objA00 == null || !objA00.getClass().isArray()) ? objA00 : C39201n4.A00(objA00);
    }

    public static boolean A08(AbstractC90784Lo abstractC90784Lo) {
        return abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
    }

    public JsonSerializer A09(QY7 qy7) {
        return this;
    }

    public JsonSerializer A0A(Set set) {
        return this;
    }

    public Class A0B() {
        return null;
    }

    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        Class<?> clsA0B = A0B();
        if (clsA0B == null) {
            clsA0B = obj.getClass();
        }
        abstractC90784Lo.A0D(String.format("Type id handling not implemented for type %s (by serializer of type %s)", clsA0B.getName(), AnonymousClass001.A0Y(this)), clsA0B);
        throw C0RU.createAndThrow();
    }

    public abstract void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj);

    public boolean A0E() {
        return false;
    }

    public boolean A0F() {
        return false;
    }

    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return obj == null;
    }
}
