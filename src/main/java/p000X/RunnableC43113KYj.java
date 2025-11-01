package p000X;

import android.os.Handler;
import com.facebook.messaging.camerautil.CropImage;
import redex.C$StoreFenceHelper;

/* renamed from: X.KYj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43113KYj implements Runnable {
    public static final String __redex_internal_original_name = "CameraUtil$BackgroundJob";
    public Handler A00;
    public DialogC37896Hzm A01;
    public CropImage A02;
    public Runnable A03;
    public Runnable A04;

    public RunnableC43113KYj() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.A04.run();
        } finally {
            this.A00.post(this.A03);
        }
    }
}
