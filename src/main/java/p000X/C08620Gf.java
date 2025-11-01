package p000X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.0Gf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08620Gf implements InterfaceC16420iF {
    public final AtomicReference A00 = new AtomicReference(null);

    @Override // p000X.InterfaceC16420iF
    public void Bia(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg != null) {
            c08630Gg.A00.markerAnnotate(5505027, str, str2);
        }
    }

    @Override // p000X.InterfaceC16420iF
    public void Bie(String str, long j) {
        C24750yX.A0G(str, 0);
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg == null || c08630Gg.A01.put(str, AnonymousClass001.A0K()) != null) {
            return;
        }
        c08630Gg.A00.markerAnnotate(5505027, str, j);
    }

    @Override // p000X.InterfaceC16420iF
    public void Big(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg == null || c08630Gg.A01.put(str, AnonymousClass001.A0K()) != null) {
            return;
        }
        c08630Gg.A00.markerAnnotate(5505027, str, z);
    }

    @Override // p000X.InterfaceC16420iF
    public void Bin(String str, String str2) {
        C24750yX.A0G(str, 0);
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg != null) {
            c08630Gg.A00.markerPoint(5505027, str, str2);
        }
    }

    @Override // p000X.InterfaceC16420iF
    public void markerPoint(String str) {
        C24750yX.A0G(str, 0);
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg != null) {
            c08630Gg.A00.markerPoint(5505027, str);
        }
    }

    @Override // p000X.InterfaceC16420iF
    public void Bic(long j) {
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg != null) {
            c08630Gg.A00.markerAnnotate(5505027, "blockingComponentDuration", j);
        }
    }

    @Override // p000X.InterfaceC16420iF
    public void Bid(boolean z) {
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg != null) {
            c08630Gg.A00.markerAnnotate(5505027, "StringsIsFromCache", z);
        }
    }

    public C08620Gf(int i) {
    }

    @Override // p000X.InterfaceC16420iF
    public void Bif(String str, String str2) {
        boolean zA0V = C24750yX.A0V(str, str2);
        C08630Gg c08630Gg = (C08630Gg) this.A00.get();
        if (c08630Gg == null || c08630Gg.A01.put(str, Boolean.valueOf(zA0V)) != null) {
            return;
        }
        c08630Gg.A00.markerAnnotate(5505027, str, str2);
    }

    public C08620Gf() {
    }
}
