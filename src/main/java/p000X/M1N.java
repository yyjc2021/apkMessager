package p000X;

import android.content.Context;
import android.media.AudioManager;
import com.facebook.inject.FbInjector;

/* loaded from: classes9.dex */
public final class M1N extends L8G {
    public final AudioManager A00;
    public final C0M4 A01;
    public final Context A02;

    public M1N() {
        super(new L70(18), new L70(19), new L70(20));
        Context contextA00 = FbInjector.A00();
        this.A02 = contextA00;
        this.A00 = (AudioManager) C28231Dh.A01(contextA00, 131211);
        this.A01 = AbstractC93744aC.A0F();
    }
}
