package p000X;

import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C50772Lo extends C0RQ implements Function0 {
    public static final C50772Lo A00 = new C50772Lo();

    public C50772Lo() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        return (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getSharedPreferences("migrate_store", 0);
    }
}
