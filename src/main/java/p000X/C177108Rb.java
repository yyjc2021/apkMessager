package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.8Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177108Rb extends C0RQ implements Function2 {
    public final /* synthetic */ JSONObject $jsonObject;
    public final /* synthetic */ boolean $skipDisabled;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C177108Rb(JSONObject jSONObject, boolean z) {
        super(2);
        this.$skipDisabled = z;
        this.$jsonObject = jSONObject;
    }

    @Override // kotlin.jvm.functions.Function2
    @NeverInline
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws JSONException {
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        C24750yX.A0G(str, 0);
        if (zBooleanValue || !this.$skipDisabled) {
            this.$jsonObject.put(str, zBooleanValue);
        }
        return C0Es.A00;
    }
}
