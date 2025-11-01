package p000X;

import java.util.Arrays;

/* renamed from: X.Sms */
/* loaded from: classes11.dex */
public abstract class AbstractC57414Sms {
    public static final String A00(Object obj) {
        Class<?> cls = obj.getClass();
        String name = cls.isAnonymousClass() ? cls.getName() : cls.getSimpleName();
        String str = String.format("%07x", Arrays.copyOf(AnonymousClass001.A1Z(System.identityHashCode(obj)), 1));
        C24750yX.A0C(str);
        return AbstractC10760Rg.A0b(name, str, '@');
    }
}
