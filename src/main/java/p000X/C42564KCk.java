package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;

/* renamed from: X.KCk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42564KCk implements InterfaceC44285Ku6 {
    public final /* synthetic */ C37790HxW A00;

    public C42564KCk(C37790HxW c37790HxW) {
        this.A00 = c37790HxW;
    }

    @Override // p000X.InterfaceC44285Ku6
    public void C6e(List list) {
        if (list.isEmpty()) {
            return;
        }
        C37790HxW c37790HxW = this.A00;
        C0M4 c0m4 = c37790HxW.A05.A00;
        int iA0P = AbstractC36435HSq.A0P(list, ((FbSharedPreferences) c0m4.get()).Atr(C57782iL.A0C, 0));
        int iAtr = ((FbSharedPreferences) c0m4.get()).Atr(C57782iL.A0B, 0);
        C0M4 c0m42 = c37790HxW.A06.A00;
        ((C41685Jlm) c0m42.get()).A00(((J60) list.get(iA0P)).A05, iAtr);
        c37790HxW.A1Y(((C41685Jlm) c0m42.get()).A01);
    }
}
