package p000X;

import java.util.Map;

/* renamed from: X.Myv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48303Myv {
    public final Map A00 = AnonymousClass001.A0w();
    public final Map A01 = AnonymousClass001.A0w();

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ARModelPaths{mModelPathsByCapabilityMap=");
        sbA0k.append(this.A00);
        sbA0k.append("}\nSparkVisionModelPaths{mSparkVisionModelPathsByName=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}
