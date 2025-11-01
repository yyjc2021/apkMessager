package p000X;

import com.facebook.graphql.enums.EnumHelper;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5WX, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5WX implements InterfaceC163897lF {
    public final C5WY A00 = C5WY.A00;

    @Override // p000X.InterfaceC163897lF
    public void A6l(EES ees, InterfaceC118405he interfaceC118405he) {
        Object string;
        Long lA0g;
        C24750yX.A0G(ees, 0);
        C24750yX.A0G(interfaceC118405he, 1);
        AIGeneratedMetadata aIGeneratedMetadata = (AIGeneratedMetadata) interfaceC118405he;
        Boolean bool = (Boolean) AbstractC12100Xa.A0V(aIGeneratedMetadata.A03);
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("is_ai_generated", true);
        } catch (JSONException unused) {
        }
        String str = (String) AbstractC12100Xa.A0V(aIGeneratedMetadata.A02);
        Long lValueOf = Long.valueOf((str == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? 0L : lA0g.longValue());
        if (lValueOf == null || (string = lValueOf.toString()) == null) {
            try {
                string = JSONObject.NULL;
            } catch (JSONException unused2) {
            }
        }
        jSONObjectA15.put("gen_ai_integrity_ent_id", string);
        String str2 = (String) AbstractC12100Xa.A0V(aIGeneratedMetadata.A00);
        if (str2 == null) {
            str2 = null;
        }
        Enum enumA00 = EnumHelper.A00(str2, C6HJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        try {
            jSONObjectA15.put("ai_product", enumA00 == null ? JSONObject.NULL : enumA00.toString());
        } catch (JSONException unused3) {
        }
        Object objA0V = AbstractC12100Xa.A0V(aIGeneratedMetadata.A04);
        Object obj = objA0V != null ? objA0V : null;
        try {
            if (obj == null) {
                AbstractC93734aB.A1Z("original_prompt_text", jSONObjectA15);
            } else {
                jSONObjectA15.put("original_prompt_text", obj);
            }
        } catch (JSONException unused4) {
        }
        Object objA0V2 = AbstractC12100Xa.A0V(aIGeneratedMetadata.A01);
        if (objA0V2 == null) {
            objA0V2 = "";
        }
        try {
            jSONObjectA15.put("imagine_intent_feature", objA0V2);
        } catch (JSONException unused5) {
        }
        try {
            AbstractC93734aB.A1O(ees, jSONObjectA15, "ai_metadata");
        } catch (JSONException unused6) {
        }
    }

    @Override // p000X.InterfaceC163897lF
    public /* bridge */ /* synthetic */ InterfaceC21907AcR Auz() {
        return this.A00;
    }
}
