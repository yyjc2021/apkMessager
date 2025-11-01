package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes10.dex */
public final class PR7 extends TypeAdapter {
    public static final InterfaceC55756Ro0 A01 = new C51279OpD(2);
    public final DateFormat A00 = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf {
        Date date;
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        String strA0P = jsonReader.A0P();
        try {
            synchronized (this) {
                date = this.A00.parse(strA0P);
            }
            return new java.sql.Date(date.getTime());
        } catch (ParseException e) {
            throw C55181Rc1.A00(jsonReader, strA0P, "' as SQL Date; at path ", e);
        }
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        String str;
        Date date = (Date) obj;
        if (date == null) {
            jsonWriter.A09();
            return;
        }
        synchronized (this) {
            str = this.A00.format(date);
        }
        jsonWriter.A0G(str);
    }
}
