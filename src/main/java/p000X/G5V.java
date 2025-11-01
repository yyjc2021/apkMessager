package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class G5V {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC36308HNj A07;
    public InterfaceC76223ei A08;

    public static final void A00(G5V g5v) {
        Long lA0i;
        User userAwz = ((C4BJ) C273418w.A0D(g5v.A03)).Awz();
        if (userAwz == null || (lA0i = AbstractC22357AkI.A0i(userAwz)) == null) {
            return;
        }
        ((C475527g) AbstractC29061Hl.A06(g5v.A01, 16751)).A07(new ECZ(g5v, 2), ImmutableList.m411of((Object) lA0i));
    }
}
