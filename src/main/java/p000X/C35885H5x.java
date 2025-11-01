package p000X;

import android.graphics.Bitmap;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.util.List;
import java.util.Locale;

/* renamed from: X.H5x */
/* loaded from: classes7.dex */
public final class C35885H5x implements InterfaceC44470KxC {
    public final /* synthetic */ long A00;
    public final /* synthetic */ InterfaceC114275Yq A01;
    public final /* synthetic */ C142156ku A02;
    public final /* synthetic */ SendTamXMAMessageParams A03;
    public final /* synthetic */ Boolean A04;
    public final /* synthetic */ Long A05;
    public final /* synthetic */ Number A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ String A0F;
    public final /* synthetic */ String A0G;
    public final /* synthetic */ List A0H;

    public C35885H5x(InterfaceC114275Yq interfaceC114275Yq, C142156ku c142156ku, SendTamXMAMessageParams sendTamXMAMessageParams, Boolean bool, Long l, Number number, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, List list, long j) {
        this.A06 = number;
        this.A04 = bool;
        this.A03 = sendTamXMAMessageParams;
        this.A0A = str;
        this.A02 = c142156ku;
        this.A00 = j;
        this.A08 = str2;
        this.A0E = str3;
        this.A0D = str4;
        this.A0G = str5;
        this.A0F = str6;
        this.A09 = str7;
        this.A0C = str8;
        this.A0B = str9;
        this.A05 = l;
        this.A01 = interfaceC114275Yq;
        this.A07 = str10;
        this.A0H = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Bitmap bitmap, Bitmap bitmap2, Number number, String str, String str2) {
        Integer numValueOf;
        int width;
        Integer numValueOf2;
        String strA00;
        Integer numValueOf3;
        List list;
        int height;
        String str3;
        Boolean bool = this.A04;
        boolean z = true;
        String str4 = C24750yX.areEqual(bool, true) ? "" : this.A03.A0H;
        SendTamXMAMessageParams sendTamXMAMessageParams = this.A03;
        String lowerCase = sendTamXMAMessageParams.A0L;
        if (lowerCase == null && C24750yX.areEqual(bool, true) && (str3 = this.A0A) != null) {
            String host = C0C4.A04(str3).getHost();
            Locale locale = Locale.ROOT;
            lowerCase = host != null ? host.toLowerCase(locale) : str3.toLowerCase(locale);
            C24750yX.A0C(lowerCase);
        }
        int i = sendTamXMAMessageParams.A00;
        if (i == 2003) {
            width = 144;
        } else {
            z = false;
            if (bitmap == null) {
                numValueOf = null;
                numValueOf2 = null;
                C0M4 c0m4 = this.A02.A03.A00;
                C37781kC c37781kC = (C37781kC) c0m4.get();
                long j = this.A00;
                int i2 = sendTamXMAMessageParams.A01;
                String str5 = sendTamXMAMessageParams.A07;
                String str6 = sendTamXMAMessageParams.A09;
                Long l = sendTamXMAMessageParams.A05;
                String str7 = sendTamXMAMessageParams.A0F;
                String str8 = this.A08;
                String str9 = sendTamXMAMessageParams.A0E;
                String str10 = sendTamXMAMessageParams.A0D;
                String str11 = sendTamXMAMessageParams.A0B;
                String str12 = sendTamXMAMessageParams.A0C;
                String str13 = this.A0E;
                String str14 = this.A0D;
                String str15 = sendTamXMAMessageParams.A0I;
                Integer num = sendTamXMAMessageParams.A03;
                Integer num2 = sendTamXMAMessageParams.A04;
                boolean z2 = sendTamXMAMessageParams.A0N;
                String str16 = this.A0G;
                int iA00 = C34412GQc.A00(str16, z2);
                String strA01 = C34412GQc.A01(str16, this.A0F, z2);
                C37781kC c37781kC2 = (C37781kC) c0m4.get();
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                String strA002 = GM2.A00(compressFormat, bitmap, c37781kC2, 100);
                if (bitmap2 != null) {
                    strA00 = GM2.A00(compressFormat, bitmap2, (C37781kC) c0m4.get(), 100);
                    numValueOf3 = Integer.valueOf(bitmap2.getHeight());
                } else {
                    strA00 = null;
                    numValueOf3 = null;
                }
                Integer numValueOf4 = bitmap2 != null ? Integer.valueOf(bitmap2.getWidth()) : null;
                String str17 = this.A09;
                String str18 = this.A0C;
                String str19 = this.A0B;
                Long l2 = this.A05;
                InterfaceC114275Yq interfaceC114275Yq = this.A01;
                String str20 = this.A07;
                list = this.A0H;
                if (list == null || list.isEmpty()) {
                    list = null;
                }
                c37781kC.A03(null, interfaceC114275Yq, null, l, num, num2, numValueOf2, numValueOf, numValueOf3, numValueOf4, l2, number, str5, str6, str7, str8, str9, str10, str11, str12, null, null, null, null, str4, str13, str14, str15, lowerCase, strA01, strA002, str, strA00, str2, str17, str18, str19, str20, list, i2, i, iA00, j);
            }
            width = bitmap.getWidth();
        }
        numValueOf = Integer.valueOf(width);
        if (!z) {
            height = bitmap != null ? bitmap.getHeight() : 216;
            numValueOf2 = null;
            C0M4 c0m42 = this.A02.A03.A00;
            C37781kC c37781kC3 = (C37781kC) c0m42.get();
            long j2 = this.A00;
            int i22 = sendTamXMAMessageParams.A01;
            String str52 = sendTamXMAMessageParams.A07;
            String str62 = sendTamXMAMessageParams.A09;
            Long l3 = sendTamXMAMessageParams.A05;
            String str72 = sendTamXMAMessageParams.A0F;
            String str82 = this.A08;
            String str92 = sendTamXMAMessageParams.A0E;
            String str102 = sendTamXMAMessageParams.A0D;
            String str112 = sendTamXMAMessageParams.A0B;
            String str122 = sendTamXMAMessageParams.A0C;
            String str132 = this.A0E;
            String str142 = this.A0D;
            String str152 = sendTamXMAMessageParams.A0I;
            Integer num3 = sendTamXMAMessageParams.A03;
            Integer num22 = sendTamXMAMessageParams.A04;
            boolean z22 = sendTamXMAMessageParams.A0N;
            String str162 = this.A0G;
            int iA002 = C34412GQc.A00(str162, z22);
            String strA012 = C34412GQc.A01(str162, this.A0F, z22);
            C37781kC c37781kC22 = (C37781kC) c0m42.get();
            Bitmap.CompressFormat compressFormat2 = Bitmap.CompressFormat.JPEG;
            String strA0022 = GM2.A00(compressFormat2, bitmap, c37781kC22, 100);
            if (bitmap2 != null) {
            }
            if (bitmap2 != null) {
            }
            String str172 = this.A09;
            String str182 = this.A0C;
            String str192 = this.A0B;
            Long l22 = this.A05;
            InterfaceC114275Yq interfaceC114275Yq2 = this.A01;
            String str202 = this.A07;
            list = this.A0H;
            if (list == null) {
                list = null;
            }
            c37781kC3.A03(null, interfaceC114275Yq2, null, l3, num3, num22, numValueOf2, numValueOf, numValueOf3, numValueOf4, l22, number, str52, str62, str72, str82, str92, str102, str112, str122, null, null, null, null, str4, str132, str142, str152, lowerCase, strA012, strA0022, str, strA00, str2, str172, str182, str192, str202, list, i22, i, iA002, j2);
        }
        numValueOf2 = Integer.valueOf(height);
        C0M4 c0m422 = this.A02.A03.A00;
        C37781kC c37781kC32 = (C37781kC) c0m422.get();
        long j22 = this.A00;
        int i222 = sendTamXMAMessageParams.A01;
        String str522 = sendTamXMAMessageParams.A07;
        String str622 = sendTamXMAMessageParams.A09;
        Long l32 = sendTamXMAMessageParams.A05;
        String str722 = sendTamXMAMessageParams.A0F;
        String str822 = this.A08;
        String str922 = sendTamXMAMessageParams.A0E;
        String str1022 = sendTamXMAMessageParams.A0D;
        String str1122 = sendTamXMAMessageParams.A0B;
        String str1222 = sendTamXMAMessageParams.A0C;
        String str1322 = this.A0E;
        String str1422 = this.A0D;
        String str1522 = sendTamXMAMessageParams.A0I;
        Integer num32 = sendTamXMAMessageParams.A03;
        Integer num222 = sendTamXMAMessageParams.A04;
        boolean z222 = sendTamXMAMessageParams.A0N;
        String str1622 = this.A0G;
        int iA0022 = C34412GQc.A00(str1622, z222);
        String strA0122 = C34412GQc.A01(str1622, this.A0F, z222);
        C37781kC c37781kC222 = (C37781kC) c0m422.get();
        Bitmap.CompressFormat compressFormat22 = Bitmap.CompressFormat.JPEG;
        String strA00222 = GM2.A00(compressFormat22, bitmap, c37781kC222, 100);
        if (bitmap2 != null) {
        }
        if (bitmap2 != null) {
        }
        String str1722 = this.A09;
        String str1822 = this.A0C;
        String str1922 = this.A0B;
        Long l222 = this.A05;
        InterfaceC114275Yq interfaceC114275Yq22 = this.A01;
        String str2022 = this.A07;
        list = this.A0H;
        if (list == null) {
        }
        c37781kC32.A03(null, interfaceC114275Yq22, null, l32, num32, num222, numValueOf2, numValueOf, numValueOf3, numValueOf4, l222, number, str522, str622, str722, str822, str922, str1022, str1122, str1222, null, null, null, null, str4, str1322, str1422, str1522, lowerCase, strA0122, strA00222, str, strA00, str2, str1722, str1822, str1922, str2022, list, i222, i, iA0022, j22);
    }

    @Override // p000X.InterfaceC44470KxC
    public void BQH(Throwable th) {
        C18960nH.A0E("XmaMessageSendBinder", AnonymousClass001.A0Z(th, " Fail to fetch preview. ", AnonymousClass001.A0k()));
        C2D2 c2d2A03 = ((C4KU) C273418w.A0D(this.A02.A07)).A03(1, 1);
        try {
            BR1(C24750yX.A07(c2d2A03.A09()), C24750yX.A07("image/jpeg"));
            c2d2A03.close();
        } catch (Throwable th2) {
            C2D2.A04(c2d2A03);
            throw th2;
        }
    }

    @Override // p000X.InterfaceC44470KxC
    public void BR1(List list, List list2) {
        String strA0w;
        C24750yX.A0G(list2, 1);
        if (list2.isEmpty() || (strA0w = C18N.A0w(list2, 0)) == null) {
            strA0w = "image/jpeg";
        }
        A00(list.isEmpty() ? null : (Bitmap) list.get(0), list.size() > 1 ? (Bitmap) list.get(1) : null, this.A06, strA0w, list2.size() > 1 ? C18N.A0w(list2, 1) : null);
    }
}
