package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.5xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126575xd implements InterfaceC161677hV {
    public int A01;
    public int A03;
    public int A07;
    public PendingIntent A08;
    public Bitmap A09;
    public String A0A;
    public String A0B;
    public ArrayList A0C = AnonymousClass001.A0t();
    public int A05 = 1;
    public ArrayList A0D = AnonymousClass001.A0t();
    public int A02 = 8388613;
    public int A00 = -1;
    public int A04 = 0;
    public int A06 = 80;

    @Override // p000X.InterfaceC161677hV
    public void ASw(C1518078k c1518078k) {
        Icon iconA00;
        Bundle bundleA0G = C18N.A0G();
        ArrayList arrayList = this.A0C;
        if (!arrayList.isEmpty()) {
            ArrayList<? extends Parcelable> arrayListA0u = AnonymousClass001.A0u(arrayList.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C125735vu c125735vu = (C125735vu) it.next();
                IconCompat iconCompatA00 = c125735vu.A02;
                if (iconCompatA00 != null) {
                    iconA00 = AbstractC122055ou.A00(null, iconCompatA00);
                } else {
                    int i = c125735vu.A00;
                    if (i != 0) {
                        iconCompatA00 = IconCompat.A00(null, "", i);
                        c125735vu.A02 = iconCompatA00;
                        iconA00 = AbstractC122055ou.A00(null, iconCompatA00);
                    } else {
                        iconA00 = null;
                    }
                }
                Notification.Action.Builder builder = new Notification.Action.Builder(iconA00, c125735vu.A00(), c125735vu.A01);
                Bundle bundle = new Bundle(c125735vu.A08);
                boolean z = c125735vu.A04;
                bundle.putBoolean("android.support.allowGeneratedReplies", z);
                builder.setAllowGeneratedReplies(z);
                if (Build.VERSION.SDK_INT >= 31) {
                    C7TZ.A00(builder, c125735vu.A05);
                }
                builder.addExtras(bundle);
                C125745vv[] c125745vvArr = c125735vu.A0A;
                if (c125745vvArr != null) {
                    int length = c125745vvArr.length;
                    RemoteInput[] remoteInputArr = new RemoteInput[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        remoteInputArr[i2] = AbstractC1285163q.A00(c125745vvArr[i2]);
                    }
                    for (int i3 = 0; i3 < length; i3++) {
                        builder.addRemoteInput(remoteInputArr[i3]);
                    }
                }
                arrayListA0u.add(builder.build());
            }
            bundleA0G.putParcelableArrayList("actions", arrayListA0u);
        }
        int i4 = this.A05;
        if (i4 != 1) {
            bundleA0G.putInt("flags", i4);
        }
        PendingIntent pendingIntent = this.A08;
        if (pendingIntent != null) {
            bundleA0G.putParcelable("displayIntent", pendingIntent);
        }
        ArrayList arrayList2 = this.A0D;
        if (!arrayList2.isEmpty()) {
            bundleA0G.putParcelableArray("pages", (Parcelable[]) arrayList2.toArray(new Notification[arrayList2.size()]));
        }
        Bitmap bitmap = this.A09;
        if (bitmap != null) {
            bundleA0G.putParcelable("background", bitmap);
        }
        int i5 = this.A01;
        if (i5 != 0) {
            bundleA0G.putInt("contentIcon", i5);
        }
        int i6 = this.A02;
        if (i6 != 8388613) {
            bundleA0G.putInt("contentIconGravity", i6);
        }
        int i7 = this.A00;
        if (i7 != -1) {
            bundleA0G.putInt("contentActionIndex", i7);
        }
        int i8 = this.A04;
        if (i8 != 0) {
            bundleA0G.putInt("customSizePreset", i8);
        }
        int i9 = this.A03;
        if (i9 != 0) {
            bundleA0G.putInt("customContentHeight", i9);
        }
        int i10 = this.A06;
        if (i10 != 80) {
            bundleA0G.putInt("gravity", i10);
        }
        int i11 = this.A07;
        if (i11 != 0) {
            bundleA0G.putInt("hintScreenTimeout", i11);
        }
        String str = this.A0B;
        if (str != null) {
            bundleA0G.putString("dismissalId", str);
        }
        String str2 = this.A0A;
        if (str2 != null) {
            bundleA0G.putString("bridgeTag", str2);
        }
        Bundle bundleA0G2 = c1518078k.A0D;
        if (bundleA0G2 == null) {
            bundleA0G2 = C18N.A0G();
            c1518078k.A0D = bundleA0G2;
        }
        bundleA0G2.putBundle("android.wearable.EXTENSIONS", bundleA0G);
    }

    public /* bridge */ /* synthetic */ Object clone() {
        C126575xd c126575xd = new C126575xd();
        c126575xd.A0C = AnonymousClass001.A0v(this.A0C);
        c126575xd.A05 = this.A05;
        c126575xd.A08 = this.A08;
        c126575xd.A0D = AnonymousClass001.A0v(this.A0D);
        c126575xd.A09 = this.A09;
        c126575xd.A01 = this.A01;
        c126575xd.A02 = this.A02;
        c126575xd.A00 = this.A00;
        c126575xd.A04 = this.A04;
        c126575xd.A03 = this.A03;
        c126575xd.A06 = this.A06;
        c126575xd.A07 = this.A07;
        c126575xd.A0B = this.A0B;
        c126575xd.A0A = this.A0A;
        return c126575xd;
    }
}
