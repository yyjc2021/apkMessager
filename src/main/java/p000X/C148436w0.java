package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.6w0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148436w0 {
    public final List A00;

    public C148436w0(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    public final String A00(InterfaceC164647mX interfaceC164647mX) throws JSONException {
        C5QY c5qy = new C5QY();
        List list = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((InterfaceC162967jg) it.next()).AoV(interfaceC164647mX), arrayListA0t);
        }
        List listA0i = AbstractC12100Xa.A0i(arrayListA0t);
        C5QZ c5qz = new C5QZ();
        c5qz.A09(ImmutableList.copyOf((Collection) listA0i));
        try {
            c5qy.A00.put("logging_metadata", c5qz.A00);
        } catch (JSONException unused) {
        }
        return C24750yX.A03(new C112725Qa(c5qy.A00).A01);
    }
}
