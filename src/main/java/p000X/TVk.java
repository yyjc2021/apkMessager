package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.TouchGesturesDelegateWrapper;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.TouchEvent;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.TouchGesturesListener$HitTestCallback;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class TVk {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public Handler A04;
    public HandlerThread A05;
    public ScaleGestureDetector A06;
    public C58393TCu A07;
    public TXo A08;
    public C58427TEv A09;
    public C57214Six A0A;
    public TSB A0B;
    public TMF A0C;
    public TouchGesturesListener$HitTestCallback A0D;
    public TDd A0E;
    public WeakReference A0F;
    public List A0G;
    public List A0H;
    public Map A0I;
    public Map A0J;
    public Map A0K;
    public Map A0L;
    public Set A0M;
    public Set A0N;
    public Set A0O;
    public Set A0P;
    public boolean A0Q;
    public boolean A0R;

    public static long A00(TVk tVk, Gesture.GestureType gestureType) {
        long j = tVk.A03;
        tVk.A03 = 1 + j;
        Map map = tVk.A0J;
        Long lValueOf = Long.valueOf(j);
        map.put(gestureType, lValueOf);
        tVk.A0K.put(lValueOf, SUE.HIT_TESTING);
        return j;
    }

    public static void A01(TVk tVk) {
        List list = tVk.A0H;
        LinkedHashSet<MotionEvent> linkedHashSet = new LinkedHashSet(list);
        list.clear();
        tVk.A0M.addAll(linkedHashSet);
        for (MotionEvent motionEvent : linkedHashSet) {
            WeakReference weakReference = tVk.A0F;
            if (weakReference != null && weakReference.get() != null) {
                AbstractC36435HSq.A0h(weakReference).dispatchTouchEvent(motionEvent);
            }
        }
    }

    public static void A02(TVk tVk) {
        tVk.A0J.clear();
        tVk.A0K.clear();
        tVk.A0L.clear();
        tVk.A0H.clear();
        tVk.A0N.clear();
        tVk.A0M.clear();
        tVk.A0G.clear();
        tVk.A0Q = false;
        tVk.A01 = 0;
        tVk.A00 = 0;
    }

    public static void A03(TVk tVk) {
        Set set = tVk.A0P;
        set.clear();
        if (tVk.A0E.A05) {
            set.add(Gesture.GestureType.TAP);
        }
        if (tVk.A0E.A01) {
            set.add(Gesture.GestureType.PAN);
        }
        if (tVk.A0E.A02) {
            set.add(Gesture.GestureType.PINCH);
        }
        if (tVk.A0E.A04) {
            set.add(Gesture.GestureType.ROTATE);
        }
        if (tVk.A0E.A00) {
            set.add(Gesture.GestureType.LONG_PRESS);
        }
        if (tVk.A0E.A03) {
            set.add(Gesture.GestureType.RAW_TOUCH);
            TSB tsb = tVk.A0B;
            if (tsb != null) {
                tsb.A0C = AnonymousClass001.A0K();
            }
        }
    }

    public static void A04(TVk tVk, Gesture.GestureType gestureType) {
        Object objRemove;
        Object objRemove2;
        Map map = tVk.A0J;
        if (map.containsKey(gestureType) && (objRemove = map.remove(gestureType)) != null && (objRemove2 = tVk.A0K.remove(objRemove)) != null && objRemove2 == SUE.GESTURE_IS_HANDLED_BY_ENGINE) {
            tVk.A00--;
        }
        Set set = tVk.A0N;
        if (set.contains(gestureType)) {
            set.remove(gestureType);
        }
    }

    public static void A05(TVk tVk, Gesture gesture) {
        Set set;
        List linkedList;
        Map map = tVk.A0K;
        if (map.containsKey(Long.valueOf(gesture.f3502id))) {
            int iOrdinal = ((SUE) map.get(Long.valueOf(gesture.f3502id))).ordinal();
            if (iOrdinal == 0) {
                tVk.A01++;
                map.put(Long.valueOf(gesture.f3502id), SUE.WAIT_HIT_TEST_RESULT);
                Iterator it = tVk.A0C.A03.iterator();
                while (it.hasNext()) {
                    ((TouchGesturesDelegateWrapper) it.next()).enqueueForHitTest(gesture, tVk.A0D);
                }
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    Map map2 = tVk.A0L;
                    if (map2.containsKey(Long.valueOf(gesture.f3502id))) {
                        linkedList = (List) map2.get(Long.valueOf(gesture.f3502id));
                    } else {
                        linkedList = new LinkedList();
                        map2.put(Long.valueOf(gesture.f3502id), linkedList);
                    }
                    linkedList.add(gesture);
                    return;
                }
                Iterator it2 = tVk.A0C.A03.iterator();
                while (it2.hasNext()) {
                    ((TouchGesturesDelegateWrapper) it2.next()).addGestureEvent(gesture);
                }
                Gesture.GestureState gestureState = gesture.gestureState;
                if (gestureState == Gesture.GestureState.ENDED || gestureState == Gesture.GestureState.CANCELLED || gestureState == Gesture.GestureState.FAILED) {
                    Object gestureType = gesture.getGestureType();
                    if (gestureType == Gesture.GestureType.RAW_TOUCH) {
                        set = tVk.A0O;
                        gestureType = Long.valueOf(gesture.f3502id);
                    } else {
                        set = tVk.A0N;
                    }
                    set.add(gestureType);
                }
            }
        }
    }

    public static void A06(TVk tVk, TouchEvent touchEvent) {
        Iterator it = tVk.A0C.A03.iterator();
        while (it.hasNext()) {
            ((TouchGesturesDelegateWrapper) it.next()).addTouchEvent(touchEvent);
        }
    }

    public static void A07(TVk tVk, Long l) {
        Object objRemove = tVk.A0K.remove(l);
        if (objRemove != null && objRemove == SUE.GESTURE_IS_HANDLED_BY_ENGINE) {
            tVk.A00--;
        }
        Set set = tVk.A0O;
        if (set.contains(l)) {
            set.remove(l);
        }
    }

    public static boolean A08(TVk tVk, long j) {
        Map map = tVk.A0K;
        Long lValueOf = Long.valueOf(j);
        return map.containsKey(lValueOf) && map.get(lValueOf) == SUE.GESTURE_IS_HANDLED_BY_CLIENT;
    }
}
