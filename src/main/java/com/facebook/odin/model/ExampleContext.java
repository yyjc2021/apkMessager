package com.facebook.odin.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.Serializable;
import p000X.AbstractC44815L6u;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C47R;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class ExampleContext extends C0JW {
    public static final ExampleContext A05;
    public Type A00;
    public String A01;
    public Map A02;
    public Map A03;
    public Map A04;
    public static final Companion Companion = new Companion();
    public static final C47R[] A06 = AbstractC44815L6u.A1b();

    public final class Companion {
        public final C47R serializer() {
            return ExampleContext$$serializer.INSTANCE;
        }
    }

    static {
        Type type = Type.A05;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        LinkedHashMap linkedHashMapA103 = C18N.A10();
        ExampleContext exampleContext = new ExampleContext();
        exampleContext.A01 = "identity";
        exampleContext.A00 = type;
        exampleContext.A03 = linkedHashMapA10;
        exampleContext.A02 = linkedHashMapA102;
        exampleContext.A04 = linkedHashMapA103;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = exampleContext;
    }

    public ExampleContext() {
        Type type = Type.A0C;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        LinkedHashMap linkedHashMapA103 = C18N.A10();
        this.A01 = "";
        this.A00 = type;
        this.A03 = linkedHashMapA10;
        this.A02 = linkedHashMapA102;
        this.A04 = linkedHashMapA103;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(obj != null ? obj.getClass() : null, getClass())) {
            return false;
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.odin.model.ExampleContext");
        return C24750yX.areEqual(this.A01, ((ExampleContext) obj).A01);
    }

    public int hashCode() {
        return this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ExampleContext(id=");
        sbA0k.append(this.A01);
        sbA0k.append(", type=");
        sbA0k.append(this.A00);
        sbA0k.append(", longMap=");
        sbA0k.append(this.A03);
        sbA0k.append(", doubleMap=");
        sbA0k.append(this.A02);
        sbA0k.append(", stringMap=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
