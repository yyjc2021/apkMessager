package p000X;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07870Cq {
    public static final C07870Cq A00 = new C07870Cq();
    public static final ConcurrentHashMap A01 = new ConcurrentHashMap();

    public C11T A00(Context context, String str) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(str, 1);
        ConcurrentHashMap concurrentHashMap = A01;
        Object objPutIfAbsent = concurrentHashMap.get(str);
        if (objPutIfAbsent == null) {
            boolean z = false;
            if (str.startsWith("rti.mqtt.")) {
                Integer[] numArrA00 = C0RG.A00(19);
                int length = numArrA00.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    Integer num = numArrA00[i];
                    if (C24750yX.areEqual(AbstractC07930Cw.A01(num), AbstractC18130li.A0D("rti.mqtt.", str))) {
                        switch (num.intValue()) {
                            case 1:
                            case 2:
                            case 4:
                            case 5:
                            case 17:
                            case 18:
                                z = true;
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        i++;
                    }
                }
            }
            C07920Cv c07920Cv = new C07920Cv(context, str, z);
            objPutIfAbsent = concurrentHashMap.putIfAbsent(str, c07920Cv);
            if (objPutIfAbsent == null) {
                objPutIfAbsent = c07920Cv;
            }
        }
        return (C11T) objPutIfAbsent;
    }
}
