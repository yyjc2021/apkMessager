package p000X;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KeN */
/* loaded from: classes8.dex */
public final class C43375KeN extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2546$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43375KeN(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f2546$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function1 function1;
        Object obj;
        switch (this.f2546$t) {
            case 0:
                int iOrdinal = ((EnumC39756IuP) this.A00).ordinal();
                if (iOrdinal == 0) {
                    function1 = ((IQL) this.A02).A05;
                    obj = this.A01;
                } else {
                    if (iOrdinal != 1) {
                        throw C18N.A16();
                    }
                    function1 = ((IQL) this.A02).A03;
                    obj = ((KPZ) this.A01).A03;
                }
                function1.invoke(obj);
                return C0Es.A00;
            case 1:
                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(((C38478IMx) this.A02).A03);
                ((C54212bL) this.A01).A04(spannableStringBuilderA0A, null, false);
                ((C201059gI) this.A00).A00(spannableStringBuilderA0A);
                return new SpannedString(spannableStringBuilderA0A);
            default:
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Attempting to assign conflicting values '");
                sbA0k.append(this.A00);
                sbA0k.append("' and '");
                sbA0k.append(this.A02);
                sbA0k.append("' to field '");
                sbA0k.append(((InterfaceC44503Kxl) this.A01).getName());
                return AnonymousClass001.A0g(sbA0k, '\'');
        }
    }
}
