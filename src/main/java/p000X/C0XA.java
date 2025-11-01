package p000X;

import android.content.Context;
import android.util.Log;
import com.facebook.common.dextricks.DexFileAccessListener;
import com.facebook.common.dextricks.DexFileAccessLoggingClassLoader;
import com.facebook.common.dextricks.DexStore;
import com.facebook.common.dextricks.DexStoreUtils;
import com.facebook.common.dextricks.Experiments;
import com.facebook.common.dextricks.MultiDexClassLoader;
import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.common.dextricks.fallback.FallbackDexLoader;
import com.facebook.common.dextricks.halfnosis.Halfnosis;
import dalvik.system.DexFile;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0XA */
/* loaded from: classes.dex */
public abstract class C0XA extends FallbackDexLoader {
    public static final String A08;
    public Context A00;
    public C02I A01;
    public Object A02;
    public ThreadLocal A03;
    public ThreadLocal A04;
    public Set A05;
    public volatile InterfaceC12750aj A06;
    public volatile boolean A07;

    /* JADX WARN: Removed duplicated region for block: B:199:0x00af  */
    @Override // com.facebook.common.dextricks.fallback.FallbackDexLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A02(String str, String str2) throws Throwable {
        boolean zContains;
        ThreadLocal threadLocal;
        Object obj;
        C02F c02f;
        int iA00;
        C24750yX.A0G(str, 0);
        synchronized (this) {
            zContains = this.A05.contains(Long.valueOf(Thread.currentThread().getId()));
        }
        if (zContains || !C066607i.A00(this.A00) || ((obj = (threadLocal = this.A03).get()) != null && obj.equals(str))) {
            return false;
        }
        threadLocal.set(str);
        AbstractC14480df.A01(AbstractC10760Rg.A0a("onClassNotFound[", str, ']'));
        if (str2 == null) {
            str2 = AbstractC066707j.A1B(str);
        }
        if (str2 != null) {
            String str3 = "UNAVAILABLE";
            try {
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                }
            }
            synchronized (this.A02) {
                try {
                    C02B c02b = C02A.A03;
                    C02A c02aA00 = c02b.A00();
                    Context context = this.A00;
                    c02aA00.A04(context);
                    if (!c02aA00.A07(str2)) {
                        try {
                            Integer numA01 = AbstractC066707j.A01(str2);
                            if (numA01 != C0RG.A01) {
                                boolean z = numA01 == C0RG.A0C;
                                Integer numA00 = c02aA00.A00(str2);
                                try {
                                    if (z || numA00 == C0RG.A0C || numA00 == C0RG.A00) {
                                        try {
                                            this.A01.A03(str2);
                                            AbstractC16560id.A03("AppModuleFallbackLoader", "Loaded app module %s for %s", str2, str);
                                            Object obj2 = this.A04.get();
                                            if (obj2 == null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            ((Set) obj2).add(str2);
                                            String str4 = A08;
                                            if (C24750yX.areEqual(str4, str2)) {
                                                A00(str, "LOAD_SUCCESS");
                                                C02A c02aA002 = c02b.A00();
                                                int iA002 = AbstractC066707j.A00(str2);
                                                if (iA002 >= 0) {
                                                    C02C c02c = c02aA002.A01;
                                                    synchronized (c02c) {
                                                        try {
                                                            c02f = c02c.A03[iA002];
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                    }
                                                    if (c02f != null) {
                                                        C24750yX.A0G(context, 1);
                                                        if (C0w6.A04(context, Experiments.HALFNOSIS_LOGGING_SAMPLING) && (iA00 = C0w6.A00(context, Experiments.HALFNOSIS_LOGGING_SAMPLING_COINFLIP, 0)) != 0 && AbstractC08010Dg.A01.A05(iA00) != 0) {
                                                            AbstractC16560id.A03("LongtailClassLoadsLogger", AbstractC10760Rg.A0V("Longtail logging is disabled by sampling ", iA00), new Object[0]);
                                                        } else if (!ClassId.sInitialized || C0OZ.A00) {
                                                            AbstractC16560id.A03("LongtailClassLoadsLogger", "ClassId is not initialized", new Object[0]);
                                                        } else {
                                                            if (c02f.A00 != null) {
                                                                boolean z2 = false;
                                                                for (ClassLoader classLoader = C0OZ.class.getClassLoader(); classLoader != null; classLoader = classLoader.getParent()) {
                                                                    if (classLoader instanceof DexFileAccessLoggingClassLoader) {
                                                                        ((DexFileAccessLoggingClassLoader) classLoader).subscribeToDexFileAccesses(c02f.A00, new DexFileAccessListener() { // from class: X.0MT
                                                                            @Override // com.facebook.common.dextricks.DexFileAccessListener
                                                                            public final void onClassLoadedFromDexFile(Class cls, DexFile dexFile) {
                                                                                C24750yX.A0G(cls, 0);
                                                                                C0OZ.A02.add(cls);
                                                                                C10050Oa c10050Oa = C0OZ.A01;
                                                                                String name = cls.getName();
                                                                                C24750yX.A0C(name);
                                                                                c10050Oa.A02 = name;
                                                                                if (c10050Oa.A01.length() == 0) {
                                                                                    c10050Oa.A01 = name;
                                                                                }
                                                                                c10050Oa.A00++;
                                                                            }
                                                                        });
                                                                        z2 = true;
                                                                    }
                                                                }
                                                                if (z2) {
                                                                }
                                                                C0OZ.A00 = true;
                                                            } else {
                                                                AbstractC16560id.A02("LongtailClassLoadsLogger", "Voltron loader didn't provide any Dex files for the longtail module", new Object[0]);
                                                            }
                                                            String[] strArr = c02f.A01;
                                                            int length = strArr.length;
                                                            final int[] iArr = new int[length];
                                                            for (int i = 0; i < length; i++) {
                                                                try {
                                                                    iArr[i] = ClassId.getDexSignature(Class.forName(strArr[i]));
                                                                } catch (ClassNotFoundException e) {
                                                                    AbstractC16560id.A02("LongtailClassLoadsLogger", "Couldn't get dex signature for canary class", e);
                                                                }
                                                            }
                                                            C18450mG c18450mGA00 = C18450mG.A00();
                                                            if (c18450mGA00 != null) {
                                                                c18450mGA00.A04(new InterfaceC16460iL() { // from class: X.16F
                                                                    @Override // p000X.InterfaceC16460iL
                                                                    public void AF3(String str5, Class cls) throws IllegalAccessException, IllegalArgumentException {
                                                                        C24750yX.A0G(str5, 0);
                                                                        int dexSignature = ClassId.getDexSignature(cls);
                                                                        for (int i2 : iArr) {
                                                                            if (dexSignature == i2) {
                                                                                C0OZ.A02.add(cls);
                                                                                C10050Oa c10050Oa = C0OZ.A01;
                                                                                c10050Oa.A02 = str5;
                                                                                if (c10050Oa.A01.length() == 0) {
                                                                                    c10050Oa.A01 = str5;
                                                                                }
                                                                                c10050Oa.A00++;
                                                                            }
                                                                        }
                                                                    }

                                                                    @Override // p000X.InterfaceC16460iL
                                                                    public void AF4(String str5) {
                                                                    }

                                                                    @Override // p000X.InterfaceC16460iL
                                                                    public void AF5(String str5) {
                                                                    }
                                                                });
                                                                C0OZ.A00 = true;
                                                            } else {
                                                                AbstractC16560id.A02("LongtailClassLoadsLogger", "Couldn't install the PluginClassLoader", new Object[0]);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            if (!C24750yX.areEqual(str4, str2) && !"fb4a_stories_editor".equals(str2)) {
                                                A01(str2, str, "LOAD_SUCCESS");
                                            }
                                            AbstractC14480df.A00();
                                            return true;
                                        } catch (IOException e2) {
                                            str3 = "LOAD_FAIL";
                                            Log.e("AppModuleFallbackLoader", AbstractC16560id.A00("Failed to load app module %s for %s", str2, str), e2);
                                        }
                                    } else {
                                        AbstractC16560id.A03("AppModuleFallbackLoader", "App module %s is unavailable (download state = %s). Class load will fail for %s.", str2, C0Ei.A00(numA00), str);
                                    }
                                    if (!C24750yX.areEqual(A08, str2) && !"fb4a_stories_editor".equals(str2)) {
                                        A01(str2, str, str3);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    if (!C24750yX.areEqual(A08, str2) && !"fb4a_stories_editor".equals(str2)) {
                                        A01(str2, str, "UNAVAILABLE");
                                    }
                                    AbstractC14480df.A00();
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            throw th;
                        }
                        AbstractC14480df.A00();
                        throw th;
                    }
                    Object obj3 = this.A04.get();
                    if (obj3 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    Set set = (Set) obj3;
                    if (!set.contains(str2)) {
                        AbstractC16560id.A03("AppModuleFallbackLoader", "App module %s allowing recheck for %s", str2, str);
                        set.add(str2);
                        AbstractC14480df.A00();
                        return true;
                    }
                    AbstractC16560id.A03("AppModuleFallbackLoader", "App module %s already loaded. Class load will fail for %s", str2, str);
                    if (C24750yX.areEqual(A08, str2)) {
                        A00(str, "UNAVAILABLE");
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            }
        }
        AbstractC14480df.A00();
        return false;
    }

    private final void A00(String str, String str2) {
        C0NH c0nh;
        String strA03;
        if (!this.A07) {
            AbstractC16560id.A01("AppModuleFallbackLoader", "Flag is off, skipping doVerboseLongtailLoadReport.");
            return;
        }
        InterfaceC12750aj interfaceC12750aj = this.A06;
        if (interfaceC12750aj == null || (c0nh = (C0NH) interfaceC12750aj.get()) == null) {
            return;
        }
        String strA0Z = AbstractC10760Rg.A0Z("longtail_report:class=", C24750yX.A0W("X.", 1, str) ? "unsymbolicated" : str);
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append('|');
        sbA0n.append(str2);
        sbA0n.append('|');
        ClassLoader parent = getClass().getClassLoader().getParent();
        sbA0n.append(parent instanceof MultiDexClassLoader ? AbstractC10760Rg.A0Z("MDCL Dump: ", ((MultiDexClassLoader) parent).verboseDescription()) : "Not using MultiDexClassLoader!");
        sbA0n.append('|');
        try {
            Context context = this.A00;
            AnonymousClass027 anonymousClass027A00 = AnonymousClass026.A00(context);
            DexStore dexStoreFindOpened = DexStore.findOpened(new C08220Ee(anonymousClass027A00.A00, AnonymousClass001.A0F(AnonymousClass027.A01(anonymousClass027A00, A08), DexStoreUtils.MAIN_DEX_STORE_ID), false));
            if (dexStoreFindOpened == null) {
                strA03 = "Could not find longtail dex store!";
            } else {
                Map diagnostics = dexStoreFindOpened.getDiagnostics(context);
                StringBuilder sbA0o = AnonymousClass001.A0o("longtail dex diagnostics:\n");
                Iterator itA12 = AnonymousClass001.A12(diagnostics);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    sbA0o.append(AbstractC10760Rg.A0c(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13), '|', '\n'));
                }
                strA03 = C24750yX.A03(sbA0o);
            }
        } catch (IOException unused) {
            strA03 = "Could not getLongtailDexDiagnostics!";
        }
        String strA0e = AnonymousClass001.A0e(strA03, sbA0n);
        AbstractC16560id.A03("AppModuleFallbackLoader", "longtail report %s", strA0e);
        C09E c09eA01 = C09D.A01(strA0Z, strA0e);
        c09eA01.A00 = 1;
        c0nh.DBH(new C09D(c09eA01));
    }

    private final void A01(String str, String str2, String str3) {
        C0NH c0nh;
        InterfaceC12750aj interfaceC12750aj = this.A06;
        if (interfaceC12750aj == null || (c0nh = (C0NH) interfaceC12750aj.get()) == null || str2.endsWith(".Canary")) {
            return;
        }
        String str4 = C24750yX.A0W("X.", 1, str2) ? "unsymbolicated" : str2;
        Locale locale = Locale.US;
        String str5 = String.format(locale, "unloaded_app_module=%s:class=%s", Arrays.copyOf(new Object[]{str, str4}, 2));
        C24750yX.A0C(str5);
        String str6 = String.format(locale, "class=%s, load_result=%s", Arrays.copyOf(new Object[]{str2, str3}, 2));
        C24750yX.A0C(str6);
        C09E c09eA01 = C09D.A01(str5, str6);
        c09eA01.A06 = true;
        c0nh.DBH(new C09D(c09eA01));
    }

    static {
        String strA00 = Halfnosis.A00();
        C24750yX.A0C(strA00);
        A08 = strA00;
    }
}
