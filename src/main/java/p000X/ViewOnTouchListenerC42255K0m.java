package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.K0m */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42255K0m implements View.OnTouchListener {

    /* renamed from: $t */
    public final int f2326$t;
    public final Object A00;

    public ViewOnTouchListenerC42255K0m(Object obj, int i) {
        this.f2326$t = i;
        this.A00 = obj;
    }

    public static void A00(View view, Object obj, int i) {
        view.setOnTouchListener(new ViewOnTouchListenerC42255K0m(obj, i));
    }

    public static boolean A01(View view, MotionEvent motionEvent) {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        rectA0Y.left = (int) view.getX();
        rectA0Y.top = (int) view.getY();
        rectA0Y.right = rectA0Y.left + view.getWidth();
        rectA0Y.bottom = rectA0Y.top + view.getHeight();
        if (view.getParent() != null && (view.getParent() instanceof View)) {
            AbstractC36439HSu.A0F(view).getLocationOnScreen(iArrA1Z);
            rectA0Y.offset(iArrA1Z[0], iArrA1Z[1]);
        }
        return rectA0Y.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x024d, code lost:
    
        if (r0 != 2) goto L374;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0005 A[ORIG_RETURN, RETURN] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
        InterfaceC44600KzK interfaceC44600KzK;
        View viewBNo;
        View viewBNo2;
        C6Hx c6Hx;
        ScrollView scrollView;
        GestureDetector gestureDetector;
        boolean z;
        boolean zA0Q;
        C40262J7d c40262J7d;
        switch (this.f2326$t) {
            case 0:
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                AbstractC37308Hn4 abstractC37308Hn4 = (AbstractC37308Hn4) this.A00;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                Rect rect = abstractC37308Hn4.A06;
                if (rect.left >= x || rect.right <= x || rect.top >= y || rect.bottom <= y || abstractC37308Hn4.A0A == null) {
                    return false;
                }
                C53996QlE.A0Q.A05(null);
                C41761Jn6 c41761Jn6 = abstractC37308Hn4.A0C;
                if (c41761Jn6 == null) {
                    c41761Jn6 = new C41761Jn6(abstractC37308Hn4.getContext());
                    abstractC37308Hn4.A0C = c41761Jn6;
                }
                c41761Jn6.A01(view.getContext(), abstractC37308Hn4.A0A, abstractC37308Hn4.A0I);
                return true;
            case 1:
                int action = motionEvent.getAction();
                C37311HnE c37311HnE = (C37311HnE) this.A00;
                CallerContext callerContext = C37311HnE.A04;
                if (action == 0) {
                    c37311HnE.A03 = true;
                    c37311HnE.A02.setImageAlpha(128);
                    return false;
                }
                if (c37311HnE.A03 && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1)) {
                    c37311HnE.A03 = false;
                } else if (c37311HnE.A03) {
                    return false;
                }
                c37311HnE.A02.setImageAlpha(255);
                return false;
            case 2:
                int action2 = motionEvent.getAction();
                boolean z2 = true;
                if (action2 != 0) {
                    if (action2 == 1 || action2 == 3) {
                        IY8 iy8 = (IY8) this.A00;
                        CallerContext callerContext2 = IY8.A0c;
                        scrollView = iy8.A07;
                        z2 = false;
                    }
                    IY8 iy82 = (IY8) this.A00;
                    CallerContext callerContext3 = IY8.A0c;
                    return iy82.A0B.dispatchTouchEvent(motionEvent);
                }
                IY8 iy83 = (IY8) this.A00;
                CallerContext callerContext4 = IY8.A0c;
                scrollView = iy83.A07;
                scrollView.requestDisallowInterceptTouchEvent(z2);
                IY8 iy822 = (IY8) this.A00;
                CallerContext callerContext32 = IY8.A0c;
                return iy822.A0B.dispatchTouchEvent(motionEvent);
            case 3:
                C37606Htf c37606Htf = (C37606Htf) this.A00;
                List list = C44C.A0J;
                C40609JLa c40609JLa = c37606Htf.A04;
                if (c40609JLa == null || c37606Htf.A05 == null) {
                    return false;
                }
                C24750yX.A0F(c40609JLa);
                C24750yX.A0F(view);
                C24750yX.A0F(motionEvent);
                C42527KAz c42527KAz = c37606Htf.A05;
                if (c42527KAz == null) {
                    throw AnonymousClass001.A0O();
                }
                boolean zA0V = C24750yX.A0V(view, motionEvent);
                JLZ jlz = c40609JLa.A00.A02;
                if (jlz == null) {
                    return false;
                }
                if (jlz.A00.A04 == null) {
                    throw AnonymousClass001.A0O();
                }
                C180198de c180198de = c42527KAz.A00.A04;
                return c180198de != null && c180198de.A00.A00(view, motionEvent) == zA0V;
            case 4:
                I02 i02 = (I02) this.A00;
                if (motionEvent.getActionMasked() == 0) {
                    int iA0K = AbstractC36435HSq.A0K(motionEvent);
                    int iA0L = AbstractC36435HSq.A0L(motionEvent);
                    int left = i02.A0I.getLeft();
                    int top = i02.A0I.getTop();
                    if (iA0L >= top) {
                        LinearLayout linearLayout = i02.A01;
                        if (iA0L < top + linearLayout.getHeight() && iA0K >= left && iA0K < left + linearLayout.getWidth()) {
                            return false;
                        }
                    }
                } else if (motionEvent.getAction() != 4) {
                    return false;
                }
                i02.A07();
            case 5:
                int action3 = motionEvent.getAction();
                if (action3 != 1 && action3 != 3 && action3 != 4) {
                    return false;
                }
                K4Y k4y = (K4Y) this.A00;
                CallerContext callerContext5 = K4Y.A0Q;
                if (k4y.A0A == null) {
                    return false;
                }
                List list2 = C44C.A0J;
                return false;
            case 6:
                C39100IgX c39100IgX = (C39100IgX) this.A00;
                CallerContext callerContext6 = C39100IgX.A0G;
                gestureDetector = c39100IgX.A00;
                return gestureDetector.onTouchEvent(motionEvent);
            case 7:
                CircularArtPickerView circularArtPickerView = (CircularArtPickerView) this.A00;
                InterfaceC44600KzK interfaceC44600KzK2 = circularArtPickerView.A0K;
                if (interfaceC44600KzK2 != null && circularArtPickerView.A0P && !circularArtPickerView.A0Q && (viewBNo2 = interfaceC44600KzK2.BNo()) != null) {
                    if (!A01(viewBNo2, motionEvent)) {
                        circularArtPickerView.A0P = false;
                    }
                    Preconditions.checkNotNull(circularArtPickerView.A0K.BNo());
                    if (AbstractC165607oQ.A01(motionEvent.getRawX(), circularArtPickerView.A00) > ((int) AbstractC36435HSq.A01(r0.getWidth()))) {
                        circularArtPickerView.A0P = false;
                    }
                    if (circularArtPickerView.A0P && motionEvent.getAction() == 2 && motionEvent.getEventTime() - motionEvent.getDownTime() >= 600) {
                        AbstractC41812Jo5.A02(circularArtPickerView, C0RG.A0u);
                        circularArtPickerView.A0K.CDW();
                        circularArtPickerView.A0Q = true;
                        circularArtPickerView.A0P = false;
                    }
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        if (circularArtPickerView.A0P && !circularArtPickerView.A0Q && motionEvent.getEventTime() - motionEvent.getDownTime() < 600) {
                            circularArtPickerView.A0K.Buc();
                        }
                        circularArtPickerView.A0P = false;
                    }
                }
                if (motionEvent.getAction() == 0 && (interfaceC44600KzK = circularArtPickerView.A0K) != null && (viewBNo = interfaceC44600KzK.BNo()) != null && A01(viewBNo, motionEvent)) {
                    circularArtPickerView.A0P = true;
                    circularArtPickerView.A00 = motionEvent.getRawX();
                }
                if (!circularArtPickerView.A0Q) {
                    return false;
                }
                InterfaceC44600KzK interfaceC44600KzK3 = circularArtPickerView.A0K;
                Preconditions.checkNotNull(interfaceC44600KzK3);
                return interfaceC44600KzK3.BR4(motionEvent);
            case 8:
                ViewParent parent = view.getParent();
                if (parent != null) {
                    if (motionEvent.getAction() == 0) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                }
                ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil = (ViewOnTouchListenerC37114Hil) this.A00;
                C24750yX.A0F(motionEvent);
                return viewOnTouchListenerC37114Hil.onTouch(view, motionEvent);
            case 9:
                boolean zA0Q2 = C24750yX.A0Q(0, view, motionEvent);
                if (motionEvent.getPointerCount() >= 2 || (view.canScrollHorizontally(zA0Q2 ? 1 : 0) && view.canScrollHorizontally(-1))) {
                    AbstractC39237Ik9 abstractC39237Ik9 = (AbstractC39237Ik9) this.A00;
                    if (abstractC39237Ik9.A0O) {
                        AbstractC39237Ik9.A03(abstractC39237Ik9, false);
                        AbstractC39237Ik9.A02(abstractC39237Ik9, false);
                        int i = (int) (abstractC39237Ik9.A05 * 0.0f);
                        abstractC39237Ik9.setPadding(i, i, i, i);
                        AbstractC39237Ik9.A01(abstractC39237Ik9, 0);
                        abstractC39237Ik9.A0L.A0A(C0RG.A01);
                    }
                    int action4 = motionEvent.getAction();
                    if (action4 != 0) {
                        if (action4 == zA0Q2) {
                            AbstractC36438HSt.A1D(view, false);
                        }
                    }
                    AbstractC36438HSt.A1D(view, zA0Q2);
                    return false;
                }
                ((AbstractC39237Ik9) this.A00).A09.onTouchEvent(motionEvent);
                return zA0Q2;
            case 10:
                gestureDetector = ((C0RD) this.A00).A00;
                return gestureDetector.onTouchEvent(motionEvent);
            case 11:
                int action5 = motionEvent.getAction();
                if (action5 != 1 && action5 != 3 && action5 != 4) {
                    return false;
                }
                C37879HzV c37879HzV = (C37879HzV) this.A00;
                CallerContext callerContext7 = C37879HzV.A07;
                c6Hx = ((JRL) C273418w.A0D(c37879HzV.A05.A02.A0C)).A00;
                if (c6Hx == null) {
                    return false;
                }
                c6Hx.A03();
                return false;
            case 12:
                z = false;
                zA0Q = C24750yX.A0Q(0, view, motionEvent);
                C39066Ifc c39066Ifc = (C39066Ifc) this.A00;
                String str = C39066Ifc.__redex_internal_original_name;
                c40262J7d = c39066Ifc.A06;
                if (c40262J7d == null && !C5x9.A01(c40262J7d.A05)) {
                    int action6 = motionEvent.getAction();
                    if (action6 != zA0Q && action6 != 3 && action6 != 4) {
                        return z;
                    }
                    c40262J7d.A06.ARn();
                    return z;
                }
            case 13:
                z = false;
                zA0Q = C24750yX.A0Q(0, view, motionEvent);
                C39065Ifb c39065Ifb = (C39065Ifb) this.A00;
                List list3 = C44C.A0J;
                c40262J7d = c39065Ifb.A06;
                return c40262J7d == null ? z : z;
            case 14:
                C40735JQe c40735JQe = ((ContentSearchResultItemView) this.A00).A04;
                if (c40735JQe == null) {
                    return false;
                }
                Object tag = view.getTag();
                if ((tag instanceof Sticker) && C5x9.A01((Sticker) tag)) {
                    return false;
                }
                if (1 != motionEvent.getAction() && 3 != motionEvent.getAction()) {
                    return false;
                }
                C37529HsO c37529HsO = c40735JQe.A01;
                CallerContext callerContext8 = C37529HsO.A0a;
                c6Hx = c37529HsO.A0U;
                c6Hx.A03();
                return false;
            case 15:
                return false;
        }
    }
}
