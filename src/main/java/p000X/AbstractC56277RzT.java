package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.composer.AudioComposerContentView;
import com.facebook.messaging.audio.composer.VoiceClipKeyboardView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.xapp.messaging.composer.audio.event.RecordingTimeOut;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Queue;
import java.util.Random;

/* renamed from: X.RzT */
/* loaded from: classes11.dex */
public abstract class AbstractC56277RzT {
    public Runnable A00;
    public Choreographer.FrameCallback A01;

    public static float A02(SkB skB) {
        return (Math.max(((Drawable) skB.A07.A0C.get(0)).getIntrinsicWidth(), ((Drawable) skB.A07.A0C.get(0)).getIntrinsicHeight()) / 2) * skB.A03;
    }

    public Choreographer.FrameCallback A03() {
        Choreographer.FrameCallback frameCallback = this.A01;
        if (frameCallback != null) {
            return frameCallback;
        }
        Choreographer.FrameCallback frameCallback2 = new Choreographer.FrameCallback() { // from class: X.6Hu
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                this.A00.A04(j);
            }
        };
        this.A01 = frameCallback2;
        return frameCallback2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A04(long j) {
        String str;
        int i;
        FbTextView fbTextView;
        View view;
        Queue queue;
        float fHeight;
        C56620SLv c56620SLv = (C56620SLv) this;
        switch (c56620SLv.f3328$t) {
            case 0:
                AudioComposerContentView audioComposerContentView = (AudioComposerContentView) c56620SLv.A00;
                C865641e c865641e = AudioComposerContentView.A0h;
                if (audioComposerContentView.A0F != null) {
                    i = 0;
                    int iMin = Math.min(Math.max(0, 60000), Math.max(Math.min(0, 60000), AbstractC50863Ofy.A03((int) (r0.now() - audioComposerContentView.A08), 1000.0f)));
                    if (iMin >= 60) {
                        TEW tew = audioComposerContentView.A0G;
                        if (tew == null) {
                            throw AnonymousClass001.A0O();
                        }
                        VoiceClipKeyboardView voiceClipKeyboardView = tew.A00;
                        C139016fC c139016fC = voiceClipKeyboardView.A0E;
                        if (c139016fC == null) {
                            str = "audioRecorderAsync";
                        } else {
                            FbUserSession fbUserSession = voiceClipKeyboardView.A01;
                            if (fbUserSession == null) {
                                str = "fbUserSession";
                            } else {
                                C139016fC.A05(SUP.A06, c139016fC);
                                C139016fC.A05(SUP.A04, c139016fC);
                                C139016fC.A03(fbUserSession, SUP.A07, c139016fC);
                                Handler handler = voiceClipKeyboardView.A00;
                                if (handler == null) {
                                    str = "handler";
                                } else {
                                    handler.removeCallbacks(voiceClipKeyboardView.A0F);
                                    AudioComposerContentView audioComposerContentView2 = voiceClipKeyboardView.A05;
                                    if (audioComposerContentView2 == null) {
                                        str = "audioComposerContentView";
                                    } else {
                                        audioComposerContentView2.A0E(0.0d);
                                        AudioComposerContentView.A09(audioComposerContentView);
                                        fbTextView = audioComposerContentView.A0K;
                                        if (fbTextView != null) {
                                            str = "timerView";
                                        } else {
                                            AudioComposerContentView.A03(fbTextView, audioComposerContentView, iMin);
                                            if (audioComposerContentView.A0Y) {
                                                InterfaceC17960lN interfaceC17960lN = audioComposerContentView.A0F;
                                                if (interfaceC17960lN != null) {
                                                    if (((int) (interfaceC17960lN.now() - audioComposerContentView.A08)) <= 2000) {
                                                        return;
                                                    }
                                                }
                                                str = "clock";
                                            }
                                            if (!audioComposerContentView.A0Z) {
                                                return;
                                            }
                                            FbTextView fbTextView2 = audioComposerContentView.A0J;
                                            if (fbTextView2 != null) {
                                                fbTextView2.setVisibility(8);
                                                view = audioComposerContentView.A0B;
                                                if (view == null) {
                                                    str = "timerViewContainer";
                                                }
                                                view.setVisibility(i);
                                                return;
                                            }
                                            str = "hintView";
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        UAL ual = audioComposerContentView.A0R;
                        if (ual == null) {
                            str = "choreographer";
                        } else {
                            AbstractC56277RzT abstractC56277RzT = audioComposerContentView.A0S;
                            if (abstractC56277RzT != null) {
                                ual.Chx(abstractC56277RzT);
                                fbTextView = audioComposerContentView.A0K;
                                if (fbTextView != null) {
                                }
                            }
                            str = "frameCallback";
                        }
                    }
                } else {
                    str = "clock";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                C56321S0p c56321S0p = (C56321S0p) c56620SLv.A00;
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(c56321S0p.A04, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                if (c56321S0p.getBounds().height() > 0) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (c56321S0p.A00 == 0) {
                        c56321S0p.A00 = jUptimeMillis;
                    }
                    float f = jUptimeMillis;
                    while (true) {
                        queue = c56321S0p.A0C;
                        if (!queue.isEmpty() && f >= c56321S0p.A01) {
                            U8F u8f = (U8F) queue.poll();
                            if (u8f instanceof C59124Tic) {
                                C59124Tic c59124Tic = (C59124Tic) u8f;
                                C55229Rcu c55229Rcu = new C55229Rcu(c56321S0p.A0A, c59124Tic instanceof C25813CDz ? "MsgrQuicksnapParticleStyle" : C59124Tic.A0D);
                                SkB skBA00 = c59124Tic.A00(!c55229Rcu.isEmpty() ? (SkB) c55229Rcu.remove(0) : null);
                                Rect bounds = c56321S0p.getBounds();
                                SKL skl = (SKL) skBA00;
                                C59124Tic c59124Tic2 = skl.A07;
                                boolean z = c59124Tic2 instanceof C25813CDz;
                                boolean z2 = z;
                                float fAVs = (z ? ((C25813CDz) c59124Tic2).A01 : c59124Tic2.A0A).AVs();
                                float fWidth = bounds.width();
                                ((SkB) skl).A04 = z2 ? fAVs - (fWidth / 2.0f) : fAVs * fWidth;
                                C59124Tic c59124Tic3 = skl.A07;
                                U8G u8g = c59124Tic3.A02;
                                if (u8g != null) {
                                    fHeight = c59124Tic3 instanceof C25813CDz ? u8g.AVs() : bounds.height() * (u8g.AVs() + 0.5f);
                                } else {
                                    float fMax = (Math.max(((Drawable) c59124Tic3.A0C.get(0)).getIntrinsicWidth(), ((Drawable) skl.A07.A0C.get(0)).getIntrinsicHeight()) / 2.0f) * ((SkB) skl).A03;
                                    fHeight = skl.A00 > 0.0f ? -fMax : bounds.height() + fMax;
                                }
                                skl.A05 = fHeight;
                                c56321S0p.A0B.add(skBA00);
                            } else if (u8f instanceof C59123Tib) {
                                C59123Tib c59123Tib = (C59123Tib) u8f;
                                L8G l8g = c56321S0p.A06;
                                int i2 = c59123Tib.A01;
                                float f2 = c59123Tib.A00;
                                C1288265b c1288265bA04 = L8G.A04(l8g, Integer.valueOf(i2));
                                c1288265bA04.A02 = false;
                                c1288265bA04.A07(i2, f2);
                            }
                            c56321S0p.A01 += u8f.AjQ();
                        }
                    }
                    if (queue.isEmpty() && c56321S0p.A0D) {
                        c56321S0p.A0D = false;
                    }
                    long j2 = jUptimeMillis - c56321S0p.A00;
                    Iterator it = c56321S0p.A0B.iterator();
                    while (it.hasNext()) {
                        SkB skB = (SkB) it.next();
                        if (c56321S0p.A05 != skB) {
                            skB.A00(j2);
                        }
                        Rect bounds2 = c56321S0p.getBounds();
                        SKL skl2 = (SKL) skB;
                        if ((skl2.A00 >= 0.0f && skl2.A05 - A02(skl2) >= bounds2.height()) || (skl2.A00 < 0.0f && skl2.A05 + A02(skl2) < 0.0f)) {
                            it.remove();
                            c56321S0p.A0A.Cjv(skB.A07 instanceof C25813CDz ? "MsgrQuicksnapParticleStyle" : C59124Tic.A0D, skB);
                        }
                    }
                    c56321S0p.A00 = jUptimeMillis;
                    c56321S0p.invalidateSelf();
                }
                if (!c56321S0p.A0B.isEmpty() || !c56321S0p.A0C.isEmpty()) {
                    c56321S0p.A07.Chx(c56321S0p.A08);
                    return;
                }
                TC8 tc8 = c56321S0p.A09;
                if (tc8 != null) {
                    S3Y s3y = tc8.A00;
                    s3y.A03(tc8.A01);
                    s3y.A01 = null;
                    C56321S0p c56321S0p2 = s3y.A00;
                    Preconditions.checkNotNull(c56321S0p2);
                    c56321S0p2.A09 = null;
                    return;
                }
                return;
            default:
                C56629SMl c56629SMl = (C56629SMl) c56620SLv.A00;
                Random random = C56629SMl.A0i;
                i = 0;
                int iMin2 = Math.min(Math.max(0, 60000), Math.max(Math.min(0, 60000), C09670Ly.A01(((int) (C273418w.A00(c56629SMl.A0F) - c56629SMl.A08)) / 1000.0f)));
                if (iMin2 < 60) {
                    UAL ual2 = (UAL) C273418w.A0D(c56629SMl.A0E);
                    AbstractC56277RzT abstractC56277RzT2 = c56629SMl.A0R;
                    if (abstractC56277RzT2 != null) {
                        ual2.Chx(abstractC56277RzT2);
                    }
                    str = "frameCallback";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C89744Gn c89744Gn = c56629SMl.A0I;
                if (c89744Gn != null) {
                    C170877yM c170877yM = new C170877yM();
                    c170877yM.A02(RecordingTimeOut.A03);
                    c89744Gn.A00(c170877yM);
                }
                C56629SMl.A06(c56629SMl);
                C56629SMl.A01(c56629SMl.A0K, c56629SMl, iMin2);
                if ((!c56629SMl.A0a || ((int) (C273418w.A00(c56629SMl.A0F) - c56629SMl.A08)) > 2000) && c56629SMl.A0c) {
                    c56629SMl.A0J.setVisibility(8);
                    view = c56629SMl.A0B;
                    view.setVisibility(i);
                    return;
                }
                return;
        }
    }
}
