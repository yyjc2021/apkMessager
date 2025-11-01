package p000X;

import com.google.common.base.Preconditions;

/* renamed from: X.8Xf */
/* loaded from: classes5.dex */
public final class C177848Xf {
    public final C2CD A00;
    public final C2CD[] A01;

    public C177848Xf(C2CD c2cd, C2CD[] c2cdArr) {
        if (c2cdArr == null) {
            Preconditions.checkNotNull(c2cdArr);
            throw C0RU.createAndThrow();
        }
        this.A01 = c2cdArr;
        this.A00 = c2cd;
    }
}
