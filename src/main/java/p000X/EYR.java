package p000X;

import java.util.Collections;

/* loaded from: classes7.dex */
public final class EYR extends C44n {
    public final String A00;

    public EYR(String str) {
        this.A00 = str;
    }

    @Override // p000X.C44n
    public Iterable A00() {
        return Collections.emptyList();
    }

    @Override // p000X.C44n
    public String A01() {
        return AbstractC10760Rg.A0Z(this.A00, " NOT NULL");
    }

    @Override // p000X.C44n
    public String[] A02() {
        return new String[0];
    }
}
