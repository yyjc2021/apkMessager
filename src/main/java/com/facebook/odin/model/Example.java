package com.facebook.odin.model;

import java.util.HashMap;
import kotlinx.serialization.Serializable;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C55431Rhl;
import p000X.C5IV;
import redex.C$StoreFenceHelper;

@Serializable
/* loaded from: classes9.dex */
public final class Example extends C0JW {
    public ExampleContext A00;
    public String A01;
    public String A02;
    public HashMap A03;
    public static final Companion Companion = new Companion();
    public static final C47R[] A04 = {null, null, new C55431Rhl(C5IV.A01, FeatureData$$serializer.INSTANCE), null};
    public static final Example A05 = new Example(ExampleContext.A05, AnonymousClass001.A0w());

    public final class Companion {
        public final C47R serializer() {
            return Example$$serializer.INSTANCE;
        }
    }

    public Example(ExampleContext exampleContext, HashMap map) {
        C24750yX.A0J(exampleContext, map);
        this.A01 = "identity";
        this.A00 = exampleContext;
        this.A03 = map;
        this.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Example) {
                Example example = (Example) obj;
                if (!C24750yX.areEqual(this.A01, example.A01) || !C24750yX.areEqual(this.A00, example.A00) || !C24750yX.areEqual(this.A03, example.A03) || !C24750yX.areEqual(this.A02, example.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A01))) + C18P.A05(this.A02);
    }

    public Example() {
        this(ExampleContext.A05, AnonymousClass001.A0w());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
