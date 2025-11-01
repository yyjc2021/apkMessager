package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.0ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18160ll implements C0MR {

    /* renamed from: $t */
    public final int f8$t;
    public final Object A00;

    @NeverInline
    public C18160ll(Object obj, int i) {
        this.f8$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0MR
    public Iterator iterator() {
        switch (this.f8$t) {
            case 0:
                return ((Iterable) this.A00).iterator();
            case 1:
                return C0KN.A0E((Function2) this.A00);
            case 2:
                C0MR c0mr = (C0MR) this.A00;
                C24750yX.A0G(c0mr, 0);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C09O.A0B(arrayListA0t, c0mr);
                C0VB.A01(arrayListA0t);
                return arrayListA0t.iterator();
            default:
                CharSequence charSequence = (CharSequence) this.A00;
                C18650mb c18650mb = new C18650mb();
                c18650mb.A04 = charSequence;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c18650mb;
        }
    }
}
