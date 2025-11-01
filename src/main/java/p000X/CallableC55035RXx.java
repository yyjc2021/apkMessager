package p000X;

import android.hardware.camera2.CaptureRequest;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: X.RXx, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class CallableC55035RXx implements Callable {

    /* renamed from: $t */
    public final int f3219$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public CallableC55035RXx(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f3219$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C53733QZw c53733QZwAT2;
        if (this.f3219$t == 0) {
            P3X p3x = (P3X) this.A00;
            CaptureRequest.Builder builder = (CaptureRequest.Builder) this.A01;
            C54482R7p c54482R7p = (C54482R7p) this.A02;
            boolean z = this.A03;
            QRJ qrj = p3x.A02;
            qrj.A01("exception_from_start");
            C52888PvA c52888PvA = qrj.A03;
            if (c52888PvA != null) {
                c52888PvA.A01(builder, c54482R7p);
            }
            C54055QnF c54055QnF = qrj.A04;
            if (c54055QnF == null) {
                return null;
            }
            c54055QnF.A0B(z, true);
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map.Entry entry = (Map.Entry) this.A02;
        entry.getValue();
        Iterator itA00 = C53778Qax.A00((C53778Qax) entry.getValue());
        while (itA00.hasNext()) {
            C52891PvD c52891PvD = (C52891PvD) itA00.next();
            C52857Pud c52857Pud = c52891PvD.A04;
            File file = c52857Pud.A01;
            URL url = c52857Pud.A02;
            try {
                if (c52891PvD.A02()) {
                    C06D.A02(null);
                    throw C0RU.createAndThrow();
                }
                if (c52891PvD.A04(this.A03)) {
                    AbstractC54086QoK.A09(AnonymousClass001.A1S(file), null);
                    InterfaceC56077RvR interfaceC56077RvR = (InterfaceC56077RvR) this.A00;
                    C06D.A02(interfaceC56077RvR);
                    AbstractC54086QoK.A08(file);
                    c53733QZwAT2 = interfaceC56077RvR.AT2(Uri.fromFile(file));
                    C06D.A02(c53733QZwAT2);
                } else {
                    InterfaceC56077RvR interfaceC56077RvR2 = (InterfaceC56077RvR) this.A01;
                    C06D.A02(interfaceC56077RvR2);
                    if (file != null) {
                        c53733QZwAT2 = interfaceC56077RvR2.AT2(Uri.fromFile(file));
                        C06D.A02(c53733QZwAT2);
                    } else if (url != null) {
                        c53733QZwAT2 = interfaceC56077RvR2.AT3(url);
                        C06D.A02(c53733QZwAT2);
                    }
                }
                arrayListA0t.add(c53733QZwAT2);
            } catch (IOException | IllegalArgumentException | NullPointerException | RuntimeException e) {
                throw e;
            }
        }
        return new AbstractMap.SimpleEntry(entry.getKey(), arrayListA0t);
    }
}
