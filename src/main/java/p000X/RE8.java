package p000X;

import android.content.Context;
import com.google.common.base.Function;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class RE8 implements Supplier {

    /* renamed from: $t */
    public final int f3186$t;
    public final Object A00;

    public RE8(Object obj, int i) {
        this.f3186$t = i;
        this.A00 = obj;
    }

    public static ImmutableMap A00(Function values, ImmutableMap.Builder keyFunction, Iterator builder) {
        while (builder.hasNext()) {
            Object next = builder.next();
            keyFunction.put(values.apply(next), next);
        }
        try {
            return keyFunction.buildOrThrow();
        } catch (IllegalArgumentException e) {
            throw AbstractC10760Rg.A04(e.getMessage(), ". To index multiple values under a key, use Multimaps.index.");
        }
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        switch (this.f3186$t) {
            case 0:
                return this.A00;
            case 1:
                Object obj = this.A00;
                try {
                    List listA04 = AbstractC29301Ir.A04(new L7T(obj, 10), Arrays.asList(Locale.getISOCountries()));
                    L7T l7t = new L7T(obj, 9);
                    boolean z = listA04 instanceof Collection;
                    Iterator it = listA04.iterator();
                    return z ? A00(l7t, ImmutableMap.builderWithExpectedSize(listA04.size()), it) : A00(l7t, ECF.A15(), it);
                } catch (RuntimeException e) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Failed to construct a unique ISO3 index of items: ");
                    throw C18N.A0r(AnonymousClass001.A0b(AbstractC29301Ir.A04(new L7T(obj, 10), Arrays.asList(Locale.getISOCountries())), sbA0k), e);
                }
            case 2:
                return Integer.valueOf(((K7Q) this.A00).A00.A02());
            case 3:
                return new C54290Qzk((Context) this.A00);
            case 11:
                try {
                    return (InterfaceC56092Rvh) AbstractC50864Ofz.A0u((Class) this.A00);
                } catch (Exception e2) {
                    throw new IllegalStateException(e2);
                }
            default:
                return Long.valueOf(((C132946Mv) this.A00).A00);
        }
    }
}
