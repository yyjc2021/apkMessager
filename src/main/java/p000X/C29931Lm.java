package p000X;

import android.content.Context;

/* renamed from: X.1Lm */
/* loaded from: classes2.dex */
public final class C29931Lm implements InterfaceC76683fm, InterfaceC90544Kl {
    public boolean A00;
    public Context A01;
    public C0LR A02;
    public InterfaceC76673fl A03;
    public final int A04;
    public final AnonymousClass473 A05;
    public volatile Object A06;

    public C29931Lm(AnonymousClass473 anonymousClass473, int i) {
        this.A04 = i;
        this.A05 = anonymousClass473;
        this.A00 = true;
    }

    public static C2SN A00(AbstractC09640Lv abstractC09640Lv, C29931Lm c29931Lm, String str, double d) {
        abstractC09640Lv.A04(str, Double.valueOf(d));
        return (C2SN) c29931Lm.get();
    }

    @Override // p000X.InterfaceC76683fm
    public boolean BaP() {
        if (this.A06 != null || this.A01 != null || this.A03 != null) {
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
        if (this.A06 == null) {
            synchronized (this) {
                if (this.A06 == null) {
                    if (this.A00) {
                        this.A06 = C1C7.A04(this.A05, this.A04);
                    } else {
                        Context context = this.A01;
                        if (context == null && this.A03 == null && (c0lr = this.A02) != null && (context = c0lr.getContext()) == null) {
                            throw AnonymousClass001.A0P("Trying to inject an object without a valid context.  If this is in a fragment, you might be trying to inject stuff before the context is set!");
                        }
                        this.A06 = C1C7.A01(context, this.A03, this.A05, this.A04);
                    }
                }
            }
        }
        return this.A06;
    }

    @Override // p000X.InterfaceC76683fm
    public boolean isInitialized() {
        return this.A06 != null;
    }

    public C29931Lm(C0LR c0lr, AnonymousClass473 anonymousClass473, int i) {
        this.A00 = false;
        this.A04 = i;
        this.A05 = anonymousClass473;
        this.A03 = null;
        try {
            this.A01 = c0lr.getContext();
        } catch (NullPointerException unused) {
        }
        Context context = this.A01;
        c0lr = context != null ? null : c0lr;
        this.A02 = c0lr;
        if (context == null && c0lr != null && (c0lr instanceof C0N3)) {
            ((C0N3) c0lr).CmB(this);
        }
    }

    public C29931Lm(InterfaceC76673fl interfaceC76673fl, AnonymousClass473 anonymousClass473, int i) {
        this.A00 = false;
        this.A04 = i;
        this.A05 = anonymousClass473;
        this.A03 = interfaceC76673fl;
        if (interfaceC76673fl == null) {
            this.A03 = AbstractC272018e.A01(null).BBz();
        }
        this.A01 = null;
        this.A02 = null;
    }

    public C29931Lm(Context context, AnonymousClass473 anonymousClass473, int i) {
        this.A00 = false;
        this.A04 = i;
        this.A05 = anonymousClass473;
        this.A03 = null;
        this.A01 = context;
        this.A02 = null;
    }
}
