package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.3kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C78203kD {
    public final C2CL A00;
    public final Set A01;

    @NeverInline
    public C78203kD(C2CL c2cl) {
        this.A00 = c2cl;
        int i = c2cl.A07;
        if (i < 0) {
            throw AbstractC10760Rg.A03("maxSize must not be negative: ", i);
        }
        this.A01 = new C2CS(i);
    }
}
