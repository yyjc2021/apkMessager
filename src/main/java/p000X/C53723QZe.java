package p000X;

import com.facebook.inspiration.model.movableoverlay.InspirationDoodleState;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QZe */
/* loaded from: classes10.dex */
public final class C53723QZe {
    public float A00;
    public PeP A01;
    public EnumC40020Iyj A02;
    public Integer A03;
    public Set A04;

    public C53723QZe(InspirationDoodleState inspirationDoodleState) {
        this.A04 = AnonymousClass001.A0x();
        C2N6.A06(inspirationDoodleState);
        if (inspirationDoodleState == null) {
            throw AnonymousClass001.A0R("getBrushTypeID");
        }
        this.A02 = inspirationDoodleState.A02;
        this.A03 = inspirationDoodleState.A03;
        this.A01 = inspirationDoodleState.A01;
        this.A00 = inspirationDoodleState.A00;
        this.A04 = C18N.A0y(inspirationDoodleState.A04);
    }

    public void A00(int i) {
        this.A03 = Integer.valueOf(i);
        if (this.A04.contains("colorSelection")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("colorSelection");
    }

    public void A01(EnumC40020Iyj enumC40020Iyj) {
        this.A02 = enumC40020Iyj;
        if (this.A04.contains("brushTypeID")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A04);
        this.A04 = hashSetA0y;
        hashSetA0y.add("brushTypeID");
    }

    public C53723QZe() {
        this.A04 = AnonymousClass001.A0x();
        this.A00 = -1.0f;
    }
}
