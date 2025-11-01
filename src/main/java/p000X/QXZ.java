package p000X;

import android.os.Bundle;
import com.facebook.smartcapture.camera.sizesetter.FixedSizes;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.smartcapture.experimentation.IdCaptureExperimentConfigProvider;
import com.facebook.smartcapture.logging.SmartCaptureLoggerProvider;
import com.facebook.smartcapture.p109ui.DefaultIdCaptureUi;
import com.facebook.smartcapture.resources.DefaultResourcesProvider;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QXZ {
    public int A00;
    public long A01;
    public Bundle A02;
    public FixedSizes A03;
    public PeF A04;
    public Pf7 A05;
    public FbVoltronAndNmlModulesDownloader A06;
    public IdCaptureExperimentConfigProvider A07;
    public SmartCaptureLoggerProvider A08;
    public DefaultResourcesProvider A09;
    public StringOverrideFactory A0A;
    public DefaultIdCaptureUi A0B;
    public Integer A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public Set A0H = AnonymousClass001.A0x();
    public String A0G = "";

    public static void A00(QXZ qxz, String str) {
        if (qxz.A0H.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(qxz.A0H);
        qxz.A0H = hashSetA0y;
        hashSetA0y.add(str);
    }
}
