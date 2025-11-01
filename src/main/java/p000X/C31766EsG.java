package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EsG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31766EsG extends C0JW {
    public static final C31766EsG A02;
    public int A00;
    public ImmutableList A01;

    static {
        ImmutableList immutableListA0c = C18N.A0c();
        C31766EsG c31766EsG = new C31766EsG();
        c31766EsG.A01 = immutableListA0c;
        c31766EsG.A00 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02 = c31766EsG;
    }

    public C31766EsG(ImmutableList immutableList, int i) {
        this.A01 = immutableList;
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31766EsG) {
                C31766EsG c31766EsG = (C31766EsG) obj;
                if (!C24750yX.areEqual(this.A01, c31766EsG.A01) || this.A00 != c31766EsG.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + this.A00;
    }
}
