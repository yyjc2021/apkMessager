package p000X;

import java.util.AbstractMap;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Rfd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55327Rfd extends C0RQ implements Function1 {
    public static final C55327Rfd A00 = new C55327Rfd();

    public C55327Rfd() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C194999Ho c194999Ho = (C194999Ho) obj;
        C24750yX.A0G(c194999Ho, 0);
        Collection collectionValues = ((AbstractMap) c194999Ho.A02).values();
        C24750yX.A0C(collectionValues);
        return collectionValues;
    }
}
