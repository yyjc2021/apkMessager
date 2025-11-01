package p000X;

import android.util.JsonReader;
import android.util.JsonToken;

/* renamed from: X.HXb */
/* loaded from: classes8.dex */
public final class C36524HXb implements InterfaceC44583Kz3 {
    public S1C A00;
    public Integer A01;
    public String A02;
    public final JsonReader A03;

    public C36524HXb(JsonReader jsonReader) {
        this.A03 = jsonReader;
    }

    @Override // p000X.InterfaceC44583Kz3
    public Integer BlV() {
        Integer num;
        this.A02 = null;
        this.A00 = null;
        JsonReader jsonReader = this.A03;
        JsonToken jsonTokenPeek = jsonReader.peek();
        int[] iArr = S1E.A00;
        switch (iArr[jsonTokenPeek.ordinal()]) {
            case 1:
                num = C0RG.A0Y;
                break;
            case 2:
                num = C0RG.A15;
                break;
            case 3:
                num = C0RG.A1O;
                break;
            case 4:
                num = C0RG.A00;
                break;
            case 5:
                num = C0RG.A01;
                break;
            case 6:
                num = C0RG.A0C;
                break;
            case 7:
                num = C0RG.A0N;
                break;
            case 8:
                num = C0RG.A02;
                break;
            case 9:
                num = C0RG.A1G;
                break;
            case 10:
                num = C0RG.A0j;
                break;
            default:
                throw C18P.A0d(jsonTokenPeek, "unknown JsonToken ", AnonymousClass001.A0k());
        }
        this.A01 = num;
        switch (iArr[jsonReader.peek().ordinal()]) {
            case 1:
                this.A02 = jsonReader.nextName();
                break;
            case 2:
            case 3:
            case 9:
            case 10:
                this.A00 = new S1C(jsonReader);
                break;
            case 4:
                jsonReader.beginArray();
                break;
            case 5:
                jsonReader.endArray();
                break;
            case 6:
                jsonReader.beginObject();
                break;
            case 7:
                jsonReader.endObject();
                break;
            case 8:
                break;
            default:
                throw AnonymousClass001.A0P("unknown JsonToken ");
        }
        return this.A01;
    }

    @Override // p000X.InterfaceC44583Kz3
    public String Cgs() {
        return this.A02;
    }

    @Override // p000X.InterfaceC44583Kz3
    public Integer Cgt() {
        return this.A01;
    }

    @Override // p000X.InterfaceC44583Kz3
    public InterfaceC44636Kzv Cgu() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x000b A[SYNTHETIC] */
    @Override // p000X.InterfaceC44583Kz3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DB9() {
        Integer num = this.A01;
        Integer num2 = C0RG.A00;
        if (num != num2 && num != C0RG.A0C) {
            return;
        }
        int i = 1;
        while (true) {
            Integer numBlV = BlV();
            if (numBlV == num2 || numBlV == C0RG.A0C) {
                i++;
                if (i != 0) {
                    return;
                }
            } else if (numBlV == C0RG.A01 || numBlV == C0RG.A0N) {
                i--;
                if (i != 0) {
                }
            }
        }
    }
}
