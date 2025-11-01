package p000X;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.16q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C268116q extends AbstractC268516u {
    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    @Override // p000X.AbstractC268516u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List A00(Throwable th) {
        boolean z;
        Throwable[] thArr;
        Integer num = AbstractC268216r.A00;
        if (num != null) {
            z = num.intValue() >= 19;
        }
        if (!z) {
            return super.A00(th);
        }
        try {
            thArr = (Throwable[]) Throwable.class.getDeclaredMethod("getSuppressed", null).invoke(th, null);
        } catch (Exception unused) {
            thArr = new Throwable[0];
        }
        C24750yX.A0C(thArr);
        List listAsList = Arrays.asList(thArr);
        C24750yX.A0C(listAsList);
        return listAsList;
    }

    @Override // p000X.AbstractC268516u
    public void A01(Throwable th, Throwable th2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Integer num = AbstractC268216r.A00;
        if (num == null || num.intValue() >= 19) {
            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
        } else {
            super.A01(th, th2);
        }
    }

    public C268116q(int i) {
    }

    public C268116q() {
    }
}
