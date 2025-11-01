package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC061004r;
import p000X.AbstractC16250gj;
import p000X.AnonymousClass001;
import p000X.C09T;
import p000X.C09U;
import p000X.C18N;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public abstract class SavedStateViewModelFactory_androidKt {
    public static final List ANDROID_VIEWMODEL_SIGNATURE = AbstractC16250gj.A1H(Application.class, SavedStateHandle.class);
    public static final List VIEWMODEL_SIGNATURE = C24750yX.A07(SavedStateHandle.class);

    public static final Constructor findMatchingConstructor(Class cls, List list) {
        C09U c09uA00 = C09T.A00(cls.getConstructors());
        while (c09uA00.hasNext()) {
            Constructor constructor = (Constructor) c09uA00.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            C24750yX.A0C(parameterTypes);
            List listA0D = AbstractC061004r.A0D(parameterTypes);
            if (list.equals(listA0D)) {
                return constructor;
            }
            if (list.size() == listA0D.size() && listA0D.containsAll(list)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Class ");
                sbA0k.append(cls.getSimpleName());
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(list, " must have parameters in the proper order: ", sbA0k));
            }
        }
        return null;
    }

    public static final ViewModel newInstance(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (ViewModel) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw C18N.A0r(AnonymousClass001.A0Z(cls, "Failed to access ", AnonymousClass001.A0k()), e);
        } catch (InstantiationException e2) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("A ");
            sbA0k.append(cls);
            throw C18N.A0r(AnonymousClass001.A0e(" cannot be instantiated.", sbA0k), e2);
        } catch (InvocationTargetException e3) {
            throw C18N.A0r(AnonymousClass001.A0Z(cls, "An exception happened in constructor of ", AnonymousClass001.A0k()), e3.getCause());
        }
    }
}
