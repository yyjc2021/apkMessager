package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.2Fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49412Fr {
    public String A00;
    public boolean A01;
    public final List A02 = new ArrayList();

    @NeverInline
    public final void A00(Object obj, Object obj2, AbstractC24230xQ abstractC24230xQ) {
        List list = this.A02;
        list.add(AbstractC49422Fs.A00(new C64382vs(1, obj, obj2, abstractC24230xQ), obj, new C61992rT(this.A00, list.size(), 2)));
    }

    public final void A01(Object obj, Object obj2, C0K0 c0k0) {
        List list = this.A02;
        list.add(AbstractC49422Fs.A00(new C64382vs(0, obj, obj2, c0k0), obj, new C61992rT(this.A00, list.size(), 1)));
    }

    public final void A02(Function2 function2, Object[] objArr) {
        C24750yX.A0G(objArr, 0);
        List list = this.A02;
        list.add(AbstractC49422Fs.A00(new C62762sk(function2, 0), objArr, new C61992rT(this.A00, list.size(), 0)));
    }

    public final void A03(Function3 function3, Object[] objArr) {
        List list = this.A02;
        list.add(AbstractC49422Fs.A00(new C62762sk(function3, 1), objArr, new C61992rT(this.A00, list.size(), 3)));
    }
}
