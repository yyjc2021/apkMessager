package p000X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.7vP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169127vP extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;
    public C89744Gn A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public C169127vP() {
        super("HotLikeTouchDecoratorComponent");
        this.A03 = false;
    }

    public static final void A05(View view, C41681s6 c41681s6, AtomicBoolean atomicBoolean) {
        C89744Gn c89744Gn;
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        view.setPressed(true);
        atomicBoolean.set(true);
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn = ((C169127vP) c1gb).A02) == null) {
            return;
        }
        Integer num = C0RG.A00;
        C206519qr c206519qr = new C206519qr();
        c206519qr.A00 = num;
        c89744Gn.A00(c206519qr);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        Integer num;
        ViewParent parent;
        C1GB c1gb;
        C89744Gn c89744Gn2;
        boolean z2;
        int i = c89744Gn.A01;
        if (i == -1336101728) {
            C112665Pu c112665Pu = (C112665Pu) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            MotionEvent motionEvent = c112665Pu.A00;
            View view = c112665Pu.A01;
            C169167vT c169167vT = (C169167vT) AbstractC165617oR.A0K(c41681s6);
            boolean z3 = ((C169127vP) c4aq).A03;
            AtomicBoolean atomicBoolean = c169167vT.A00;
            C24750yX.A0G(motionEvent, 2);
            C18O.A1M(view, 3, atomicBoolean);
            if (!z3 && motionEvent.getAction() == 0) {
                A05(view, c41681s6, atomicBoolean);
            } else if (atomicBoolean.get()) {
                float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = -scaledTouchSlop;
                if (x < f || y < f || x >= (view.getRight() - view.getLeft()) + scaledTouchSlop) {
                    z = false;
                    if (motionEvent.getAction() != 1 && z) {
                        num = C0RG.A01;
                    } else if ((motionEvent.getAction() != 2 && !z) || motionEvent.getAction() == 3) {
                        num = C0RG.A0C;
                    }
                    parent = view.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    view.setPressed(false);
                    atomicBoolean.set(false);
                    c1gb = c41681s6.A02;
                    if (c1gb != null && (c89744Gn2 = ((C169127vP) c1gb).A02) != null) {
                        C206519qr c206519qr = new C206519qr();
                        c206519qr.A00 = num;
                        c89744Gn2.A00(c206519qr);
                    }
                } else {
                    z = true;
                    if (y >= (view.getBottom() - view.getTop()) + scaledTouchSlop) {
                    }
                    if (motionEvent.getAction() != 1) {
                        if (motionEvent.getAction() != 2) {
                            num = C0RG.A0C;
                            parent = view.getParent();
                            if (parent != null) {
                            }
                            view.setPressed(false);
                            atomicBoolean.set(false);
                            c1gb = c41681s6.A02;
                            if (c1gb != null) {
                                C206519qr c206519qr2 = new C206519qr();
                                c206519qr2.A00 = num;
                                c89744Gn2.A00(c206519qr2);
                            }
                        } else {
                            num = C0RG.A0C;
                            parent = view.getParent();
                            if (parent != null) {
                            }
                            view.setPressed(false);
                            atomicBoolean.set(false);
                            c1gb = c41681s6.A02;
                            if (c1gb != null) {
                            }
                        }
                    }
                }
            } else {
                z2 = false;
            }
            z2 = true;
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i != 71235917) {
                return null;
            }
            C41681s6 c41681s62 = c89744Gn.A00.A00;
            View view2 = ((C208549vb) obj).A00;
            AtomicBoolean atomicBoolean2 = ((C169167vT) AbstractC165617oR.A0K(c41681s62)).A00;
            z2 = true;
            C18O.A1L(atomicBoolean2, 1, view2);
            A05(view2, c41681s62, atomicBoolean2);
        }
        return Boolean.valueOf(z2);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A01;
        boolean z = this.A03;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 1);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        c2goA00.A1g(z ? c41681s6.A0E(C169127vP.class, "HotLikeTouchDecoratorComponent", 71235917) : null);
        c2goA00.A24(AnonymousClass277.ALL, i);
        c2goA00.A1i(c41681s6.A06(C1GE.A03, C169127vP.class, "HotLikeTouchDecoratorComponent", null, -1336101728));
        return c2goA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C169167vT();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C169167vT) abstractC64162vT).A00 = new AtomicBoolean();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, null, Integer.valueOf(this.A00), Boolean.valueOf(this.A03)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C169127vP c169127vP = (C169127vP) super.makeShallowCopy();
        c169127vP.A01 = AbstractC93754aD.A0R(c169127vP.A01);
        return c169127vP;
    }
}
