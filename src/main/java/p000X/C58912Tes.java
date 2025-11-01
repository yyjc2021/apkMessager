package p000X;

import com.facebook.falco.sampling.FFSamplingBridgeJava;
import java.io.InputStream;

/* renamed from: X.Tes, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58912Tes implements C4ZA {
    @Override // p000X.C4ZA
    public void C4q() {
        FFSamplingBridgeJava.onUploadComplete(false, null, false);
    }

    @Override // p000X.C4ZA
    public void CYL(InputStream inputStream) {
        FFSamplingBridgeJava.onUploadComplete(true, inputStream, false);
    }
}
