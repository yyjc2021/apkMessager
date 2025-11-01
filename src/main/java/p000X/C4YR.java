package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.4YR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4YR extends C0RQ implements Function0 {
    public static final C4YR A00 = new C4YR();

    public C4YR() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Boolean.valueOf((System.currentTimeMillis() / 1000) - 1760335303 < 1209600);
    }
}
