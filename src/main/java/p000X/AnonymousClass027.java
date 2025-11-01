package p000X;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.File;
import java.io.IOException;

/* renamed from: X.027 */
/* loaded from: classes.dex */
public final class AnonymousClass027 {
    public static final AnonymousClass028 A02 = new AnonymousClass028();
    public final AnonymousClass029 A00;
    public final File A01;

    /* JADX WARN: Removed duplicated region for block: B:67:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C19110nW A03(Context context, String str) {
        boolean z;
        File fileA00;
        File fileA002;
        C24750yX.A0G(str, 1);
        C02A c02aA00 = C02A.A03.A00();
        c02aA00.A04(context);
        C02G c02g = c02aA00.A00;
        synchronized (c02g) {
            int iA00 = AbstractC066707j.A00(str);
            int i = iA00;
            if (iA00 < 0) {
                iA00 = -3;
            }
            if (AbstractC08190Eb.A00(iA00)) {
                String str2 = c02g.A04[iA00];
                z = true;
                if (str2 == null) {
                }
                C0DW c0dwA00 = C0DU.A00(context, str);
                fileA00 = c0dwA00.A01;
                fileA002 = c0dwA00.A00;
                if (fileA00 == null) {
                    fileA00 = A00(this, str);
                }
                if (fileA002 == null && z) {
                    synchronized (c02g) {
                        if (i < 0) {
                            i = -3;
                        }
                        if (AbstractC08190Eb.A00(i)) {
                            String str3 = c02g.A04[i];
                            if (str3 != null) {
                                fileA002 = A00(this, str3);
                            }
                        }
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                if (fileA00 == null) {
                    return new C19110nW(fileA00, fileA002);
                }
                throw new IllegalStateException("Required value was null.");
            }
        }
        z = false;
        C0DW c0dwA002 = C0DU.A00(context, str);
        fileA00 = c0dwA002.A01;
        fileA002 = c0dwA002.A00;
        if (fileA00 == null) {
        }
        if (fileA002 == null) {
            synchronized (c02g) {
            }
        }
        if (fileA00 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(C19110nW c19110nW) {
        boolean z;
        File file = c19110nW.A00;
        if (file != null) {
            z = file.exists();
        }
        return c19110nW.A01.exists() && z;
    }

    public AnonymousClass027(Context context) {
        File fileA01 = AbstractC14970eT.A01(context, 211429074);
        this.A01 = fileA01;
        try {
            this.A00 = new AnonymousClass029(fileA01.getCanonicalPath());
        } catch (IOException unused) {
            throw AnonymousClass001.A0V("Cannot resolve the canonical path of the module's root dir.");
        }
    }

    public static final C08220Ee A00(AnonymousClass027 anonymousClass027, String str) {
        return new C08220Ee(anonymousClass027.A00, new File(A01(anonymousClass027, str), "download.zip"), false);
    }

    public static final C08220Ee A01(AnonymousClass027 anonymousClass027, String str) {
        String strA00 = AbstractC08200Ec.A00(str);
        File file = anonymousClass027.A01;
        if (strA00 == null) {
            strA00 = ConstantsKt.CAMERA_ID_FRONT;
        }
        return new C08220Ee(anonymousClass027.A00, new File(file, AbstractC10760Rg.A0b(str, strA00, '_')), false);
    }
}
