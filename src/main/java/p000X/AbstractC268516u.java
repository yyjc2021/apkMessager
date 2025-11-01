package p000X;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.16u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC268516u {
    public List A00(Throwable th) {
        Object objInvoke;
        Method method = AbstractC268616v.A01;
        if (method == null || (objInvoke = method.invoke(th, null)) == null) {
            return C17700kr.A00;
        }
        Object[] objArr = (Object[]) objInvoke;
        C24750yX.A0G(objArr, 0);
        List listAsList = Arrays.asList(objArr);
        C24750yX.A0C(listAsList);
        return listAsList;
    }

    public void A01(Throwable th, Throwable th2) {
        Method method = AbstractC268616v.A00;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
