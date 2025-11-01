package p000X;

import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C120295li extends C0RQ implements Function1 {
    public static final C120295li A00 = new C120295li();

    public C120295li() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C56432fa c56432fa = (C56432fa) obj;
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(c56432fa);
            ImmutableList immutableListBuild = builder.build();
            C02M.A00(1670791188);
            return immutableListBuild;
        } catch (Throwable th) {
            C02M.A00(807527473);
            throw th;
        }
    }
}
