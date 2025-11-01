package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.5Q0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5Q0 extends C0RQ implements Function1 {
    public static final C5Q0 A00 = new C5Q0();

    public C5Q0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int iIntValue;
        C5Q2 c5q2 = (C5Q2) obj;
        if (c5q2 == null) {
            throw AnonymousClass001.A0L("Mailbox callback is null for resolveThreadType");
        }
        Number number = c5q2.A00;
        Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
        String str = c5q2.A01;
        if (numValueOf == null || !((iIntValue = numValueOf.intValue()) == 0 || iIntValue == 1024 || (iIntValue == 4096 && str != null))) {
            throw AnonymousClass002.A05(number, "Received an unsupported thread type:", AnonymousClass001.A0k());
        }
        return new C7JK(iIntValue, str);
    }
}
