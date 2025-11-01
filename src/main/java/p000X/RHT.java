package p000X;

import android.net.Uri;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.google.common.base.Supplier;
import com.google.common.collect.CompactHashMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.MultimapBuilder$ArrayListSupplier;
import com.google.common.collect.Multimaps$CustomListMultimap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RHT implements InterfaceC56196Rxx {
    public float A00;
    public float A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC55766Rp1 A05;
    public C52703Prv A06;
    public Rl1 A07;
    public InterfaceC56086Rvb A08;
    public boolean A09;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v41, types: [X.Rl1] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.Pbw, X.RHS] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16, types: [X.Pby] */
    /* JADX WARN: Type inference failed for: r7v4, types: [X.RtK[], java.lang.Object[]] */
    @Override // p000X.InterfaceC56092Rvh
    public InterfaceC55962RtK AL2(C6LV c6lv) {
        int i;
        ?? pbw;
        C6LV c6lvA00 = c6lv;
        C132496Lc c132496Lc = c6lvA00.A03;
        AbstractC116205dI.A01(c132496Lc);
        Uri uri = c132496Lc.A01;
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.equals("ssai")) {
            String str = c132496Lc.A06;
            if (!AbstractC57752iI.A00(str, AbstractC93724aA.A00(962))) {
                int iA03 = Util.A03(uri, str);
                if (c132496Lc.A00 != -9223372036854775807L) {
                    InterfaceC55842Rqp interfaceC55842Rqp = this.A06.A04;
                    if (interfaceC55842Rqp instanceof RIH) {
                        RIH rih = (RIH) interfaceC55842Rqp;
                        synchronized (rih) {
                            rih.A01 = 1;
                        }
                    }
                }
                try {
                    C52703Prv c52703Prv = this.A06;
                    Map map = c52703Prv.A06;
                    Integer numValueOf = Integer.valueOf(iA03);
                    InterfaceC56092Rvh interfaceC56092Rvh = (InterfaceC56092Rvh) map.get(numValueOf);
                    if (interfaceC56092Rvh == null) {
                        Map map2 = c52703Prv.A07;
                        Supplier re7 = (Supplier) map2.get(numValueOf);
                        if (re7 == null) {
                            InterfaceC55766Rp1 interfaceC55766Rp1 = c52703Prv.A01;
                            AbstractC116205dI.A01(interfaceC55766Rp1);
                            re7 = iA03 != 0 ? iA03 != 1 ? iA03 != 2 ? iA03 != 3 ? new RE7(interfaceC55766Rp1, c52703Prv, 3) : new RE8(Class.forName("fb.androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC56092Rvh.class), 11) : new RE7(interfaceC55766Rp1, Class.forName("fb.androidx.media3.exoplayer.hls.HlsMediaSource$Factory").asSubclass(InterfaceC56092Rvh.class), 2) : new RE7(interfaceC55766Rp1, Class.forName("fb.androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC56092Rvh.class), 1) : new RE7(interfaceC55766Rp1, Class.forName("fb.androidx.media3.exoplayer.dash.DashMediaSource$Factory").asSubclass(InterfaceC56092Rvh.class), 0);
                            map2.put(numValueOf, re7);
                        }
                        interfaceC56092Rvh = (InterfaceC56092Rvh) re7.get();
                        Rl0 rl0 = c52703Prv.A02;
                        if (rl0 != null) {
                            interfaceC56092Rvh.CyZ(rl0);
                        }
                        Rl1 rl1 = c52703Prv.A03;
                        if (rl1 != null) {
                            interfaceC56092Rvh.D0w(rl1);
                        }
                        interfaceC56092Rvh.D50(c52703Prv.A05);
                        interfaceC56092Rvh.ASu(c52703Prv.A08);
                        interfaceC56092Rvh.ASv(c52703Prv.A00);
                        map.put(numValueOf, interfaceC56092Rvh);
                    }
                    C132516Le c132516Le = c6lvA00.A02;
                    C132476La c132476La = new C132476La(c132516Le);
                    if (c132516Le.A04 == -9223372036854775807L) {
                        c132476La.A04 = this.A04;
                    }
                    if (c132516Le.A01 == -3.4028235E38f) {
                        c132476La.A01 = this.A01;
                    }
                    if (c132516Le.A00 == -3.4028235E38f) {
                        c132476La.A00 = this.A00;
                    }
                    if (c132516Le.A03 == -9223372036854775807L) {
                        c132476La.A03 = this.A03;
                    }
                    if (c132516Le.A02 == -9223372036854775807L) {
                        c132476La.A02 = this.A02;
                    }
                    C132516Le c132516Le2 = new C132516Le(c132476La);
                    if (!c132516Le2.equals(c132516Le)) {
                        C6LX c6lx = new C6LX(c6lvA00);
                        c6lx.A04 = new C132476La(c132516Le2);
                        c6lvA00 = c6lx.A00();
                    }
                    InterfaceC55962RtK interfaceC55962RtKAL2 = interfaceC56092Rvh.AL2(c6lvA00);
                    ImmutableList immutableList = c6lvA00.A03.A03;
                    InterfaceC55962RtK interfaceC55962RtK = interfaceC55962RtKAL2;
                    if (!immutableList.isEmpty()) {
                        int size = immutableList.size() + 1;
                        ?? r7 = new InterfaceC55962RtK[size];
                        r7[0] = interfaceC55962RtKAL2;
                        for (int i2 = 0; i2 < immutableList.size(); i2++) {
                            if (this.A09) {
                                C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                c133136NoA0M.A02(((C157257Zc) immutableList.get(i2)).A06);
                                c133136NoA0M.A0Y = ((C157257Zc) immutableList.get(i2)).A05;
                                c133136NoA0M.A0K = ((C157257Zc) immutableList.get(i2)).A01;
                                c133136NoA0M.A0H = ((C157257Zc) immutableList.get(i2)).A00;
                                c133136NoA0M.A0X = ((C157257Zc) immutableList.get(i2)).A04;
                                c133136NoA0M.A0W = ((C157257Zc) immutableList.get(i2)).A03;
                                final C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                RHV rhv = new RHV(this.A05, new InterfaceC55842Rqp() { // from class: X.RIG
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // p000X.InterfaceC55842Rqp
                                    public final InterfaceC55963RtL[] AKL() {
                                        C54658RHi c54658RHi;
                                        RHT rht = this;
                                        C132756Mc c132756Mc = c132756McA0O;
                                        if (rht.A08.DEF(c132756Mc)) {
                                            InterfaceC55843Rqq interfaceC55843RqqAJA = rht.A08.AJA(c132756Mc);
                                            C54659RHj c54659RHj = new C54659RHj();
                                            c54659RHj.A05 = interfaceC55843RqqAJA;
                                            c54659RHj.A07 = Util.A07;
                                            c54659RHj.A03 = AbstractC50863Ofy.A0Q();
                                            c54659RHj.A06 = AnonymousClass001.A0t();
                                            c54659RHj.A01 = 0;
                                            c54659RHj.A08 = Util.A0B;
                                            c54659RHj.A02 = -9223372036854775807L;
                                            c54658RHi = c54659RHj;
                                        } else {
                                            C54658RHi c54658RHi2 = new C54658RHi();
                                            c54658RHi2.A00 = c132756Mc;
                                            c54658RHi = c54658RHi2;
                                        }
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        return new InterfaceC55963RtL[]{c54658RHi};
                                    }

                                    @Override // p000X.InterfaceC55842Rqp
                                    public /* synthetic */ InterfaceC55963RtL[] AKM(Uri uri2, Map map3) {
                                        return AKL();
                                    }
                                });
                                if (this.A08.DEF(c132756McA0O)) {
                                    C133136No c133136NoA0N = AbstractC50863Ofy.A0N(c132756McA0O);
                                    c133136NoA0N.A02("application/x-media3-cues");
                                    c133136NoA0N.A0U = c132756McA0O.A0b;
                                    c133136NoA0N.A06 = this.A08.AhR(c132756McA0O);
                                    c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0N);
                                }
                                rhv.A00 = c132756McA0O;
                                Rl1 rl12 = this.A07;
                                if (rl12 != null) {
                                    rhv.A03 = rl12;
                                }
                                i = i2 + 1;
                                String string = ((C157257Zc) immutableList.get(i2)).A02.toString();
                                C6LX c6lx2 = new C6LX();
                                c6lx2.A01 = string == null ? null : Uri.parse(string);
                                pbw = rhv.AL2(c6lx2.A00());
                            } else {
                                InterfaceC55766Rp1 interfaceC55766Rp12 = this.A05;
                                AbstractC116205dI.A01(interfaceC55766Rp12);
                                RHY rhy = new RHY();
                                ?? r0 = this.A07;
                                if (r0 != 0) {
                                    rhy = r0;
                                }
                                i = i2 + 1;
                                C157257Zc c157257Zc = (C157257Zc) immutableList.get(i2);
                                pbw = new Pbw();
                                pbw.A04 = interfaceC55766Rp12;
                                pbw.A00 = -9223372036854775807L;
                                pbw.A06 = rhy;
                                pbw.A07 = true;
                                C6LX c6lx3 = new C6LX();
                                c6lx3.A01 = Uri.EMPTY;
                                Uri uri2 = c157257Zc.A02;
                                c6lx3.A01(uri2.toString());
                                c6lx3.A07 = ImmutableList.copyOf((Collection) ImmutableList.m411of((Object) c157257Zc));
                                c6lx3.A08 = null;
                                C6LV c6lvA002 = c6lx3.A00();
                                pbw.A02 = c6lvA002;
                                C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                                String str2 = c157257Zc.A06;
                                if (str2 == null) {
                                    str2 = "text/x-unknown";
                                }
                                c133136NoA0M2.A02(str2);
                                c133136NoA0M2.A0Y = c157257Zc.A05;
                                c133136NoA0M2.A0K = c157257Zc.A01;
                                c133136NoA0M2.A0H = c157257Zc.A00;
                                c133136NoA0M2.A0X = c157257Zc.A04;
                                String str3 = c157257Zc.A03;
                                if (str3 == null) {
                                    str3 = null;
                                }
                                c133136NoA0M2.A0W = str3;
                                pbw.A01 = AbstractC50863Ofy.A0O(c133136NoA0M2);
                                pbw.A05 = new C53717QYy(uri2, null, null, Collections.emptyMap(), null, 1, 1, 0L, 0L, -1L);
                                pbw.A03 = new C51419Ot1(c6lvA002, -9223372036854775807L, true, false);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            r7[i] = pbw;
                        }
                        C6LV c6lv2 = C52125Pbz.A0A;
                        C53281QAi c53281QAi = new C53281QAi();
                        C52125Pbz c52125Pbz = new C52125Pbz();
                        c52125Pbz.A08 = r7;
                        c52125Pbz.A02 = c53281QAi;
                        c52125Pbz.A04 = AnonymousClass001.A0v(Arrays.asList(r7));
                        c52125Pbz.A00 = -1;
                        c52125Pbz.A05 = AnonymousClass001.A0u(size);
                        for (int i3 = 0; i3 < size; i3++) {
                            c52125Pbz.A05.add(AnonymousClass001.A0t());
                        }
                        c52125Pbz.A07 = new Timeline[size];
                        c52125Pbz.A09 = new long[0][];
                        c52125Pbz.A06 = AnonymousClass001.A0w();
                        CompactHashMap compactHashMap = new CompactHashMap(8);
                        MultimapBuilder$ArrayListSupplier multimapBuilder$ArrayListSupplier = new MultimapBuilder$ArrayListSupplier();
                        multimapBuilder$ArrayListSupplier.expectedValuesPerKey = 2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c52125Pbz.A01 = new Multimaps$CustomListMultimap(multimapBuilder$ArrayListSupplier, compactHashMap);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC55962RtK = c52125Pbz;
                    }
                    C7AR c7ar = c6lvA00.A00;
                    long j = c7ar.A01;
                    if (j == 0 && c7ar.A00 == Long.MIN_VALUE && !c7ar.A03) {
                        return interfaceC55962RtK;
                    }
                    AbstractC116205dI.A01(interfaceC55962RtK);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC116205dI.A05(C18O.A1S((j > 0L ? 1 : (j == 0L ? 0 : -1))));
                    long j2 = c7ar.A00;
                    boolean z = c7ar.A04;
                    boolean z2 = c7ar.A03;
                    boolean z3 = c7ar.A02;
                    Pc0 pc0 = new Pc0();
                    pc0.A04 = interfaceC55962RtK;
                    pc0.A01 = j;
                    pc0.A00 = j2;
                    pc0.A06 = z;
                    pc0.A08 = z2;
                    pc0.A07 = z3;
                    pc0.A05 = AnonymousClass001.A0t();
                    pc0.A02 = new C6LW();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return pc0;
                } catch (ClassNotFoundException e) {
                    throw new IllegalStateException(e);
                }
            }
        }
        AbstractC116205dI.A01(null);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56092Rvh
    @Deprecated
    public /* bridge */ /* synthetic */ void ASu(boolean z) {
        this.A09 = z;
        C52703Prv c52703Prv = this.A06;
        c52703Prv.A08 = z;
        RIH rih = (RIH) c52703Prv.A04;
        synchronized (rih) {
            rih.A04 = z;
        }
        Iterator itA0u = C18O.A0u(c52703Prv.A06);
        while (itA0u.hasNext()) {
            ((InterfaceC56092Rvh) itA0u.next()).ASu(z);
        }
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* bridge */ /* synthetic */ void ASv(int i) {
        C52703Prv c52703Prv = this.A06;
        c52703Prv.A00 = i;
        RIH rih = (RIH) c52703Prv.A04;
        synchronized (rih) {
            rih.A00 = i;
        }
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* bridge */ /* synthetic */ void CyZ(Rl0 rl0) {
        C52703Prv c52703Prv = this.A06;
        AbstractC116205dI.A03(rl0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        c52703Prv.A02 = rl0;
        Iterator itA0u = C18O.A0u(c52703Prv.A06);
        while (itA0u.hasNext()) {
            ((InterfaceC56092Rvh) itA0u.next()).CyZ(rl0);
        }
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* bridge */ /* synthetic */ void D0w(Rl1 rl1) {
        AbstractC116205dI.A03(rl1, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.A07 = rl1;
        C52703Prv c52703Prv = this.A06;
        c52703Prv.A03 = rl1;
        Iterator itA0u = C18O.A0u(c52703Prv.A06);
        while (itA0u.hasNext()) {
            ((InterfaceC56092Rvh) itA0u.next()).D0w(rl1);
        }
    }

    @Override // p000X.InterfaceC56092Rvh
    public /* bridge */ /* synthetic */ void D50(InterfaceC56086Rvb interfaceC56086Rvb) {
        AbstractC116205dI.A01(interfaceC56086Rvb);
        this.A08 = interfaceC56086Rvb;
        C52703Prv c52703Prv = this.A06;
        c52703Prv.A05 = interfaceC56086Rvb;
        RIH rih = (RIH) c52703Prv.A04;
        synchronized (rih) {
            rih.A03 = interfaceC56086Rvb;
        }
        Iterator itA0u = C18O.A0u(c52703Prv.A06);
        while (itA0u.hasNext()) {
            ((InterfaceC56092Rvh) itA0u.next()).D50(interfaceC56086Rvb);
        }
    }
}
