package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25441Bwf extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A0C;
    public C89744Gn A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    public C25441Bwf() {
        super("CompoundButton");
        this.A0F = true;
        this.A03 = -1;
    }

    public static C23986BWi A05(C41681s6 c41681s6) {
        C25441Bwf c25441Bwf = new C25441Bwf();
        C23986BWi c23986BWi = new C23986BWi(c25441Bwf, c41681s6, 0, 0);
        c23986BWi.A03 = new String[]{"checkedDrawable", "fbUserSession", "uncheckedDrawable"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c23986BWi.A02 = bitSetA1D;
        c23986BWi.A00 = c25441Bwf;
        c23986BWi.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23986BWi;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(Long.toString(0L)));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -2098163384) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
            if (!((C25441Bwf) c4aq).A0H || !zA1b) {
                boolean z = !zA1b;
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22361AkM.A0H(0, z), "updateState:CompoundButton.updateCheckedState");
                }
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn2 = ((C25441Bwf) c1gb).A0D) != null) {
                    C27090Coh c27090Coh = new C27090Coh();
                    c27090Coh.A00 = view;
                    c27090Coh.A01 = z;
                    c89744Gn2.A00(c27090Coh);
                    return null;
                }
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 466811311) {
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                View view2 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                Object[] objArr = c89744Gn.A03;
                boolean zA1b2 = AbstractC165617oR.A1b(objArr, 0);
                boolean zA1b3 = AbstractC165617oR.A1b(objArr, 1);
                c0u5.A0Z(view2, accessibilityNodeInfoCompat);
                if (zA1b3) {
                    boolean z2 = !zA1b2;
                    accessibilityNodeInfoCompat.A0J(z2);
                    accessibilityNodeInfoCompat.A0L(z2);
                } else {
                    accessibilityNodeInfoCompat.A0J(true);
                }
                accessibilityNodeInfoCompat.A0K(zA1b2);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0040  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C25509Bxl c25509Bxl = (C25509Bxl) AbstractC165617oR.A0K(c41681s6);
        Drawable drawable = this.A08;
        Drawable drawable2 = this.A0A;
        Boolean bool = this.A0E;
        int i = this.A01;
        int i2 = this.A00;
        int i3 = this.A06;
        int i4 = this.A05;
        Drawable drawable3 = this.A07;
        Drawable drawable4 = this.A09;
        ImageView.ScaleType scaleType = this.A0B;
        C89744Gn c89744GnA0G = null;
        int i5 = this.A03;
        int i6 = this.A04;
        int i7 = this.A02;
        boolean z2 = this.A0H;
        boolean z3 = this.A0F;
        Boolean bool2 = c25509Bxl.A00;
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null) {
            z = ((C25441Bwf) c1gb).A0D != null;
        }
        if (drawable2 == null) {
            drawable2 = drawable;
        }
        if (bool == null) {
            bool = bool2;
        }
        boolean zBooleanValue = bool.booleanValue();
        if (!zBooleanValue) {
            i2 = i4;
            if (z) {
                i2 = i3;
            }
        } else if (z) {
            i2 = i;
        }
        C94094an c94094anA05 = C94084am.A05(c41681s6);
        if (zBooleanValue) {
            drawable2 = drawable;
        }
        C94084am c94084am = c94094anA05.A00;
        c94084am.A09 = drawable2;
        c94084am.A02 = i5;
        c94084am.A00 = i2;
        c94084am.A06 = null;
        c94084am.A0G = null;
        c94084am.A05 = i6;
        c94084am.A0C = scaleType;
        c94084am.A01 = i7;
        c94084am.A08 = null;
        c94094anA05.A2H(z3);
        if (z3 && z && (!z2 || !zBooleanValue)) {
            c89744GnA0G = c41681s6.A0G(C25441Bwf.class, "CompoundButton", AbstractC93744aC.A1a(zBooleanValue), -2098163384);
        }
        c94094anA05.A1a(c89744GnA0G);
        if (zBooleanValue) {
            drawable4 = drawable3;
        }
        c94094anA05.A1Q(drawable4);
        c94094anA05.A28(z2 ? "android.widget.RadioButton" : "android.widget.CompoundButton");
        if (z3) {
            c94094anA05.A1h(c41681s6.A0G(C25441Bwf.class, "CompoundButton", new Object[]{Boolean.valueOf(zBooleanValue), Boolean.valueOf(z2)}, 466811311));
        }
        return c94094anA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25509Bxl();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25509Bxl) abstractC64162vT).A00 = Boolean.valueOf(this.A0G);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A0F), this.A0E, this.A07, null, this.A08, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A02), this.A0C, Integer.valueOf(this.A03), Boolean.valueOf(this.A0G), Boolean.valueOf(this.A0H), this.A0B, null, Integer.valueOf(this.A04), null, this.A09, null, this.A0A, Integer.valueOf(this.A05), Integer.valueOf(this.A06), null};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
