package p000X;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.media.editing.filters.model.MessengerIgluFilter;
import com.facebook.messaging.montage.composer.guidelines.GuidelinesOverlayView;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.Hkb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37219Hkb extends GestureDetector.SimpleOnGestureListener {
    public final FbUserSession A00;
    public final /* synthetic */ C42348K4b A01;

    public C37219Hkb(FbUserSession fbUserSession, C42348K4b c42348K4b) {
        this.A01 = c42348K4b;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090 A[LOOP:1: B:35:0x008a->B:37:0x0090, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00() {
        boolean z;
        int i;
        ImmutableList immutableList;
        Iterator it;
        C40911JXo c40911JXo;
        C42348K4b c42348K4b = this.A01;
        C40994JaO c40994JaO = c42348K4b.A0W;
        if (C0DB.A01(c40994JaO.A01)) {
            c40911JXo = c42348K4b.A0Q;
            if (c40911JXo == null) {
                return;
            }
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!c42348K4b.A0S() && !c42348K4b.A0R() && !c42348K4b.A0O() && !c42348K4b.A0P()) {
                z = false;
                if (c42348K4b.A0Q()) {
                }
                i = 0;
                while (true) {
                    immutableList = c40994JaO.A01;
                    if (immutableList == null) {
                        break;
                    }
                    break;
                    break;
                    c42348K4b.A0C.requestFocus();
                    i++;
                }
                it = arrayListA0t.iterator();
                while (it.hasNext()) {
                }
                c40911JXo = c42348K4b.A0Q;
                if (c40911JXo != null) {
                    return;
                } else {
                    return;
                }
            }
            z = true;
            i = 0;
            while (true) {
                immutableList = c40994JaO.A01;
                if (immutableList == null || i >= immutableList.size()) {
                    break;
                }
                Layer layer = (Layer) c40994JaO.A01.get(i);
                if (i < c42348K4b.A0d.size()) {
                    ((AbstractC42001JtZ) C42348K4b.A08(c42348K4b, i)).A0F();
                }
                if (layer != null && layer.A04()) {
                    C40911JXo c40911JXo2 = c42348K4b.A0Q;
                    Preconditions.checkNotNull(c40911JXo2);
                    c40911JXo2.A01(false);
                    arrayListA0t.add(layer);
                }
                c42348K4b.A0C.requestFocus();
                i++;
            }
            it = arrayListA0t.iterator();
            while (it.hasNext()) {
                c40994JaO.A06(AbstractC36435HSq.A0w(it));
            }
            c40911JXo = c42348K4b.A0Q;
            if (c40911JXo != null || z) {
                return;
            }
        }
        JYV jyv = c40911JXo.A01.A0T;
        if (jyv != null) {
            C42349K4c c42349K4c = jyv.A00;
            CallerContext callerContext = C42349K4c.A1j;
            c42349K4c.A1L.A06(c42349K4c.A06);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 boolean, still in use, count: 1, list:
          (r1v1 boolean) from 0x0028: IF  (r1v1 boolean) != (wrap:boolean:NOT (r0v5 boolean) = 
          (wrap:boolean:0x0024: IGET (r1v1 boolean) = (r3v0 com.facebook.messaging.photos.editing.layer.Layer) A[DONT_GENERATE, FORCE_ASSIGN_INLINE, REMOVE, WRAPPED] com.facebook.messaging.photos.editing.layer.Layer.A0E boolean)
         A[WRAPPED])  -> B:10:0x002a A[HIDDEN]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(android.view.MotionEvent r6) {
        /*
            r5 = this;
            X.K4b r4 = r5.A01
            int r1 = p000X.AbstractC36435HSq.A0K(r6)
            int r0 = p000X.AbstractC36435HSq.A0L(r6)
            com.facebook.messaging.photos.editing.layer.Layer r3 = p000X.C42348K4b.A05(r4, r1, r0)
            if (r3 == 0) goto L32
            java.util.Map r0 = r4.A0f
            java.lang.Object r0 = r0.get(r3)
            com.google.common.base.Preconditions.checkNotNull(r0)
            r2 = 1
            X.JXo r0 = r4.A0Q
            if (r0 == 0) goto L31
            boolean r0 = r3.A05()
            if (r0 == 0) goto L31
            boolean r1 = r3.A0E
            r0 = r1 ^ 1
            if (r1 == r0) goto L31
            r3.A0E = r0
            X.Ivd r0 = p000X.EnumC39832Ivd.A04
            p000X.C41734Jmf.A00(r3, r0)
        L31:
            return r2
        L32:
            r5.A00()
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C37219Hkb.onDoubleTap(android.view.MotionEvent):boolean");
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        C40911JXo c40911JXo = this.A01.A0Q;
        if (c40911JXo != null) {
            c40911JXo.A01.A0a();
        }
        return super.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        C42348K4b c42348K4b = this.A01;
        if (!c42348K4b.A0p && !c42348K4b.A0m) {
            C40911JXo c40911JXo = c42348K4b.A0Q;
            if (c40911JXo == null || !C42041JuR.A0M(c40911JXo.A01) || !c42348K4b.A0j || f2 >= 0.0f) {
                C41630Jkl c41630Jkl = c42348K4b.A0S;
                if (c41630Jkl != null) {
                    if (c42348K4b.A0i) {
                        c41630Jkl.A01 = (C18O.A1T((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1))) ? 1.0f : 0.0f) - c41630Jkl.A04.A00;
                        c41630Jkl.A06.A08(f);
                        C41630Jkl.A00(c41630Jkl);
                        C113475Ty c113475Ty = c41630Jkl.A06;
                        c113475Ty.A06(0.0d);
                        c113475Ty.A07(c41630Jkl.A01);
                        c41630Jkl.A07 = true;
                        return true;
                    }
                }
            } else {
                C42041JuR c42041JuR = c42348K4b.A0Q.A01;
                if (C42041JuR.A0K(c42041JuR)) {
                    C42041JuR.A0A(c42041JuR.A0E, c42041JuR);
                    if (c42041JuR.A0U.A0D.getVisibility() != 0 && c42041JuR.A0s == EnumC39851Ivw.A0I) {
                        c42041JuR.A0j();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        C42348K4b c42348K4b = this.A01;
        if (c42348K4b.A0g) {
            return;
        }
        Layer layerA05 = C42348K4b.A05(c42348K4b, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
        if (layerA05 == null) {
            A00();
            return;
        }
        C40994JaO c40994JaO = c42348K4b.A0W;
        ImmutableList immutableList = c40994JaO.A01;
        if (immutableList == null || !immutableList.contains(layerA05)) {
            c40994JaO.A07(c40994JaO.A02(layerA05));
        } else {
            c42348K4b.A0f.get(layerA05);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0335  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        boolean z2;
        boolean zContains;
        C42041JuR c42041JuR;
        EnumC39851Ivw enumC39851Ivw;
        float f3 = -f;
        float f4 = -f2;
        C42348K4b c42348K4b = this.A01;
        if (!c42348K4b.A0p) {
            if (motionEvent2.getPointerCount() > 1) {
                AbstractC42001JtZ abstractC42001JtZ = c42348K4b.A0a;
                if (abstractC42001JtZ != null && c42348K4b.A0n) {
                    float fA0B = abstractC42001JtZ.A0B() + f3;
                    float fA0C = abstractC42001JtZ.A0C() + f4;
                    c42348K4b.A0a.A06.A0A(fA0B, fA0C);
                    C38792Ia7 c38792Ia7 = c42348K4b.A0U;
                    if (c38792Ia7 != null) {
                        c38792Ia7.A06.A0A(fA0B, fA0C);
                    }
                }
            } else {
                C41630Jkl c41630Jkl = c42348K4b.A0S;
                if (c41630Jkl != null && c42348K4b.A0i) {
                    if (motionEvent == null) {
                        C41630Jkl.A00(c41630Jkl);
                        return true;
                    }
                    if (c41630Jkl.A07) {
                        c41630Jkl.A07 = false;
                        c41630Jkl.A00 = 0.0f;
                        C41630Jkl.A00(c41630Jkl);
                    }
                    float f5 = c41630Jkl.A00;
                    float f6 = (f3 / c41630Jkl.A02) + f5;
                    c41630Jkl.A00 = f6;
                    if ((f6 <= 0.0f || f5 <= 0.0f) && (f6 >= 0.0f || f5 >= 0.0f)) {
                        boolean zA1T = C18O.A1T((f6 > 0.0f ? 1 : (f6 == 0.0f ? 0 : -1)));
                        C38288IEy c38288IEy = c41630Jkl.A04;
                        if (zA1T) {
                            MessengerIgluFilter messengerIgluFilterA00 = c38288IEy.A01.A00();
                            C24750yX.A0G(messengerIgluFilterA00, 0);
                            c38288IEy.A02 = messengerIgluFilterA00;
                            MessengerIgluFilter messengerIgluFilter = c38288IEy.A01;
                            C24750yX.A0G(messengerIgluFilter, 0);
                            c38288IEy.A03 = messengerIgluFilter;
                        } else {
                            MessengerIgluFilter messengerIgluFilter2 = MessengerIgluFilter.values()[((c38288IEy.A01.ordinal() + MessengerIgluFilter.values().length) - 1) % MessengerIgluFilter.values().length];
                            C24750yX.A0G(messengerIgluFilter2, 0);
                            c38288IEy.A03 = messengerIgluFilter2;
                            MessengerIgluFilter messengerIgluFilter3 = c38288IEy.A01;
                            C24750yX.A0G(messengerIgluFilter3, 0);
                            c38288IEy.A02 = messengerIgluFilter3;
                        }
                    }
                    float f7 = c41630Jkl.A00;
                    if (f7 < 0.0f) {
                        f7 += 1.0f;
                    }
                    c41630Jkl.A04.A00 = f7;
                    C41630Jkl.A01(c41630Jkl);
                    return true;
                }
            }
            return true;
        }
        ImmutableList immutableList = c42348K4b.A0W.A01;
        if (c42348K4b.A0S() || c42348K4b.A0P() || immutableList == null || immutableList.isEmpty()) {
            return false;
        }
        c42348K4b.A0s = true;
        C40911JXo c40911JXo = c42348K4b.A0Q;
        if (c40911JXo != null && (enumC39851Ivw = (c42041JuR = c40911JXo.A01).A0s) != EnumC39851Ivw.A0M && enumC39851Ivw != EnumC39851Ivw.A02 && enumC39851Ivw != EnumC39851Ivw.A0L) {
            C42041JuR.A0G(c42041JuR, EnumC39851Ivw.A0S);
        }
        C40781JSa c40781JSa = c42348K4b.A0R;
        if (c40781JSa != null) {
            int iA0K = AbstractC36435HSq.A0K(motionEvent2);
            int iA0L = AbstractC36435HSq.A0L(motionEvent2);
            View view = c40781JSa.A01;
            if (view.getVisibility() != 0) {
                zContains = false;
            } else {
                int x = (int) view.getX();
                int y = (int) view.getY();
                Rect rect = c40781JSa.A00;
                rect.set(x, y, view.getWidth() + x, view.getHeight() + y);
                zContains = rect.contains(iA0K, iA0L);
                C42348K4b c42348K4b2 = c40781JSa.A02.A0o;
                if (c42348K4b2.A0l != zContains && !c42348K4b2.A0k && c42348K4b2.A0A != null) {
                    c42348K4b2.A0k = true;
                    C113475Ty c113475Ty = new C113475Ty((C113465Tw) c42348K4b2.A0N.get());
                    c113475Ty.A05 = true;
                    c113475Ty.A09(C865641e.A03(40.0d, 3.0d));
                    c113475Ty.A06(c42348K4b2.A0A.getScaleX());
                    c42348K4b2.A0A.performHapticFeedback(1);
                    float scaleX = c42348K4b2.A0A.getScaleX();
                    c113475Ty.A07(zContains ? scaleX * 1.25f : (scaleX * 1.0f) / 1.25f);
                    c113475Ty.A0A(new C39045IfH(c42348K4b2, 4));
                    c42348K4b2.A0l = zContains;
                }
            }
            float eventTime = motionEvent2.getEventTime() - c42348K4b.A07;
            c42348K4b.A02 = AbstractC165607oQ.A01(motionEvent2.getX(), c42348K4b.A00) / eventTime;
            c42348K4b.A03 = AbstractC165607oQ.A01(motionEvent2.getY(), c42348K4b.A01) / eventTime;
            C40781JSa c40781JSa2 = c42348K4b.A0R;
            GuidelinesOverlayView guidelinesOverlayView = c40781JSa2.A03;
            if (guidelinesOverlayView.getVisibility() == 0) {
                C42348K4b c42348K4b3 = c40781JSa2.A02.A0o;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (c42348K4b3.A0T != null) {
                    for (EnumC39927IxA enumC39927IxA : EnumC39927IxA.values()) {
                        Float fA00 = c42348K4b3.A0T.A00(enumC39927IxA);
                        GuidelinesOverlayView guidelinesOverlayView2 = c42348K4b3.A0T;
                        int iA03 = AbstractC22359AkK.A03(enumC39927IxA);
                        int dimensionPixelSize = (iA03 == 4 || iA03 == 5) ? 0 : AbstractC36437HSs.A0S(guidelinesOverlayView2).getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
                        if (fA00 != null) {
                            C4GG it = c42348K4b3.A0d.iterator();
                            while (it.hasNext()) {
                                AbstractC42001JtZ abstractC42001JtZ2 = (AbstractC42001JtZ) it.next();
                                if (enumC39927IxA != EnumC39927IxA.A03 || c42348K4b3.A03 <= 0.1f || c42348K4b3.A0q) {
                                    if (enumC39927IxA != EnumC39927IxA.A04 || c42348K4b3.A02 <= 0.1f || c42348K4b3.A0t) {
                                        int iIntValue = fA00.intValue();
                                        boolean z3 = enumC39927IxA.isVertical;
                                        float fA002 = 0.0f;
                                        if (abstractC42001JtZ2 != null) {
                                            int i = 0;
                                            if (z3) {
                                                i = iIntValue;
                                                iIntValue = 0;
                                            }
                                            if (abstractC42001JtZ2.A06.A0I) {
                                                Rect rectA0Y = AbstractC36435HSq.A0Y();
                                                abstractC42001JtZ2.A05.getGlobalVisibleRect(rectA0Y);
                                                if (z3) {
                                                    int i2 = rectA0Y.left;
                                                    int i3 = rectA0Y.right;
                                                    if (i3 - i2 < 48) {
                                                        i2 = ((i3 + i2) - 48) / 2;
                                                        i3 = i2 + 48;
                                                    }
                                                    fA002 = C42348K4b.A00(i, i2, i3, dimensionPixelSize);
                                                } else {
                                                    int i4 = rectA0Y.top;
                                                    int i5 = rectA0Y.bottom;
                                                    if (i5 - i4 < 48) {
                                                        i4 = ((i5 + i4) - 48) / 2;
                                                        i5 = i4 + 48;
                                                    }
                                                    fA002 = C42348K4b.A00(iIntValue, i4, i5, dimensionPixelSize);
                                                }
                                            }
                                        }
                                        arrayListA0t.add(new C36995Hgk(enumC39927IxA, fA002));
                                    }
                                }
                            }
                        }
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                Iterator it2 = arrayListA0t.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    C36995Hgk c36995Hgk = (C36995Hgk) next;
                    if (!guidelinesOverlayView.A01 || AbstractC16250gj.A1H(EnumC39927IxA.A03, EnumC39927IxA.A04).contains(c36995Hgk.A01)) {
                        arrayListA0t2.add(next);
                    }
                }
                guidelinesOverlayView.A00 = arrayListA0t2;
                guidelinesOverlayView.invalidate();
            }
            C4GG it3 = c42348K4b.A0d.iterator();
            while (it3.hasNext()) {
                AbstractC42001JtZ abstractC42001JtZ3 = (AbstractC42001JtZ) it3.next();
                abstractC42001JtZ3.A01 = zContains;
                View view2 = abstractC42001JtZ3.A05;
                float f8 = abstractC42001JtZ3.A06.A01;
                if (zContains) {
                    f8 /= 3.0f;
                }
                view2.setAlpha(f8);
            }
        }
        View view3 = c42348K4b.A0B;
        float fA04 = AbstractC36435HSq.A04(view3) * 0.5f;
        float fA05 = AbstractC36435HSq.A05(view3) * 0.5f;
        float x2 = fA04 - motionEvent2.getX();
        GuidelinesOverlayView guidelinesOverlayView3 = c42348K4b.A0T;
        boolean z4 = false;
        if (guidelinesOverlayView3 != null && guidelinesOverlayView3.getVisibility() != 8 && Math.abs(x2) <= c42348K4b.A05) {
            z4 = true;
        }
        if (z4) {
            z = c42348K4b.A02 < 0.1f;
        }
        c42348K4b.A0t = z;
        float y2 = fA05 - motionEvent2.getY();
        GuidelinesOverlayView guidelinesOverlayView4 = c42348K4b.A0T;
        if (guidelinesOverlayView4 == null || guidelinesOverlayView4.getVisibility() == 8 || Math.abs(y2) > c42348K4b.A05) {
            z2 = false;
        } else {
            z2 = true;
            if (c42348K4b.A03 >= 0.1f) {
            }
        }
        c42348K4b.A0q = z2;
        C4GG it4 = immutableList.iterator();
        float fMax = f3;
        float fMax2 = f4;
        boolean z5 = true;
        boolean z6 = true;
        while (it4.hasNext()) {
            Layer layerA0w = AbstractC36435HSq.A0w(it4);
            Preconditions.checkNotNull(c42348K4b.A0f.get(layerA0w));
            float f9 = layerA0w.A03;
            float f10 = layerA0w.A04;
            float f11 = -fA04;
            if ((f9 <= f11 && f3 < 0.0f) || (f9 >= fA04 && f3 > 0.0f)) {
                fMax = 0.0f;
                z5 = false;
            }
            float f12 = -fA05;
            if ((f10 <= f12 && f4 < 0.0f) || (f10 >= fA05 && f4 > 0.0f)) {
                fMax2 = 0.0f;
                z6 = false;
            }
            float fMax3 = f9 + f3;
            float fMax4 = f10 + f4;
            if (f9 > f11 && f9 < fA04) {
                fMax3 = Math.max(f11, Math.min(fMax3, fA04));
            }
            if (f10 > f12 && f10 < fA05) {
                fMax4 = Math.max(f12, Math.min(fMax4, fA05));
            }
            if (fMax3 == fA04 && z5) {
                fMax = Math.min(fMax, fMax3 - f9);
            } else if (fMax3 == f11 && z5) {
                fMax = Math.max(fMax, fMax3 - f9);
            }
            if (fMax4 == fA05 && z6) {
                fMax2 = Math.min(fMax2, fMax4 - f10);
            } else if (fMax4 == f12 && z6) {
                fMax2 = Math.max(fMax2, fMax4 - f10);
            }
        }
        C4GG it5 = immutableList.iterator();
        while (it5.hasNext()) {
            Layer layerA0w2 = AbstractC36435HSq.A0w(it5);
            float f13 = layerA0w2.A03 + fMax;
            float f14 = layerA0w2.A04 + fMax2;
            if (c42348K4b.A0t) {
                f13 = 0.0f;
            }
            if (c42348K4b.A0q) {
                f14 = 0.0f;
            }
            layerA0w2.A0A(f13, f14);
        }
        c42348K4b.A00 = motionEvent2.getX();
        c42348K4b.A01 = motionEvent2.getY();
        c42348K4b.A07 = motionEvent2.getEventTime();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        AbstractC42001JtZ abstractC42001JtZA06;
        C42348K4b c42348K4b = this.A01;
        if (c42348K4b.A0g) {
            return false;
        }
        Layer layerA05 = C42348K4b.A05(c42348K4b, AbstractC36435HSq.A0K(motionEvent), AbstractC36435HSq.A0L(motionEvent));
        if (layerA05 == null) {
            A00();
            return false;
        }
        C40994JaO c40994JaO = c42348K4b.A0W;
        ImmutableList immutableList = c40994JaO.A01;
        if (immutableList == null || !immutableList.contains(layerA05)) {
            c40994JaO.A07(c40994JaO.A02(layerA05));
        } else if (layerA05.A0H && (abstractC42001JtZA06 = C42348K4b.A06(c42348K4b, layerA05)) != null) {
            abstractC42001JtZA06.A0E();
        }
        return true;
    }
}
