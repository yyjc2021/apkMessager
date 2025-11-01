package p000X;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class H9J implements Serializable {
    public static Map A00 = new ConcurrentHashMap();
    public final String fieldName;
    public final byte requirementType;
    public final H9F valueMetaData;

    public H9J(H9F h9f, String str, byte b) {
        this.fieldName = str;
        this.requirementType = b;
        this.valueMetaData = h9f;
    }
}
