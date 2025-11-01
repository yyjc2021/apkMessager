package p000X;

import com.facebook.graphql.enums.EnumHelper;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.8sH */
/* loaded from: classes5.dex */
public abstract class AbstractC187648sH {
    public static Exception A02;
    public final JSONObject A00;
    public final JSONObject A01;

    public AbstractC187648sH(JSONObject jSONObject) {
        this.A00 = jSONObject;
        this.A01 = jSONObject;
    }

    public static ImmutableList A01(JSONObject jSONObject) throws NoSuchMethodException, SecurityException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("memory_context_messages");
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        try {
            Constructor constructor = C9DV.class.getConstructor(JSONObject.class);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    try {
                        builderA0x.add(constructor.newInstance(jSONObjectOptJSONObject));
                    } catch (InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            return builderA0x.build();
        } catch (IllegalAccessException | NoSuchMethodException unused2) {
            return ImmutableList.m410of();
        }
    }

    public final AbstractC187648sH A02(Class cls, String str) {
        JSONObject jSONObjectOptJSONObject = this.A00.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            return (AbstractC187648sH) cls.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            A02 = e;
            return null;
        }
    }

    public final ImmutableList A03(String str) {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                builder.add((Object) Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
            }
            ImmutableList immutableListBuild = builder.build();
            if (immutableListBuild != null) {
                return immutableListBuild;
            }
        }
        return C18N.A0c();
    }

    @NeverInline
    public final ImmutableList A04(String str) {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            builderA0x.add((Object) jSONArrayOptJSONArray.optString(i));
        }
        return builderA0x.build();
    }

    public final ImmutableList A05(String str) {
        ImmutableList immutableListA04 = A04(str);
        return immutableListA04 == null ? C18N.A0c() : immutableListA04;
    }

    public final ImmutableList A06(String str, Class cls) throws NoSuchMethodException, SecurityException {
        JSONArray jSONArrayOptJSONArray = this.A00.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        try {
            Constructor constructor = cls.getConstructor(JSONObject.class);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    try {
                        builderA0x.add(constructor.newInstance(jSONObjectOptJSONObject));
                    } catch (InstantiationException | InvocationTargetException unused) {
                    }
                }
            }
            return builderA0x.build();
        } catch (IllegalAccessException | NoSuchMethodException unused2) {
            return ImmutableList.m410of();
        }
    }

    @NeverInline
    public final ImmutableList A07(String str, Class cls) throws NoSuchMethodException, SecurityException {
        ImmutableList immutableListA06 = A06(str, cls);
        return immutableListA06 == null ? C18N.A0c() : immutableListA06;
    }

    public final Enum A08(String str, Enum r3) {
        Enum enumA00 = EnumHelper.A00(this.A00.optString(str), r3);
        C24750yX.A0C(enumA00);
        return enumA00;
    }

    public final Enum A09(String str, Enum r4) {
        JSONObject jSONObject = this.A00;
        if (jSONObject.isNull(str)) {
            return null;
        }
        return EnumHelper.A00(jSONObject.optString(str), r4);
    }

    public final String A0A(String str) {
        JSONObject jSONObject = this.A00;
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }

    @NeverInline
    public final String A0B(String str) {
        String strOptString = this.A00.optString(str);
        C24750yX.A0C(strOptString);
        return strOptString;
    }

    public final boolean A0C(String str) {
        JSONObject jSONObject = this.A00;
        return jSONObject.optBoolean(str, jSONObject.optInt(str) == 1);
    }
}
