package p000X;

import com.facebook.common.dextricks.DexManifest;
import com.facebook.common.dextricks.DexStoreUtils;
import com.facebook.mobileboost.framework.p075os.jni.lite.MobileBoostNativeLite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.0ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16700ir extends AbstractC16590ig {
    public static final Map A02;
    public C24460xo A00;
    public String A01;

    @Override // p000X.AbstractC16590ig
    public AbstractC16610ii A00(C0HN c0hn) {
        String str = this.A01;
        C24460xo c24460xo = this.A00;
        int i = c24460xo.A00;
        MobileBoostNativeLite.mlockPages(str, i & 255, (i >> 14) & 65535, (i >> 30) & 3, true);
        C16710is c16710is = new C16710is();
        ((AbstractC16610ii) c16710is).A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c16710is.A01 = str;
        c16710is.A00 = c24460xo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c16710is;
    }

    @Override // p000X.AbstractC16590ig
    public AbstractC16610ii A01(List list, int i) {
        throw AnonymousClass001.A0q("MobileBoostOptimization overrides run() directly");
    }

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A02 = mapA0w;
        C0HH c0hh = C0HH.VDEX;
        mapA0w.put("vdex", c0hh);
        C0HH c0hh2 = C0HH.ODEX;
        mapA0w.put("odex", c0hh2);
        C0HH c0hh3 = C0HH.APK_BASE;
        mapA0w.put("apk", c0hh3);
        C0HH c0hh4 = C0HH.DEX;
        mapA0w.put(DexStoreUtils.MAIN_DEX_STORE_ID, c0hh4);
        C0HH c0hh5 = C0HH.SO;
        mapA0w.put("so", c0hh5);
        mapA0w.put(".vdex", c0hh);
        mapA0w.put(DexManifest.ODEX_EXT, c0hh2);
        mapA0w.put(".apk", c0hh3);
        mapA0w.put(DexManifest.DEX_EXT, c0hh4);
        mapA0w.put(".so", c0hh5);
    }

    @Override // p000X.AbstractC16590ig
    public C16790j0 A02(C0HO c0ho, int i, long j) {
        return null;
    }
}
