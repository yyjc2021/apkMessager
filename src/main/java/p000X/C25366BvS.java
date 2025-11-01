package p000X;

import android.animation.Animator;
import android.animation.TimeAnimator;
import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.BvS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25366BvS extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A02;

    public C25366BvS() {
        super("RotatingReactionEmojiComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        Animator animator = ((C25558ByY) AbstractC165617oR.A0K(c41681s6)).A00;
        C24750yX.A0G(animator, 1);
        if (animator.isStarted()) {
            animator.end();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1803022739) {
            Animator animator = ((C25558ByY) AbstractC165617oR.A0K(c89744Gn.A00.A00)).A00;
            C24750yX.A0G(animator, 1);
            if (!animator.isStarted()) {
                C0ID.A00(animator);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25558ByY c25558ByY = (C25558ByY) AbstractC165617oR.A0K(c41681s6);
        int i = this.A00;
        int i2 = this.A01;
        Drawable drawable = this.A02;
        C45441zC c45441zC = c25558ByY.A01;
        AbstractC22360AkL.A1O(drawable, c45441zC);
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A2V();
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
        c49312FhA0g.A19(i);
        c49312FhA0g.A1J(i2);
        c49312FhA0g.A1W(c45441zC);
        c26uA0Q.A2P(c49312FhA0g.A2N());
        c26uA0Q.A1l(c41681s6.A0C(C25366BvS.class, "RotatingReactionEmojiComponent"));
        return c26uA0Q.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25558ByY();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25558ByY c25558ByY = (C25558ByY) abstractC64162vT;
        C45441zC c45441zC = new C45441zC(Float.valueOf(352.0f));
        TimeAnimator timeAnimator = new TimeAnimator();
        timeAnimator.setTimeListener(new DBH(c45441zC));
        c25558ByY.A00 = timeAnimator;
        c25558ByY.A01 = c45441zC;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A02, Integer.valueOf(this.A00), this.A01);
    }
}
