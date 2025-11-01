package p000X;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1GB */
/* loaded from: classes2.dex */
public abstract class C1GB implements C4BZ, Cloneable {
    public static final int ERROR_EVENT_HANDLER_ID = -1048037474;
    public static final String MISMATCHING_BASE_CONTEXT = "Component:MismatchingBaseContext";
    public static final String NULL_KEY_SET = "Component:NullKeySet";
    public Context mBuilderContext;
    public String mBuilderContextName;
    public final AbstractC683939u mDebugAttributesHolder;
    public C89744Gn mErrorEventHandler;
    public C57162hE mHandle;
    public boolean mHasManualKey;
    public int mId;
    public String mKey;
    public final int mTypeId;
    public static final InterfaceC90834Lu sMeasureFunction = new C1GC();
    public static final Map sTypeIdByComponentType = new HashMap();
    public static final AtomicInteger sComponentTypeId = new AtomicInteger();
    public static final AtomicInteger sIdGenerator = new AtomicInteger(1);
    public static final Object[] EMPTY_ARRAY = new Object[0];

    public C1GB(int i) {
        this.mId = sIdGenerator.getAndIncrement();
        this.mDebugAttributesHolder = null;
        this.mTypeId = getOrCreateId(Integer.valueOf(i));
    }

    public static C2H4 A00(C41681s6 c41681s6) {
        return new C2H4(c41681s6, new ArrayList());
    }

    @NeverInline
    public static AnonymousClass260 A01(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        return anonymousClass260 == null ? c41681s6.A0I() : anonymousClass260;
    }

    public static C29X A02(C29X c29x, Integer num, Object obj) {
        return new C29X(c29x, new C50192Ix(num, obj));
    }

    public static C5GI A03(FbUserSession fbUserSession, C41681s6 c41681s6, EnumC53342Zk enumC53342Zk, MigColorScheme migColorScheme, int i) {
        C5GJ c5gjA05 = C5GI.A05(c41681s6);
        c5gjA05.A2S(fbUserSession);
        c5gjA05.A2R(i);
        c5gjA05.A2Q(8);
        c5gjA05.A2P(0.0f);
        c5gjA05.A01.A06 = EnumC53632aD.TOP_RIGHT;
        c5gjA05.A2T(enumC53342Zk);
        c5gjA05.A2U(migColorScheme);
        return c5gjA05.A2N();
    }

    @NeverInline
    public static void A04(C89744Gn c89744Gn, Object obj) {
        C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
    }

    public static LinkedList generateHierarchy(String str) {
        Integer numA0e;
        LinkedList linkedListA11 = C18N.A11();
        String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        Map map = sTypeIdByComponentType;
        synchronized (map) {
            for (String strA0k : strArrSplit) {
                C24750yX.A0G(strA0k, 0);
                if (!C24750yX.A0W("$", 1, strA0k)) {
                    String strA0a = AbstractC10760Rg.A0a("id(", strA0k, ')');
                    C10610Qo c10610QoA00 = C03L.A00(strA0k, C29A.A00);
                    if (c10610QoA00 == null || (numA0e = AbstractC18180ln.A0e(c10610QoA00.A00())) == null) {
                        strA0k = strA0a;
                    } else {
                        int iIntValue = numA0e.intValue();
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                            Object key = entryA13.getKey();
                            if (AnonymousClass001.A01(entryA13.getValue()) == iIntValue) {
                                strA0k = key instanceof Class ? AbstractC10760Rg.A0k("<cls>", ((Class) key).getName(), "</cls>") : key.toString();
                            }
                        }
                        strA0k = strA0a;
                    }
                }
                linkedListA11.add(strA0k);
            }
        }
        return linkedListA11;
    }

    public static String getBuilderContextName(Context context) {
        if (context == null) {
            return StrictModeDI.empty;
        }
        return AbstractC10760Rg.A0H(context.hashCode(), "<cls>", context.getClass().getName(), "</cls>@");
    }

    public static C52052Sj getEventTrigger(C41681s6 c41681s6, int i, String str) {
        C20F c20f;
        if (c41681s6.A02 == null || (c20f = c41681s6.A0D) == null) {
            return null;
        }
        return c20f.A03.An2(AbstractC10760Rg.A0i(c41681s6.A0O(), str, i));
    }

    public static int getOrCreateId(Object obj) {
        int iIncrementAndGet;
        Map map = sTypeIdByComponentType;
        synchronized (map) {
            Integer num = (Integer) map.get(obj);
            if (num != null) {
                iIncrementAndGet = num.intValue();
            } else {
                iIncrementAndGet = sComponentTypeId.incrementAndGet();
                map.put(obj, Integer.valueOf(iIncrementAndGet));
            }
        }
        return iIncrementAndGet;
    }

    public static Object getTreePropFromParent(C45111yW c45111yW, Class cls) {
        if (c45111yW == null) {
            return null;
        }
        return c45111yW.A01(cls);
    }

    public static boolean hasCachedNode(C466623n c466623n, C1GB c1gb) {
        return C466223j.A02(c466623n.A07, c1gb.mId);
    }

    public static boolean isEfficientEqualityConfigEnabled(C1GB c1gb) {
        int iIntValue = AnonymousClass050.defaultInstance.A05.intValue();
        return iIntValue != 2 ? iIntValue == 1 && (c1gb instanceof AbstractC63432tz) && isLayoutSpec(c1gb) : c1gb instanceof AbstractC63432tz;
    }

    public static boolean isLayoutSpec(C1GB c1gb) {
        return c1gb != null && c1gb.getMountType() == EnumC472725y.NONE;
    }

    public static boolean isLayoutSpecWithSizeSpec(C1GB c1gb) {
        return c1gb != null && c1gb.getMountType() == EnumC472725y.NONE && c1gb.canMeasure();
    }

    public static boolean isMountSpec(C1GB c1gb) {
        return (c1gb == null || c1gb.getMountType() == EnumC472725y.NONE) ? false : true;
    }

    public static boolean isPrimitive(C1GB c1gb) {
        return c1gb != null && c1gb.getMountType() == EnumC472725y.PRIMITIVE;
    }

    public static C52052Sj newEventTrigger(C41681s6 c41681s6, C1GB c1gb, int i) {
        return new C52052Sj(c1gb.mHandle, c41681s6.A02 == null ? "" : c41681s6.A0O(), c1gb.getKey(), i);
    }

    public static void registerWorkingRange(C41681s6 c41681s6, String str, InterfaceC75363cv interfaceC75363cv, C1GB c1gb, String str2) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C24750yX.A0G(str, 0);
        C24750yX.A0G(interfaceC75363cv, 1);
        ((List) anonymousClass260A0I.A08.getValue()).add(new C64552wB(anonymousClass260A0I, interfaceC75363cv, str));
    }

    public static Object retrieveValue(C45441zC c45441zC) {
        if (c45441zC != null) {
            return c45441zC.A00;
        }
        return null;
    }

    public boolean canMeasure() {
        return false;
    }

    public final Object clone() {
        return super.clone();
    }

    public final C29G consumeLayoutCreatedInWillRender(C466623n c466623n, C41681s6 c41681s6) {
        return null;
    }

    public final Object createMountContent(Context context) {
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            C18P.A15(this, "createMountContent:");
        }
        try {
            return onCreateMountContent(context);
        } finally {
            if (zBc3) {
                ComponentsSystrace.A00();
            }
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Object getDebugAttribute(AbstractC683839t abstractC683839t) {
        throw AnonymousClass001.A0T("This shouldn't get accessed when not initialized");
    }

    public Map getDebugAttributes() {
        throw AnonymousClass001.A0T("This shouldn't get accessed when not initialized");
    }

    public final C89744Gn getErrorHandler(C41681s6 c41681s6) {
        return c41681s6.A0I().A02;
    }

    public final String getFullyQualifiedName() {
        return AnonymousClass001.A0Y(this);
    }

    public final C57162hE getHandle() {
        return this.mHandle;
    }

    public final int getInstanceId() {
        return this.mId;
    }

    public final String getKey() {
        String str = this.mKey;
        if (str != null) {
            return str;
        }
        if (this.mHasManualKey) {
            throw C18O.A0X("Should not have null manual key! (", getSimpleName(), ")");
        }
        String string = Integer.toString(this.mTypeId);
        this.mKey = string;
        return string;
    }

    public final C29G getLayoutCreatedInWillRender(C466623n c466623n) {
        return null;
    }

    public EnumC472725y getMountType() {
        return EnumC472725y.NONE;
    }

    public Object[] getProps() {
        return null;
    }

    public String getSimpleName() {
        return C29Z.A00(getClass());
    }

    public final int getTypeId() {
        return this.mTypeId;
    }

    public final boolean hasHandle() {
        return this.mHandle != null;
    }

    public final boolean hasManualKey() {
        return this.mHasManualKey;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public boolean implementsShouldUpdate() {
        return false;
    }

    public boolean isEqualivalentTreePropContainer(C41681s6 c41681s6, C41681s6 c41681s62) {
        return true;
    }

    public boolean isEquivalentProps(C1GB c1gb) {
        if (this == c1gb) {
            return true;
        }
        if (c1gb == null || getClass() != c1gb.getClass()) {
            return false;
        }
        if (this.mId != c1gb.mId) {
            return C82753sd.A06(this, c1gb);
        }
        return true;
    }

    public boolean isPureRender() {
        return false;
    }

    /* renamed from: lambda$measure$0$com-facebook-litho-Component */
    public /* synthetic */ C0Es m502lambda$measure$0$comfacebooklithoComponent(C41681s6 c41681s6, Map map) {
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null) {
            map.put("key", c41681s6.A0O());
            map.put(Property.SYMBOL_Z_ORDER_SOURCE, c1gb);
        }
        map.put("measured.component", toString());
        map.put("measured.key", getKey());
        StringBuilder sbA0k = AnonymousClass001.A0k();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i = 5;
        do {
            sbA0k.append(stackTrace[i]);
            sbA0k.append("\n");
            i++;
        } while (i < 15);
        map.put(AbstractC50862Ofx.A00(42), sbA0k.toString());
        return C0Es.A00;
    }

    public C1GB makeShallowCopy() {
        try {
            return (C1GB) super.clone();
        } catch (CloneNotSupportedException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    public final C1GB makeShallowCopyWithNewId() {
        C1GB c1gbMakeShallowCopy = makeShallowCopy();
        c1gbMakeShallowCopy.mId = sIdGenerator.getAndIncrement();
        return c1gbMakeShallowCopy;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC44614KzY measure(C41681s6 c41681s6, int i, int i2, boolean z) {
        C29G c29gA03;
        C466623n c466623n;
        ThreadLocal threadLocal = c41681s6.A0F;
        C4D3 c4d3 = (C4D3) threadLocal.get();
        Integer num = AnonymousClass050.defaultInstance.A08;
        boolean z2 = c4d3 instanceof C466623n;
        if (z2 && !((C466623n) c4d3).A0A) {
            if (num == C0RG.A01) {
                throw C18O.A0W(getSimpleName(), ": Measuring a component during resolve is forbidden as it can lead to undefined behaviors. Please consider using the RenderWithConstraints API (for KComponents) or @OnCreateLayoutWithSizeSpec annotation (for Spec Components)");
            }
            AbstractC82113rT.A00(C1HA.A02, "Component:MeasureInResolve.v2", new C74283ar(this, c41681s6, 0), -1);
        }
        if (c4d3 == null) {
            if (z) {
                throw C18O.A0W(getSimpleName(), ": Trying to measure outside of layout calculation. See Component#measureMightNotCacheInternalNode instead.");
            }
            return measureMightNotCacheInternalNode(c41681s6, i, i2);
        }
        int iAvs = c4d3.Avs();
        int iBBE = c4d3.BBE();
        C466223j c466223jAcy = z ? c4d3.Acy() : new C466223j(null);
        C20H c20hBL3 = c4d3.BL3();
        C466623n c466623n2 = z2 ? (C466623n) c4d3 : null;
        C2H3 c2h3A00 = C466223j.A00(c466223jAcy, this.mId);
        if (c2h3A00 != null) {
            C2H2 c2h2 = c2h3A00.A02;
            if (!C2I9.A00(c2h2.A01, i, c2h3A00.getWidth()) || !C2I9.A00(c2h2.A00, i2, c2h3A00.getHeight())) {
                c466223jAcy.A04(this);
                try {
                    if (c2h3A00 != null) {
                        c2h3A00.A03();
                        c29gA03 = c2h3A00.A03();
                        c466623n = null;
                    } else {
                        c466623n = new C466623n(c466223jAcy, null, null, c20hBL3, C18170lm.A00, c4d3.BL1(), iAvs, iBBE, c4d3.BUy(), true);
                        threadLocal.set(c466623n);
                        c29gA03 = C472525w.A03(this, c41681s6, c466623n);
                    }
                    if (c466623n2 != null && c466623n2.A00() && c29gA03 != null) {
                        return null;
                    }
                    C49602Gl c49602Gl = new C49602Gl(c41681s6, null, c466223jAcy, null, c20hBL3, new C49592Gk(null), C18170lm.A00, c4d3.BL1(), iAvs, iBBE, c4d3.BUy());
                    Context context = c41681s6.A0C;
                    C24750yX.A0G(context, 1);
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    c2h3A00 = AbstractC49612Gm.A00(context, c49602Gl, c29gA03, AbstractC49552Gg.A00(i, i2));
                    if (c2h3A00 == null) {
                        return null;
                    }
                    C53842aY.A00(c466623n, c4d3);
                    C53842aY.A00(c49602Gl, c4d3);
                    threadLocal.set(c4d3);
                    C29G c29gA032 = c2h3A00.A03();
                    int i3 = this.mId;
                    if (c466223jAcy.A00) {
                        throw AnonymousClass001.A0P("Cannot write into a frozen cache.");
                    }
                    c466223jAcy.A01.A08(i3, c29gA032);
                    c466223jAcy.A03.put(c29gA032, c2h3A00);
                } finally {
                    threadLocal.set(c4d3);
                }
            }
        }
        if (z) {
            return c2h3A00;
        }
        c466223jAcy.A04(this);
        return c2h3A00;
    }

    @Deprecated
    public final void measureMightNotCacheInternalNode(C41681s6 c41681s6, int i, int i2, C44301x5 c44301x5) {
        InterfaceC44614KzY interfaceC44614KzYMeasureMightNotCacheInternalNode = measureMightNotCacheInternalNode(c41681s6, i, i2);
        c44301x5.A01 = interfaceC44614KzYMeasureMightNotCacheInternalNode == null ? 0 : interfaceC44614KzYMeasureMightNotCacheInternalNode.getWidth();
        c44301x5.A00 = interfaceC44614KzYMeasureMightNotCacheInternalNode != null ? interfaceC44614KzYMeasureMightNotCacheInternalNode.getHeight() : 0;
    }

    public Object onCreateMountContent(Context context) {
        throw AnonymousClass001.A0T("Trying to mount a MountSpec that doesn't implement @OnCreateMountContent");
    }

    public abstract C2G3 resolve(C466623n c466623n, AnonymousClass260 anonymousClass260, int i, int i2);

    public abstract C2G3 resolveDeferred(C4D3 c4d3, C41681s6 c41681s6, C41681s6 c41681s62);

    public final void setBuilderContext(Context context) {
        this.mBuilderContext = context;
    }

    public final void setBuilderContextName(String str) {
        this.mBuilderContextName = str;
    }

    public void setDebugAttributeKey(AbstractC683839t abstractC683839t, Object obj) {
    }

    public final void setErrorEventHandlerDuringRender(C89744Gn c89744Gn) {
        this.mErrorEventHandler = c89744Gn;
    }

    public final void setHandle(C57162hE c57162hE) {
        this.mHandle = c57162hE;
    }

    public final void setKey(String str) {
        this.mHasManualKey = true;
        if (str == null) {
            throw AnonymousClass001.A0L("key must not be null");
        }
        this.mKey = str;
    }

    public final boolean shouldComponentUpdate(C41681s6 c41681s6, C1GB c1gb, C41681s6 c41681s62, C1GB c1gb2) {
        AbstractC64162vT abstractC64162vTA00;
        AbstractC64162vT abstractC64162vTA002 = null;
        if (c41681s6 == null) {
            abstractC64162vTA00 = null;
        } else {
            AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s6.A0I();
            }
            abstractC64162vTA00 = anonymousClass260A0I.A00();
        }
        if (c41681s62 != null) {
            AnonymousClass260 anonymousClass260A0I2 = c41681s62.A05;
            if (anonymousClass260A0I2 == null) {
                anonymousClass260A0I2 = c41681s62.A0I();
            }
            abstractC64162vTA002 = anonymousClass260A0I2.A00();
        }
        boolean zShouldUpdate = shouldUpdate(c1gb, abstractC64162vTA00, c1gb2, abstractC64162vTA002);
        if (implementsShouldUpdate()) {
            return zShouldUpdate;
        }
        if (zShouldUpdate) {
            return true;
        }
        return (c41681s6 == null || c41681s62 == null || c1gb == null || c1gb.isEqualivalentTreePropContainer(c41681s6, c41681s62)) ? false : true;
    }

    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        return (isPureRender() && C82753sd.A05(c1gb, c1gb2, false) && (abstractC64162vT != null ? !(abstractC64162vT2 == null || !C82753sd.A06(abstractC64162vT, abstractC64162vT2)) : abstractC64162vT2 == null)) ? false : true;
    }

    public final String toString() {
        return getSimpleName();
    }

    public boolean usesLocalStateContainer() {
        return false;
    }

    public C1GB() {
        this.mId = sIdGenerator.getAndIncrement();
        this.mDebugAttributesHolder = null;
        this.mTypeId = getOrCreateId(getClass());
    }

    public static C52052Sj getEventTrigger(C41681s6 c41681s6, int i, C57162hE c57162hE) {
        C4BP c4bp = c57162hE.A01;
        if (c4bp == null) {
            return null;
        }
        return c4bp.An1(c57162hE, i);
    }

    @Deprecated
    public static C52052Sj newEventTrigger(C41681s6 c41681s6, String str, int i) {
        String strA0O;
        if (c41681s6.A02 == null) {
            strA0O = "";
        } else {
            strA0O = c41681s6.A0O();
        }
        return new C52052Sj(null, strA0O, str, i);
    }

    public final String getBuilderContextName() {
        return this.mBuilderContextName;
    }

    public final C89744Gn getErrorHandler() {
        return this.mErrorEventHandler;
    }

    @Override // p000X.C4BZ
    public boolean isEquivalentTo(C1GB c1gb) {
        return isEquivalentProps(c1gb);
    }

    public final void measure(C41681s6 c41681s6, int i, int i2, C44301x5 c44301x5, boolean z) {
        int width;
        InterfaceC44614KzY interfaceC44614KzYMeasure = measure(c41681s6, i, i2, z);
        int height = 0;
        if (interfaceC44614KzYMeasure == null) {
            width = 0;
        } else {
            width = interfaceC44614KzYMeasure.getWidth();
        }
        c44301x5.A01 = width;
        if (interfaceC44614KzYMeasure != null) {
            height = interfaceC44614KzYMeasure.getHeight();
        }
        c44301x5.A00 = height;
    }

    @Deprecated
    public final InterfaceC44614KzY measureMightNotCacheInternalNode(C41681s6 c41681s6, int i, int i2) {
        int i3;
        boolean zA01;
        C41681s6 c41681s62 = c41681s6;
        C4D3 c4d3 = (C4D3) c41681s62.A0F.get();
        if (c4d3 != null && !c4d3.BXu()) {
            return measure(c41681s62, i, i2, true);
        }
        try {
            C20F c20f = c41681s62.A0D;
            if (c20f == null) {
                ComponentTree componentTreeA00 = new AnonymousClass209(c41681s62).A00();
                i3 = componentTreeA00.A0T;
                Context context = c41681s62.A0C;
                C45111yW c45111yW = c41681s62.A07;
                c41681s62 = new C41681s6(context, componentTreeA00.A0V.A03, new C20F(componentTreeA00, componentTreeA00, componentTreeA00, componentTreeA00, componentTreeA00, componentTreeA00, i3), c41681s62.A04, c45111yW, c41681s62.A06, c41681s62.A08);
            } else {
                i3 = c20f.A00;
            }
            C466223j c466223j = new C466223j(null);
            C20H c20h = new C20H(null);
            if (c4d3 == null) {
                zA01 = C466423l.A01((AccessibilityManager) c41681s62.A0C.getSystemService("accessibility"));
            } else {
                zA01 = c4d3.BUy();
            }
            C466623n c466623n = new C466623n(c466223j, null, null, c20h, C18170lm.A00, i3, 0, -1, zA01, true);
            ThreadLocal threadLocal = c41681s62.A0F;
            threadLocal.set(c466623n);
            InterfaceC44614KzY interfaceC44614KzYMeasure = measure(c41681s62, i, i2, false);
            threadLocal.set(c4d3);
            return interfaceC44614KzYMeasure;
        } catch (Throwable th) {
            c41681s62.A0F.set(c4d3);
            throw th;
        }
    }

    public final void measure(C41681s6 c41681s6, int i, int i2, C44301x5 c44301x5) {
        measure(c41681s6, i, i2, c44301x5, true);
    }
}
