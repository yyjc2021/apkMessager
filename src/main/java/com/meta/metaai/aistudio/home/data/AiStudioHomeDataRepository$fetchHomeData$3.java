package com.meta.metaai.aistudio.home.data;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C05A;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0WC;
import p000X.C28997Dkn;
import p000X.C29030Dls;
import p000X.C29031Dlt;
import p000X.C41904JrQ;
import p000X.C41974Jss;
import p000X.C42021Jtx;
import p000X.C4D0;
import p000X.EnumC39808IvF;
import p000X.EnumC39809IvG;
import p000X.EnumC39956Ixd;
import p000X.EnumC56818SXa;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.TSj;

/* loaded from: classes8.dex */
public final class AiStudioHomeDataRepository$fetchHomeData$3 implements InterfaceC17470kT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C42021Jtx A01;
    public final /* synthetic */ EnumC39808IvF A02;
    public final /* synthetic */ EnumC39809IvG A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;

    @DebugMetadata(m488c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2", m489f = "AiStudioHomeDataRepository.kt", i = {0, 0}, m490l = {196}, m491m = "invokeSuspend", n = {"$this$coroutineScope", "destination$iv$iv"}, s = {"L$0", "L$5"})
    /* renamed from: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2 */
    /* loaded from: classes6.dex */
    public final class C04942 extends C0NU implements Function2 {
        public final /* synthetic */ String $entryPoint;
        public final /* synthetic */ Integer $fetchCount;
        public final /* synthetic */ int $fetchCountForFeatured;
        public final /* synthetic */ boolean $forceRefresh;
        public final /* synthetic */ C41904JrQ $homeData;
        public final /* synthetic */ EnumC39808IvF $homeLayout;
        public final /* synthetic */ boolean $isPrefetch;
        public final /* synthetic */ EnumC39809IvG $source;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public boolean Z$0;
        public int label;
        public final /* synthetic */ C42021Jtx this$0;

        @DebugMetadata(m488c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2$1", m489f = "AiStudioHomeDataRepository.kt", i = {}, m490l = {160}, m491m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$2$1 */
        public final class AnonymousClass1 extends C0NU implements Function2 {
            public final /* synthetic */ String $entryPoint;
            public final /* synthetic */ int $fetchCountForFeatured;
            public final /* synthetic */ boolean $forceRefresh;
            public final /* synthetic */ boolean $isPrefetch;
            public int label;
            public final /* synthetic */ C42021Jtx this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C42021Jtx c42021Jtx, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2) {
                super(2, interfaceC09350Kg);
                this.this$0 = c42021Jtx;
                this.$fetchCountForFeatured = i;
                this.$entryPoint = str;
                this.$forceRefresh = z;
                this.$isPrefetch = z2;
            }

            @Override // p000X.AbstractC09620Lt
            public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
                return new AnonymousClass1(this.this$0, this.$entryPoint, interfaceC09350Kg, this.$fetchCountForFeatured, this.$forceRefresh, this.$isPrefetch);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
            }

            @Override // p000X.AbstractC09620Lt
            public final Object invokeSuspend(Object obj) {
                C0AY c0ay = C0AY.A02;
                int i = this.label;
                if (i == 0) {
                    C0AX.A01(obj);
                    C42021Jtx c42021Jtx = this.this$0;
                    int i2 = this.$fetchCountForFeatured;
                    String str = this.$entryPoint;
                    boolean z = this.$forceRefresh;
                    boolean z2 = this.$isPrefetch;
                    this.label = 1;
                    if (C42021Jtx.A04(c42021Jtx, str, null, this, i2, z, z2) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                return C0Es.A00;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04942(C42021Jtx c42021Jtx, EnumC39808IvF enumC39808IvF, EnumC39809IvG enumC39809IvG, C41904JrQ c41904JrQ, Integer num, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2) {
            super(2, interfaceC09350Kg);
            this.$homeLayout = enumC39808IvF;
            this.$homeData = c41904JrQ;
            this.this$0 = c42021Jtx;
            this.$fetchCountForFeatured = i;
            this.$entryPoint = str;
            this.$forceRefresh = z;
            this.$isPrefetch = z2;
            this.$source = enumC39809IvG;
            this.$fetchCount = num;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            EnumC39808IvF enumC39808IvF = this.$homeLayout;
            C41904JrQ c41904JrQ = this.$homeData;
            C42021Jtx c42021Jtx = this.this$0;
            int i = this.$fetchCountForFeatured;
            C04942 c04942 = new C04942(c42021Jtx, enumC39808IvF, this.$source, c41904JrQ, this.$fetchCount, this.$entryPoint, interfaceC09350Kg, i, this.$forceRefresh, this.$isPrefetch);
            c04942.L$0 = obj;
            return c04942;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C04942) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x003a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x007f -> B:39:0x002e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0081 -> B:40:0x0030). Please report as a decompilation issue!!! */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C4D0 c4d0;
            Object obj2;
            Integer num;
            C42021Jtx c42021Jtx;
            String str;
            boolean z;
            Collection collectionA1R;
            Iterator it;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                c4d0 = (C4D0) this.L$0;
                if (this.$homeLayout == EnumC39808IvF.A04) {
                    AbstractC42681u7.A02(null, null, new AnonymousClass1(this.this$0, this.$entryPoint, null, this.$fetchCountForFeatured, this.$forceRefresh, this.$isPrefetch), c4d0, 3);
                }
                if (!this.$homeData.A02.isEmpty()) {
                    List listA0p = AbstractC12100Xa.A0p(this.$homeData.A02.entrySet(), 2);
                    obj2 = this.$homeLayout;
                    num = this.$fetchCount;
                    c42021Jtx = this.this$0;
                    str = this.$entryPoint;
                    z = this.$isPrefetch;
                    collectionA1R = AnonymousClass177.A1R(listA0p);
                    it = listA0p.iterator();
                    if (it.hasNext()) {
                    }
                }
                return C0Es.A00;
            }
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            z = this.Z$0;
            collectionA1R = (Collection) this.L$7;
            it = (Iterator) this.L$6;
            Collection collection = (Collection) this.L$5;
            str = (String) this.L$4;
            c42021Jtx = (C42021Jtx) this.L$3;
            num = (Integer) this.L$2;
            obj2 = this.L$1;
            c4d0 = (C4D0) this.L$0;
            C0AX.A01(obj);
            Object objA02 = C0Es.A00;
            collectionA1R.add(objA02);
            collectionA1R = collection;
            if (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String str2 = (String) entryA13.getKey();
                C41974Jss c41974Jss = (C41974Jss) entryA13.getValue();
                Integer numA0k = (obj2 == EnumC39808IvF.A05 && c41974Jss.A02 == EnumC56818SXa.A0Y) ? AbstractC22352AkD.A0k(9) : num;
                if (c41974Jss.A02 == EnumC56818SXa.A0J) {
                    this.L$0 = c4d0;
                    this.L$1 = obj2;
                    this.L$2 = num;
                    this.L$3 = c42021Jtx;
                    this.L$4 = str;
                    this.L$5 = collectionA1R;
                    this.L$6 = it;
                    this.L$7 = collectionA1R;
                    this.Z$0 = z;
                    this.label = 1;
                    if (C42021Jtx.A03(c42021Jtx, num, str2, str, this, z) == c0ay) {
                        return c0ay;
                    }
                    collection = collectionA1R;
                    Object objA022 = C0Es.A00;
                    collectionA1R.add(objA022);
                    collectionA1R = collection;
                    if (it.hasNext()) {
                    }
                } else {
                    objA022 = AbstractC42681u7.A02(null, null, new C29031Dlt(c42021Jtx, numA0k, str2, str, (InterfaceC09350Kg) null, z), c4d0, 3);
                    collection = collectionA1R;
                    collectionA1R.add(objA022);
                    collectionA1R = collection;
                    if (it.hasNext()) {
                    }
                }
            }
            return C0Es.A00;
        }
    }

    @DebugMetadata(m488c = "com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$3", m489f = "AiStudioHomeDataRepository.kt", i = {0, 0}, m490l = {233}, m491m = "invokeSuspend", n = {"$this$coroutineScope", "destination$iv$iv"}, s = {"L$0", "L$4"})
    /* renamed from: com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3$3 */
    /* loaded from: classes6.dex */
    public final class C04953 extends C0NU implements Function2 {
        public final /* synthetic */ String $entryPoint;
        public final /* synthetic */ Integer $fetchCount;
        public final /* synthetic */ C41904JrQ $homeData;
        public final /* synthetic */ boolean $isPrefetch;
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public boolean Z$0;
        public int label;
        public final /* synthetic */ C42021Jtx this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04953(C42021Jtx c42021Jtx, C41904JrQ c41904JrQ, Integer num, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
            super(2, interfaceC09350Kg);
            this.$homeData = c41904JrQ;
            this.this$0 = c42021Jtx;
            this.$fetchCount = num;
            this.$entryPoint = str;
            this.$isPrefetch = z;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            C04953 c04953 = new C04953(this.this$0, this.$homeData, this.$fetchCount, this.$entryPoint, interfaceC09350Kg, this.$isPrefetch);
            c04953.L$0 = obj;
            return c04953;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C04953) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x006b -> B:28:0x002a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x006d -> B:29:0x002c). Please report as a decompilation issue!!! */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C4D0 c4d0;
            C42021Jtx c42021Jtx;
            Integer num;
            String str;
            boolean z;
            Collection collectionA1R;
            Iterator it;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                c4d0 = (C4D0) this.L$0;
                List listA0o = AbstractC12100Xa.A0o(this.$homeData.A02.entrySet(), 2);
                c42021Jtx = this.this$0;
                num = this.$fetchCount;
                str = this.$entryPoint;
                z = this.$isPrefetch;
                collectionA1R = AnonymousClass177.A1R(listA0o);
                it = listA0o.iterator();
                if (!it.hasNext()) {
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                z = this.Z$0;
                collectionA1R = (Collection) this.L$6;
                it = (Iterator) this.L$5;
                Collection collection = (Collection) this.L$4;
                str = (String) this.L$3;
                num = (Integer) this.L$2;
                c42021Jtx = (C42021Jtx) this.L$1;
                c4d0 = (C4D0) this.L$0;
                C0AX.A01(obj);
                Object objA02 = C0Es.A00;
                collectionA1R.add(objA02);
                collectionA1R = collection;
                if (!it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((C41974Jss) entry.getValue()).A02 == EnumC56818SXa.A0J) {
                        String str2 = ((C41974Jss) entry.getValue()).A04;
                        this.L$0 = c4d0;
                        this.L$1 = c42021Jtx;
                        this.L$2 = num;
                        this.L$3 = str;
                        this.L$4 = collectionA1R;
                        this.L$5 = it;
                        this.L$6 = collectionA1R;
                        this.Z$0 = z;
                        this.label = 1;
                        if (C42021Jtx.A03(c42021Jtx, num, str2, str, this, z) == c0ay) {
                            return c0ay;
                        }
                        collection = collectionA1R;
                        Object objA022 = C0Es.A00;
                        collectionA1R.add(objA022);
                        collectionA1R = collection;
                        if (!it.hasNext()) {
                            return C0Es.A00;
                        }
                    } else {
                        objA022 = AbstractC42681u7.A02(null, null, new C29030Dls(c42021Jtx, num, entry, str, null, 5, z), c4d0, 3);
                        collection = collectionA1R;
                        collectionA1R.add(objA022);
                        collectionA1R = collection;
                        if (!it.hasNext()) {
                        }
                    }
                }
            }
        }
    }

    public AiStudioHomeDataRepository$fetchHomeData$3(C42021Jtx c42021Jtx, EnumC39808IvF enumC39808IvF, EnumC39809IvG enumC39809IvG, Integer num, String str, int i, boolean z, boolean z2) {
        this.A01 = c42021Jtx;
        this.A02 = enumC39808IvF;
        this.A00 = i;
        this.A05 = str;
        this.A06 = z;
        this.A07 = z2;
        this.A03 = enumC39809IvG;
        this.A04 = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    @Override // p000X.InterfaceC17470kT
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(C41904JrQ c41904JrQ, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        Object value;
        LinkedHashMap linkedHashMapA04;
        AiStudioHomeDataRepository$fetchHomeData$3 aiStudioHomeDataRepository$fetchHomeData$3;
        C41904JrQ c41904JrQ2 = c41904JrQ;
        if (C28997Dkn.A00(24, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 24);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C42021Jtx c42021Jtx = this.A01;
            C0WC c0wc = c42021Jtx.A03;
            do {
                value = c0wc.getValue();
                linkedHashMapA04 = C05A.A04(((C41904JrQ) value).A02);
                Iterator itA12 = AnonymousClass001.A12(c41904JrQ2.A02);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Object key = entryA13.getKey();
                    C41974Jss c41974Jss = (C41974Jss) entryA13.getValue();
                    C41974Jss c41974Jss2 = (C41974Jss) linkedHashMapA04.get(key);
                    if (c41974Jss2 == null) {
                        c41974Jss2 = c41974Jss;
                    }
                    String str = c41974Jss.A03;
                    EnumC39956Ixd enumC39956Ixd = c41974Jss2.A00;
                    String str2 = c41974Jss2.A04;
                    linkedHashMapA04.put(key, C41974Jss.A00(enumC39956Ixd, c41974Jss2.A01, c41974Jss2.A02, str2, str, c41974Jss2.A06, c41974Jss2.A05));
                }
            } while (!c0wc.AH4(value, C41904JrQ.A00(c41904JrQ2.A00, c41904JrQ2.A01, TSj.A03(linkedHashMapA04))));
            EnumC39808IvF enumC39808IvF = this.A02;
            int i3 = this.A00;
            C04942 c04942 = new C04942(c42021Jtx, enumC39808IvF, this.A03, c41904JrQ2, this.A04, this.A05, null, i3, this.A06, this.A07);
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = c41904JrQ2;
            c28997Dkn.A00 = 1;
            if (AbstractC42831uN.A00(c28997Dkn, c04942) == c0ay) {
                return c0ay;
            }
            aiStudioHomeDataRepository$fetchHomeData$3 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            c41904JrQ2 = (C41904JrQ) c28997Dkn.A02;
            aiStudioHomeDataRepository$fetchHomeData$3 = (AiStudioHomeDataRepository$fetchHomeData$3) c28997Dkn.A01;
            C0AX.A01(obj);
        }
        EnumC39808IvF enumC39808IvF2 = aiStudioHomeDataRepository$fetchHomeData$3.A02;
        if (enumC39808IvF2 == EnumC39808IvF.A03 || enumC39808IvF2 == EnumC39808IvF.A04 || enumC39808IvF2 == EnumC39808IvF.A05) {
            C04953 c04953 = new C04953(aiStudioHomeDataRepository$fetchHomeData$3.A01, c41904JrQ2, aiStudioHomeDataRepository$fetchHomeData$3.A04, aiStudioHomeDataRepository$fetchHomeData$3.A05, null, aiStudioHomeDataRepository$fetchHomeData$3.A07);
            c28997Dkn.A01 = null;
            c28997Dkn.A02 = null;
            c28997Dkn.A00 = 2;
            if (AbstractC42831uN.A00(c28997Dkn, c04953) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
