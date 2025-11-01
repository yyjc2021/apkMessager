package p000X;

import android.net.Uri;
import android.util.LruCache;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.5co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C115945co implements InterfaceC55794Rpn {
    public final C115915ck A00;

    public C115945co(C115915ck c115915ck) {
        this.A00 = c115915ck;
    }

    @Override // p000X.InterfaceC55794Rpn
    public boolean BVl(Uri uri, String str, String str2, long j, long j2) {
        boolean z;
        C52864Puk c52864Puk = C54243Qyv.A0B;
        if (str2 != null && uri != null) {
            C51725OzN c51725OzN = new C51725OzN(uri);
            c51725OzN.A00 = 0;
            c51725OzN.A01 = 0;
            c51725OzN.A02 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C52864Puk c52864Puk2 = C54243Qyv.A0B;
            synchronized (c52864Puk2) {
                z = c52864Puk2.A00(c51725OzN) != null;
            }
            if (z) {
                return true;
            }
        }
        return this.A00.A01(uri, str2) != null;
    }

    @Override // p000X.InterfaceC55794Rpn
    public void D3J(String str, String str2) {
        C115915ck c115915ck = this.A00;
        if (str == null || str2 == null) {
            AbstractC103564sq.A01(0, "DashChunkMemoryCache", "Invalid input is given for setPrefetchFormatId");
            return;
        }
        AtomicReference atomicReference = c115915ck.A01;
        synchronized (atomicReference) {
            LruCache lruCache = (LruCache) atomicReference.get();
            if (lruCache != null) {
                lruCache.get(str);
            }
        }
    }
}
