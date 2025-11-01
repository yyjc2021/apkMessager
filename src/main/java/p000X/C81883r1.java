package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3r1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C81883r1 {
    public final C2JQ A00(Function0 function0, Function1 function1, int i) {
        C20U c20u = C81873r0.A04;
        Object objA00 = c20u.A00();
        if (objA00 == null) {
            objA00 = new C81873r0();
            c20u.A01(objA00);
        }
        C81873r0 c81873r0 = (C81873r0) objA00;
        if (i == c81873r0.A00) {
            if (c81873r0.A01 == null) {
                throw C18N.A0k();
            }
            function0.invoke();
            return C2JP.A00();
        }
        C2JQ c2jq = C2JP.A00;
        C2JQ c2jq2 = new C2JQ(6);
        C2JQ c2jq3 = c81873r0.A01;
        int i2 = c81873r0.A00;
        Function1 function12 = c81873r0.A02;
        try {
            c81873r0.A01 = c2jq2;
            c81873r0.A00 = i;
            c81873r0.A02 = function1;
            function0.invoke();
            return c2jq2;
        } finally {
            c81873r0.A00 = i2;
            c81873r0.A01 = c2jq3;
            c81873r0.A02 = function12;
        }
    }
}
