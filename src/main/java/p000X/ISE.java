package p000X;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISE extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    public ISE() {
        super("Icon");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A08(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ColorFilter porterDuffColorFilter;
        int i = this.A00;
        Drawable drawableMutate = this.A01;
        C24750yX.A0G(c41681s6, 0);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
        if (drawableMutate == null) {
            return null;
        }
        if (i != 0) {
            int level = drawableMutate.getLevel();
            Drawable.ConstantState constantState = drawableMutate.getConstantState();
            if (constantState != null) {
                drawableMutate = constantState.newDrawable(resourcesA0E).mutate();
            }
            C0AF c0af = AbstractC40536JId.A00;
            synchronized (c0af) {
                porterDuffColorFilter = (ColorFilter) AbstractC07690Bw.A00(c0af, i);
                if (porterDuffColorFilter == null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                    c0af.A08(i, porterDuffColorFilter);
                }
            }
            drawableMutate.setColorFilter(porterDuffColorFilter);
            if (drawableMutate instanceof LevelListDrawable) {
                drawableMutate.setLevel(level);
            }
        }
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableMutate, c41681s6, 0);
        c49312FhA0g.A2T(null);
        return c49312FhA0g.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A01, null};
    }
}
