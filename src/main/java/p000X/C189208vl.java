package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.exoserviceclient.FbVpsController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8vl */
/* loaded from: classes5.dex */
public final class C189208vl implements CallerContextable {
    public static final String __redex_internal_original_name = "VideoPrefetchProfileHelper";
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A06;
    public final C189268vr A07;
    public final C50927Oh9 A08;
    public final Set A09;
    public final Set A0A;
    public final AtomicInteger A0B;
    public final C6G0 A0C;
    public final C273418w A05 = C273318u.A00(65552);
    public final C273418w A02 = C273518x.A00(49291);

    public C189208vl() {
        Set setA0x;
        C273418w c273418wA00 = C273518x.A00(147566);
        this.A01 = c273418wA00;
        this.A04 = C273518x.A00(147565);
        this.A06 = C273518x.A00(16691);
        int iA08 = C18N.A08(AbstractC165637oT.A0e(c273418wA00), 36592369780065073L);
        String strA0k = C18O.A0k(AbstractC165637oT.A0e(this.A01), 36873844757627106L);
        if (strA0k.length() == 0) {
            setA0x = C18170lm.A00;
        } else {
            List listA0w = C18O.A0w(strA0k, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
            Iterator it = listA0w.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(AbstractC18130li.A0A((String) it.next()).toString());
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : arrayListA1R) {
                if (((String) obj).length() > 0) {
                    arrayListA0t.add(obj);
                }
            }
            setA0x = AbstractC12100Xa.A0x(arrayListA0t);
        }
        this.A07 = new C189268vr(setA0x, iA08);
        this.A00 = C273518x.A00(16795);
        this.A0B = new AtomicInteger(0);
        this.A09 = AnonymousClass001.A0x();
        this.A0A = AnonymousClass001.A0x();
        this.A03 = C273518x.A00(66122);
        this.A08 = new C50927Oh9((FbVpsController) C273418w.A0D(this.A02));
        this.A0C = ((C131306Fz) C272118f.A01(69304)).A00();
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        C56072eu c56072eu = (C56072eu) C273418w.A0D(this.A03);
        C50926Oh8 c50926Oh8 = new C50926Oh8(fbUserSessionA04, this);
        synchronized (c56072eu.A02) {
            c56072eu.A03.add(c50926Oh8);
            c50926Oh8.A00(c56072eu.A01, c56072eu.A00);
        }
    }

    public static final EnumC139366fm A00(EnumC189288vt enumC189288vt) {
        if (enumC189288vt != null) {
            switch (enumC189288vt.ordinal()) {
                case 0:
                    return EnumC139366fm.Urgent_front_wth_h3_p0;
                case 1:
                    return EnumC139366fm.Urgent_wth_h3_p0;
                case 2:
                    return EnumC139366fm.Urgent_wth_h3_p3;
                case 3:
                    return EnumC139366fm.Urgent_front_wth_h3_p3;
                case 4:
                    return EnumC139366fm.Urgent_front;
                case 5:
                    return EnumC139366fm.Urgent;
                case 6:
                    return EnumC139366fm.Front;
                case 7:
                    return EnumC139366fm.Back;
            }
        }
        return EnumC139366fm.Unspecified;
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x00e5 A[Catch: all -> 0x02d4, TryCatch #1 {all -> 0x02d4, blocks: (B:131:0x0016, B:133:0x0022, B:134:0x0024, B:137:0x004d, B:139:0x0068, B:141:0x0071, B:143:0x0081, B:144:0x0083, B:160:0x00e2, B:162:0x00e5, B:165:0x00eb, B:167:0x00f0, B:170:0x00f9, B:172:0x010b, B:174:0x0117, B:176:0x0123, B:179:0x0137, B:181:0x0147, B:183:0x014b, B:186:0x015e, B:188:0x017e, B:190:0x019b, B:192:0x01a0, B:199:0x01cf, B:200:0x01d1, B:235:0x02be, B:220:0x021e, B:241:0x02c7, B:242:0x02c8, B:194:0x01a4, B:196:0x01bc, B:223:0x0222, B:225:0x0235, B:227:0x0242, B:229:0x0250, B:231:0x0254, B:232:0x0256, B:234:0x0290, B:238:0x02c4, B:146:0x008b, B:148:0x00a0, B:150:0x00a9, B:152:0x00b9, B:154:0x00cd, B:155:0x00d3, B:157:0x00db, B:158:0x00dd, B:145:0x0084, B:156:0x00d4, B:159:0x00de, B:201:0x01d2, B:202:0x01d6, B:203:0x01d9, B:204:0x01db, B:206:0x01df, B:208:0x01ef, B:209:0x01f6, B:211:0x01fe, B:216:0x0210, B:218:0x0218, B:219:0x021b, B:214:0x020a, B:215:0x020d), top: B:252:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x015e A[Catch: all -> 0x02d4, TryCatch #1 {all -> 0x02d4, blocks: (B:131:0x0016, B:133:0x0022, B:134:0x0024, B:137:0x004d, B:139:0x0068, B:141:0x0071, B:143:0x0081, B:144:0x0083, B:160:0x00e2, B:162:0x00e5, B:165:0x00eb, B:167:0x00f0, B:170:0x00f9, B:172:0x010b, B:174:0x0117, B:176:0x0123, B:179:0x0137, B:181:0x0147, B:183:0x014b, B:186:0x015e, B:188:0x017e, B:190:0x019b, B:192:0x01a0, B:199:0x01cf, B:200:0x01d1, B:235:0x02be, B:220:0x021e, B:241:0x02c7, B:242:0x02c8, B:194:0x01a4, B:196:0x01bc, B:223:0x0222, B:225:0x0235, B:227:0x0242, B:229:0x0250, B:231:0x0254, B:232:0x0256, B:234:0x0290, B:238:0x02c4, B:146:0x008b, B:148:0x00a0, B:150:0x00a9, B:152:0x00b9, B:154:0x00cd, B:155:0x00d3, B:157:0x00db, B:158:0x00dd, B:145:0x0084, B:156:0x00d4, B:159:0x00de, B:201:0x01d2, B:202:0x01d6, B:203:0x01d9, B:204:0x01db, B:206:0x01df, B:208:0x01ef, B:209:0x01f6, B:211:0x01fe, B:216:0x0210, B:218:0x0218, B:219:0x021b, B:214:0x020a, B:215:0x020d), top: B:252:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x01a4 A[Catch: all -> 0x02d4, TryCatch #1 {all -> 0x02d4, blocks: (B:131:0x0016, B:133:0x0022, B:134:0x0024, B:137:0x004d, B:139:0x0068, B:141:0x0071, B:143:0x0081, B:144:0x0083, B:160:0x00e2, B:162:0x00e5, B:165:0x00eb, B:167:0x00f0, B:170:0x00f9, B:172:0x010b, B:174:0x0117, B:176:0x0123, B:179:0x0137, B:181:0x0147, B:183:0x014b, B:186:0x015e, B:188:0x017e, B:190:0x019b, B:192:0x01a0, B:199:0x01cf, B:200:0x01d1, B:235:0x02be, B:220:0x021e, B:241:0x02c7, B:242:0x02c8, B:194:0x01a4, B:196:0x01bc, B:223:0x0222, B:225:0x0235, B:227:0x0242, B:229:0x0250, B:231:0x0254, B:232:0x0256, B:234:0x0290, B:238:0x02c4, B:146:0x008b, B:148:0x00a0, B:150:0x00a9, B:152:0x00b9, B:154:0x00cd, B:155:0x00d3, B:157:0x00db, B:158:0x00dd, B:145:0x0084, B:156:0x00d4, B:159:0x00de, B:201:0x01d2, B:202:0x01d6, B:203:0x01d9, B:204:0x01db, B:206:0x01df, B:208:0x01ef, B:209:0x01f6, B:211:0x01fe, B:216:0x0210, B:218:0x0218, B:219:0x021b, B:214:0x020a, B:215:0x020d), top: B:252:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01bc A[Catch: all -> 0x02d4, TryCatch #1 {all -> 0x02d4, blocks: (B:131:0x0016, B:133:0x0022, B:134:0x0024, B:137:0x004d, B:139:0x0068, B:141:0x0071, B:143:0x0081, B:144:0x0083, B:160:0x00e2, B:162:0x00e5, B:165:0x00eb, B:167:0x00f0, B:170:0x00f9, B:172:0x010b, B:174:0x0117, B:176:0x0123, B:179:0x0137, B:181:0x0147, B:183:0x014b, B:186:0x015e, B:188:0x017e, B:190:0x019b, B:192:0x01a0, B:199:0x01cf, B:200:0x01d1, B:235:0x02be, B:220:0x021e, B:241:0x02c7, B:242:0x02c8, B:194:0x01a4, B:196:0x01bc, B:223:0x0222, B:225:0x0235, B:227:0x0242, B:229:0x0250, B:231:0x0254, B:232:0x0256, B:234:0x0290, B:238:0x02c4, B:146:0x008b, B:148:0x00a0, B:150:0x00a9, B:152:0x00b9, B:154:0x00cd, B:155:0x00d3, B:157:0x00db, B:158:0x00dd, B:145:0x0084, B:156:0x00d4, B:159:0x00de, B:201:0x01d2, B:202:0x01d6, B:203:0x01d9, B:204:0x01db, B:206:0x01df, B:208:0x01ef, B:209:0x01f6, B:211:0x01fe, B:216:0x0210, B:218:0x0218, B:219:0x021b, B:214:0x020a, B:215:0x020d), top: B:252:0x0016, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0235 A[Catch: all -> 0x02d4, TryCatch #1 {all -> 0x02d4, blocks: (B:131:0x0016, B:133:0x0022, B:134:0x0024, B:137:0x004d, B:139:0x0068, B:141:0x0071, B:143:0x0081, B:144:0x0083, B:160:0x00e2, B:162:0x00e5, B:165:0x00eb, B:167:0x00f0, B:170:0x00f9, B:172:0x010b, B:174:0x0117, B:176:0x0123, B:179:0x0137, B:181:0x0147, B:183:0x014b, B:186:0x015e, B:188:0x017e, B:190:0x019b, B:192:0x01a0, B:199:0x01cf, B:200:0x01d1, B:235:0x02be, B:220:0x021e, B:241:0x02c7, B:242:0x02c8, B:194:0x01a4, B:196:0x01bc, B:223:0x0222, B:225:0x0235, B:227:0x0242, B:229:0x0250, B:231:0x0254, B:232:0x0256, B:234:0x0290, B:238:0x02c4, B:146:0x008b, B:148:0x00a0, B:150:0x00a9, B:152:0x00b9, B:154:0x00cd, B:155:0x00d3, B:157:0x00db, B:158:0x00dd, B:145:0x0084, B:156:0x00d4, B:159:0x00de, B:201:0x01d2, B:202:0x01d6, B:203:0x01d9, B:204:0x01db, B:206:0x01df, B:208:0x01ef, B:209:0x01f6, B:211:0x01fe, B:216:0x0210, B:218:0x0218, B:219:0x021b, B:214:0x020a, B:215:0x020d), top: B:252:0x0016, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(FbUserSession fbUserSession, PlayerOrigin playerOrigin, EnumC51004OiO enumC51004OiO, VideoPlayerParams videoPlayerParams, C88d c88d, EnumC189278vs enumC189278vs, boolean z) {
        Set set;
        boolean zContains;
        int i;
        C115635cD c115635cDA08;
        C116265dO c116265dO;
        EnumC189298vu enumC189298vu;
        HVR hvrA00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(videoPlayerParams, 1, playerOrigin);
        C02M.A05("VideoPrefetchProfileHelper.prefetch", 2022391891);
        try {
            C50927Oh9 c50927Oh9 = this.A08;
            PlayerOrigin playerOriginA01 = c50927Oh9.A01(playerOrigin);
            C189218vm c189218vm = new C189218vm(fbUserSession, playerOrigin, enumC51004OiO == null ? EnumC51004OiO.A0R : enumC51004OiO, c88d, enumC189278vs);
            C0M4 c0m4 = this.A01.A00;
            try {
                if (C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36310894798571175L)) {
                    PlayerOrigin playerOriginA012 = c50927Oh9.A01(c189218vm.A05);
                    if (C18N.A1X(((C115145bL) C273418w.A0D(this.A04)).A01, 36310894791886490L) && !C18P.A1P(114733) && !((C40691qE) C273418w.A0D(this.A06)).A06("play_video_interstitial")) {
                        set = this.A0A;
                        synchronized (set) {
                            zContains = set.contains(playerOriginA012.A00);
                            if (zContains) {
                                VideoDataSource videoDataSource = videoPlayerParams.A0a;
                                if (videoDataSource == null) {
                                    i = -792379221;
                                } else {
                                    boolean z2 = videoPlayerParams.A1a;
                                    InterfaceC55596RlJ interfaceC55596RlJ = null;
                                    if (z2 && videoDataSource.A07 == null) {
                                        i = -1608953906;
                                    } else {
                                        PlayerOrigin playerOriginA013 = c50927Oh9.A01(playerOriginA01);
                                        EnumC131616Hn enumC131616Hn = EnumC131616Hn.A0d;
                                        String string = enumC131616Hn.toString();
                                        String str = playerOriginA013.A00;
                                        if (C24750yX.areEqual(string, str) || C24750yX.areEqual(EnumC131616Hn.A0W.toString(), str) || C24750yX.areEqual(EnumC131616Hn.A26.toString(), str)) {
                                            C103434sb c103434sb = (C103434sb) c0m4.get();
                                            ((C1070450z) c103434sb.A0J.get()).A02();
                                            if (C18N.A1X(C103434sb.A00(c103434sb), 72341079059929575L)) {
                                                C189268vr c189268vr = this.A07;
                                                EnumC189288vt enumC189288vt = c189218vm.A08.A04;
                                                EnumC189278vs enumC189278vs2 = c189218vm.A09;
                                                boolean zA1T = C18O.A1T((this.A0B.get() > ((C103434sb) c0m4.get()).A0H ? 1 : (this.A0B.get() == ((C103434sb) c0m4.get()).A0H ? 0 : -1)));
                                                C24750yX.A0G(enumC189288vt, 1);
                                                if (!zA1T || enumC189278vs2 == EnumC189278vs.A0O) {
                                                    HashMap map = c189268vr.A01;
                                                    synchronized (map) {
                                                        try {
                                                            switch (enumC189278vs2.ordinal()) {
                                                                case 18:
                                                                case 20:
                                                                case 23:
                                                                case 25:
                                                                case 26:
                                                                case 27:
                                                                case 28:
                                                                case 29:
                                                                case 30:
                                                                case 67:
                                                                    enumC189298vu = EnumC189298vu.A06;
                                                                    break;
                                                                case 72:
                                                                    enumC189298vu = EnumC189298vu.A04;
                                                                    break;
                                                                default:
                                                                    enumC189298vu = EnumC189298vu.A03;
                                                                    break;
                                                            }
                                                            if (enumC189298vu != EnumC189298vu.A03) {
                                                                int iA07 = C18N.A07(enumC189288vt, AbstractC93734aB.A03(videoPlayerParams.A0u));
                                                                if (!map.containsKey(enumC189298vu)) {
                                                                    map.put(enumC189298vu, AnonymousClass001.A0x());
                                                                }
                                                                HashSet hashSet = (HashSet) map.get(enumC189298vu);
                                                                if (hashSet != null) {
                                                                    Integer numValueOf = Integer.valueOf(iA07);
                                                                    if (hashSet.contains(numValueOf)) {
                                                                        i = 1040045452;
                                                                    } else {
                                                                        if (hashSet.size() > c189268vr.A00) {
                                                                            hashSet.clear();
                                                                        }
                                                                        hashSet.add(numValueOf);
                                                                    }
                                                                }
                                                            }
                                                            C131986Jb c131986JbA00 = AbstractC50925Oh7.A00(AbstractC165637oT.A0G(C18P.A0H()), playerOriginA01, enumC51004OiO, videoPlayerParams, false);
                                                            if (C24750yX.areEqual(enumC131616Hn.toString(), playerOriginA01.A00)) {
                                                                C9HY c9hy = c189218vm.A08;
                                                                boolean z3 = c9hy.A0D;
                                                                if (!C18N.A1X(C1CO.A03(), 72340649566017203L)) {
                                                                }
                                                                if (z) {
                                                                    interfaceC55596RlJ = c116265dO.A02;
                                                                }
                                                                ((FbVpsController) C273418w.A0D(this.A02)).A0F(new C139376fn(interfaceC55596RlJ, null, EnumC115975cr.PREFETCH, new C103414sZ(), A00(c9hy.A04), c131986JbA00, C0RG.A00, null, "", __redex_internal_original_name, enumC189278vs.name(), C24750yX.A04(((C2TX) C273418w.A0D(this.A00)).A02()), 0, -1, videoPlayerParams.A05, videoPlayerParams.A0L, videoPlayerParams.A0O, 0L, -1L, -1L, false, z, videoPlayerParams.A1j, !c9hy.A0C, c9hy.A09, false, AnonymousClass001.A1N(z3 ? 1 : 0)), c189218vm);
                                                                i = -1351358411;
                                                            } else {
                                                                boolean z4 = FbVpsController.A01((FbVpsController) C273418w.A0D(this.A02)).postStoriesGrootPrefetchToHeroManagerThread;
                                                                C9HY c9hy2 = c189218vm.A08;
                                                                boolean z32 = c9hy2.A0D;
                                                                if (!C18N.A1X(C1CO.A03(), 72340649566017203L)) {
                                                                    ((FbVpsController) C273418w.A0D(this.A02)).A08();
                                                                }
                                                                if (z && (c115635cDA08 = ((FbVpsController) C273418w.A0D(this.A02)).A08()) != null && (c116265dO = c115635cDA08.A06) != null) {
                                                                    interfaceC55596RlJ = c116265dO.A02;
                                                                }
                                                                ((FbVpsController) C273418w.A0D(this.A02)).A0F(new C139376fn(interfaceC55596RlJ, null, EnumC115975cr.PREFETCH, new C103414sZ(), A00(c9hy2.A04), c131986JbA00, C0RG.A00, null, "", __redex_internal_original_name, enumC189278vs.name(), C24750yX.A04(((C2TX) C273418w.A0D(this.A00)).A02()), 0, -1, videoPlayerParams.A05, videoPlayerParams.A0L, videoPlayerParams.A0O, 0L, -1L, -1L, false, z4, videoPlayerParams.A1j, !c9hy2.A0C, c9hy2.A09, false, AnonymousClass001.A1N(z32 ? 1 : 0)), c189218vm);
                                                                i = -1351358411;
                                                            }
                                                        } catch (Throwable th) {
                                                            throw th;
                                                        }
                                                    }
                                                } else {
                                                    C131986Jb c131986JbA002 = AbstractC50925Oh7.A00(AbstractC165637oT.A0G(C18P.A0H()), playerOriginA01, enumC51004OiO, videoPlayerParams, false);
                                                    if (C24750yX.areEqual(enumC131616Hn.toString(), playerOriginA01.A00)) {
                                                    }
                                                }
                                            }
                                        } else {
                                            C0M4 c0m42 = c50927Oh9.A02.A00;
                                            if (!((C115145bL) c0m42.get()).A00.A02(false) && !z2 && ((hvrA00 = ((C36481HUy) C273418w.A0D(c50927Oh9.A01)).A00()) == HVR.A03 || (hvrA00 == HVR.A05 && !((C115145bL) c0m42.get()).A00.A02(false)))) {
                                                i = -520917494;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i = -742232702;
                } else {
                    if (C18N.A1X(((C115145bL) C273418w.A0D(this.A04)).A01, 36310894791886490L) && !C18P.A1P(114733) && !((C40691qE) C273418w.A0D(this.A06)).A06("play_video_interstitial")) {
                        EnumC51004OiO enumC51004OiO2 = c189218vm.A06;
                        PlayerOrigin playerOrigin2 = c189218vm.A05;
                        if (C18N.A1X(C103434sb.A01((C103434sb) c0m4.get()), 36310894798571175L)) {
                            PlayerOrigin playerOriginA014 = c50927Oh9.A01(playerOrigin2);
                            set = this.A0A;
                            synchronized (set) {
                                zContains = set.contains(playerOriginA014.A00);
                            }
                        } else {
                            set = this.A09;
                            synchronized (set) {
                                zContains = set.contains(enumC51004OiO2);
                            }
                        }
                        if (zContains) {
                        }
                    }
                    i = -742232702;
                }
                C02M.A00(i);
            } finally {
            }
        } catch (Throwable th2) {
            C02M.A00(1197398932);
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(PlayerOrigin playerOrigin, EnumC51004OiO enumC51004OiO, C88d c88d, EnumC189278vs enumC189278vs, String str, String str2, String str3, String str4, boolean z, boolean z2) {
        InterfaceC55596RlJ interfaceC55596RlJ;
        boolean z3;
        C116265dO c116265dO;
        C115635cD c115635cD;
        C24750yX.A0G(str4, 6);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        if (str.length() == 0 || str2.length() == 0) {
            return;
        }
        if (C18N.A1X(C1CO.A03(), 72339885079137773L) && (c115635cD = ((FbVpsController) C273418w.A0D(this.A02)).A0Y) != null && c115635cD.A0P(str)) {
            return;
        }
        Uri uri = C0CP.A00;
        Uri uri2 = Uri.parse(str2);
        if (uri2 != null) {
            EnumC131996Jc enumC131996Jc = C131986Jb.A02(uri2) ? EnumC131996Jc.DASH_LIVE : str3.length() == 0 ? EnumC131996Jc.PROGRESSIVE : EnumC131996Jc.DASH_VOD;
            C24750yX.A0G(fbUserSessionA04, 0);
            C189218vm c189218vm = new C189218vm(fbUserSessionA04, playerOrigin, enumC51004OiO, c88d, enumC189278vs);
            C9HY c9hy = c189218vm.A08;
            boolean z4 = c9hy.A0D;
            C131986Jb c131986Jb = new C131986Jb(uri2, null, EnumC115985cs.GENERAL, enumC131996Jc, str, str3, playerOrigin.A00, str4, enumC51004OiO.toString(), C6J3.AUDIO_VIDEO.toString(), null, null, C05A.A0E(), -1, -1, -1, -1L, -1L, false, false, false, z, false, false);
            if (z2) {
                C115635cD c115635cDA08 = ((FbVpsController) C273418w.A0D(this.A02)).A08();
                interfaceC55596RlJ = (c115635cDA08 == null || (c116265dO = c115635cDA08.A06) == null) ? null : c116265dO.A02;
            } else {
                interfaceC55596RlJ = null;
            }
            EnumC115975cr enumC115975cr = EnumC115975cr.PREFETCH;
            EnumC139366fm enumC139366fmA00 = A00(c9hy.A04);
            C103414sZ c103414sZ = new C103414sZ();
            String strName = enumC189278vs.name();
            String strA04 = C24750yX.A04(((C2TX) C273418w.A0D(this.A00)).A02());
            boolean z5 = !c9hy.A0C;
            boolean z6 = c9hy.A09;
            C50927Oh9 c50927Oh9 = this.A08;
            if (enumC189278vs.ordinal() != 38 || !C18N.A1X(AbstractC165617oR.A0Q(c50927Oh9.A02), 72339494235211334L)) {
                z3 = z4;
            }
            ((FbVpsController) C273418w.A0D(this.A02)).A0F(new C139376fn(interfaceC55596RlJ, null, enumC115975cr, c103414sZ, enumC139366fmA00, c131986Jb, C0RG.A00, null, "", __redex_internal_original_name, strName, strA04, 0, -1, 0, 0, 0, 0L, -1L, -1L, false, false, false, z5, z6, false, z3), c189218vm);
        }
    }
}
