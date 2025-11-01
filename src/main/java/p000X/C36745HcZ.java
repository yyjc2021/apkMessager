package p000X;

import android.content.Context;
import android.text.Editable;
import android.view.Menu;
import android.view.MenuItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HcZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36745HcZ implements C4ZO {
    public final String A00;
    public final String A01;
    public final String A02;
    public final Function0 A03;
    public final Function0 A04;
    public final Function0 A05;
    public final Function1 A06;

    public C36745HcZ(Context context, Function0 function0, Function0 function02, Function0 function03, Function1 function1) {
        C24750yX.A0G(context, 1);
        this.A03 = function0;
        this.A05 = function02;
        this.A04 = function03;
        this.A06 = function1;
        this.A00 = C18N.A0t(context, 2132031836);
        this.A01 = C18N.A0t(context, 2132031837);
        this.A02 = C18N.A0t(context, 2132031838);
    }

    @Override // p000X.C4ZO
    public boolean BnX(MenuItem menuItem) {
        String str;
        Editable editable = (Editable) this.A03.invoke();
        int iA01 = AnonymousClass001.A01(this.A05.invoke());
        int iA012 = AnonymousClass001.A01(this.A04.invoke());
        int itemId = menuItem.getItemId();
        if (itemId == 2) {
            C24750yX.A0G(editable, 0);
            str = "*";
        } else if (itemId == 3) {
            C24750yX.A0G(editable, 0);
            str = "_";
        } else {
            if (itemId != 4) {
                return false;
            }
            C24750yX.A0G(editable, 0);
            str = "~";
        }
        AbstractC40484JGd.A00(editable, str, iA01, iA012);
        return true;
    }

    @Override // p000X.C4ZO
    public void ByZ(Menu menu) {
    }

    @Override // p000X.C4ZO
    public boolean CLi(Menu menu) {
        menu.removeItem(2);
        menu.removeItem(3);
        menu.removeItem(4);
        menu.add(0, 2, 1, this.A00);
        menu.add(0, 3, 1, this.A01);
        menu.add(0, 4, 1, this.A02);
        return true;
    }
}
