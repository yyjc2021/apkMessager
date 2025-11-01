package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;

/* renamed from: X.1nP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public enum EnumC39391nP {
    A04(MessageAvailabilityResponseId$Companion.NOT_AVAILABLE, null),
    A06("START_OBJECT", "{"),
    A02("END_OBJECT", "}"),
    A05("START_ARRAY", "["),
    A01("END_ARRAY", "]"),
    A03("FIELD_NAME", null),
    A07("VALUE_EMBEDDED_OBJECT", null),
    A0C("VALUE_STRING", null),
    A0B("VALUE_NUMBER_INT", null),
    A0A("VALUE_NUMBER_FLOAT", null),
    A0D("VALUE_TRUE", "true"),
    A08("VALUE_FALSE", "false"),
    A09("VALUE_NULL", StrictModeDI.empty);

    public final int _id;
    public final boolean _isBoolean;
    public final boolean _isNumber;
    public final boolean _isScalar;
    public final boolean _isStructEnd;
    public final boolean _isStructStart;
    public final String _serialized;
    public final byte[] _serializedBytes;
    public final char[] _serializedChars;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    EnumC39391nP(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (str2 == null) {
            this._serialized = null;
            this._serializedChars = null;
            this._serializedBytes = null;
        } else {
            this._serialized = str2;
            char[] charArray = str2.toCharArray();
            this._serializedChars = charArray;
            int length = charArray.length;
            byte[] bArr = new byte[length];
            this._serializedBytes = bArr;
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) charArray[i];
            }
        }
        this._id = i;
        if (i != 10) {
            z = i == 9;
        }
        this._isBoolean = z;
        if (i != 7) {
            z2 = i == 8;
        }
        this._isNumber = z2;
        if (i != 1) {
            z3 = i == 3;
        }
        this._isStructStart = z3;
        if (i != 2) {
            z4 = i == 4;
        }
        this._isStructEnd = z4;
        if (!z3 && !z4 && i != 5 && i != -1) {
            z5 = true;
        }
        this._isScalar = z5;
    }

    public static String A00(EnumC39391nP enumC39391nP) {
        if (enumC39391nP == null) {
            return "<end of input>";
        }
        switch (enumC39391nP.ordinal()) {
            case 1:
            case 2:
            case 5:
                return "Object value";
            case 3:
            case 4:
                return "Array value";
            case 6:
                return "Embedded Object value";
            case 7:
                return "String value";
            case 8:
                return "Integer value";
            case 9:
                return "Floating-point value";
            case 10:
            case 11:
                return "Boolean value";
            case 12:
                return "Null value";
            default:
                return "[Unavailable value]";
        }
    }
}
