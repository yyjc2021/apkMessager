package com.google.gson;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C1286464j;
import p000X.C179868cw;
import p000X.C18P;
import p000X.C51981PQq;
import p000X.C51991PRg;

/* loaded from: classes10.dex */
public abstract class TypeAdapter {
    public final Object fromJson(Reader reader) {
        return read(new JsonReader(reader));
    }

    public final Object fromJsonTree(JsonElement jsonElement) {
        try {
            return read(new C51991PRg(jsonElement));
        } catch (IOException e) {
            throw new C51981PQq(e);
        }
    }

    public final TypeAdapter nullSafe() {
        return new C1286464j(this);
    }

    public abstract Object read(JsonReader jsonReader);

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new C51981PQq(e);
        }
    }

    public final JsonElement toJsonTree(Object obj) {
        try {
            C179868cw c179868cw = new C179868cw();
            write(c179868cw, obj);
            List list = c179868cw.A02;
            if (list.isEmpty()) {
                return c179868cw.A00;
            }
            throw C18P.A0d(list, "Expected one JSON element but was ", AnonymousClass001.A0k());
        } catch (IOException e) {
            throw new C51981PQq(e);
        }
    }

    public abstract void write(JsonWriter jsonWriter, Object obj);

    public final Object fromJson(String str) {
        return fromJson(new StringReader(str));
    }

    public final void toJson(Writer writer, Object obj) {
        write(new JsonWriter(writer), obj);
    }
}
