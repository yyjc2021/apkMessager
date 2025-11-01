package p000X;

import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

/* renamed from: X.45S, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C45S extends TileService {
    public final C273418w A00 = C273518x.A00(16518);

    private final void A00() {
        if (getQsTile() != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                Tile qsTile = getQsTile();
                int i = ((PackageItemInfo) getApplicationContext().getApplicationInfo()).labelRes;
                qsTile.setSubtitle(i == 0 ? ((PackageItemInfo) getApplicationInfo()).nonLocalizedLabel.toString() : C18N.A0t(this, i));
            }
            getQsTile().setState(2);
            getQsTile().updateTile();
        }
    }

    private final void A01(C4SI c4si) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "meta_ai_widget_interaction");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(c4si, "interaction_type");
            c62112rgA0A.A5q(C39H.QUICK_SETTING_TILE, "surface_type");
            c62112rgA0A.A5q(A03(), AbstractC50862Ofx.A00(7));
            c62112rgA0A.Beo();
        }
    }

    public abstract Intent A02();

    public abstract C39D A03();

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        super.onClick();
        A01(C4SI.WIDGET_TAPPED);
        Intent intent = new Intent(A02());
        intent.setClassName("com.facebook.orca", "com.facebook.orca.auth.StartScreenActivity");
        if (Build.VERSION.SDK_INT < 34) {
            intent.setFlags(335544320);
            startActivityAndCollapse(intent);
            return;
        }
        C072409y c072409y = new C072409y();
        c072409y.A0D(intent, getClassLoader());
        PendingIntent pendingIntentA01 = c072409y.A01(this, 0, 201326592);
        if (pendingIntentA01 != null) {
            startActivityAndCollapse(pendingIntentA01);
        }
    }

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        super.onStartListening();
        A00();
    }

    @Override // android.service.quicksettings.TileService
    public void onTileAdded() {
        super.onTileAdded();
        A00();
        A01(C4SI.WIDGET_ADDED);
    }

    @Override // android.service.quicksettings.TileService
    public void onTileRemoved() {
        super.onTileRemoved();
        A01(C4SI.WIDGET_REMOVED);
    }
}
