package p000X;

import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes7.dex */
public class G7E {
    public String A00(H08 h08) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Enum enumA00;
        StringBuilder sb;
        if (this instanceof FEe) {
            int i = h08.setField_;
            if (i != FQ0.A0A.value) {
                enumA00 = (FQ0) AbstractC93744aC.A0h(FQ0.A00, i);
                if (enumA00 == null) {
                    sb = AnonymousClass001.A0k();
                    sb.append("CP: UNKONWN FIELD ID ");
                    sb.append(h08.setField_);
                }
            } else {
                H0Z h0zA00 = F5N.A00((C32394FEw) h08);
                Preconditions.checkNotNull(h0zA00);
                List list = h0zA00.deltas;
                Preconditions.checkNotNull(list);
                if (list.isEmpty()) {
                    return "CP: NO_DELTA_UNION...WTF?!";
                }
                sb = new StringBuilder("CP: ");
                try {
                    H08 h082 = (H08) list.get(0);
                    Method declaredMethod = list.get(0).getClass().getDeclaredMethod("getFieldDesc", Integer.TYPE);
                    declaredMethod.setAccessible(true);
                    Object objInvoke = declaredMethod.invoke(h082, Integer.valueOf(h082.setField_));
                    Preconditions.checkNotNull(objInvoke);
                    sb.append(((C58942lE) objInvoke).A01);
                    for (int i2 = 1; i2 < list.size(); i2++) {
                        sb.append(", ");
                        H08 h083 = (H08) list.get(i2);
                        Object objInvoke2 = declaredMethod.invoke(h083, Integer.valueOf(h083.setField_));
                        Preconditions.checkNotNull(objInvoke2);
                        sb.append(((C58942lE) objInvoke2).A01);
                    }
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    e.printStackTrace();
                    sb.append(AbstractC10760Rg.A1C("CP: ERROR READING FIELD ", e));
                }
            }
            return sb.toString();
        }
        enumA00 = EnumC32574FPy.A00(h08.setField_);
        if (enumA00 == null) {
            return null;
        }
        return enumA00.name();
    }
}
