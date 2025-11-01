package p000X;

import com.google.common.base.Absent;
import java.lang.reflect.Method;

/* renamed from: X.PKt */
/* loaded from: classes10.dex */
public final class C51890PKt extends C51891PKu {
    public static final long serialVersionUID = 1;

    @Override // p000X.C51891PKu, p000X.C51892PKv
    public void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        if (this._nullSerializer == null) {
            Method method = this.A02;
            Object objInvoke = method == null ? this.A01.get(obj) : method.invoke(obj, null);
            if (objInvoke == null || Absent.INSTANCE.equals(objInvoke)) {
                return;
            }
        }
        super.A08(c4mk, abstractC90784Lo, obj);
    }
}
