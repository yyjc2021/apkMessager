package p000X;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170547xm extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public long A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;
    public C89744Gn A02;

    public C170547xm() {
        super("LongPressInterceptComponent");
        this.A00 = 500L;
    }

    public static final boolean A05(MotionEvent motionEvent, View view, AtomicReference atomicReference, long j) {
        if (SystemClock.uptimeMillis() - motionEvent.getDownTime() < j || atomicReference.get() == null) {
            return false;
        }
        float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float f = -scaledTouchSlop;
        return x >= f && y >= f && x < ((float) (view.getRight() - view.getLeft())) + scaledTouchSlop && y < ((float) (view.getBottom() - view.getTop())) + scaledTouchSlop;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        AtomicReference atomicReference;
        C1CI c1ciA0N;
        boolean zA05;
        RunnableC170577xp runnableC170577xp;
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1806852260) {
            C133776Qc c133776Qc = (C133776Qc) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = c133776Qc.A01;
            MotionEvent motionEvent = c133776Qc.A00;
            C170547xm c170547xm = (C170547xm) c4aq;
            AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s6.A0I();
            }
            C170567xo c170567xo = (C170567xo) anonymousClass260A0I.A00();
            long j = c170547xm.A00;
            atomicReference = c170567xo.A00;
            AtomicReference atomicReference2 = c170567xo.A01;
            AtomicReference atomicReference3 = c170567xo.A02;
            C24750yX.A0G(view, 2);
            C24750yX.A0G(motionEvent, 3);
            C24750yX.A0G(atomicReference, 4);
            C24750yX.A0G(atomicReference2, 5);
            C24750yX.A0G(atomicReference3, 6);
            c1ciA0N = (C1CI) C272118f.A01(16424);
            float scaledTouchSlop = ViewConfiguration.get(c41681s6.A0C).getScaledTouchSlop();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        float rawX = motionEvent.getRawX();
                        Object obj2 = atomicReference2.get();
                        C24750yX.A0C(obj2);
                        float fFloatValue = rawX - ((Number) obj2).floatValue();
                        float rawY = motionEvent.getRawY();
                        Object obj3 = atomicReference3.get();
                        C24750yX.A0C(obj3);
                        float fFloatValue2 = rawY - ((Number) obj3).floatValue();
                        if (Math.abs(fFloatValue) > scaledTouchSlop || Math.abs(fFloatValue2) > scaledTouchSlop) {
                        }
                    } else if (action != 3) {
                        RunnableC170577xp runnableC170577xp2 = (RunnableC170577xp) atomicReference.get();
                        if (runnableC170577xp2 != null) {
                            runnableC170577xp2.A03 = AbstractC93734aB.A1C(c41681s6);
                            runnableC170577xp2.A01 = AbstractC93734aB.A1C(view);
                            runnableC170577xp2.A00 = AbstractC93734aB.A1C(motionEvent);
                        }
                    }
                }
                runnableC170577xp = (RunnableC170577xp) atomicReference.getAndSet(null);
                if (runnableC170577xp != null) {
                }
                zA05 = false;
            } else {
                RunnableC170577xp runnableC170577xp3 = new RunnableC170577xp(motionEvent, view, c41681s6, atomicReference);
                RunnableC170577xp runnableC170577xp4 = (RunnableC170577xp) atomicReference.getAndSet(runnableC170577xp3);
                if (runnableC170577xp4 != null) {
                    c1ciA0N.A05(runnableC170577xp4);
                }
                c1ciA0N.A08(runnableC170577xp3, j);
                atomicReference2.set(Float.valueOf(motionEvent.getRawX()));
                atomicReference3.set(Float.valueOf(motionEvent.getRawY()));
            }
            zA05 = A05(motionEvent, view, atomicReference, j);
        } else {
            if (i != -1336101728) {
                if (i == -1048037474) {
                    C1GB.A04(c89744Gn, obj);
                }
                return null;
            }
            C112665Pu c112665Pu = (C112665Pu) obj;
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            View view2 = c112665Pu.A01;
            MotionEvent motionEvent2 = c112665Pu.A00;
            C170567xo c170567xo2 = (C170567xo) C1GB.A01(c41681s62).A00();
            long j2 = ((C170547xm) c4aq2).A00;
            atomicReference = c170567xo2.A00;
            C24750yX.A0G(view2, 2);
            C18O.A1M(motionEvent2, 3, atomicReference);
            c1ciA0N = AbstractC165627oS.A0N();
            int action2 = motionEvent2.getAction();
            if (action2 == 1 || action2 == 3) {
                runnableC170577xp = (RunnableC170577xp) atomicReference.getAndSet(null);
                if (runnableC170577xp != null) {
                    c1ciA0N.A05(runnableC170577xp);
                }
                zA05 = false;
            } else {
                RunnableC170577xp runnableC170577xp5 = (RunnableC170577xp) atomicReference.get();
                if (runnableC170577xp5 != null) {
                    runnableC170577xp5.A03 = AbstractC93734aB.A1C(c41681s62);
                    runnableC170577xp5.A01 = AbstractC93734aB.A1C(view2);
                    runnableC170577xp5.A00 = AbstractC93734aB.A1C(motionEvent2);
                }
                if (A05(motionEvent2, view2, atomicReference, j2)) {
                    RunnableC170577xp runnableC170577xp6 = (RunnableC170577xp) atomicReference.getAndSet(null);
                    if (runnableC170577xp6 != null) {
                        c1ciA0N.A05(runnableC170577xp6);
                    }
                    C1GB c1gb = c41681s62.A02;
                    if (c1gb != null && (c89744Gn2 = ((C170547xm) c1gb).A02) != null) {
                        C9sR c9sR = new C9sR();
                        c9sR.A01 = view2;
                        c9sR.A00 = motionEvent2;
                        c89744Gn2.A00(c9sR);
                    }
                }
                zA05 = true;
            }
        }
        return Boolean.valueOf(zA05);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C170567xo c170567xo = (C170567xo) anonymousClass260A0I.A00();
        C1GB c1gb = this.A01;
        AtomicReference atomicReference = c170567xo.A00;
        C24750yX.A0G(c1gb, 1);
        C24750yX.A0G(atomicReference, 4);
        RunnableC170577xp runnableC170577xp = (RunnableC170577xp) atomicReference.get();
        if (runnableC170577xp != null) {
            runnableC170577xp.A03 = AbstractC93734aB.A1C(c41681s6);
        }
        C2GO c2goA00 = C2GL.A00(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gb);
        c2goA00.A2P(c26uA01.A00);
        c2goA00.A2F(false);
        C1GE c1ge = C1GE.A03;
        c2goA00.A1e(c41681s6.A06(c1ge, C170547xm.class, "LongPressInterceptComponent", null, -1806852260));
        c2goA00.A1i(c41681s6.A06(c1ge, C170547xm.class, "LongPressInterceptComponent", null, -1336101728));
        return c2goA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C170567xo();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C170567xo c170567xo = (C170567xo) abstractC64162vT;
        AtomicReference atomicReference = new AtomicReference(null);
        Float fValueOf = Float.valueOf(0.0f);
        AtomicReference atomicReference2 = new AtomicReference(fValueOf);
        AtomicReference atomicReference3 = new AtomicReference(fValueOf);
        c170567xo.A00 = atomicReference;
        c170567xo.A01 = atomicReference2;
        c170567xo.A02 = atomicReference3;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{C18N.A0g(), this.A01, Long.valueOf(this.A00), AnonymousClass001.A0K()};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C170547xm c170547xm = (C170547xm) super.makeShallowCopy();
        c170547xm.A01 = AbstractC93754aD.A0R(c170547xm.A01);
        return c170547xm;
    }
}
