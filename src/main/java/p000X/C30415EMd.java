package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.EMd */
/* loaded from: classes7.dex */
public final class C30415EMd {
    public int A00;
    public long A01;
    public Handler.Callback A02;
    public C06A A03;
    public FbUserSession A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public G11 A0A;
    public C32752Fat A0B;
    public GD3 A0C;
    public C32932FfN A0D;
    public HNX A0E;
    public G8Y A0F;
    public EM9 A0G;
    public ImmutableList A0H;
    public ImmutableList A0I;
    public ImmutableList A0J;
    public ImmutableList A0K;
    public Object A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public List A0P;
    public ExecutorService A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public G65 A0X;
    public Object A0Y;

    /* JADX WARN: Removed duplicated region for block: B:71:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ImmutableList A00(Object obj) {
        C18O.A12(this.A05);
        if (A0C(this)) {
            A06(this, "accumulateLoadedDataFromAllSources input: %s", obj);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        synchronized (this.A0L) {
            C4GG it = this.A0H.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) it.next();
                EMV emv = (EMV) this.A03.get(interfaceC36393HQs);
                int i = emv.A00;
                Integer num = emv.A02;
                if (num != C0RG.A01) {
                    boolean z = num == C0RG.A0j;
                    boolean z2 = num == C0RG.A0N;
                    if (i > 0 || z) {
                        if (this.A0G.A02()) {
                            A06(this, "notifyResultRenderedForSource DataSource (%s) input: %s count: %d status: %s", interfaceC36393HQs.getFriendlyName(), obj, Integer.valueOf(i), AbstractC33305FnL.A00(num));
                        }
                        C4GG it2 = this.A0J.iterator();
                        while (it2.hasNext()) {
                            it2.next();
                        }
                    }
                    if (this.A0G.A02()) {
                        A06(this, "accumulateLoadedDataFromAllSources input: %s DataSource (%s) data: %d", obj, interfaceC36393HQs.getFriendlyName(), Integer.valueOf(i));
                    }
                    builder.addAll(emv.A01);
                    if (!z && this.A0T && !z2) {
                        if (A0C(this)) {
                            A06(this, "accumulateLoadedDataFromAllSources input: %s stopping here", obj);
                        }
                    }
                }
            }
        }
        ImmutableList immutableListBuild = builder.build();
        if (A0C(this)) {
            A06(this, "accumulateLoadedDataFromAllSources input: %s accumulated %d data models", AnonymousClass001.A1a(obj, immutableListBuild.size()));
        }
        return immutableListBuild;
    }

    private void A01(EnumC32530FOg enumC32530FOg, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Exception exc, Integer num, Object obj, int i, boolean z) {
        String strSubstring;
        if (A0C(this)) {
            Preconditions.checkNotNull(interfaceC36393HQs);
            A06(this, "notifyResultLoadedForSource DataSource (%s) input: %s count: %d status: %s resultIgnored: %b", interfaceC36393HQs.getFriendlyName(), obj, Integer.valueOf(i), AbstractC33305FnL.A00(num), Boolean.valueOf(z));
        }
        C4GG it = this.A0J.iterator();
        while (it.hasNext()) {
            InterfaceC36380HQf interfaceC36380HQf = (InterfaceC36380HQf) it.next();
            Throwable cause = exc;
            if (enumC32530FOg == EnumC32530FOg.A03) {
                if ((cause instanceof ExecutionException) && (cause.getCause() instanceof Exception)) {
                    cause = cause.getCause();
                }
                if (cause instanceof TimeoutException) {
                    strSubstring = "timeout";
                } else if (cause != null) {
                    String message = cause.getMessage();
                    strSubstring = (message == null || message.isEmpty()) ? "" : message.substring(0, Math.min(message.length(), 50));
                } else {
                    strSubstring = XplatRemoteAsset.UNKNOWN;
                }
            } else {
                strSubstring = null;
            }
            interfaceC36380HQf.CQW(enumC32530FOg, interfaceC36393HQs, g65, num, obj, strSubstring, i, z);
        }
    }

    public static void A02(C30415EMd c30415EMd) {
        C18O.A12(c30415EMd.A05);
        if (A0C(c30415EMd)) {
            A06(c30415EMd, "performReCreateViewModels", C18N.A1Z());
        }
        synchronized (c30415EMd.A0L) {
            boolean zA0B = c30415EMd.A0B();
            c30415EMd.A0A(c30415EMd.A0X, c30415EMd.A0Y, "", zA0B);
        }
    }

    public static void A03(C30415EMd c30415EMd, EMV emv, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        String strA0Z;
        EMV emv2;
        String str;
        Object[] objArr;
        C18O.A12(c30415EMd.A05);
        if (A0C(c30415EMd)) {
            A06(c30415EMd, "performDataChanged DataSource (%s) input: %s data: %d status: %s)", interfaceC36393HQs.getFriendlyName(), obj, Integer.valueOf(emv.A00), AbstractC33305FnL.A00(emv.A02));
        }
        synchronized (c30415EMd.A0L) {
            int iIndexOf = c30415EMd.A0H.indexOf(interfaceC36393HQs);
            C06A c06a = c30415EMd.A03;
            EMV emv3 = (EMV) c06a.get(interfaceC36393HQs);
            if (emv3 != null) {
                Integer num = emv3.A02;
                Integer num2 = C0RG.A01;
                if (num != num2) {
                    if (c30415EMd.A0T && num == C0RG.A0j && !c30415EMd.A0S) {
                        synchronized (c30415EMd.A0L) {
                            try {
                                int size = c30415EMd.A0H.size();
                                if (size > iIndexOf) {
                                    do {
                                        iIndexOf++;
                                        if (iIndexOf < size) {
                                            emv2 = (EMV) c30415EMd.A03.get((InterfaceC36393HQs) c30415EMd.A0H.get(iIndexOf));
                                            Preconditions.checkNotNull(emv2);
                                        }
                                    } while (emv2.A02 != num2);
                                    if (A0C(c30415EMd)) {
                                        str = "performDataChanged a later DataSource finished for input: %s, ignoring continuous result from DataSource (%s)";
                                        objArr = new Object[]{obj, interfaceC36393HQs.getFriendlyName()};
                                        A06(c30415EMd, str, objArr);
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (!Objects.equal(obj, c30415EMd.A0Y)) {
                        if (A0C(c30415EMd)) {
                            A06(c30415EMd, "performDataChanged DataSource (%s) data changed for old input: %s", interfaceC36393HQs.getFriendlyName(), obj);
                        }
                        c30415EMd.A01(EnumC32530FOg.A04, interfaceC36393HQs, g65, null, num2, obj, emv.A00, true);
                    } else if (emv != null) {
                        c30415EMd.A07(emv, interfaceC36393HQs, g65, obj);
                        boolean zA0B = c30415EMd.A0B();
                        if (zA0B && ((EMV) c06a.get(interfaceC36393HQs)).A02 != C0RG.A0j) {
                            c30415EMd.A0D.A00(obj, true);
                        }
                        String str2 = "";
                        if ("universal_search".equals(c30415EMd.A0O) && (obj instanceof String)) {
                            String str3 = (String) obj;
                            ImmutableList immutableListA00 = c30415EMd.A00(obj);
                            if (ClientDataSourceIdentifier.A0K.equals(interfaceC36393HQs.Aie())) {
                                C34378GKs c34378GKs = (C34378GKs) c30415EMd.A09.get();
                                FbUserSession fbUserSession = c30415EMd.A04;
                                ImmutableList immutableList = emv.A01;
                                int size2 = immutableList.size();
                                int size3 = immutableListA00.size();
                                C24750yX.A0G(fbUserSession, 0);
                                C24750yX.A0G(str3, 1);
                                if (c34378GKs.A00 != str3.hashCode()) {
                                    C34378GKs.A00(c34378GKs);
                                } else {
                                    C273418w.A0C(c34378GKs.A02).markerAnnotate(628364651, c34378GKs.A00, "local_fetch_count", size2);
                                    C273418w.A0C(c34378GKs.A02).markerPoint(628364651, c34378GKs.A00, "local_fetch_end");
                                    if (size3 >= 10) {
                                        C273418w.A0C(c34378GKs.A02).markerAnnotate(628364651, c34378GKs.A00, "total_fetch_count", size3);
                                        C273418w.A0C(c34378GKs.A02).markerEnd(628364651, c34378GKs.A00, (short) 2);
                                        c34378GKs.A00 = -1;
                                        c34378GKs.A01 = 0;
                                    }
                                }
                                ((C30233EEf) c30415EMd.A08.get()).A07(str3, immutableList.size());
                                str2 = "local_fetch";
                            } else if (ClientDataSourceIdentifier.A07.equals(interfaceC36393HQs.Aie())) {
                                C34378GKs c34378GKs2 = (C34378GKs) c30415EMd.A09.get();
                                FbUserSession fbUserSession2 = c30415EMd.A04;
                                ImmutableList immutableList2 = emv.A01;
                                int size4 = immutableList2.size();
                                int size5 = immutableListA00.size();
                                C24750yX.A0G(fbUserSession2, 0);
                                C24750yX.A0G(str3, 1);
                                if (c34378GKs2.A00 != str3.hashCode()) {
                                    C34378GKs.A00(c34378GKs2);
                                } else {
                                    if (size5 >= 10 || !zA0B) {
                                        C273418w.A0C(c34378GKs2.A02).markerPoint(628364651, c34378GKs2.A00, AbstractC10760Rg.A0Z(AbstractC10760Rg.A0V("remote_fetch_bundle_", c34378GKs2.A01), "_end"));
                                        C273418w.A0C(c34378GKs2.A02).markerAnnotate(628364651, c34378GKs2.A00, AbstractC10760Rg.A0V("remote_fetch_count_bundle_", c34378GKs2.A01), size4);
                                        if (size5 >= 10 || zA0B) {
                                            C273418w.A0C(c34378GKs2.A02).markerAnnotate(628364651, c34378GKs2.A00, "total_fetch_count", size5);
                                            C273418w.A0C(c34378GKs2.A02).markerEnd(628364651, c34378GKs2.A00, (short) 2);
                                        } else {
                                            c34378GKs2.A01++;
                                            C273418w.A0C(c34378GKs2.A02).markerPoint(628364651, c34378GKs2.A00, AbstractC10760Rg.A0Z(AbstractC10760Rg.A0V("remote_fetch_bundle_", c34378GKs2.A01), "_start"));
                                        }
                                    } else {
                                        try {
                                            if (c34378GKs2.A01 == 0) {
                                                quickPerformanceLoggerA0C = C273418w.A0C(c34378GKs2.A02);
                                                i = c34378GKs2.A00;
                                                strA0Z = "local_fetch_end";
                                            } else {
                                                quickPerformanceLoggerA0C = C273418w.A0C(c34378GKs2.A02);
                                                i = c34378GKs2.A00;
                                                strA0Z = AbstractC10760Rg.A0Z(AbstractC10760Rg.A0V("remote_fetch_bundle_", c34378GKs2.A01), "_end");
                                            }
                                            quickPerformanceLoggerA0C.markerEndAtPoint(628364651, i, (short) 2, strA0Z);
                                        } catch (C155247Mx unused) {
                                            c34378GKs2.A01(fbUserSession2, "qpl_exception");
                                        }
                                    }
                                    c34378GKs2.A00 = -1;
                                    c34378GKs2.A01 = 0;
                                }
                                c30415EMd.A08.get();
                                immutableList2.size();
                                str2 = "remote_fetch";
                            } else {
                                DataSourceIdentifier dataSourceIdentifierAie = interfaceC36393HQs.Aie();
                                ((C34378GKs) c30415EMd.A09.get()).A01(c30415EMd.A04, dataSourceIdentifierAie == null ? StrictModeDI.empty : dataSourceIdentifierAie.AxF());
                            }
                        }
                        c30415EMd.A0A(g65, obj, str2, zA0B);
                    } else {
                        Preconditions.checkNotNull(emv);
                    }
                } else if (A0C(c30415EMd)) {
                    str = "performDataChanged DataSource (%s) already finished for input: %s";
                    objArr = new Object[]{interfaceC36393HQs.getFriendlyName(), obj};
                    A06(c30415EMd, str, objArr);
                }
            } else {
                Preconditions.checkNotNull(emv3);
            }
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C30415EMd c30415EMd, G65 g65, Object obj) {
        String str;
        Object[] objArr;
        String strA00;
        String string;
        G65 g652;
        if (A0C(c30415EMd)) {
            A06(c30415EMd, "performSetInput input: %s", obj);
        }
        C18O.A12(c30415EMd.A05);
        synchronized (c30415EMd.A0L) {
            boolean zA0B = c30415EMd.A0B();
            if (Objects.equal(obj, c30415EMd.A0Y) && ((g65 == null || (g652 = c30415EMd.A0X) == null || (Objects.equal(Integer.valueOf(g65.A00), Integer.valueOf(g652.A00)) && Objects.equal(g65.A08, c30415EMd.A0X.A08))) && c30415EMd.A0U && !c30415EMd.A0W)) {
                if (A0C(c30415EMd)) {
                    A06(c30415EMd, "performSetInput already started loading for input: %s", obj);
                }
                c30415EMd.A0W = false;
            } else {
                C4GG it = c30415EMd.A0J.iterator();
                while (it.hasNext()) {
                    ((InterfaceC36380HQf) it.next()).CSN(g65, obj);
                }
                c30415EMd.A0Y = obj;
                c30415EMd.A0X = g65;
                long j = c30415EMd.A01;
                if (j == -1) {
                    if (A0C(c30415EMd)) {
                        A06(c30415EMd, "setEachInputWithoutTimeout input: %s", obj);
                    }
                    synchronized (c30415EMd.A0L) {
                        try {
                            A05(c30415EMd, obj);
                            C4GG it2 = c30415EMd.A0H.iterator();
                            while (it2.hasNext()) {
                                InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) it2.next();
                                c30415EMd.A08(interfaceC36393HQs, g65, obj);
                                try {
                                    c30415EMd.A07(interfaceC36393HQs.D02(g65, obj), interfaceC36393HQs, g65, obj);
                                } catch (RuntimeException e) {
                                    String friendlyName = interfaceC36393HQs.getFriendlyName();
                                    C18960nH.A0M("ListCreator", "setEachInputWithoutTimeout DataSource (%s) threw an exception in setInput()", e, friendlyName);
                                    if (A0C(c30415EMd)) {
                                        A06(c30415EMd, "setEachInputWithoutTimeout DataSource (%s) threw an exception in setInput()", friendlyName);
                                    }
                                    Integer num = C0RG.A01;
                                    c30415EMd.A01(EnumC32530FOg.A03, interfaceC36393HQs, g65, e, num, obj, 0, true);
                                    c30415EMd.A09(interfaceC36393HQs, e, obj);
                                    c30415EMd.A03.put(interfaceC36393HQs, new EMV(ImmutableList.m410of(), num));
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    if (A0C(c30415EMd)) {
                        A06(c30415EMd, "setEachInputWithTimeout input: %s timeout: %d", obj, Long.valueOf(j));
                    }
                    synchronized (c30415EMd.A0L) {
                        try {
                            ImmutableList immutableListReverse = c30415EMd.A0H;
                            if (C18N.A1X(ECI.A0b(c30415EMd.A07), 36322972214840898L) && c30415EMd.A0O.equals("universal_search")) {
                                immutableListReverse = c30415EMd.A0H.reverse();
                            }
                            A05(c30415EMd, obj);
                            C4GG it3 = immutableListReverse.iterator();
                            while (it3.hasNext()) {
                                InterfaceC36393HQs interfaceC36393HQs2 = (InterfaceC36393HQs) it3.next();
                                Future futureSubmit = c30415EMd.A0Q.submit(new HGL(4, interfaceC36393HQs2, obj, g65, c30415EMd));
                                try {
                                    c30415EMd.A08(interfaceC36393HQs2, g65, obj);
                                    c30415EMd.A07((EMV) futureSubmit.get(j, TimeUnit.MILLISECONDS), interfaceC36393HQs2, g65, obj);
                                } catch (InterruptedException | RuntimeException | ExecutionException | TimeoutException e2) {
                                    e = e2;
                                    if ((e instanceof ExecutionException) && (e.getCause() instanceof Exception)) {
                                        e = (Exception) e.getCause();
                                    }
                                    String friendlyName2 = interfaceC36393HQs2.getFriendlyName();
                                    boolean z = e instanceof TimeoutException;
                                    if (z) {
                                        str = "setEachInputWithTimeout DataSource (%s) didn't return from setInput() in %dms";
                                        Long lValueOf = Long.valueOf(j);
                                        C18960nH.A0K("ListCreator", "setEachInputWithTimeout DataSource (%s) didn't return from setInput() in %dms", e, friendlyName2, lValueOf);
                                        if (A0C(c30415EMd)) {
                                            objArr = new Object[]{friendlyName2, lValueOf};
                                            A06(c30415EMd, str, objArr);
                                        }
                                        Integer num2 = C0RG.A01;
                                        c30415EMd.A01(EnumC32530FOg.A03, interfaceC36393HQs2, g65, e, num2, obj, 0, true);
                                        c30415EMd.A09(interfaceC36393HQs2, e, obj);
                                        c30415EMd.A03.put(interfaceC36393HQs2, new EMV(ImmutableList.m410of(), num2));
                                        synchronized (c30415EMd) {
                                            if (g65 != null) {
                                                if (c30415EMd.A0N != null && (strA00 = AbstractC34258GFc.A00(c30415EMd.A00)) != null) {
                                                    ECF.A0d(c30415EMd.A06).A01(new C31768EsK(interfaceC36393HQs2.Aie() != null ? interfaceC36393HQs2.Aie() : ClientDataSourceIdentifier.A10, c30415EMd.A0N, g65.A04, strA00, AnonymousClass001.A0t(), (!(obj instanceof String) || (string = obj.toString()) == null) ? 0 : string.length(), 0, false), z ? "search exception timeout" : "search exception other");
                                                }
                                            }
                                        }
                                    } else {
                                        str = "setEachInputWithTimeout DataSource (%s) threw an exception in setInput()";
                                        C18960nH.A0M("ListCreator", "setEachInputWithTimeout DataSource (%s) threw an exception in setInput()", e, friendlyName2);
                                        if (A0C(c30415EMd)) {
                                            objArr = new Object[]{friendlyName2};
                                            A06(c30415EMd, str, objArr);
                                        }
                                        Integer num22 = C0RG.A01;
                                        c30415EMd.A01(EnumC32530FOg.A03, interfaceC36393HQs2, g65, e, num22, obj, 0, true);
                                        c30415EMd.A09(interfaceC36393HQs2, e, obj);
                                        c30415EMd.A03.put(interfaceC36393HQs2, new EMV(ImmutableList.m410of(), num22));
                                        synchronized (c30415EMd) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            c30415EMd.A0D.A00(obj, zA0B);
            c30415EMd.A0A(g65, obj, "", zA0B);
        }
    }

    public static void A05(C30415EMd c30415EMd, Object obj) {
        if ("universal_search".equals(c30415EMd.A0O) && (obj instanceof String)) {
            String str = (String) obj;
            ((C34378GKs) c30415EMd.A09.get()).A02(str);
            ((C30233EEf) c30415EMd.A08.get()).A06(str);
        }
    }

    public static void A06(C30415EMd c30415EMd, String str, Object... objArr) {
        if (A0C(c30415EMd)) {
            c30415EMd.A0G.A00(c30415EMd.A0O, AbstractC10760Rg.A0Z("ListCreator#", StringFormatUtil.formatStrLocaleSafe(str, objArr)));
        }
    }

    private void A07(EMV emv, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        synchronized (this.A0L) {
            int i = emv.A00;
            A01(EnumC32530FOg.A04, interfaceC36393HQs, g65, null, emv.A02, obj, i, false);
            this.A03.put(interfaceC36393HQs, emv);
        }
    }

    private void A08(InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
        if (A0C(this)) {
            A06(this, "notifySetInputForSource DataSource (%s) input: %s", interfaceC36393HQs.getFriendlyName(), obj);
        }
        C4GG it = this.A0J.iterator();
        while (it.hasNext()) {
            ((InterfaceC36380HQf) it.next()).CTs(interfaceC36393HQs, g65, obj);
        }
    }

    private void A09(InterfaceC36393HQs interfaceC36393HQs, Exception exc, Object obj) {
        if (A0C(this)) {
            A06(this, "notifyLoadingFailedForSource DataSource (%s) input: %s exception: %s", interfaceC36393HQs.getFriendlyName(), obj, exc);
        }
        C4GG it = this.A0J.iterator();
        while (it.hasNext()) {
            ((InterfaceC36380HQf) it.next()).CCP(interfaceC36393HQs, exc);
        }
    }

    private void A0A(G65 g65, Object obj, String str, boolean z) {
        C18O.A12(this.A05);
        if (A0C(this)) {
            A06(this, "updateViewModels input: %s", obj);
        }
        ImmutableList immutableListA00 = A00(obj);
        if (g65 != null) {
            g65.A0A = z;
        }
        C32752Fat c32752Fat = this.A0B;
        C18O.A12(c32752Fat.A00);
        ImmutableList immutableList = c32752Fat.A03;
        if (immutableList.isEmpty()) {
            EM9 em9 = c32752Fat.A02;
            if (em9.A02()) {
                em9.A00(c32752Fat.A04, "TransformHelper#mutateData no mutate functions");
            }
        } else {
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                HNY hny = (HNY) it.next();
                int size = immutableListA00.size();
                immutableListA00 = hny.Bkr(immutableListA00);
                EM9 em92 = c32752Fat.A02;
                if (em92.A02()) {
                    em92.A01(c32752Fat.A04, "TransformHelper#mutateData after mutation: %s data: %d=>%d", C18O.A1a(hny, Integer.valueOf(size), immutableListA00.size()));
                }
            }
        }
        ImmutableList immutableListDFf = c32752Fat.A01.DFf(g65, immutableListA00);
        EM9 em93 = c32752Fat.A02;
        if (em93.A02()) {
            em93.A01(c32752Fat.A04, "TransformHelper#transformData data: %d views: %d", AnonymousClass001.A1a(ECH.A0s(immutableListA00), immutableListDFf.size()));
        }
        boolean z2 = obj instanceof String;
        if (z2 && !immutableListDFf.isEmpty()) {
            ((C30233EEf) this.A08.get()).A0A((String) obj, str);
        }
        C4GG it2 = this.A0K.iterator();
        while (it2.hasNext()) {
            EMY emy = (EMY) it2.next();
            if (emy.A06.BV1()) {
                ((C1CI) emy.A03.get()).A00();
                ImmutableList immutableListCit = emy.A06.Cit(g65, immutableListDFf);
                EM9 em94 = (EM9) C1C7.A02(emy.A00, emy.A02, 100458);
                if (em94.A02()) {
                    em94.A01(emy.A08, "%s#renderViewModels view models: %d, render models: %d", C18O.A1a(emy.A07, ECH.A0s(immutableListDFf), immutableListCit.size()));
                }
                EM9 em95 = (EM9) C1C7.A02(emy.A00, emy.A02, 100458);
                if (em95.A02()) {
                    em95.A01(emy.A08, "%s#renderViewModels sending message", emy.A07);
                }
                if (((MobileConfigUnsafeContext) C41321rL.A01((C41321rL) emy.A04.get())).Ac4(36324393848165911L)) {
                    EMZ emz = new EMZ(1, emy, immutableListCit, g65);
                    AbstractC42681u7.A02(null, null, new C22411AlB(emz, null, 21), AbstractC43061un.A02(AbstractC43031uk.A01()), 3);
                } else {
                    synchronized (emy) {
                        Handler handler = emy.A01;
                        handler.removeMessages(1);
                        G49 g49 = (G49) emy.A05.A00.A01();
                        g49.A03 = immutableListCit;
                        g49.A02 = g65;
                        handler.sendMessage(handler.obtainMessage(1, g49));
                    }
                }
            }
        }
        if (!z2 || immutableListDFf.isEmpty()) {
            return;
        }
        ((C30233EEf) this.A08.get()).A09((String) obj, str);
    }

    private boolean A0B() {
        synchronized (this.A0L) {
            int size = this.A0H.size();
            int i = size - 1;
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    return true;
                }
                EMV emv = (EMV) this.A03.get((InterfaceC36393HQs) this.A0H.get(i2));
                if (emv == null) {
                    Preconditions.checkNotNull(emv);
                    throw C0RU.createAndThrow();
                }
                Integer num = emv.A02;
                if (num != C0RG.A00) {
                    if (((InterfaceC36393HQs) this.A0H.get(i2)).getFriendlyName() != null && ((InterfaceC36393HQs) this.A0H.get(i2)).getFriendlyName().startsWith("ServerBlendedSearchItemDataSource")) {
                        this.A0R = num == C0RG.A0N;
                    }
                    if (i2 == i && num == C0RG.A0j) {
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
            return false;
        }
    }

    public static boolean A0C(C30415EMd c30415EMd) {
        return c30415EMd.A0G.A02();
    }

    public void A0D() {
        if (A0C(this)) {
            A06(this, "reCreateViewModels", new Object[0]);
        }
        synchronized (this) {
            GD3 gd3 = this.A0C;
            gd3.A01(3);
            if (ECF.A0M(this.A05).A0A()) {
                gd3.A02(null, 3);
            } else {
                A02(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0E(Object obj) {
        ImmutableList immutableListM411of;
        boolean z;
        String strA00;
        if (A0C(this)) {
            A06(this, "setInput input: %s", obj);
        }
        G65 g65 = new G65();
        String str = this.A0O;
        g65.A07 = str;
        g65.A00 = this.A00;
        boolean z2 = this.A0V;
        String str2 = this.A0M;
        g65.A0F = z2;
        g65.A03 = str2;
        List list = this.A0P;
        g65.A08 = list;
        g65.A06 = this.A0N;
        if (list != null) {
            C4GG it = this.A0H.iterator();
            while (it.hasNext()) {
                InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) it.next();
                if (interfaceC36393HQs.getFriendlyName().startsWith("ServerBlendedSearchItemDataSource")) {
                    immutableListM411of = ImmutableList.m411of((Object) interfaceC36393HQs);
                }
            }
            z = obj instanceof String;
            if (z) {
                String str3 = (String) obj;
                g65.A05 = str3;
                G8Y g8y = this.A0F;
                g65.A01 = g8y;
                g8y.A00.set(str3);
                if (str != null && (("universal_search".equals(str) || C2B8.A0L._loggingName.equals(str) || C24750yX.areEqual(C2B8.A0K._loggingName, str) || C24750yX.areEqual(C2B8.A0O._loggingName, str) || C24750yX.areEqual(C2B8.A0M._loggingName, str) || C24750yX.areEqual(C2B8.A0P._loggingName, str) || C24750yX.areEqual(C2B8.A0N._loggingName, str)) && ECF.A0u(this.A07).A05())) {
                    g65.A09 = true;
                }
            }
            strA00 = AbstractC34258GFc.A00(this.A00);
            String str4 = strA00;
            if (strA00.isEmpty()) {
                str4 = str;
            }
            int iA06 = !z ? AbstractC22358AkJ.A06(obj.toString()) : 0;
            synchronized (this) {
                if (this.A0N != null) {
                    if (z) {
                        ((C30233EEf) this.A08.get()).A0B((String) obj, strA00, AnonymousClass001.A1O(iA06));
                    }
                    ECF.A0d(this.A06).A01(new C31768EsK(ClientDataSourceIdentifier.A0p, this.A0N, g65.A04, str4, AnonymousClass001.A0t(), iA06, 0, false), "search started");
                }
                if ("universal_search".equals(this.A0O) && z) {
                    String str5 = (String) obj;
                    C34378GKs c34378GKs = (C34378GKs) this.A09.get();
                    C24750yX.A0G(str5, 1);
                    int i = c34378GKs.A00;
                    int iHashCode = str5.hashCode();
                    if (i != iHashCode) {
                        C34378GKs.A00(c34378GKs);
                    }
                    c34378GKs.A00 = iHashCode;
                    C273418w.A0C(c34378GKs.A02).markerStart(628364651, c34378GKs.A00, true);
                    C273418w.A0C(c34378GKs.A02).markerAnnotate(628364651, c34378GKs.A00, DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, 2);
                    C273418w.A0C(c34378GKs.A02).markerAnnotate(628364651, c34378GKs.A00, "query_length", str5.length());
                }
                GD3 gd3 = this.A0C;
                gd3.A01(1);
                if (ECF.A0M(this.A05).A0A()) {
                    FVZ fvz = new FVZ();
                    fvz.A01 = obj;
                    fvz.A00 = g65;
                    gd3.A02(fvz, 1);
                } else {
                    A04(this, g65, obj);
                }
            }
            return;
        }
        immutableListM411of = this.A0I;
        this.A0H = immutableListM411of;
        z = obj instanceof String;
        if (z) {
        }
        strA00 = AbstractC34258GFc.A00(this.A00);
        String str42 = strA00;
        if (strA00.isEmpty()) {
        }
        if (!z) {
        }
        synchronized (this) {
        }
    }

    public synchronized void A0F(Object obj, boolean z) {
        A0E(obj);
        if (!(obj instanceof C34222GDf) && !z && !this.A0W) {
            C4GG it = this.A0H.iterator();
            while (it.hasNext()) {
                InterfaceC36393HQs interfaceC36393HQs = (InterfaceC36393HQs) it.next();
                C06A c06a = this.A03;
                c06a.put(interfaceC36393HQs, c06a.get(interfaceC36393HQs) != null ? new EMV(((EMV) c06a.get(interfaceC36393HQs)).A01, C0RG.A00) : EMV.A05);
            }
            this.A0W = false;
        }
    }
}
