package p000X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.QLm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53517QLm {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final HashSet A00(Pfp pfp, int i, int i2, boolean z, boolean z2, boolean z3) {
        C09U c09uA00;
        int i3;
        boolean z4;
        int[] iArr;
        boolean zA0V;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        int codecCount = MediaCodecList.getCodecCount();
        for (int i4 = 0; i4 < codecCount; i4++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i4);
            C24750yX.A0C(codecInfoAt);
            if (codecInfoAt.isEncoder()) {
                String str = pfp.value;
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                C24750yX.A0C(supportedTypes);
                if (AbstractC061004r.A0I(str, supportedTypes)) {
                    if (z) {
                        String name = codecInfoAt.getName();
                        C24750yX.A0C(name);
                        if (AbstractC18130li.A0V(AbstractC76803hP.A0I(name), ".mtk.", false)) {
                            codecInfoAt.getName();
                        } else {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(pfp.value);
                            if (capabilitiesForType != null && capabilitiesForType.profileLevels != null) {
                                if (z3) {
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        zA0V = codecInfoAt.isSoftwareOnly();
                                    } else {
                                        String name2 = codecInfoAt.getName();
                                        C24750yX.A0C(name2);
                                        String strA04 = C24750yX.A04(name2);
                                        if (!AbstractC18130li.A0V(strA04, "omx.google", false)) {
                                            zA0V = AbstractC18130li.A0V(strA04, "c2.android", false);
                                        }
                                        c09uA00 = C09T.A00(capabilitiesForType.profileLevels);
                                        while (c09uA00.hasNext()) {
                                        }
                                    }
                                    if (!zA0V) {
                                    }
                                } else {
                                    c09uA00 = C09T.A00(capabilitiesForType.profileLevels);
                                    while (c09uA00.hasNext()) {
                                        MediaCodecInfo.CodecProfileLevel codecProfileLevel = (MediaCodecInfo.CodecProfileLevel) c09uA00.next();
                                        int i5 = codecProfileLevel.profile;
                                        int i6 = codecProfileLevel.level;
                                        if (i5 == i) {
                                            if (i6 >= i2) {
                                                i3 = i2;
                                                if (i2 == -1) {
                                                }
                                                if (z2 || Build.VERSION.SDK_INT < 33 || (iArr = capabilitiesForType.colorFormats) == null) {
                                                    z4 = false;
                                                    String name3 = z3 ? codecInfoAt.getName() : null;
                                                    C52872Pus c52872Pus = new C52872Pus();
                                                    c52872Pus.A01 = i5;
                                                    c52872Pus.A00 = i3;
                                                    c52872Pus.A02 = pfp;
                                                    c52872Pus.A04 = z4;
                                                    c52872Pus.A03 = name3;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    hashSetA0x.add(c52872Pus);
                                                } else {
                                                    for (int i7 : iArr) {
                                                        if (i7 == 54) {
                                                            z4 = true;
                                                            break;
                                                        }
                                                    }
                                                    z4 = false;
                                                    if (z3) {
                                                    }
                                                    C52872Pus c52872Pus2 = new C52872Pus();
                                                    c52872Pus2.A01 = i5;
                                                    c52872Pus2.A00 = i3;
                                                    c52872Pus2.A02 = pfp;
                                                    c52872Pus2.A04 = z4;
                                                    c52872Pus2.A03 = name3;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    hashSetA0x.add(c52872Pus2);
                                                }
                                            } else if (i2 == -1) {
                                            }
                                            i3 = i6;
                                            if (z2) {
                                                z4 = false;
                                                if (z3) {
                                                }
                                                C52872Pus c52872Pus22 = new C52872Pus();
                                                c52872Pus22.A01 = i5;
                                                c52872Pus22.A00 = i3;
                                                c52872Pus22.A02 = pfp;
                                                c52872Pus22.A04 = z4;
                                                c52872Pus22.A03 = name3;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                hashSetA0x.add(c52872Pus22);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return hashSetA0x;
    }
}
