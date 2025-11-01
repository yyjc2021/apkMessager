package p000X;

import android.content.Context;

/* renamed from: X.18d */
/* loaded from: classes2.dex */
public final class C271918d implements InterfaceC76683fm, InterfaceC90544Kl {
    public boolean A00;
    public Context A01;
    public C0LR A02;
    public InterfaceC76673fl A03;
    public final int A04;
    public volatile Object A05;

    public C271918d(int i) {
        this.A04 = i;
        this.A00 = true;
    }

    public static C271918d A00(int i) {
        return new C271918d(i);
    }

    @Override // p000X.InterfaceC76683fm
    public boolean BaP() {
        if (this.A05 != null || this.A00 || this.A01 != null || this.A03 != null) {
            return true;
        }
        C0LR c0lr = this.A02;
        return (c0lr == null || c0lr.getContext() == null) ? false : true;
    }

    @Override // p000X.InterfaceC90544Kl
    public synchronized void Cxp(Context context) {
        if (this.A01 == null) {
            this.A01 = context;
            this.A02 = null;
        }
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public Object get() {
        C0LR c0lr;
        if (this.A05 == null) {
            synchronized (this) {
                if (this.A05 == null) {
                    if (this.A00) {
                        this.A05 = AbstractC272018e.A05(this.A04);
                    } else {
                        Context context = this.A01;
                        if (context == null && this.A03 == null && (c0lr = this.A02) != null && (context = c0lr.getContext()) == null) {
                            throw AnonymousClass001.A0P("Trying to inject an object without a valid context.  If this is in a fragment, you might be trying to inject stuff before the context is set!");
                        }
                        this.A05 = AbstractC272018e.A08(context, this.A03, this.A04);
                    }
                }
            }
        }
        return this.A05;
    }

    @Override // p000X.InterfaceC76683fm
    public boolean isInitialized() {
        return this.A05 != null;
    }

    public C271918d(InterfaceC76673fl interfaceC76673fl, int i) {
        this.A00 = false;
        this.A04 = i;
        if (interfaceC76673fl == null) {
            InterfaceC76673fl interfaceC76673flA00 = ((C272318h) AbstractC272018e.A00.get()).A00();
            this.A03 = interfaceC76673flA00 == null ? C272518j.A01() : interfaceC76673flA00;
        } else {
            this.A03 = interfaceC76673fl;
        }
        this.A01 = null;
        this.A02 = null;
    }

    public C271918d(C0LR c0lr, int i) {
        this.A00 = false;
        this.A04 = i;
        try {
            this.A01 = c0lr.getContext();
        } catch (NullPointerException unused) {
        }
        Context context = this.A01;
        c0lr = context != null ? null : c0lr;
        this.A02 = c0lr;
        this.A03 = null;
        if (context == null && c0lr != null && (c0lr instanceof C0N3)) {
            ((C0N3) c0lr).CmB(this);
        }
    }

    public C271918d(Context context, int i) {
        this.A00 = false;
        this.A04 = i;
        this.A03 = null;
        this.A01 = context;
        this.A02 = null;
    }
}
