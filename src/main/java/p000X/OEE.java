package p000X;

import com.facebook.tigon.TigonBodyStream;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.iface.TigonErrorCode;
import java.io.IOException;

/* loaded from: classes9.dex */
public final class OEE implements Runnable {
    public static final String __redex_internal_original_name = "TigonHttpEntityBodyProvider$EntityReader";
    public final int A00;
    public final TigonBodyStream A01;
    public final /* synthetic */ C677335j A02;

    public OEE(TigonBodyStream tigonBodyStream, C677335j c677335j, int i) {
        this.A02 = c677335j;
        this.A01 = tigonBodyStream;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        try {
            TigonBodyStream tigonBodyStream = this.A01;
            C677335j c677335j = this.A02;
            tigonBodyStream.reportBodyLength((int) c677335j.A01());
            C44928LCv c44928LCv = new C44928LCv(tigonBodyStream, c677335j, this.A00);
            c677335j.A02.writeTo(c44928LCv);
            c44928LCv.A00();
            if (c44928LCv.A01) {
                return;
            }
            tigonBodyStream.writeEOM();
        } catch (IOException e) {
            this.A01.reportError(new TigonError(TigonErrorCode.FATAL_ERROR, "TigonHttpEntityBodyProviderDomain", 0, e.toString()));
        }
    }
}
