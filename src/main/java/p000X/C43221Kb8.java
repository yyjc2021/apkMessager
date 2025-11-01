package p000X;

import android.view.PixelCopy;
import java.util.function.Consumer;

/* renamed from: X.Kb8, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43221Kb8 implements Consumer {
    public final /* synthetic */ InterfaceC09350Kg A00;

    public C43221Kb8(InterfaceC09350Kg interfaceC09350Kg) {
        this.A00 = interfaceC09350Kg;
    }

    @Override // java.util.function.Consumer
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        this.A00.resumeWith(Boolean.valueOf(AnonymousClass001.A1O(((PixelCopy.Result) obj).getStatus())));
    }
}
