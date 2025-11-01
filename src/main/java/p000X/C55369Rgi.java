package p000X;

import kotlin.jvm.functions.Function2;

/* renamed from: X.Rgi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55369Rgi extends C0RQ implements Function2 {
    public static final C55369Rgi A00 = new C55369Rgi();

    public C55369Rgi() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        EnumC52202Pfk enumC52202Pfk = (EnumC52202Pfk) obj;
        EnumC52202Pfk enumC52202Pfk2 = (EnumC52202Pfk) obj2;
        C24750yX.A0I(enumC52202Pfk, enumC52202Pfk2);
        return Integer.valueOf(enumC52202Pfk.renderingOrder - enumC52202Pfk2.renderingOrder);
    }
}
