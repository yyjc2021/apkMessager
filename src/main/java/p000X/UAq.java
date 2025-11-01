package p000X;

import com.facebook.mobileconfig.troubleshooting.BisectCallback;

/* loaded from: classes11.dex */
public interface UAq {
    boolean goBackOneStep();

    void startBisection(String str, BisectCallback bisectCallback);

    boolean stopBisection();

    boolean userDidNotReproduceBug();

    boolean userDidReproduceBug();
}
