package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.RzN, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56271RzN implements C4LW {

    /* renamed from: $t */
    public final int f3282$t;
    public final Object A00;

    @NeverInline
    public C56271RzN(Object obj, int i) {
        this.f3282$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        int i = this.f3282$t;
        C24750yX.A0G(th, 0);
        Object obj = this.A00;
        switch (i) {
            case 0:
                U9R u9r = (U9R) obj;
                if (u9r != null) {
                    u9r.onFailure(th);
                    break;
                }
                break;
            case 1:
                ((U9V) obj).C4z();
                break;
            case 2:
                ((U9W) obj).onFailure(th);
                break;
            default:
                ((C27597CyI) obj).A01(th);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        String strA0t;
        Integer num;
        switch (this.f3282$t) {
            case 0:
                U9R u9r = (U9R) this.A00;
                if (u9r != null) {
                    u9r.onSuccess();
                    break;
                }
                break;
            case 1:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                U9V u9v = (U9V) this.A00;
                if (threadSummary != null) {
                    u9v.CXr(threadSummary);
                    break;
                } else {
                    u9v.C4z();
                    break;
                }
            case 2:
                C2C1 c2c1 = (C2C1) obj;
                U9W u9w = (U9W) this.A00;
                if (c2c1 != null) {
                    u9w.CXo(c2c1);
                    break;
                } else {
                    u9w.onFailure(AnonymousClass001.A0T("Unexpected null"));
                    break;
                }
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, SDV.class, -1319406662, -579144534)) == null) {
                    onFailure(ECF.A1I(ECE.A00(105)));
                    break;
                } else if (ht4A0J.A0t(-879111746) == null || ht4A0J.A0t(756285279) == null) {
                    onFailure(ECF.A1I("Wrong GraphQL response"));
                    break;
                } else {
                    HT4 ht4A0J2 = C18N.A0J(ht4A0J, SDU.class, -940301979, 88610568);
                    C27597CyI c27597CyI = (C27597CyI) this.A00;
                    String strA0t2 = ht4A0J.A0t(756285279);
                    if (strA0t2 == null) {
                        strA0t2 = "";
                    }
                    String strA0t3 = ht4A0J.A0t(-879111746);
                    String str = strA0t3 != null ? strA0t3 : "";
                    String strA0t4 = ht4A0J.A0t(-768546338);
                    if (ht4A0J2 != null) {
                        strA0t = ht4A0J2.A0t(-1077981273);
                        Enum enumA0h = ht4A0J2.A0h(EnumC56812SWu.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 436389203);
                        if (enumA0h != null) {
                            if (enumA0h == EnumC56812SWu.DEFERRED) {
                                num = C0RG.A0Y;
                            } else if (enumA0h == EnumC56812SWu.IMMEDIATE_AND_CHARGE_FULL_PRICE) {
                                num = C0RG.A0j;
                            } else if (enumA0h == EnumC56812SWu.IMMEDIATE_SWITCH_WITH_PRORATED_CHARGE) {
                                num = C0RG.A0C;
                            } else if (enumA0h == EnumC56812SWu.IMMEDIATE_SWITCH_WITH_PRORATED_REFUNDS) {
                                num = C0RG.A00;
                            } else if (enumA0h == EnumC56812SWu.IMMEDIATE_WITHOUT_PRORATION) {
                                num = C0RG.A0N;
                            } else if (enumA0h == EnumC56812SWu.IMMEDIATE_SWITCH_WITH_TIME_PRORATION) {
                                num = C0RG.A01;
                            }
                        }
                        c27597CyI.A00(num, strA0t2, str, strA0t4, strA0t, ht4A0J.A0t(-213741368), ht4A0J2 != null ? ht4A0J2.A0t(-2098519623) : null);
                        break;
                    } else {
                        strA0t = null;
                    }
                    num = null;
                    c27597CyI.A00(num, strA0t2, str, strA0t4, strA0t, ht4A0J.A0t(-213741368), ht4A0J2 != null ? ht4A0J2.A0t(-2098519623) : null);
                }
                break;
        }
    }
}
