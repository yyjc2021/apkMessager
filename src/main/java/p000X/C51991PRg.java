package p000X;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.PRg */
/* loaded from: classes10.dex */
public final class C51991PRg extends JsonReader {
    public int A00;
    public int[] A01;
    public Object[] A02;
    public String[] A03;
    public static final Reader A05 = new PdM();
    public static final Object A04 = AnonymousClass001.A0S();

    public C51991PRg(JsonElement jsonElement) {
        super(A05);
        this.A02 = new Object[32];
        this.A00 = 0;
        this.A03 = new String[32];
        this.A01 = new int[32];
        A03(this, jsonElement);
    }

    public static Object A00(C51991PRg c51991PRg) {
        Object[] objArr = c51991PRg.A02;
        int i = c51991PRg.A00 - 1;
        c51991PRg.A00 = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public static String A01(C51991PRg c51991PRg, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('$');
        int i = 0;
        while (true) {
            int i2 = c51991PRg.A00;
            if (i >= i2) {
                return sbA0k.toString();
            }
            Object[] objArr = c51991PRg.A02;
            Object obj = objArr[i];
            if (obj instanceof JsonArray) {
                i++;
                if (i < i2 && (objArr[i] instanceof Iterator)) {
                    int i3 = c51991PRg.A01[i];
                    if (z && i3 > 0 && (i == i2 - 1 || i == i2 - 2)) {
                        i3--;
                    }
                    sbA0k.append('[');
                    sbA0k.append(i3);
                    sbA0k.append(']');
                }
            } else if ((obj instanceof JsonObject) && (i = i + 1) < i2 && (objArr[i] instanceof Iterator)) {
                sbA0k.append('.');
                String str = c51991PRg.A03[i];
                if (str != null) {
                    sbA0k.append(str);
                }
            }
            i++;
        }
    }

    public static void A02(C51991PRg c51991PRg, Integer num) {
        if (c51991PRg.A0K() == num) {
            return;
        }
        throw AbstractC53806Qbd.A00(c51991PRg, c51991PRg.A0K(), AbstractC53806Qbd.A02(num));
    }

    public static void A03(C51991PRg c51991PRg, Object obj) {
        int i = c51991PRg.A00;
        Object[] objArr = c51991PRg.A02;
        if (i == objArr.length) {
            int i2 = i * 2;
            c51991PRg.A02 = Arrays.copyOf(objArr, i2);
            c51991PRg.A01 = Arrays.copyOf(c51991PRg.A01, i2);
            c51991PRg.A03 = (String[]) Arrays.copyOf(c51991PRg.A03, i2);
        }
        Object[] objArr2 = c51991PRg.A02;
        int i3 = c51991PRg.A00;
        c51991PRg.A00 = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // com.google.gson.stream.JsonReader
    public String toString() {
        return AbstractC10760Rg.A0Z(AnonymousClass001.A0X(this), AbstractC10760Rg.A0Z(" at path ", A01(this, false)));
    }
}
