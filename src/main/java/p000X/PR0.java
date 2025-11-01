package p000X;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes10.dex */
public final class PR0 extends TypeAdapter {

    /* renamed from: $t */
    public final int f3122$t;
    public final Object A00;

    public PR0(Object obj, int i) {
        this.f3122$t = i;
        this.A00 = obj;
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ Object read(JsonReader jsonReader) {
        switch (this.f3122$t) {
            case 0:
                if (jsonReader.A0K() != C0RG.A1G) {
                    return Double.valueOf(jsonReader.A0G());
                }
                jsonReader.A0U();
                return null;
            case 1:
                if (jsonReader.A0K() != C0RG.A1G) {
                    return Float.valueOf((float) jsonReader.A0G());
                }
                jsonReader.A0U();
                return null;
            case 2:
                return new AtomicLong(AnonymousClass001.A07(((TypeAdapter) this.A00).read(jsonReader)));
            default:
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                jsonReader.A0Q();
                while (jsonReader.A0W()) {
                    C18N.A1R(arrayListA0t, AnonymousClass001.A07(((TypeAdapter) this.A00).read(jsonReader)));
                }
                jsonReader.A0S();
                int size = arrayListA0t.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, AnonymousClass001.A07(arrayListA0t.get(i)));
                }
                return atomicLongArray;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public /* bridge */ /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
        switch (this.f3122$t) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    double dDoubleValue = number.doubleValue();
                    InterfaceC55755Rnz interfaceC55755Rnz = Gson.A0H;
                    if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
                        jsonWriter.A0A(dDoubleValue);
                        return;
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(dDoubleValue);
                        throw AnonymousClass001.A0M(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.", sbA0k);
                    }
                }
                break;
            case 1:
                Number numberValueOf = (Number) obj;
                if (numberValueOf != null) {
                    float fFloatValue = numberValueOf.floatValue();
                    double d = fFloatValue;
                    InterfaceC55755Rnz interfaceC55755Rnz2 = Gson.A0H;
                    if (Double.isNaN(d) || Double.isInfinite(d)) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append(d);
                        throw AnonymousClass001.A0M(" is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.", sbA0k2);
                    }
                    if (!(numberValueOf instanceof Float)) {
                        numberValueOf = Float.valueOf(fFloatValue);
                    }
                    jsonWriter.A0D(numberValueOf);
                    return;
                }
                break;
            case 2:
                ((TypeAdapter) this.A00).write(jsonWriter, Long.valueOf(((AtomicLong) obj).get()));
                return;
            default:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                jsonWriter.A05();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    ((TypeAdapter) this.A00).write(jsonWriter, Long.valueOf(atomicLongArray.get(i)));
                }
                jsonWriter.A07();
                return;
        }
        jsonWriter.A09();
    }
}
