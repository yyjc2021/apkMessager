package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.PQw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51987PQw extends TypeAdapter {
    public Map A00;

    public Object A00() {
        return ((PRI) this).A00.AHq();
    }

    @Override // com.google.gson.TypeAdapter
    public Object read(JsonReader jsonReader) throws IllegalAccessException, C52131Pcf, IllegalArgumentException {
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        Object objA00 = A00();
        try {
            jsonReader.A0R();
            while (jsonReader.A0W()) {
                C53511QKw c53511QKw = (C53511QKw) this.A00.get(jsonReader.A0O());
                if (c53511QKw == null || !c53511QKw.A03) {
                    jsonReader.A0V();
                } else if (this instanceof PRJ) {
                    PRJ prj = (PRJ) this;
                    Object[] objArr = (Object[]) objA00;
                    Map map = prj.A01;
                    String str = c53511QKw.A00;
                    Number numberA0m = C18N.A0m(str, map);
                    if (numberA0m == null) {
                        throw AnonymousClass001.A0P(AbstractC10760Rg.A12("Could not find the index in the constructor '", AbstractC54006Qle.A01(prj.A00), "' for field with name '", str, "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters."));
                    }
                    int iIntValue = numberA0m.intValue();
                    Object obj = c53511QKw.A06.read(jsonReader);
                    if (obj == null && c53511QKw.A0A) {
                        throw new C55181Rc1(AbstractC10760Rg.A0x("null is not allowed as value for record component '", str, "' of primitive type; at path ", jsonReader.A0L()));
                    }
                    objArr[iIntValue] = obj;
                } else {
                    Object obj2 = c53511QKw.A06.read(jsonReader);
                    if (obj2 != null || !c53511QKw.A0A) {
                        if (c53511QKw.A0B) {
                            throw new C51981PQq(AbstractC10760Rg.A0Z("Cannot set value of 'static final' ", AbstractC54006Qle.A00(c53511QKw.A02)));
                        }
                        c53511QKw.A02.set(objA00, obj2);
                    }
                }
            }
            jsonReader.A0T();
            if (!(this instanceof PRJ)) {
                return objA00;
            }
            PRJ prj2 = (PRJ) this;
            Object[] objArr2 = (Object[]) objA00;
            try {
                return prj2.A00.newInstance(objArr2);
            } catch (IllegalAccessException e) {
                PlL plL = AbstractC54006Qle.A00;
                throw C18N.A0r("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            } catch (IllegalArgumentException | InstantiationException e2) {
                throw C18N.A0r(AbstractC10760Rg.A0x("Failed to invoke constructor '", AbstractC54006Qle.A01(prj2.A00), "' with args ", Arrays.toString(objArr2)), e2);
            } catch (InvocationTargetException e3) {
                throw C18N.A0r(AbstractC10760Rg.A0x("Failed to invoke constructor '", AbstractC54006Qle.A01(prj2.A00), "' with args ", Arrays.toString(objArr2)), e3.getCause());
            }
        } catch (IllegalAccessException e4) {
            PlL plL2 = AbstractC54006Qle.A00;
            throw C18N.A0r("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e4);
        } catch (IllegalStateException e5) {
            throw new C79503mi(e5);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        if (obj == null) {
            jsonWriter.A09();
            return;
        }
        jsonWriter.A06();
        try {
            Iterator itA0u = C18O.A0u(this.A00);
            while (itA0u.hasNext()) {
                C53511QKw c53511QKw = (C53511QKw) itA0u.next();
                if (c53511QKw.A04) {
                    Method method = c53511QKw.A09;
                    if (method != null) {
                        try {
                            objInvoke = method.invoke(obj, null);
                        } catch (InvocationTargetException e) {
                            throw new C51981PQq(AbstractC10760Rg.A0k("Accessor ", AbstractC54006Qle.A00(method), " threw exception"), e.getCause());
                        }
                    } else {
                        objInvoke = c53511QKw.A02.get(obj);
                    }
                    if (objInvoke != obj) {
                        jsonWriter.A0F(c53511QKw.A01);
                        (c53511QKw.A0C ? c53511QKw.A06 : new PR4(c53511QKw.A05, c53511QKw.A06, c53511QKw.A08.type)).write(jsonWriter, objInvoke);
                    }
                }
            }
            jsonWriter.A08();
        } catch (IllegalAccessException e2) {
            PlL plL = AbstractC54006Qle.A00;
            throw C18N.A0r("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e2);
        }
    }
}
