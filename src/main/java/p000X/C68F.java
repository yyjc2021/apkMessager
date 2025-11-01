package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.68F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C68F {
    public static final List A0A = AbstractC16250gj.A1H(C1CQ.CAN_REQUEST, C1CQ.INCOMING_REQUEST, C1CQ.OUTGOING_REQUEST);
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C4A5 A06;
    public final InterfaceC163157jz A07;
    public final boolean A08;
    public final boolean A09;

    public C68F(Context context, FbUserSession fbUserSession, InterfaceC163157jz interfaceC163157jz, boolean z, boolean z2) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = interfaceC163157jz;
        this.A08 = z;
        this.A09 = z2;
        this.A03 = C273318u.A01(context, 67097);
        this.A05 = C273318u.A00(68571);
        this.A02 = C273518x.A00(284);
        this.A06 = C1CO.A03();
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 101209);
    }

    public static final C6FX A00(Integer num, String str) {
        if (str == null || num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        return new C6FX(C35811gf.A02(), str, null, null, iIntValue);
    }
}
