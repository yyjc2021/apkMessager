package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RDX implements InterfaceC165167nT {
    public InterfaceC56106Rw6 A00;
    public final InterfaceC56106Rw6 A01;
    public final Map A02;

    public RDX(InterfaceC56106Rw6 interfaceC56106Rw6, Map map) {
        this.A01 = interfaceC56106Rw6;
        this.A02 = map;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        C24750yX.A0G(interfaceC55897Rrz, 0);
        this.A01.A7p(interfaceC55897Rrz);
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return null;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        InterfaceC56106Rw6 c6oc;
        C6OB c6ob2 = c6ob;
        C24750yX.A0G(c6ob2, 0);
        Map map = this.A02;
        String strA0h = null;
        if (map.size() == 1) {
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                strA0h = AnonymousClass001.A0h(itA0u);
            }
        } else {
            strA0h = (String) map.get(c6ob2.A08);
        }
        if (strA0h != null) {
            Uri uriA0S = AbstractC50864Ofz.A0S(strA0h);
            Map mapEmptyMap = Collections.emptyMap();
            if (uriA0S == null) {
                uriA0S = Uri.EMPTY;
            }
            long j = c6ob2.A02;
            long j2 = c6ob2.A04;
            long j3 = j - j2;
            long j4 = c6ob2.A03;
            if (j4 <= 0) {
                j4 = -1;
            }
            int i = c6ob2.A00;
            Object obj = c6ob2.A07;
            String str = c6ob2.A08;
            String str2 = str != null ? str : null;
            AbstractC116205dI.A04(uriA0S, "The uri must be set.");
            c6ob2 = new C6OB(uriA0S, obj, str2, mapEmptyMap, null, 1, i, j3, j2, j4);
            c6oc = new C6OC(false);
        } else {
            c6oc = this.A01;
        }
        this.A00 = c6oc;
        return c6oc.Cf9(c6ob2);
    }

    @Override // p000X.InterfaceC165167nT
    public void D68() {
    }

    @Override // p000X.InterfaceC165167nT
    public void D69() {
    }

    @Override // p000X.InterfaceC165167nT
    public void cancel() {
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A00;
        if (interfaceC56106Rw6 != null) {
            interfaceC56106Rw6.close();
            this.A00 = null;
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        C24750yX.A0G(bArr, 0);
        InterfaceC56106Rw6 interfaceC56106Rw6 = this.A00;
        if (interfaceC56106Rw6 != null) {
            return interfaceC56106Rw6.read(bArr, i, i2);
        }
        return -1;
    }
}
