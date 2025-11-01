package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;

/* renamed from: X.8Lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C176438Lq {
    public MediaPlayer A00;
    public InterfaceC880948m A01;
    public final Context A02;
    public final AbstractC201729hk A03;
    public final InterfaceC22218Ahv A04;
    public final C176448Lr A05;
    public final C4D0 A06;
    public final AudioManager A07;

    public C176438Lq(Context context, AudioManager audioManager, AbstractC201729hk abstractC201729hk, InterfaceC22218Ahv interfaceC22218Ahv, C4D0 c4d0) {
        this.A02 = context;
        this.A07 = audioManager;
        this.A04 = interfaceC22218Ahv;
        this.A06 = c4d0;
        this.A03 = abstractC201729hk;
        this.A05 = new C176448Lr(context, audioManager, interfaceC22218Ahv);
    }
}
