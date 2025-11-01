package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Bp */
/* loaded from: classes2.dex */
public final class C48482Bp implements C4LJ {
    public final C273418w A00;
    public final Set A01;

    public C48482Bp() {
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        C24750yX.A0C(setNewSetFromMap);
        this.A01 = setNewSetFromMap;
        this.A00 = C273518x.A00(65888);
    }

    @Override // p000X.C4LJ
    public /* bridge */ /* synthetic */ Integer AnA() {
        return 100;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x006e A[SYNTHETIC] */
    @Override // p000X.C4LJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void CGq(C48442Bl c48442Bl) {
        boolean zAcD;
        boolean z;
        String str;
        String str2;
        C24750yX.A0G(c48442Bl, 0);
        C48522Bt c48522Bt = (C48522Bt) this.A00.A00.get();
        if (c48522Bt.A06) {
            zAcD = c48522Bt.A05;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c48522Bt.A0M).AcD(C1DO.A09, 36314846140703616L);
            c48522Bt.A05 = zAcD;
            c48522Bt.A06 = true;
        }
        if (zAcD) {
            Map map = C08O.A03;
            AbstractC069208n.A01(C48482Bp.class);
            Iterator it = new ArrayList(this.A01).iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C9CJ c9cj = (C9CJ) it.next();
                String str3 = c48442Bl.A02;
                C177778Wx c177778Wx = c9cj.A01;
                boolean z2 = true;
                if (c177778Wx.A01) {
                    if (str3 != null && c177778Wx.A00.contains(str3)) {
                    }
                    z = c9cj.A08;
                    String str4 = StrictModeDI.empty;
                    if (z) {
                        c9cj.A02 = c48442Bl.A04;
                        c9cj.A03 = c48442Bl.A05;
                        c9cj.A08 = false;
                        if (z2) {
                            str = c48442Bl.A02;
                            if (str == null) {
                                str = StrictModeDI.empty;
                            }
                            str2 = c48442Bl.A03;
                            if (str2 != null) {
                                str4 = str2;
                            }
                            C9CJ.A00(c9cj, AbstractC10760Rg.A0n("navigation_away_", str, str4, '_'));
                        }
                    } else if (z2) {
                        if (C24750yX.areEqual(c48442Bl.A04, c9cj.A02) && C24750yX.areEqual(c48442Bl.A05, c9cj.A03)) {
                            str = c48442Bl.A02;
                            if (str == null) {
                            }
                            str2 = c48442Bl.A03;
                            if (str2 != null) {
                            }
                            C9CJ.A00(c9cj, AbstractC10760Rg.A0n("navigation_away_", str, str4, '_'));
                        } else if (C24750yX.areEqual(c48442Bl.A02, c9cj.A02) && C24750yX.areEqual(c48442Bl.A03, c9cj.A03)) {
                            Function1 function1 = c9cj.A06;
                            String str5 = c48442Bl.A04;
                            if (str5 == null) {
                                str5 = StrictModeDI.empty;
                            }
                            String str6 = c48442Bl.A05;
                            if (str6 != null) {
                                str4 = str6;
                            }
                            function1.invoke(AbstractC10760Rg.A0n("navigation_return_", str5, str4, '_'));
                        }
                    } else if (C24750yX.areEqual(c48442Bl.A02, c48442Bl.A04) && C24750yX.areEqual(c48442Bl.A03, c48442Bl.A05) && C24750yX.areEqual(c48442Bl.A02, c9cj.A02)) {
                        C24750yX.areEqual(c48442Bl.A03, c9cj.A03);
                    }
                } else {
                    if (str3 != null) {
                    }
                    z2 = false;
                    z = c9cj.A08;
                    String str42 = StrictModeDI.empty;
                    if (z) {
                    }
                }
                if (c177778Wx.A00.contains(str3) || (C24750yX.areEqual(c48442Bl.A02, c48442Bl.A04) && C24750yX.areEqual(c48442Bl.A03, c48442Bl.A05))) {
                    z2 = false;
                }
                z = c9cj.A08;
                String str422 = StrictModeDI.empty;
                if (z) {
                }
            }
        }
    }
}
