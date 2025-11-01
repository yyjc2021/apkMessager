package p000X;

import android.net.Uri;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import java.io.File;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class HA6 implements Runnable {
    public static final String __redex_internal_original_name = "PickMediaDialogFragment$1";
    public final /* synthetic */ PickMediaDialogFragment A00;

    public HA6(PickMediaDialogFragment pickMediaDialogFragment) {
        this.A00 = pickMediaDialogFragment;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        PickMediaDialogFragment pickMediaDialogFragment = this.A00;
        pickMediaDialogFragment.A06.A00();
        if (pickMediaDialogFragment.A01 == null) {
            File fileA07 = pickMediaDialogFragment.A07.A07(L9R.ONE_DAY, C0RG.A00, AbstractC50862Ofx.A00(73), ".jpg");
            if (fileA07 != null) {
                try {
                    fileA07.createNewFile();
                    C0MD c0md = new C0MD();
                    c0md.A05 = fileA07;
                    pickMediaDialogFragment.A01 = c0md.A0A().A00().A00(pickMediaDialogFragment.getContext());
                } catch (IOException unused) {
                    pickMediaDialogFragment.A01 = Uri.fromFile(fileA07);
                }
            }
        }
        if (pickMediaDialogFragment.A09.A00 == null || pickMediaDialogFragment.A02 != null) {
            return;
        }
        File fileA072 = pickMediaDialogFragment.A07.A07(L9R.ONE_DAY, C0RG.A00, "crop", ".jpg");
        if (fileA072 != null) {
            try {
                fileA072.createNewFile();
            } catch (IOException unused2) {
            }
        }
        pickMediaDialogFragment.A02 = Uri.fromFile(fileA072);
    }
}
