package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.2rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61992rT extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f131$t;
    public final int A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61992rT(String str, int i, int i2) {
        super(0);
        this.f131$t = i2;
        this.A01 = str;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object objValueOf = this.A01;
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(this.A00);
        }
        return String.valueOf(objValueOf);
    }
}
