package p000X;

import com.google.common.base.Absent;
import java.io.IOException;
import java.lang.reflect.Method;

/* renamed from: X.PKc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51880PKc extends C51892PKv {
    public static final long serialVersionUID = 1;

    @Override // p000X.C51892PKv
    public void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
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
