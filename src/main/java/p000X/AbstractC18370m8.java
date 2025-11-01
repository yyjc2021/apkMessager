package p000X;

import com.facebook.common.util.TriState;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0m8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC18370m8 {
    public static final InterfaceC18010lT A00 = new InterfaceC18010lT() { // from class: X.0m6
        @Override // p000X.InterfaceC18010lT
        public /* bridge */ /* synthetic */ TriState AGs(Object obj, Object obj2) {
            TriState triState = (TriState) obj;
            TriState triState2 = (TriState) obj2;
            C24750yX.A0I(triState, triState2);
            boolean zIsSet = triState.isSet();
            return (zIsSet && triState2.isSet()) ? (triState.asBoolean() && triState2.asBoolean()) ? TriState.YES : TriState.NO : zIsSet ? triState : triState2;
        }
    };
    public static final InterfaceC18010lT A01 = new InterfaceC18010lT() { // from class: X.0m7
        @Override // p000X.InterfaceC18010lT
        public /* bridge */ /* synthetic */ TriState AGs(Object obj, Object obj2) {
            TriState triState = (TriState) obj;
            TriState triState2 = (TriState) obj2;
            C24750yX.A0I(triState, triState2);
            boolean zIsSet = triState.isSet();
            return (zIsSet && triState2.isSet()) ? (triState.asBoolean() || triState2.asBoolean()) ? TriState.YES : TriState.NO : zIsSet ? triState : triState2;
        }
    };

    public static final TriState A00(InterfaceC18010lT interfaceC18010lT, TriState triState, List list) {
        if (list.isEmpty()) {
            return TriState.UNSET;
        }
        Iterator it = list.iterator();
        TriState triStateAGs = (TriState) it.next();
        while (it.hasNext()) {
            triStateAGs = interfaceC18010lT.AGs(triStateAGs, it.next());
            if (triStateAGs == triState) {
                return triStateAGs;
            }
        }
        return triStateAGs;
    }
}
