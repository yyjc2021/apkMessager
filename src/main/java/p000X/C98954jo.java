package p000X;

import java.io.IOException;
import java.io.Writer;

/* renamed from: X.4jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C98954jo {
    public boolean A00;
    public boolean A01;
    public final Writer A02;

    public C98954jo(Writer writer) {
        this.A02 = writer;
    }

    public static void A00(C98954jo c98954jo) throws IOException {
        Writer writer;
        int i;
        if (c98954jo.A00) {
            writer = c98954jo.A02;
            i = 44;
        } else {
            c98954jo.A00 = true;
            writer = c98954jo.A02;
            i = 123;
        }
        writer.write(i);
    }

    public void A01(C0n4 c0n4) throws IOException {
        Writer writer;
        if (this.A01) {
            writer = this.A02;
            writer.write(44);
        } else {
            A00(this);
            writer = this.A02;
            writer.write("\"data\":[");
            this.A01 = true;
        }
        c0n4.A0B(writer);
    }
}
