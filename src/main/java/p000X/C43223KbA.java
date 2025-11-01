package p000X;

import android.content.Context;

/* renamed from: X.KbA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43223KbA implements InterfaceC12750aj {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;

    public C43223KbA(Context context, int i) {
        this.A01 = context;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        return Integer.valueOf(this.A01.getResources().getDimensionPixelSize(this.A00));
    }
}
