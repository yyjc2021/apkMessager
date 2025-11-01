package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.memorycamefrom.BroadcastFlowMemoryFromSectionLoader;
import com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.recentssectionloader.BroadcastFlowRecentsSectionLoader;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gef */
/* loaded from: classes7.dex */
public final class C34748Gef implements InterfaceC36331HOg {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public C1YE A03;
    public EnumC32463FLf A04;
    public InterfaceC36313HNo A05;
    public InterfaceC36404HRe A06;
    public GC2 A07;
    public BroadcastFlowMemoryFromSectionLoader A08;
    public BroadcastFlowRecentsSectionLoader A09;
    public ImmutableList.Builder A0A;
    public ImmutableList.Builder A0B;
    public ListenableFuture A0C;
    public ListenableFuture A0D;
    public ListenableFuture A0E;
    public Object A0F;
    public Object A0G;
    public String A0H;
    public Set A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public BroadcastFlowBlendedSectionLoader A0M;
    public Object A0N;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0046 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #2 {Exception -> 0x006a, blocks: (B:47:0x0012, B:49:0x0016, B:51:0x001c, B:59:0x0036, B:65:0x0049, B:67:0x0051, B:68:0x0067, B:63:0x0045, B:64:0x0046, B:52:0x0021, B:54:0x0027, B:56:0x002b, B:57:0x0030), top: B:80:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A03;
            c1ye.A02("messaging.sharing.broadcastflow.mutation.loader.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.SharingBroadcastflowMutationLoaderSectionsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (FsT.A00 != i || (bool = FsT.A01) == null) ? FsT.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A01;
                        if (!this.A0K) {
                            if (((C1YA) C272118f.A01(67656)).A00()) {
                                obj = C1Y5.A03;
                            } else {
                                InterfaceC36404HRe interfaceC36404HRe = this.A06;
                                Set set = this.A0I;
                                this.A0M = AbstractC33362FoH.A00(this.A00, fbUserSession, interfaceC36404HRe, this.A07, this.A0B, this.A0H, set, this.A0J);
                                obj = C1Y5.A02;
                            }
                            this.A0N = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0082 A[Catch: Exception -> 0x0087, all -> 0x008d, TryCatch #6 {all -> 0x008d, blocks: (B:119:0x0020, B:121:0x0024, B:123:0x002a, B:131:0x0044, B:133:0x004a, B:135:0x004e, B:137:0x0084, B:136:0x0082, B:124:0x002f, B:126:0x0035, B:128:0x0039, B:129:0x003e, B:139:0x0088, B:140:0x008c), top: B:219:0x0020, outer: #3, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00a1 A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #3 {all -> 0x0213, blocks: (B:116:0x000f, B:118:0x0014, B:145:0x0098, B:142:0x008e, B:207:0x020b, B:208:0x020e, B:146:0x009b, B:148:0x00a1, B:161:0x0148, B:204:0x0200, B:162:0x014b, B:164:0x014f, B:190:0x01cf, B:187:0x01c3, B:191:0x01d2, B:193:0x01d6, B:195:0x01e3, B:196:0x01e6, B:198:0x01ec, B:200:0x01f9, B:165:0x015b, B:167:0x015f, B:169:0x0165, B:179:0x0182, B:181:0x0188, B:182:0x01bb, B:170:0x016a, B:172:0x0170, B:174:0x0174, B:175:0x0179, B:184:0x01bf, B:185:0x01c1, B:119:0x0020, B:121:0x0024, B:123:0x002a, B:131:0x0044, B:133:0x004a, B:135:0x004e, B:137:0x0084, B:136:0x0082, B:124:0x002f, B:126:0x0035, B:128:0x0039, B:129:0x003e, B:139:0x0088, B:140:0x008c, B:149:0x00a9, B:150:0x00c9, B:154:0x00e4, B:156:0x00f6, B:157:0x0136, B:158:0x013a, B:153:0x00dd, B:160:0x013c, B:202:0x01fe, B:194:0x01de, B:199:0x01f4), top: B:217:0x000f, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x014f A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #3 {all -> 0x0213, blocks: (B:116:0x000f, B:118:0x0014, B:145:0x0098, B:142:0x008e, B:207:0x020b, B:208:0x020e, B:146:0x009b, B:148:0x00a1, B:161:0x0148, B:204:0x0200, B:162:0x014b, B:164:0x014f, B:190:0x01cf, B:187:0x01c3, B:191:0x01d2, B:193:0x01d6, B:195:0x01e3, B:196:0x01e6, B:198:0x01ec, B:200:0x01f9, B:165:0x015b, B:167:0x015f, B:169:0x0165, B:179:0x0182, B:181:0x0188, B:182:0x01bb, B:170:0x016a, B:172:0x0170, B:174:0x0174, B:175:0x0179, B:184:0x01bf, B:185:0x01c1, B:119:0x0020, B:121:0x0024, B:123:0x002a, B:131:0x0044, B:133:0x004a, B:135:0x004e, B:137:0x0084, B:136:0x0082, B:124:0x002f, B:126:0x0035, B:128:0x0039, B:129:0x003e, B:139:0x0088, B:140:0x008c, B:149:0x00a9, B:150:0x00c9, B:154:0x00e4, B:156:0x00f6, B:157:0x0136, B:158:0x013a, B:153:0x00dd, B:160:0x013c, B:202:0x01fe, B:194:0x01de, B:199:0x01f4), top: B:217:0x000f, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01d6 A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #3 {all -> 0x0213, blocks: (B:116:0x000f, B:118:0x0014, B:145:0x0098, B:142:0x008e, B:207:0x020b, B:208:0x020e, B:146:0x009b, B:148:0x00a1, B:161:0x0148, B:204:0x0200, B:162:0x014b, B:164:0x014f, B:190:0x01cf, B:187:0x01c3, B:191:0x01d2, B:193:0x01d6, B:195:0x01e3, B:196:0x01e6, B:198:0x01ec, B:200:0x01f9, B:165:0x015b, B:167:0x015f, B:169:0x0165, B:179:0x0182, B:181:0x0188, B:182:0x01bb, B:170:0x016a, B:172:0x0170, B:174:0x0174, B:175:0x0179, B:184:0x01bf, B:185:0x01c1, B:119:0x0020, B:121:0x0024, B:123:0x002a, B:131:0x0044, B:133:0x004a, B:135:0x004e, B:137:0x0084, B:136:0x0082, B:124:0x002f, B:126:0x0035, B:128:0x0039, B:129:0x003e, B:139:0x0088, B:140:0x008c, B:149:0x00a9, B:150:0x00c9, B:154:0x00e4, B:156:0x00f6, B:157:0x0136, B:158:0x013a, B:153:0x00dd, B:160:0x013c, B:202:0x01fe, B:194:0x01de, B:199:0x01f4), top: B:217:0x000f, inners: #0, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01ec A[Catch: all -> 0x0213, TRY_LEAVE, TryCatch #3 {all -> 0x0213, blocks: (B:116:0x000f, B:118:0x0014, B:145:0x0098, B:142:0x008e, B:207:0x020b, B:208:0x020e, B:146:0x009b, B:148:0x00a1, B:161:0x0148, B:204:0x0200, B:162:0x014b, B:164:0x014f, B:190:0x01cf, B:187:0x01c3, B:191:0x01d2, B:193:0x01d6, B:195:0x01e3, B:196:0x01e6, B:198:0x01ec, B:200:0x01f9, B:165:0x015b, B:167:0x015f, B:169:0x0165, B:179:0x0182, B:181:0x0188, B:182:0x01bb, B:170:0x016a, B:172:0x0170, B:174:0x0174, B:175:0x0179, B:184:0x01bf, B:185:0x01c1, B:119:0x0020, B:121:0x0024, B:123:0x002a, B:131:0x0044, B:133:0x004a, B:135:0x004e, B:137:0x0084, B:136:0x0082, B:124:0x002f, B:126:0x0035, B:128:0x0039, B:129:0x003e, B:139:0x0088, B:140:0x008c, B:149:0x00a9, B:150:0x00c9, B:154:0x00e4, B:156:0x00f6, B:157:0x0136, B:158:0x013a, B:153:0x00dd, B:160:0x013c, B:202:0x01fe, B:194:0x01de, B:199:0x01f4), top: B:217:0x000f, inners: #0, #6, #7 }] */
    @Override // p000X.InterfaceC36331HOg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7W() {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        FbUserSession fbUserSession;
        String string;
        Set set;
        C34630Gcg c34630Gcg;
        ThreadKey threadKey;
        boolean zA002;
        Boolean bool2;
        Object obj4;
        Boolean boolBZU2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.sharing.broadcastflow.mutation.loader.sectionsloader.BroadcastFlowSectionsLoaderInterfaceSpec", "addSectionModel");
        try {
            if (this.A0F != null) {
                obj = this.A0F;
                obj2 = C1Y5.A03;
                if (obj != obj2) {
                }
                if (this.A0G == null) {
                }
                if (this.A0G != obj2) {
                }
                if (A00()) {
                }
                return;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = this.A03;
            c1ye2.A02("messaging.sharing.broadcastflow.mutation.loader.sections.memorycamefrom.BroadcastFlowMemoryFromSectionLoader");
            try {
                try {
                    C4H2 c4h2 = this.A02;
                    if (c4h2 == null || (boolBZU2 = c4h2.BZU("com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.SharingBroadcastflowMutationLoaderSectionsKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        zA002 = (FsT.A00 != i2 || (bool2 = FsT.A01) == null) ? FsT.A00(c1ye2, atomicIntegerA15, i2) : bool2.booleanValue();
                    } else {
                        zA002 = boolBZU2.booleanValue();
                    }
                    if (zA002) {
                        boolean z = this.A0L;
                        EnumC32463FLf enumC32463FLf = this.A04;
                        if (z && enumC32463FLf == EnumC32463FLf.A08) {
                            InterfaceC36313HNo interfaceC36313HNo = this.A05;
                            InterfaceC36404HRe interfaceC36404HRe = this.A06;
                            Set set2 = this.A0I;
                            ImmutableList.Builder builder = this.A0B;
                            GC2 gc2 = this.A07;
                            Context context = this.A00;
                            FbUserSession fbUserSession2 = this.A01;
                            AbstractC93764aE.A0j(1, interfaceC36313HNo, interfaceC36404HRe, set2);
                            AbstractC93764aE.A14(builder, gc2, context);
                            C24750yX.A0G(fbUserSession2, 8);
                            BroadcastFlowMemoryFromSectionLoader broadcastFlowMemoryFromSectionLoader = new BroadcastFlowMemoryFromSectionLoader();
                            broadcastFlowMemoryFromSectionLoader.A02 = interfaceC36313HNo;
                            broadcastFlowMemoryFromSectionLoader.A03 = interfaceC36404HRe;
                            broadcastFlowMemoryFromSectionLoader.A06 = set2;
                            broadcastFlowMemoryFromSectionLoader.A05 = builder;
                            broadcastFlowMemoryFromSectionLoader.A04 = gc2;
                            broadcastFlowMemoryFromSectionLoader.A00 = context;
                            broadcastFlowMemoryFromSectionLoader.A01 = fbUserSession2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = broadcastFlowMemoryFromSectionLoader;
                            obj4 = C1Y5.A02;
                        } else {
                            obj4 = C1Y5.A03;
                        }
                        this.A0F = obj4;
                        C18P.A17(c1ye2);
                        obj = this.A0F;
                        obj2 = C1Y5.A03;
                        try {
                            if (obj != obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.memorycamefrom.BroadcastFlowMemoryFromSectionLoader", "addSectionModel");
                                try {
                                    BroadcastFlowMemoryFromSectionLoader broadcastFlowMemoryFromSectionLoader2 = this.A08;
                                    AbstractC272018e.A05(99339);
                                    Context context2 = broadcastFlowMemoryFromSectionLoader2.A00;
                                    C24750yX.A0G(context2, 1);
                                    C271918d c271918dA00 = C271918d.A00(99325);
                                    G6C g6cB0k = broadcastFlowMemoryFromSectionLoader2.A03.B0k();
                                    C272118f.A01(68201);
                                    try {
                                        fbUserSession = broadcastFlowMemoryFromSectionLoader2.A01;
                                        string = C18N.A1X(C1CO.A0A(fbUserSession), 36323002278956747L) ? null : context2.getString(2132025543);
                                        set = broadcastFlowMemoryFromSectionLoader2.A06;
                                        AbstractC165637oT.A11(1, fbUserSession, g6cB0k, set);
                                        c34630Gcg = (C34630Gcg) AbstractC272018e.A07(context2, 99314);
                                        threadKey = g6cB0k.A05;
                                    } catch (Exception e) {
                                        C18960nH.A0J("BroadcastFlowMemoryFromSectionLoader", "BroadcastFlowSectionsLoader failure", e);
                                        broadcastFlowMemoryFromSectionLoader2.A04.A01(e);
                                    }
                                    if (threadKey == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    SettableFuture settableFutureA0f = C18N.A0f();
                                    C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(c34630Gcg.A02)).A02(threadKey);
                                    c113085RyA02.A02 = true;
                                    c113085RyA02.A03(new C35074Gk6(settableFutureA0f, c34630Gcg, 1));
                                    ImmutableList immutableList = (ImmutableList) settableFutureA0f.get();
                                    c271918dA00.get();
                                    GIZ gizA00 = C34270GFt.A00(context2, fbUserSession, g6cB0k, GHP.A00(immutableList, set, 1), string, "memories", set, true);
                                    ImmutableList.Builder builder2 = broadcastFlowMemoryFromSectionLoader2.A05;
                                    builder2.add((Object) gizA00);
                                    broadcastFlowMemoryFromSectionLoader2.A04.A00(builder2.build());
                                    C18P.A18(c1ye);
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            }
                            if (this.A0G == null) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye = this.A03;
                                c1ye.A02("messaging.sharing.broadcastflow.mutation.loader.sections.recentssectionloader.BroadcastFlowRecentsSectionLoader");
                                try {
                                    try {
                                        C4H2 c4h22 = this.A02;
                                        if (c4h22 == null || (boolBZU = c4h22.BZU("com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.SharingBroadcastflowMutationLoaderSectionsKillSwitch")) == null) {
                                            int i3 = C1Y5.A00;
                                            zA00 = (FsT.A00 != i3 || (bool = FsT.A01) == null) ? FsT.A00(c1ye, atomicIntegerA15, i3) : bool.booleanValue();
                                        } else {
                                            zA00 = boolBZU.booleanValue();
                                        }
                                        if (zA00 && (!this.A0K)) {
                                            InterfaceC36313HNo interfaceC36313HNo2 = this.A05;
                                            InterfaceC36404HRe interfaceC36404HRe2 = this.A06;
                                            Set set3 = this.A0I;
                                            ImmutableList.Builder builder3 = this.A0B;
                                            GC2 gc22 = this.A07;
                                            Context context3 = this.A00;
                                            FbUserSession fbUserSession3 = this.A01;
                                            AbstractC93764aE.A0j(1, interfaceC36313HNo2, interfaceC36404HRe2, set3);
                                            AbstractC93764aE.A14(builder3, gc22, context3);
                                            C24750yX.A0G(fbUserSession3, 8);
                                            BroadcastFlowRecentsSectionLoader broadcastFlowRecentsSectionLoader = new BroadcastFlowRecentsSectionLoader();
                                            broadcastFlowRecentsSectionLoader.A02 = interfaceC36313HNo2;
                                            broadcastFlowRecentsSectionLoader.A03 = interfaceC36404HRe2;
                                            broadcastFlowRecentsSectionLoader.A06 = set3;
                                            broadcastFlowRecentsSectionLoader.A05 = builder3;
                                            broadcastFlowRecentsSectionLoader.A04 = gc22;
                                            broadcastFlowRecentsSectionLoader.A00 = context3;
                                            broadcastFlowRecentsSectionLoader.A01 = fbUserSession3;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A09 = broadcastFlowRecentsSectionLoader;
                                            obj3 = C1Y5.A02;
                                        } else {
                                            obj3 = obj2;
                                        }
                                        this.A0G = obj3;
                                        C18P.A17(c1ye);
                                    } catch (Exception e3) {
                                        this.A0G = obj2;
                                        throw e3;
                                    }
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            if (this.A0G != obj2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.recentssectionloader.BroadcastFlowRecentsSectionLoader", "addSectionModel");
                                this.A09.A00();
                                C18P.A18(c1ye);
                            }
                            if (A00()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader", "addSectionModel");
                                this.A0M.A00();
                                C18P.A18(c1ye);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (!zA0F) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                } catch (Exception e4) {
                    this.A0F = C1Y5.A03;
                    throw e4;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36331HOg
    public void DCO() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A03;
        c1ye.A05("messaging.sharing.broadcastflow.mutation.loader.sectionsloader.BroadcastFlowSectionsLoaderInterfaceSpec", "startLoadMore");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.sharing.broadcastflow.mutation.loader.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader", "startLoadMore");
                try {
                    try {
                        this.A0M.A01();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
