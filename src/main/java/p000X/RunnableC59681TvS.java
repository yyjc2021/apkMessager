package p000X;

import android.view.MotionEvent;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.TouchGesturesDelegateWrapper;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: X.TvS, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59681TvS implements Runnable {
    public static final String __redex_internal_original_name = "GestureProcessorImpl$1$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C58799Tcs A01;
    public final /* synthetic */ boolean A02;

    public RunnableC59681TvS(C58799Tcs c58799Tcs, long j, boolean z) {
        this.A01 = c58799Tcs;
        this.A00 = j;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Gesture.GestureType gestureType;
        Gesture.GestureState gestureState;
        Gesture.GestureType gestureType2;
        Gesture.GestureState gestureState2;
        TVk tVk = this.A01.A00;
        long j = this.A00;
        boolean z = this.A02;
        tVk.A0R = true;
        tVk.A01--;
        if (!z) {
            Map map = tVk.A0K;
            Long lValueOf = Long.valueOf(j);
            map.put(lValueOf, SUE.GESTURE_IS_HANDLED_BY_CLIENT);
            List list = (List) tVk.A0L.remove(lValueOf);
            if (list != null) {
                Gesture gesture = (Gesture) list.get(AnonymousClass001.A05(list));
                if (gesture != null && ((gestureState = gesture.gestureState) == Gesture.GestureState.ENDED || gestureState == Gesture.GestureState.CANCELLED || gestureState == Gesture.GestureState.FAILED)) {
                    gestureType = gesture.getGestureType();
                    if (gestureType == Gesture.GestureType.RAW_TOUCH) {
                        TVk.A07(tVk, Long.valueOf(gesture.f3502id));
                    } else {
                        TVk.A04(tVk, gestureType);
                    }
                }
            } else {
                Map map2 = tVk.A0J;
                Gesture.GestureType gestureType3 = Gesture.GestureType.TAP;
                if (map2.containsKey(gestureType3) && AbstractC56225RyY.A0T(gestureType3, map2) == j) {
                    gestureType = Gesture.GestureType.TAP;
                    TVk.A04(tVk, gestureType);
                }
            }
            if (tVk.A01 == 0) {
                TVk.A01(tVk);
                return;
            }
            return;
        }
        tVk.A00++;
        Map map3 = tVk.A0K;
        Long lValueOf2 = Long.valueOf(j);
        map3.put(lValueOf2, SUE.GESTURE_IS_HANDLED_BY_ENGINE);
        List list2 = (List) tVk.A0L.remove(lValueOf2);
        if (list2 != null) {
            Gesture gesture2 = null;
            for (int i = 0; i < list2.size(); i++) {
                gesture2 = (Gesture) list2.get(i);
                Iterator it = tVk.A0C.A03.iterator();
                while (it.hasNext()) {
                    ((TouchGesturesDelegateWrapper) it.next()).addGestureEvent(gesture2);
                }
            }
            if (gesture2 != null && ((gestureState2 = gesture2.gestureState) == Gesture.GestureState.ENDED || gestureState2 == Gesture.GestureState.CANCELLED || gestureState2 == Gesture.GestureState.FAILED)) {
                gestureType2 = gesture2.getGestureType();
                if (gestureType2 == Gesture.GestureType.RAW_TOUCH) {
                    TVk.A07(tVk, Long.valueOf(gesture2.f3502id));
                } else {
                    TVk.A04(tVk, gestureType2);
                }
            }
        } else {
            Map map4 = tVk.A0J;
            Gesture.GestureType gestureType4 = Gesture.GestureType.TAP;
            if (map4.containsKey(gestureType4) && AbstractC56225RyY.A0T(gestureType4, map4) == j) {
                gestureType2 = Gesture.GestureType.TAP;
                TVk.A04(tVk, gestureType2);
            }
        }
        tVk.A0H.clear();
        if (tVk.A0Q) {
            List list3 = tVk.A0G;
            LinkedHashSet<MotionEvent> linkedHashSet = new LinkedHashSet(list3);
            list3.clear();
            tVk.A0Q = false;
            tVk.A0M.addAll(linkedHashSet);
            for (MotionEvent motionEvent : linkedHashSet) {
                WeakReference weakReference = tVk.A0F;
                if (weakReference != null && weakReference.get() != null) {
                    AbstractC36435HSq.A0h(weakReference).dispatchTouchEvent(motionEvent);
                }
            }
        }
    }
}
