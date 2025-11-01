package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.94x */
/* loaded from: classes5.dex */
public final class C94x extends AbstractC63432tz {
    public static final InterfaceC21997Adu A0G;
    public static final InterfaceC21997Adu A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22326Ajn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22117Afz A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W2 A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W1 A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21997Adu A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W3[] A0E;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean[] A0F;

    static {
        InterfaceC21997Adu interfaceC21997Adu = new InterfaceC21997Adu() { // from class: X.94z
            @Override // p000X.InterfaceC21997Adu
            public List AsK(C181488gO c181488gO) {
                List list = c181488gO.A0R;
                C24750yX.A0B(list);
                return list;
            }
        };
        A0G = interfaceC21997Adu;
        A0H = interfaceC21997Adu;
    }

    public C94x() {
        super("PhotoGridComponent");
        this.A06 = A0H;
        this.A0A = true;
    }

    public static final C8W7 A05(FbUserSession fbUserSession, C8W8 c8w8, C127185yz c127185yz, C2CD c2cd, C41681s6 c41681s6, ImageAttachmentData imageAttachmentData, InterfaceC187048r6 interfaceC187048r6, C8W2 c8w2, C8W1 c8w1, C181488gO c181488gO, int i, boolean z) {
        C8W7 c8w7 = new C8W7(c41681s6, new C8W6());
        c8w7.A2T(c181488gO);
        c8w7.A2P(fbUserSession);
        ThreadKey threadKey = c181488gO.A03.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        c8w7.A2S(threadKey);
        c8w7.A2Q(imageAttachmentData);
        C8W6 c8w6 = c8w7.A01;
        c8w6.A00 = 1.0f;
        c8w6.A0H = false;
        c8w7.A2R(interfaceC187048r6);
        c8w6.A0B = c8w2;
        c8w6.A0J = z;
        c8w7.A17(2132023709);
        c8w6.A03 = c8w8;
        c8w6.A06 = c2cd;
        c8w6.A04 = c127185yz;
        c8w6.A0C = c8w1;
        String str = imageAttachmentData.A0D;
        if (str != null && (str.equals("image/jpeg") || str.equals("image/bmp"))) {
            c8w6.A05 = C8AF.A01(i, i);
        }
        return c8w7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x023d A[PHI: r19
      0x023d: PHI (r19v3 boolean) = (r19v0 boolean), (r19v4 boolean) binds: [B:242:0x023b, B:239:0x0235] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0243 A[PHI: r19
      0x0243: PHI (r19v2 boolean) = (r19v0 boolean), (r19v0 boolean), (r19v3 boolean) binds: [B:241:0x0239, B:242:0x023b, B:244:0x0241] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03f2 A[PHI: r17
      0x03f2: PHI (r17v2 boolean) = (r17v0 boolean), (r17v3 boolean), (r17v3 boolean), (r17v3 boolean), (r17v3 boolean) binds: [B:304:0x03ee, B:259:0x0276, B:260:0x0278, B:262:0x027d, B:264:0x0281] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x01d7 A[SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        int i2;
        boolean z;
        C36485HVc c36485HVc;
        boolean z2;
        ImageAttachmentDataList imageAttachmentDataList;
        ImageAttachmentData imageAttachmentData;
        String str;
        C1GB c1gbA2N;
        boolean z3;
        boolean z4;
        boolean z5;
        EnumC179518cB enumC179518cBA00;
        C127185yz c127185yz;
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A07;
        InterfaceC187048r6 interfaceC187048r6 = this.A01;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A02;
        InterfaceC22117Afz interfaceC22117Afz = this.A03;
        boolean z6 = this.A09;
        boolean z7 = this.A08;
        boolean z8 = this.A0D;
        C8W1 c8w1 = this.A05;
        C8W2 c8w2 = this.A04;
        boolean[] zArr = this.A0F;
        C8W3[] c8w3Arr = this.A0E;
        InterfaceC21997Adu interfaceC21997Adu = this.A06;
        boolean z9 = this.A0A;
        boolean z10 = this.A0B;
        boolean z11 = this.A0C;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C18O.A1L(c181488gO, 2, interfaceC187048r6);
        C18O.A1N(interfaceC22326Ajn, 4, interfaceC22117Afz);
        C24750yX.A0G(interfaceC21997Adu, 13);
        Context context = c41681s6.A0C;
        C8W9 c8w9 = (C8W9) AbstractC165607oQ.A13(context, 67071);
        C2A6 c2a6 = (C2A6) C272118f.A01(16758);
        AnonymousClass273 anonymousClass273A01 = null;
        C178388a4 c178388a4 = (C178388a4) C1C7.A02(null, fbUserSession, 68317);
        List listAsK = interfaceC21997Adu.AsK(c181488gO);
        int size = listAsK.size();
        if (z8) {
            i = 1;
        } else if (size != 2) {
            i = 3;
            if (size == 4) {
                i = 2;
            }
        }
        Resources resources = context.getResources();
        int iMax = Math.max(resources.getDisplayMetrics().widthPixels, resources.getDisplayMetrics().heightPixels) / 2;
        int i3 = 0;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2Q(C28u.CENTER);
        c26uA01.A0Y(1.0f);
        c26uA01.A1D(iMax);
        int i4 = i;
        if (listAsK.size() == zA0Q) {
            i4 = 1;
        }
        int i5 = iMax / i4;
        while (i3 < size) {
            if (anonymousClass273A01 == null) {
                anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2S(!c181488gO.A0a ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START);
            } else if (i3 % i == 0) {
                c26uA01.A2O(anonymousClass273A01);
                anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A2S(!c181488gO.A0a ? EnumC49622Gn.FLEX_END : EnumC49622Gn.FLEX_START);
            }
            if (zArr == null || zArr.length <= i3) {
                z = false;
            } else {
                z = zArr[i3];
                if (z) {
                    c36485HVc = new C36485HVc(context, C0RG.A01);
                }
                C8W3 c8w3 = (c8w3Arr != null || c8w3Arr.length <= i3) ? null : c8w3Arr[i3];
                Message message = c181488gO.A03;
                C8W8 c8w8 = new C8W8(c36485HVc, c8w3, message.A1f, z);
                C2CD c2cdA00 = c2a6.A00((ImageAttachmentData) listAsK.get(i3), message);
                if (!z11) {
                    z2 = ((ImageAttachmentData) listAsK.get(i3)).A00 != null;
                }
                imageAttachmentDataList = new ImageAttachmentDataList(listAsK);
                imageAttachmentData = (ImageAttachmentData) listAsK.get(i3);
                boolean z12 = c181488gO.A0a;
                if ((z8 && !z2) || (str = imageAttachmentData.A0D) == null || str.equals("image/gif")) {
                    boolean z13 = true;
                    if (c178388a4.A06(c181488gO)) {
                        boolean z14 = z10 ? false : true;
                        if (z6 || z14) {
                            z3 = false;
                            if (z6 || z14) {
                                z4 = false;
                                if (z7) {
                                    int iCeil = ((int) Math.ceil(size / i)) - 1;
                                    int i6 = i3 / i;
                                    boolean z15 = iCeil == i6;
                                    boolean z16 = i3 % i == 0;
                                    if ((z15 && z16) || (i6 == iCeil - (zA0Q ? 1 : 0) && z12 && (size - (zA0Q ? 1 : 0)) % i != i - (zA0Q ? 1 : 0) && z16)) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                        if (z7) {
                                            z13 = false;
                                            c8w9.A01.A00.get();
                                            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312513969722628L)) {
                                                c127185yz = null;
                                            } else {
                                                if (z10) {
                                                    enumC179518cBA00 = EnumC179518cB.A03;
                                                } else {
                                                    Integer num = c181488gO.A0F;
                                                    boolean zA01 = C8ZE.A01(num);
                                                    if (!C8ZE.A00(num)) {
                                                        boolean z17 = C2A7.A0H(message);
                                                        enumC179518cBA00 = AbstractC179508cA.A00(zA01, z17);
                                                    }
                                                }
                                                Context context2 = (Context) AbstractC272018e.A09(c8w9.A00.A00.A00, 66026);
                                                C24750yX.A0G(context2, zA0Q ? 1 : 0);
                                                C1290065y c1290065yA00 = ((C179528cC) C28231Dh.A01(context2, 68319)).A00(enumC179518cBA00, EnumC179498c9.A03, z12, z3, z4, z5, z13);
                                                float f = c1290065yA00.A02;
                                                float f2 = c1290065yA00.A03;
                                                float f3 = c1290065yA00.A01;
                                                float f4 = c1290065yA00.A00;
                                                c127185yz = new C127185yz();
                                                c127185yz.A01(f, f2, f3, f4);
                                            }
                                            C8W7 c8w7A05 = A05(fbUserSession, c8w8, c127185yz, c2cdA00, c41681s6, imageAttachmentData, interfaceC187048r6, c8w2, c8w1, c181488gO, i5, false);
                                            if (c127185yz == null) {
                                                C195259Iy c195259IyA05 = C196849Pd.A05(c41681s6);
                                                C196849Pd c196849Pd = c195259IyA05.A01;
                                                c196849Pd.A00 = fbUserSession;
                                                c195259IyA05.A02.set(zA0Q ? 1 : 0);
                                                c196849Pd.A01 = c8w7A05.A2N();
                                                BitSet bitSet = c195259IyA05.A02;
                                                bitSet.set(0);
                                                c8w7A05 = c195259IyA05;
                                                C196849Pd c196849Pd2 = c195259IyA05.A01;
                                                c196849Pd2.A02 = interfaceC187048r6;
                                                bitSet.set(3);
                                                c196849Pd2.A03 = c181488gO;
                                                bitSet.set(2);
                                                c196849Pd2.A07 = z3;
                                                c196849Pd2.A08 = z4;
                                                c196849Pd2.A05 = z5;
                                                c196849Pd2.A06 = z13;
                                                c196849Pd2.A0A = false;
                                            }
                                            c8w7A05.A1s(AnonymousClass277.END, (i3 % i != i - (zA0Q ? 1 : 0) || (i3 == size - (zA0Q ? 1 : 0) && z12)) ? 0 : 1);
                                            c8w7A05.A1s(AnonymousClass277.BOTTOM, i3 / i == ((int) Math.ceil(((double) size) / ((double) i))) + (-1) ? 0 : 1);
                                            c8w7A05.A0Z(1.0f);
                                            c8w7A05.A0Y(1.0f);
                                            c1gbA2N = c8w7A05.A2N();
                                            C24750yX.A0C(c1gbA2N);
                                            if (!z9) {
                                                boolean z18 = c8w8.A04;
                                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320811845501797L)) {
                                                    imageAttachmentDataList = imageAttachmentData;
                                                }
                                                C178498aH c178498aHA05 = C178488aG.A05(c41681s6);
                                                c178498aHA05.A2P(fbUserSession);
                                                c178498aHA05.A2Q(c1gbA2N);
                                                c178498aHA05.A2S(c181488gO);
                                                C178488aG c178488aG = c178498aHA05.A01;
                                                c178488aG.A00 = imageAttachmentDataList;
                                                c178498aHA05.A2R(interfaceC22326Ajn);
                                                c178488aG.A04 = new AEA(imageAttachmentData, interfaceC22117Afz, 0);
                                                c178488aG.A06 = z18;
                                                c1gbA2N = c178498aHA05.A2N();
                                            }
                                        }
                                    }
                                    int i7 = size - (zA0Q ? 1 : 0);
                                    if (i3 != i7) {
                                        if (i3 / i == (((int) Math.ceil(size / i)) - 1) - (zA0Q ? 1 : 0) && !z12) {
                                            int i8 = i7 % i;
                                            int i9 = i - (zA0Q ? 1 : 0);
                                            if (i8 == i9 || i3 % i != i9) {
                                            }
                                        }
                                    }
                                    c8w9.A01.A00.get();
                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312513969722628L)) {
                                    }
                                    C8W7 c8w7A052 = A05(fbUserSession, c8w8, c127185yz, c2cdA00, c41681s6, imageAttachmentData, interfaceC187048r6, c8w2, c8w1, c181488gO, i5, false);
                                    if (c127185yz == null) {
                                    }
                                    if (i3 % i != i - (zA0Q ? 1 : 0)) {
                                        c8w7A052.A1s(AnonymousClass277.END, (i3 % i != i - (zA0Q ? 1 : 0) || (i3 == size - (zA0Q ? 1 : 0) && z12)) ? 0 : 1);
                                        c8w7A052.A1s(AnonymousClass277.BOTTOM, i3 / i == ((int) Math.ceil(((double) size) / ((double) i))) + (-1) ? 0 : 1);
                                        c8w7A052.A0Z(1.0f);
                                        c8w7A052.A0Y(1.0f);
                                        c1gbA2N = c8w7A052.A2N();
                                        C24750yX.A0C(c1gbA2N);
                                        if (!z9) {
                                        }
                                    }
                                }
                            } else {
                                z4 = true;
                                if (i3 != i - (zA0Q ? 1 : 0)) {
                                }
                                if (z7) {
                                }
                            }
                        } else {
                            z3 = true;
                            if (i3 != 0) {
                            }
                        }
                    }
                } else {
                    AE4 ae4 = new AE4(fbUserSession, c41681s6, imageAttachmentData, imageAttachmentDataList, interfaceC187048r6, interfaceC22326Ajn, interfaceC22117Afz, c181488gO, i5, z2, z8, z9);
                    if (z2) {
                        C9JY c9jyA05 = C196929Pl.A05(c41681s6);
                        C196929Pl c196929Pl = c9jyA05.A01;
                        c196929Pl.A00 = fbUserSession;
                        BitSet bitSet2 = c9jyA05.A02;
                        bitSet2.set(zA0Q ? 1 : 0);
                        c196929Pl.A04 = c181488gO;
                        bitSet2.set(2);
                        c196929Pl.A01 = imageAttachmentData;
                        c196929Pl.A02 = interfaceC187048r6;
                        bitSet2.set(3);
                        c196929Pl.A03 = ae4;
                        bitSet2.set(0);
                        c9jyA05.A0Z(1.0f);
                        c9jyA05.A0t((i3 % i == i - (zA0Q ? 1 : 0) || (i3 == size - (zA0Q ? 1 : 0) && z12)) ? 0 : 1);
                        c9jyA05.A0r(i3 / i == ((int) Math.ceil(((double) size) / ((double) i))) + (-1) ? 0 : 2);
                        c9jyA05.A0Y(1.0f);
                        c1gbA2N = c9jyA05.A2N();
                    } else {
                        C186908qo c186908qoA05 = C9Q3.A05(c41681s6);
                        c186908qoA05.A2P(fbUserSession);
                        c186908qoA05.A2R(c181488gO);
                        c186908qoA05.A2Q(ae4);
                        c186908qoA05.A0Z(1.0f);
                        c186908qoA05.A0t((i3 % i == i - (zA0Q ? 1 : 0) || (i3 == size - (zA0Q ? 1 : 0) && z12)) ? 0 : 1);
                        c186908qoA05.A0r(i3 / i == ((int) Math.ceil(((double) size) / ((double) i))) + (-1) ? 0 : 2);
                        c186908qoA05.A0Y(1.0f);
                        c1gbA2N = c186908qoA05.A2N();
                    }
                    C24750yX.A0F(c1gbA2N);
                }
                anonymousClass273A01.A2P(c1gbA2N);
                i3++;
            }
            c36485HVc = null;
            if (c8w3Arr != null) {
            }
            Message message2 = c181488gO.A03;
            C8W8 c8w82 = new C8W8(c36485HVc, c8w3, message2.A1f, z);
            C2CD c2cdA002 = c2a6.A00((ImageAttachmentData) listAsK.get(i3), message2);
            if (!z11) {
            }
            imageAttachmentDataList = new ImageAttachmentDataList(listAsK);
            imageAttachmentData = (ImageAttachmentData) listAsK.get(i3);
            boolean z122 = c181488gO.A0a;
            if (z8) {
                AE4 ae42 = new AE4(fbUserSession, c41681s6, imageAttachmentData, imageAttachmentDataList, interfaceC187048r6, interfaceC22326Ajn, interfaceC22117Afz, c181488gO, i5, z2, z8, z9);
                if (z2) {
                }
                C24750yX.A0F(c1gbA2N);
            } else {
                AE4 ae422 = new AE4(fbUserSession, c41681s6, imageAttachmentData, imageAttachmentDataList, interfaceC187048r6, interfaceC22326Ajn, interfaceC22117Afz, c181488gO, i5, z2, z8, z9);
                if (z2) {
                }
                C24750yX.A0F(c1gbA2N);
            }
            anonymousClass273A01.A2P(c1gbA2N);
            i3++;
        }
        if (anonymousClass273A01 != null && (i2 = size % i) > 0) {
            anonymousClass273A01.A1u(c181488gO.A0a ? AnonymousClass277.START : AnonymousClass277.END, (100.0f / i) * (i - i2));
        }
        c26uA01.A2O(anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), this.A06, this.A05, this.A04, Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), this.A07, this.A02, Boolean.valueOf(this.A0C), this.A03, Boolean.valueOf(this.A0D), this.A0F, this.A0E, this.A01};
    }
}
