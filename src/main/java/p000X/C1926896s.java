package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.96s */
/* loaded from: classes5.dex */
public final class C1926896s implements InterfaceC163157jz {
    public final FbUserSession A00;
    public final C273418w A01 = C273318u.A00(147698);
    public final C273418w A02 = C273318u.A00(147700);
    public final C273418w A03;
    public final Context A04;

    public C1926896s(FbUserSession fbUserSession, Context context) {
        this.A04 = context;
        this.A00 = fbUserSession;
        this.A03 = C273318u.A01(context, 67097);
    }

    @Override // p000X.InterfaceC163157jz
    public List Cj5(Context context, InterfaceC21890AcA interfaceC21890AcA, C6D4 c6d4, List list) {
        C24750yX.A0G(list, 3);
        C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0Z(((C6D5) C273418w.A0D(this.A03)).A08(this.A00, interfaceC21890AcA, c6d4.A01));
        if (c5w0 == null || !C7VT.A00(c5w0.A05) || !C18N.A1X(C273418w.A09(this.A02), 36322624322227376L)) {
            return list;
        }
        String strA0t = C18N.A0t(context, 2132019533);
        C9W5 c9w5 = new C9W5(strA0t, "android.widget.Button");
        c9w5.A01 = strA0t;
        c9w5.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0DK c0dk = new C0DK(C18N.A0F(context), new SpannableStringBuilder());
        c0dk.A05(c9w5, 33);
        c0dk.A03(context.getString(2132019533));
        c0dk.A01();
        SpannableString spannableStringA00 = c0dk.A00();
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C6FX c6fx = new C6FX(C35811gf.A02(), spannableStringA00, null, null, 0);
        ArrayList arrayListA0v = AnonymousClass001.A0v(list);
        arrayListA0v.add(c6fx);
        return arrayListA0v;
    }
}
