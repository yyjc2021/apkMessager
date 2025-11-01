package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageCard;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import java.util.BitSet;
import java.util.Collection;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.94B */
/* loaded from: classes5.dex */
public abstract class C94B implements InterfaceC163787l1, InterfaceC163777l0 {
    public final C41681s6 A00;
    public final C140876iQ A01;
    public final C140866iP A02;

    public C94B(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = new C140866iP(this);
        this.A01 = new LinkedHashMap<String, ComponentTree>() { // from class: X.6iQ
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj == null || (obj instanceof String)) {
                    return super.containsKey(obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj == null || (obj instanceof ComponentTree)) {
                    return super.containsValue(obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set entrySet() {
                return super.entrySet();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj == null || (obj instanceof String)) {
                    return super.get(obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return (obj == null || (obj instanceof String)) ? super.getOrDefault(obj, obj2) : obj2;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set keySet() {
                return super.keySet();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj == null || (obj instanceof String)) {
                    return super.remove(obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, ComponentTree> entry) {
                return size() > 20;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return super.size();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection values() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                boolean z;
                if (obj == null) {
                    z = true;
                } else {
                    z = obj instanceof String;
                }
                if (!z || (obj2 != null && !(obj2 instanceof ComponentTree))) {
                    return false;
                }
                return super.remove(obj, obj2);
            }
        };
        this.A00 = new C41681s6(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A02(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, C183028jP c183028jP, InterfaceC187018r0 interfaceC187018r0) {
        if (!(this instanceof C9SA)) {
            C24750yX.A0G(interfaceC22305AjS, 2);
            return A04(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjS, c181488gO, interfaceC187018r0);
        }
        C9SA c9sa = (C9SA) this;
        C24750yX.A0G(interfaceC22305AjS, 2);
        boolean z = false;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        I8V i8vBHs = interfaceC22305AjS.BHs();
        if (i8vBHs != null) {
            String strA0t = i8vBHs.A0t(-2061635299);
            if (strA0t != null) {
                C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A2q(strA0t);
                c2heA0o.A2b();
                c2heA0o.A2V();
                c2heA0o.A2p(interfaceC187048r6 == null ? c9sa.A00 : AbstractC93734aB.A0m(interfaceC187048r6));
                c2heA0o.A01.A00 = ((AbstractC88894Cm) c2heA0o).A02.A02(2.0f);
                AbstractC165607oQ.A1L(c26uA01, c2heA0o);
            }
            String strA0t2 = i8vBHs.A0t(1717754021);
            if (strA0t2 != null) {
                C34161G9y c34161G9y = (C34161G9y) C1C7.A02(null, fbUserSession, 69243);
                Message message = c181488gO.A03;
                ThreadKey threadKey = message.A0V;
                if (threadKey != null) {
                    synchronized (c34161G9y) {
                        c34161G9y.A01.Cjv(strA0t2, threadKey);
                    }
                }
                ImmutableList immutableListA04 = ((C51442Pk) C1C7.A02(null, fbUserSession, 65743)).A04(new SingletonImmutableSet(C18O.A0c(strA0t2)));
                MontageCard montageCard = !immutableListA04.isEmpty() ? (MontageCard) immutableListA04.get(0) : null;
                FSo fSo = new FSo();
                fSo.A00 = montageCard;
                C32048Ey8 c32048Ey8 = new C32048Ey8();
                C195109Ij c195109Ij = new C195109Ij(c32048Ey8, c41681s6, 0, 0);
                c195109Ij.A03 = new String[]{"fbUserSession", "groupWithNewerRow", "isMessageFromLoggedInUser", "montageXmaDataContainer", "reshareMessage", "shareIntent", "threadKey", "xmaCallback"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(8);
                c195109Ij.A02 = bitSetA1D;
                c195109Ij.A01 = c32048Ey8;
                c195109Ij.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c32048Ey8.A01 = fbUserSession;
                bitSetA1D.set(0);
                c32048Ey8.A04 = fSo;
                bitSetA1D.set(3);
                c32048Ey8.A05 = interfaceC187018r0;
                bitSetA1D.set(7);
                c32048Ey8.A02 = message;
                bitSetA1D.set(4);
                c32048Ey8.A03 = threadKey;
                bitSetA1D.set(6);
                FMK fmk = (FMK) i8vBHs.A0h(FMK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -558163204);
                C32048Ey8 c32048Ey82 = c195109Ij.A01;
                c32048Ey82.A00 = fmk;
                BitSet bitSet = c195109Ij.A02;
                bitSet.set(5);
                if (c183028jP != null) {
                    boolean z2 = c183028jP.A00;
                    c32048Ey82.A06 = z2;
                    bitSet.set(1);
                    if (c183028jP != null && c183028jP.A01) {
                        z = true;
                    }
                    c32048Ey82.A07 = z;
                    bitSet.set(2);
                    c195109Ij.A0p(148.0f);
                    c195109Ij.A0a(232.0f);
                    c26uA01.A2O(c195109Ij);
                }
            }
        }
        return c26uA01.A00;
    }

    public String A03(InterfaceC22305AjS interfaceC22305AjS, Message message) {
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = message.A1f;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (interfaceC22305AjS == c118265hNBG0) {
            return str;
        }
        ImmutableList immutableListA0z = c118265hNBG0.A0z();
        C24750yX.A0C(immutableListA0z);
        int iIndexOf = immutableListA0z.indexOf(interfaceC22305AjS);
        if (iIndexOf == -1) {
            throw C18N.A0k();
        }
        String strA0h = AbstractC10760Rg.A0h(str, "_", iIndexOf);
        C24750yX.A0C(strA0h);
        return strA0h;
    }

    public abstract C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0);

    @Override // p000X.InterfaceC163787l1
    public void ABx(View view, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(view, c181488gO, interfaceC22305AjS);
        Preconditions.checkArgument(view instanceof LithoView, "Unexpected view: %s", view.toString());
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        String strA03 = A03(interfaceC22305AjS, message);
        C140876iQ c140876iQ = this.A01;
        ComponentTree componentTreeA00 = c140876iQ.get(strA03);
        if (componentTreeA00 == null) {
            C41681s6 c41681s6 = this.A00;
            AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(A04(fbUserSession, c41681s6, interfaceC187048r6, interfaceC22305AjS, c181488gO, interfaceC187018r0), c41681s6);
            anonymousClass209A01.A01(false);
            componentTreeA00 = anonymousClass209A01.A00();
            c140876iQ.put(strA03, componentTreeA00);
        } else if (!(this instanceof C9SC)) {
            componentTreeA00.A0L(A04(fbUserSession, this.A00, interfaceC187048r6, interfaceC22305AjS, c181488gO, interfaceC187018r0));
        }
        ((LithoView) view).A12(componentTreeA00);
    }

    @Override // p000X.InterfaceC163777l0
    public void AFM() {
        this.A02.A00.clear();
        this.A01.clear();
    }

    @Override // p000X.InterfaceC163787l1
    public View BGc(ViewGroup viewGroup) {
        C140866iP c140866iP = this.A02;
        Deque deque = c140866iP.A00;
        if (deque.isEmpty()) {
            return new LithoView(c140866iP.A01.A00);
        }
        Object objPop = deque.pop();
        C24750yX.A0F(objPop);
        return (View) objPop;
    }

    @Override // p000X.InterfaceC163777l0
    public void Csm(View view) {
        Preconditions.checkArgument(view instanceof LithoView, "Unexpected view: %s", view.toString());
        this.A02.A00.push(view);
    }
}
