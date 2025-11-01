package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class SYV implements InterfaceC60117U8u {
    public static final /* synthetic */ SYV[] A00;
    public static final SYV A01;
    public static final SYV A02;
    public static final SYV A03;
    public final int zzX;

    static {
        SYV syv = new SYV("NO_ERROR", 0, 0);
        A02 = syv;
        SYV syv2 = new SYV("INCOMPATIBLE_INPUT", 1, 1);
        SYV syv3 = new SYV("INCOMPATIBLE_OUTPUT", 2, 2);
        SYV syv4 = new SYV("INCOMPATIBLE_TFLITE_VERSION", 3, 3);
        SYV syv5 = new SYV("MISSING_OP", 4, 4);
        SYV syvA00 = A00("DATA_TYPE_ERROR", 5, 6);
        SYV syvA002 = A00("TFLITE_INTERNAL_ERROR", 6, 7);
        SYV syvA003 = A00("TFLITE_UNKNOWN_ERROR", 7, 8);
        SYV syvA004 = A00("MEDIAPIPE_ERROR", 8, 9);
        SYV syvA005 = A00("TIME_OUT_FETCHING_MODEL_METADATA", 9, 5);
        SYV syvA006 = A00("MODEL_NOT_DOWNLOADED", 10, 100);
        A03 = syvA006;
        SYV syvA007 = A00("URI_EXPIRED", 11, 101);
        SYV syvA008 = A00("NO_NETWORK_CONNECTION", 12, 102);
        SYV syvA009 = A00("METERED_NETWORK", 13, 103);
        SYV syvA0010 = A00("DOWNLOAD_FAILED", 14, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
        SYV syvA0011 = A00("MODEL_INFO_DOWNLOAD_UNSUCCESSFUL_HTTP_STATUS", 15, 105);
        SYV syvA0012 = A00("MODEL_INFO_DOWNLOAD_NO_HASH", 16, 106);
        SYV syvA0013 = A00("MODEL_INFO_DOWNLOAD_CONNECTION_FAILED", 17, 107);
        SYV syvA0014 = A00("NO_VALID_MODEL", 18, MinidumpReader.MODULE_FULL_SIZE);
        SYV syvA0015 = A00("LOCAL_MODEL_INVALID", 19, 109);
        SYV syvA0016 = A00("REMOTE_MODEL_INVALID", 20, 110);
        SYV syvA0017 = A00("REMOTE_MODEL_LOADER_ERROR", 21, 111);
        SYV syvA0018 = A00("REMOTE_MODEL_LOADER_LOADS_NO_MODEL", 22, 112);
        SYV syvA0019 = A00("SMART_REPLY_LANG_ID_DETECTAION_FAILURE", 23, 113);
        SYV syvA0020 = A00("MODEL_NOT_REGISTERED", 24, 114);
        SYV syvA0021 = A00("MODEL_TYPE_MISUSE", 25, 115);
        SYV syvA0022 = A00("MODEL_HASH_MISMATCH", 26, 116);
        SYV syvA0023 = A00("OPTIONAL_MODULE_NOT_AVAILABLE", 27, 201);
        SYV syvA0024 = A00("OPTIONAL_MODULE_INIT_ERROR", 28, 202);
        SYV syvA0025 = A00("OPTIONAL_MODULE_INFERENCE_ERROR", 29, 203);
        SYV syvA0026 = A00("OPTIONAL_MODULE_RELEASE_ERROR", 30, 204);
        SYV syvA0027 = A00("OPTIONAL_TFLITE_MODULE_INIT_ERROR", 31, 205);
        SYV syvA0028 = A00("NATIVE_LIBRARY_LOAD_ERROR", 32, 206);
        SYV syvA0029 = A00("OPTIONAL_MODULE_CREATE_ERROR", 33, 207);
        SYV syvA0030 = A00("CAMERAX_SOURCE_ERROR", 34, 301);
        SYV syvA0031 = A00("CAMERA1_SOURCE_CANT_START_ERROR", 35, 302);
        SYV syvA0032 = A00("CAMERA1_SOURCE_NO_SUITABLE_SIZE_ERROR", 36, 303);
        SYV syvA0033 = A00("CAMERA1_SOURCE_NO_SUITABLE_FPS_ERROR", 37, 304);
        SYV syvA0034 = A00("CAMERA1_SOURCE_NO_BYTE_SOURCE_FOUND_ERROR", 38, 305);
        SYV syvA0035 = A00("CODE_SCANNER_UNAVAILABLE", 39, 400);
        SYV syvA0036 = A00("CODE_SCANNER_CANCELLED", 40, 401);
        SYV syvA0037 = A00("CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED", 41, 402);
        SYV syvA0038 = A00("CODE_SCANNER_APP_NAME_UNAVAILABLE", 42, 403);
        SYV syvA0039 = A00("CODE_SCANNER_TASK_IN_PROGRESS", 43, 404);
        SYV syvA0040 = A00("CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR", 44, 405);
        SYV syvA0041 = A00("CODE_SCANNER_PIPELINE_INFERENCE_ERROR", 45, 406);
        SYV syvA0042 = A00("CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD", 46, 407);
        SYV syvA0043 = A00("UNKNOWN_ERROR", 47, 9999);
        A01 = syvA0043;
        SYV[] syvArr = new SYV[48];
        System.arraycopy(new SYV[]{syvA0023, syvA0024, syvA0025, syvA0026, syvA0027, syvA0028, syvA0029, syvA0030, syvA0031, syvA0032, syvA0033, syvA0034, syvA0035, syvA0036, syvA0037, syvA0038, syvA0039, syvA0040, syvA0041, syvA0042, syvA0043}, C18O.A1X(new SYV[]{syv, syv2, syv3, syv4, syv5, syvA00, syvA002, syvA003, syvA004, syvA005, syvA006, syvA007, syvA008, syvA009, syvA0010, syvA0011, syvA0012, syvA0013, syvA0014, syvA0015, syvA0016, syvA0017, syvA0018, syvA0019, syvA0020, syvA0021, syvA0022}, syvArr) ? 1 : 0, syvArr, 27, 21);
        A00 = syvArr;
    }

    public SYV(String str, int i, int i2) {
        this.zzX = i2;
    }

    public static SYV A00(String str, int i, int i2) {
        return new SYV(str, i, i2);
    }

    public static SYV[] values() {
        return (SYV[]) A00.clone();
    }

    @Override // p000X.InterfaceC60117U8u
    public final int DNR() {
        return this.zzX;
    }
}
