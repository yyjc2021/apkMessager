package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.PvW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52908PvW {
    public static final C52875Puv A00(Function1 function1) {
        QJv qJv = new QJv();
        function1.invoke(qJv);
        QH7 qh7 = qJv.A04;
        boolean z = qJv.A01;
        boolean z2 = qJv.A02;
        int i = qJv.A00;
        boolean z3 = qJv.A03;
        int i2 = qh7.A00;
        int i3 = qh7.A01;
        C52875Puv c52875Puv = new C52875Puv();
        c52875Puv.A08 = z;
        c52875Puv.A07 = z2;
        c52875Puv.A04 = i;
        c52875Puv.A05 = false;
        c52875Puv.A06 = z3;
        c52875Puv.A00 = i2;
        c52875Puv.A01 = i3;
        c52875Puv.A02 = -1;
        c52875Puv.A03 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52875Puv;
    }
}
