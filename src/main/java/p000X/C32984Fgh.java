package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Fgh, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32984Fgh {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public String A05;
    public ImmutableList A06;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[PHI: r2
      0x0037: PHI (r2v3 com.google.common.collect.ImmutableList) = (r2v1 com.google.common.collect.ImmutableList), (r2v0 com.google.common.collect.ImmutableList) binds: [B:12:0x0035, B:10:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final GIZ A00(Context context, G6C g6c, String str, Set set, int i, boolean z, boolean z2) {
        int iMin;
        C24750yX.A0G(context, 0);
        C18P.A1J(g6c, set);
        ImmutableList.Builder builder = ImmutableList.builder();
        String str2 = z ? "suggested_bottom" : "suggested_top";
        if (g6c.A0J == EnumC32463FLf.A06) {
            C273418w.A0G(this.A02);
            C30367EJz.A00(this.A01);
        }
        EnumC36231hP enumC36231hP = EnumC36231hP.A03;
        ImmutableList immutableListA01 = this.A06;
        if (immutableListA01 == null || z2) {
            immutableListA01 = A01(g6c, z);
            this.A06 = immutableListA01;
            if (immutableListA01 != null) {
                C273418w.A0D(this.A04);
                if (C31351Sk.A05(C18N.A1X(C1CO.A0A(this.A01), 36319944262303582L))) {
                    iMin = immutableListA01.size();
                } else {
                    C273418w.A0G(this.A04);
                    C1BN.A09();
                    iMin = Math.min(C18N.A08(C1CO.A08(), 36599031237841679L), immutableListA01.size());
                }
                builder.addAll(z ? immutableListA01.subList(iMin, immutableListA01.size()) : immutableListA01.subList(0, iMin));
            }
        }
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableListA00 = GHP.A00(builder.build(), set, i);
        C24750yX.A0C(immutableListA00);
        C273418w.A0G(this.A02);
        if (C30367EJz.A00(fbUserSession)) {
            LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
            linkedHashSetA1B.addAll(AbstractC1072852c.A00(new EEX((Function1) new C29975E3q(this, 27), 27), immutableListA00));
            if (!linkedHashSetA1B.isEmpty()) {
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                builderA0x.addAll(AbstractC1072852c.A00(new EEX((Function1) new C29975E3q(linkedHashSetA1B, 28), 27), immutableListA00));
                immutableListA00 = ECI.A0k(builderA0x, linkedHashSetA1B);
            }
        }
        C273418w.A0G(this.A03);
        return C34270GFt.A00(context, fbUserSession, g6c, immutableListA00, str, str2, set, g6c.A0u);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A01(G6C g6c, boolean z) {
        String str;
        boolean z2;
        String str2;
        SettableFuture settableFutureA00;
        C24750yX.A0G(g6c, 0);
        C34407GPx c34407GPx = (C34407GPx) C273318u.A05(this.A00, 99313);
        FbUserSession fbUserSession = this.A01;
        boolean z3 = g6c.A0v;
        C273418w.A0D(this.A04);
        C31351Sk.A05(C18N.A1X(C1CO.A0A(fbUserSession), 36319944262303582L));
        if (!z) {
            str = "suggested_top";
            C34416GQh c34416GQh = g6c.A0G;
            if (!c34416GQh.A0E) {
                z2 = true;
                if (c34416GQh.A0C) {
                }
            }
            str2 = this.A05;
            C18O.A1O(fbUserSession, 0, str2);
            if (c34407GPx.A0J) {
                ((GLP) C273418w.A0D(c34407GPx.A09)).A04(C34407GPx.A0K, fbUserSession);
            }
            c34407GPx.A01 = g6c;
            c34407GPx.A03 = z3;
            c34407GPx.A02 = str;
            c34407GPx.A00 = fbUserSession;
            C273418w.A0D(c34407GPx.A0G);
            if (C18N.A1X(C1CO.A08(), 36323002279022284L) && z2 && ((GLI) C273418w.A0D(c34407GPx.A0E)).A02(fbUserSession)) {
                ((GKX) C273418w.A0D(c34407GPx.A0F)).A00(fbUserSession, g6c, new C34053G2c(g6c, c34407GPx, str2));
                settableFutureA00 = c34407GPx.A0I;
            } else {
                settableFutureA00 = C34407GPx.A00(EnumC32514FNq.READ_FROM_CACHE, g6c.A05, c34407GPx, str2);
            }
            ImmutableList immutableList = (ImmutableList) settableFutureA00.get();
            this.A06 = immutableList;
            C24750yX.A0F(immutableList);
            return immutableList;
        }
        str = "suggested_bottom";
        z2 = false;
        str2 = this.A05;
        C18O.A1O(fbUserSession, 0, str2);
        if (c34407GPx.A0J) {
        }
        c34407GPx.A01 = g6c;
        c34407GPx.A03 = z3;
        c34407GPx.A02 = str;
        c34407GPx.A00 = fbUserSession;
        C273418w.A0D(c34407GPx.A0G);
        if (C18N.A1X(C1CO.A08(), 36323002279022284L)) {
            settableFutureA00 = C34407GPx.A00(EnumC32514FNq.READ_FROM_CACHE, g6c.A05, c34407GPx, str2);
        }
        ImmutableList immutableList2 = (ImmutableList) settableFutureA00.get();
        this.A06 = immutableList2;
        C24750yX.A0F(immutableList2);
        return immutableList2;
    }
}
