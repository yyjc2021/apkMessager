package p000X;

import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.58F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C58F {
    public final AbstractC1518778s A00;
    public final C57E A01;
    public final HashMap A02;

    public C58F(HashMap map, AbstractC1518778s abstractC1518778s, C57E c57e) {
        this.A01 = c57e;
        this.A00 = abstractC1518778s;
        this.A02 = map;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C58F)) {
            return false;
        }
        C58F c58f = (C58F) obj;
        return this.A01 == c58f.A01 && this.A00 == c58f.A00;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.A01, this.A00});
    }
}
