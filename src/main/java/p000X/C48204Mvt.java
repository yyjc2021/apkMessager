package p000X;

import android.hardware.Camera;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.net.Uri;
import com.google.common.base.Preconditions;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mvt */
/* loaded from: classes9.dex */
public final class C48204Mvt {
    public CamcorderProfile A00;
    public MediaRecorder A01;
    public C0NH A02;
    public C47129Mcp A03;
    public C47130Mcq A04;
    public L9S A05;
    public C133746Pz A06;
    public File A07;
    public ExecutorService A08;
    public AtomicBoolean A09;
    public AtomicBoolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public volatile C48672NGb A0E;

    public static MQJ A00(C48204Mvt c48204Mvt, Integer num) {
        Uri uriFromFile;
        if (!c48204Mvt.A0A.getAndSet(false)) {
            return null;
        }
        try {
            MediaRecorder mediaRecorder = c48204Mvt.A01;
            if (mediaRecorder == null) {
                return null;
            }
            try {
                try {
                    if (c48204Mvt.A0B) {
                        mediaRecorder.stop();
                    }
                    uriFromFile = ((num == C0RG.A01 || num == C0RG.A0C) && !c48204Mvt.A0D) ? Uri.fromFile(c48204Mvt.A07) : null;
                    try {
                        Camera camera = c48204Mvt.A0E.A04;
                        Preconditions.checkNotNull(camera);
                        camera.lock();
                        c48204Mvt.A0B = false;
                        c48204Mvt.A01.reset();
                        c48204Mvt.A01.release();
                    } catch (RuntimeException unused) {
                        c48204Mvt.A0B = false;
                        c48204Mvt.A01.reset();
                        c48204Mvt.A01.release();
                        c48204Mvt.A01 = null;
                        c48204Mvt.A0C = false;
                        CamcorderProfile camcorderProfile = c48204Mvt.A00;
                        MQJ mqj = new MQJ();
                        mqj.A01 = uriFromFile;
                        mqj.A00 = camcorderProfile;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return mqj;
                    }
                } catch (Throwable th) {
                    c48204Mvt.A0B = false;
                    c48204Mvt.A01.reset();
                    c48204Mvt.A01.release();
                    c48204Mvt.A01 = null;
                    throw th;
                }
            } catch (RuntimeException unused2) {
                uriFromFile = null;
            }
            c48204Mvt.A01 = null;
            c48204Mvt.A0C = false;
            CamcorderProfile camcorderProfile2 = c48204Mvt.A00;
            MQJ mqj2 = new MQJ();
            mqj2.A01 = uriFromFile;
            mqj2.A00 = camcorderProfile2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mqj2;
        } finally {
            c48204Mvt.A09.set(false);
        }
    }
}
