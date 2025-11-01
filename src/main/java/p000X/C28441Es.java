package p000X;

import android.text.TextUtils;
import com.facebook.endtoend.EndToEnd;
import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.1Es */
/* loaded from: classes2.dex */
public final class C28441Es {
    public Integer A00;
    public final EnumC28451Et A01;
    public final C1F2 A02;
    public final C0M4 A03;
    public final InterfaceC90164Io A04;

    public C28441Es() {
        EnumC28451Et enumC28451Et = EnumC28451Et.A02;
        C1F2 c1f2 = (C1F2) C272118f.A01(65550);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A04 = interfaceC90164IoA08;
        this.A01 = enumC28451Et;
        this.A02 = c1f2;
        interfaceC90164IoA08.A5Y(new C4EA() { // from class: X.1JE
            public final /* synthetic */ EnumC28451Et A00;
            public final /* synthetic */ C28441Es A01;

            public C1JE(EnumC28451Et enumC28451Et2, C28441Es this) {
                c28441Es = this;
                enumC28451Et = enumC28451Et2;
            }

            @Override // p000X.C4EA
            public int Afn() {
                return enumC28451Et.config;
            }

            @Override // p000X.C4EA
            public void Bx0() {
                C28441Es.A00(c28441Es);
            }
        });
        this.A03 = new C271818c(65551);
        C1F2 c1f22 = (C1F2) C272118f.A01(65550);
        C1JN c1jn = new C1JN();
        C29581Jz c29581Jz = (C29581Jz) this.A03.get();
        C24750yX.A0G(c29581Jz, 0);
        c1f22.A01 = c29581Jz;
        c1f22.A00 = c1jn;
    }

    public static void A00(C28441Es c28441Es) {
        c28441Es.A00 = c28441Es.A04.AcC(c28441Es.A01.paramId, C1DO.A07) ? C0RG.A0C : C0RG.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SamplingResult A01(String str) {
        Set stringSet;
        int iA05;
        boolean z;
        if (EndToEnd.isRunningEndToEndTest()) {
            return SamplingResult.A00();
        }
        C1F2 c1f2 = this.A02;
        C24750yX.A0G(str, 0);
        boolean z2 = false;
        boolean z3 = false;
        C1JN c1jn = c1f2.A00;
        if (c1jn != null && c1jn.A05(str) != -1) {
            z2 = true;
        }
        if (!c1f2.A01()) {
            C28501Ey c28501Ey = c1f2.A04;
            C62792sn c62792sn = new C62792sn(c1f2, 0);
            C48c c48cEdit = ((FbSharedPreferences) c28501Ey.A00.get()).edit();
            Predicate predicateAnd = Predicates.and(c62792sn, new C65662yC(c1f2, c28501Ey, 0));
            C30731Pi c30731Pi = (C30731Pi) c48cEdit;
            synchronized (c30731Pi) {
                c30731Pi.A00 = predicateAnd;
            }
            c48cEdit.Co4(AbstractC56222fA.A0K);
            c48cEdit.Co4(AbstractC56222fA.A0J);
            c48cEdit.Co4(AbstractC56222fA.A0L);
            c48cEdit.commit();
            c1f2.A01();
        }
        C1F1 c1f1 = c1f2.A03;
        boolean z4 = c1f2.A08;
        String str2 = c1f2.A0B;
        if (z4) {
            if (!TextUtils.isEmpty(str2)) {
                if (((AbstractC63022tC) c1f1).A00.isEmpty()) {
                    ((AbstractC63022tC) c1f1).A00 = c1f1.A00.getStringSet("__fs_policy_blacklisted_events__", Collections.emptySet());
                }
                stringSet = ((AbstractC63022tC) c1f1).A00;
                if (stringSet.contains(str)) {
                    iA05 = c1f1.A00.getInt(str, -2);
                    if (iA05 == -2) {
                        z = true;
                        C29581Jz c29581Jz = c1f2.A01;
                        if (c29581Jz == null || !((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c29581Jz.A00.get())).Ac5(18297531343638624L, false)) {
                            iA05 = 1;
                        } else {
                            C1JN c1jn2 = c1f2.A00;
                            if (c1jn2 == null) {
                                iA05 = -1;
                            } else {
                                iA05 = c1jn2.A05(str);
                                if (iA05 == -1) {
                                }
                            }
                        }
                    }
                } else {
                    iA05 = 0;
                }
                if (iA05 != -1) {
                    z = false;
                } else if (iA05 != -2) {
                    z = true;
                    z3 = true;
                }
            }
            iA05 = -1;
            if (iA05 != -1) {
            }
        } else {
            InterfaceC056402f interfaceC056402f = c1f1.A00;
            if (!TextUtils.isEmpty(interfaceC056402f.getString("__fs_policy_config_checksum__", ""))) {
                stringSet = interfaceC056402f.getStringSet("__fs_policy_blacklisted_events__", Collections.emptySet());
                if (stringSet.contains(str)) {
                }
                if (iA05 != -1) {
                }
            }
            iA05 = -1;
            if (iA05 != -1) {
            }
        }
        if (iA05 == -1) {
            C29581Jz c29581Jz2 = c1f2.A01;
            if (c29581Jz2 == null || !((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c29581Jz2.A00.get())).Ac5(18297531343638624L, false)) {
                iA05 = 1;
            } else {
                C1JN c1jn3 = c1f2.A00;
                if (c1jn3 == null) {
                    iA05 = -1;
                } else {
                    iA05 = c1jn3.A05(str);
                    if (iA05 == -1) {
                    }
                }
            }
        }
        return new SamplingResult(iA05, 0L, z, z2, z3, false);
    }
}
