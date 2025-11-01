package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import java.io.File;

/* renamed from: X.Oj0, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51040Oj0 implements InterfaceC56067RvH {
    public final Kaleidoscope A00;

    public C51040Oj0(Kaleidoscope kaleidoscope) {
        C24750yX.A0G(kaleidoscope, 1);
        this.A00 = kaleidoscope;
    }

    @Override // p000X.InterfaceC56067RvH
    public InterfaceC55537Rk4 classify(File file, String str) {
        return this.A00.classify(file, (String) null);
    }
}
