package p000X;

import com.facebook.falco.sampling.FFSamplingBridgeJava;
import java.io.InputStream;

/* renamed from: X.Tet */
/* loaded from: classes11.dex */
public final class C58913Tet implements C4ZA {
    public final /* synthetic */ C58782Tca A00;

    public C58913Tet(C58782Tca c58782Tca) {
        this.A00 = c58782Tca;
    }

    @Override // p000X.C4ZA
    public void C4q() {
        S30 s30 = this.A00.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        synchronized (s30.A0D) {
            s30.A07 = Long.MAX_VALUE;
        }
        FFSamplingBridgeJava.onUploadComplete(false, null, false);
    }

    @Override // p000X.C4ZA
    public void CYL(InputStream inputStream) {
        S30 s30 = this.A00.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        synchronized (s30.A0D) {
            s30.A07 = Long.MAX_VALUE;
        }
        FFSamplingBridgeJava.onUploadComplete(true, inputStream, false);
    }
}
