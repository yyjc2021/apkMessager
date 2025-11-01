package p000X;

import java.lang.reflect.Method;

/* loaded from: classes10.dex */
public final class PRN extends PlL {
    public final Method A00;
    public final Method A01;
    public final Method A02;
    public final Method A03 = Class.class.getMethod("isRecord", null);

    public PRN() throws NoSuchMethodException, SecurityException {
        Method method = Class.class.getMethod("getRecordComponents", null);
        this.A01 = method;
        Class<?> componentType = method.getReturnType().getComponentType();
        this.A00 = componentType.getMethod("getName", null);
        this.A02 = componentType.getMethod("getType", null);
    }
}
