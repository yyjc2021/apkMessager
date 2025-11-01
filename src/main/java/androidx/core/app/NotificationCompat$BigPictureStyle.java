package androidx.core.app;

import android.app.Notification;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import p000X.AbstractC122055ou;
import p000X.C5VC;
import p000X.ENQ;
import p000X.GLU;
import p000X.InterfaceC161117gb;

/* loaded from: classes7.dex */
public final class NotificationCompat$BigPictureStyle extends ENQ {
    public IconCompat A00;
    public IconCompat A01;
    public boolean A02;
    public boolean A03;

    @Override // p000X.ENQ
    public void A06(Bundle bundle) {
        super.A06(bundle);
        bundle.remove("android.largeIcon.big");
        bundle.remove("android.picture");
        bundle.remove("android.pictureIcon");
        bundle.remove("android.showBigPictureWhenCollapsed");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0059  */
    @Override // p000X.ENQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(Bundle bundle) {
        IconCompat iconCompatA01;
        IconCompat iconCompatA012;
        super.A07(bundle);
        if (bundle.containsKey("android.largeIcon.big")) {
            Parcelable parcelable = bundle.getParcelable("android.largeIcon.big");
            if (parcelable == null) {
                iconCompatA012 = null;
                this.A00 = iconCompatA012;
                this.A02 = true;
            } else {
                if (parcelable instanceof Icon) {
                    iconCompatA012 = AbstractC122055ou.A01(parcelable);
                } else if (parcelable instanceof Bitmap) {
                    iconCompatA012 = IconCompat.A01((Bitmap) parcelable);
                }
                this.A00 = iconCompatA012;
                this.A02 = true;
            }
        }
        Parcelable parcelable2 = bundle.getParcelable("android.picture");
        if (parcelable2 == null) {
            parcelable2 = bundle.getParcelable("android.pictureIcon");
        }
        if (parcelable2 == null) {
            iconCompatA01 = null;
        } else if (parcelable2 instanceof Icon) {
            iconCompatA01 = AbstractC122055ou.A01(parcelable2);
        } else if (parcelable2 instanceof Bitmap) {
            iconCompatA01 = IconCompat.A01((Bitmap) parcelable2);
        }
        this.A01 = iconCompatA01;
        this.A03 = bundle.getBoolean("android.showBigPictureWhenCollapsed");
    }

    @Override // p000X.ENQ
    public void A08(InterfaceC161117gb interfaceC161117gb) {
        C5VC c5vc = (C5VC) interfaceC161117gb;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(c5vc.A04).setBigContentTitle(super.A01);
        IconCompat iconCompat = this.A01;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                GLU.A01(bigContentTitle, AbstractC122055ou.A00(c5vc.A05, iconCompat));
            } else {
                int type = iconCompat.A02;
                if (type == -1) {
                    type = ((Icon) iconCompat.A06).getType();
                }
                if (type == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.A01.A04());
                }
            }
        }
        if (this.A02) {
            IconCompat iconCompat2 = this.A00;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                bigContentTitle.bigLargeIcon(AbstractC122055ou.A00(c5vc.A05, iconCompat2));
            }
        }
        if (super.A03) {
            bigContentTitle.setSummaryText(super.A02);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            GLU.A02(bigContentTitle, this.A03);
            GLU.A00(bigContentTitle);
        }
    }
}
