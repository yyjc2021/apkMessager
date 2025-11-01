package p000X;

import android.os.Bundle;
import com.facebook.litho.ComponentHost;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.3Q1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Q1 implements InterfaceC76603fc {
    public static final List A00 = Collections.singletonList("HostComponent");

    @Override // p000X.InterfaceC76603fc
    public /* bridge */ /* synthetic */ void ANs(Bundle bundle, Object obj) {
        ArrayList arrayListA0u;
        ComponentHost componentHost = (ComponentHost) obj;
        int iA00 = componentHost.A0M.A00();
        if (iA00 == 0) {
            arrayListA0u = AnonymousClass001.A0t();
        } else {
            arrayListA0u = AnonymousClass001.A0u(iA00);
            for (int i = 0; i < iA00; i++) {
                C50372Jt c50372JtA0S = componentHost.A0S(i);
                C24750yX.A0G(c50372JtA0S, 0);
                String simpleName = AbstractC63612uM.A00(c50372JtA0S.A01).A03.getSimpleName();
                C24750yX.A0C(simpleName);
                arrayListA0u.add(simpleName);
            }
        }
        ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0u);
        arrayListA0v.removeAll(A00);
        if (!arrayListA0v.isEmpty()) {
            CharSequence string = arrayListA0v.size() == 1 ? (CharSequence) arrayListA0v.get(0) : arrayListA0v.toString();
            if (string != null) {
                bundle.putCharSequence("content_names", string);
            }
        }
        List listA0Z = componentHost.A0Z();
        if (listA0Z.isEmpty()) {
            return;
        }
        CharSequence string2 = listA0Z.size() == 1 ? (CharSequence) C18N.A0p(listA0Z) : listA0Z.toString();
        if (string2 != null) {
            bundle.putCharSequence("content_text", string2);
        }
    }

    @Override // p000X.InterfaceC76603fc
    public Class AYO() {
        return ComponentHost.class;
    }
}
