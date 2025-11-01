package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.LAv */
/* loaded from: classes9.dex */
public final class C44897LAv extends C92Q {
    public final EffectItem A00;

    public C44897LAv(C8I3 c8i3, long j) {
        super(1);
        C44896LAu c44896LAu = new C44896LAu();
        c44896LAu.A0J = EnumC44898LAw.A01;
        c44896LAu.A0c = "No Mask";
        c44896LAu.A0Q = null;
        c44896LAu.A0r = String.valueOf(j);
        c44896LAu.A0L = c8i3;
        this.A00 = new EffectItem(c44896LAu);
    }

    @Override // p000X.C92Q
    public EffectItem A01() {
        return this.A00;
    }
}
