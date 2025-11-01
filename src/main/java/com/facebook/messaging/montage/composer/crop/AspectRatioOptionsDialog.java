package com.facebook.messaging.montage.composer.crop;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C1g4;
import p000X.C23061AwO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.DialogInterfaceOnClickListenerC42096JvP;
import p000X.ECJ;
import p000X.GTN;
import p000X.InterfaceC90234Iy;
import p000X.JMY;

/* loaded from: classes8.dex */
public final class AspectRatioOptionsDialog extends AbstractC48312Ay {
    public JMY A00;
    public FbUserSession A01;
    public final C273418w A02 = C273318u.A00(68401);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String string;
        int i;
        String string2;
        int i2;
        Context context = getContext();
        if (context == null) {
            return super.A0y(bundle);
        }
        this.A01 = C1g4.A01(this, AbstractC165627oS.A0L(), (InterfaceC90234Iy) AbstractC165617oR.A0l(this, 65552));
        C23061AwO c23061AwOA0Q = ECJ.A0Q(context, this.A02);
        int i3 = requireArguments().getInt(Property.ICON_TEXT_FIT_WIDTH);
        int i4 = requireArguments().getInt(Property.ICON_TEXT_FIT_HEIGHT);
        int length = C0RG.A00(5).length;
        String[] strArr = new String[length];
        int i5 = 0;
        if (i4 >= i3) {
            while (i5 < length) {
                if (i5 == 0) {
                    i2 = 2132018743;
                } else if (i5 == 1) {
                    i2 = 2132018747;
                } else if (i5 == 2) {
                    i2 = 2132018746;
                } else if (i5 == 3) {
                    i2 = 2132018745;
                } else if (i5 == 4) {
                    i2 = 2132018744;
                } else {
                    string2 = "";
                    strArr[i5] = string2;
                    i5++;
                }
                string2 = context.getString(i2);
                strArr[i5] = string2;
                i5++;
            }
        } else {
            while (i5 < length) {
                if (i5 == 0) {
                    i = 2132018743;
                } else if (i5 == 1) {
                    i = 2132018747;
                } else if (i5 == 2) {
                    i = 2132018742;
                } else if (i5 == 3) {
                    i = 2132018740;
                } else if (i5 == 4) {
                    i = 2132018741;
                } else {
                    string = "";
                    strArr[i5] = string;
                    i5++;
                }
                string = context.getString(i);
                strArr[i5] = string;
                i5++;
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i6 = 0; i6 < length; i6++) {
            String str = strArr[i6];
            if (str != null && str.length() != 0) {
                arrayListA0t.add(str);
            }
        }
        c23061AwOA0Q.A0N(DialogInterfaceOnClickListenerC42096JvP.A00(this, 17), (CharSequence[]) arrayListA0t.toArray(new String[0]));
        c23061AwOA0Q.A0C(new GTN(), 2132018748);
        return c23061AwOA0Q.A0L();
    }
}
