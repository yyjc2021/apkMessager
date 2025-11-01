package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public class OlK extends IOException {
    public final int reason;

    public OlK(String str, int i) {
        super(str);
        this.reason = i;
    }

    public OlK(String str, Throwable th, int i) {
        super(str, th);
        this.reason = i;
    }

    public OlK(Throwable th, int i) {
        super(th);
        this.reason = i;
    }

    public OlK() {
        this.reason = 2008;
    }
}
