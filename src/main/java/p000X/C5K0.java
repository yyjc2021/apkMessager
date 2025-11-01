package p000X;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5K0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5K0 {
    public final /* synthetic */ C111265Jo A00;

    public C5K0(C111265Jo c111265Jo) {
        this.A00 = c111265Jo;
    }

    public void A00(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        C111265Jo c111265Jo = this.A00;
        synchronized (c111265Jo) {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
            } catch (Throwable th) {
                C18960nH.A09(C111265Jo.class, "Error reading from storage, clearing accumulated vard", th, new Object[0]);
                C111265Jo.A01(c111265Jo);
            }
            if (dataInputStream.readInt() != 3) {
                throw C18N.A0k();
            }
            c111265Jo.A00 = dataInputStream.readLong();
            c111265Jo.A02 = dataInputStream.readLong();
            c111265Jo.A01 = dataInputStream.readLong();
            c111265Jo.A03 = dataInputStream.readLong();
            c111265Jo.A05 = dataInputStream.readLong();
            c111265Jo.A04 = dataInputStream.readLong();
            c111265Jo.A0H.A00(dataInputStream);
            c111265Jo.A0I.A00(dataInputStream);
            try {
                c111265Jo.A06 = dataInputStream.readLong();
                c111265Jo.A07 = dataInputStream.readLong();
            } catch (EOFException e) {
                C18960nH.A06(C111265Jo.class, "Error reading previous exo cache counts. Legit when upgrading", e);
            }
            List list = c111265Jo.A08;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
            c111265Jo.A08 = null;
        }
    }
}
