package p000X;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.6Nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133116Nm implements InterfaceC56106Rw6 {
    public Uri A00;
    public String A01;
    public final InterfaceC56106Rw6 A02;
    public final boolean A03;

    public C133116Nm(InterfaceC56106Rw6 interfaceC56106Rw6, boolean z) {
        this.A02 = interfaceC56106Rw6;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
        if (interfaceC55897Rrz != null) {
            this.A02.A7p(interfaceC55897Rrz);
        } else {
            AbstractC116205dI.A01(interfaceC55897Rrz);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A00;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) {
        if (this.A03 && this.A01 != null) {
            C6OD.A00(c6ob).A0P.put(C18M.A00(288), this.A01);
        }
        this.A00 = c6ob.A06;
        return this.A02.Cf9(c6ob);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        String str;
        if (this.A03) {
            InterfaceC56106Rw6 interfaceC56106Rw6 = this.A02;
            if (interfaceC56106Rw6 instanceof InterfaceC165177nU) {
                InterfaceC165177nU interfaceC165177nU = (InterfaceC165177nU) interfaceC56106Rw6;
                if (interfaceC165177nU.BAo() != null) {
                    List list = (List) interfaceC165177nU.BAo().get("ETag");
                    str = list != null ? (String) C18N.A0p(list) : null;
                }
                this.A01 = str;
            }
        }
        this.A02.close();
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        return this.A02.read(bArr, i, i2);
    }
}
