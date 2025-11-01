package com.facebook.messaging.avatar.coinflip.repository;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22613AoX;
import p000X.C22645Ap7;
import p000X.C23952BSp;
import p000X.C24750yX;
import p000X.C26759Cj6;
import p000X.C273418w;
import p000X.C28563Dcr;
import p000X.C29046Dm8;
import p000X.C40691qE;
import p000X.COy;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class AvatarCoinFlipAssetsDownloader {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C0K4 A03;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object A00(C22645Ap7 c22645Ap7, InterfaceC09350Kg interfaceC09350Kg) throws COy {
        boolean z;
        C26759Cj6 c26759Cj6 = (C26759Cj6) this.A03.getValue();
        String strA01 = A01(c22645Ap7);
        C24750yX.A0G(strA01, 0);
        File file = new File((File) c26759Cj6.A00.getValue(), strA01);
        if (!file.exists()) {
            file = null;
        }
        if (file != null && file.length() > 1) {
            file.getAbsolutePath();
            return Uri.fromFile(file);
        }
        C26759Cj6 c26759Cj62 = (C26759Cj6) this.A03.getValue();
        String strA0P = AbstractC10760Rg.A0P(c22645Ap7.A0I, '_', C18O.A0j(", ", c22645Ap7.A0K, null).hashCode());
        C24750yX.A0G(strA0P, 0);
        File[] fileArrListFiles = ((File) c26759Cj62.A00.getValue()).listFiles(new C28563Dcr(strA0P, 1));
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            try {
                file2.delete();
            } catch (SecurityException unused) {
            }
        }
        AbstractC272018e.A05(68671);
        if (C18N.A1X(C1CO.A0B(this.A00, 0), 36324471157904995L)) {
            z = ((C40691qE) C273418w.A0D(this.A01)).A05(C18M.A00(92));
        }
        if (!z) {
            return AbstractC42681u7.A00(interfaceC09350Kg, AbstractC22353AkE.A14(), new C29046Dm8(c22645Ap7, this, null, 15));
        }
        A01(c22645Ap7);
        throw new COy();
    }

    public static final String A01(C22645Ap7 c22645Ap7) {
        return AbstractC12100Xa.A0b("_", "", "", AbstractC165617oR.A0y(AbstractC10760Rg.A0P(c22645Ap7.A0I, '_', AbstractC12100Xa.A0b(", ", "", "", c22645Ap7.A0K, null, -1).hashCode()), c22645Ap7.A0F), null, -1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r6 == r5) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(C23952BSp c23952BSp, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        AvatarCoinFlipAssetsDownloader avatarCoinFlipAssetsDownloader;
        Uri uri;
        if (C22613AoX.A03(41, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 41);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C22645Ap7 c22645Ap7 = (C22645Ap7) c23952BSp.A03;
            C22613AoX.A01(this, c23952BSp, c22613AoXA00, 1);
            objA00 = A00(c22645Ap7, c22613AoXA00);
            if (objA00 != c0ay) {
                avatarCoinFlipAssetsDownloader = this;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            uri = (Uri) c22613AoXA00.A02;
            c23952BSp = (C23952BSp) c22613AoXA00.A01;
            C0AX.A01(objA00);
            C22645Ap7 c22645Ap72 = (C22645Ap7) c23952BSp.A03;
            C22645Ap7 c22645Ap73 = (C22645Ap7) c23952BSp.A01;
            AbstractC93754aD.A1N(c22645Ap72, c22645Ap73, 1);
            return new C23952BSp(uri, (Uri) objA00, c22645Ap72, c22645Ap73);
        }
        c23952BSp = (C23952BSp) c22613AoXA00.A02;
        avatarCoinFlipAssetsDownloader = (AvatarCoinFlipAssetsDownloader) c22613AoXA00.A01;
        C0AX.A01(objA00);
        uri = (Uri) objA00;
        C22645Ap7 c22645Ap74 = (C22645Ap7) c23952BSp.A01;
        C22613AoX.A01(c23952BSp, uri, c22613AoXA00, 2);
        objA00 = avatarCoinFlipAssetsDownloader.A00(c22645Ap74, c22613AoXA00);
    }
}
