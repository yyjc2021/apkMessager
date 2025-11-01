package p000X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* renamed from: X.Hgg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36992Hgg extends C111655Li implements Animatable {
    public boolean A00;
    public final InterfaceC76573fZ A01;

    /* JADX WARN: Multi-variable type inference failed */
    public C36992Hgg(InterfaceC76573fZ interfaceC76573fZ) {
        super((Drawable) interfaceC76573fZ);
        this.A01 = interfaceC76573fZ;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.A00;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.A01.ChI();
        this.A00 = true;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.A01.pause();
        this.A00 = false;
    }
}
