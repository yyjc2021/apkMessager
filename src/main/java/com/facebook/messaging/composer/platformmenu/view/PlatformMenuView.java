package com.facebook.messaging.composer.platformmenu.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuHandleBarRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuSendMessageRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.BitSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C03H;
import p000X.C0CS;
import p000X.C0ID;
import p000X.C0JZ;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C113595Um;
import p000X.C136646ar;
import p000X.C136916bJ;
import p000X.C136926bK;
import p000X.C152547Bn;
import p000X.C180208df;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C22801Art;
import p000X.C22802Aru;
import p000X.C22803Arw;
import p000X.C22808As2;
import p000X.C22813As7;
import p000X.C22814As8;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.C52082Sn;
import p000X.C56332fO;
import p000X.C62112rg;
import p000X.EnumC77883jb;

/* loaded from: classes6.dex */
public final class PlatformMenuView extends CustomLinearLayout {
    public int A00;
    public int A01;
    public LithoView A02;
    public C22814As8 A03;
    public boolean A04;
    public int A05;
    public VelocityTracker A06;
    public boolean A07;
    public final C52082Sn A08;
    public final FbUserSession A09;
    public final boolean A0A;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformMenuView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A08 = new C52082Sn();
        this.A04 = true;
        this.A09 = AbstractC22362AkN.A0B(AbstractC93734aB.A0B(this));
        this.A0A = C18N.A1X(C1CO.A03(), 72341066174437846L);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        this.A02 = lithoViewA0N;
        addView(lithoViewA0N);
    }

    public static final int A00(PlatformMenuView platformMenuView) {
        LithoView lithoView = platformMenuView.A02;
        if (lithoView != null) {
            return lithoView.getLayoutParams().height;
        }
        AbstractC22352AkD.A12();
        throw C0RU.createAndThrow();
    }

    public static final int A01(PlatformMenuView platformMenuView) {
        int i = platformMenuView.A01;
        Context context = platformMenuView.getContext();
        if (i < 4) {
            C24750yX.A0C(context);
            return C0CS.A00(context, ((platformMenuView.A01 + (platformMenuView.A07 ? 1 : 0)) * 48) + 18 + 2);
        }
        C24750yX.A0C(context);
        int iA00 = C0CS.A00(context, 48.0f);
        int iA002 = C0CS.A00(context, 164.0f);
        double d = iA002 + (iA00 * 0.55d);
        return d < ((double) A00(platformMenuView)) ? (int) d : iA002;
    }

    private final void A02(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.A06;
        if (velocityTracker != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
            velocityTracker.addMovement(motionEventObtain);
        }
    }

    public static final void A03(PlatformMenuView platformMenuView, int i) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(platformMenuView.getLayoutParams().height, i);
        valueAnimatorOfInt.setDuration(100L);
        C22808As2.A01(valueAnimatorOfInt, platformMenuView, 2);
        C0ID.A00(valueAnimatorOfInt);
    }

    public final void A0F(FbUserSession fbUserSession, C113595Um c113595Um, EnumC77883jb enumC77883jb, C136926bK c136926bK, MigColorScheme migColorScheme, ImmutableList immutableList) {
        PlatformMenuSendMessageRow platformMenuSendMessageRow;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(immutableList, enumC77883jb);
        C24750yX.A0G(c136926bK, 3);
        int iA03 = AbstractC22357AkI.A03(c113595Um, migColorScheme, 4);
        EnumC77883jb enumC77883jb2 = EnumC77883jb.A02;
        this.A04 = AbstractC93744aC.A1X(enumC77883jb, enumC77883jb2);
        int iA00 = C0CS.A00(AbstractC93734aB.A0B(this), enumC77883jb != enumC77883jb2 ? (immutableList.size() * 48) + 18 + 2 : 66);
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        lithoView.getLayoutParams().height = Math.min(iA00, (int) (c113595Um.A05() * 0.5f));
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                platformMenuSendMessageRow = null;
                break;
            }
            PlatformMenuRow platformMenuRow = (PlatformMenuRow) c4ggA0e.next();
            if (platformMenuRow instanceof PlatformMenuSendMessageRow) {
                platformMenuSendMessageRow = (PlatformMenuSendMessageRow) platformMenuRow;
                break;
            }
        }
        this.A07 = platformMenuSendMessageRow != null;
        C22803Arw c22803Arw = new C22803Arw(lithoView.A0A, new C22801Art());
        C22801Art c22801Art = c22803Arw.A01;
        c22801Art.A00 = fbUserSession;
        BitSet bitSet = c22803Arw.A02;
        bitSet.set(1);
        c22803Arw.A0K();
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e2 = C18N.A0e(immutableList);
        while (c4ggA0e2.hasNext()) {
            Object next = c4ggA0e2.next();
            if (!(next instanceof PlatformMenuHandleBarRow) && !(next instanceof PlatformMenuSendMessageRow)) {
                builderA0x.add(next);
            }
        }
        c22801Art.A08 = C1C4.A01(builderA0x);
        bitSet.set(4);
        c22801Art.A03 = c136926bK;
        bitSet.set(3);
        c22801Art.A02 = enumC77883jb;
        bitSet.set(6);
        c22801Art.A07 = migColorScheme;
        bitSet.set(0);
        c22801Art.A01 = this.A08;
        bitSet.set(iA03);
        c22801Art.A06 = new C22802Aru(this);
        bitSet.set(2);
        c22801Art.A04 = enumC77883jb == enumC77883jb2 ? null : new PlatformMenuHandleBarRow();
        c22801Art.A05 = platformMenuSendMessageRow;
        AbstractC165627oS.A1F(c22803Arw, bitSet, c22803Arw.A03, 7);
        lithoView.A11(c22801Art);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0109 A[PHI: r1
      0x0109: PHI (r1v15 int) = (r1v31 int), (r1v32 int) binds: [B:69:0x0106, B:75:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017b  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v12, types: [X.2Sn, X.44v] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r1v17, types: [float] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C22814As8 c22814As8;
        int i;
        int i2;
        C24750yX.A0G(motionEvent, 0);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (this.A04) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            int rawY = (int) motionEvent.getRawY();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ?? actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.A05 = rawY;
                VelocityTracker velocityTracker = this.A06;
                if (velocityTracker == null) {
                    this.A06 = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                A02(motionEvent);
                return zDispatchTouchEvent;
            }
            boolean z = true;
            if (actionMasked == 1) {
                try {
                    if (this.A06 != null) {
                        A02(motionEvent);
                        VelocityTracker velocityTracker2 = this.A06;
                        if (velocityTracker2 != null) {
                            velocityTracker2.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        }
                        float yVelocity = this.A06.getYVelocity(pointerId);
                        VelocityTracker velocityTracker3 = this.A06;
                        if (velocityTracker3 != null) {
                            velocityTracker3.recycle();
                        }
                        this.A06 = null;
                        if (!this.A0A || (actionMasked = layoutParams.height) >= A01(this)) {
                            ?? Abs = Math.abs(yVelocity);
                            if (Abs > 100.0f) {
                                i = Abs;
                                actionMasked = Abs;
                                if (yVelocity <= 0.0f) {
                                    z = false;
                                    actionMasked = i;
                                }
                                c22814As8 = this.A03;
                                if (c22814As8 != null) {
                                    if (z) {
                                        actionMasked = this.A08;
                                        actionMasked.A05(0, true);
                                        ReqContext reqContextA04 = C03H.A04("ComponentPlatformMenuController", 0);
                                        try {
                                            C136916bJ c136916bJ = c22814As8.A01;
                                            c136916bJ.A0F.get();
                                            actionMasked = c22814As8.A00;
                                            C22813As7.A00(actionMasked, c136916bJ.A07);
                                            C136916bJ.A02(c136916bJ, C0RG.A00);
                                            if (reqContextA04 != null) {
                                                reqContextA04.close();
                                                return zDispatchTouchEvent;
                                            }
                                        } catch (Throwable th) {
                                            if (reqContextA04 == null) {
                                                throw th;
                                            }
                                            reqContextA04.close();
                                            throw th;
                                        }
                                    } else {
                                        ReqContext reqContextA042 = C03H.A04("ComponentPlatformMenuController", 0);
                                        try {
                                            C136916bJ c136916bJ2 = c22814As8.A01;
                                            c136916bJ2.A0F.get();
                                            FbUserSession fbUserSession = c22814As8.A00;
                                            ThreadKey threadKey = c136916bJ2.A07;
                                            C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSession, 0), C18M.A00(1049));
                                            C56332fO c56332fO = new C56332fO(c62112rgA0A, 15);
                                            actionMasked = c62112rgA0A;
                                            if (C0JZ.A00(c56332fO)) {
                                                if (threadKey != null) {
                                                    String strA0r = AbstractC165617oR.A0r(threadKey.A02);
                                                    String str = strA0r;
                                                    if (strA0r == null) {
                                                        str = "";
                                                    }
                                                    c56332fO.A0C("page_id", str);
                                                    c56332fO.Beo();
                                                    actionMasked = str;
                                                }
                                            }
                                            C136916bJ.A02(c136916bJ2, C0RG.A01);
                                            if (reqContextA042 != null) {
                                                reqContextA042.close();
                                                return zDispatchTouchEvent;
                                            }
                                        } catch (Throwable th2) {
                                            if (reqContextA042 == null) {
                                                throw th2;
                                            }
                                            reqContextA042.close();
                                            throw th2;
                                        }
                                    }
                                }
                            } else {
                                int i3 = layoutParams.height;
                                int iA00 = A00(this) + A01(this);
                                int i4 = iA00 / 2;
                                i = iA00;
                                actionMasked = iA00;
                                if (i3 >= i4) {
                                }
                                c22814As8 = this.A03;
                                if (c22814As8 != null) {
                                }
                            }
                        } else {
                            C22814As8 c22814As82 = this.A03;
                            if (c22814As82 != null) {
                                ReqContext reqContextA043 = C03H.A04("ComponentPlatformMenuController", 0);
                                try {
                                    C136916bJ c136916bJ3 = c22814As82.A01;
                                    C152547Bn c152547Bn = c136916bJ3.A05;
                                    if (c152547Bn == null) {
                                        ((C0NH) c136916bJ3.A0E.get()).DBI("ComponentPlatformMenuController", "PlatformMenuCallback is null");
                                    } else {
                                        C136646ar c136646ar = c152547Bn.A00;
                                        if (c136646ar.A0G != null) {
                                            c136646ar.A1M.get();
                                            FbUserSession fbUserSession2 = c136646ar.A00;
                                            Preconditions.checkNotNull(fbUserSession2);
                                            C180208df c180208df = c136646ar.A0I;
                                            C22813As7.A00(fbUserSession2, c180208df != null ? c180208df.A01 : null);
                                            C136646ar.A0K(c136646ar);
                                        }
                                        C136916bJ.A02(c136916bJ3, C0RG.A0C);
                                    }
                                    if (reqContextA043 != null) {
                                        reqContextA043.close();
                                        return zDispatchTouchEvent;
                                    }
                                } catch (Throwable th3) {
                                    if (reqContextA043 == null) {
                                        throw th3;
                                    }
                                    reqContextA043.close();
                                    throw th3;
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(actionMasked, th4);
                    throw actionMasked;
                }
            } else if (actionMasked == 2) {
                A02(motionEvent);
                int i5 = rawY - this.A05;
                int iAbs = Math.abs(i5);
                int i6 = layoutParams.height;
                int iA01 = this.A0A ? 0 : A01(this);
                if (rawY <= this.A05 ? (i2 = layoutParams.height + iAbs) > (iA01 = A00(this)) : (i2 = layoutParams.height - iAbs) < iA01) {
                    i2 = iA01;
                }
                this.A05 = rawY;
                boolean zA1P = AnonymousClass001.A1P(i6, A00(this));
                if (i5 > 0 && zA1P && this.A00 != 0) {
                    return zDispatchTouchEvent;
                }
                if (i6 != i2) {
                    layoutParams.height = i2;
                    requestLayout();
                    this.A08.A05(0, false);
                }
                if (i6 < A00(this) && this.A00 == 0) {
                    return true;
                }
            } else if (actionMasked == 3 || actionMasked == 4) {
            }
        }
        return zDispatchTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A08 = new C52082Sn();
        this.A04 = true;
        this.A09 = AbstractC22362AkN.A0B(AbstractC93734aB.A0B(this));
        this.A0A = C18N.A1X(C1CO.A03(), 72341066174437846L);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        this.A02 = lithoViewA0N;
        addView(lithoViewA0N);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A08 = new C52082Sn();
        this.A04 = true;
        this.A09 = AbstractC22362AkN.A0B(AbstractC93734aB.A0B(this));
        this.A0A = C18N.A1X(C1CO.A03(), 72341066174437846L);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
        this.A02 = lithoViewA0N;
        addView(lithoViewA0N);
    }
}
