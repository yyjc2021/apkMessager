package com.facebook.messaging.avatar.avatardetail.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository;
import com.facebook.fbavatar.artifacto.AvatarArtifactRepository$downloadAsset$2;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22357AkI;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BUn;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C22451Alr;
import p000X.C22613AoX;
import p000X.C22632Aou;
import p000X.C22645Ap7;
import p000X.C22684Apk;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27579Cxx;
import p000X.C27626Cys;
import p000X.C27683Czs;
import p000X.EnumC25880CIa;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PoseRepository {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public String A04;
    public C0K4 A05;
    public C0WC A06;
    public C0WF A07;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007d  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0AY] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(PoseRepository poseRepository, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        if (C22451Alr.A01(0, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(poseRepository, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c22451AlrA00.A02;
        Object objA1R = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Object objA0D = C273418w.A0D(poseRepository.A01);
            Object value = poseRepository.A05.getValue();
            EnumC25880CIa enumC25880CIa = EnumC25880CIa.A03;
            C22645Ap7[] c22645Ap7Arr = (C22645Ap7[]) list.toArray(new C22645Ap7[0]);
            Object[] objArrCopyOf = Arrays.copyOf(c22645Ap7Arr, c22645Ap7Arr.length);
            c22451AlrA00.A01 = poseRepository;
            c22451AlrA00.A00 = 1;
            objA00 = AbstractC42831uN.A00(c22451AlrA00, new C22684Apk(objArrCopyOf, objA0D, value, enumC25880CIa, (InterfaceC09350Kg) null, 8, 42));
            if (objA00 != objA1R) {
            }
            return objA1R;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        poseRepository = (PoseRepository) c22451AlrA00.A01;
        C0AX.A01(objA00);
        List<C22645Ap7> list2 = (List) objA00;
        objA1R = AnonymousClass177.A1R(list2);
        for (C22645Ap7 c22645Ap7 : list2) {
            C273418w.A0G(poseRepository.A02);
            objA1R.add(C27683Czs.A00(c22645Ap7));
        }
        return objA1R;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        Object obj;
        C22645Ap7 c22645Ap7;
        String str3 = str;
        String str4 = str2;
        PoseRepository poseRepository = this;
        if (C22712AqD.A02(9, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 9);
            }
        }
        Object objA02 = c22712AqD.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(this.A01);
            C22632Aou c22632Aou = C22632Aou.A00;
            C24750yX.A0G(str4, 1);
            BUn bUn = new BUn();
            bUn.A00 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C22712AqD.A00(this, str3, str4, c22712AqD, 1);
            Object objA03 = avatarArtifactRepositoryA0H.A03(c22632Aou, str3, C24750yX.A07(bUn), c22712AqD, new String[0]);
            obj = str3;
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    poseRepository = (PoseRepository) c22712AqD.A01;
                    C0AX.A01(objA02);
                    C273418w.A0G(poseRepository.A02);
                    return C27683Czs.A00((C22645Ap7) objA02);
                }
                poseRepository = (PoseRepository) c22712AqD.A01;
                C0AX.A01(objA02);
                c22645Ap7 = (C22645Ap7) AbstractC12100Xa.A0V((List) objA02);
                if (c22645Ap7 != null) {
                    return null;
                }
                AvatarArtifactRepository avatarArtifactRepositoryA0H2 = AbstractC22357AkI.A0H(poseRepository.A01);
                File file = (File) poseRepository.A05.getValue();
                EnumC25880CIa enumC25880CIa = EnumC25880CIa.A03;
                c22712AqD.A01 = poseRepository;
                c22712AqD.A00 = 3;
                objA02 = AbstractC42831uN.A00(c22712AqD, new AvatarArtifactRepository$downloadAsset$2(enumC25880CIa, avatarArtifactRepositoryA0H2, c22645Ap7, file, null));
                if (objA02 == c0ay) {
                    return c0ay;
                }
                C273418w.A0G(poseRepository.A02);
                return C27683Czs.A00((C22645Ap7) objA02);
            }
            str4 = (String) c22712AqD.A03;
            Object obj2 = c22712AqD.A02;
            poseRepository = (PoseRepository) c22712AqD.A01;
            C0AX.A01(objA02);
            obj = obj2;
        }
        AvatarArtifactRepository avatarArtifactRepositoryA0H3 = AbstractC22357AkI.A0H(poseRepository.A01);
        C22632Aou c22632Aou2 = C22632Aou.A00;
        C24750yX.A0G(str4, 1);
        BUn bUn2 = new BUn();
        bUn2.A00 = str4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        List listA07 = C24750yX.A07(obj);
        c22712AqD.A01 = poseRepository;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        objA02 = avatarArtifactRepositoryA0H3.A02(c22632Aou2, bUn2, listA07, c22712AqD, 500);
        if (objA02 == c0ay) {
            return c0ay;
        }
        c22645Ap7 = (C22645Ap7) AbstractC12100Xa.A0V((List) objA02);
        if (c22645Ap7 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a6 A[PHI: r0 r5 r6
      0x00a6: PHI (r0v5 X.Cxx) = (r0v4 X.Cxx), (r0v9 X.Cxx) binds: [B:60:0x0098, B:62:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r5v5 java.lang.Object) = (r5v4 java.lang.Object), (r5v0 java.lang.Object) binds: [B:60:0x0098, B:62:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x00a6: PHI (r6v4 com.facebook.messaging.avatar.avatardetail.repository.PoseRepository) = 
      (r6v3 com.facebook.messaging.avatar.avatardetail.repository.PoseRepository)
      (r6v10 com.facebook.messaging.avatar.avatardetail.repository.PoseRepository)
     binds: [B:60:0x0098, B:62:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22613AoX c22613AoXA00;
        PoseRepository poseRepository;
        C27579Cxx c27579CxxA00;
        if (C22613AoX.A03(38, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 38);
            }
        }
        Object objA02 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA02);
            c22613AoXA00.A01 = this;
            c22613AoXA00.A00 = 1;
            if (AbstractC22357AkI.A0H(this.A01).A03(C22632Aou.A00, this.A04, null, c22613AoXA00, new String[0]) != c0ay) {
                poseRepository = this;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                poseRepository = (PoseRepository) c22613AoXA00.A01;
                C0AX.A01(objA02);
                c27579CxxA00 = ((C27626Cys) C273418w.A0D(poseRepository.A03)).A00(C0RG.A0Y);
                C22613AoX.A01(poseRepository, c27579CxxA00, c22613AoXA00, 3);
                objA02 = A00(poseRepository, (List) objA02, c22613AoXA00);
                if (objA02 != c0ay) {
                    c27579CxxA00.A00();
                    C0WC c0wc = poseRepository.A06;
                    c22613AoXA00.A01 = objA02;
                    c22613AoXA00.A02 = null;
                    c22613AoXA00.A00 = 4;
                    if (c0wc.emit(objA02, c22613AoXA00) == c0ay) {
                    }
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw AnonymousClass001.A0N();
                }
                Object obj = c22613AoXA00.A01;
                C0AX.A01(objA02);
                return obj;
            }
            c27579CxxA00 = (C27579Cxx) c22613AoXA00.A02;
            poseRepository = (PoseRepository) c22613AoXA00.A01;
            C0AX.A01(objA02);
            c27579CxxA00.A00();
            C0WC c0wc2 = poseRepository.A06;
            c22613AoXA00.A01 = objA02;
            c22613AoXA00.A02 = null;
            c22613AoXA00.A00 = 4;
            return c0wc2.emit(objA02, c22613AoXA00) == c0ay ? objA02 : c0ay;
        }
        poseRepository = (PoseRepository) c22613AoXA00.A01;
        C0AX.A01(objA02);
        AvatarArtifactRepository avatarArtifactRepositoryA0H = AbstractC22357AkI.A0H(poseRepository.A01);
        C22632Aou c22632Aou = C22632Aou.A00;
        List listA07 = C24750yX.A07(poseRepository.A04);
        c22613AoXA00.A01 = poseRepository;
        c22613AoXA00.A00 = 2;
        objA02 = avatarArtifactRepositoryA0H.A02(c22632Aou, null, listA07, c22613AoXA00, 500);
        if (objA02 == c0ay) {
            return c0ay;
        }
        c27579CxxA00 = ((C27626Cys) C273418w.A0D(poseRepository.A03)).A00(C0RG.A0Y);
        C22613AoX.A01(poseRepository, c27579CxxA00, c22613AoXA00, 3);
        objA02 = A00(poseRepository, (List) objA02, c22613AoXA00);
        if (objA02 != c0ay) {
        }
    }
}
