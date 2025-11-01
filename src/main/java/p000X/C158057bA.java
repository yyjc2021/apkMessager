package p000X;

import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.JsonObject;

/* renamed from: X.7bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158057bA {
    public static final C158057bA A00 = new C158057bA();

    public static final String A00(String str, JsonObject jsonObject) {
        JsonElement jsonElement = (JsonElement) jsonObject.get(str);
        if (jsonElement != null) {
            return AbstractC51127Okb.A04(AbstractC51127Okb.A07(jsonElement));
        }
        return null;
    }

    public static final JsonObject A01(C5qI c5qI) {
        String str = c5qI.A02;
        if (str != null) {
            return AbstractC51127Okb.A06((JsonElement) C5I4.A03.A00(str, JsonElementSerializer.A00));
        }
        throw AnonymousClass001.A0L("Jewel actionParams property cannot be null");
    }

    public final String A02(C5qI c5qI, String str) {
        String strA04;
        C24750yX.A0G(c5qI, 0);
        JsonElement jsonElement = (JsonElement) A01(c5qI).get("additional_params");
        if (jsonElement != null && (strA04 = AbstractC51127Okb.A04(AbstractC51127Okb.A07(jsonElement))) != null) {
            try {
                JsonElement jsonElement2 = (JsonElement) AbstractC51127Okb.A06((JsonElement) C5I4.A03.A00(strA04, JsonElementSerializer.A00)).get(str);
                if (jsonElement2 != null) {
                    return AbstractC51127Okb.A04(AbstractC51127Okb.A07(jsonElement2));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
