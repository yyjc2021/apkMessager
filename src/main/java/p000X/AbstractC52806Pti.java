package p000X;

/* renamed from: X.Pti, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52806Pti {
    public RZZ A00() {
        return this instanceof C55393Rh9 ? ((C55393Rh9) this).A05 : ((C55392Rh8) this).A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("The field ");
        boolean z = this instanceof C55393Rh9;
        sbA0k.append(z ? ((C55393Rh9) this).A03 : ((C55392Rh8) this).A01);
        sbA0k.append(" (default value is ");
        return AnonymousClass001.A0a(z ? ((C55393Rh9) this).A02 : ((C55392Rh8) this).A00, sbA0k);
    }
}
