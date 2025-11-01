package p000X;

import java.io.Serializable;
import org.slf4j.LoggerFactory;

/* renamed from: X.3Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC72723Vy implements Serializable, InterfaceC75513dB {
    public static final long serialVersionUID = 7535258609338176893L;
    public String name;

    public Object readResolve() {
        return LoggerFactory.getLogger("NOP");
    }
}
