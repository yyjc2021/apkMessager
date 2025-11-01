package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.3kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78213kE {
    public final C2CL A00;
    public final Map A01;
    public final Map A02;

    @NeverInline
    public C78213kE(C2CL c2cl) {
        this.A00 = c2cl;
        int i = c2cl.A08;
        if (i < 0) {
            throw AbstractC10760Rg.A03("maxSize must not be negative: ", i);
        }
        OL3 ol3 = new OL3();
        ol3.maxSize = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = ol3;
        this.A01 = C18N.A10();
    }
}
