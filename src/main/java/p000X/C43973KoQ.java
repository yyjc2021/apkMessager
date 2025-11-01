package p000X;

import com.facebook.wearable.manifest.Manifest;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KoQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43973KoQ extends C0RQ implements Function1 {
    public static final C43973KoQ A00 = new C43973KoQ();

    public C43973KoQ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Manifest manifest = (Manifest) obj;
        C24750yX.A0G(manifest, 0);
        return Integer.valueOf(manifest.getVersion());
    }
}
