package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Map;

/* renamed from: X.8XP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XP extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public Drawable A01;

    @Comparable(type = 13)
    public Drawable A02;

    @Comparable(type = 13)
    public Drawable A03;

    @Comparable(type = 13)
    public C4EB A04;

    @Comparable(type = 13)
    public C53G A05;

    @Comparable(type = 13)
    public InterfaceC162197iL A06;

    @Comparable(type = 13)
    public ImageAttachmentData A07;

    @Comparable(type = 13)
    public ThreadKey A08;

    @Comparable(type = 13)
    public C8W1 A09;

    @Comparable(type = 13)
    public C177818Xc A0A;

    @Comparable(type = 13)
    public C177798Xa A0B;

    @Comparable(type = 13)
    public C8XZ A0C;

    @Comparable(type = 13)
    public C177808Xb A0D;

    @Comparable(type = 13)
    public MigColorScheme A0E;

    @Comparable(type = 13)
    public ListenableFuture A0F;

    @Comparable(type = 13)
    public ListenableFuture A0G;

    @Comparable(type = 13)
    public Map A0H;

    @Comparable(type = 3)
    public boolean A0I;

    @Comparable(type = 3)
    public boolean A0J;

    @Comparable(type = 3)
    public boolean A0K;

    @Comparable(type = 3)
    public boolean A0L;

    /* JADX WARN: Removed duplicated region for block: B:103:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014c A[LOOP:0: B:70:0x0146->B:72:0x014c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    @Override // p000X.AbstractC64162vT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(C52122Sr c52122Sr) {
        boolean z;
        C2CD c2cd;
        boolean z2;
        C09U c09uA00;
        int iOrdinal;
        Object obj;
        C1287464t c1287464t;
        Object obj2;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i != 0) {
            if (i == 1) {
                c1287464t = new C1287464t();
                C53G c53gA0E = this.A05;
                c1287464t.A00 = c53gA0E;
                Drawable drawable = (Drawable) objArr[0];
                if (c53gA0E == null) {
                    c53gA0E = AbstractC165607oQ.A0E();
                }
                c53gA0E.A08(drawable, InterfaceC84623wX.A01);
                c1287464t.A00 = c53gA0E;
                this.A02 = drawable;
            } else {
                if (i != 2) {
                    if (i == 3) {
                        this.A0L = AbstractC165617oR.A1b(objArr, 0);
                        return;
                    }
                    switch (i) {
                        case Integer.MIN_VALUE:
                            obj2 = objArr[0];
                            this.A05 = (C53G) obj2;
                            break;
                        case Process.WAIT_RESULT_STOPPED /* -2147483647 */:
                            this.A0F = (ListenableFuture) objArr[0];
                            break;
                        case Process.WAIT_RESULT_RUNNING /* -2147483646 */:
                            this.A0G = (ListenableFuture) objArr[0];
                            break;
                        case -2147483645:
                            this.A06 = (InterfaceC162197iL) objArr[0];
                            break;
                        case -2147483644:
                            this.A0E = (MigColorScheme) objArr[0];
                            break;
                        case -2147483643:
                            this.A0I = AbstractC165617oR.A1b(objArr, 0);
                            break;
                        case -2147483642:
                            this.A07 = (ImageAttachmentData) objArr[0];
                            break;
                        case -2147483641:
                            this.A09 = (C8W1) objArr[0];
                            break;
                        case -2147483640:
                            obj = objArr[0];
                            break;
                        case -2147483639:
                            this.A08 = (ThreadKey) objArr[0];
                            break;
                        case -2147483638:
                            this.A01 = (Drawable) objArr[0];
                            break;
                        case -2147483637:
                            this.A02 = (Drawable) objArr[0];
                            break;
                        case -2147483636:
                            this.A0J = AbstractC165617oR.A1b(objArr, 0);
                            break;
                        case -2147483635:
                            this.A0K = AbstractC165617oR.A1b(objArr, 0);
                            break;
                    }
                    return;
                }
                c1287464t = new C1287464t();
                C53G c53gA0E2 = this.A05;
                c1287464t.A00 = c53gA0E2;
                Drawable drawable2 = (Drawable) objArr[0];
                if (c53gA0E2 == null) {
                    c53gA0E2 = AbstractC165607oQ.A0E();
                }
                c53gA0E2.A06(drawable2);
                c1287464t.A00 = c53gA0E2;
                this.A01 = drawable2;
            }
            obj2 = c1287464t.A00;
            this.A05 = (C53G) obj2;
            return;
        }
        C177818Xc c177818Xc = this.A0A;
        ImageAttachmentData imageAttachmentData = this.A07;
        Boolean boolValueOf = Boolean.valueOf(this.A0J);
        C8W1 c8w1 = this.A09;
        C53G c53g = this.A05;
        ThreadKey threadKey = this.A08;
        Map map = this.A0H;
        boolean zA1b = AbstractC165617oR.A1b(objArr, 0);
        C177848Xf c177848Xf = (C177848Xf) objArr[1];
        AbstractC201269gn abstractC201269gn = (AbstractC201269gn) objArr[2];
        AbstractC201269gn abstractC201269gn2 = (AbstractC201269gn) objArr[3];
        AbstractC201269gn abstractC201269gn3 = (AbstractC201269gn) objArr[4];
        C8XX c8xx = (C8XX) objArr[5];
        C8W8 c8w8 = (C8W8) objArr[6];
        C2CD c2cd2 = (C2CD) objArr[7];
        boolean zA1b2 = AbstractC165617oR.A1b(objArr, 8);
        AbstractC93744aC.A1L(c177848Xf, 9, abstractC201269gn);
        C24750yX.A0G(abstractC201269gn2, 11);
        C24750yX.A0G(c8xx, 13);
        boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
        if (c8w1 == null || (iOrdinal = c8w1.ordinal()) == -1 || iOrdinal == 5) {
            z = true;
            if (!zA1b2) {
                c177848Xf = abstractC201269gn.A01(c177848Xf);
            } else if (abstractC201269gn3 != null && z) {
                c177848Xf = abstractC201269gn3.A01(c177848Xf);
            } else if (zBooleanValue && c8w1 != C8W1.REVEALED) {
                c177848Xf = abstractC201269gn2.A01(c177848Xf);
            } else if (c8w1 != C8W1.REVEALED) {
                C8XW c8xw = c8xx.A00.A00;
                int[] iArr = c8xw.A01;
                if (iArr == null) {
                    int i2 = c8xw.A00;
                    if (i2 == -1) {
                        i2 = 0;
                        c8xw.A00 = 0;
                    }
                    iArr = new int[i2];
                    c8xw.A01 = iArr;
                }
                int length = iArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    int length2 = c177848Xf.A01.length;
                    C2CD[] c2cdArr = new C2CD[length2];
                    for (int i4 = 0; i4 < length2; i4++) {
                        C18N.A19();
                        C1YE c1ye = c8xw.A02;
                        c1ye.A05("messaging.threadview.imagerequest.ImageRequestTransformerInterfaceSpec", "transformRequest");
                        c1ye.A00();
                        c2cdArr[i4] = null;
                    }
                    if (c177848Xf.A00 != null) {
                        C18N.A19();
                        C1YE c1ye2 = c8xw.A02;
                        c1ye2.A05("messaging.threadview.imagerequest.ImageRequestTransformerInterfaceSpec", "transformRequest");
                        c2cd = null;
                        c1ye2.A00();
                    } else {
                        c2cd = null;
                    }
                    c177848Xf = new C177848Xf(c2cd, c2cdArr);
                }
            }
            if (c177818Xc != null) {
                c177818Xc.A03 = zA1b;
                c177818Xc.A01 = c177848Xf;
                c177818Xc.A02 = zBooleanValue;
            }
            if (c2cd2 != null || c8w8 == null) {
                z2 = false;
                ImmutableList.Builder builder = ImmutableList.builder();
                c09uA00 = C09T.A00(c177848Xf.A01);
                while (c09uA00.hasNext()) {
                    builder.add((Object) C53Y.A01((C2CD) c09uA00.next()));
                }
                InterfaceC162197iL[] interfaceC162197iLArr = (InterfaceC162197iL[]) C1C4.A01(builder).toArray(new InterfaceC162197iL[0]);
                InterfaceC162197iL[] interfaceC162197iLArr2 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr, interfaceC162197iLArr.length);
                C24750yX.A0G(interfaceC162197iLArr2, 0);
                AnonymousClass541 anonymousClass541 = new AnonymousClass541(interfaceC162197iLArr2);
                if (!z2) {
                    c2cd2 = c177848Xf.A00;
                }
                C1076953w c1076953wA04 = C5LL.A04(C53Y.A01(c2cd2), anonymousClass541, map);
                this.A0A = c177818Xc;
                this.A07 = imageAttachmentData;
                this.A0J = boolValueOf.booleanValue();
                this.A09 = c8w1;
                this.A05 = c53g;
                this.A06 = c1076953wA04;
                this.A08 = threadKey;
                obj = map;
            } else {
                z2 = true;
                if (!c8w8.A04) {
                }
                ImmutableList.Builder builder2 = ImmutableList.builder();
                c09uA00 = C09T.A00(c177848Xf.A01);
                while (c09uA00.hasNext()) {
                }
                InterfaceC162197iL[] interfaceC162197iLArr3 = (InterfaceC162197iL[]) C1C4.A01(builder2).toArray(new InterfaceC162197iL[0]);
                InterfaceC162197iL[] interfaceC162197iLArr22 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr3, interfaceC162197iLArr3.length);
                C24750yX.A0G(interfaceC162197iLArr22, 0);
                AnonymousClass541 anonymousClass5412 = new AnonymousClass541(interfaceC162197iLArr22);
                if (!z2) {
                }
                C1076953w c1076953wA042 = C5LL.A04(C53Y.A01(c2cd2), anonymousClass5412, map);
                this.A0A = c177818Xc;
                this.A07 = imageAttachmentData;
                this.A0J = boolValueOf.booleanValue();
                this.A09 = c8w1;
                this.A05 = c53g;
                this.A06 = c1076953wA042;
                this.A08 = threadKey;
                obj = map;
            }
        } else {
            z = false;
            if (iOrdinal == 0) {
            }
            if (!zA1b2) {
            }
            if (c177818Xc != null) {
            }
            if (c2cd2 != null) {
                z2 = false;
                ImmutableList.Builder builder22 = ImmutableList.builder();
                c09uA00 = C09T.A00(c177848Xf.A01);
                while (c09uA00.hasNext()) {
                }
                InterfaceC162197iL[] interfaceC162197iLArr32 = (InterfaceC162197iL[]) C1C4.A01(builder22).toArray(new InterfaceC162197iL[0]);
                InterfaceC162197iL[] interfaceC162197iLArr222 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr32, interfaceC162197iLArr32.length);
                C24750yX.A0G(interfaceC162197iLArr222, 0);
                AnonymousClass541 anonymousClass54122 = new AnonymousClass541(interfaceC162197iLArr222);
                if (!z2) {
                }
                C1076953w c1076953wA0422 = C5LL.A04(C53Y.A01(c2cd2), anonymousClass54122, map);
                this.A0A = c177818Xc;
                this.A07 = imageAttachmentData;
                this.A0J = boolValueOf.booleanValue();
                this.A09 = c8w1;
                this.A05 = c53g;
                this.A06 = c1076953wA0422;
                this.A08 = threadKey;
                obj = map;
            }
        }
        this.A0H = (Map) obj;
    }
}
