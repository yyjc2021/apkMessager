package p000X;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes10.dex */
public final class PR8 extends TypeAdapter {
    public static final InterfaceC55756Ro0 A01 = new C51279OpD(3);
    public final DateFormat A00 = new SimpleDateFormat("hh:mm:ss a");

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) throws C52131Pcf {
        Time time;
        if (jsonReader.A0K() == C0RG.A1G) {
            jsonReader.A0U();
            return null;
        }
        String strA0P = jsonReader.A0P();
        try {
            synchronized (this) {
                time = new Time(this.A00.parse(strA0P).getTime());
            }
            return time;
        } catch (ParseException e) {
            throw C55181Rc1.A00(jsonReader, strA0P, "' as SQL Time; at path ", e);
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
