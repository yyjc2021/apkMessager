package p000X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.60Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C60Z implements InterfaceC162507iq {
    public final C23J A00;
    public final ConcurrentHashMap A01 = new ConcurrentHashMap();

    public C60Z(C23J c23j) {
        this.A00 = c23j;
    }

    @Override // p000X.InterfaceC162507iq
    public Object getValue() {
        return this.A00.getValue();
    }
}
