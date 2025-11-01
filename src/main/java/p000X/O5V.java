package p000X;

import android.util.JsonWriter;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O5V implements InterfaceC60135U9z, OXF {
    public JsonWriter A00;
    public InterfaceC60205UDk A01;
    public Map A02;
    public Map A03;
    public boolean A04;
    public boolean A05;

    public static void A00(O5V o5v) {
        if (!o5v.A04) {
            throw AnonymousClass001.A0P("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }

    private void A01(Object obj, String str) throws IOException {
        if (!this.A05) {
            A00(this);
            JsonWriter jsonWriter = this.A00;
            jsonWriter.name(str);
            if (obj == null) {
                jsonWriter.nullValue();
                return;
            }
        } else {
            if (obj == null) {
                return;
            }
            A00(this);
            this.A00.name(str);
        }
        A02(obj);
    }

    public void A02(Object obj) throws IOException {
        JsonWriter jsonWriter;
        JsonWriter jsonWriter2;
        int i = 0;
        if (obj != null) {
            if (obj instanceof Number) {
                this.A00.value((Number) obj);
                return;
            }
            Class<?> cls = obj.getClass();
            if (!cls.isArray()) {
                if (!(obj instanceof Collection)) {
                    if (obj instanceof Map) {
                        jsonWriter = this.A00;
                        jsonWriter.beginObject();
                        Iterator itA12 = AnonymousClass001.A12((Map) obj);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            Object key = entryA13.getKey();
                            try {
                                A01(entryA13.getValue(), (String) key);
                            } catch (ClassCastException e) {
                                throw new C59884TzG(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e);
                            }
                        }
                    } else {
                        InterfaceC60119U8w interfaceC60119U8w = (InterfaceC60119U8w) this.A02.get(cls);
                        if (interfaceC60119U8w == null) {
                            InterfaceC60119U8w interfaceC60119U8w2 = (InterfaceC60119U8w) this.A03.get(cls);
                            if (interfaceC60119U8w2 != null) {
                                interfaceC60119U8w2.AQp(obj, this);
                                return;
                            } else {
                                if (obj instanceof Enum) {
                                    String strName = ((Enum) obj).name();
                                    A00(this);
                                    this.A00.value(strName);
                                    return;
                                }
                                interfaceC60119U8w = this.A01;
                            }
                        }
                        this.A00.beginObject();
                        interfaceC60119U8w.AQp(obj, this);
                        jsonWriter = this.A00;
                    }
                    jsonWriter.endObject();
                    return;
                }
                jsonWriter2 = this.A00;
                jsonWriter2.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    A02(it.next());
                }
            } else if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                A00(this);
                if (bArr != null) {
                    this.A00.value(AbstractC44811L6q.A0l(bArr));
                    return;
                }
            } else {
                jsonWriter2 = this.A00;
                jsonWriter2.beginArray();
                if (obj instanceof int[]) {
                    int length = ((int[]) obj).length;
                    while (i < length) {
                        jsonWriter2.value(r7[i]);
                        i++;
                    }
                } else if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    int length2 = jArr.length;
                    while (i < length2) {
                        long j = jArr[i];
                        A00(this);
                        this.A00.value(j);
                        i++;
                    }
                } else if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    int length3 = dArr.length;
                    while (i < length3) {
                        jsonWriter2.value(dArr[i]);
                        i++;
                    }
                } else if (obj instanceof boolean[]) {
                    boolean[] zArr = (boolean[]) obj;
                    int length4 = zArr.length;
                    while (i < length4) {
                        jsonWriter2.value(zArr[i]);
                        i++;
                    }
                } else if (obj instanceof Number[]) {
                    for (Number number : (Number[]) obj) {
                        A02(number);
                    }
                } else {
                    for (Object obj2 : (Object[]) obj) {
                        A02(obj2);
                    }
                }
            }
            jsonWriter2.endArray();
            return;
        }
        this.A00.nullValue();
    }

    @Override // p000X.InterfaceC60135U9z
    public void A5A(C58543TMy c58543TMy, long j) throws IOException {
        String str = c58543TMy.A00;
        A00(this);
        this.A00.name(str);
        A00(this);
        this.A00.value(j);
    }

    @Override // p000X.InterfaceC60135U9z
    public void A5B(C58543TMy c58543TMy, Object obj) throws IOException {
        A01(obj, c58543TMy.A00);
    }

    @Override // p000X.OXF
    public /* bridge */ /* synthetic */ void A5C(String str) throws IOException {
        A00(this);
        this.A00.value(str);
    }

    @Override // p000X.OXF
    public /* bridge */ /* synthetic */ void A5D(boolean z) throws IOException {
        A00(this);
        this.A00.value(z);
    }
}
