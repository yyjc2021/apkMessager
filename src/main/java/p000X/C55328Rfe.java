package p000X;

import java.util.AbstractMap;
import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Rfe, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55328Rfe extends C0RQ implements Function1 {
    public static final C55328Rfe A00 = new C55328Rfe();

    public C55328Rfe() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BTF btf = (BTF) obj;
        C24750yX.A0G(btf, 0);
        Collection collectionValues = ((AbstractMap) btf.A01).values();
        C24750yX.A0C(collectionValues);
        return collectionValues;
    }
}
