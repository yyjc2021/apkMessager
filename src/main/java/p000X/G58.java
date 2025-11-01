package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G58 {
    public Number A02 = null;
    public String A06 = null;
    public Boolean A00 = null;
    public Boolean A01 = null;
    public Number A03 = null;
    public Number A04 = null;
    public String A05 = null;

    @NeverInline
    public G58() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
