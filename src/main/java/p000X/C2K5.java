package p000X;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2K5, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2K5 implements C2K3 {
    public final int A00;
    public final AnonymousClass065 A01;
    public final String A02;
    public final AtomicInteger A03;

    public C2K5(Object obj, int i) {
        Class cls;
        String name;
        C24750yX.A0G(obj, 1);
        this.A00 = i;
        this.A01 = new AnonymousClass065(i);
        this.A02 = (!(obj instanceof Class) || (cls = (Class) obj) == null || (name = cls.getName()) == null) ? obj.toString() : name;
        this.A03 = new AtomicInteger(0);
    }

    @Override // p000X.C2K3
    public Object A3l(C4E5 c4e5) {
        Object objA3k = this.A01.A3k();
        if (objA3k != null) {
            this.A03.decrementAndGet();
        }
        return objA3k;
    }

    @Override // p000X.C2K3
    public boolean BjV(Context context, C4E5 c4e5) {
        if (this.A03.get() < this.A00) {
            return Cmm(c4e5.AJp(context));
        }
        return false;
    }

    @Override // p000X.C2K3
    public boolean Cmm(Object obj) {
        C24750yX.A0G(obj, 0);
        try {
            boolean zCmm = this.A01.Cmm(obj);
            if (zCmm) {
                this.A03.incrementAndGet();
            }
            return zCmm;
        } catch (IllegalStateException e) {
            throw new IllegalStateException(AbstractC10760Rg.A0Z("Failed to release item to DefaultContentPool: ", this.A02), e);
        }
    }
}
