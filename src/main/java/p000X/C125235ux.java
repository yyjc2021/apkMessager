package p000X;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.5ux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125235ux implements InterfaceC164907mx {
    public final HashSet A00 = new HashSet();

    private final HashSet A00() {
        HashSet hashSet = this.A00;
        synchronized (hashSet) {
            if (hashSet.isEmpty()) {
                return null;
            }
            HashSet hashSet2 = new HashSet();
            hashSet2.addAll(hashSet);
            return hashSet2;
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String str2) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerAnnotate(i, i2, str, str2);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerEnd(int i, int i2, long j, long j2, short s) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerEnd(i, i2, j, j2, s);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerPoint(int i, int i2, String str, String str2, long j) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerPoint(i, i2, str, str2, j);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerStart(int i, int i2, long j) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerStart(i, i2, j);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, int i3) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerAnnotate(i, i2, str, i3);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, boolean z) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerAnnotate(i, i2, str, z);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, double d) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerAnnotate(i, i2, str, d);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, long j) {
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerAnnotate(i, i2, str, j);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String[] strArr) {
        C24750yX.A0G(strArr, 3);
        HashSet hashSetA00 = A00();
        if (hashSetA00 != null) {
            Iterator it = hashSetA00.iterator();
            while (it.hasNext()) {
                ((InterfaceC164907mx) it.next()).onMarkerAnnotate(i, i2, str, strArr);
            }
        }
    }
}
