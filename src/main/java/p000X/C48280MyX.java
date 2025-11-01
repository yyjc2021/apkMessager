package p000X;

import android.net.Uri;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.photos.creativeediting.model.StickerParams;
import com.facebook.photos.creativeediting.model.SwipeableParams;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.MyX */
/* loaded from: classes9.dex */
public final class C48280MyX {
    public final C273418w A00 = C273518x.A00(83251);

    /* JADX WARN: Removed duplicated region for block: B:274:0x0340 A[PHI: r11
      0x0340: PHI (r11v1 boolean) = (r11v0 boolean), (r11v0 boolean), (r11v3 boolean), (r11v3 boolean) binds: [B:241:0x0230, B:243:0x0239, B:245:0x0246, B:247:0x0252] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SwipeableParams A00(C23861BOo c23861BOo, String str, int i, int i2) {
        MVE mve;
        TreeJNI treeJNIA0L;
        int i3;
        TreeJNI treeJNIA0L2;
        MVD mvd;
        HT4 ht4A0J;
        float f;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C58462jc c58462jcA0K = C18N.A0K(c23861BOo, -1517890439, 1725220962);
        if (c58462jcA0K != null) {
            C4GG c4ggA0e = C18N.A0e(c58462jcA0K.A1J(2073633919));
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                if (Math.abs(i - i2) < 8 || i / i2 >= 1.0f || (ht4A0J2 = C18N.A0J(ht4A0V, C58462jc.class, 1552223593, 102659964)) == null || (ht4A0J3 = C18N.A0J(ht4A0V, C58462jc.class, 855664193, -687872286)) == null) {
                    HT4 ht4A0J4 = C18N.A0J(ht4A0V, C58462jc.class, -607069047, -1028522203);
                    if (ht4A0J4 == null || (ht4A0J = C18N.A0J(ht4A0V, C58462jc.class, 1085318761, 909965239)) == null) {
                        mvd = null;
                    } else {
                        mvd = new MVD();
                        EnumC46628MIk enumC46628MIk = (EnumC46628MIk) ht4A0J.A0h(EnumC46628MIk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 423557800);
                        if (enumC46628MIk == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mvd.A04 = enumC46628MIk;
                        mvd.A00 = (float) ht4A0J.getDoubleValue(3530753);
                        EnumC25970CLq enumC25970CLq = (EnumC25970CLq) ht4A0J4.A0h(EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1191201672);
                        if (enumC25970CLq == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mvd.A03 = enumC25970CLq;
                        MIH mih = (MIH) ht4A0J4.A0h(MIH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1152559194);
                        if (mih == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mvd.A05 = mih;
                        mvd.A01 = (float) ht4A0J4.getDoubleValue(1222362665);
                        mvd.A02 = (float) ht4A0J4.getDoubleValue(647555735);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else {
                    mvd = new MVD();
                    EnumC46628MIk enumC46628MIk2 = (EnumC46628MIk) ht4A0J3.A0h(EnumC46628MIk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 423557800);
                    if (enumC46628MIk2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    mvd.A04 = enumC46628MIk2;
                    mvd.A00 = (float) ht4A0J3.getDoubleValue(3530753);
                    EnumC25970CLq enumC25970CLq2 = (EnumC25970CLq) ht4A0J2.A0h(EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1191201672);
                    if (enumC25970CLq2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    mvd.A03 = enumC25970CLq2;
                    MIH mih2 = (MIH) ht4A0J2.A0h(MIH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1152559194);
                    if (mih2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    mvd.A05 = mih2;
                    mvd.A01 = (float) ht4A0J2.getDoubleValue(1222362665);
                    mvd.A02 = (float) ht4A0J2.getDoubleValue(647555735);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                HT4 ht4 = (HT4) ht4A0V.A0R(C58462jc.class, -1016434957);
                String strA0n = ht4 != null ? ht4.A0n() : null;
                if (mvd != null && strA0n != null) {
                    Uri uriA0F = AbstractC93734aB.A0F(strA0n);
                    float intValue = ht4.getIntValue(113126854) / ht4.getIntValue(-1221029593);
                    float doubleValue = (float) ht4A0V.getDoubleValue(-661613907);
                    EnumC46628MIk enumC46628MIk3 = mvd.A04;
                    EnumC46628MIk enumC46628MIk4 = EnumC46628MIk.WIDTH;
                    float f2 = mvd.A00 / 100.0f;
                    if (enumC46628MIk3 == enumC46628MIk4) {
                        f = (((int) (i * f2)) / intValue) / i2;
                    } else {
                        f = f2;
                        f2 = (intValue * ((int) (i2 * f2))) / i;
                    }
                    int iOrdinal = mvd.A03.ordinal();
                    float f3 = 0.0f;
                    float f4 = iOrdinal != 2 ? iOrdinal != 1 ? iOrdinal != 3 ? 0.0f : (1.0f - (mvd.A01 / 100.0f)) - f2 : (1.0f - f2) / 2.0f : mvd.A01 / 100.0f;
                    int iOrdinal2 = mvd.A05.ordinal();
                    if (iOrdinal2 == 3) {
                        f3 = mvd.A02 / 100.0f;
                    } else if (iOrdinal2 == 2) {
                        f3 = (1.0f - f) / 2.0f;
                    } else if (iOrdinal2 == 1) {
                        f3 = (1.0f - (mvd.A02 / 100.0f)) - f;
                    }
                    String path = uriA0F.getPath();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) new StickerParams(uriA0F, null, null, null, "", path, null, C18O.A0e(), f, f4, doubleValue, f3, f2, false, false, false, true, true));
                }
            }
        }
        C58462jc c58462jcA0w = c23861BOo.A0w();
        if (c58462jcA0w != null) {
            C4GG c4ggA0e2 = C18N.A0e(c58462jcA0w.A1J(951551140));
            while (c4ggA0e2.hasNext()) {
                C58462jc c58462jcA0S = ECF.A0S(c4ggA0e2);
                boolean z = false;
                if (Math.abs(i - i2) < 8 || i / i2 >= 1.0f) {
                    HT4 ht4A0J5 = C18N.A0J(c58462jcA0S, C58462jc.class, -607069047, -1420135795);
                    if (ht4A0J5 == null || (treeJNIA0L = c58462jcA0S.A0L(-2079085481, C58462jc.class, -1379537612)) == null) {
                        mve = null;
                    } else {
                        mve = new MVE();
                        mve.A00 = (float) treeJNIA0L.getDoubleValue(917768301);
                        mve.A01 = (float) treeJNIA0L.getDoubleValue(1844688320);
                        EnumC25970CLq enumC25970CLq3 = (EnumC25970CLq) ht4A0J5.A0h(EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1191201672);
                        if (enumC25970CLq3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mve.A04 = enumC25970CLq3;
                        MIH mih3 = (MIH) ht4A0J5.A0h(MIH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1152559194);
                        if (mih3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mve.A05 = mih3;
                        mve.A02 = (float) ht4A0J5.getDoubleValue(1222362665);
                        mve.A03 = (float) ht4A0J5.getDoubleValue(647555735);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    i3 = z ? 1 : 2;
                } else {
                    z = true;
                    HT4 ht4A0J6 = C18N.A0J(c58462jcA0S, C58462jc.class, 1552223593, 1843681252);
                    if (ht4A0J6 != null && (treeJNIA0L2 = c58462jcA0S.A0L(-1186076013, C58462jc.class, 258098564)) != null) {
                        mve = new MVE();
                        mve.A00 = (float) treeJNIA0L2.getDoubleValue(917768301);
                        mve.A01 = (float) treeJNIA0L2.getDoubleValue(1844688320);
                        EnumC25970CLq enumC25970CLq4 = (EnumC25970CLq) ht4A0J6.A0h(EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1191201672);
                        if (enumC25970CLq4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mve.A04 = enumC25970CLq4;
                        MIH mih4 = (MIH) ht4A0J6.A0h(MIH.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1152559194);
                        if (mih4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        mve.A05 = mih4;
                        mve.A02 = (float) ht4A0J6.getDoubleValue(1222362665);
                        mve.A03 = (float) ht4A0J6.getDoubleValue(647555735);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
                C09370Kj c09370KjA01 = ((DHX) C273418w.A0D(this.A00)).A01(C1BN.A02(), c58462jcA0S, i3);
                if (c09370KjA01 != null && mve != null) {
                    Uri uriFromFile = Uri.fromFile(c09370KjA01);
                    C24750yX.A0C(uriFromFile);
                    float f5 = mve.A00 / 100.0f;
                    float f6 = mve.A01 / 100.0f;
                    int iOrdinal3 = mve.A04.ordinal();
                    float f7 = iOrdinal3 != 2 ? iOrdinal3 != 1 ? iOrdinal3 != 3 ? 0.0f : (1.0f - (mve.A02 / 100.0f)) - f6 : (1.0f - f6) / 2.0f : mve.A02 / 100.0f;
                    int iOrdinal4 = mve.A05.ordinal();
                    float f8 = iOrdinal4 != 3 ? iOrdinal4 != 2 ? iOrdinal4 != 1 ? 0.0f : (1.0f - (mve.A03 / 100.0f)) - f5 : (1.0f - f5) / 2.0f : mve.A03 / 100.0f;
                    String path2 = uriFromFile.getPath();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) new StickerParams(uriFromFile, null, null, null, "", path2, null, C18O.A0e(), f5, f7, 0.0f, f8, f6, false, false, false, true, true));
                }
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        Integer num = C0RG.A01;
        HT4 ht4A0J7 = C18N.A0J(c23861BOo, C58462jc.class, -1422252536, -1173973461);
        if (ht4A0J7 != null && ht4A0J7.A0t(1615086568) != null) {
            ht4A0J7.getDoubleValue(-230491182);
            ht4A0J7.getDoubleValue(648162385);
            ht4A0J7.getDoubleValue(-566947070);
            ht4A0J7.getDoubleValue(103672);
            ht4A0J7.getBooleanValue(1838464632);
        }
        C24750yX.A0G(num, 3);
        SwipeableParams swipeableParams = new SwipeableParams();
        swipeableParams.A03 = immutableListA01;
        swipeableParams.A02 = str;
        swipeableParams.A00 = num;
        swipeableParams.A01 = "";
        return swipeableParams;
    }
}
