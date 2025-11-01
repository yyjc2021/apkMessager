package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.6jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141606jt implements InterfaceC30531Og {
    public final C273418w A00 = C273518x.A00(69237);

    @NeverInline
    public C141606jt() {
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadVisible")) {
                throw C18P.A0c(str);
            }
            OnThreadVisible onThreadVisible = (OnThreadVisible) interfaceC872644c;
            C24750yX.A0G(onThreadVisible, 0);
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C141616ju c141616ju = (C141616ju) this.A00.A00.get();
            ThreadKey threadKey = onThreadVisible.A00;
            Integer num = C0RG.A03;
            C24750yX.A0G(num, 0);
            C141626jv c141626jv = new C141626jv();
            Integer num2 = C0RG.A00;
            C24750yX.A0G(num2, 0);
            c141626jv.A02 = num2;
            Integer num3 = C0RG.A01;
            C24750yX.A0G(num3, 0);
            c141626jv.A00 = num3;
            c141626jv.A01 = num;
            c141626jv.A03 = num2;
            if (C2M9.A03 == threadKey.A06) {
                c141626jv.A03();
            }
            if (!threadKey.equals(c141616ju.A00)) {
                c141616ju.A00 = threadKey;
                return;
            }
            Iterator itA0z = C18N.A0z(c141616ju.A0C);
            while (itA0z.hasNext()) {
                Number number = (Number) itA0z.next();
                C9Xo c9XoA01 = C141616ju.A01(c141616ju);
                C24750yX.A0F(number);
                int iIntValue = number.intValue();
                AbstractC93764aE.A0h();
                String strA00 = C18M.A00(2173);
                C9Xo.A00(c9XoA01).markerPoint(814299525, iIntValue, strA00, (String) null);
                C9Xo.A00(c9XoA01).markerAnnotate(814299525, iIntValue, strA00, true);
            }
            return;
        }
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
        FbUserSession fbUserSession2 = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy2);
        C141616ju c141616ju2 = (C141616ju) this.A00.A00.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        Integer num4 = C0RG.A03;
        C24750yX.A0G(num4, 0);
        C141626jv c141626jv2 = new C141626jv();
        Integer num5 = C0RG.A00;
        C24750yX.A0G(num5, 0);
        c141626jv2.A02 = num5;
        Integer num6 = C0RG.A0N;
        C24750yX.A0G(num6, 0);
        c141626jv2.A00 = num6;
        c141626jv2.A01 = num4;
        c141626jv2.A03 = num5;
        ThreadKey threadKey2 = c141616ju2.A00;
        C2M9 c2m9 = C2M9.A03;
        if (threadKey2 != null && c2m9 == threadKey2.A06) {
            c141626jv2.A03();
        }
        CopyOnWriteArraySet copyOnWriteArraySet = c141616ju2.A0C;
        Iterator it = copyOnWriteArraySet.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Number number2 = (Number) it.next();
            C9Xo c9XoA012 = C141616ju.A01(c141616ju2);
            C24750yX.A0F(number2);
            int iIntValue2 = number2.intValue();
            C9Xo.A00(c9XoA012).markerPoint(814299525, iIntValue2, "left_surface", (String) null);
            C9Xo c9XoA013 = C141616ju.A01(c141616ju2);
            C9Xo.A00(c9XoA013).markerEnd(814299525, iIntValue2, (short) 4);
            c9XoA013.A01 = null;
            c9XoA013.A06.remove(number2);
        }
        c141616ju2.A07.clear();
        copyOnWriteArraySet.clear();
        c141616ju2.A00 = null;
    }
}
