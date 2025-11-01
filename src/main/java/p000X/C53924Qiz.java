package p000X;

import com.facebook.inspiration.bottomtray.model.BottomTrayInspirationActionReason;
import com.facebook.inspiration.model.InspirationBottomTrayState;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.Qiz */
/* loaded from: classes10.dex */
public final class C53924Qiz {
    public int A00;
    public EnumC52254Piz A01;
    public EnumC52257PjC A02;
    public BottomTrayInspirationActionReason A03;
    public EnumC52258PjD A04;
    public Pg7 A05;
    public Pg7 A06;
    public Pg7 A07;
    public String A08;
    public String A09;
    public Set A0A;

    public C53924Qiz(InspirationBottomTrayState inspirationBottomTrayState) {
        this.A0A = AnonymousClass001.A0x();
        C2N6.A06(inspirationBottomTrayState);
        this.A00 = inspirationBottomTrayState.A00;
        this.A05 = inspirationBottomTrayState.A05;
        this.A01 = inspirationBottomTrayState.A01;
        this.A08 = inspirationBottomTrayState.A08;
        this.A06 = inspirationBottomTrayState.A06;
        this.A07 = inspirationBottomTrayState.A07;
        this.A09 = inspirationBottomTrayState.A09;
        this.A02 = inspirationBottomTrayState.A02;
        this.A03 = inspirationBottomTrayState.A03;
        this.A04 = inspirationBottomTrayState.A04;
        this.A0A = C18N.A0y(inspirationBottomTrayState.A0A);
    }

    public static void A00(C53924Qiz c53924Qiz, String str) {
        if (c53924Qiz.A0A.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(c53924Qiz.A0A);
        c53924Qiz.A0A = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A01(EnumC52257PjC enumC52257PjC) {
        this.A02 = enumC52257PjC;
        A00(this, "trayCloseReason");
    }

    public void A02(Pg7 pg7) {
        this.A06 = pg7;
        C2N6.A07(pg7, "openTrayType");
        A00(this, "openTrayType");
    }

    public void A03(Pg7 pg7) {
        this.A07 = pg7;
        C2N6.A07(pg7, "transitioningTrayType");
        A00(this, "transitioningTrayType");
    }

    public C53924Qiz() {
        this.A0A = AnonymousClass001.A0x();
        this.A09 = "alpha_top";
    }
}
