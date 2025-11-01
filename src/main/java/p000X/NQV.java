package p000X;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

/* loaded from: classes9.dex */
public abstract class NQV implements DialogInterface.OnClickListener {
    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            try {
                if (this instanceof MAs) {
                    MAs mAs = (MAs) this;
                    Intent intent = mAs.A00;
                    if (intent != null) {
                        mAs.A01.startActivityForResult(intent, 2);
                    }
                } else {
                    MAt mAt = (MAt) this;
                    Intent intent2 = mAt.A02;
                    if (intent2 != null) {
                        mAt.A01.startActivityForResult(intent2, mAt.A00);
                    }
                }
            } catch (ActivityNotFoundException e) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
