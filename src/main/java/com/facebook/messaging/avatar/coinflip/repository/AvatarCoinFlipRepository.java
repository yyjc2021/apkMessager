package com.facebook.messaging.avatar.coinflip.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165617oR;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C22610AoU;
import p000X.C22645Ap7;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27655CzQ;
import p000X.C28989Dkf;
import p000X.CJJ;
import p000X.DIK;
import p000X.DIN;
import p000X.DIO;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

/* loaded from: classes6.dex */
public final class AvatarCoinFlipRepository {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C0K4 A05;
    public C0K4 A06;

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1 A[EDGE_INSN: B:62:0x00f1->B:40:0x00f1 BREAK  A[LOOP:1: B:36:0x00dd->B:63:?]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0115 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(CJJ cjj, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28989Dkf c28989Dkf;
        Object objA02;
        Object obj = cjj;
        String str2 = str;
        boolean z2 = z;
        AvatarCoinFlipRepository avatarCoinFlipRepository = this;
        if (interfaceC09350Kg instanceof C28989Dkf) {
            c28989Dkf = (C28989Dkf) interfaceC09350Kg;
            if (c28989Dkf.f1413$t == 0) {
                int i = c28989Dkf.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c28989Dkf.A00 = i - Integer.MIN_VALUE;
                } else {
                    c28989Dkf = new C28989Dkf(avatarCoinFlipRepository, interfaceC09350Kg, 0);
                }
            }
        }
        Object objA022 = c28989Dkf.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c28989Dkf.A00;
        if (i2 == 0) {
            C0AX.A01(objA022);
            AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(avatarCoinFlipRepository.A01);
            long j = Long.parseLong(str2);
            c28989Dkf.A01 = avatarCoinFlipRepository;
            c28989Dkf.A02 = str2;
            c28989Dkf.A03 = obj;
            c28989Dkf.A06 = z2;
            c28989Dkf.A00 = 1;
            objA02 = ((AvatarArtifactMsys) C273418w.A0D(avatarArtifactRepositoryA0H.A03)).A02(c28989Dkf, j);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA022);
                        return C0Es.A00;
                    }
                    z2 = c28989Dkf.A06;
                    str2 = (String) c28989Dkf.A02;
                    avatarCoinFlipRepository = (AvatarCoinFlipRepository) c28989Dkf.A01;
                    C0AX.A01(objA022);
                    if (z2) {
                        InterfaceC17500kW interfaceC17500kW = ((AvatarConfigRepository) C273418w.A0D(avatarCoinFlipRepository.A02)).A05;
                        C22610AoU c22610AoU = new C22610AoU(str2, avatarCoinFlipRepository, 0);
                        c28989Dkf.A01 = null;
                        c28989Dkf.A02 = null;
                        c28989Dkf.A03 = null;
                        c28989Dkf.A04 = null;
                        c28989Dkf.A00 = 4;
                        if (interfaceC17500kW.collect(c22610AoU, c28989Dkf) == c0ay) {
                            return c0ay;
                        }
                    }
                    return C0Es.A00;
                }
                z2 = c28989Dkf.A06;
                objA02 = c28989Dkf.A04;
                obj = c28989Dkf.A03;
                str2 = (String) c28989Dkf.A02;
                avatarCoinFlipRepository = (AvatarCoinFlipRepository) c28989Dkf.A01;
                C0AX.A01(objA022);
                List list = (List) objA022;
                if (objA02 != null || list.isEmpty()) {
                    c28989Dkf.A01 = avatarCoinFlipRepository;
                    c28989Dkf.A02 = str2;
                    c28989Dkf.A03 = null;
                    c28989Dkf.A04 = null;
                    c28989Dkf.A06 = z2;
                    c28989Dkf.A00 = 3;
                    if (AbstractC22357AkI.A0H(avatarCoinFlipRepository.A01).A03(DIK.A00, str2, null, c28989Dkf, new String[0]) == c0ay) {
                        return c0ay;
                    }
                    if (z2) {
                    }
                } else {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((C22645Ap7) it.next()).A0I);
                    }
                    C273418w.A0G(avatarCoinFlipRepository.A04);
                    String strA00 = C27655CzQ.A00(DIO.A00);
                    C273418w.A0G(avatarCoinFlipRepository.A04);
                    if (arrayListA1R.containsAll(AbstractC165617oR.A0y(strA00, C27655CzQ.A00(DIN.A00)))) {
                        if ((list instanceof Collection) && list.isEmpty()) {
                            C273418w.A0G(avatarCoinFlipRepository.A03);
                            C24750yX.A0G(avatarCoinFlipRepository.A00, 0);
                            C24750yX.A0G(obj, 1);
                            if (obj != CJJ.A04) {
                                c28989Dkf.A01 = avatarCoinFlipRepository;
                                c28989Dkf.A02 = str2;
                                c28989Dkf.A03 = null;
                                c28989Dkf.A04 = null;
                                c28989Dkf.A06 = z2;
                                c28989Dkf.A00 = 3;
                                if (AbstractC22357AkI.A0H(avatarCoinFlipRepository.A01).A03(DIK.A00, str2, null, c28989Dkf, new String[0]) == c0ay) {
                                }
                            }
                            if (z2) {
                            }
                        } else {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (!C24750yX.areEqual(((C22645Ap7) it2.next()).A0E, objA02)) {
                                    break;
                                }
                            }
                            C273418w.A0G(avatarCoinFlipRepository.A03);
                            C24750yX.A0G(avatarCoinFlipRepository.A00, 0);
                            C24750yX.A0G(obj, 1);
                            if (obj != CJJ.A04 && !C18N.A1X(C1CO.A08(), 36324471158036069L)) {
                            }
                            if (z2) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            }
            z2 = c28989Dkf.A06;
            obj = c28989Dkf.A03;
            str2 = (String) c28989Dkf.A02;
            avatarCoinFlipRepository = (AvatarCoinFlipRepository) c28989Dkf.A01;
            C0AX.A01(objA022);
            objA02 = objA022;
        }
        AvatarArtifactRepository avatarArtifactRepositoryA0H2 = AbstractC22357AkI.A0H(avatarCoinFlipRepository.A01);
        DIK dik = DIK.A00;
        List listA07 = C24750yX.A07(str2);
        c28989Dkf.A01 = avatarCoinFlipRepository;
        c28989Dkf.A02 = str2;
        c28989Dkf.A03 = obj;
        c28989Dkf.A04 = objA02;
        c28989Dkf.A06 = z2;
        c28989Dkf.A00 = 2;
        objA022 = avatarArtifactRepositoryA0H2.A02(dik, null, listA07, c28989Dkf, 500);
        if (objA022 == c0ay) {
            return c0ay;
        }
        List list2 = (List) objA022;
        if (objA02 != null) {
            c28989Dkf.A01 = avatarCoinFlipRepository;
            c28989Dkf.A02 = str2;
            c28989Dkf.A03 = null;
            c28989Dkf.A04 = null;
            c28989Dkf.A06 = z2;
            c28989Dkf.A00 = 3;
            if (AbstractC22357AkI.A0H(avatarCoinFlipRepository.A01).A03(DIK.A00, str2, null, c28989Dkf, new String[0]) == c0ay) {
            }
            if (z2) {
            }
        }
        return C0Es.A00;
    }
}
