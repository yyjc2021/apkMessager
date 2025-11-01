package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.PQy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51989PQy extends TypeAdapter {
    public static final InterfaceC55756Ro0 A01;
    public InterfaceC55755Rnz A00;

    static {
        PjM pjM = PjM.A01;
        C51989PQy c51989PQy = new C51989PQy();
        c51989PQy.A00 = pjM;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = new C54638REu(c51989PQy, 0);
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf {
        Integer numA0K = jsonReader.A0K();
        int iIntValue = numA0K.intValue();
        if (iIntValue == 8) {
            jsonReader.A0U();
            return null;
        }
        if (iIntValue == 6 || iIntValue == 5) {
            return this.A00.Cl0(jsonReader);
        }
        throw new C79503mi(AbstractC10760Rg.A0x("Expecting number, got: ", AbstractC53806Qbd.A02(numA0K), "; at path ", jsonReader.A0L()));
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        jsonWriter.A0D((Number) obj);
    }
}
