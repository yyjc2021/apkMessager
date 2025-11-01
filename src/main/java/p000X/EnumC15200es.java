package p000X;

import com.mapbox.mapboxsdk.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC15200es {
    SUPERPACK_XZ("assets/lib/libs.spk.xz", ".spk.xz"),
    SUPERPACK_ZSTD("assets/lib/libs.spk.zst", ".spk.zst"),
    SUPERPACK_BR("assets/lib/libs.spk.br", ".spk.br"),
    SUPERPACK_OB("assets/lib/libs.spo", BuildConfig.NATIVE_LIB_COMPRESSION_TYPE);

    public static Map A00;
    public final String mAssetPath;
    public final String mExtension;

    static {
        EnumC15200es enumC15200es = SUPERPACK_XZ;
        EnumC15200es enumC15200es2 = SUPERPACK_ZSTD;
        EnumC15200es enumC15200es3 = SUPERPACK_BR;
        EnumC15200es enumC15200es4 = SUPERPACK_OB;
        HashMap mapA0w = AnonymousClass001.A0w();
        A00 = mapA0w;
        mapA0w.put(".spk.xz", enumC15200es);
        A00.put(".spk.zst", enumC15200es2);
        A00.put(".spk.br", enumC15200es3);
        A00.put(BuildConfig.NATIVE_LIB_COMPRESSION_TYPE, enumC15200es4);
    }

    EnumC15200es(String str, String str2) {
        this.mAssetPath = str;
        this.mExtension = str2;
    }
}
