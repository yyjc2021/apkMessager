package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.BlockUserBottomSheetFragment;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ECZ implements HNC {

    /* renamed from: $t */
    public final int f1602$t;
    public final Object A00;

    @NeverInline
    public ECZ(Object obj, int i) {
        this.f1602$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x01fe A[Catch: all -> 0x0248, TryCatch #0 {, blocks: (B:105:0x018a, B:107:0x0198, B:109:0x01a2, B:111:0x01b8, B:114:0x01cb, B:116:0x01d5, B:126:0x01f8, B:128:0x01fe, B:130:0x0202, B:131:0x0208, B:133:0x0228, B:134:0x0235, B:118:0x01df), top: B:138:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0202 A[Catch: all -> 0x0248, TryCatch #0 {, blocks: (B:105:0x018a, B:107:0x0198, B:109:0x01a2, B:111:0x01b8, B:114:0x01cb, B:116:0x01d5, B:126:0x01f8, B:128:0x01fe, B:130:0x0202, B:131:0x0208, B:133:0x0228, B:134:0x0235, B:118:0x01df), top: B:138:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0228 A[Catch: all -> 0x0248, TryCatch #0 {, blocks: (B:105:0x018a, B:107:0x0198, B:109:0x01a2, B:111:0x01b8, B:114:0x01cb, B:116:0x01d5, B:126:0x01f8, B:128:0x01fe, B:130:0x0202, B:131:0x0208, B:133:0x0228, B:134:0x0235, B:118:0x01df), top: B:138:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    @Override // p000X.HNC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bwj(ImmutableList immutableList) {
        C34408GPy c34408GPy;
        BlockUserBottomSheetFragment blockUserBottomSheetFragment;
        InterfaceC36385HQk interfaceC36385HQk;
        C2MA c2ma;
        String strA02;
        ThreadKey threadKey;
        ThreadSummary threadSummary;
        Integer num;
        FNA fna;
        ThreadKey threadKey2;
        boolean z;
        String str;
        switch (this.f1602$t) {
            case 0:
                ((HOF) this.A00).BUk(immutableList);
                return;
            case 1:
                C24750yX.A0G(immutableList, 0);
                ((AbstractC62992t9) this.A00).set(immutableList);
                return;
            case 2:
                C24750yX.A0G(immutableList, 0);
                User user = (User) AbstractC12100Xa.A0V(immutableList);
                if (user != null) {
                    G5V g5v = (G5V) this.A00;
                    synchronized (g5v) {
                        User userAwz = ((AnonymousClass497) C273418w.A0D(g5v.A03)).Awz();
                        if (userAwz != null && C24750yX.areEqual(userAwz.A17, user.A17)) {
                            Name name = user.A0a;
                            Name name2 = new Name(name.firstName, name.lastName, name.displayName);
                            boolean z2 = true;
                            if (!name2.equals(userAwz.A0a)) {
                                z = true;
                                if (!C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136150193373L)) {
                                }
                                str = user.A1S;
                                if ((!C24750yX.areEqual(str, userAwz.A1S) && C24750yX.areEqual(user.A1T, userAwz.A1T)) || !C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136150258910L)) {
                                    z2 = false;
                                }
                                if (!z || z2) {
                                    C1CP c1cpA0j = ECH.A0j(userAwz);
                                    if (z) {
                                        c1cpA0j.A0S = name2;
                                    }
                                    if (z2) {
                                        c1cpA0j.A1O = str;
                                        c1cpA0j.A1P = user.A1T;
                                    }
                                    User userA11 = ECF.A11(c1cpA0j);
                                    ((AnonymousClass497) C273418w.A0D(g5v.A03)).Ctl(userA11);
                                    ((C101144ns) C273418w.A0D(g5v.A02)).A0D(ImmutableList.m411of((Object) userA11));
                                    if (z2) {
                                        ((C2NI) C273418w.A0D(g5v.A06)).A01(userA11.A0n);
                                    }
                                    ((InterfaceC36412HRm) C273418w.A0D(g5v.A05)).Clv(g5v.A01);
                                    g5v.A07.DJE();
                                }
                            }
                            z = false;
                            str = user.A1S;
                            if (!C24750yX.areEqual(str, userAwz.A1S)) {
                            }
                            if (!z) {
                            }
                            C1CP c1cpA0j2 = ECH.A0j(userAwz);
                            if (z) {
                            }
                            if (z2) {
                            }
                            User userA112 = ECF.A11(c1cpA0j2);
                            ((AnonymousClass497) C273418w.A0D(g5v.A03)).Ctl(userA112);
                            ((C101144ns) C273418w.A0D(g5v.A02)).A0D(ImmutableList.m411of((Object) userA112));
                            if (z2) {
                            }
                            ((InterfaceC36412HRm) C273418w.A0D(g5v.A05)).Clv(g5v.A01);
                            g5v.A07.DJE();
                        }
                    }
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(immutableList, 0);
                if (!immutableList.isEmpty()) {
                    c34408GPy = (C34408GPy) this.A00;
                    Object objA0U = AbstractC12100Xa.A0U(immutableList);
                    C24750yX.A0C(objA0U);
                    C2MA c2maA02 = ((User) objA0U).A02();
                    int iIntValue = c34408GPy.A0T.intValue();
                    if (iIntValue == 0) {
                        c2ma = C2MA.FULLY_BLOCKED;
                    } else if (iIntValue == 1) {
                        c2ma = C2MA.NOT_BLOCKED;
                    } else if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            if (iIntValue != 4) {
                                throw C18N.A16();
                            }
                            c34408GPy = (C34408GPy) this.A00;
                            blockUserBottomSheetFragment = c34408GPy.A0M;
                            if (blockUserBottomSheetFragment != null) {
                                blockUserBottomSheetFragment.A01 = false;
                            }
                            C273418w.A07(c34408GPy.A04).A06(new HBO(c34408GPy));
                            interfaceC36385HQk = c34408GPy.A0P;
                            if (interfaceC36385HQk != null) {
                                interfaceC36385HQk.BnV(c34408GPy.A0T);
                            }
                        }
                        c2ma = C2MA.NOT_BLOCKED;
                    } else {
                        c2ma = C2MA.BLOCKED_ON_MESSENGER;
                    }
                    if (c2maA02 == c2ma) {
                        BlockUserBottomSheetFragment blockUserBottomSheetFragment2 = c34408GPy.A0M;
                        if (blockUserBottomSheetFragment2 != null) {
                            blockUserBottomSheetFragment2.A01 = false;
                        }
                        C273418w.A07(c34408GPy.A04).A06(new HBP(c34408GPy));
                        if (c34408GPy.A01 == null || (threadSummary = c34408GPy.A0I) == null || !(((num = c34408GPy.A0T) == C0RG.A00 || num == C0RG.A0C) && ((fna = c34408GPy.A0J) == FNA.A0c || fna == FNA.A0I || fna == FNA.A0e || ((threadKey2 = threadSummary.A0i) != null && threadKey2.A1C() && fna == FNA.A0E && !AbstractC118605iD.A01(threadSummary))))) {
                            Integer num2 = c34408GPy.A0T;
                            if (num2 != C0RG.A00) {
                                boolean z3 = num2 == C0RG.A0C;
                                Context context = c34408GPy.A00;
                                int i = z3 ? 2132035070 : 2132035086;
                                ThreadSummary threadSummary2 = c34408GPy.A0I;
                                boolean z4 = true;
                                if ((threadSummary2 == null || (threadKey = threadSummary2.A0i) == null || !threadKey.A1O()) && c34408GPy.A0S.A1R == null) {
                                    z4 = false;
                                }
                                User user2 = c34408GPy.A0S;
                                if (user2.A0D()) {
                                    Name name3 = user2.A0a;
                                    strA02 = name3.displayName;
                                    if (strA02 == null) {
                                        strA02 = name3.A02();
                                    }
                                    C24750yX.A0F(strA02);
                                } else if (user2.A0C() || z4) {
                                    strA02 = c34408GPy.A0S.A1S;
                                    if (strA02 == null) {
                                        strA02 = "";
                                    }
                                } else {
                                    strA02 = c34408GPy.A0S.A0a.A02();
                                    C24750yX.A0C(strA02);
                                }
                                String strA0f = C18O.A0f(context, strA02, i);
                                C24750yX.A0F(strA0f);
                                C273418w.A07(c34408GPy.A04).A06(new HDG(c34408GPy, strA0f));
                            }
                        } else {
                            c34408GPy.A0G.A03(c34408GPy.A03, c34408GPy.A0H, AbstractC22358AkJ.A0y(c34408GPy.A0S), c34408GPy.A0S.A1R);
                        }
                        InterfaceC36385HQk interfaceC36385HQk2 = c34408GPy.A0P;
                        if (interfaceC36385HQk2 != null) {
                            interfaceC36385HQk2.Bne(c34408GPy.A0T);
                        }
                    } else {
                        c34408GPy = (C34408GPy) this.A00;
                        blockUserBottomSheetFragment = c34408GPy.A0M;
                        if (blockUserBottomSheetFragment != null) {
                        }
                        C273418w.A07(c34408GPy.A04).A06(new HBO(c34408GPy));
                        interfaceC36385HQk = c34408GPy.A0P;
                        if (interfaceC36385HQk != null) {
                        }
                    }
                }
                c34408GPy.A0T = C0RG.A0Y;
                return;
            default:
                C24750yX.A0G(immutableList, 0);
                if (immutableList.isEmpty()) {
                    return;
                }
                C34408GPy c34408GPy2 = (C34408GPy) this.A00;
                c34408GPy2.A0S = (User) AbstractC12100Xa.A0U(immutableList);
                BlockUserBottomSheetFragment blockUserBottomSheetFragment3 = c34408GPy2.A0M;
                if (blockUserBottomSheetFragment3 != null) {
                    blockUserBottomSheetFragment3.A1e();
                    return;
                }
                return;
        }
    }
}
