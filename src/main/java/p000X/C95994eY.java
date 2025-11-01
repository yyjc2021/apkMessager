package p000X;

import android.content.Context;
import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.4eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95994eY extends AbstractC23570vN {
    public boolean A00;

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "Hardware observer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.A00) {
            try {
                Context context = ((C0K2) this.A01).A01;
                Object systemService = context.getSystemService("window");
                Preconditions.checkNotNull(systemService);
                Field declaredField = systemService.getClass().getDeclaredField("mGlobal");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(systemService);
                if (obj != null) {
                    C04T c04tA00 = C04T.A00(context);
                    List list = (List) AnonymousClass001.A0r(obj.getClass(), "mRoots").get(obj);
                    if (list != null) {
                        for (Object obj2 : list) {
                            Object obj3 = AnonymousClass001.A0r(obj2.getClass(), "mAttachInfo").get(obj2);
                            if (obj3 != null) {
                                Object objA01 = c04tA00.A01(obj2, "mHardwareRendererObserver");
                                Object objA012 = c04tA00.A01(obj3, "mThreadedRenderer");
                                if (objA01 != null && objA012 != null) {
                                    Method declaredMethod = Class.forName("android.graphics.HardwareRenderer").getDeclaredMethod("removeObserver", Class.forName("android.graphics.HardwareRendererObserver"));
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(objA012, objA01);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }
}
