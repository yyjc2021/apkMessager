package p000X;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

/* loaded from: classes10.dex */
public final class QI9 {
    public final ByteArrayOutputStream A00;
    public final DataOutputStream A01;

    public QI9() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.A00 = byteArrayOutputStream;
        this.A01 = new DataOutputStream(byteArrayOutputStream);
    }
}
