package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TDZ {
    public Number A01 = null;
    public Boolean A00 = null;
    public String A03 = null;
    public String A05 = null;
    public String A04 = null;
    public String A02 = null;

    @NeverInline
    public TDZ() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
