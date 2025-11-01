package com.google.android.gms.dynamic;

import android.os.IBinder;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.lang.reflect.Field;
import p000X.AbstractC10760Rg;
import p000X.C0DX;
import p000X.C1ZW;

/* loaded from: classes2.dex */
public final class ObjectWrapper extends IObjectWrapper.Stub {
    public final Object A00;

    public ObjectWrapper(Object obj) {
        int iA03 = C0DX.A03(-212057726);
        this.A00 = obj;
        C0DX.A09(-1921809681, iA03);
    }

    public static Object A00(IObjectWrapper iObjectWrapper) throws SecurityException {
        if (iObjectWrapper instanceof ObjectWrapper) {
            return ((ObjectWrapper) iObjectWrapper).A00;
        }
        IBinder iBinderAsBinder = iObjectWrapper.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        int length = declaredFields.length;
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0V("Unexpected number of IObjectWrapper declared fields: ", length));
        }
        C1ZW.A02(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
