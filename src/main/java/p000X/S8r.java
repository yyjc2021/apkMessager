package p000X;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.orca.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class S8r extends AbstractC58773TcR {
    public View A00;
    public U9K A01;

    @Override // p000X.AbstractC58773TcR
    /* renamed from: A02 */
    public void CbT(AbstractC59561TsQ abstractC59561TsQ) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        abstractC59561TsQ.A0d(this);
        View view = this.A00;
        if (Build.VERSION.SDK_INT == 28) {
            if (!C58772TcQ.A06) {
                try {
                    if (!C58772TcQ.A05) {
                        try {
                            C58772TcQ.A01 = Class.forName("android.view.GhostView");
                        } catch (ClassNotFoundException unused) {
                        }
                        C58772TcQ.A05 = true;
                    }
                    Method declaredMethod = C58772TcQ.A01.getDeclaredMethod("removeGhost", View.class);
                    C58772TcQ.A03 = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException unused2) {
                }
                C58772TcQ.A06 = true;
            }
            Method method = C58772TcQ.A03;
            if (method != null) {
                try {
                    method.invoke(null, view);
                } catch (IllegalAccessException unused3) {
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e.getCause());
                }
            }
        } else {
            C56364S3i c56364S3i = (C56364S3i) view.getTag(R.id._name_removed__res_0x7f0b095c);
            if (c56364S3i != null) {
                int i = c56364S3i.A00 - 1;
                c56364S3i.A00 = i;
                if (i <= 0) {
                    ((ViewGroup) c56364S3i.getParent()).removeView(c56364S3i);
                }
            }
        }
        view.setTag(R.id._name_removed__res_0x7f0b1786, null);
        view.setTag(R.id._name_removed__res_0x7f0b1096, null);
    }
}
