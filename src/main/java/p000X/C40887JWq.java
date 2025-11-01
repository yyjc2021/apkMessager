package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.JWq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40887JWq {
    public final C4JT A00;
    public final C4JT A01;
    public final List A02;
    public final String[] A03;

    public C40887JWq(Context context, AnonymousClass473 anonymousClass473) throws Resources.NotFoundException {
        this.A00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        this.A01 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A01);
        String[] stringArray = context.getResources().getStringArray(R.array._name_removed__res_0x7f030031);
        C24750yX.A0C(stringArray);
        this.A03 = stringArray;
        ArrayList arrayListA0u = AnonymousClass001.A0u(stringArray.length);
        for (String str : stringArray) {
            arrayListA0u.add(new C03L(AbstractC10760Rg.A0k("^.*(\\b", str, "\\b).*$"), EnumC18340m4.A04));
        }
        this.A02 = arrayListA0u;
    }

    public final C4JT A00(String str) {
        C24750yX.A0G(str, 0);
        List list = this.A02;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C03L) it.next()).A08(str)) {
                    return this.A01;
                }
            }
        }
        return this.A00;
    }
}
