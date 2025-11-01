package p000X;

import com.google.gson.stream.JsonReader;

/* renamed from: X.Rc1 */
/* loaded from: classes10.dex */
public class C55181Rc1 extends RuntimeException {
    public static final long serialVersionUID = -4086729973971783390L;

    public static C79503mi A00(JsonReader jsonReader, String str, String str2, Throwable th) {
        return new C79503mi(AbstractC10760Rg.A0x("Failed parsing '", str, str2, jsonReader.A0M()), th);
    }
}
