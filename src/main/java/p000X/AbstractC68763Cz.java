package p000X;

import androidx.lifecycle.ViewModel;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.3Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC68763Cz {
    public static final ViewModel A00(Class cls) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            C24750yX.A0F(objNewInstance);
            return (ViewModel) objNewInstance;
        } catch (IllegalAccessException e) {
            throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e);
        } catch (InstantiationException e2) {
            throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e2);
        } catch (NoSuchMethodException e3) {
            throw C18N.A0r(AnonymousClass001.A0Z(cls, "Cannot create an instance of ", AnonymousClass001.A0k()), e3);
        }
    }
}
