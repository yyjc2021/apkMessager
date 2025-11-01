package p000X;

import com.facebook.common.util.TriState;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: X.0FA */
/* loaded from: classes.dex */
public final class C0FA {
    public static final C77173i9 A09(AbstractC38141kx abstractC38141kx, String str) {
        C24750yX.A0G(abstractC38141kx, 0);
        return (C77173i9) A0B(abstractC38141kx, C77173i9.class, str);
    }

    public static final ImmutableList A0E(AbstractC38141kx abstractC38141kx, String str) {
        C24750yX.A0G(abstractC38141kx, 0);
        C77173i9 c77173i9A09 = A09(abstractC38141kx, str);
        ImmutableList.Builder builder = new ImmutableList.Builder();
        Iterator it = c77173i9A09.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            builder.add((Object) A0H((AbstractC38141kx) it.next()));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final Iterable A0G(AbstractC38141kx abstractC38141kx, String str) {
        C24750yX.A0G(abstractC38141kx, 0);
        return (Iterable) MoreObjects.firstNonNull(A05(abstractC38141kx, C77173i9.class, str), ImmutableList.m410of());
    }

    public static final String A0H(AbstractC38141kx abstractC38141kx) {
        return A0J(abstractC38141kx, null);
    }

    static {
        C24750yX.A0C(C0FA.class.getName());
    }

    public static final double A00(AbstractC38141kx abstractC38141kx) {
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            return 0.0d;
        }
        if (abstractC38141kx.A0c()) {
            try {
                String strA0K = abstractC38141kx.A0K();
                if (strA0K != null) {
                    return Double.parseDouble(strA0K);
                }
                throw AnonymousClass001.A0O();
            } catch (NumberFormatException unused) {
            }
        } else if (abstractC38141kx.A0b()) {
            return abstractC38141kx.A05();
        }
        return 0.0d;
    }

    public static final int A02(AbstractC38141kx abstractC38141kx, int i) {
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            return i;
        }
        if (abstractC38141kx.A0c()) {
            try {
                String strA0K = abstractC38141kx.A0K();
                if (strA0K != null) {
                    return Integer.parseInt(strA0K);
                }
                throw AnonymousClass001.A0O();
            } catch (NumberFormatException unused) {
            }
        } else if (abstractC38141kx.A0b()) {
            return abstractC38141kx.A07();
        }
        return i;
    }

    public static final long A03(AbstractC38141kx abstractC38141kx, long j) {
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            return j;
        }
        if (abstractC38141kx.A0c()) {
            try {
                String strA0K = abstractC38141kx.A0K();
                if (strA0K != null) {
                    return Long.parseLong(strA0K);
                }
                throw AnonymousClass001.A0O();
            } catch (NumberFormatException unused) {
            }
        } else if (abstractC38141kx.A0b()) {
            return abstractC38141kx.A0B();
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final TriState A04(AbstractC38141kx abstractC38141kx) {
        boolean zA0S;
        int iA07;
        if (abstractC38141kx != null && !abstractC38141kx.A0a()) {
            if (abstractC38141kx.A0Z()) {
                zA0S = abstractC38141kx.A0S();
            } else {
                zA0S = false;
                if (abstractC38141kx.A0c()) {
                    String strA0K = abstractC38141kx.A0K();
                    if (!"on".equals(strA0K) && !ConstantsKt.CAMERA_ID_BACK.equals(strA0K)) {
                        iA07 = "true".equals(strA0K);
                    }
                    zA0S = true;
                } else if (abstractC38141kx.A0b()) {
                    iA07 = abstractC38141kx.A07();
                }
                if (iA07 != 0) {
                    zA0S = true;
                }
            }
            return TriState.valueOf(zA0S);
        }
        return TriState.UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.3i9] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.3i9] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [X.2L6] */
    public static final AbstractC38141kx A07(Object obj) {
        AbstractC38141kx c83183tR;
        Object[] objArr;
        ?? c77173i9;
        if (obj != null) {
            if (obj instanceof CharSequence) {
                c83183tR = new C2R9(obj.toString());
            } else if (obj instanceof Boolean) {
                c83183tR = C77863jZ.A00(AnonymousClass001.A1U(obj));
            } else if (obj instanceof Float) {
                c83183tR = C91994Rk.A00(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                c83183tR = C110555Gj.A00(((Number) obj).doubleValue());
            } else if (obj instanceof Short) {
                c83183tR = C36t.A00(((Number) obj).shortValue());
            } else if (obj instanceof Integer) {
                c83183tR = C2R8.A00(AnonymousClass001.A01(obj));
            } else if (obj instanceof Long) {
                c83183tR = C2L9.A00(AnonymousClass001.A07(obj));
            } else if (obj instanceof BigDecimal) {
                c83183tR = C92004Rl.A00((BigDecimal) obj);
            } else if (obj instanceof BigInteger) {
                c83183tR = C92014Rm.A00((BigInteger) obj);
            } else {
                if (obj instanceof Map) {
                    c77173i9 = new C2L6(C38941mF.A00);
                    Iterator itA12 = AnonymousClass001.A12((Map) obj);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        c77173i9.A0i(A07(entryA13.getValue()), String.valueOf(entryA13.getKey()));
                    }
                } else if (obj instanceof Iterable) {
                    c77173i9 = new C77173i9(C38941mF.A00);
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        c77173i9.A0h(A07(it.next()));
                    }
                } else if (!(obj instanceof Object[]) || (objArr = (Object[]) obj) == null) {
                    Class<?> cls = obj.getClass();
                    if (cls.getAnnotation(JsonSerialize.class) == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Can't convert to json: ");
                        sbA0k.append(obj);
                        throw AnonymousClass002.A05(cls, ", of type: ", sbA0k);
                    }
                    c83183tR = new C83183tR(obj);
                } else {
                    c77173i9 = new C77173i9(C38941mF.A00);
                    for (Object obj2 : objArr) {
                        c77173i9.A0h(A07(obj2));
                    }
                }
                c83183tR = (AbstractC38141kx) c77173i9;
            }
            return c83183tR;
        }
        c83183tR = C105504xM.A00();
        C24750yX.A0C(c83183tR);
        return c83183tR;
    }

    @NeverInline
    public static final C77173i9 A0A(List list) {
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c77173i9.A0i((String) it.next());
        }
        return c77173i9;
    }

    public static final AbstractC88674Bj A0C(Class cls) {
        AbstractC88674Bj abstractC88674BjA01;
        C38941mF c38941mF = C38941mF.A00;
        if (C77173i9.class.equals(cls)) {
            abstractC88674BjA01 = c38941mF.A00();
        } else {
            if (!C2L6.class.equals(cls)) {
                throw AnonymousClass002.A05(cls, "Unsupported node type: ", AnonymousClass001.A0k());
            }
            abstractC88674BjA01 = c38941mF.A01();
        }
        return abstractC88674BjA01;
    }

    public static final C2L6 A0D(Map map) {
        C2L6 c2l6 = new C2L6(C38941mF.A00);
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c2l6.A0r(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
        }
        return c2l6;
    }

    public static final Float A0F(AbstractC38141kx abstractC38141kx, Float f) {
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            return f;
        }
        if (abstractC38141kx.A0c()) {
            try {
                String strA0K = abstractC38141kx.A0K();
                if (strA0K != null) {
                    return Float.valueOf(Float.parseFloat(strA0K));
                }
                throw AnonymousClass001.A0O();
            } catch (NumberFormatException unused) {
            }
        } else if (abstractC38141kx.A0b()) {
            return Float.valueOf(abstractC38141kx.A0J().floatValue());
        }
        return f;
    }

    public static final String A0J(AbstractC38141kx abstractC38141kx, String str) {
        return (abstractC38141kx == null || abstractC38141kx.A0a()) ? str : abstractC38141kx.A0c() ? abstractC38141kx.A0K() : abstractC38141kx.A0b() ? abstractC38141kx.A0J().toString() : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A0L(AbstractC38141kx abstractC38141kx, boolean z) {
        int iA07;
        if (abstractC38141kx == null || abstractC38141kx.A0a()) {
            return z;
        }
        if (abstractC38141kx.A0Z()) {
            return abstractC38141kx.A0S();
        }
        if (abstractC38141kx.A0c()) {
            String strA0K = abstractC38141kx.A0K();
            if ("on".equals(strA0K) || ConstantsKt.CAMERA_ID_BACK.equals(strA0K)) {
                return true;
            }
            iA07 = "true".equals(strA0K);
        } else {
            if (!abstractC38141kx.A0b()) {
                return z;
            }
            iA07 = abstractC38141kx.A07();
        }
        return iA07 != 0;
    }

    public static final float A01(AbstractC38141kx abstractC38141kx, float f) {
        Float fA0F = A0F(abstractC38141kx, Float.valueOf(f));
        if (fA0F != null) {
            return fA0F.floatValue();
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC38141kx A05(AbstractC38141kx abstractC38141kx, Class cls, String str) {
        boolean z;
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(str);
        if (abstractC38141kxA0G != null) {
            z = cls.isInstance(abstractC38141kxA0G);
        }
        Preconditions.checkArgument(z, "Node %s in not an %s in %s", str, cls.getSimpleName(), abstractC38141kx);
        return (AbstractC38141kx) cls.cast(abstractC38141kxA0G);
    }

    public static final AbstractC38141kx A06(Object obj) {
        return A07(obj);
    }

    public static final AbstractC88674Bj A0B(AbstractC38141kx abstractC38141kx, Class cls, String str) {
        AbstractC88674Bj abstractC88674Bj = (AbstractC88674Bj) A05(abstractC38141kx, cls, str);
        return abstractC88674Bj == null ? A0C(cls) : abstractC88674Bj;
    }

    public static final String A0I(AbstractC38141kx abstractC38141kx, String str) {
        C24750yX.A0F(abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G(str);
        if (abstractC38141kxA0G == null) {
            return "";
        }
        String strA0J = A0J(abstractC38141kxA0G, "");
        C24750yX.A0F(strA0J);
        return strA0J;
    }

    public static final ArrayList A0K(JSONArray jSONArray) {
        ArrayList arrayListA00 = AbstractC29301Ir.A00(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            arrayListA00.add(jSONArray.getString(i));
        }
        return arrayListA00;
    }
}
