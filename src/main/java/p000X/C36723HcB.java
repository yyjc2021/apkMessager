package p000X;

import android.os.HandlerThread;

/* renamed from: X.HcB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36723HcB implements InterfaceC44374Kvc {
    public static final C36723HcB A00 = new C36723HcB();

    @Override // p000X.InterfaceC44374Kvc
    public /* bridge */ /* synthetic */ Object get() {
        HandlerThread handlerThreadA08 = AbstractC93744aC.A08("Bloks_ACQ_ReadWriteThread", 10);
        handlerThreadA08.start();
        return handlerThreadA08;
    }
}
