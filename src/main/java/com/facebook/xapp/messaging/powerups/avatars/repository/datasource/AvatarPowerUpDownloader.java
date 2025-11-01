package com.facebook.xapp.messaging.powerups.avatars.repository.datasource;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0C9;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18O;
import p000X.C22462Am2;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28563Dcr;
import p000X.C36497HVq;
import p000X.C39274Il3;
import p000X.C40697JOp;
import p000X.EnumC113145Sj;
import p000X.EnumC118355hZ;
import p000X.InterfaceC09350Kg;
import p000X.JSD;

/* loaded from: classes8.dex */
public final class AvatarPowerUpDownloader {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C0K4 A03;

    public AvatarPowerUpDownloader(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273318u.A00(101085);
        this.A03 = AnonymousClass016.A01(new C22462Am2(this, 18));
        this.A01 = C273518x.A00(284);
    }

    private final Object A00(JSD jsd, InterfaceC09350Kg interfaceC09350Kg) {
        C0K4 c0k4 = this.A03;
        C40697JOp c40697JOp = (C40697JOp) c0k4.getValue();
        String str = jsd.A01;
        C24750yX.A0G(str, 0);
        File file = new File((File) c40697JOp.A00.getValue(), str);
        if (!file.exists()) {
            file = null;
        }
        if (file != null && file.length() > 1) {
            return Uri.fromFile(file);
        }
        C40697JOp c40697JOp2 = (C40697JOp) c0k4.getValue();
        String str2 = jsd.A02;
        C24750yX.A0G(str2, 0);
        File[] fileArrListFiles = ((File) c40697JOp2.A00.getValue()).listFiles(new C28563Dcr(str2, 3));
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        for (File file2 : fileArrListFiles) {
            try {
                file2.delete();
            } catch (SecurityException unused) {
            }
        }
        return AbstractC42681u7.A00(interfaceC09350Kg, AbstractC43031uk.A02(C0RG.A00), new C36497HVq(jsd, this, (InterfaceC09350Kg) null, 4));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(C39274Il3 c39274Il3, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        JSD jsd;
        AvatarPowerUpDownloader avatarPowerUpDownloader;
        Uri uri;
        C39274Il3 c39274Il32 = c39274Il3;
        if (C22712AqD.A02(31, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 31);
            }
        }
        Object objA00 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Integer num = C0RG.A00;
            C0M4 c0m4 = this.A01.A00;
            JSD jsd2 = new JSD((C0C9) c0m4.get(), c39274Il32, num);
            jsd = new JSD((C0C9) c0m4.get(), c39274Il32, C0RG.A01);
            C22712AqD.A00(this, c39274Il32, jsd, c22712AqD, 1);
            objA00 = A00(jsd2, c22712AqD);
            if (objA00 == c0ay) {
                return c0ay;
            }
            avatarPowerUpDownloader = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                uri = (Uri) c22712AqD.A02;
                c39274Il32 = (C39274Il3) c22712AqD.A01;
                C0AX.A01(objA00);
                Uri uri2 = (Uri) objA00;
                if (uri != null || uri2 == null) {
                    return null;
                }
                int i3 = c39274Il32.A01;
                EnumC113145Sj enumC113145Sj = c39274Il32.A08;
                Uri uri3 = c39274Il32.A02;
                EnumC118355hZ enumC118355hZ = c39274Il32.A06;
                Long l = c39274Il32.A09;
                Uri uri4 = c39274Il32.A04;
                EnumC118355hZ enumC118355hZ2 = c39274Il32.A07;
                Long l2 = c39274Il32.A0A;
                String str = c39274Il32.A0B;
                String str2 = c39274Il32.A0C;
                int i4 = c39274Il32.A00;
                C18O.A1M(enumC113145Sj, 1, enumC118355hZ);
                AbstractC93744aC.A1L(enumC118355hZ2, 8, str);
                C24750yX.A0G(str2, 11);
                return new C39274Il3(uri, uri3, uri2, uri4, enumC118355hZ, enumC118355hZ2, enumC113145Sj, l, l2, str, str2, i3, i4);
            }
            jsd = (JSD) c22712AqD.A03;
            c39274Il32 = (C39274Il3) c22712AqD.A02;
            avatarPowerUpDownloader = (AvatarPowerUpDownloader) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        uri = (Uri) objA00;
        C22712AqD.A00(c39274Il32, uri, null, c22712AqD, 2);
        objA00 = avatarPowerUpDownloader.A00(jsd, c22712AqD);
        if (objA00 == c0ay) {
            return c0ay;
        }
        Uri uri22 = (Uri) objA00;
        if (uri != null) {
        }
        return null;
    }
}
