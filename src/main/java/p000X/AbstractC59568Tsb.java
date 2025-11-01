package p000X;

import java.util.Iterator;

/* renamed from: X.Tsb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC59568Tsb implements Iterable, InterfaceC60211UDq {
    public String A00;

    public void close() {
        Iterator it = iterator();
        while (it.hasNext()) {
            ((InterfaceC60211UDq) it.next()).close();
        }
    }
}
