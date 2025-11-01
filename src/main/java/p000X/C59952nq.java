package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.2nq */
/* loaded from: classes2.dex */
public final class C59952nq {
    public final Context A00;
    public final C056302e A01;
    public final C273418w A02;
    public final InterfaceC76383fE A03;

    public C59952nq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        C056302e c056302e = (C056302e) C272118f.A01(66309);
        this.A00 = contextA00;
        this.A01 = c056302e;
        this.A02 = C273518x.A00(66220);
        this.A03 = (InterfaceC76383fE) C272118f.A01(16886);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A00(String str) {
        String str2;
        String strA00;
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -1833928446:
                str2 = "effects";
                if (str.equals(str2)) {
                    return C0RG.A01;
                }
                return C0RG.A0C;
            case -1493111181:
                strA00 = "slamlite";
                if (str.equals(strA00)) {
                    return C0RG.A00;
                }
                return C0RG.A0C;
            case -1367959925:
                strA00 = "caffe2";
                if (str.equals(strA00)) {
                }
                return C0RG.A0C;
            case -1317439696:
                strA00 = AnonymousClass000.A00(72);
                if (str.equals(strA00)) {
                }
                return C0RG.A0C;
            case -504104366:
                str2 = "openh264";
                if (str.equals(str2)) {
                }
                return C0RG.A0C;
            case -346198445:
                strA00 = AnonymousClass000.A00(115);
                if (str.equals(strA00)) {
                }
                return C0RG.A0C;
            case 3532869:
                strA00 = "slam";
                if (str.equals(strA00)) {
                }
                return C0RG.A0C;
            case 263246876:
                strA00 = "cgnativeplayer";
                if (str.equals(strA00)) {
                }
                return C0RG.A0C;
            case 1166307313:
                strA00 = "cgwebrtc";
                if (str.equals(strA00)) {
                }
                return C0RG.A0C;
            default:
                return C0RG.A0C;
        }
    }
}
