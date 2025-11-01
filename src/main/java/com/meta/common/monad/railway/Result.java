package com.meta.common.monad.railway;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42006Jte;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C43768Kkq;
import p000X.InterfaceC09350Kg;

/* loaded from: classes8.dex */
public final class Result {
    public Object A00;
    public boolean A01;

    @NeverInline
    public static void A00(Result result, Object obj, int i) {
        result.A06(new C43768Kkq(obj, i));
    }

    public final Result A01(Function1 function1) {
        return this.A01 ? AbstractC42006Jte.A02(this.A00) : (Result) function1.invoke(this.A00);
    }

    public final Result A02(Function1 function1) {
        return this.A01 ? (Result) function1.invoke(this.A00) : AbstractC42006Jte.A01(this.A00);
    }

    public final Object A03(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        return this.A01 ? function2.invoke(this.A00, interfaceC09350Kg) : AbstractC42006Jte.A01(this.A00);
    }

    @NeverInline
    public final Object A04(Function1 function1, Function1 function12) {
        boolean z = this.A01;
        Object obj = this.A00;
        return z ? function1.invoke(obj) : function12.invoke(obj);
    }

    @NeverInline
    public final void A05(Function1 function1) {
        if (this.A01) {
            return;
        }
        function1.invoke(this.A00);
    }

    @NeverInline
    public final void A06(Function1 function1) {
        if (this.A01) {
            function1.invoke(this.A00);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Result)) {
            return false;
        }
        Result result = (Result) obj;
        if (this.A01 != result.A01) {
            return false;
        }
        Object obj2 = this.A00;
        Object obj3 = result.A00;
        return C24750yX.areEqual(obj2, obj3 != null ? obj3 : null);
    }

    public int hashCode() {
        int iA06 = AbstractC93734aB.A06(this.A01);
        Object obj = this.A00;
        return iA06 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        boolean z = this.A01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(z ? "Success(" : "Failure(");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
