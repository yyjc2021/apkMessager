package p000X;

import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.6AI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6AI implements InterfaceC163187k2 {
    public static final C6AI A01 = new C6AI();
    public static final C273418w A00 = C273518x.A00(284);

    public final C149956yZ A00(C153557Fu c153557Fu) {
        boolean z;
        String strA0X;
        JSONObject jSONObject = null;
        String strA0B = c153557Fu.A0B("title");
        String strA0A = c153557Fu.A0A("subtitle");
        String strA0A2 = c153557Fu.A0A("metadata");
        AbstractC187648sH abstractC187648sHA02 = c153557Fu.A02(C153547Ft.class, "preview");
        if (abstractC187648sHA02 != null) {
            jSONObject = abstractC187648sHA02.A00;
            z = true;
        } else {
            z = false;
        }
        BTI bti = null;
        if (z) {
            EnumC198339Yo enumC198339Yo = (EnumC198339Yo) AbstractC93754aD.A0j(EnumC198339Yo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "style", jSONObject);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image");
            if (jSONObjectOptJSONObject != null) {
                try {
                    AbstractC187648sH abstractC187648sH = (AbstractC187648sH) C153567Fv.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                    if (abstractC187648sH != null && (strA0X = AbstractC93764aE.A0X(new C7A7(abstractC187648sH.A00), C273418w.A0D(A00))) != null) {
                        bti = new BTI(AbstractC93734aB.A0F(strA0X), enumC198339Yo);
                    }
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                    AbstractC187648sH.A02 = e;
                }
            }
        }
        EnumC198289Yj enumC198289Yj = EnumC198289Yj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
        EnumC198289Yj enumC198289Yj2 = (EnumC198289Yj) c153557Fu.A09("accessory", enumC198289Yj);
        if (enumC198289Yj2 == null) {
            enumC198289Yj2 = enumC198289Yj;
        }
        C149956yZ c149956yZ = new C149956yZ();
        c149956yZ.A04 = strA0B;
        c149956yZ.A03 = strA0A;
        c149956yZ.A02 = strA0A2;
        c149956yZ.A00 = bti;
        c149956yZ.A01 = enumC198289Yj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c149956yZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163187k2
    public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
        C24750yX.A0G(interfaceC165277nf, 0);
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
        if (abstractC187648sH.A0B("__typename").hashCode() != -204032965) {
            return null;
        }
        return A00(new C153557Fu(abstractC187648sH.A00));
    }
}
