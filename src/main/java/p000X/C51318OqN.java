package p000X;

import android.os.SystemClock;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.OqN */
/* loaded from: classes10.dex */
public final class C51318OqN extends MZe {
    public C51316OqH A00;
    public C51322Oqa A01;
    public AtomicReference A02;
    public boolean A03;

    @Override // p000X.MZe
    public void A00() {
        C51309Oq8 c51309Oq8 = (C51309Oq8) this.A02.get();
        if (c51309Oq8 != null) {
            C51309Oq8.A03(c51309Oq8);
            c51309Oq8.A02.BtI();
        }
        this.A02.set(null);
    }

    @Override // p000X.MZe
    public void A01(int i) {
        C51309Oq8 c51309Oq8 = (C51309Oq8) this.A02.get();
        if (c51309Oq8 != null) {
            C51322Oqa c51322Oqa = this.A01;
            long j = i;
            long j2 = c51322Oqa.A00;
            long jUptimeMillis = SystemClock.uptimeMillis();
            c51322Oqa.A00 = jUptimeMillis;
            long j3 = jUptimeMillis - j2;
            ArrayList arrayList = c51322Oqa.A01;
            if (!arrayList.isEmpty()) {
                QPH qph = (QPH) AbstractC50864Ofz.A0w(arrayList);
                qph.A00 += j;
                qph.A01 += j3;
            }
            ArrayList arrayList2 = c51322Oqa.A01;
            QPH qph2 = arrayList2.isEmpty() ? null : (QPH) arrayList2.get(0);
            long j4 = c51309Oq8.A00 + j;
            c51309Oq8.A00 = j4;
            InterfaceC56120RwL interfaceC56120RwL = c51309Oq8.A02;
            interfaceC56120RwL.BsM(j4);
            interfaceC56120RwL.CMr(c51309Oq8.A00 / c51309Oq8.A07.A00);
            if (qph2 != null) {
                interfaceC56120RwL.CbM(qph2);
            }
        }
    }

    @Override // p000X.MZe
    public void A02(Exception exc, Map map, int i, boolean z) {
        AbstractC93754aD.A1L(exc, map);
        C51309Oq8 c51309Oq8 = (C51309Oq8) this.A02.get();
        if (c51309Oq8 != null) {
            this.A00.A06.A00(exc);
            C51309Oq8.A01(EnumC52156Pdg.A03, c51309Oq8, exc, "Failed to complete POST request", map, i, C51309Oq8.A00(exc), z);
        }
        this.A02.set(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x00eb A[Catch: IOException -> 0x015c, PkB -> 0x0162, TryCatch #2 {IOException -> 0x015c, blocks: (B:102:0x001e, B:104:0x0024, B:105:0x0028, B:107:0x0035, B:164:0x0156, B:165:0x015b, B:108:0x003a, B:110:0x0042, B:112:0x004e, B:113:0x0054, B:114:0x0058, B:116:0x0060, B:117:0x0067, B:119:0x0070, B:120:0x0077, B:122:0x007f, B:123:0x0086, B:125:0x008f, B:127:0x0096, B:128:0x009a, B:130:0x00a0, B:132:0x00af, B:133:0x00b3, B:135:0x00b9, B:137:0x00be, B:141:0x00cd, B:144:0x00dc, B:148:0x00e5, B:150:0x00eb, B:151:0x00ed, B:153:0x00fd, B:155:0x0103, B:163:0x0151, B:157:0x0127, B:158:0x012a, B:145:0x00df, B:139:0x00c2, B:140:0x00c8), top: B:174:0x001e, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0125  */
    @Override // p000X.MZe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(String str, int i, Map map) throws IOException, C52297PkB {
        C53491QJy c53491QJy;
        String str2;
        URI uri;
        String host;
        int iA04 = AbstractC93754aD.A04(str, map, 0);
        C51309Oq8 c51309Oq8 = (C51309Oq8) this.A02.get();
        if (c51309Oq8 != null) {
            boolean z = this.A03;
            try {
                InterfaceC56120RwL interfaceC56120RwL = c51309Oq8.A02;
                interfaceC56120RwL.C5u(str, map, z);
                try {
                    if (str.length() > 0) {
                        AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str);
                        try {
                            c53491QJy = new C53491QJy();
                            EnumC39391nP enumC39391nPA19 = abstractC78133k5A00.A19();
                            EnumC39391nP enumC39391nP = EnumC39391nP.A06;
                            if (enumC39391nPA19 == enumC39391nP) {
                                while (true) {
                                    EnumC39391nP enumC39391nPA22 = abstractC78133k5A00.A22();
                                    EnumC39391nP enumC39391nP2 = EnumC39391nP.A02;
                                    if (enumC39391nPA22 == enumC39391nP2) {
                                        break;
                                    }
                                    String strA0q = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                    if ("h".equals(strA0q)) {
                                        c53491QJy.A00 = AbstractC871143l.A02(abstractC78133k5A00);
                                    } else if ("media_id".equals(strA0q)) {
                                        c53491QJy.A01 = AbstractC871143l.A02(abstractC78133k5A00);
                                    } else if ("upload_id".equals(strA0q)) {
                                        c53491QJy.A03 = AbstractC871143l.A02(abstractC78133k5A00);
                                    } else if ("status".equals(strA0q)) {
                                        c53491QJy.A02 = AbstractC871143l.A02(abstractC78133k5A00);
                                    } else if ("xsharing_nonces".equals(strA0q)) {
                                        HashMap map2 = null;
                                        if (abstractC78133k5A00.A19() == enumC39391nP) {
                                            HashMap mapA0w = AnonymousClass001.A0w();
                                            while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                                String strA24 = abstractC78133k5A00.A24();
                                                abstractC78133k5A00.A22();
                                                if (abstractC78133k5A00.A19() == EnumC39391nP.A09) {
                                                    mapA0w.put(strA24, null);
                                                } else {
                                                    String strA02 = AbstractC871143l.A02(abstractC78133k5A00);
                                                    if (strA02 != null) {
                                                        mapA0w.put(strA24, strA02);
                                                    }
                                                }
                                            }
                                            map2 = mapA0w;
                                        }
                                        c53491QJy.A04 = map2;
                                    }
                                    abstractC78133k5A00.A2B();
                                }
                            } else {
                                abstractC78133k5A00.A2B();
                                throw new C52297PkB(str);
                            }
                        } catch (Exception e) {
                            throw AbstractC871143l.A01(e);
                        }
                    } else {
                        c53491QJy = new C53491QJy();
                    }
                    C51316OqH c51316OqH = c51309Oq8.A06;
                    int iOrdinal = c51316OqH.A03.jsonResponseFieldType.ordinal();
                    if (iOrdinal != 1) {
                        if (iOrdinal == iA04) {
                            str2 = c53491QJy.A00;
                        }
                        str2 = "";
                        Integer num = c51316OqH.A02.A01 ? C0RG.A00 : z ? C0RG.A01 : C0RG.A0C;
                        long j = c51309Oq8.A01;
                        String str3 = c53491QJy.A03;
                        String str4 = c53491QJy.A02;
                        HashMap map3 = c53491QJy.A04;
                        ArrayList arrayList = c51309Oq8.A08.A01;
                        uri = c51309Oq8.A03;
                        if (uri != null || (host = uri.getHost()) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C24750yX.A0G(num, 3);
                        C53928Qj7 c53928Qj7 = new C53928Qj7();
                        c53928Qj7.A05 = str2;
                        c53928Qj7.A03 = str;
                        c53928Qj7.A02 = num;
                        c53928Qj7.A01 = j;
                        c53928Qj7.A07 = str3;
                        c53928Qj7.A06 = host;
                        c53928Qj7.A04 = str4;
                        c53928Qj7.A09 = map3;
                        c53928Qj7.A08 = arrayList;
                        c53928Qj7.A00 = i;
                        c53928Qj7.A0A = map;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (z) {
                            long j2 = c51309Oq8.A00;
                            c51309Oq8.A00 = j2;
                            interfaceC56120RwL.BsM(j2);
                            interfaceC56120RwL.CMr(c51309Oq8.A00 / c51309Oq8.A07.A00);
                        }
                        interfaceC56120RwL.CMr(1.0f);
                        interfaceC56120RwL.Bwf(c53928Qj7);
                        C51309Oq8.A03(c51309Oq8);
                    } else {
                        str2 = c53491QJy.A01;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    if (c51316OqH.A02.A01) {
                    }
                    long j3 = c51309Oq8.A01;
                    String str32 = c53491QJy.A03;
                    String str42 = c53491QJy.A02;
                    HashMap map32 = c53491QJy.A04;
                    ArrayList arrayList2 = c51309Oq8.A08.A01;
                    uri = c51309Oq8.A03;
                    if (uri != null) {
                    }
                    throw AnonymousClass001.A0O();
                } catch (IOException unused) {
                    throw new C52297PkB();
                }
            } catch (C52297PkB e2) {
                C51309Oq8.A01(EnumC52156Pdg.A03, c51309Oq8, e2, AbstractC10760Rg.A0Z("Failed to parse offset from POST response:", str), map, i, -1L, true);
            }
        }
        this.A02.set(null);
    }
}
