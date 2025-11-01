package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.6pR */
/* loaded from: classes4.dex */
public final class C144816pR {
    public int A00;
    public int A01;
    public long A02;
    public C169247vc A03;
    public Capabilities A04;
    public Boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final Context A0C;
    public final FbUserSession A0D;
    public final ThreadKey A0H;
    public final C144836pT A0I;
    public final InterfaceC90084Ig A0J;
    public final E97 A0K;
    public final C144886pY A0L;
    public final C2AU A0M;
    public final C140706i8 A0N;
    public final C144856pV A0O;
    public C144826pS A05 = C144826pS.A08;
    public final C273418w A0F = C273518x.A00(16437);
    public final C273418w A0G = C273318u.A00(68540);
    public final C273418w A0E = C273318u.A00(68270);

    public C144816pR(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        this.A0C = context;
        this.A0D = fbUserSession;
        this.A0H = threadKey;
        this.A0J = interfaceC90084Ig;
        this.A0M = (C2AU) C1C7.A02(null, fbUserSession, 68535);
        AbstractC272018e.A05(83151);
        this.A0N = new C140706i8(threadKey.A04, 4L, C140686i6.A00.A02(threadKey), threadKey.A19(), false);
        this.A0I = new C144836pT(this);
        this.A0O = ((C144846pU) C1C7.A02(null, fbUserSession, 69019)).A00(threadKey);
        this.A0K = new E97() { // from class: X.6pW
            @Override // p000X.E97
            public final void CFR() {
                C144816pR.A00(this.A00, null, null, null, null, AnonymousClass001.A0K(), null);
            }
        };
        this.A0L = ((C144876pX) C1C7.A02(null, fbUserSession, 83153)).A00(threadKey);
    }

    public static final void A00(final C144816pR c144816pR, final Capabilities capabilities, final C144826pS c144826pS, final Boolean bool, final Boolean bool2, final Boolean bool3, final Long l) {
        ((Executor) c144816pR.A0F.A00.get()).execute(new Runnable() { // from class: X.7vd
            public static final String __redex_internal_original_name = "TopJumpPillController$updateStateAndViewModel$1";

            /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                final C144816pR c144816pR2 = this.A00;
                if (c144816pR2.A06 == null) {
                    c144816pR2.A06 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764802882387L));
                }
                Boolean bool4 = bool;
                if (bool4 != null) {
                    if (!c144816pR2.A08) {
                        boolean z = bool4.booleanValue();
                        c144816pR2.A08 = z;
                    }
                }
                Boolean bool5 = bool2;
                if (bool5 != null) {
                    c144816pR2.A0A = bool5.booleanValue();
                }
                Capabilities capabilities2 = capabilities;
                if (capabilities2 != null) {
                    c144816pR2.A04 = capabilities2;
                }
                Long l2 = l;
                if (l2 != null) {
                    c144816pR2.A02 = l2.longValue();
                }
                C144826pS c144826pS2 = c144826pS;
                if (c144826pS2 != null) {
                    long j = c144826pS2.A01;
                    if (j <= 0) {
                        j = c144816pR2.A05.A01;
                    }
                    int i = c144826pS2.A00;
                    boolean z2 = c144826pS2.A07;
                    List list = c144826pS2.A05;
                    String str = c144826pS2.A04;
                    BTS bts = c144826pS2.A02;
                    Integer num = c144826pS2.A03;
                    boolean z3 = c144826pS2.A06;
                    C24750yX.A0G(list, 3);
                    c144816pR2.A05 = new C144826pS(bts, num, str, list, i, j, z2, z3);
                    c144816pR2.A00 = i;
                    if (num != null) {
                        c144816pR2.A01 = num.intValue();
                    }
                    c144816pR2.A07 = z3;
                }
                Boolean bool6 = bool3;
                if (bool6 != null) {
                    c144816pR2.A09 = bool6.booleanValue();
                }
                ((Executor) c144816pR2.A0F.A00.get()).execute(new Runnable() { // from class: X.7ve
                    public static final String __redex_internal_original_name = "TopJumpPillController$updateViewModel$1";

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        C147406uB c147406uB;
                        boolean z4;
                        String quantityString;
                        C144816pR c144816pR3 = c144816pR2;
                        C105194wj c105194wj = (C105194wj) c144816pR3.A0E.A00.get();
                        Context context = c144816pR3.A0C;
                        if (c105194wj.A00(context)) {
                            if (!C24750yX.areEqual(c144816pR3.A06, true) || c144816pR3.A09 || c144816pR3.A0A) {
                                if (!c144816pR3.A08 && !c144816pR3.A0A && !c144816pR3.A09 && c144816pR3.A02 != 0) {
                                    C2AU c2au = c144816pR3.A0M;
                                    int i2 = c144816pR3.A00;
                                    if (i2 >= C18N.A08(C1CO.A03(), 72621239777559000L) && i2 <= C18N.A08(C1CO.A03(), 72621239777493463L) && c2au.A00(c144816pR3.A01, c144816pR3.A00)) {
                                        if (c2au.A02(c144816pR3.A0H, c144816pR3.A04, c144816pR3.A02, c144816pR3.A07)) {
                                            Resources resources = context.getResources();
                                            int i3 = c144816pR3.A00;
                                            quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f120084, i3, AnonymousClass001.A1Z(i3));
                                        }
                                    }
                                }
                                c147406uB = C147406uB.A01;
                            } else {
                                quantityString = context.getString(2132020931);
                            }
                            c147406uB = new C147406uB(quantityString);
                        } else {
                            c147406uB = C147406uB.A01;
                        }
                        C169247vc c169247vc = c144816pR3.A03;
                        if (c169247vc != null) {
                            c169247vc.A00.A03(c147406uB);
                        }
                        if (C24750yX.areEqual(c147406uB, C147406uB.A01)) {
                            z4 = false;
                        } else {
                            if (!c144816pR3.A0B) {
                                C140706i8.A00(c144816pR3.A0N, 18L, null, 4L);
                            }
                            z4 = true;
                        }
                        c144816pR3.A0B = z4;
                    }
                });
            }
        });
    }
}
