package p000X;

import android.view.View;
import android.view.WindowManager;
import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class N0C {
    public Object A00;
    public Field A01;
    public Field A02;
    public boolean A03;

    public ArrayList A00() throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        Field field;
        if (!this.A03) {
            this.A03 = true;
            try {
                Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
                this.A00 = cls.getMethod("getInstance", null).invoke(null, null);
                Field declaredField = cls.getDeclaredField("mViews");
                this.A02 = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = cls.getDeclaredField("mParams");
                this.A01 = declaredField2;
                declaredField2.setAccessible(true);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException unused) {
            } catch (InvocationTargetException e) {
                e.getCause();
            }
        }
        Object obj = this.A00;
        if (obj == null || (field = this.A02) == null || this.A01 == null) {
            return null;
        }
        int iA09 = 0;
        try {
            List list = (List) field.get(obj);
            List list2 = (List) this.A01.get(this.A00);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Preconditions.checkNotNull(list);
            int size = list.size();
            while (iA09 < size) {
                View view = (View) list.get(iA09);
                Preconditions.checkNotNull(list2);
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) list2.get(iA09);
                MQQ mqq = new MQQ();
                mqq.A00 = view;
                mqq.A01 = layoutParams;
                iA09 = ECK.A09(mqq, arrayListA0t, iA09);
            }
            return arrayListA0t;
        } catch (IllegalAccessException | RuntimeException unused2) {
            return null;
        }
    }
}
