package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.cql.dataclasses.XmaContentRefDataclassAdapter;
import java.util.Map;

/* renamed from: X.6ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138786ek {
    public static final C138786ek A00 = new C138786ek();

    public static final boolean A00(FbUserSession fbUserSession, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(fbUserSession, 1);
        return ((AbstractC187088rA) interfaceC164647mX).B09(AnonymousClass690.A00) != null && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082429752592L);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C139876gd A01(C6DJ c6dj) {
        Integer numBPX;
        Integer num;
        C6FI c6fiAAA;
        int iIntValue;
        C130766Df c130766Df = (C130766Df) c6dj;
        Long nullableLong = c130766Df.mResultSet.getNullableLong(0, 204);
        Enum enumA09 = null;
        if (nullableLong != null) {
            long jLongValue = nullableLong.longValue();
            XmaContentRefDataclassAdapter xmaContentRefDataclassAdapter = c130766Df.A01;
            if (xmaContentRefDataclassAdapter == null) {
                xmaContentRefDataclassAdapter = new XmaContentRefDataclassAdapter();
                c130766Df.A01 = xmaContentRefDataclassAdapter;
            }
            InterfaceC138806en interfaceC138806en = (InterfaceC138806en) xmaContentRefDataclassAdapter.getNullableAdaptedObject(0, new C63842us(c130766Df, 7));
            if (interfaceC138806en != null && (numBPX = c6dj.BPX()) != null && numBPX.intValue() == 3006 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321082428704007L)) {
                Object objBPU = c6dj.BPU();
                if (objBPU == null) {
                    C6FI c6fiAAA2 = interfaceC138806en.AAA();
                    if (c6fiAAA2 != null && c6fiAAA2.A02(C6FJ.class, "fetch_params") != null) {
                        num = C0RG.A01;
                    }
                    C139866gc c139866gc = (C139866gc) C272118f.A01(68596);
                    iIntValue = num.intValue();
                    if (iIntValue != 1) {
                        Map map = c139866gc.A01;
                        Long lValueOf = Long.valueOf(jLongValue);
                        if (map.get(lValueOf) == null) {
                            int iA00 = C139866gc.A00(c139866gc, jLongValue);
                            C139866gc.A01(c139866gc).markerStart(973799426, iA00);
                            C139866gc.A01(c139866gc).markerPoint(973799426, iA00, "xma_render_start");
                        }
                        if (map.get(lValueOf) != null && !c139866gc.A02.contains(lValueOf)) {
                            C139866gc.A01(c139866gc).markerPoint(973799426, C139866gc.A00(c139866gc, jLongValue), "xma_loading_view");
                        }
                    } else if (iIntValue != 2) {
                        c139866gc.A02(jLongValue, false);
                    } else {
                        c139866gc.A02(jLongValue, true);
                    }
                    return new C139876gd(interfaceC138806en, num, jLongValue);
                }
                enumA09 = ((AbstractC187648sH) objBPU).A09("target_type", EnumC138876eu.A1A);
                num = (enumA09 == EnumC138876eu.A0v || (c6fiAAA = interfaceC138806en.AAA()) == null || c6fiAAA.A02(C6FJ.class, "fetch_params") == null) ? C0RG.A0N : C0RG.A0C;
                C139866gc c139866gc2 = (C139866gc) C272118f.A01(68596);
                iIntValue = num.intValue();
                if (iIntValue != 1) {
                }
                return new C139876gd(interfaceC138806en, num, jLongValue);
            }
        }
        return null;
    }
}
