package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.5OC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5OC extends C7M2 implements InterfaceC165477o2 {
    public static final AnonymousClass289 A0B;
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;
    public C4GU A06;
    public InterfaceC22035AeX A07;
    public InterfaceC162937jd A08;
    public AnonymousClass289 A09;
    public boolean A0A;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A0B = new AnonymousClass289(InterfaceC161587hM.class, "UnsendBannerDataSource");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C5OC c5oc) {
        C143726nf c143726nf;
        ThreadKey threadKey = c5oc.A05;
        if (((C82Y) C273418w.A0D(c5oc.A04)).A02(c5oc.A00)) {
            C82Y c82y = (C82Y) C273418w.A0D(c5oc.A04);
            if (threadKey != null) {
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c82y.A00);
                C28051Cd c28051Cd = C1DM.A4D;
                if (fbSharedPreferencesA0B.Ac7(C5S3.A04(threadKey), false)) {
                    C273418w.A0G(c5oc.A01);
                    FbUserSession fbUserSession = c5oc.A00;
                    ThreadKey threadKey2 = c5oc.A05;
                    boolean zA00 = C143016mQ.A00(fbUserSession, threadKey2);
                    C74D c74d = new C74D();
                    c74d.A01 = 11;
                    c74d.A02(AbstractC93744aC.A06(c5oc.A03).getString(zA00 ? 2132026194 : 2132026251));
                    c74d.A0B = AbstractC93744aC.A06(c5oc.A03).getString(zA00 ? 2132026193 : 2132026250);
                    c74d.A0E = Long.valueOf(threadKey2.A0x());
                    c74d.A02 = 2;
                    c74d.A03(AbstractC93744aC.A06(c5oc.A03).getString(2132026249));
                    c74d.A04(C6FS.A0w.actionName);
                    c74d.A0Y = true;
                    c74d.A07 = c5oc.A07;
                    c74d.A08 = c5oc.A08;
                    c143726nf = new C143726nf((MigColorScheme) C273418w.A0D(c5oc.A02), new C142566lf(c74d));
                } else {
                    c143726nf = null;
                }
            }
        }
        c5oc.A09(c143726nf);
    }

    @Override // p000X.InterfaceC165477o2
    public AnonymousClass289 Auy() {
        return this.A09;
    }

    @Override // p000X.InterfaceC163107ju
    public void CrH(int i) {
        if (i != 1) {
            A00(this);
        }
    }
}
