package p000X;

import android.content.res.Resources;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* renamed from: X.6AK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AK implements InterfaceC163187k2 {
    public static final C6AK A01 = new C6AK();
    public static final C273418w A00 = C273518x.A00(65574);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163187k2
    public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) throws Resources.NotFoundException {
        boolean z;
        AbstractC187648sH abstractC187648sH;
        Resources resourcesA06;
        int i;
        Object[] objArr;
        String string;
        JSONObject jSONObject = null;
        C24750yX.A0G(interfaceC165277nf, 0);
        AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) interfaceC165277nf;
        if (abstractC187648sH2.A0B("__typename").hashCode() != 1264474980) {
            z = false;
        } else {
            jSONObject = abstractC187648sH2.A00;
            z = true;
        }
        if (z) {
            String strA19 = AbstractC93734aB.A19("name", jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("subscription_schedule");
            if (jSONObjectOptJSONObject == null) {
                abstractC187648sH = null;
            } else {
                try {
                    abstractC187648sH = (AbstractC187648sH) C153677Gg.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                    AbstractC187648sH.A02 = e;
                    abstractC187648sH = null;
                }
            }
            if (AbstractC93764aE.A02(abstractC187648sH) == -950511126) {
                JSONObject jSONObject2 = abstractC187648sH.A00;
                if (AbstractC93744aC.A01(abstractC187648sH) == -950511126) {
                    BT1 bt1A00 = D9S.A00(jSONObject2.optInt("absolute_timestamp"));
                    resourcesA06 = AbstractC93744aC.A06(A00);
                    i = 2132018207;
                    objArr = new Object[]{bt1A00.A00, bt1A00.A01};
                    string = resourcesA06.getString(i, objArr);
                    C24750yX.A0C(string);
                }
            } else if (AbstractC93744aC.A01(abstractC187648sH) == -930687884) {
                JSONObject jSONObject3 = abstractC187648sH.A00;
                long jOptInt = jSONObject3.optInt("relative_timestamp");
                int iOrdinal = ((Iy4) AbstractC93754aD.A0j(Iy4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "recurrence_type", jSONObject3)).ordinal();
                if (iOrdinal == 2) {
                    resourcesA06 = AbstractC93744aC.A06(A00);
                    i = 2132018213;
                    objArr = new Object[]{D9S.A02("h:mm a", D9S.A03(jOptInt))};
                    string = resourcesA06.getString(i, objArr);
                    C24750yX.A0C(string);
                } else if (iOrdinal == 1) {
                    BT1 bt1A01 = D9S.A01(jOptInt);
                    string = AbstractC93744aC.A06(A00).getString(2132018223, bt1A01.A00, bt1A01.A01);
                    C24750yX.A0F(string);
                } else {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    string = "";
                }
            }
            return new C149956yZ(null, EnumC198289Yj.CHEVRON, strA19, string);
        }
        return null;
    }
}
