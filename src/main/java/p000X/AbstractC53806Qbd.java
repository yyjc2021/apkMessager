package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.gson.stream.JsonReader;

/* renamed from: X.Qbd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53806Qbd {
    public static IllegalStateException A00(C51991PRg c51991PRg, Integer num, String str) {
        return new IllegalStateException(AbstractC10760Rg.A12("Expected ", str, " but was ", num != null ? A02(num) : StrictModeDI.empty, AbstractC10760Rg.A0Z(" at path ", C51991PRg.A01(c51991PRg, false))));
    }

    public static IllegalStateException A01(JsonReader jsonReader, String str) throws C52131Pcf {
        Integer numA0K = jsonReader.A0K();
        return new IllegalStateException(AbstractC10760Rg.A0k(str, numA0K != null ? A02(numA0K) : StrictModeDI.empty, jsonReader.A0N()));
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "END_ARRAY";
            case 2:
                return "BEGIN_OBJECT";
            case 3:
                return "END_OBJECT";
            case 4:
                return "NAME";
            case 5:
                return "STRING";
            case 6:
                return "NUMBER";
            case 7:
                return "BOOLEAN";
            case 8:
                return "NULL";
            case 9:
                return "END_DOCUMENT";
            default:
                return "BEGIN_ARRAY";
        }
    }
}
