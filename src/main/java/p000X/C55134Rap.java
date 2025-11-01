package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.nio.channels.FileChannel;

/* renamed from: X.Rap, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55134Rap implements InterfaceC55778RpE {
    public final /* synthetic */ File A00;

    public C55134Rap(File file) {
        this.A00 = file;
    }

    @Override // p000X.InterfaceC55778RpE
    public FileChannel AeL() {
        return new FileInputStream(this.A00).getChannel();
    }
}
