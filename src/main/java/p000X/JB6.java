package p000X;

import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.facebook.orca.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public abstract class JB6 {
    public Context A02() {
        if (!(this instanceof C37355Hod)) {
            return ((K27) ((C37354Hoc) this).A02).A09.getContext();
        }
        C37355Hod c37355Hod = (C37355Hod) this;
        Context contextThemeWrapper = c37355Hod.A02;
        if (contextThemeWrapper == null) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            c37355Hod.A01.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f04001b, typedValueA0g, true);
            int i = typedValueA0g.resourceId;
            contextThemeWrapper = i != 0 ? new ContextThemeWrapper(c37355Hod.A01, i) : c37355Hod.A01;
            c37355Hod.A02 = contextThemeWrapper;
        }
        return contextThemeWrapper;
    }

    public void A03() {
        if (!(this instanceof C37355Hod)) {
            ((K27) ((C37354Hoc) this).A02).A09.setVisibility(8);
            return;
        }
        C37355Hod c37355Hod = (C37355Hod) this;
        if (c37355Hod.A0F) {
            return;
        }
        c37355Hod.A0F = true;
        C37355Hod.A01(c37355Hod, false);
    }

    public void A04(int i) {
        if (this instanceof C37355Hod) {
            C37355Hod c37355Hod = (C37355Hod) this;
            c37355Hod.A0B.D5Z(c37355Hod.A01.getString(i));
        } else {
            InterfaceC44595KzF interfaceC44595KzF = ((C37354Hoc) this).A02;
            interfaceC44595KzF.D5Z(i != 0 ? AbstractC36437HSs.A0w(((K27) interfaceC44595KzF).A09, i) : null);
        }
    }

    public void A05(int i, int i2) {
        InterfaceC44595KzF interfaceC44595KzF;
        int i3;
        int i4;
        if (this instanceof C37355Hod) {
            C37355Hod c37355Hod = (C37355Hod) this;
            interfaceC44595KzF = c37355Hod.A0B;
            int i5 = ((K27) interfaceC44595KzF).A01;
            if ((i2 & 4) != 0) {
                c37355Hod.A0E = true;
            }
            i3 = i & i2;
            i4 = (i2 ^ (-1)) & i5;
        } else {
            interfaceC44595KzF = ((C37354Hoc) this).A02;
            i3 = i & i2;
            i4 = (i2 ^ (-1)) & ((K27) interfaceC44595KzF).A01;
        }
        interfaceC44595KzF.CyW(i3 | i4);
    }

    public void A06(boolean z) {
        if (this instanceof C37355Hod) {
            C37355Hod c37355Hod = (C37355Hod) this;
            if (z != c37355Hod.A0I) {
                c37355Hod.A0I = z;
                ArrayList arrayList = c37355Hod.A0C;
                if (0 < arrayList.size()) {
                    arrayList.get(0);
                    throw AnonymousClass001.A0R("onMenuVisibilityChanged");
                }
                return;
            }
            return;
        }
        C37354Hoc c37354Hoc = (C37354Hoc) this;
        if (z != c37354Hoc.A06) {
            c37354Hoc.A06 = z;
            ArrayList arrayList2 = c37354Hoc.A05;
            if (0 < arrayList2.size()) {
                arrayList2.get(0);
                throw AnonymousClass001.A0R("onMenuVisibilityChanged");
            }
        }
    }
}
