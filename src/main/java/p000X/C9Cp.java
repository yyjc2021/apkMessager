package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.9Cp */
/* loaded from: classes5.dex */
public final class C9Cp extends C92Q {
    public final EffectItem A00;

    public C9Cp(EffectItem effectItem) {
        super(3);
        this.A00 = effectItem;
    }

    @Override // p000X.C92Q
    public boolean equals(Object obj) {
        C9Cp c9Cp;
        if (!(obj instanceof C9Cp) || (c9Cp = (C9Cp) obj) == null) {
            return false;
        }
        return C24750yX.areEqual(c9Cp.A00, this.A00);
    }

    @Override // p000X.C92Q
    public int hashCode() {
        return this.A00.hashCode();
    }
}
