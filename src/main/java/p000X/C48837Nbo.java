package p000X;

import android.webkit.ValueCallback;

/* renamed from: X.Nbo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48837Nbo implements ValueCallback {
    public final /* synthetic */ C48152Mul A00;
    public final /* synthetic */ C47911MqM A01;

    public C48837Nbo(C48152Mul c48152Mul, C47911MqM c47911MqM) {
        this.A01 = c47911MqM;
        this.A00 = c48152Mul;
    }

    @Override // android.webkit.ValueCallback
    public /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
        this.A01.A00.put(this.A00.A04, obj);
    }
}
