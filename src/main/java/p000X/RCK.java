package p000X;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RCK implements InterfaceC55828RqO {
    public final /* synthetic */ RC7 A00;

    public RCK(RC7 rc7) {
        this.A00 = rc7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[Catch: all -> 0x04ee, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0013, B:9:0x0026, B:11:0x002c, B:13:0x003d, B:14:0x004b, B:16:0x0051, B:18:0x007b, B:19:0x0080, B:21:0x0099, B:25:0x00ac, B:27:0x00b0, B:29:0x00bd, B:31:0x00cf, B:32:0x00d6, B:34:0x00f5, B:68:0x019f, B:70:0x01eb, B:72:0x01f1, B:74:0x01f7, B:77:0x01ff, B:78:0x0201, B:144:0x04e9, B:145:0x04ed, B:124:0x048c, B:125:0x0491, B:37:0x00fb, B:39:0x00ff, B:41:0x0111, B:43:0x0117, B:44:0x011b, B:46:0x0121, B:48:0x013d, B:49:0x0141, B:51:0x0149, B:53:0x014f, B:54:0x0167, B:56:0x016f, B:58:0x0175, B:59:0x017e, B:61:0x0186, B:63:0x018c, B:64:0x0195, B:126:0x0496, B:127:0x049b, B:79:0x0204, B:81:0x020c, B:85:0x0217, B:87:0x0224, B:89:0x0228, B:90:0x02c2, B:92:0x02c7, B:104:0x03d1, B:106:0x03df, B:107:0x03ea, B:108:0x0432, B:110:0x0436, B:112:0x0439, B:113:0x043a, B:128:0x04a0, B:129:0x04a5, B:96:0x02db, B:98:0x02df, B:100:0x02f6, B:130:0x04aa, B:131:0x04af, B:101:0x036d, B:103:0x0371, B:135:0x04b7, B:136:0x04bc, B:114:0x0441, B:116:0x0447, B:119:0x0458, B:121:0x046a, B:123:0x0480, B:120:0x0468, B:137:0x04c1, B:138:0x04c6, B:140:0x04df, B:143:0x04e4, B:12:0x0038), top: B:151:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d A[Catch: all -> 0x04ee, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0013, B:9:0x0026, B:11:0x002c, B:13:0x003d, B:14:0x004b, B:16:0x0051, B:18:0x007b, B:19:0x0080, B:21:0x0099, B:25:0x00ac, B:27:0x00b0, B:29:0x00bd, B:31:0x00cf, B:32:0x00d6, B:34:0x00f5, B:68:0x019f, B:70:0x01eb, B:72:0x01f1, B:74:0x01f7, B:77:0x01ff, B:78:0x0201, B:144:0x04e9, B:145:0x04ed, B:124:0x048c, B:125:0x0491, B:37:0x00fb, B:39:0x00ff, B:41:0x0111, B:43:0x0117, B:44:0x011b, B:46:0x0121, B:48:0x013d, B:49:0x0141, B:51:0x0149, B:53:0x014f, B:54:0x0167, B:56:0x016f, B:58:0x0175, B:59:0x017e, B:61:0x0186, B:63:0x018c, B:64:0x0195, B:126:0x0496, B:127:0x049b, B:79:0x0204, B:81:0x020c, B:85:0x0217, B:87:0x0224, B:89:0x0228, B:90:0x02c2, B:92:0x02c7, B:104:0x03d1, B:106:0x03df, B:107:0x03ea, B:108:0x0432, B:110:0x0436, B:112:0x0439, B:113:0x043a, B:128:0x04a0, B:129:0x04a5, B:96:0x02db, B:98:0x02df, B:100:0x02f6, B:130:0x04aa, B:131:0x04af, B:101:0x036d, B:103:0x0371, B:135:0x04b7, B:136:0x04bc, B:114:0x0441, B:116:0x0447, B:119:0x0458, B:121:0x046a, B:123:0x0480, B:120:0x0468, B:137:0x04c1, B:138:0x04c6, B:140:0x04df, B:143:0x04e4, B:12:0x0038), top: B:151:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0 A[Catch: all -> 0x04ee, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x000d, B:8:0x0013, B:9:0x0026, B:11:0x002c, B:13:0x003d, B:14:0x004b, B:16:0x0051, B:18:0x007b, B:19:0x0080, B:21:0x0099, B:25:0x00ac, B:27:0x00b0, B:29:0x00bd, B:31:0x00cf, B:32:0x00d6, B:34:0x00f5, B:68:0x019f, B:70:0x01eb, B:72:0x01f1, B:74:0x01f7, B:77:0x01ff, B:78:0x0201, B:144:0x04e9, B:145:0x04ed, B:124:0x048c, B:125:0x0491, B:37:0x00fb, B:39:0x00ff, B:41:0x0111, B:43:0x0117, B:44:0x011b, B:46:0x0121, B:48:0x013d, B:49:0x0141, B:51:0x0149, B:53:0x014f, B:54:0x0167, B:56:0x016f, B:58:0x0175, B:59:0x017e, B:61:0x0186, B:63:0x018c, B:64:0x0195, B:126:0x0496, B:127:0x049b, B:79:0x0204, B:81:0x020c, B:85:0x0217, B:87:0x0224, B:89:0x0228, B:90:0x02c2, B:92:0x02c7, B:104:0x03d1, B:106:0x03df, B:107:0x03ea, B:108:0x0432, B:110:0x0436, B:112:0x0439, B:113:0x043a, B:128:0x04a0, B:129:0x04a5, B:96:0x02db, B:98:0x02df, B:100:0x02f6, B:130:0x04aa, B:131:0x04af, B:101:0x036d, B:103:0x0371, B:135:0x04b7, B:136:0x04bc, B:114:0x0441, B:116:0x0447, B:119:0x0458, B:121:0x046a, B:123:0x0480, B:120:0x0468, B:137:0x04c1, B:138:0x04c6, B:140:0x04df, B:143:0x04e4, B:12:0x0038), top: B:151:0x0007 }] */
    @Override // p000X.InterfaceC55828RqO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BwS(List list) {
        RC4 rc4;
        File file;
        String str;
        C52544PpD c52544PpDAZf;
        C52478Po2 c52478Po2;
        C52405Pml c52405Pml;
        C52397Pmd c52397PmdBH1;
        C52471Pnv c52471PnvB5U;
        C52725PsJ c52725PsJB1M;
        RCW rcw;
        C104044tm c104044tm;
        RC7 rc7 = this.A00;
        synchronized (rc7) {
            List<C53749QaG> listA01 = C07260Aa.A01(list);
            if (listA01 != null) {
                if (listA01.isEmpty()) {
                }
                if (listA01.isEmpty()) {
                    List list2 = rc7.A0U;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (C53749QaG c53749QaG : listA01) {
                        PeU peU = c53749QaG.A01;
                        C53603QRd c53603QRd = rc7.A0N;
                        HashMap mapA00 = c53603QRd.A00();
                        C53733QZw c53733QZw = rc7.A06;
                        C53734QZx c53734QZx = c53749QaG.A00;
                        boolean z = c53749QaG.A03;
                        C24750yX.A0G(peU, 0);
                        HashMap mapA12 = AbstractC50863Ofy.A12(mapA00);
                        PeU peU2 = PeU.A03;
                        if (peU == peU2) {
                            mapA12.put("target_upload_settings_mode", "raw");
                        } else if (peU == PeU.A04) {
                            mapA12.put("target_upload_settings_mode", "resized_ptv");
                            AbstractC44810L6p.A1N("estimated_resized_file_size", mapA12, 777800L);
                        } else {
                            if (c53733QZw == null) {
                                throw AnonymousClass001.A0O();
                            }
                            long jA07 = c53734QZx != null ? (AbstractC93734aB.A07(c53733QZw.A07) * c53734QZx.A00()) / 8 : c53733QZw.A08;
                            mapA12.put("target_upload_settings_mode", "transcode");
                            AbstractC44810L6p.A1N("estimated_resized_file_size", mapA12, jA07);
                            AbstractC44810L6p.A1O("is_streaming_transcode", mapA12, z);
                            mapA12.put("video_transcode_is_segmented", String.valueOf(C18O.A1W(peU, PeU.A05)));
                        }
                        InterfaceC56076RvQ interfaceC56076RvQ = rc7.A0I;
                        C53721QZc c53721QZc = new C53721QZc(interfaceC56076RvQ, rc7.A0K, mapA12);
                        RCP rcp = new RCP(c53721QZc, rc7);
                        C54044Qmv c54044Qmv = rc7.A08;
                        QQI qqi = rc7.A0O;
                        C54015Qlr c54015Qlr = null;
                        RCP rcp2 = rcp;
                        if (C54085QoJ.A0A(qqi)) {
                            C24750yX.A0G(qqi, 0);
                            QSV qsv = qqi.A02;
                            if (!qsv.A0G() || peU == peU2) {
                                RCP rcp3 = new RCP(c53721QZc, rc7);
                                ExecutorService executorService = rc7.A0V;
                                InterfaceC55738Rnd interfaceC55738Rnd = qqi.A0Z;
                                if (interfaceC55738Rnd == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                InterfaceC55942Rst interfaceC55942RstBAJ = interfaceC55738Rnd.AJ7(PeU.A05).BAJ();
                                QSV qsv2 = rc7.A0Q;
                                if (qsv2.A0H()) {
                                    RCV rcv = new RCV();
                                    rcv.A00 = qsv2;
                                    rcw = rcv;
                                } else {
                                    InterfaceC56008RuC interfaceC56008RuC = qqi.A0G;
                                    if (interfaceC56008RuC == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    RCW rcw2 = new RCW();
                                    rcw2.A04 = AnonymousClass001.A0t();
                                    C52406Pmm c52406Pmm = null;
                                    if (interfaceC56008RuC.BbC()) {
                                        ArrayList arrayListB3x = interfaceC56008RuC.B3x();
                                        if (arrayListB3x != null) {
                                            Iterator it = arrayListB3x.iterator();
                                            while (it.hasNext()) {
                                                C52546PpF c52546PpF = (C52546PpF) it.next();
                                                List list3 = rcw2.A04;
                                                C24750yX.A0G(c52546PpF, 1);
                                                C52404Pmk c52404Pmk = new C52404Pmk();
                                                c52404Pmk.A00 = c52546PpF;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                list3.add(c52404Pmk);
                                            }
                                        }
                                        c52544PpDAZf = interfaceC56008RuC.AZf();
                                    } else {
                                        c52544PpDAZf = null;
                                    }
                                    rcw2.A00 = c52544PpDAZf;
                                    if (!interfaceC56008RuC.Bb9() || (c52725PsJB1M = interfaceC56008RuC.B1M()) == null) {
                                        c52478Po2 = null;
                                    } else {
                                        boolean zA1X = C18N.A1X(C1CO.A08(), 36322602847128724L);
                                        c52478Po2 = new C52478Po2();
                                        c52478Po2.A00 = c52725PsJB1M;
                                        c52478Po2.A01 = zA1X;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    rcw2.A01 = c52478Po2;
                                    if (!interfaceC56008RuC.BbA() || (c52471PnvB5U = interfaceC56008RuC.B5U()) == null) {
                                        c52405Pml = null;
                                    } else {
                                        c52405Pml = new C52405Pml();
                                        c52405Pml.A00 = c52471PnvB5U;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    rcw2.A02 = c52405Pml;
                                    if (interfaceC56008RuC.BbB() && (c52397PmdBH1 = interfaceC56008RuC.BH1()) != null) {
                                        c52406Pmm = new C52406Pmm();
                                        c52406Pmm.A00 = c52397PmdBH1;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                    rcw2.A03 = c52406Pmm;
                                    rcw = rcw2;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                RCW rcw3 = rcw;
                                Map map = c53603QRd.A05;
                                String strA0b = AbstractC10760Rg.A0b(AnonymousClass001.A0c("waterfall_id", map), AnonymousClass001.A0c("asset_id", map), '_');
                                InterfaceC55860RrE interfaceC55860RrE = rc7.A01;
                                if (interfaceC55860RrE != null && (c104044tm = qqi.A0C) != null) {
                                    if (executorService == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    C53733QZw c53733QZw2 = rc7.A06;
                                    C24750yX.A0G(strA0b, 1);
                                    C54015Qlr c54015Qlr2 = new C54015Qlr();
                                    c54015Qlr2.A0C = strA0b;
                                    c54015Qlr2.A05 = qqi;
                                    c54015Qlr2.A02 = interfaceC55860RrE;
                                    c54015Qlr2.A0A = rcw3;
                                    c54015Qlr2.A03 = c104044tm;
                                    c54015Qlr2.A07 = interfaceC55942RstBAJ;
                                    c54015Qlr2.A08 = rcp3;
                                    c54015Qlr2.A0F = executorService;
                                    c54015Qlr2.A04 = c53733QZw2;
                                    c54015Qlr2.A0D = rcw3.Awj();
                                    c54015Qlr2.A0E = AnonymousClass001.A0w();
                                    c54015Qlr2.A0B = C0RG.A00;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    RCO rco = new RCO(c54015Qlr2);
                                    ExecutorService executorService2 = c54015Qlr2.A0F;
                                    C24750yX.A0G(executorService2, 2);
                                    RCN rcn = new RCN();
                                    rcn.A00 = rco;
                                    rcn.A01 = executorService2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    InterfaceC56008RuC interfaceC56008RuC2 = qqi.A0G;
                                    if (interfaceC56008RuC2 != null && !qsv.A0F() && interfaceC56008RuC2.BbC() && qsv.A0E() && c53734QZx != null) {
                                        c53734QZx.A0J = null;
                                    }
                                    c54044Qmv = rc7.A07;
                                    c54015Qlr = c54015Qlr2;
                                    rcp2 = rcn;
                                }
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            rcp2 = rcp;
                            if (peU == PeU.A04) {
                            }
                        }
                        C52779PtF c52779PtF = rc7.A0A;
                        if (c52779PtF == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        int iOrdinal = peU.ordinal();
                        if (iOrdinal == 0) {
                            File file2 = rc7.A0C;
                            if (file2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String path = file2.getPath();
                            C24750yX.A0F(path);
                            HashMap mapA002 = c53603QRd.A00();
                            String str2 = rc7.A0T;
                            C53540QNf c53540QNf = rc7.A04;
                            C53733QZw c53733QZw3 = rc7.A06;
                            C52702Pru c52702PruA00 = RC7.A00(rc7);
                            C18O.A1O(path, 2, interfaceC56076RvQ);
                            RC4 rc42 = new RC4();
                            rc42.A04 = qqi;
                            rc42.A08 = path;
                            rc42.A0A = mapA002;
                            rc42.A09 = str2;
                            rc42.A01 = c53540QNf;
                            rc42.A02 = c52702PruA00;
                            rc42.A00 = interfaceC56076RvQ;
                            rc42.A07 = rcp2;
                            rc42.A06 = qqi.A03;
                            rc42.A03 = c53733QZw3;
                            rc42.A05 = c52779PtF.A00(new C53461QIk(interfaceC56076RvQ, mapA002, AbstractC50864Ofz.A0N(path)), c53733QZw3, rc42, new C53678QWk(interfaceC56076RvQ, mapA002), new QKM(interfaceC56076RvQ, mapA002, qqi.A02.A05()), peU2);
                            rc4 = rc42;
                        } else {
                            if (iOrdinal != 3) {
                                boolean z2 = c53749QaG.A02;
                                ExecutorService executorService3 = rc7.A0V;
                                if (executorService3 != null && (file = rc7.A0C) != null) {
                                    String strA0s = AbstractC50863Ofy.A0s(file);
                                    C53733QZw c53733QZw4 = rc7.A06;
                                    HashMap mapA003 = c53603QRd.A00();
                                    QNK qnk = rc7.A0M;
                                    EnumC52195Pfc enumC52195Pfc = qqi.A0W;
                                    String str3 = rc7.A0T;
                                    C53540QNf c53540QNf2 = rc7.A04;
                                    C52702Pru c52702PruA002 = RC7.A00(rc7);
                                    AbstractC93754aD.A1M(interfaceC56076RvQ, qnk);
                                    RC6 rc6 = new RC6();
                                    rc6.A07 = c53733QZw4;
                                    rc6.A0D = qqi;
                                    rc6.A03 = interfaceC56076RvQ;
                                    rc6.A09 = qnk;
                                    rc6.A0H = rcp2;
                                    rc6.A08 = c53734QZx;
                                    rc6.A0E = peU;
                                    rc6.A0W = z;
                                    rc6.A0V = z2;
                                    rc6.A02 = -1L;
                                    rc6.A01 = 2500000L;
                                    rc6.A0U = executorService3;
                                    rc6.A0B = enumC52195Pfc;
                                    rc6.A0A = c54044Qmv;
                                    rc6.A0M = str3;
                                    rc6.A04 = c53540QNf2;
                                    rc6.A06 = c52702PruA002;
                                    rc6.A0I = AnonymousClass001.A0G(strA0s);
                                    InterfaceC56004Ru8 interfaceC56004Ru8 = qqi.A03;
                                    rc6.A0G = interfaceC56004Ru8;
                                    rc6.A0R = AnonymousClass001.A0t();
                                    rc6.A0Q = AnonymousClass001.A0t();
                                    rc6.A0P = AnonymousClass001.A0t();
                                    Integer num = C0RG.A00;
                                    rc6.A0L = num;
                                    rc6.A0T = new TreeSet(RX7.A00);
                                    rc6.A0N = AnonymousClass001.A0w();
                                    rc6.A0O = AnonymousClass001.A0w();
                                    rc6.A0C = new QXA(interfaceC56004Ru8, rcp2, qqi.A0j);
                                    rc6.A0K = num;
                                    switch (num.intValue()) {
                                        case 1:
                                            str = "RECOVERY_FAILED";
                                            break;
                                        case 2:
                                            str = "RECOVERY_SUCCESS";
                                            break;
                                        default:
                                            str = "NO_RECORD";
                                            break;
                                    }
                                    mapA003.put("crash_recovery_mode", str);
                                    mapA003.put("video_transcode_is_segmented", String.valueOf(C18O.A1W(peU, PeU.A05)));
                                    C53733QZw c53733QZw5 = rc6.A07;
                                    if (c53733QZw5 != null) {
                                        mapA003.put("source_color_space", AbstractC53613QSy.A00(c53733QZw5.A01));
                                    }
                                    InterfaceC56076RvQ interfaceC56076RvQ2 = rc6.A03;
                                    C53606QRl c53606QRl = new C53606QRl(interfaceC56076RvQ2, c53734QZx, mapA003);
                                    rc6.A05 = c53606QRl;
                                    HashMap mapA122 = AbstractC50863Ofy.A12(c53606QRl.A02);
                                    rc6.A0S = mapA122;
                                    QKM qkm = new QKM(interfaceC56076RvQ, mapA122, rc6.A0D.A02.A05());
                                    C53678QWk c53678QWk = new C53678QWk(interfaceC56076RvQ, rc6.A0S);
                                    C53461QIk c53461QIk = new C53461QIk(interfaceC56076RvQ2, rc6.A0S, -1L);
                                    C24750yX.A0C(rc6.A0I.getPath());
                                    rc6.A0F = c52779PtF.A00(c53461QIk, c53733QZw5, rc6, c53678QWk, qkm, peU);
                                    rc4 = rc6;
                                }
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            File file3 = rc7.A0C;
                            if (file3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String path2 = file3.getPath();
                            C24750yX.A0F(path2);
                            HashMap mapA004 = c53603QRd.A00();
                            String str4 = rc7.A0T;
                            C53540QNf c53540QNf3 = rc7.A04;
                            C53733QZw c53733QZw6 = rc7.A06;
                            QNK qnk2 = rc7.A0M;
                            ExecutorService executorService4 = rc7.A0V;
                            if (executorService4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C52702Pru c52702PruA003 = RC7.A00(rc7);
                            C18O.A1O(path2, 2, interfaceC56076RvQ);
                            C24750yX.A0G(qnk2, 10);
                            RC5 rc5 = new RC5();
                            rc5.A09 = qqi;
                            rc5.A0E = path2;
                            rc5.A0I = mapA004;
                            rc5.A0F = str4;
                            rc5.A03 = c53540QNf3;
                            rc5.A05 = c52702PruA003;
                            rc5.A0C = rcp2;
                            InterfaceC56004Ru8 interfaceC56004Ru82 = qqi.A03;
                            rc5.A0B = interfaceC56004Ru82;
                            rc5.A08 = new QXA(interfaceC56004Ru82, rcp2, qqi.A0j);
                            rc5.A02 = interfaceC56076RvQ;
                            rc5.A0H = AnonymousClass001.A0t();
                            rc5.A06 = c53733QZw6;
                            rc5.A07 = qnk2;
                            rc5.A0J = executorService4;
                            rc5.A0D = C0RG.A00;
                            rc5.A0G = AnonymousClass001.A0t();
                            rc5.A01 = 1080L;
                            rc5.A0A = c52779PtF.A00(new C53461QIk(interfaceC56076RvQ, mapA004, AbstractC50864Ofz.A0N(path2)), c53733QZw6, rc5, new C53678QWk(interfaceC56076RvQ, mapA004), new QKM(interfaceC56076RvQ, mapA004, qqi.A02.A05()), PeU.A04);
                            rc4 = rc5;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (c54015Qlr != null) {
                            synchronized (c54015Qlr) {
                                try {
                                    c54015Qlr.A06 = rc4;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        arrayListA0t.add(rc4);
                    }
                    list2.addAll(arrayListA0t);
                    InterfaceC55959RtF interfaceC55959RtF = (InterfaceC55959RtF) list2.get(rc7.A00);
                    rc7.A09 = interfaceC55959RtF;
                    rc7.A0E = true;
                    if (interfaceC55959RtF == null) {
                        throw AnonymousClass001.A0O();
                    }
                    interfaceC55959RtF.DJi();
                } else {
                    RC7.A03(rc7, new Exception("Strategy config list is empty"));
                }
            } else {
                listA01 = AnonymousClass001.A0t();
            }
            QQI qqi2 = rc7.A0O;
            C53733QZw c53733QZw7 = rc7.A06;
            C54044Qmv c54044Qmv2 = rc7.A07;
            C24750yX.A0G(qqi2, 1);
            listA01.addAll(C53749QaG.A04.A00(c53733QZw7, c54044Qmv2, qqi2));
            if (listA01.isEmpty()) {
            }
        }
    }

    @Override // p000X.InterfaceC55828RqO
    public void onFailure(Exception exc) {
        RC7.A03(this.A00, exc);
    }
}
