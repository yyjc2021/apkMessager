package p000X;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMaker$Dummy;
import com.google.common.collect.MapMakerInternalMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70563Lw {
    public static final C68523Al A00;

    static {
        MapMakerInternalMap.Strength strength = MapMakerInternalMap.Strength.A01;
        C68523Al c68523Al = new C68523Al();
        Equivalence.Equals equals = Equivalence.Equals.INSTANCE;
        Preconditions.checkNotNull(equals);
        c68523Al.A00 = new MapMakerInternalMap(equals, REB.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c68523Al;
    }

    public static final String A00(String str) {
        Object key;
        C68523Al c68523Al = A00;
        if (str == null) {
            throw AnonymousClass001.A0P("Tried to intern null string");
        }
        while (true) {
            MapMakerInternalMap mapMakerInternalMap = c68523Al.A00;
            int iA00 = MapMakerInternalMap.A00(mapMakerInternalMap, str);
            InterfaceC461320w interfaceC461320wA03 = MapMakerInternalMap.A01(mapMakerInternalMap, iA00).A03(str, iA00);
            if (interfaceC461320wA03 != null && (key = interfaceC461320wA03.getKey()) != null) {
                break;
            }
            if (mapMakerInternalMap.putIfAbsent(str, MapMaker$Dummy.A01) == null) {
                key = str;
                break;
            }
        }
        String str2 = (String) key;
        return str2 == null ? "" : str2;
    }

    public static final String A01(String str) {
        Object key;
        if (str == null) {
            return null;
        }
        C68523Al c68523Al = A00;
        while (true) {
            MapMakerInternalMap mapMakerInternalMap = c68523Al.A00;
            int iA00 = MapMakerInternalMap.A00(mapMakerInternalMap, str);
            InterfaceC461320w interfaceC461320wA03 = MapMakerInternalMap.A01(mapMakerInternalMap, iA00).A03(str, iA00);
            if (interfaceC461320wA03 != null && (key = interfaceC461320wA03.getKey()) != null) {
                break;
            }
            if (mapMakerInternalMap.putIfAbsent(str, MapMaker$Dummy.A01) == null) {
                key = str;
                break;
            }
        }
        return (String) key;
    }
}
