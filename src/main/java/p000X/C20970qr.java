package p000X;

import android.app.Application;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0qr */
/* loaded from: classes.dex */
public final class C20970qr {
    public InterfaceC20940qo A01;
    public final EnumC20980qs A05;
    public InterfaceC20940qo A00 = new C269117a(this, 0);
    public final C20930qn A04 = new C20930qn();
    public Integer A02 = C0RG.A00;
    public boolean A03 = true;

    @NeverInline
    public static void A00(Application application, C20970qr c20970qr, C23030uQ c23030uQ, int i) {
        c20970qr.A01 = new C269417d(application, c23030uQ, i);
    }

    @NeverInline
    public static void A01(EnumC20320pd enumC20320pd, C20970qr c20970qr, int i) {
        c20970qr.A06(enumC20320pd, new C17Z(i));
    }

    @NeverInline
    public static void A02(C20970qr c20970qr, int i) {
        c20970qr.A00 = new C17Z(i);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qq] */
    public C20960qq A04() {
        final InterfaceC20940qo interfaceC20940qo = this.A00;
        final Integer num = this.A02;
        final EnumC20980qs enumC20980qs = this.A05;
        final boolean z = this.A03;
        final InterfaceC20940qo interfaceC20940qo2 = this.A01;
        final C20930qn c20930qn = this.A04;
        return new InterfaceC20950qp(c20930qn, interfaceC20940qo, interfaceC20940qo2, enumC20980qs, num, z) { // from class: X.0qq
            public final InterfaceC20940qo A00;
            public final EnumC20980qs A01;
            public final C20930qn A02;
            public final InterfaceC20940qo A03;
            public final Integer A04;
            public final boolean A05;

            @Override // p000X.InterfaceC20950qp
            public EnumC20980qs B1U() {
                return this.A01;
            }

            @Override // p000X.InterfaceC20950qp
            public Integer BOa() {
                return this.A04;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x00c2 A[Catch: all -> 0x01f7, LOOP:0: B:25:0x00bc->B:27:0x00c2, LOOP_END, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00e2 A[Catch: all -> 0x01f7, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0100 A[Catch: all -> 0x01f7, LOOP:2: B:40:0x00fa->B:42:0x0100, LOOP_END, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x0120 A[Catch: all -> 0x01f7, LOOP:3: B:44:0x011a->B:46:0x0120, LOOP_END, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:50:0x0136 A[Catch: all -> 0x01f7, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0154 A[Catch: all -> 0x01f7, LOOP:5: B:54:0x014e->B:56:0x0154, LOOP_END, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:60:0x0177 A[Catch: all -> 0x01f7, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0195 A[Catch: all -> 0x01f7, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01b3 A[Catch: all -> 0x01f7, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x01d1 A[Catch: all -> 0x01f7, TryCatch #2 {all -> 0x01f7, blocks: (B:10:0x0044, B:11:0x0046, B:14:0x0057, B:16:0x005b, B:18:0x006d, B:19:0x0085, B:21:0x0095, B:23:0x0099, B:28:0x00cc, B:29:0x00ce, B:90:0x01f6, B:24:0x009e, B:25:0x00bc, B:27:0x00c2, B:33:0x00d6, B:34:0x00dc, B:36:0x00e2, B:38:0x00f0, B:39:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x0114, B:44:0x011a, B:46:0x0120, B:47:0x012a, B:48:0x0130, B:50:0x0136, B:52:0x0144, B:53:0x0148, B:54:0x014e, B:56:0x0154, B:57:0x016b, B:58:0x0171, B:60:0x0177, B:62:0x0185, B:63:0x0189, B:64:0x018f, B:66:0x0195, B:68:0x01a3, B:69:0x01a7, B:70:0x01ad, B:72:0x01b3, B:74:0x01c1, B:75:0x01c5, B:76:0x01cb, B:78:0x01d1, B:80:0x01df, B:81:0x01e3), top: B:98:0x0044 }] */
            @Override // p000X.InterfaceC20950qp
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void BTN(final C21070r1 c21070r1) {
                Iterator it;
                Iterator it2;
                Iterator it3;
                Iterator it4;
                Iterator it5;
                Iterator it6;
                Iterator it7;
                Iterator it8;
                int i;
                final C19740oc c19740ocA04 = c21070r1.A09;
                if (c19740ocA04 == null) {
                    c19740ocA04 = c21070r1.A04();
                }
                InterfaceC21340rU interfaceC21340rU = (InterfaceC21340rU) this.A03.AJC(c21070r1);
                final int i2 = 0;
                final int i3 = 1;
                if (interfaceC21340rU == null) {
                    A00("Detector is null");
                    C18960nH.A0O("lacrima", "DetectorConfig.init failed (detector): %s", getClass().getSimpleName());
                    return;
                }
                EnumC22360tE name = interfaceC21340rU.getName();
                AbstractC11170Te.A02(AbstractC10760Rg.A0Z("init.", name.mName), -1766607885);
                try {
                    synchronized (c19740ocA04.A03) {
                        try {
                            c19740ocA04.A07.add(interfaceC21340rU);
                            c19740ocA04.A06.put(name, new Object());
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    InterfaceC20940qo interfaceC20940qo3 = this.A00;
                    if (interfaceC20940qo3 != null) {
                        C23050uS c23050uS = (C23050uS) c21070r1.A06().get();
                        AbstractC23080uV abstractC23080uV = (AbstractC23080uV) interfaceC20940qo3.AJC(c21070r1);
                        if (abstractC23080uV == null) {
                            A00("Mixer is null");
                            C18960nH.A0O("lacrima", "DetectorConfig.init failed (mixer): %s", getClass().getSimpleName());
                            i = -1095190557;
                        } else {
                            if (c23050uS.A03.add(abstractC23080uV.getClass().toString())) {
                                if (c23050uS.A04) {
                                    c23050uS.A02.add(abstractC23080uV);
                                } else {
                                    synchronized (C23050uS.A08) {
                                        try {
                                            c23050uS.A02.add(abstractC23080uV);
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                            boolean z2 = this.A05;
                            c19740ocA04.A0B(new C21010qv(c21070r1, z2), enumC20320pd, interfaceC21340rU);
                            EnumC20320pd enumC20320pd2 = EnumC20320pd.LARGE_REPORT;
                            c19740ocA04.A0B(new C21010qv(c21070r1, z2), enumC20320pd2, interfaceC21340rU);
                            final C20930qn c20930qn2 = this.A02;
                            it = c20930qn2.A03.iterator();
                            while (it.hasNext()) {
                                c19740ocA04.A07((InterfaceC13230bV) it.next(), enumC20320pd, interfaceC21340rU);
                            }
                            it2 = c20930qn2.A02.iterator();
                            while (it2.hasNext()) {
                                InterfaceC13230bV interfaceC13230bV = (InterfaceC13230bV) ((InterfaceC20940qo) it2.next()).AJC(c21070r1);
                                if (interfaceC13230bV != null) {
                                    c19740ocA04.A07(interfaceC13230bV, enumC20320pd, interfaceC21340rU);
                                }
                            }
                            for (final InterfaceC20940qo interfaceC20940qo4 : c20930qn2.A04) {
                                final InterfaceC19730ob interfaceC19730ob = new InterfaceC19730ob(c19740ocA04, c20930qn2, interfaceC20940qo4, c21070r1, i2) { // from class: X.18J

                                    /* renamed from: $t */
                                    public final int f85$t;
                                    public final Object A00;
                                    public final Object A01;
                                    public final Object A02;
                                    public final Object A03;

                                    {
                                        this.f85$t = i2;
                                        this.A00 = c20930qn2;
                                        this.A02 = interfaceC20940qo4;
                                        this.A03 = c21070r1;
                                        this.A01 = c19740ocA04;
                                    }

                                    @Override // p000X.InterfaceC19730ob
                                    public void CI5(EnumC20320pd enumC20320pd3, InterfaceC21340rU interfaceC21340rU2) {
                                        C19740oc c19740oc;
                                        EnumC20320pd enumC20320pd4;
                                        int i4 = this.f85$t;
                                        InterfaceC13230bV interfaceC13230bV2 = (InterfaceC13230bV) ((InterfaceC20940qo) this.A02).AJC((C21070r1) this.A03);
                                        if (i4 != 0) {
                                            if (interfaceC13230bV2 == null) {
                                                return;
                                            }
                                            c19740oc = (C19740oc) this.A01;
                                            enumC20320pd4 = EnumC20320pd.LARGE_REPORT;
                                        } else {
                                            if (interfaceC13230bV2 == null) {
                                                return;
                                            }
                                            c19740oc = (C19740oc) this.A01;
                                            enumC20320pd4 = EnumC20320pd.CRITICAL_REPORT;
                                        }
                                        c19740oc.A07(interfaceC13230bV2, enumC20320pd4, interfaceC21340rU2);
                                    }
                                };
                                c19740ocA04.A0C(new InterfaceC19730ob(interfaceC19730ob) { // from class: X.0r4
                                    public boolean A00;
                                    public final InterfaceC19730ob A01;

                                    @Override // p000X.InterfaceC19730ob
                                    public void CI5(EnumC20320pd enumC20320pd3, InterfaceC21340rU interfaceC21340rU2) {
                                        if (this.A00) {
                                            return;
                                        }
                                        this.A00 = true;
                                        this.A01.CI5(enumC20320pd3, interfaceC21340rU2);
                                    }

                                    {
                                        this.A01 = interfaceC19730ob;
                                    }
                                }, enumC20320pd, interfaceC21340rU);
                            }
                            it3 = c20930qn2.A08.iterator();
                            while (it3.hasNext()) {
                                c19740ocA04.A07((InterfaceC13230bV) it3.next(), enumC20320pd2, interfaceC21340rU);
                            }
                            it4 = c20930qn2.A07.iterator();
                            while (it4.hasNext()) {
                                InterfaceC13230bV interfaceC13230bV2 = (InterfaceC13230bV) ((InterfaceC20940qo) it4.next()).AJC(c21070r1);
                                if (interfaceC13230bV2 != null) {
                                    c19740ocA04.A07(interfaceC13230bV2, enumC20320pd2, interfaceC21340rU);
                                }
                            }
                            for (final InterfaceC20940qo interfaceC20940qo5 : c20930qn2.A09) {
                                final C19740oc c19740oc = c19740ocA04;
                                final InterfaceC19730ob interfaceC19730ob2 = new InterfaceC19730ob(c19740oc, c20930qn2, interfaceC20940qo5, c21070r1, i3) { // from class: X.18J

                                    /* renamed from: $t */
                                    public final int f85$t;
                                    public final Object A00;
                                    public final Object A01;
                                    public final Object A02;
                                    public final Object A03;

                                    {
                                        this.f85$t = i3;
                                        this.A00 = c20930qn2;
                                        this.A02 = interfaceC20940qo5;
                                        this.A03 = c21070r1;
                                        this.A01 = c19740oc;
                                    }

                                    @Override // p000X.InterfaceC19730ob
                                    public void CI5(EnumC20320pd enumC20320pd3, InterfaceC21340rU interfaceC21340rU2) {
                                        C19740oc c19740oc2;
                                        EnumC20320pd enumC20320pd4;
                                        int i4 = this.f85$t;
                                        InterfaceC13230bV interfaceC13230bV22 = (InterfaceC13230bV) ((InterfaceC20940qo) this.A02).AJC((C21070r1) this.A03);
                                        if (i4 != 0) {
                                            if (interfaceC13230bV22 == null) {
                                                return;
                                            }
                                            c19740oc2 = (C19740oc) this.A01;
                                            enumC20320pd4 = EnumC20320pd.LARGE_REPORT;
                                        } else {
                                            if (interfaceC13230bV22 == null) {
                                                return;
                                            }
                                            c19740oc2 = (C19740oc) this.A01;
                                            enumC20320pd4 = EnumC20320pd.CRITICAL_REPORT;
                                        }
                                        c19740oc2.A07(interfaceC13230bV22, enumC20320pd4, interfaceC21340rU2);
                                    }
                                };
                                c19740ocA04.A0C(new InterfaceC19730ob(interfaceC19730ob2) { // from class: X.0r4
                                    public boolean A00;
                                    public final InterfaceC19730ob A01;

                                    @Override // p000X.InterfaceC19730ob
                                    public void CI5(EnumC20320pd enumC20320pd3, InterfaceC21340rU interfaceC21340rU2) {
                                        if (this.A00) {
                                            return;
                                        }
                                        this.A00 = true;
                                        this.A01.CI5(enumC20320pd3, interfaceC21340rU2);
                                    }

                                    {
                                        this.A01 = interfaceC19730ob2;
                                    }
                                }, enumC20320pd2, interfaceC21340rU);
                            }
                            it5 = c20930qn2.A01.iterator();
                            while (it5.hasNext()) {
                                InterfaceC19730ob interfaceC19730ob3 = (InterfaceC19730ob) ((InterfaceC20940qo) it5.next()).AJC(c21070r1);
                                if (interfaceC19730ob3 != null) {
                                    c19740ocA04.A0C(interfaceC19730ob3, enumC20320pd, interfaceC21340rU);
                                }
                            }
                            it6 = c20930qn2.A00.iterator();
                            while (it6.hasNext()) {
                                InterfaceC19730ob interfaceC19730ob4 = (InterfaceC19730ob) ((InterfaceC20940qo) it6.next()).AJC(c21070r1);
                                if (interfaceC19730ob4 != null) {
                                    c19740ocA04.A0B(interfaceC19730ob4, enumC20320pd, interfaceC21340rU);
                                }
                            }
                            it7 = c20930qn2.A06.iterator();
                            while (it7.hasNext()) {
                                InterfaceC19730ob interfaceC19730ob5 = (InterfaceC19730ob) ((InterfaceC20940qo) it7.next()).AJC(c21070r1);
                                if (interfaceC19730ob5 != null) {
                                    c19740ocA04.A0C(interfaceC19730ob5, enumC20320pd2, interfaceC21340rU);
                                }
                            }
                            it8 = c20930qn2.A05.iterator();
                            while (it8.hasNext()) {
                                InterfaceC19730ob interfaceC19730ob6 = (InterfaceC19730ob) ((InterfaceC20940qo) it8.next()).AJC(c21070r1);
                                if (interfaceC19730ob6 != null) {
                                    c19740ocA04.A0B(interfaceC19730ob6, enumC20320pd2, interfaceC21340rU);
                                }
                            }
                            interfaceC21340rU.start();
                            i = -2012532271;
                        }
                    } else {
                        EnumC20320pd enumC20320pd3 = EnumC20320pd.CRITICAL_REPORT;
                        boolean z22 = this.A05;
                        c19740ocA04.A0B(new C21010qv(c21070r1, z22), enumC20320pd3, interfaceC21340rU);
                        EnumC20320pd enumC20320pd22 = EnumC20320pd.LARGE_REPORT;
                        c19740ocA04.A0B(new C21010qv(c21070r1, z22), enumC20320pd22, interfaceC21340rU);
                        final C20930qn c20930qn22 = this.A02;
                        it = c20930qn22.A03.iterator();
                        while (it.hasNext()) {
                        }
                        it2 = c20930qn22.A02.iterator();
                        while (it2.hasNext()) {
                        }
                        while (r1.hasNext()) {
                        }
                        it3 = c20930qn22.A08.iterator();
                        while (it3.hasNext()) {
                        }
                        it4 = c20930qn22.A07.iterator();
                        while (it4.hasNext()) {
                        }
                        while (r1.hasNext()) {
                        }
                        it5 = c20930qn22.A01.iterator();
                        while (it5.hasNext()) {
                        }
                        it6 = c20930qn22.A00.iterator();
                        while (it6.hasNext()) {
                        }
                        it7 = c20930qn22.A06.iterator();
                        while (it7.hasNext()) {
                        }
                        it8 = c20930qn22.A05.iterator();
                        while (it8.hasNext()) {
                        }
                        interfaceC21340rU.start();
                        i = -2012532271;
                    }
                    AbstractC11170Te.A00(i);
                } catch (Throwable th3) {
                    AbstractC11170Te.A00(-1128163010);
                    throw th3;
                }
            }

            {
                this.A03 = interfaceC20940qo;
                this.A04 = num;
                this.A01 = enumC20980qs;
                this.A05 = z;
                this.A00 = interfaceC20940qo2;
                this.A02 = c20930qn;
            }

            @NeverInline
            private void A00(String str) {
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("Message", str);
                AbstractC23000uN.A01("ConfigName", this.A01.toString(), mapA0w).C3q("DetectorConfigException", AnonymousClass001.A0T("Exception when initializing detector"), mapA0w);
            }
        };
    }

    public void A05(EnumC20320pd enumC20320pd, InterfaceC20940qo interfaceC20940qo) {
        List list;
        if (interfaceC20940qo != null) {
            C20930qn c20930qn = this.A04;
            if (enumC20320pd == EnumC20320pd.CRITICAL_REPORT) {
                list = c20930qn.A02;
            } else {
                if (enumC20320pd != EnumC20320pd.LARGE_REPORT) {
                    throw AnonymousClass001.A0P("Unknown ReportCategory");
                }
                list = c20930qn.A07;
            }
            list.add(interfaceC20940qo);
        }
    }

    public void A06(EnumC20320pd enumC20320pd, InterfaceC20940qo interfaceC20940qo) {
        List list;
        if (interfaceC20940qo != null) {
            C20930qn c20930qn = this.A04;
            if (enumC20320pd == EnumC20320pd.CRITICAL_REPORT) {
                list = c20930qn.A04;
            } else {
                if (enumC20320pd != EnumC20320pd.LARGE_REPORT) {
                    throw AnonymousClass001.A0P("Unknown ReportCategory");
                }
                list = c20930qn.A09;
            }
            list.add(interfaceC20940qo);
        }
    }

    public C20970qr(EnumC20980qs enumC20980qs) {
        this.A05 = enumC20980qs;
    }

    public static void A03(C20970qr c20970qr, C0r3 c0r3) {
        c0r3.A02(c20970qr.A04());
    }
}
