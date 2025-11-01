package p000X;

import com.google.gson.stream.JsonReader;
import redex.C$StoreFenceHelper;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes10.dex */
public abstract class PjM implements InterfaceC55755Rnz {
    public static final PjM A00 = new PjM() { // from class: X.PQs
        @Override // p000X.InterfaceC55755Rnz
        public /* bridge */ /* synthetic */ Number Cl0(JsonReader jsonReader) {
            return Double.valueOf(jsonReader.A0G());
        }
    };
    public static final PjM A01 = new PjM() { // from class: X.PQt
        @Override // p000X.InterfaceC55755Rnz
        public Number Cl0(JsonReader jsonReader) throws C52131Pcf {
            String strA0P = jsonReader.A0P();
            C52327Pki c52327Pki = new C52327Pki();
            c52327Pki.value = strA0P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c52327Pki;
        }
    };

    public PjM(String str, int i) {
    }
}
