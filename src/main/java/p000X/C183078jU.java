package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8jU */
/* loaded from: classes5.dex */
public final class C183078jU {
    public final C273418w A01 = C273318u.A00(68354);
    public final C273418w A00 = C273318u.A00(68358);
    public final AnonymousClass831 A02 = (AnonymousClass831) C272118f.A01(67539);

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0168, code lost:
    
        if (p000X.C18N.A1X(r2, 36318990787033933L) == false) goto L216;
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A00(InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO) {
        C138736ef c138736efAyI;
        int i;
        String strA12;
        String strA122;
        C58462jc c58462jcA0x;
        C03R c03rA01;
        String strA123;
        C119085j7 c119085j7A0y;
        C118275hO c118275hOAzx = interfaceC22305AjS.Azx();
        if (c118275hOAzx == null) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            c138736efAyI = interfaceC22305AjS.AyI();
            if (((c138736efAyI != null || (c119085j7A0y = c138736efAyI.A0y()) == null) ? null : c119085j7A0y.A0t(116076)) == null) {
                this.A01.A00.get();
                Integer num = null;
                if (c118275hOAzx != null && (c58462jcA0x = c118275hOAzx.A0x()) != null && (c03rA01 = C138716ed.A01(c58462jcA0x)) != null) {
                    num = (Integer) c03rA01.first;
                }
                boolean zA02 = c181488gO.A04.A02("BLUR_MEDIA");
                if (num != null) {
                    return num;
                }
                this.A00.A00.get();
                if (!C183088jV.A00(interfaceC22305AjS) || !C183088jV.A00(interfaceC22305AjS) || c118275hOAzx == null || c118275hOAzx.A0t(896379593) == null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319815413022394L) || zA02) {
                    boolean z = false;
                    if (c118275hOAzx != null && c118275hOAzx.getBooleanValue(1486321323) && c118275hOAzx.getBooleanValue(577467692)) {
                        z = true;
                    }
                    i = 5;
                    if (!z) {
                        Object obj = HTY.A01;
                        if (c138736efAyI == null || c138736efAyI.mTypeTag != 1449442550 || c138736efAyI.A0t(752641086) == null || !c138736efAyI.getBooleanValue(1144109571)) {
                            if (c118275hOAzx == null) {
                                strA12 = null;
                            } else {
                                String strA0t = c118275hOAzx.A0t(3457029);
                                if (strA0t != null && strA0t.length() != 0) {
                                    i = 12;
                                } else if (c118275hOAzx.getIntValue(1208616083) == 3015) {
                                    i = 13;
                                } else {
                                    strA12 = c118275hOAzx.A12();
                                }
                            }
                            if (C24750yX.areEqual(strA12, "MESSENGER_CHANNEL_IMAGE")) {
                                i = 14;
                            } else if (c118275hOAzx == null || (strA122 = c118275hOAzx.A12()) == null) {
                                i = -1;
                                if (zA02) {
                                    i = 4;
                                }
                            } else {
                                if (strA122.equals("PILL") || strA122.equals("BLUR")) {
                                    i = 15;
                                    if (!C18N.A1X(C1CO.A08(), 36318990785264445L)) {
                                    }
                                } else if (!strA122.equals("DXMA_LIVE")) {
                                    if (strA122.equals("DXMA_LIVE_ENDED")) {
                                    }
                                }
                                i = -1;
                                if (zA02) {
                                }
                            }
                        } else if (!zA02) {
                            return 2;
                        }
                    } else if (!zA02) {
                        return AbstractC165607oQ.A11();
                    }
                } else {
                    i = 8;
                }
            } else {
                if (c118275hOAzx == null || (strA123 = c118275hOAzx.A12()) == null) {
                    return null;
                }
                if ((!strA123.equals("DXMA_LIVE") && !strA123.equals("DXMA_LIVE_ENDED")) || !C18N.A1X(interfaceC90164IoA08, 36318990787033933L)) {
                    return null;
                }
            }
            return 17;
        }
        int intValue = c118275hOAzx.getIntValue(619724639);
        if (intValue == 11) {
            i = 9;
        } else {
            if (intValue != 0) {
                return Integer.valueOf(intValue);
            }
            InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
            c138736efAyI = interfaceC22305AjS.AyI();
            if (c138736efAyI != null) {
                if (((c138736efAyI != null || (c119085j7A0y = c138736efAyI.A0y()) == null) ? null : c119085j7A0y.A0t(116076)) == null) {
                }
                return 17;
            }
        }
        return Integer.valueOf(i);
    }
}
