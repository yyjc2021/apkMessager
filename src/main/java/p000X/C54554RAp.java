package p000X;

import android.content.Context;
import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* renamed from: X.RAp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54554RAp implements InterfaceC56077RvR {
    public Context A00;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a7 A[PHI: r18 r19 r20 r38
      0x02a7: PHI (r18v2 int) = (r18v1 int), (r18v5 int) binds: [B:136:0x02a3, B:65:0x018e] A[DONT_GENERATE, DONT_INLINE]
      0x02a7: PHI (r19v2 int) = (r19v1 int), (r19v5 int) binds: [B:136:0x02a3, B:65:0x018e] A[DONT_GENERATE, DONT_INLINE]
      0x02a7: PHI (r20v2 int) = (r20v1 int), (r20v5 int) binds: [B:136:0x02a3, B:65:0x018e] A[DONT_GENERATE, DONT_INLINE]
      0x02a7: PHI (r38v1 int) = (r38v0 int), (r38v4 int) binds: [B:136:0x02a3, B:65:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C53733QZw A00(C6LV c6lv, long j) {
        AbstractC62992t9 settableFuture;
        ListenableFuture settableFuture2;
        AbstractC62992t9 settableFuture3;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j2;
        String str;
        boolean z;
        String string;
        String strA01;
        String str2;
        String str3;
        String str4;
        String str5;
        C6OY c6oy;
        C6OY c6oy2;
        PcM pcM;
        PcN pcN;
        C133286Oe c133286Oe;
        String str6;
        String str7;
        Context context = this.A00;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        AbstractC116205dI.A01(c6lv);
        InterfaceC111315Jt interfaceC111315Jt = InterfaceC111315Jt.A00;
        AbstractC116205dI.A04(applicationContext, "Context must be provided if MediaSource.Factory is not set.");
        RIH rih = new RIH();
        synchronized (rih) {
            rih.A02 = 6;
        }
        RH7 rh7 = new RH7(applicationContext);
        RHT rht = new RHT();
        rht.A05 = rh7;
        C54692RIq c54692RIq = new C54692RIq();
        rht.A08 = c54692RIq;
        C52703Prv c52703Prv = new C52703Prv();
        c52703Prv.A04 = rih;
        c52703Prv.A05 = c54692RIq;
        HashMap mapA0w = AnonymousClass001.A0w();
        c52703Prv.A07 = mapA0w;
        c52703Prv.A06 = AnonymousClass001.A0w();
        c52703Prv.A08 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rht.A06 = c52703Prv;
        if (rh7 != c52703Prv.A01) {
            c52703Prv.A01 = rh7;
            mapA0w.clear();
            c52703Prv.A06.clear();
        }
        rht.A04 = -9223372036854775807L;
        rht.A03 = -9223372036854775807L;
        rht.A02 = -9223372036854775807L;
        rht.A01 = -3.4028235E38f;
        rht.A00 = -3.4028235E38f;
        rht.A09 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C54716RJx c54716RJx = new C54716RJx();
        c54716RJx.A00 = c6lv;
        c54716RJx.A04 = rht;
        c54716RJx.A01 = interfaceC111315Jt;
        Object objA0S = AnonymousClass001.A0S();
        c54716RJx.A05 = objA0S;
        c54716RJx.A06 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (objA0S) {
            if (c54716RJx.A07) {
                settableFuture = AbstractC165617oR.A0h(AnonymousClass001.A0P("Retriever is released."));
            } else {
                C54716RJx.A00(c54716RJx);
                settableFuture = new SettableFuture();
                c54716RJx.A06.add(settableFuture);
                SettableFuture settableFuture4 = c54716RJx.A02;
                AbstractC116205dI.A01(settableFuture4);
                C1E6.A0D(new REE(settableFuture, c54716RJx, 6), settableFuture4);
            }
        }
        synchronized (c54716RJx.A05) {
            if (c54716RJx.A07) {
                settableFuture3 = AbstractC165617oR.A0h(AnonymousClass001.A0P("Retriever is released."));
            } else {
                synchronized (c54716RJx.A05) {
                    if (c54716RJx.A07) {
                        settableFuture2 = AbstractC165617oR.A0h(AnonymousClass001.A0P("Retriever is released."));
                    } else {
                        C54716RJx.A00(c54716RJx);
                        settableFuture2 = new SettableFuture();
                        c54716RJx.A06.add(settableFuture2);
                        SettableFuture settableFuture5 = c54716RJx.A02;
                        AbstractC116205dI.A01(settableFuture5);
                        C1E6.A0D(new REE(settableFuture2, c54716RJx, 7), settableFuture5);
                    }
                }
                settableFuture3 = new SettableFuture();
                c54716RJx.A06.add(settableFuture3);
                C1E6.A0D(new REE(settableFuture3, c54716RJx, 8), settableFuture2);
            }
        }
        Object obj = settableFuture.get();
        C24750yX.A0C(obj);
        C53748QaF c53748QaF = (C53748QaF) obj;
        long jA07 = AbstractC93734aB.A07(AnonymousClass001.A07(settableFuture3.get()));
        int i6 = c53748QaF.A01;
        C132756Mc c132756Mc = null;
        C132756Mc c132756Mc2 = null;
        for (int i7 = 0; i7 < i6; i7++) {
            C6M3 c6m3 = (C6M3) c53748QaF.A02.get(i7);
            C24750yX.A0C(c6m3);
            C132756Mc c132756Mc3 = c6m3.A04[0];
            C24750yX.A0C(c132756Mc3);
            if (c132756Mc == null && c6m3.A02 == 2 && (str7 = c132756Mc3.A0b) != null && AbstractC18130li.A0V(str7, "video", false)) {
                c132756Mc = c132756Mc3;
            }
            if (c132756Mc2 == null && c6m3.A02 == 1 && (str6 = c132756Mc3.A0b) != null && AbstractC18130li.A0V(str6, "audio", false)) {
                c132756Mc2 = c132756Mc3;
            }
        }
        if (c132756Mc != null) {
            i = c132756Mc.A0Q;
            i2 = c132756Mc.A0D;
            i3 = c132756Mc.A0K;
            i4 = 3;
            C133286Oe c133286Oe2 = c132756Mc.A0S;
            if (c133286Oe2 != null) {
                int i8 = c133286Oe2.A04;
                if (i8 >= 0) {
                    i4 = i8;
                }
            }
            c133286Oe = c132756Mc.A0S;
            if (c133286Oe != null) {
                i5 = 1;
                if (c132756Mc == null) {
                    j2 = -1;
                }
                int i9 = c132756Mc2 != null ? c132756Mc2.A05 : 0;
                String str8 = c132756Mc != null ? c132756Mc.A0b : null;
                if (c132756Mc2 != null) {
                    str = c132756Mc2.A0b;
                    z = true;
                } else {
                    str = null;
                    z = false;
                }
                if (c132756Mc != null && (c6oy2 = c132756Mc.A0U) != null) {
                    InterfaceC164057lV[] interfaceC164057lVArr = c6oy2.A01;
                    strA01 = null;
                    string = null;
                    str3 = null;
                    str2 = null;
                    str4 = null;
                    str5 = null;
                    for (InterfaceC164057lV interfaceC164057lV : interfaceC164057lVArr) {
                        if (interfaceC164057lV instanceof C54197QyB) {
                            C54197QyB c54197QyB = (C54197QyB) interfaceC164057lV;
                            float f = c54197QyB.A00;
                            float f2 = c54197QyB.A01;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append(f);
                            sbA0k.append(',');
                            sbA0k.append(f2);
                            string = sbA0k.toString();
                        } else if (interfaceC164057lV instanceof C54202QyG) {
                            strA01 = A01((C54202QyG) interfaceC164057lV);
                        } else if (interfaceC164057lV instanceof C54208QyM) {
                            C54208QyM c54208QyM = (C54208QyM) interfaceC164057lV;
                            String str9 = c54208QyM.A02;
                            byte[] bArr = c54208QyM.A03;
                            if (c54208QyM.A01 == 1) {
                                switch (str9.hashCode()) {
                                    case -1724546052:
                                        if (str9.equals("description")) {
                                            str5 = new String(bArr, AnonymousClass062.A05);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -599342816:
                                        if (str9.equals("composer")) {
                                            str4 = new String(bArr, AnonymousClass062.A05);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 950398559:
                                        if (str9.equals("comment")) {
                                            str3 = new String(bArr, AnonymousClass062.A05);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1522889671:
                                        if (str9.equals("copyright")) {
                                            str2 = new String(bArr, AnonymousClass062.A05);
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                        } else if (interfaceC164057lV instanceof AbstractC54207QyL) {
                            String str10 = ((AbstractC54207QyL) interfaceC164057lV).A00;
                            int iHashCode = str10.hashCode();
                            if (iHashCode != 2074380) {
                                if (iHashCode == 2569357 && str10.equals("TCOM") && str4 == null) {
                                    str4 = (!(interfaceC164057lV instanceof PcN) || (pcN = (PcN) interfaceC164057lV) == null) ? null : pcN.A02;
                                }
                            } else if (str10.equals("COMM") && str3 == null) {
                                str3 = (!(interfaceC164057lV instanceof PcM) || (pcM = (PcM) interfaceC164057lV) == null) ? null : pcM.A02;
                            }
                        }
                    }
                    if (strA01 == null) {
                    }
                    return new C53733QZw(null, str2, null, str3, string, strA01, str8, str, str4, str5, "VIDEO", null, C18170lm.A00, i, i2, i3, i4, i5, i9, jA07, j2, j, z);
                }
                string = null;
                strA01 = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                if (c132756Mc2 != null && (c6oy = c132756Mc2.A0U) != null) {
                    for (InterfaceC164057lV interfaceC164057lV2 : c6oy.A01) {
                        if (interfaceC164057lV2 instanceof C54202QyG) {
                            strA01 = A01((C54202QyG) interfaceC164057lV2);
                        }
                    }
                }
                return new C53733QZw(null, str2, null, str3, string, strA01, str8, str, str4, str5, "VIDEO", null, C18170lm.A00, i, i2, i3, i4, i5, i9, jA07, j2, j, z);
            }
            i5 = c133286Oe.A03;
            if (i5 < 0) {
                i5 = 1;
            }
            j2 = c132756Mc.A05;
            if (c132756Mc2 != null) {
            }
            if (c132756Mc != null) {
            }
            if (c132756Mc2 != null) {
            }
            if (c132756Mc != null) {
                string = null;
                strA01 = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                if (c132756Mc2 != null) {
                    while (i < r6) {
                    }
                }
            }
            return new C53733QZw(null, str2, null, str3, string, strA01, str8, str, str4, str5, "VIDEO", null, C18170lm.A00, i, i2, i3, i4, i5, i9, jA07, j2, j, z);
        }
        i = 0;
        i2 = 0;
        i3 = 0;
        i4 = 3;
        if (c132756Mc != null) {
            c133286Oe = c132756Mc.A0S;
            if (c133286Oe != null) {
            }
            j2 = c132756Mc.A05;
        }
        if (c132756Mc2 != null) {
        }
        if (c132756Mc != null) {
        }
        if (c132756Mc2 != null) {
        }
        if (c132756Mc != null) {
        }
        return new C53733QZw(null, str2, null, str3, string, strA01, str8, str, str4, str5, "VIDEO", null, C18170lm.A00, i, i2, i3, i4, i5, i9, jA07, j2, j, z);
    }

    private final String A01(C54202QyG c54202QyG) {
        C24750yX.A0G(c54202QyG, 0);
        long j = c54202QyG.A00;
        if (j < 0) {
            j = c54202QyG.A01;
            if (j < 0) {
                return null;
            }
        }
        Long lValueOf = Long.valueOf(j);
        if (lValueOf == null) {
            return null;
        }
        long jLongValue = lValueOf.longValue() - 2082844800;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date(jLongValue * 1000));
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT2(Uri uri) {
        String path;
        C24750yX.A0G(uri, 0);
        try {
            C6LV c6lv = C6LV.A08;
            C6LX c6lx = new C6LX();
            c6lx.A01 = uri;
            return A00(c6lx.A00(), uri.getPath() != null ? AbstractC50864Ofz.A0N(uri.getPath()) : 0L);
        } catch (Exception e) {
            if (uri.getPath() == null) {
                throw AbstractC50865Og0.A0e(uri, "Exception in extractMediaMetadata invalid path, uri is: ", AnonymousClass001.A0k());
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Exception in extractMediaMetadata isFileExists: ");
            AbstractC50865Og0.A1K(uri, sbA0k, AnonymousClass001.A1V(uri.getPath()));
            sbA0k.append(AbstractC50864Ofz.A0N(uri.getPath()));
            String strA0Z = AnonymousClass001.A0Z(uri, " file uri is: ", sbA0k);
            if (AbstractC50864Ofz.A0N(uri.getPath()) == 576 && (path = uri.getPath()) != null && AbstractC18130li.A0V(path, "tts_audio", false)) {
                try {
                    byte[] bArr = new byte[32];
                    new FileInputStream(AnonymousClass001.A0G(uri.getPath())).read(bArr, 0, 32);
                    strA0Z = AbstractC10760Rg.A0k(strA0Z, " file contents: ", AbstractC54086QoK.A05(bArr));
                } catch (Exception e2) {
                    strA0Z = AbstractC10760Rg.A0k(strA0Z, " failed to read file contents: ", e2.getMessage());
                }
            }
            throw new IOException(strA0Z, e);
        }
    }

    @Override // p000X.InterfaceC56077RvR
    public C53733QZw AT3(URL url) throws IOException {
        C24750yX.A0G(url, 0);
        try {
            String string = url.toString();
            C6LV c6lv = C6LV.A08;
            C6LX c6lx = new C6LX();
            c6lx.A01 = string == null ? null : Uri.parse(string);
            return A00(c6lx.A00(), -1L);
        } catch (Exception e) {
            throw new IOException("Exception in extractMediaMetadataUrl", e);
        }
    }
}
