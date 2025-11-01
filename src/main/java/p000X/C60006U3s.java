package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3s */
/* loaded from: classes11.dex */
public final class C60006U3s extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f3479$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60006U3s(C23931BRi c23931BRi, String str, Function0 function0, Function0 function02, InterfaceC60216UDy interfaceC60216UDy, int i, int i2, boolean z) {
        super(2);
        this.f3479$t = i2;
        this.A01 = c23931BRi;
        this.A03 = function0;
        this.A04 = function02;
        this.A05 = str;
        this.A02 = interfaceC60216UDy;
        this.A06 = z;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C23931BRi c23931BRi = (C23931BRi) this.A01;
        Function0 function0 = (Function0) this.A03;
        Function0 function02 = (Function0) this.A04;
        TI4.A00(interfaceC10960SgA0R, c23931BRi, this.A05, function0, function02, (InterfaceC60216UDy) this.A02, AbstractC58458THb.A00(this.A00), this.A06);
        return C0Es.A00;
    }
}
