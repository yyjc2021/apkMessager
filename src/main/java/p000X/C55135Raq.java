package p000X;

import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* renamed from: X.Raq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55135Raq implements InterfaceC55778RpE {
    public final /* synthetic */ ParcelFileDescriptor A00;

    public C55135Raq(ParcelFileDescriptor parcelFileDescriptor) {
        this.A00 = parcelFileDescriptor;
    }

    @Override // p000X.InterfaceC55778RpE
    public FileChannel AeL() throws IOException {
        ParcelFileDescriptor parcelFileDescriptor = this.A00;
        if (parcelFileDescriptor.getStatSize() != -1) {
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor).getChannel();
        }
        parcelFileDescriptor.close();
        throw AnonymousClass002.A05(parcelFileDescriptor, "Not a file: ", AnonymousClass001.A0k());
    }
}
