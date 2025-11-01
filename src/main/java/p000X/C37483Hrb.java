package p000X;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Hrb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37483Hrb extends C45T {
    public List A00;
    public List A01;
    public Function2 A02;
    public Function2 A03;

    @Override // p000X.C45T
    public int A02() {
        List list = this.A00;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // p000X.C45T
    public int A03() {
        List list = this.A01;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // p000X.C45T
    public boolean A04(int i, int i2) {
        List list;
        List list2 = this.A01;
        if (list2 == null || (list = this.A00) == null) {
            return false;
        }
        Object obj = list2.get(i);
        Object obj2 = list.get(i2);
        if (obj == obj2) {
            return true;
        }
        Function2 function2 = this.A02;
        return function2 != null ? AnonymousClass001.A1U(function2.invoke(obj, obj2)) : C24750yX.areEqual(obj, obj2);
    }

    @Override // p000X.C45T
    public boolean A05(int i, int i2) {
        List list;
        List list2 = this.A01;
        if (list2 == null || (list = this.A00) == null) {
            return false;
        }
        Object obj = list2.get(i);
        Object obj2 = list.get(i2);
        if (obj == obj2) {
            return true;
        }
        Function2 function2 = this.A03;
        return function2 != null ? AnonymousClass001.A1U(function2.invoke(obj, obj2)) : C24750yX.areEqual(obj, obj2);
    }
}
