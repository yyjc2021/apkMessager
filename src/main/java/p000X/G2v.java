package p000X;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G2v {
    public static final G2v A03;
    public Function A00;
    public ImmutableList A01;
    public ImmutableList A02;

    static {
        ImmutableList immutableListA0c = C18N.A0c();
        ImmutableList immutableListA0c2 = C18N.A0c();
        G2v g2v = new G2v();
        g2v.A02 = immutableListA0c;
        g2v.A01 = immutableListA0c2;
        g2v.A00 = H7Y.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A03 = g2v;
    }
}
