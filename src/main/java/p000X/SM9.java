package p000X;

import android.graphics.drawable.ShapeDrawable;
import android.view.View;

/* loaded from: classes11.dex */
public final class SM9 extends SMD {
    public static final InterfaceC50541OXp A01 = new C59241Tkk(4);
    public final ShapeDrawable A00;

    public SM9(ShapeDrawable shapeDrawable, View view, NMM nmm) {
        super(view, nmm, shapeDrawable);
        this.A00 = shapeDrawable;
        A02();
        A01();
    }

    private void A01() {
        NFD nfd = this.A04;
        CallableC59793Txl.A02(nfd, SX7.A05, this, 11);
        CallableC59793Txl.A02(nfd, SX7.A09, this, 10);
    }

    private void A02() {
        this.A06.add(SUN.BACKGROUND);
    }

    public /* synthetic */ SM9(ShapeDrawable shapeDrawable, View view, C59241Tkk c59241Tkk, NMM nmm) {
        this(shapeDrawable, view, nmm);
    }
}
