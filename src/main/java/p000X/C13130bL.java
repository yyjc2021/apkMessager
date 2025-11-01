package p000X;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0bL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C13130bL {
    public static C13130bL A02 = new C13130bL();
    public final List A00 = AnonymousClass001.A0t();
    public final AtomicBoolean A01 = new AtomicBoolean(true);

    public final void A00(InterfaceC13110bJ interfaceC13110bJ) {
        List list = this.A00;
        synchronized (list) {
            list.add(interfaceC13110bJ);
        }
    }
}
