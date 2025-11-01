package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;

/* renamed from: X.1j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37201j7 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C37221j9 A04;
    public static final StaticUnitConfig A06 = new StaticUnitConfig(C0RG.A0j, "1674434246165228", AbstractC35771gZ.A00("1674434246165228"), false);
    public static final StaticUnitConfig A07 = new StaticUnitConfig(C0RG.A01, "1553637598292592", AbstractC35771gZ.A00("1553637598292592"), false);
    public static final StaticUnitConfig A05 = new StaticUnitConfig(C0RG.A02, "400027982082694", AbstractC35771gZ.A00("400027982082694"), false);

    public C37201j7(Context context, FbUserSession fbUserSession, EnumC35341fo enumC35341fo) {
        this.A00 = fbUserSession;
        C273418w c273418wA00 = C273318u.A00(67498);
        this.A03 = c273418wA00;
        this.A02 = C273318u.A00(67497);
        this.A01 = C273318u.A00(67363);
        c273418wA00.A00.get();
        this.A04 = new C37221j9(context, fbUserSession, enumC35341fo);
    }
}
