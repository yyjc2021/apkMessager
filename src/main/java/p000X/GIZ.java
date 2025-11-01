package p000X;

import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GIZ {
    public C35445GsN A00;
    public ImmutableList A01;
    public String A02;

    public GIZ(C35445GsN c35445GsN, ImmutableList immutableList, String str) {
        this.A00 = c35445GsN;
        this.A01 = immutableList;
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public GIZ(String str) {
        this.A00 = null;
        this.A01 = ImmutableList.m410of();
        this.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
