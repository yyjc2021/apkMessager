package p000X;

import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.8L3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8L3 implements Function {
    public final /* synthetic */ C8LM A00;
    public final /* synthetic */ Map A01;
    public final /* synthetic */ boolean A02;

    public C8L3(C8LM c8lm, Map map, boolean z) {
        this.A00 = c8lm;
        this.A01 = map;
        this.A02 = z;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC22266Aim interfaceC22266Aim = (InterfaceC22266Aim) obj;
        C8LM c8lm = this.A00;
        ConcurrentMap concurrentMap = c8lm.A06;
        Map map = this.A01;
        if (C24750yX.areEqual(concurrentMap, map) && c8lm.A07 == this.A02) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            int iA01 = AnonymousClass001.A01(entryA13.getValue());
            arrayListA0t2.add(key);
            AnonymousClass001.A1J(arrayListA0t, iA01);
        }
        if (interfaceC22266Aim != null) {
            boolean z = this.A02;
            C8LA c8la = (C8LA) interfaceC22266Aim;
            if (arrayListA0t2.size() != arrayListA0t.size()) {
                throw C18N.A0k();
            }
            int i = z ? 4 : 0;
            HashMap mapA0w = AnonymousClass001.A0w();
            int size = arrayListA0t2.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj2 = arrayListA0t2.get(i2);
                int iA012 = AnonymousClass001.A01(arrayListA0t.get(i2));
                int iIntValue = C8LA.A09[iA012].intValue();
                int i3 = 1;
                if (iIntValue != 0) {
                    i3 = 2;
                    if (iIntValue != 1) {
                        i3 = 3;
                        if (iIntValue != 2) {
                            throw AbstractC10760Rg.A03("Unknown legacy quality: ", iA012);
                        }
                    } else {
                        continue;
                    }
                }
                AnonymousClass001.A1E(obj2, mapA0w, i3);
            }
            AbstractC272018e.A05(66856);
            c8la.A00.DJP(new VideoSubscriptions(mapA0w, i, C18N.A1X(C1CO.A08(), 36318947829627635L)));
        }
        AbstractC165607oQ.A1T(C78343kV.A03, "SourcedConferenceCallImpl", "Subscribing to multiple streams");
        c8lm.A06.clear();
        c8lm.A07 = false;
        concurrentMap.putAll(map);
        c8lm.A07 = this.A02;
        return null;
    }
}
