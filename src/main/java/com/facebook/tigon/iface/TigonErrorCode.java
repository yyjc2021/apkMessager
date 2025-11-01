package com.facebook.tigon.iface;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import p000X.AbstractC269016z;
import p000X.C03S;
import p000X.C18N;
import p000X.C61112pr;

/* loaded from: classes2.dex */
public final class TigonErrorCode extends Enum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TigonErrorCode[] $VALUES;
    public static final TigonErrorCode CANCEL;
    public static final C61112pr Companion;
    public static final TigonErrorCode FATAL_ERROR;
    public static final TigonErrorCode INVALID_REQUEST;
    public static final TigonErrorCode NONE;
    public static final Map NUMERIC_TO_ERROR_CODE;
    public static final TigonErrorCode REQUEST_NOT_SUPPORTED;
    public static final TigonErrorCode TRANSIENT_ERROR;
    public final int value;

    static {
        TigonErrorCode tigonErrorCode = new TigonErrorCode("NONE", 0, 0);
        NONE = tigonErrorCode;
        TigonErrorCode tigonErrorCode2 = new TigonErrorCode("CANCEL", 1, 1);
        CANCEL = tigonErrorCode2;
        TigonErrorCode tigonErrorCode3 = new TigonErrorCode("TRANSIENT_ERROR", 2, 2);
        TRANSIENT_ERROR = tigonErrorCode3;
        TigonErrorCode tigonErrorCode4 = new TigonErrorCode("FATAL_ERROR", 3, 3);
        FATAL_ERROR = tigonErrorCode4;
        TigonErrorCode tigonErrorCode5 = new TigonErrorCode("INVALID_REQUEST", 4, 4);
        INVALID_REQUEST = tigonErrorCode5;
        TigonErrorCode tigonErrorCode6 = new TigonErrorCode("REQUEST_NOT_SUPPORTED", 5, 5);
        REQUEST_NOT_SUPPORTED = tigonErrorCode6;
        TigonErrorCode[] tigonErrorCodeArr = {tigonErrorCode, tigonErrorCode2, tigonErrorCode3, tigonErrorCode4, tigonErrorCode5, tigonErrorCode6};
        $VALUES = tigonErrorCodeArr;
        $ENTRIES = AbstractC269016z.A00(tigonErrorCodeArr);
        Companion = new C61112pr();
        TigonErrorCode[] tigonErrorCodeArrValues = values();
        int iA00 = C03S.A00(tigonErrorCodeArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (TigonErrorCode tigonErrorCode7 : tigonErrorCodeArrValues) {
            linkedHashMap.put(Integer.valueOf(tigonErrorCode7.value), tigonErrorCode7);
        }
        NUMERIC_TO_ERROR_CODE = linkedHashMap;
    }

    public TigonErrorCode(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public static final TigonErrorCode fromValue(int i) {
        return Companion.fromValue(i);
    }

    public static TigonErrorCode valueOf(String str) {
        return (TigonErrorCode) Enum.valueOf(TigonErrorCode.class, str);
    }

    public static TigonErrorCode[] values() {
        return (TigonErrorCode[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        switch (ordinal()) {
            case 0:
                return "None";
            case 1:
                return "Cancel";
            case 2:
                return "TransientError";
            case 3:
                return "FatalError";
            case 4:
                return "InvalidRequest";
            case 5:
                return "RequestNotSupported";
            default:
                throw C18N.A16();
        }
    }
}
