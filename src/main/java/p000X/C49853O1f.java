package p000X;

import android.content.Intent;
import android.view.ContextThemeWrapper;

/* renamed from: X.O1f, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49853O1f implements OVA {
    public final /* synthetic */ LLJ A00;

    public C49853O1f(LLJ llj) {
        this.A00 = llj;
    }

    @Override // p000X.OVA
    public final void CBl(MT8 mt8) {
        String str = mt8.A02;
        if (str != null) {
            LLJ llj = this.A00;
            C95914eP c95914ePA0C = C95914eP.A0C();
            C95914eP.A0F(c95914ePA0C);
            C06D.A03(c95914ePA0C.A00.A0F, "FBPayUrlLauncher Factory is not provided!");
            c95914ePA0C.A00.A0F.get();
            ContextThemeWrapper contextThemeWrapper = llj.A00;
            if (contextThemeWrapper == null) {
                C24750yX.A0O("viewContext");
                throw C0RU.createAndThrow();
            }
            Intent intentA09 = AbstractC44812L6r.A09(str);
            if (AbstractC10200Or.A08(contextThemeWrapper, intentA09)) {
                return;
            }
            AbstractC10200Or.A0B(contextThemeWrapper, intentA09);
        }
    }
}
