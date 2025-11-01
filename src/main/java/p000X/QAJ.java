package p000X;

import com.google.gson.JsonElement;
import com.google.gson.stream.JsonReader;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes10.dex */
public abstract class QAJ {
    public static JsonElement A00(JsonReader jsonReader) {
        try {
            try {
                jsonReader.A0K();
                try {
                    return (JsonElement) AbstractC1286364i.A0F.read(jsonReader);
                } catch (EOFException e) {
                    throw new C79503mi(e);
                }
            } catch (C52131Pcf e2) {
                throw new C79503mi(e2);
            } catch (IOException e3) {
                throw new C51981PQq(e3);
            } catch (NumberFormatException e4) {
                throw new C79503mi(e4);
            }
        } catch (EOFException unused) {
            return C179858ct.A00;
        }
    }
}
