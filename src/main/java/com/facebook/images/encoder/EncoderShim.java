package com.facebook.images.encoder;

import android.graphics.Bitmap;
import java.io.File;
import java.io.OutputStream;
import p000X.C0M4;
import p000X.C271818c;
import p000X.InterfaceC44429KwX;
import p000X.InterfaceC55648RmB;
import p000X.InterfaceC55796Rpq;

/* loaded from: classes10.dex */
public class EncoderShim implements InterfaceC55796Rpq, InterfaceC44429KwX, InterfaceC55648RmB {
    public final C0M4 A00 = C271818c.A00(148478);
    public final C0M4 A01 = C271818c.A00(148481);

    @Override // p000X.InterfaceC55796Rpq
    public void AHD(Bitmap bitmap, File file, int i) {
        AHE(bitmap, file, i, false);
    }

    @Override // p000X.InterfaceC55796Rpq
    public boolean AHE(Bitmap bitmap, File file, int i, boolean z) {
        return ((InterfaceC55796Rpq) ((Bitmap.Config.ARGB_8888 == bitmap.getConfig() && z) ? this.A01 : this.A00).get()).AHE(bitmap, file, i, z);
    }

    @Override // p000X.InterfaceC44429KwX
    public boolean AHF(Bitmap bitmap, File file) {
        return ((AndroidSystemEncoder) this.A00.get()).AHF(bitmap, file);
    }

    @Override // p000X.InterfaceC44429KwX
    public boolean AHG(Bitmap bitmap, OutputStream outputStream) {
        return ((AndroidSystemEncoder) this.A00.get()).AHG(bitmap, outputStream);
    }

    @Override // p000X.InterfaceC55648RmB
    public boolean AHH(Bitmap bitmap, OutputStream outputStream) {
        return ((AndroidSystemEncoder) this.A00.get()).AHH(bitmap, outputStream);
    }
}
