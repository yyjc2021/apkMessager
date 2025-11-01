package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.Qis, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53919Qis {
    public final int A00;
    public final Integer A01;
    public final List A02;
    public static final C53919Qis A09 = A00(C0RG.A00);
    public static final C53919Qis A0E = A00(C0RG.A01);
    public static final C53919Qis A0D = A00(C0RG.A0C);
    public static final C53919Qis A0B = A00(C0RG.A0N);
    public static final C53919Qis A08 = A00(C0RG.A0Y);
    public static final C53919Qis A05 = A00(C0RG.A0u);
    public static final C53919Qis A0G = A00(C0RG.A1G);
    public static final C53919Qis A06 = A00(C0RG.A1O);
    public static final C53919Qis A0C = A00(C0RG.A02);
    public static final C53919Qis A04 = A00(C0RG.A03);
    public static final C53919Qis A03 = A00(C0RG.A04);
    public static final C53919Qis A07 = A00(C0RG.A06);
    public static final C53919Qis A0F = A00(C0RG.A15);
    public static final C53919Qis A0A = new C53919Qis(61440);

    public C53919Qis(int i) {
        Integer num;
        this.A00 = i;
        Integer[] numArrA00 = C0RG.A00(17);
        int length = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                num = C0RG.A08;
                break;
            }
            num = numArrA00[i2];
            if (this.A00 == AbstractC40465JFk.A00(num)) {
                break;
            } else {
                i2++;
            }
        }
        this.A01 = num;
        this.A02 = AbstractC16250gj.A1H(A0E, A0D, A0B);
        int i3 = this.A00;
        if (i3 < 0 || i3 > 65535) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0D(i3, " must be unsigned 16bit"));
        }
    }

    public static C53919Qis A00(Integer num) {
        return new C53919Qis(AbstractC40465JFk.A00(num));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.wearable.datax.Error");
                if (this.A00 != ((C53919Qis) obj).A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00 + 7;
    }

    public String toString() {
        String strA00;
        String strA0v = AbstractC93744aC.A0v("%04x", Arrays.copyOf(AnonymousClass001.A1Z(this.A00), 1));
        int iIntValue = this.A01.intValue();
        if (iIntValue == 16) {
            strA00 = "This code doesn't match to a known error type, please reach out to the connectivityteam or the owners of the service you are trying to communicate with on the deviceteam to figure out what this code means.";
        } else if (iIntValue != 5) {
            switch (iIntValue) {
                case 1:
                    strA00 = "SERVICE_NOT_FOUND";
                    break;
                case 2:
                    strA00 = "SERVICE_LOST";
                    break;
                case 3:
                    strA00 = "OUT_OF_CHANNELS";
                    break;
                case 4:
                    strA00 = "INTERNAL_ERROR";
                    break;
                case 5:
                default:
                    strA00 = "OK";
                    break;
                case 6:
                    strA00 = C18M.A00(275);
                    break;
                case 7:
                    strA00 = "SERVICE_RESTORED";
                    break;
                case 8:
                    strA00 = "UNKNOWN_TYPE";
                    break;
                case 9:
                    strA00 = "DEPRECATED_TYPE";
                    break;
                case 10:
                    strA00 = "REMOVED_TYPE";
                    break;
                case 11:
                    strA00 = "BAD_TYPE";
                    break;
                case 12:
                    strA00 = "BAD_REQUEST";
                    break;
                case 13:
                    strA00 = "SERIALIZE_FAILED";
                    break;
                case 14:
                    strA00 = "DESERIALIZE_FAILED";
                    break;
                case 15:
                    strA00 = "WRITE_WOULD_BLOCK";
                    break;
            }
        } else {
            strA00 = "Message is too long. DataX cannot send messages longer than 16383 bytes. Try fragmenting your data into more messages, for example if you're sending a list of contacts then send each contact in a separate message instead of all in one big list.";
        }
        return AbstractC10760Rg.A0y("Error(0x", strA0v, ": ", strA00, ')');
    }
}
