package p000X;

import android.app.RemoteInput;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;

/* renamed from: X.5xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126695xp implements InterfaceC161677hV {
    public int A00 = 0;
    public Bitmap A01;
    public C126725xt A02;

    @Override // p000X.InterfaceC161677hV
    public void ASw(C1518078k c1518078k) {
        Bundle bundleA0G = C18N.A0G();
        Bitmap bitmap = this.A01;
        if (bitmap != null) {
            bundleA0G.putParcelable("large_icon", bitmap);
        }
        int i = this.A00;
        if (i != 0) {
            bundleA0G.putInt("app_color", i);
        }
        C126725xt c126725xt = this.A02;
        if (c126725xt != null) {
            Bundle bundleA0G2 = C18N.A0G();
            String[] strArr = c126725xt.A05;
            String str = (strArr == null || strArr.length <= 1) ? null : strArr[0];
            String[] strArr2 = c126725xt.A04;
            int length = strArr2.length;
            Parcelable[] parcelableArr = new Parcelable[length];
            for (int i2 = 0; i2 < length; i2++) {
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putString("text", strArr2[i2]);
                bundleA0G3.putString("author", str);
                parcelableArr[i2] = bundleA0G3;
            }
            bundleA0G2.putParcelableArray("messages", parcelableArr);
            C125745vv c125745vv = c126725xt.A03;
            if (c125745vv != null) {
                RemoteInput.Builder builder = new RemoteInput.Builder(c125745vv.A03);
                builder.setLabel(c125745vv.A02);
                builder.setChoices(c125745vv.A06);
                builder.setAllowFreeFormInput(c125745vv.A05);
                builder.addExtras(c125745vv.A01);
                bundleA0G2.putParcelable("remote_input", builder.build());
            }
            bundleA0G2.putParcelable("on_reply", c126725xt.A02);
            bundleA0G2.putParcelable("on_read", c126725xt.A01);
            bundleA0G2.putStringArray("participants", strArr);
            bundleA0G2.putLong("timestamp", c126725xt.A00);
            bundleA0G.putBundle("car_conversation", bundleA0G2);
        }
        Bundle bundleA0G4 = c1518078k.A0D;
        if (bundleA0G4 == null) {
            bundleA0G4 = C18N.A0G();
            c1518078k.A0D = bundleA0G4;
        }
        bundleA0G4.putBundle("android.car.EXTENSIONS", bundleA0G);
    }
}
