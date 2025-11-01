package p000X;

import android.content.Context;

/* renamed from: X.1Bb */
/* loaded from: classes2.dex */
public final class C27801Bb implements InterfaceC76683fm, InterfaceC90544Kl {
    public Context A00;
    public C0LR A01;
    public final int A02;
    public volatile Object A03;

    public C27801Bb(C0LR c0lr, int i) {
        this.A02 = i;
        try {
            this.A00 = c0lr.getContext();
        } catch (NullPointerException unused) {
        }
        Context context = this.A00;
        c0lr = context != null ? null : c0lr;
        this.A01 = c0lr;
        if (context == null && c0lr != null && (c0lr instanceof C0N3)) {
            ((C0N3) c0lr).CmB(this);
        }
    }

    @Override // p000X.InterfaceC76683fm
    public boolean BaP() {
        if (this.A03 != null || this.A00 != null) {
            return true;
        }
        C0LR c0lr = this.A01;
        return (c0lr == null || c0lr.getContext() == null) ? false : true;
    }

    @Override // p000X.InterfaceC90544Kl
    public synchronized void Cxp(Context context) {
        if (this.A00 == null) {
            this.A00 = context;
            this.A01 = null;
        }
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public Object get() {
        C0LR c0lr;
        if (this.A03 == null) {
            synchronized (this) {
                if (this.A03 == null) {
                    Context context = this.A00;
                    if (context == null && (c0lr = this.A01) != null) {
                        context = c0lr.getContext();
                    }
                    if (context == null) {
                        throw AnonymousClass001.A0P("Trying to inject an object without a valid context.  If this is in a fragment, you might be trying to inject stuff before the context is set!");
                    }
                    this.A03 = C28231Dh.A01(context, this.A02);
                }
            }
        }
        return this.A03;
    }

    @Override // p000X.InterfaceC76683fm
    public boolean isInitialized() {
        return this.A03 != null;
    }

    public C27801Bb(Context context, int i) {
        this.A02 = i;
        this.A00 = context;
        this.A01 = null;
    }
}
