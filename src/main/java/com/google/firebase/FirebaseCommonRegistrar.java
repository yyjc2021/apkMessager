package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC32811al;
import p000X.C066907m;
import p000X.C1b6;
import p000X.C32541aD;
import p000X.C32551aE;
import p000X.C32631aO;
import p000X.C32641aP;
import p000X.C32921az;
import p000X.C32931b0;
import p000X.C32951b2;
import p000X.C32961b3;
import p000X.C32981b5;
import p000X.C32991b7;
import p000X.C4AT;
import p000X.C4F4;
import p000X.InterfaceC32941b1;
import p000X.InterfaceC89484Fk;

/* loaded from: classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static C32541aD A00(final C4F4 c4f4, final String str) {
        C32551aE c32551aE = new C32551aE(C4AT.class, new Class[0]);
        c32551aE.A01 = 1;
        c32551aE.A02(new C32631aO(Context.class, 1, 0));
        c32551aE.A02 = new InterfaceC89484Fk(c4f4, str) { // from class: X.1b4
            public final C4F4 A00;
            public final String A01;

            {
                this.A01 = str;
                this.A00 = c4f4;
            }

            @Override // p000X.InterfaceC89484Fk
            public Object AJE(C49Z c49z) {
                return new C32901ax(this.A01, this.A00.ASy(c49z.A02(Context.class)));
            }
        };
        return c32551aE.A00();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        String string;
        ArrayList arrayList = new ArrayList();
        C32551aE c32551aE = new C32551aE(C32641aP.class, new Class[0]);
        c32551aE.A02(new C32631aO(C4AT.class, 2, 0));
        c32551aE.A02 = C32921az.A00;
        arrayList.add(c32551aE.A00());
        C32551aE c32551aE2 = new C32551aE(C32931b0.class, new Class[0]);
        c32551aE2.A02(new C32631aO(Context.class, 1, 0));
        c32551aE2.A02(new C32631aO(InterfaceC32941b1.class, 2, 0));
        c32551aE2.A02 = C32951b2.A00;
        arrayList.add(c32551aE2.A00());
        arrayList.add(AbstractC32811al.A00("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(AbstractC32811al.A00("fire-core", "19.5.0"));
        arrayList.add(AbstractC32811al.A00("device-name", Build.PRODUCT.replace(' ', '_').replace('/', '_')));
        arrayList.add(AbstractC32811al.A00("device-model", Build.DEVICE.replace(' ', '_').replace('/', '_')));
        arrayList.add(AbstractC32811al.A00("device-brand", Build.BRAND.replace(' ', '_').replace('/', '_')));
        arrayList.add(A00(C32961b3.A00, "android-target-sdk"));
        arrayList.add(A00(C32981b5.A00, "android-min-sdk"));
        arrayList.add(A00(C1b6.A00, "android-platform"));
        arrayList.add(A00(C32991b7.A00, "android-installer"));
        try {
            string = C066907m.A00.toString();
        } catch (NoClassDefFoundError unused) {
            string = null;
        }
        if (string != null) {
            arrayList.add(AbstractC32811al.A00("kotlin", string));
        }
        return arrayList;
    }
}
