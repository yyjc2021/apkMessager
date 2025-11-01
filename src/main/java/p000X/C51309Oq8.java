package p000X;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import org.apache.http.client.HttpResponseException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oq8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51309Oq8 {
    public long A00;
    public InterfaceC56120RwL A02;
    public URI A03;
    public boolean A04;
    public final InterfaceC55795Rpp A05;
    public final C51316OqH A06;
    public final C44926LCt A07;
    public final C51322Oqa A08;
    public final C104044tm A09;
    public volatile C7N4 A0B;
    public volatile boolean A0C;
    public volatile C51323Oqb A0D;
    public volatile C51318OqN A0E;
    public final Object A0A = AnonymousClass001.A0S();
    public long A01 = -1;

    public C51309Oq8(C51316OqH c51316OqH, C44926LCt c44926LCt, InterfaceC56120RwL interfaceC56120RwL, C104044tm c104044tm) {
        URI uri;
        this.A07 = c44926LCt;
        this.A06 = c51316OqH;
        this.A02 = interfaceC56120RwL;
        this.A09 = c104044tm;
        this.A05 = c51316OqH.A04;
        String strA0Z = c51316OqH.A0B;
        strA0Z = (strA0Z == null || strA0Z.length() == 0) ? AbstractC10760Rg.A0Z("rupload.", "facebook.com") : strA0Z;
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.encodedAuthority(strA0Z);
        String str = c51316OqH.A09;
        builder.appendPath(str == null ? c51316OqH.A03.uriPathElement : str);
        String str2 = c51316OqH.A0A;
        builder.appendPath(str2 == null ? c44926LCt.A03 : str2);
        String str3 = c51316OqH.A0C;
        if (str3 != null) {
            builder.appendPath(str3);
        }
        String str4 = c51316OqH.A0D;
        if (str4 != null && str4.length() != 0) {
            builder.appendQueryParameter("target", str4);
        }
        if (c51316OqH.A0F.containsKey("Stream-Id")) {
            builder.appendQueryParameter("segmented", "true");
            builder.appendQueryParameter("phase", "transfer");
        }
        try {
            uri = new URI(AbstractC44811L6q.A0U(builder));
        } catch (URISyntaxException unused) {
            uri = null;
        }
        this.A03 = uri;
        this.A0B = null;
        this.A00 = 0L;
        this.A08 = new C51322Oqa();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040 A[Catch: Exception -> 0x0095, TryCatch #1 {Exception -> 0x0095, blocks: (B:4:0x0006, B:6:0x000c, B:8:0x0012, B:10:0x0024, B:11:0x0028, B:13:0x002e, B:15:0x0034, B:16:0x0038, B:18:0x0040, B:20:0x0046, B:21:0x004c, B:23:0x0054, B:33:0x007f, B:36:0x008d, B:24:0x0058, B:26:0x0060, B:28:0x0070, B:29:0x0074, B:35:0x0089, B:37:0x008e, B:38:0x0093, B:19:0x0043), top: B:43:0x0006, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A00(Exception exc) {
        List listA0t;
        String[] strArrA1b;
        if (exc instanceof HttpResponseException) {
            try {
                String message = exc.getMessage();
                if (message != null && message.length() != 0) {
                    List listA04 = AbstractC22352AkD.A0y("\\n").A04(message, 0);
                    if (listA04.isEmpty()) {
                        listA0t = C17700kr.A00;
                        strArrA1b = C18N.A1b(listA0t, 0);
                        if (strArrA1b.length >= 2) {
                        }
                    } else {
                        ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA04);
                        while (listIteratorA0z.hasPrevious()) {
                            if (C18P.A09(listIteratorA0z) != 0) {
                                listA0t = C18P.A0t(listA04, listIteratorA0z);
                                break;
                            }
                        }
                        listA0t = C17700kr.A00;
                        strArrA1b = C18N.A1b(listA0t, 0);
                        if (strArrA1b.length >= 2) {
                            String str = strArrA1b[1];
                            try {
                                AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str);
                                long jA16 = -1;
                                try {
                                    if (abstractC78133k5A00.A19() != EnumC39391nP.A06) {
                                        abstractC78133k5A00.A2B();
                                    } else {
                                        while (abstractC78133k5A00.A22() != EnumC39391nP.A02) {
                                            if (ECE.A00(52).equals(AbstractC44810L6p.A0q(abstractC78133k5A00))) {
                                                jA16 = abstractC78133k5A00.A16();
                                            }
                                            abstractC78133k5A00.A2B();
                                        }
                                        if (jA16 >= 0) {
                                            return jA16;
                                        }
                                    }
                                    C24750yX.A0G(str, 1);
                                    throw new C52297PkB(str);
                                } catch (Exception e) {
                                    throw AbstractC871143l.A01(e);
                                }
                            } catch (IOException unused) {
                                throw new C52297PkB();
                            }
                        }
                    }
                }
                return -1L;
            } catch (Exception unused2) {
            }
        }
        return -1L;
    }

    public static final void A01(EnumC52156Pdg enumC52156Pdg, C51309Oq8 c51309Oq8, Exception exc, String str, Map map, int i, long j, boolean z) {
        File file;
        long j2 = j;
        InterfaceC56120RwL interfaceC56120RwL = c51309Oq8.A02;
        interfaceC56120RwL.C4J(exc, str, enumC52156Pdg.name(), map, i, j2, z);
        c51309Oq8.A02(enumC52156Pdg, exc, z);
        if (z) {
            C51316OqH c51316OqH = c51309Oq8.A06;
            OqJ oqJ = c51316OqH.A08;
            int i2 = oqJ.A01;
            oqJ.A01 = i2 + 1;
            OqK oqK = oqJ.A02;
            if (i2 < oqK.A01 && (file = c51309Oq8.A07.A01) != null && file.exists()) {
                try {
                    if (c51316OqH.A00) {
                        Uri.Builder builder = new Uri.Builder();
                        builder.scheme("https");
                        builder.encodedAuthority(AbstractC10760Rg.A0Z("rupload.", "facebook.com"));
                        URI uri = c51309Oq8.A03;
                        if (uri == null) {
                            throw AnonymousClass001.A0O();
                        }
                        builder.appendEncodedPath(AbstractC156047Tq.A00(uri));
                        c51309Oq8.A03 = new URI(AbstractC44811L6q.A0U(builder));
                        c51316OqH.A00 = false;
                    }
                } catch (URISyntaxException e) {
                    e.printStackTrace();
                }
                if (j2 < 0) {
                    int i3 = oqJ.A00;
                    oqJ.A00 = Math.min(i3 << 1, oqK.A00);
                    j2 = i3;
                }
                try {
                    if (c51309Oq8.A05 != null) {
                        Object obj = c51309Oq8.A0A;
                        synchronized (obj) {
                            obj.wait(j2);
                            if (c51309Oq8.A04) {
                                A03(c51309Oq8);
                                interfaceC56120RwL.BtI();
                                return;
                            }
                        }
                    } else {
                        Thread.sleep(j2);
                    }
                } catch (InterruptedException unused) {
                    AnonymousClass001.A16();
                }
                if (c51316OqH.A0H) {
                    A04(c51309Oq8);
                    return;
                } else {
                    A05(c51309Oq8, 0L, c51316OqH.A02.A01);
                    return;
                }
            }
        }
        interfaceC56120RwL.C4V(new C52312PkR(enumC52156Pdg, exc, str, map, i, c51309Oq8.A00, false, z));
        A03(c51309Oq8);
    }

    private final void A02(EnumC52156Pdg enumC52156Pdg, Exception exc, boolean z) throws JSONException {
        C51316OqH c51316OqH = this.A06;
        C53461QIk c53461QIk = c51316OqH.A07;
        if (c53461QIk != null) {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            try {
                jSONObjectA15.put("mBytesUploaded", this.A00);
                jSONObjectA15.put("method", enumC52156Pdg.name());
                jSONObjectA15.put("retryCount", c51316OqH.A08.A01);
                if (exc != null) {
                    jSONObjectA15.put("exception", exc.getMessage());
                    jSONObjectA15.put("isRetriable", z);
                }
            } catch (JSONException unused) {
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            AbstractC93744aC.A1M(jSONObjectA15, "debug", mapA0w);
            HashMap mapA0w2 = AnonymousClass001.A0w();
            mapA0w2.putAll(c53461QIk.A02);
            mapA0w2.putAll(mapA0w);
            c53461QIk.A01.logEvent("media_upload_debug_info", mapA0w2);
        }
    }

    public static final void A03(C51309Oq8 c51309Oq8) {
        InterfaceC55795Rpp interfaceC55795Rpp;
        if (c51309Oq8.A0C && (interfaceC55795Rpp = c51309Oq8.A05) != null) {
            interfaceC55795Rpp.remove();
            c51309Oq8.A0C = false;
        }
        c51309Oq8.A0B = null;
        c51309Oq8.A0D = null;
        c51309Oq8.A0E = null;
    }

    public static final void A04(C51309Oq8 c51309Oq8) throws JSONException {
        EnumC52156Pdg enumC52156Pdg = EnumC52156Pdg.A02;
        C51316OqH c51316OqH = c51309Oq8.A06;
        if (c51316OqH.A07 != null) {
            c51309Oq8.A02(enumC52156Pdg, null, false);
        }
        URI uri = c51309Oq8.A03;
        if (uri == null) {
            throw AnonymousClass001.A0O();
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(c51316OqH.A0F);
        String str = c51316OqH.A0E;
        if (str != null && str.length() != 0) {
            mapA0w.put("X-FB-Upload-Type", str);
        }
        c51309Oq8.A06(mapA0w, true);
        c51309Oq8.A02.CTN(C24750yX.A03(uri), mapA0w);
        c51309Oq8.A0D = new C51323Oqb(c51316OqH, c51309Oq8);
        C104044tm c104044tm = c51309Oq8.A09;
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapA0w);
        C51323Oqb c51323Oqb = c51309Oq8.A0D;
        if (c51323Oqb == null) {
            throw AnonymousClass001.A0O();
        }
        c51309Oq8.A0B = c104044tm.A00(c51323Oqb, enumC52156Pdg, null, uri, linkedHashMap);
    }

    public static final void A05(C51309Oq8 c51309Oq8, long j, boolean z) {
        EnumC52156Pdg enumC52156Pdg = EnumC52156Pdg.A03;
        c51309Oq8.A02(enumC52156Pdg, null, false);
        c51309Oq8.A02.CTI(j, z);
        c51309Oq8.A00 = j;
        C51322Oqa c51322Oqa = c51309Oq8.A08;
        c51322Oqa.A00 = SystemClock.uptimeMillis();
        ArrayList arrayList = c51322Oqa.A01;
        arrayList.add(new QPH());
        if (!arrayList.isEmpty()) {
            QPH qph = (QPH) AbstractC50864Ofz.A0w(arrayList);
            qph.A00 = qph.A00;
            qph.A01 = qph.A01;
        }
        C51316OqH c51316OqH = c51309Oq8.A06;
        C51318OqN c51318OqN = new C51318OqN();
        c51318OqN.A01 = c51322Oqa;
        c51318OqN.A03 = z;
        c51318OqN.A00 = c51316OqH;
        c51318OqN.A02 = AbstractC50863Ofy.A19(c51309Oq8);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51309Oq8.A0E = c51318OqN;
        C104044tm c104044tm = c51309Oq8.A09;
        HashMap mapA12 = AbstractC50863Ofy.A12(c51316OqH.A0F);
        if (!c51316OqH.A0J) {
            mapA12.put(ECE.A00(408), String.valueOf(c51309Oq8.A07.A00));
        }
        AbstractC44810L6p.A1N("Offset", mapA12, j);
        C44926LCt c44926LCt = c51309Oq8.A07;
        String str = c44926LCt.A04;
        if (str != null) {
            mapA12.put(ECE.A00(410), str);
        }
        String str2 = c51316OqH.A0A;
        if (str2 != null || (str2 = c44926LCt.A03) != null) {
            mapA12.put(ECE.A00(409), str2);
        }
        String str3 = c51316OqH.A0E;
        if (str3 != null && str3.length() != 0) {
            mapA12.put("X-FB-Upload-Type", str3);
        }
        c51309Oq8.A06(mapA12, z);
        LinkedHashMap linkedHashMapA04 = C05A.A04(mapA12);
        URI uri = c51309Oq8.A03;
        if (uri == null) {
            throw AnonymousClass001.A0O();
        }
        PnM pnM = new PnM();
        pnM.A01 = c44926LCt;
        pnM.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C51318OqN c51318OqN2 = c51309Oq8.A0E;
        if (c51318OqN2 == null) {
            throw AnonymousClass001.A0O();
        }
        c51309Oq8.A0B = c104044tm.A00(c51318OqN2, enumC52156Pdg, pnM, uri, linkedHashMapA04);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A06(Map map, boolean z) {
        boolean z2;
        C51316OqH c51316OqH = this.A06;
        if (c51316OqH.A0I) {
            File file = this.A07.A01;
            if (file instanceof C38F) {
                z2 = ((C38F) file).mIsClosed;
            }
        }
        C51317OqI c51317OqI = c51316OqH.A06;
        if (!c51317OqI.A01.A01 || c51317OqI.A00 >= 1) {
            return;
        }
        OqL oqL = c51316OqH.A02;
        if (c51316OqH.A0J) {
            if (!z2) {
                return;
            }
            C44926LCt c44926LCt = this.A07;
            File file2 = c44926LCt.A01;
            if (file2 == null) {
                throw AnonymousClass001.A0O();
            }
            c44926LCt.A00 = file2.length();
        }
        if (oqL.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        try {
            MQR mqrA01 = this.A07.A01(oqL.A02);
            if (mqrA01 != null) {
                String strEncodeToString = Base64.encodeToString(mqrA01.A01, 2);
                if (z) {
                    map.put(ECE.A00(131), AbstractC10760Rg.A0b("sha256", strEncodeToString, ' '));
                }
                long j = mqrA01.A00;
                map.put("X-Digest-Time-Ms", String.valueOf(j));
                this.A01 = j;
            }
        } catch (Throwable unused) {
        }
    }
}
