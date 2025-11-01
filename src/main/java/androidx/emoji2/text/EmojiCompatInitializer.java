package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p000X.AbstractC50865Og0;
import p000X.AnonymousClass001;
import p000X.C0SN;
import p000X.C0YF;
import p000X.C0Yl;
import p000X.C48877NcY;
import p000X.C52762Psx;
import p000X.C53770Qaj;
import p000X.C54182Qxo;
import p000X.C54183Qxp;
import p000X.C54185Qxr;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class EmojiCompatInitializer implements C0YF {
    @Override // p000X.C0YF
    public /* bridge */ /* synthetic */ Object create(Context context) {
        Object objA01;
        C54183Qxp c54183Qxp = new C54183Qxp();
        c54183Qxp.A00 = context.getApplicationContext();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C54182Qxo c54182Qxo = new C54182Qxo();
        if (C53770Qaj.A09 == null) {
            synchronized (C53770Qaj.A08) {
                if (C53770Qaj.A09 == null) {
                    C53770Qaj c53770Qaj = new C53770Qaj();
                    c53770Qaj.A06 = new ReentrantReadWriteLock();
                    c53770Qaj.A07 = 3;
                    c53770Qaj.A03 = c54183Qxp;
                    c53770Qaj.A00 = 1;
                    c53770Qaj.A02 = c54182Qxo;
                    c53770Qaj.A05 = new C0SN();
                    c53770Qaj.A04 = new C54185Qxr();
                    C52762Psx c52762Psx = new C52762Psx();
                    c52762Psx.A00 = c53770Qaj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c53770Qaj.A01 = c52762Psx;
                    ReadWriteLock readWriteLock = c53770Qaj.A06;
                    readWriteLock.writeLock().lock();
                    try {
                        if (c53770Qaj.A00 == 0) {
                            c53770Qaj.A07 = 0;
                        }
                        AbstractC50865Og0.A1X(readWriteLock);
                        if (c53770Qaj.A01() == 0) {
                            c53770Qaj.A01.A00();
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C53770Qaj.A09 = c53770Qaj;
                    } catch (Throwable th) {
                        AbstractC50865Og0.A1X(readWriteLock);
                        throw th;
                    }
                }
            }
        }
        C0Yl c0YlA00 = C0Yl.A00(context);
        synchronized (C0Yl.A03) {
            objA01 = c0YlA00.A01.get(ProcessLifecycleInitializer.class);
            if (objA01 == null) {
                objA01 = C0Yl.A01(c0YlA00, ProcessLifecycleInitializer.class, AnonymousClass001.A0x());
            }
        }
        Lifecycle lifecycle = ((LifecycleOwner) objA01).getLifecycle();
        lifecycle.addObserver(new C48877NcY(this, lifecycle, 0));
        return AnonymousClass001.A0K();
    }

    @Override // p000X.C0YF
    public List dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }
}
