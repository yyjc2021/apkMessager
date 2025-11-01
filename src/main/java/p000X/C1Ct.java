package p000X;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Ct */
/* loaded from: classes2.dex */
public final class C1Ct {
    public volatile C1G3 A0B;
    public volatile Integer A0E;
    public volatile Locale A0G;
    public final C0M4 A04 = new C271818c(67278);
    public final C0M4 A03 = new C271818c(67276);
    public final C0M4 A08 = new C271818c(65857);
    public final C0M4 A06 = new C271918d(16927);
    public final C0M4 A02 = new C271918d(65579);
    public final C0M4 A05 = new C271818c(68435);
    public final C0M4 A0A = new C271818c(16469);
    public final C0M4 A01 = new C271918d(16441);
    public final C0M4 A00 = new C271818c(65816);
    public final C0M4 A09 = new C271818c(66013);
    public final C0M4 A07 = new C271818c(65578);
    public volatile boolean A0H = false;
    public volatile SettableFuture A0D = new SettableFuture();
    public volatile Locale A0F = Locale.ROOT;
    public volatile SettableFuture A0C = new SettableFuture();

    public static void A00(C1Ct c1Ct, Integer num, Locale locale) {
        C55112dI c55112dI;
        String str;
        Integer num2;
        CallableC55152dM callableC55152dM;
        ListenableFuture listenableFutureSubmit;
        int i;
        String str2;
        C0M4 c0m4 = c1Ct.A08;
        if (((C1FG) c0m4.get()).A01(locale)) {
            c55112dI = (C55112dI) c1Ct.A02.get();
            str = "downloaded";
        } else {
            C1FG c1fg = (C1FG) c0m4.get();
            C24750yX.A0G(locale, 0);
            C1FG.A00(c1fg, C0RG.A00, locale);
            c55112dI = null;
            str = "none";
        }
        SettableFuture settableFuture = new SettableFuture();
        c1Ct.A0C.setFuture(settableFuture);
        c1Ct.A0C = settableFuture;
        if (c55112dI != null) {
            ((C55122dJ) ((C4DS) c55112dI.A00.get())).A00.A00.get();
            num2 = C0RG.A00;
        } else {
            num2 = C0RG.A0N;
        }
        c1Ct.A0E = num2;
        c1Ct.A0G = locale;
        if ("none".equals(str)) {
            callableC55152dM = null;
            listenableFutureSubmit = C1FJ.A01;
        } else {
            C1FM c1fm = (C1FM) c1Ct.A03.get();
            C24750yX.A0G(num2, 0);
            C24750yX.A0G(locale, 1);
            C24750yX.A0G(num, 2);
            C1FM.A00(c1fm).markerStart(30474250);
            C1FM.A00(c1fm).markerAnnotate(30474250, "resource_format", AbstractC55142dL.A00(num2));
            C1FM.A00(c1fm).markerAnnotate(30474250, "locale", locale.toString());
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA00 = C1FM.A00(c1fm);
            switch (num.intValue()) {
                case 0:
                    str2 = "init";
                    break;
                case 1:
                    str2 = "update_language";
                    break;
                case 2:
                    str2 = "use_english";
                    break;
                case 3:
                    str2 = "manual_retry";
                    break;
                default:
                    str2 = "auto_retry";
                    break;
            }
            lightweightQuickPerformanceLoggerA00.markerAnnotate(30474250, "loading_reason", str2);
            c1fm.A00 = true;
            C4MP c4mp = (C4MP) c1Ct.A06.get();
            if (c55112dI == null) {
                Preconditions.checkNotNull(c55112dI);
                throw C0RU.createAndThrow();
            }
            AbstractC272018e.A0F(c4mp);
            try {
                callableC55152dM = new CallableC55152dM(c55112dI, locale);
                AbstractC272018e.A0D();
                listenableFutureSubmit = ((AnonymousClass469) callableC55152dM.A00.get()).submit(callableC55152dM);
                C1E6.A0E(callableC55152dM, listenableFutureSubmit, C1E5.A01);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        C1E6.A0E(new C4LW() { // from class: X.1FL
            public final /* synthetic */ CallableC55152dM A01;
            public final /* synthetic */ Integer A02;
            public final /* synthetic */ String A03;
            public final /* synthetic */ Locale A04;

            public C1FL(CallableC55152dM callableC55152dM2, Integer num22, String str3, Locale locale2) {
                str = str3;
                locale = locale2;
                num = num22;
                callableC55152dM = callableC55152dM2;
            }

            @Override // p000X.C4LW
            public void onFailure(final Throwable th2) {
                final C1Ct c1Ct2 = this.A00;
                final String str3 = str;
                final Locale locale2 = locale;
                final Integer num3 = num;
                synchronized (c1Ct2) {
                    if (locale2 != c1Ct2.A0G) {
                        return;
                    }
                    ((C28521Fb) c1Ct2.A00.get()).A00("logResourceLoadFailure", new Runnable() { // from class: X.3aB
                        public static final String __redex_internal_original_name = "StringResourcesDelegateImpl$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1Ct c1Ct3 = c1Ct2;
                            String str4 = str3;
                            Locale locale3 = locale2;
                            ((C1OC) c1Ct3.A04.get()).A00(num3, str4, th2, locale3, false);
                        }
                    });
                    C1FM c1fm2 = (C1FM) c1Ct2.A03.get();
                    C24750yX.A0G(th2, 0);
                    if (c1fm2.A00) {
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLoggerA002 = C1FM.A00(c1fm2);
                        String message = th2.getMessage();
                        if (message == null) {
                            message = StrictModeDI.empty;
                        }
                        lightweightQuickPerformanceLoggerA002.markerAnnotate(30474250, "error_message", message);
                        C1FM.A00(c1fm2).markerEnd(30474250, (short) 3);
                        ((InterfaceC16420iF) C273418w.A0D(c1fm2.A01)).Bia("StringsResult", "FAIL");
                        c1fm2.A00 = false;
                    }
                    c1Ct2.A0C.set(new C28551Ff(false, th2));
                }
            }

            /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
                jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.1Fc.<init>(X.1Ct, java.lang.Integer, java.lang.String, java.util.Locale):void, class status: NOT_LOADED
                	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
                	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
                	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
                	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
                	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
                	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
                	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
                	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
                */
            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(java.lang.Object r13) {
                /*
                    Method dump skipped, instructions count: 254
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000X.C1FL.onSuccess(java.lang.Object):void");
            }
        }, listenableFutureSubmit, (Executor) c1Ct.A01.get());
        ((InterfaceC16420iF) c1Ct.A09.get()).markerPoint("LanguagePackLoad_begin");
        C1FM c1fm2 = (C1FM) c1Ct.A03.get();
        C24750yX.A0G(locale2, 0);
        InterfaceC16420iF interfaceC16420iF = (InterfaceC16420iF) c1fm2.A01.A00.get();
        String string = locale2.toString();
        C24750yX.A0C(string);
        interfaceC16420iF.Bia("StringsLocale", string);
        C1FR c1fr = ((C1FN) c1Ct.A05.get()).A00;
        synchronized (c1fr) {
            C02M.A05("FrscLanguagePackLoader.load", -451822827);
            try {
                if (locale2.equals(c1fr.A00)) {
                    C18960nH.A0O("FrscLanguagePackLoader", "Current locale (%s) is same as last loaded locale (%s)", locale2, c1fr.A00);
                    i = -2016798702;
                } else {
                    C18960nH.A0O("FrscLanguagePackLoader", "Loading FRSC strings for locale (%s)", locale2);
                    c1fr.A00 = locale2;
                    C1FV c1fv = new Thread(locale2) { // from class: X.1FV
                        public static final String __redex_internal_original_name = "FrscLanguagePackLoader$LoaderThread";
                        public final Locale A00;

                        public C1FV(Locale locale2) {
                            this.A00 = locale2;
                        }

                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            Locale locale2;
                            AbstractC63072tH c1g2;
                            int i2;
                            Serializable serializable;
                            C02M.A05("FrscLanguagePackLoaderThread.run", 2037367011);
                            try {
                                C1FR c1fr2 = this.A01;
                                InterfaceC12750aj interfaceC12750aj = c1fr2.A04;
                                Object obj = interfaceC12750aj.get();
                                C24750yX.A0C(obj);
                                Context context = (Context) obj;
                                C24750yX.A0G(context, 0);
                                try {
                                    InputStream inputStreamOpen = context.getAssets().open("strings/default.frsc.xz", 0);
                                    C24750yX.A0C(inputStreamOpen);
                                    inputStreamOpen.close();
                                    Object obj2 = interfaceC12750aj.get();
                                    C24750yX.A0C(obj2);
                                    Object obj3 = c1fr2.A03.get();
                                    C24750yX.A0C(obj3);
                                    locale2 = this.A00;
                                    Object obj4 = c1fr2.A05.get();
                                    C24750yX.A0C(obj4);
                                    c1g2 = new C35S((Context) obj2, (C4DJ) obj4, (InterfaceC884049y) obj3, locale2);
                                } catch (IOException unused) {
                                    Context context2 = (Context) interfaceC12750aj.get();
                                    locale2 = this.A00;
                                    c1g2 = new AbstractC63072tH(context2, (C4DJ) c1fr2.A05.get(), locale2) { // from class: X.1G2
                                        public final Context A00;

                                        public C1G2(Context context22, C4DJ c4dj, Locale locale22) {
                                            super(context22, c4dj, locale22);
                                            this.A00 = context22;
                                        }

                                        @Override // p000X.AbstractC63072tH
                                        public MappedByteBuffer A01() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                                            try {
                                                AssetFileDescriptor assetFileDescriptorOpenFd = this.A00.getAssets().openFd("strings/default.frsc");
                                                try {
                                                    FileInputStream fileInputStreamCreateInputStream = assetFileDescriptorOpenFd.createInputStream();
                                                    try {
                                                        MappedByteBuffer map = fileInputStreamCreateInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
                                                        fileInputStreamCreateInputStream.close();
                                                        assetFileDescriptorOpenFd.close();
                                                        return map;
                                                    } finally {
                                                    }
                                                } finally {
                                                }
                                            } catch (IOException e) {
                                                throw C18N.A0r("Error loading default.frsc", e);
                                            }
                                        }
                                    };
                                }
                                C02M.A05("FrscLanguagePackLoaderImpl.load", 797482889);
                                try {
                                    C02M.A05("FrscLanguagePackLoaderImpl.loadEnglishStrings", 883595848);
                                    try {
                                        AtomicReference atomicReference = AbstractC63072tH.A05;
                                        if (((C1G3) atomicReference.get()) != null) {
                                            i2 = -1530997640;
                                        } else {
                                            C02M.A05("LoadMMapped", -73407653);
                                            try {
                                                MappedByteBuffer mappedByteBufferA01 = c1g2.A01();
                                                C18960nH.A0O("FrscLanguagePackLoader", "FRSC English strings buffer size - (limit : %d, capacity : %d)", Integer.valueOf(mappedByteBufferA01.limit()), Integer.valueOf(mappedByteBufferA01.capacity()));
                                                C02M.A00(-1275331628);
                                                String language = Locale.ENGLISH.getLanguage();
                                                C24750yX.A0C(language);
                                                if (!C1GT.A00(atomicReference, null, new C1GR(new C1GP(mappedByteBufferA01, language), c1g2.A00, "frsc"))) {
                                                    C18960nH.A0F("FrscLanguagePackLoader", "Failed to set FRSC English strings");
                                                }
                                                Object obj5 = atomicReference.get();
                                                AnonymousClass066.A00(obj5);
                                                C24750yX.A0C(obj5);
                                                i2 = 310145366;
                                            } catch (Throwable th2) {
                                                C02M.A00(1206268494);
                                                throw th2;
                                            }
                                        }
                                        C02M.A00(i2);
                                        Locale locale3 = Locale.US;
                                        Locale locale4 = c1g2.A01;
                                        if (!C24750yX.areEqual(locale3, locale4)) {
                                            Locale locale5 = Locale.ENGLISH;
                                            if (!C24750yX.areEqual(locale5, locale4)) {
                                                String country = locale4.getCountry();
                                                C24750yX.A0C(country);
                                                if (country.length() != 0) {
                                                    c1g2.A03 = AbstractC63072tH.A00(c1g2, C24750yX.A03(locale4));
                                                }
                                                if (!C24750yX.areEqual(locale4.getLanguage(), locale5.getLanguage())) {
                                                    String language2 = locale4.getLanguage();
                                                    C24750yX.A0C(language2);
                                                    c1g2.A04 = AbstractC63072tH.A00(c1g2, language2);
                                                }
                                            }
                                        }
                                        C02M.A00(661858504);
                                        synchronized (c1fr2) {
                                            try {
                                                AtomicReference atomicReference2 = c1fr2.A02;
                                                C1FV c1fv2 = (C1FV) atomicReference2.get();
                                                if (this != c1fv2) {
                                                    if (c1fv2 == null || (serializable = c1fv2.A00) == null) {
                                                        serializable = StrictModeDI.empty;
                                                    }
                                                    C18960nH.A0P("FrscLanguagePackLoader", "Another load for locale (%s) was kicked off. Ignoring the results of this load for locale (%s)", serializable, locale22);
                                                } else {
                                                    c1fr2.A01.set(c1g2);
                                                    C1GT.A00(atomicReference2, this, null);
                                                }
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                        C02M.A00(-846839441);
                                    } catch (Throwable th4) {
                                        C02M.A00(-1432057477);
                                        throw th4;
                                    }
                                } catch (Throwable th5) {
                                    C02M.A00(175042809);
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                C02M.A00(-964064247);
                                throw th6;
                            }
                        }
                    };
                    c1fv.setPriority(5);
                    c1fr.A02.set(c1fv);
                    c1fv.start();
                    i = -499857950;
                }
                C02M.A00(i);
            } catch (Throwable th2) {
                C02M.A00(336396998);
                throw th2;
            }
        }
    }

    public static void A01(C1Ct c1Ct, String str) {
        if (c1Ct.A0H) {
            return;
        }
        C02M.A07("StringResourcesDelegate.blockAndInitialize[%s]", str, -1209109326);
        try {
            c1Ct.A03();
            C02M.A00(-1056859422);
        } catch (Throwable th) {
            C02M.A00(565595014);
            throw th;
        }
    }

    public void A02() {
        A01(this, "updateLanguage");
        Locale localeA03 = ((C1D3) this.A0A.get()).A03();
        if (localeA03.equals(this.A0F)) {
            return;
        }
        synchronized (this) {
            if (!localeA03.equals(this.A0F)) {
                SettableFuture settableFutureA0f = C18N.A0f();
                this.A0D.setFuture(settableFutureA0f);
                this.A0D = settableFutureA0f;
                this.A0F = localeA03;
                A00(this, C0RG.A01, localeA03);
            }
        }
    }

    public synchronized void A03() {
        if (!this.A0H) {
            Locale localeA03 = ((C1D3) this.A0A.get()).A03();
            ((InterfaceC16420iF) this.A09.get()).Bia("locale", localeA03.toString());
            this.A0F = localeA03;
            A00(this, C0RG.A00, localeA03);
            this.A0H = true;
        }
    }

    public void A04(Integer num) {
        A01(this, "retryFailedLoad");
        synchronized (this) {
            SettableFuture settableFuture = this.A0C;
            if (settableFuture != null) {
                try {
                    if (settableFuture.isDone()) {
                        Object obj = settableFuture.get();
                        Preconditions.checkNotNull(obj);
                        if (!((C28551Ff) obj).A01) {
                            A00(this, num, this.A0F);
                        }
                    }
                } catch (InterruptedException | ExecutionException unused) {
                }
            }
        }
    }
}
