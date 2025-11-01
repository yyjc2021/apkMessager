package p000X;

import java.lang.reflect.Field;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0zM */
/* loaded from: classes.dex */
public final class C0zM extends C0RQ implements Function0 {
    public static final C0zM A00 = new C0zM();

    public C0zM() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Field field;
        try {
            Class cls = (Class) C0zQ.A00.getValue();
            if (cls != null && (field = cls.getField("INSTANCE")) != null) {
                return field.get(null);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
