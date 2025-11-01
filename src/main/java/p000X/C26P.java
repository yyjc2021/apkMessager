package p000X;

import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import java.util.Arrays;

/* renamed from: X.26P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C26P {
    public boolean A00 = false;
    public final C26O A01;
    public final SubscribeTopic A02;

    public C26P(C26O c26o, int i) {
        this.A02 = new SubscribeTopic("/t_p", i);
        this.A01 = c26o;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C26P) {
                C26P c26p = (C26P) obj;
                if (!this.A02.equals(c26p.A02) || this.A01 != c26p.A01 || this.A00 != c26p.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A02, this.A01, Boolean.valueOf(this.A00)});
    }
}
