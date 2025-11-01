package p000X;

import java.io.File;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Rgl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55372Rgl extends C0RQ implements Function2 {
    public static final C55372Rgl A00 = new C55372Rgl();

    public C55372Rgl() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(C24750yX.A01(((File) obj).lastModified(), ((File) obj2).lastModified()));
    }
}
