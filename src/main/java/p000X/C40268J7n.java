package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.J7n, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40268J7n {
    public int A00;
    public Context A01;
    public View.OnClickListener A02;
    public View.OnClickListener A03;
    public View.OnClickListener A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public LithoView A09;
    public U9Q A0A;
    public C40926JYf A0B;
    public ThreadKey A0C;
    public ThreadSummary A0D;
    public MigColorScheme A0E;
    public String A0F;
    public String A0G;
    public String A0H;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e A[PHI: r3
      0x006e: PHI (r3v4 boolean) = (r3v0 boolean), (r3v5 boolean) binds: [B:24:0x006c, B:22:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007e A[PHI: r3
      0x007e: PHI (r3v3 boolean) = (r3v0 boolean), (r3v4 boolean) binds: [B:24:0x006c, B:26:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef A[PHI: r3
      0x00ef: PHI (r3v1 boolean) = (r3v3 boolean), (r3v3 boolean), (r3v3 boolean), (r3v4 boolean) binds: [B:28:0x0082, B:29:0x0084, B:31:0x0088, B:26:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(ImmutableList immutableList, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        boolean z7;
        String strA0r;
        C146316sN c146316sN = (C146316sN) C273418w.A0D(this.A06);
        FbUserSession fbUserSession = this.A05;
        if (c146316sN.A00(fbUserSession, this.A0C) || !((C81463qK) C273418w.A0D(this.A07)).A0C(C6HV.A17) || this.A0D == null || ((AnonymousClass402) C273418w.A0D(this.A08)).A01(this.A0D).contains(EnumC84593wU.A0F) || immutableList.size() != 1 || AbstractC93734aB.A0r(immutableList, 0).A03()) {
            z5 = false;
        } else {
            z5 = true;
            if (z) {
            }
        }
        if (((C146316sN) C273418w.A0D(this.A06)).A00(fbUserSession, this.A0C) || immutableList.isEmpty()) {
            z6 = false;
            if (!z) {
                if (!((C146316sN) C273418w.A0D(this.A06)).A00(fbUserSession, this.A0C)) {
                    z7 = (immutableList.isEmpty() || !z2 || (z5 && z6)) ? false : true;
                }
            }
        } else {
            z6 = true;
            if (z) {
            }
        }
        if (z4) {
            strA0r = this.A0F;
        } else if (z) {
            strA0r = AbstractC22360AkL.A0r(this.A01.getResources(), immutableList.size(), R.plurals._name_removed__res_0x7f120106);
            C24750yX.A0C(strA0r);
        } else if (z3) {
            strA0r = this.A0G;
        }
        int size = immutableList.size();
        String strA0Z = AbstractC10760Rg.A0Z(this.A0H, size > 1 ? AbstractC10760Rg.A08(' ', size) : "");
        LithoView lithoView = this.A09;
        MigColorScheme migColorScheme = this.A0E;
        U9Q u9q = this.A0A;
        C40926JYf c40926JYf = this.A0B;
        AbstractC93764aE.A0j(1, fbUserSession, migColorScheme, u9q);
        AbstractC22360AkL.A1Q(strA0r, strA0Z);
        C25102BqV c25102BqV = new C25102BqV();
        c25102BqV.A00 = fbUserSession;
        c25102BqV.A03 = migColorScheme;
        c25102BqV.A01 = u9q;
        c25102BqV.A07 = z5;
        c25102BqV.A06 = z7;
        c25102BqV.A08 = z6;
        c25102BqV.A04 = strA0r;
        c25102BqV.A05 = strA0Z;
        c25102BqV.A02 = c40926JYf;
        c25102BqV.A09 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c25102BqV);
    }
}
