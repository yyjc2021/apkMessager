package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.2gH */
/* loaded from: classes2.dex */
public final class C56662gH {
    public final ImmutableMap A00;

    public C56662gH() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put(50, Integer.valueOf(C0CS.A03(contextA00.getResources(), 50.0f)));
        builder.put(80, Integer.valueOf(C0CS.A03(contextA00.getResources(), 80.0f)));
        builder.put(320, Integer.valueOf(C0CS.A03(contextA00.getResources(), 320.0f)));
        this.A00 = builder.build();
    }

    public final int A00() {
        return A02(80);
    }

    public final int A01() {
        return A02(50);
    }

    public int A02(Integer num) {
        return ((Number) this.A00.get(num)).intValue();
    }
}
