package p000X;

import android.content.Context;
import android.os.Looper;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.IhN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC39147IhN extends AbstractC131866Ip {
    public EnumC39801Iv8 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public long A06;
    public boolean A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final HandlerC37150HjU A0B;
    public final GestureDetector A0C;
    public final JPT A0D;

    public AbstractC39147IhN(Context context, boolean z) {
        super(context, null, 0);
        ((AbstractC131866Ip) this).A01 = C18N.A11();
        C39149IhP c39149IhP = new C39149IhP(context, null, 0);
        c39149IhP.A00 = 1.7777777777777777d;
        c39149IhP.A01 = -1.0d;
        c39149IhP.A0g(C39140IhC.A00(c39149IhP, 74), C39140IhC.A00(c39149IhP, 75), C39140IhC.A00(c39149IhP, 73));
        c39149IhP.A0D(C01932._name_removed__res_0x7f1e07ef);
        c39149IhP.A02 = AbstractC36436HSr.A0O(c39149IhP, R.id._name_removed__res_0x7f0b182a);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC131866Ip) this).A00 = c39149IhP;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = new JPT();
        HandlerC37150HjU handlerC37150HjU = new HandlerC37150HjU(Looper.getMainLooper());
        handlerC37150HjU.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = handlerC37150HjU;
        this.A09 = C273518x.A00(114998);
        this.A08 = C273318u.A00(115004);
        this.A0A = C273518x.A00(115031);
        this.A00 = EnumC39801Iv8.A05;
        this.A06 = 3000L;
        this.A05 = true;
        A0g(C39140IhC.A00(this, 68), C39140IhC.A00(this, 66), C39140IhC.A00(this, 70), C39140IhC.A00(this, 67), C39140IhC.A00(this, 69));
        A0D((z && (this instanceof C39146IhM)) ? C01932._name_removed__res_0x7f1e02a4 : this instanceof C39145IhL ? C01932._name_removed__res_0x7f1e0426 : C01932._name_removed__res_0x7f1e02a3);
        this.A04 = true;
        ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.A0C = new GestureDetector(context, new C37215HkX(AbstractC93764aE.A08(context), this), AnonymousClass001.A09());
        setAccessibilityDelegate(new HW7(this, 3));
    }

    public static final C6IX A00(AbstractC39147IhN abstractC39147IhN) {
        L6Q l6q = ((AbstractC36482HUz) abstractC39147IhN).A08;
        if (l6q != null) {
            C6IX c6ixB6L = l6q.B6L();
            if (c6ixB6L != null) {
                return c6ixB6L;
            }
        } else {
            AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) abstractC39147IhN).A09;
            PlayerOrigin playerOrigin = ((AbstractC36482HUz) abstractC39147IhN).A03;
            String str = ((AbstractC36482HUz) abstractC39147IhN).A0A;
            if (anonymousClass899 != null && str != null && playerOrigin != null) {
                return anonymousClass899.A06(playerOrigin, str);
            }
        }
        return C6IX.A0C;
    }

    public static final C6IC A01(AbstractC39147IhN abstractC39147IhN) {
        L6R l6r;
        C6J9 c6j9;
        C6IC c6ic = ((AbstractC36482HUz) abstractC39147IhN).A06;
        if (c6ic != null || ((l6r = ((AbstractC36482HUz) abstractC39147IhN).A07) != null && (c6ic = ((RichVideoPlayer) l6r).A0B) != null)) {
            return c6ic;
        }
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) abstractC39147IhN).A09;
        if (anonymousClass899 == null || (c6j9 = ((AbstractC36482HUz) abstractC39147IhN).A05) == null) {
            return null;
        }
        String strA03 = c6j9.A03();
        PlayerOrigin playerOrigin = ((AbstractC36482HUz) abstractC39147IhN).A03;
        if (playerOrigin != null) {
            return anonymousClass899.A07(playerOrigin, strA03);
        }
        return null;
    }

    public static void A02(AbstractC39147IhN abstractC39147IhN, long j) {
        if (abstractC39147IhN.A04) {
            abstractC39147IhN.A04 = false;
            AbstractC36436HSr.A0u(new C36516HWt(abstractC39147IhN, 0, 3), AbstractC165627oS.A0I(abstractC39147IhN).setDuration(j).setInterpolator(((C36519HWw) C273418w.A0D(abstractC39147IhN.A09)).A01).setStartDelay(0L));
            C6IC c6ic = ((AbstractC36482HUz) abstractC39147IhN).A06;
            if (c6ic != null) {
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 1);
                C138486e7 c138486e7 = new C138486e7();
                c138486e7.A00 = num;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c6ic.A0A(c138486e7);
                c6ic.A0A(new C6IH(abstractC39147IhN.A04));
            }
        }
    }

    public static final void A03(AbstractC39147IhN abstractC39147IhN, long j) {
        if (abstractC39147IhN.A04 || abstractC39147IhN.A07) {
            return;
        }
        abstractC39147IhN.A04 = true;
        AbstractC36436HSr.A0u(new C36896Hf6((View) abstractC39147IhN, 29), AbstractC36438HSt.A0W(abstractC39147IhN).setDuration(j).setInterpolator(((C36519HWw) C273418w.A0D(abstractC39147IhN.A09)).A01).setStartDelay(0L));
        C6IC c6ic = ((AbstractC36482HUz) abstractC39147IhN).A06;
        if (c6ic != null) {
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 1);
            C138486e7 c138486e7 = new C138486e7();
            c138486e7.A00 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6ic.A0A(c138486e7);
            boolean z = abstractC39147IhN.A04;
            C6IH c6ih = new C6IH();
            c6ih.A01 = z;
            c6ih.A00 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6ic.A0A(c6ih);
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0J() {
        C6I3 c6i3A04;
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        if (l6q != null) {
            c6i3A04 = l6q.B6N();
        } else {
            AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
            c6i3A04 = (anonymousClass899 == null || ((AbstractC36482HUz) this).A0A == null || ((AbstractC36482HUz) this).A03 == null) ? null : anonymousClass899.A04();
        }
        if ((c6i3A04 == C6I3.A09 || c6i3A04 == C6I3.A0K || c6i3A04 == C6I3.A06) && !A00(this).A00() && this.A00 == EnumC39801Iv8.A05) {
            A03(this, 0L);
            this.A0B.removeMessages(1);
        }
    }

    @Override // p000X.AbstractC131866Ip, p000X.AbstractC36482HUz
    public void A0N() {
        super.A0N();
        this.A0B.removeMessages(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    @Override // p000X.AbstractC131866Ip, p000X.AbstractC36482HUz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0d(C6J9 c6j9, boolean z) {
        boolean z2;
        C24750yX.A0G(c6j9, 0);
        super.A0d(c6j9, z);
        if (z) {
            ImmutableMap immutableMap = c6j9.A04;
            Object obj = immutableMap != null ? immutableMap.get("PlayerBehaviors") : null;
            this.A07 = obj instanceof C89D ? AnonymousClass001.A1U(((C89D) obj).A00(C89F.A07)) : false;
            C24750yX.A0G(C0RG.A0C, 0);
            this.A01 = false;
            A02(this, 0L);
            this.A00 = EnumC39801Iv8.A05;
            VideoPlayerParams videoPlayerParams = c6j9.A03;
            if (videoPlayerParams != null) {
                z2 = videoPlayerParams.A0Z != null;
            }
            this.A03 = z2;
        }
    }

    public void A0j() {
        EnumC39801Iv8 enumC39801Iv8 = this.A00;
        if (enumC39801Iv8 == EnumC39801Iv8.A05 || enumC39801Iv8 == EnumC39801Iv8.A04) {
            HandlerC37150HjU handlerC37150HjU = this.A0B;
            handlerC37150HjU.removeMessages(1);
            handlerC37150HjU.sendEmptyMessageDelayed(1, this.A06);
        }
    }

    public final void A0k() {
        EnumC39801Iv8 enumC39801Iv8 = this.A00;
        if (enumC39801Iv8 != EnumC39801Iv8.A05 && enumC39801Iv8 != EnumC39801Iv8.A04) {
            throw AnonymousClass001.A0P("State should be AUTO or ALWAYS_VISIBLE_UNTIL_CLICKED");
        }
        this.A0B.removeMessages(1);
        A03(this, 500L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C24750yX.A0G(keyEvent, 0);
        if (this.A04) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (A00(this) != C6IX.A07) {
            int action = motionEvent.getAction() & 255;
            if (action != 0) {
                if ((action == 1 || action == 3) && this.A04) {
                    A0j();
                    return zDispatchTouchEvent;
                }
            } else if (zDispatchTouchEvent && this.A04) {
                this.A0B.removeMessages(1);
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        if (this.A04) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int pointerId;
        int iA05 = C0DX.A05(-163110255);
        int i = 0;
        C24750yX.A0G(motionEvent, 0);
        JPT jpt = this.A0D;
        MotionEvent motionEvent2 = motionEvent;
        MotionEvent motionEvent3 = motionEvent2;
        if (!jpt.A01) {
            motionEvent3 = motionEvent2;
            if (motionEvent.getAction() != 0) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(0);
                motionEvent3 = motionEventObtain;
            }
        }
        int action = motionEvent3.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    int iFindPointerIndex = motionEvent3.findPointerIndex(jpt.A00);
                    if (iFindPointerIndex >= 0 && iFindPointerIndex < motionEvent3.getPointerCount()) {
                        motionEvent3.getX(iFindPointerIndex);
                        motionEvent3.getY(iFindPointerIndex);
                    }
                } else if (action != 3) {
                    if (action == 6) {
                        int actionIndex = motionEvent3.getActionIndex();
                        if (motionEvent3.getPointerId(actionIndex) == jpt.A00) {
                            boolean zA1O = AnonymousClass001.A1O(actionIndex);
                            motionEvent3.getX(zA1O ? 1 : 0);
                            motionEvent3.getY(zA1O ? 1 : 0);
                            i = zA1O;
                        }
                    }
                }
                this.A0C.onTouchEvent(motionEvent);
                C0DX.A0B(-571213227, iA05);
                return true;
            }
            jpt.A01 = false;
            pointerId = -1;
            jpt.A00 = pointerId;
            this.A0C.onTouchEvent(motionEvent);
            C0DX.A0B(-571213227, iA05);
            return true;
        }
        jpt.A01 = true;
        motionEvent3.getX();
        motionEvent3.getY();
        pointerId = motionEvent3.getPointerId(i);
        jpt.A00 = pointerId;
        this.A0C.onTouchEvent(motionEvent);
        C0DX.A0B(-571213227, iA05);
        return true;
    }
}
