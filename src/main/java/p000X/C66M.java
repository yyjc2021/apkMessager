package p000X;

import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;

/* renamed from: X.66M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C66M extends C0RQ implements Function0 {
    public static final C66M A00 = new C66M();

    public C66M() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return Executors.newFixedThreadPool(4);
    }
}
