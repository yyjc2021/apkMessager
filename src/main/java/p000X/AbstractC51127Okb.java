package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* renamed from: X.Okb */
/* loaded from: classes10.dex */
public abstract class AbstractC51127Okb {
    public static final SerialDescriptor A00 = C51142Oks.A00("kotlinx.serialization.json.JsonUnquotedLiteral", C5IV.A01);

    public static final int A00(JsonPrimitive jsonPrimitive) {
        C24750yX.A0G(jsonPrimitive, 0);
        try {
            String strA00 = jsonPrimitive.A00();
            long jA08 = new C5IE(strA00).A08();
            if (-2147483648L > jA08 || jA08 > 2147483647L) {
                throw AbstractC50863Ofy.A0k(AbstractC10760Rg.A0Z(strA00, " is not an Int"));
            }
            return (int) jA08;
        } catch (C55463RiJ e) {
            throw AbstractC50863Ofy.A0k(e.getMessage());
        }
    }

    public static final long A01(JsonPrimitive jsonPrimitive) {
        C24750yX.A0G(jsonPrimitive, 0);
        try {
            return new C5IE(jsonPrimitive.A00()).A08();
        } catch (C55463RiJ e) {
            throw AbstractC50863Ofy.A0k(e.getMessage());
        }
    }

    public static final Boolean A02(JsonPrimitive jsonPrimitive) {
        C24750yX.A0G(jsonPrimitive, 0);
        String strA00 = jsonPrimitive.A00();
        C24750yX.A0G(strA00, 0);
        if (strA00.equalsIgnoreCase("true")) {
            return true;
        }
        return strA00.equalsIgnoreCase("false") ? false : null;
    }

    public static final Integer A03(JsonPrimitive jsonPrimitive) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(new C5IE(jsonPrimitive.A00()).A08());
        } catch (C55463RiJ unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        long jLongValue = lValueOf.longValue();
        if (-2147483648L > jLongValue || jLongValue > 2147483647L) {
            return null;
        }
        return Integer.valueOf((int) jLongValue);
    }

    public static final String A04(JsonPrimitive jsonPrimitive) {
        if (jsonPrimitive instanceof JsonNull) {
            return null;
        }
        return jsonPrimitive.A00();
    }

    public static final JsonArray A05(JsonElement jsonElement) {
        JsonArray jsonArray;
        C24750yX.A0G(jsonElement, 0);
        if ((jsonElement instanceof JsonArray) && (jsonArray = (JsonArray) jsonElement) != null) {
            return jsonArray;
        }
        A08("JsonArray", jsonElement);
        throw C0RU.createAndThrow();
    }

    public static final JsonObject A06(JsonElement jsonElement) {
        JsonObject jsonObject;
        C24750yX.A0G(jsonElement, 0);
        if ((jsonElement instanceof JsonObject) && (jsonObject = (JsonObject) jsonElement) != null) {
            return jsonObject;
        }
        A08("JsonObject", jsonElement);
        throw C0RU.createAndThrow();
    }

    public static final JsonPrimitive A07(JsonElement jsonElement) {
        JsonPrimitive jsonPrimitive;
        C24750yX.A0G(jsonElement, 0);
        if ((jsonElement instanceof JsonPrimitive) && (jsonPrimitive = (JsonPrimitive) jsonElement) != null) {
            return jsonPrimitive;
        }
        A08("JsonPrimitive", jsonElement);
        throw C0RU.createAndThrow();
    }

    public static final void A08(String str, JsonElement jsonElement) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC50865Og0.A1T(jsonElement, "Element ", sbA0k);
        sbA0k.append(" is not a ");
        throw AnonymousClass001.A0M(str, sbA0k);
    }

    public static final boolean A09(JsonPrimitive jsonPrimitive) {
        Boolean bool;
        String strA00 = jsonPrimitive.A00();
        C24750yX.A0G(strA00, 0);
        if (strA00.equalsIgnoreCase("true")) {
            bool = true;
        } else {
            if (!strA00.equalsIgnoreCase("false")) {
                throw AnonymousClass001.A0Q(" does not represent a Boolean", AbstractC44811L6q.A0o(jsonPrimitive));
            }
            bool = false;
        }
        return bool.booleanValue();
    }
}
