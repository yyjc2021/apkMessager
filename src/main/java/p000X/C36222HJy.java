package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.HJy */
/* loaded from: classes7.dex */
public final class C36222HJy extends C0RQ implements Function0 {
    public static final C36222HJy A00 = new C36222HJy();

    public C36222HJy() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        try {
            C0K4 c0k4 = GQ5.A01;
            return Class.forName(AnonymousClass000.A00(60));
        } catch (ClassNotFoundException e) {
            AbstractC95744e2.A01.A02("SystemPropertiesService", "Unable to access System Properties class", e);
            return null;
        }
    }
}
