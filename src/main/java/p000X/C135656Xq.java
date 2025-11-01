package p000X;

import android.content.Context;
import android.view.ViewStub;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Xq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135656Xq {
    public C135646Xp A00;
    public String A01;
    public final Context A02;
    public final C0X0 A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C43961wV A09;
    public final InterfaceC12750aj A0A;
    public final C135666Xr A0B;

    public C135656Xq(Context context, ViewStub viewStub, C0X0 c0x0, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(viewStub, 3);
        C24750yX.A0G(fbUserSession, 4);
        this.A02 = context;
        this.A03 = c0x0;
        this.A04 = fbUserSession;
        Context context2 = viewStub.getContext();
        C24750yX.A0C(context2);
        this.A08 = C27791Ba.A00(context2, 65901);
        this.A07 = C273318u.A00(68401);
        this.A0A = new C187298rX(viewStub, 29);
        this.A05 = C273318u.A01(context, 99573);
        this.A06 = C273518x.A00(100584);
        this.A09 = C43961wV.A00(viewStub);
        this.A01 = "";
        this.A0B = new C135666Xr(this);
    }

    public static final C154877Ky A00(C135656Xq c135656Xq, MigColorScheme migColorScheme, String str, String str2, int i, int i2, boolean z, boolean z2) {
        C41681s6 c41681s6 = ((LithoView) c135656Xq.A09.A01()).A0A;
        C154877Ky c154877Ky = new C154877Ky();
        C7K2 c7k2 = new C7K2(c154877Ky, c41681s6, 0, 0);
        String[] strArr = {"adminTextDescription", "adminTextTitle", "colorScheme", "fbUserSession", "listener", "primaryButtonTitleResId"};
        c7k2.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c7k2.A02 = bitSetA1D;
        c7k2.A01 = c154877Ky;
        c7k2.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c154877Ky.A02 = c135656Xq.A04;
        bitSetA1D.set(3);
        c154877Ky.A04 = migColorScheme;
        bitSetA1D.set(2);
        c154877Ky.A03 = c135656Xq.A0B;
        bitSetA1D.set(4);
        c154877Ky.A06 = str;
        bitSetA1D.set(1);
        c154877Ky.A05 = str2;
        bitSetA1D.set(0);
        c154877Ky.A00 = i;
        bitSetA1D.set(5);
        c154877Ky.A01 = i2;
        c154877Ky.A07 = z;
        c154877Ky.A08 = z2;
        AbstractC88894Cm.A05(bitSetA1D, strArr, 6);
        c7k2.A0D();
        C154877Ky c154877Ky2 = c7k2.A01;
        C24750yX.A0C(c154877Ky2);
        return c154877Ky2;
    }
}
