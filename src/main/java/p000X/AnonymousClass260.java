package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.260 */
/* loaded from: classes2.dex */
public final class AnonymousClass260 implements Cloneable {
    public AbstractC56240Ryp A00;
    public AnonymousClass205 A01;
    public C89744Gn A02;
    public C2IG A03;
    public final C1GB A04;
    public final C41681s6 A05;
    public final InterfaceC44101Kr7 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public Map manualKeysCounter;

    public AnonymousClass260(C1GB c1gb, C41681s6 c41681s6, C89744Gn c89744Gn) {
        this.A04 = c1gb;
        this.A05 = c41681s6;
        this.A06 = c1gb instanceof AbstractC63432tz ? ((AbstractC63432tz) c1gb).A0O() : null;
        this.A07 = AnonymousClass016.A01(AnonymousClass261.A00);
        this.A02 = c89744Gn;
        this.A08 = AnonymousClass016.A01(AnonymousClass268.A00);
    }

    public final AbstractC64162vT A00() {
        C2IG c2ig = this.A03;
        if (c2ig != null) {
            return c2ig.A01;
        }
        return null;
    }

    public final void A01(C29G c29g) {
        C0K4 c0k4 = this.A08;
        List list = (List) c0k4.getValue();
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = (List) c0k4.getValue();
        C24750yX.A0G(list2, 0);
        List arrayList = c29g.A0g;
        if (arrayList == null) {
            arrayList = new ArrayList(list2.size());
            c29g.A0g = arrayList;
        }
        arrayList.addAll(list2);
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            C24750yX.A0K(objClone, "null cannot be cast to non-null type com.facebook.litho.ScopedComponentInfo");
            return objClone;
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
