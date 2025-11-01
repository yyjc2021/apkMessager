package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.ComponentTree;

/* loaded from: classes6.dex */
public abstract class Cf1 {
    public static final void A00(Drawable drawable, C1GB c1gb, C1GB c1gb2, C1GB c1gb3, C41681s6 c41681s6, C187058r7 c187058r7, C187058r7 c187058r72, C187058r7 c187058r73, C187058r7 c187058r74, C187058r7 c187058r75, C187058r7 c187058r76, C44301x5 c44301x5, int i) {
        AnonymousClass065 anonymousClass065 = C25445Bwj.A08;
        C44301x5 c44301x52 = (C44301x5) anonymousClass065.A3k();
        if (c44301x52 == null) {
            c44301x52 = new C44301x5();
        }
        if (c1gb2 == null) {
            c44301x52.A01 = 0;
            c44301x52.A00 = 0;
        } else {
            AbstractC22360AkL.A1E(c1gb2, c41681s6, c44301x52, 0);
        }
        AbstractC22353AkE.A1M(c187058r75, c44301x52.A01);
        if (c1gb3 == null) {
            c44301x52.A01 = 0;
            c44301x52.A00 = 0;
        } else {
            AbstractC22360AkL.A1E(c1gb3, c41681s6, c44301x52, 0);
        }
        AbstractC22353AkE.A1M(c187058r76, c44301x52.A01);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A2P(c1gb);
        anonymousClass273A00.A1J(View.MeasureSpec.getSize(i));
        AbstractC165607oQ.A1N(anonymousClass273A00, c41681s6, C25445Bwj.class, "SwipeableListItemComponent");
        anonymousClass273A00.A1g(c41681s6.A0E(C25445Bwj.class, "SwipeableListItemComponent", 71235917));
        anonymousClass273A00.A1Q(drawable);
        ComponentTree componentTreeA00 = ComponentTree.A01(anonymousClass273A00.A2N(), c41681s6).A00();
        componentTreeA00.A0Q(c44301x52, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        c187058r7.A00 = componentTreeA00;
        AnonymousClass273 anonymousClass273A002 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A002.A2P(c1gb2);
        AnonymousClass273 anonymousClass273A003 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A003.A2P(c1gb);
        anonymousClass273A003.A1J(View.MeasureSpec.getSize(i));
        anonymousClass273A002.A2O(anonymousClass273A003);
        anonymousClass273A002.A2P(c1gb3);
        AbstractC165607oQ.A1N(anonymousClass273A002, c41681s6, C25445Bwj.class, "SwipeableListItemComponent");
        anonymousClass273A002.A1g(c41681s6.A0E(C25445Bwj.class, "SwipeableListItemComponent", 71235917));
        anonymousClass273A002.A1Q(drawable);
        c187058r72.A00 = ComponentTree.A01(anonymousClass273A002.A2N(), c41681s6).A00();
        int i2 = c44301x52.A01;
        AbstractC22353AkE.A1M(c187058r73, i2);
        int i3 = c44301x52.A00;
        AbstractC22353AkE.A1M(c187058r74, i3);
        if (c44301x5 != null) {
            c44301x5.A01 = i2;
            c44301x5.A00 = i3;
        }
        anonymousClass065.Cmm(c44301x52);
    }
}
