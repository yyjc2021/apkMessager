package p000X;

import java.util.HashSet;

/* renamed from: X.K3c */
/* loaded from: classes8.dex */
public final class C42323K3c implements InterfaceC164907mx {
    public C145346qT A00;
    public C4D5 A01;
    public volatile boolean A02;

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, boolean z) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerEnd(int i, int i2, long j, long j2, short s) {
        C4D5 c4d5 = this.A01;
        if (c4d5 == null || C4KQ.A00(i, i2) != c4d5.BHZ()) {
            return;
        }
        this.A02 = false;
        C125235ux c125235ux = this.A00.A00;
        synchronized (c125235ux) {
            HashSet hashSet = c125235ux.A00;
            synchronized (hashSet) {
                hashSet.remove(this);
            }
        }
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerPoint(int i, int i2, String str, String str2, long j) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerStart(int i, int i2, long j) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, double d) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, int i3) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String[] strArr) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, long j) {
    }

    @Override // p000X.InterfaceC164907mx
    public void onMarkerAnnotate(int i, int i2, String str, String str2) {
    }
}
