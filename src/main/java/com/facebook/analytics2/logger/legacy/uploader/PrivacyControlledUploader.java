package com.facebook.analytics2.logger.legacy.uploader;

import java.io.IOException;
import p000X.C40D;
import p000X.C863540g;
import p000X.C863640h;
import p000X.InterfaceC89934Hl;

/* loaded from: classes3.dex */
public class PrivacyControlledUploader implements InterfaceC89934Hl {
    public static final IOException A02 = new IOException("Upload is skipped due to privacy control.");
    public C40D A00;
    public InterfaceC89934Hl A01;

    @Override // p000X.InterfaceC89934Hl
    public void DJl(C863640h c863640h, C863540g c863540g) {
        this.A01.DJl(c863640h, c863540g);
    }
}
