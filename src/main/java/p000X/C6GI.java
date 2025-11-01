package p000X;

import com.google.common.base.Functions$ToStringFunction;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Collections;

/* renamed from: X.6GI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6GI extends C44n {
    public final String A00;
    public final Collection A01;
    public final Collection A02;
    public final boolean A03;

    public C6GI(String str, Collection collection) {
        this(str, collection, false);
    }

    @Override // p000X.C44n
    public Iterable A00() {
        return AbstractC53412Zr.A01(Functions$ToStringFunction.INSTANCE, this.A02);
    }

    @Override // p000X.C44n
    public String A01() {
        String str;
        String strRepeat;
        if (this.A02.isEmpty()) {
            str = "(";
            strRepeat = Joiner.m405on(',').join(AbstractC53412Zr.A01(new C42723KIv(0), this.A01));
        } else {
            str = "(?";
            strRepeat = Strings.repeat(",?", r1.size() - 1);
        }
        return AbstractC10760Rg.A0x(this.A00, this.A03 ? " NOT" : "", " IN ", AbstractC10760Rg.A0k(str, strRepeat, ")"));
    }

    @Override // p000X.C44n
    @NeverInline
    public String[] A02() {
        return (String[]) AbstractC53412Zr.A0E(A00());
    }

    public C6GI(String str, Collection collection, boolean z) {
        Collection collectionEmptyList;
        this.A00 = str;
        if (collection != null) {
            if (collection.size() < 450) {
                collectionEmptyList = collection;
            } else {
                collectionEmptyList = Collections.emptyList();
            }
            this.A02 = collectionEmptyList;
            this.A01 = collection.size() < 450 ? Collections.emptyList() : collection;
            this.A03 = z;
            return;
        }
        Preconditions.checkNotNull(collection);
        throw C0RU.createAndThrow();
    }
}
