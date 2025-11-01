package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.4F6, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4F6 extends C4MV implements Serializable {
    public static final long serialVersionUID = 1;
    public transient LinkedHashMap A00;
    public List _objectIdResolvers;

    public Object A0s(AbstractC78133k5 abstractC78133k5, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, Object obj) {
        Object[] objArr;
        String str;
        C38921mD c38921mD = this._config;
        C38981mM c38981mMA00 = c38921mD._rootName;
        if (!(c38981mMA00 != null ? !c38981mMA00.A02() : c38921mD.A0G(EnumC38931mE.A0L))) {
            return obj == null ? jsonDeserializer.A0P(abstractC78133k5, this) : jsonDeserializer.A0R(abstractC78133k5, this, obj);
        }
        if (c38981mMA00 == null) {
            c38981mMA00 = c38921mD._rootNames.A00(c38921mD, abstractC38111ku._class);
        }
        String str2 = c38981mMA00._simpleName;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        EnumC39391nP enumC39391nP = EnumC39391nP.A06;
        if (enumC39391nPA2C != enumC39391nP) {
            C39001mO[] c39001mOArr = C38991mN.A01;
            objArr = new Object[]{str2 == null ? "[null]" : C38991mN.A09(str2), enumC39391nPA2C};
            str = "Current token not START_OBJECT (needed to unwrap root name %s), but %s";
        } else {
            EnumC39391nP enumC39391nPA22 = abstractC78133k5.A22();
            enumC39391nP = EnumC39391nP.A03;
            if (enumC39391nPA22 != enumC39391nP) {
                C39001mO[] c39001mOArr2 = C38991mN.A01;
                objArr = new Object[]{str2 == null ? "[null]" : C38991mN.A09(str2), abstractC78133k5.A2C()};
                str = "Current token not FIELD_NAME (to contain expected root name %s), but %s";
            } else {
                String strA1p = abstractC78133k5.A1p();
                if (!str2.equals(strA1p)) {
                    A0c(abstractC38111ku, strA1p, "Root name (%s) does not match expected (%s) for type %s", strA1p == null ? "[null]" : C38991mN.A09(strA1p), C38991mN.A09(str2), C38991mN.A04(abstractC38111ku));
                    throw C0RU.createAndThrow();
                }
                abstractC78133k5.A22();
                Object objA0P = obj == null ? jsonDeserializer.A0P(abstractC78133k5, this) : jsonDeserializer.A0R(abstractC78133k5, this, obj);
                EnumC39391nP enumC39391nPA222 = abstractC78133k5.A22();
                enumC39391nP = EnumC39391nP.A02;
                if (enumC39391nPA222 == enumC39391nP) {
                    return objA0P;
                }
                objArr = new Object[]{C38991mN.A09(str2), abstractC78133k5.A2C()};
                str = "Current token not END_OBJECT (to match wrapper object with root name %s), but %s";
            }
        }
        A0Z(enumC39391nP, abstractC38111ku, str, objArr);
        throw C0RU.createAndThrow();
    }
}
