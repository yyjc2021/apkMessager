package p000X;

import android.util.LruCache;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.Orq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51370Orq extends LruCache {

    /* renamed from: $t */
    public final int f3098$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C51370Orq(C52864Puk c52864Puk, int i, int i2) {
        super(i);
        this.f3098$t = i2;
        this.A00 = c52864Puk;
    }

    @Override // android.util.LruCache
    public /* bridge */ /* synthetic */ void entryRemoved(boolean z, Object obj, Object obj2, Object obj3) {
        int i = this.f3098$t;
        C51725OzN c51725OzN = (C51725OzN) obj;
        InterfaceC56106Rw6 interfaceC56106Rw6 = (InterfaceC56106Rw6) obj2;
        C18P.A1I(c51725OzN, interfaceC56106Rw6);
        if (i == 0) {
            if (z) {
                try {
                    interfaceC56106Rw6.close();
                } catch (IOException unused) {
                }
                Object obj4 = ((C52864Puk) this.A00).A03.get(c51725OzN.A02);
                if (obj4 == null) {
                    throw AnonymousClass001.A0O();
                }
                LruCache lruCache = (LruCache) obj4;
                if (lruCache != null) {
                    lruCache.remove(c51725OzN);
                    return;
                }
                return;
            }
            return;
        }
        if (z) {
            try {
                interfaceC56106Rw6.close();
            } catch (IOException unused2) {
            } catch (Throwable th) {
                ((C52864Puk) this.A00).A02.remove(c51725OzN);
                throw th;
            }
            ((C52864Puk) this.A00).A02.remove(c51725OzN);
            return;
        }
        if (size() == 0) {
            HashMap map = ((C52864Puk) this.A00).A03;
            C07260Aa.A02(map).remove(c51725OzN.A02);
        }
    }
}
