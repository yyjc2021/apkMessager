package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;

/* loaded from: classes9.dex */
public final class LHD extends BroadcastReceiver {
    public MaA A00;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Uri uri;
        int iA01 = C0DX.A01(-1035343889);
        Bundle extras = intent.getExtras();
        if (this.A00 != null && extras != null) {
            if (extras.containsKey("extra_error") && extras.getSerializable("extra_error") != null) {
                extras.getSerializable("extra_error");
            } else if (extras.containsKey("extra_uri") && extras.getParcelable("extra_uri") != null && (uri = (Uri) extras.getParcelable("extra_uri")) != null) {
                NLT.A06.A00 = uri;
                Bitmap bitmap = NBU.A00;
                if (bitmap == null) {
                    C37319HnP c37319HnP = NBU.A01;
                    if (c37319HnP != null) {
                        c37319HnP.setImageURI(uri);
                        NBU.A01.invalidate();
                    }
                } else {
                    NBU.A00(context, bitmap);
                }
            }
        }
        C0DX.A0D(1183110677, iA01, intent);
    }
}
