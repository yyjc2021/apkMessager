package p000X;

import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.04R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C04R {
    public static C04R A04;
    public static final boolean A05;
    public final C04T A00;
    public final C0v3 A01;
    public final Map A02 = new HashMap();
    public final C0N1 A03;

    static {
        A05 = Build.VERSION.SDK_INT < 29;
    }

    public C04R(Context context, C0v3 c0v3) {
        C0N1 c0n1 = new C0N1() { // from class: X.04S
            @Override // p000X.C0N1, p000X.C0LE
            public void C3t(Object obj, String str, Method method, Object[] objArr) {
                C0DC c0dc;
                if (str.equals("activity")) {
                    try {
                        if (!method.getName().equals("getContentProvider") || obj == null) {
                            if (method.getName().equals("removeContentProvider")) {
                                C04R c04r = this.A00;
                                Object obj2 = objArr[0];
                                if (obj2 == null || (c0dc = (C0DC) c04r.A02.remove(obj2)) == null) {
                                    return;
                                }
                                c0dc.A00.unlinkToDeath(c0dc, 0);
                                return;
                            }
                            return;
                        }
                        C04R c04r2 = this.A00;
                        boolean z = C04R.A05;
                        if (((Boolean) objArr[z ? (char) 3 : (char) 4]).booleanValue()) {
                            String str2 = (String) objArr[z ? (char) 1 : (char) 2];
                            C04T c04t = c04r2.A00;
                            IBinder iBinder = (IBinder) c04t.A01(obj, "connection");
                            IInterface iInterface = (IInterface) c04t.A01(obj, "provider");
                            if (iBinder == null || iInterface == null) {
                                return;
                            }
                            Map map = c04r2.A02;
                            if (map.containsKey(iBinder)) {
                                return;
                            }
                            map.put(iBinder, new C0DC(iBinder, iInterface.asBinder(), c04r2, str2));
                        }
                    } catch (Throwable th) {
                        InterfaceC22950uI.A01("getContentProvider", th);
                    }
                }
            }
        };
        this.A03 = c0n1;
        this.A00 = C04T.A00(context.getApplicationContext());
        this.A01 = c0v3;
        AbstractC057302p.A00(context, "activity");
        AbstractC057302p.A01(c0n1);
    }
}
