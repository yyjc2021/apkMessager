package p000X;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Arrays;
import java.util.Set;

/* renamed from: X.1cz */
/* loaded from: classes2.dex */
public final class C33901cz {
    public static final C33901cz A01 = new C33901cz(RegularImmutableMap.A03);
    public static final Set A02;
    public final ImmutableMap A00;

    static {
        C0SN c0sn = new C0SN(0);
        A02 = c0sn;
        c0sn.add(Boolean.class);
        c0sn.add(Character.class);
        c0sn.add(Byte.class);
        c0sn.add(Short.class);
        c0sn.add(Integer.class);
        c0sn.add(Long.class);
        c0sn.add(Float.class);
        c0sn.add(Double.class);
        c0sn.add(Void.class);
        c0sn.add(String.class);
    }

    public C33901cz(ImmutableMap immutableMap) {
        this.A00 = immutableMap;
    }

    public static int A00(Class cls, String str) {
        int iHashCode;
        if (cls != null) {
            if (str == null) {
                if (A02.contains(cls)) {
                    throw AnonymousClass001.A0L("Simple types can only be used in combination with a unique key");
                }
                iHashCode = cls.hashCode();
            }
            return iHashCode + 31;
        }
        if (str == null) {
            Preconditions.checkArgument(false);
            throw C0RU.createAndThrow();
        }
        iHashCode = str.hashCode();
        return iHashCode + 31;
    }

    public final Object A01(Class cls) {
        return A02(null, cls);
    }

    @Deprecated
    public Object A02(String str, Class cls) {
        return this.A00.get(Integer.valueOf(A00(cls, str)));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equal(this.A00, ((C33901cz) obj).A00);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00});
    }
}
