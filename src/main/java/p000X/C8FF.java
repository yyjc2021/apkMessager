package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* renamed from: X.8FF, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8FF {
    public static String A00(List list) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it));
            sbA0k.append(";");
        }
        return sbA0k.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.AbstractCollection, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r18v0, types: [X.Rwx] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.AbstractCollection, java.util.Collection, java.util.LinkedList] */
    public static void A01(InterfaceC56158Rwx interfaceC56158Rwx, String str, List list, long j) {
        String strSubstring;
        List listEmptyList;
        LinkedList linkedListEmptyList;
        String strA0c;
        Object obj;
        Object obj2;
        if (interfaceC56158Rwx != 0) {
            boolean zB7e = interfaceC56158Rwx.B7e();
            ?? linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            LinkedList linkedList5 = new LinkedList();
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                strSubstring = ConstantsKt.CAMERA_ID_FRONT;
                if (!zHasNext) {
                    break;
                }
                Map map = ((C8DK) it.next()).A00;
                strA0c = "none";
                if (map != null) {
                    String strA0c2 = map.containsKey("effect_id") ? AnonymousClass001.A0c("effect_id", map) : ConstantsKt.CAMERA_ID_FRONT;
                    strA0c = map.containsKey("filter_type") ? AnonymousClass001.A0c("filter_type", map) : "none";
                    obj = map.containsKey("effect_instance_id") ? map.get("effect_instance_id") : ConstantsKt.CAMERA_ID_FRONT;
                    obj2 = map.containsKey("effect_session_id") ? map.get("effect_session_id") : ConstantsKt.CAMERA_ID_FRONT;
                    if (strA0c.equals("msqrd") && !strA0c2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                        linkedList2.add(strA0c2);
                    }
                    strSubstring = strA0c2;
                } else {
                    obj = ConstantsKt.CAMERA_ID_FRONT;
                    obj2 = ConstantsKt.CAMERA_ID_FRONT;
                }
                linkedList.add(strSubstring);
                linkedList3.add(strA0c);
                linkedList4.add(obj);
                linkedList5.add(obj2);
            }
            InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx.Adl();
            if (zB7e) {
                listEmptyList = Collections.emptyList();
                linkedListEmptyList = Collections.emptyList();
            } else {
                listEmptyList = linkedList;
                linkedListEmptyList = linkedList4;
            }
            List listAZ2 = interfaceC22238AiIAdl.AZ2(listEmptyList, linkedListEmptyList, linkedList5);
            List listAZ3 = interfaceC22238AiIAdl.AZ3(linkedList3);
            if (linkedList.equals(listAZ2)) {
                return;
            }
            C208219ua c208219uaAQF = null;
            if (!linkedList2.isEmpty()) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                Iterator it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it2);
                    if (!listAZ2.contains(strA0h)) {
                        sbA0k.append(strA0h);
                        sbA0k.append(";");
                    }
                }
                if (sbA0k.length() > 0) {
                    if (!zB7e) {
                        strSubstring = sbA0k.substring(0, sbA0k.length() - 1);
                    }
                    c208219uaAQF = interfaceC56158Rwx.B5E().AQG(strSubstring);
                }
            } else if (listAZ3.contains("msqrd")) {
                c208219uaAQF = interfaceC56158Rwx.B5E().AQF();
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            if (!zB7e) {
                if (listAZ2.size() < linkedList.size()) {
                    ArrayList arrayListA0v = AnonymousClass001.A0v(linkedList);
                    arrayListA0v.removeAll(listAZ2);
                    mapA0w.put("effects_added", A00(arrayListA0v));
                } else {
                    if (listAZ2.size() <= linkedList.size()) {
                        ArrayList arrayListA0v2 = AnonymousClass001.A0v(linkedList);
                        arrayListA0v2.removeAll(listAZ2);
                        mapA0w.put("effects_added", A00(arrayListA0v2));
                    }
                    ?? A0v = AnonymousClass001.A0v(listAZ2);
                    A0v.removeAll(linkedList);
                    mapA0w.put("effects_removed", A00(A0v));
                }
            }
            interfaceC56158Rwx.Bg6("media_pipeline_update_effects_list", str, interfaceC56158Rwx.BUA(c208219uaAQF, mapA0w), j);
        }
    }
}
