package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class EOK extends GestureDetector.SimpleOnGestureListener {
    public final FbUserSession A00;
    public final /* synthetic */ C125665vm A01;

    public EOK(FbUserSession fbUserSession, C125665vm c125665vm) {
        this.A01 = c125665vm;
        this.A00 = fbUserSession;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) throws JSONException {
        if (motionEvent != null && motionEvent2 != null) {
            int iIntValue = JDV.A00(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY()).intValue();
            if (iIntValue == 1) {
                C125665vm c125665vm = this.A01;
                if (c125665vm.A0O && c125665vm.A0C.getScrollY() == 0) {
                    GQH gqh = (GQH) c125665vm.A0F.get();
                    String str = c125665vm.A0I.A08;
                    C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), "mn_story_ads_caption_collapse");
                    if (c62112rgA0A.isSampled()) {
                        ECF.A1N(c62112rgA0A, str);
                        c62112rgA0A.A7f("collapse_source", "swipe_down");
                        c62112rgA0A.Beo();
                    }
                    c125665vm.A0R = false;
                    C34107G5o c34107G5o = c125665vm.A0H;
                    c34107G5o.A01 = false;
                    EWA.A03(c34107G5o.A00.A00);
                    C125665vm.A01(c125665vm);
                    return true;
                }
            } else if (iIntValue == 0) {
                C125665vm c125665vm2 = this.A01;
                GQH gqh2 = (GQH) c125665vm2.A0F.get();
                String str2 = c125665vm2.A0I.A08;
                C62112rg c62112rgA0A2 = C18O.A0A(GQH.A00(gqh2), C18M.A00(1804));
                if (c62112rgA0A2.isSampled()) {
                    ECF.A1N(c62112rgA0A2, str2);
                    c62112rgA0A2.A5g("end_point_x", Double.valueOf(motionEvent2.getRawX()));
                    c62112rgA0A2.A5g("end_point_y", Double.valueOf(motionEvent2.getRawY()));
                    C0M4 c0m4 = gqh2.A06;
                    c62112rgA0A2.A5g(C18M.A00(34), Double.valueOf(((HTD) c0m4.get()).A05()));
                    c62112rgA0A2.A5g(C18M.A00(22), Double.valueOf(((HTD) c0m4.get()).A07()));
                    c62112rgA0A2.A5g("start_point_x", Double.valueOf(motionEvent.getRawX()));
                    c62112rgA0A2.A5g("start_point_y", Double.valueOf(motionEvent.getRawY()));
                    c62112rgA0A2.Beo();
                }
                if ((!c125665vm2.A0O || c125665vm2.A03 >= c125665vm2.A0C.getLayout().getLineCount()) && c125665vm2.A0J.A00(motionEvent)) {
                    c125665vm2.A0G.A01(null, C0RG.A01, C0RG.A00, "swipe_up");
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        C125665vm c125665vm = this.A01;
        if (c125665vm.A0P) {
            return;
        }
        c125665vm.A0P = true;
        C34107G5o c34107G5o = c125665vm.A0H;
        c34107G5o.A02 = true;
        C34107G5o.A00(c34107G5o);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        C125665vm c125665vm = this.A01;
        if (c125665vm.A0N) {
            c125665vm.A0N = false;
            return false;
        }
        float rawX = motionEvent.getRawX();
        float fA07 = c125665vm.A0E.A07() / 3;
        GDI gdi = c125665vm.A0G;
        if (rawX < fA07) {
            gdi.A00();
        } else {
            gdi.A02(C0RG.A01);
        }
        C34107G5o c34107G5o = c125665vm.A0H;
        c34107G5o.A01 = false;
        C34107G5o.A00(c34107G5o);
        return true;
    }
}
