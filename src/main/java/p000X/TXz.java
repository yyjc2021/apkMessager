package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class TXz implements View.OnTouchListener {
    public GestureDetector A00;
    public final EGS A01;
    public final /* synthetic */ C56319S0n A02;

    public TXz(C56319S0n c56319S0n, EGS egs) {
        this.A02 = c56319S0n;
        this.A01 = egs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7 A[Catch: all -> 0x019b, TryCatch #0 {all -> 0x019b, blocks: (B:8:0x0040, B:10:0x0048, B:13:0x0050, B:15:0x0056, B:17:0x005a, B:18:0x0060, B:20:0x0066, B:28:0x00be, B:21:0x008e, B:23:0x00a8, B:25:0x00b4, B:30:0x00c6, B:32:0x00d1, B:34:0x00d7, B:35:0x00ed, B:37:0x00f1, B:38:0x00fc, B:40:0x0110, B:42:0x011b, B:44:0x0125, B:45:0x0131, B:47:0x0137, B:49:0x0141, B:51:0x0147, B:52:0x0157, B:54:0x015b, B:55:0x016e, B:56:0x0172, B:58:0x017a, B:60:0x018a), top: B:68:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f1 A[Catch: all -> 0x019b, LOOP:0: B:35:0x00ed->B:37:0x00f1, LOOP_END, TryCatch #0 {all -> 0x019b, blocks: (B:8:0x0040, B:10:0x0048, B:13:0x0050, B:15:0x0056, B:17:0x005a, B:18:0x0060, B:20:0x0066, B:28:0x00be, B:21:0x008e, B:23:0x00a8, B:25:0x00b4, B:30:0x00c6, B:32:0x00d1, B:34:0x00d7, B:35:0x00ed, B:37:0x00f1, B:38:0x00fc, B:40:0x0110, B:42:0x011b, B:44:0x0125, B:45:0x0131, B:47:0x0137, B:49:0x0141, B:51:0x0147, B:52:0x0157, B:54:0x015b, B:55:0x016e, B:56:0x0172, B:58:0x017a, B:60:0x018a), top: B:68:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110 A[Catch: all -> 0x019b, TryCatch #0 {all -> 0x019b, blocks: (B:8:0x0040, B:10:0x0048, B:13:0x0050, B:15:0x0056, B:17:0x005a, B:18:0x0060, B:20:0x0066, B:28:0x00be, B:21:0x008e, B:23:0x00a8, B:25:0x00b4, B:30:0x00c6, B:32:0x00d1, B:34:0x00d7, B:35:0x00ed, B:37:0x00f1, B:38:0x00fc, B:40:0x0110, B:42:0x011b, B:44:0x0125, B:45:0x0131, B:47:0x0137, B:49:0x0141, B:51:0x0147, B:52:0x0157, B:54:0x015b, B:55:0x016e, B:56:0x0172, B:58:0x017a, B:60:0x018a), top: B:68:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fc A[EDGE_INSN: B:69:0x00fc->B:38:0x00fc BREAK  A[LOOP:0: B:35:0x00ed->B:37:0x00f1], SYNTHETIC] */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        C56320S0o c56320S0o;
        int size;
        C56319S0n c56319S0n = this.A02;
        int i = C56319S0n.A1m;
        C51832Rj c51832Rj = c56319S0n.A0W;
        if (c51832Rj.A00 != null) {
            c51832Rj.A00 = null;
        } else {
            c51832Rj.A00 = motionEvent;
            C51842Rk c51842Rk = c51832Rj.A03;
            c51842Rk.A00 = motionEvent.getAction();
            c51842Rk.A01 = motionEvent.getEventTime();
            c51842Rk.A03 = SystemClock.uptimeMillis();
            long jCurrentMonotonicTimestamp = C18N.A0V(c51832Rj.A05).currentMonotonicTimestamp();
            c51842Rk.A02 = jCurrentMonotonicTimestamp;
            if (c51842Rk.A00 == 0) {
                C51842Rk c51842Rk2 = c51832Rj.A02;
                c51842Rk2.A01 = c51842Rk.A01;
                c51842Rk2.A03 = c51842Rk.A03;
                c51842Rk2.A02 = jCurrentMonotonicTimestamp;
            }
        }
        try {
            if (!C56319S0n.A14(c56319S0n, false) || motionEvent.getAction() == 3) {
                if (motionEvent.getAction() == 0) {
                    ImmutableList immutableListM411of = c56319S0n.A1g ? ImmutableList.m411of((Object) this.A01) : c56319S0n.A19.A05();
                    if (!immutableListM411of.isEmpty()) {
                        Context context = c56319S0n.A0E;
                        S3O s3o = c56319S0n.A1C;
                        GestureDetector gestureDetector = new GestureDetector(context, s3o);
                        this.A00 = gestureDetector;
                        gestureDetector.setIsLongpressEnabled(false);
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableListM411of);
                        s3o.A01 = immutableListCopyOf;
                        C56319S0n c56319S0n2 = s3o.A0A;
                        EGS egs = (EGS) immutableListCopyOf.get(0);
                        c56319S0n2.A1L = egs;
                        s3o.A00 = c56319S0n2.A19.A02(egs.A03);
                    }
                }
                float rawX = motionEvent.getRawX() - motionEvent.getX();
                float rawY = motionEvent.getRawY() - motionEvent.getY();
                motionEvent.offsetLocation(rawX, rawY);
                z = true;
                if (this.A00 == null || !(!c56319S0n.A1C.A01.isEmpty())) {
                    motionEvent.offsetLocation(-rawX, -rawY);
                    if (motionEvent.getAction() != 1 || motionEvent.getAction() == 3) {
                        Handler handler = c56319S0n.A0H;
                        C0CO.A02(handler);
                        handler.removeMessages(12);
                        S3O s3o2 = c56319S0n.A1C;
                        ImmutableList immutableList = s3o2.A01;
                        c56320S0o = c56319S0n.A19;
                        size = c56320S0o.A04.size();
                        while (true) {
                            size--;
                            if (size >= 0) {
                                break;
                            }
                            EGS egsA03 = c56320S0o.A03(size);
                            C0CO.A02(egsA03);
                            C56319S0n.A0g(c56319S0n, egsA03);
                        }
                        s3o2.A0A.A1L = null;
                        s3o2.A01 = ImmutableList.m410of();
                        s3o2.A06.A07(0.0d);
                        if (z2) {
                            AbstractC56224RyX.A0S(c56319S0n).A0U();
                            if (c56319S0n.A1f) {
                                c56319S0n.A1f = false;
                                EGS egs2 = this.A01;
                                if (egs2.A08 == C0RG.A01) {
                                    C56319S0n.A0V(c56319S0n);
                                    C56319S0n.A0o(c56319S0n, immutableList, "drop_to_close");
                                    C4GG it = immutableList.iterator();
                                    while (it.hasNext()) {
                                        EGS egs3 = (EGS) it.next();
                                        if (egs3.A00 != 0) {
                                            C4HI c4hi = c56319S0n.A14;
                                            ThreadKey threadKey = egs3.A03;
                                            if (threadKey != null) {
                                                c4hi.A01.A06(AbstractC93724aA.A00(69), threadKey.A0z());
                                            }
                                        }
                                    }
                                } else {
                                    if (!c56319S0n.A1g) {
                                        C36748Hcc c36748Hcc = ((AbstractC56627SMd) egs2).A00;
                                        C56319S0n.A0e(c56319S0n, (float) c36748Hcc.A03.A09.A00, (float) c36748Hcc.A04.A09.A00);
                                    } else if (C56319S0n.A13(c56319S0n, egs2.A03)) {
                                        BubbleView bubbleView = c56319S0n.A0S;
                                        C0CO.A02(bubbleView);
                                        BubbleView.A05(AbstractC36439HSu.A0I(bubbleView), bubbleView, false);
                                        if (bubbleView.A0H) {
                                            C36748Hcc c36748Hcc2 = bubbleView.A09;
                                            C36748Hcc.A00(c36748Hcc2, 0.0f, 0.0f);
                                            C36748Hcc.A02(c36748Hcc2);
                                        }
                                    }
                                    C56319S0n.A09(c56319S0n);
                                }
                            } else {
                                z = z2;
                            }
                        }
                    }
                } else {
                    z2 = this.A00.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-rawX, -rawY);
                    if (motionEvent.getAction() != 1) {
                        Handler handler2 = c56319S0n.A0H;
                        C0CO.A02(handler2);
                        handler2.removeMessages(12);
                        S3O s3o22 = c56319S0n.A1C;
                        ImmutableList immutableList2 = s3o22.A01;
                        c56320S0o = c56319S0n.A19;
                        size = c56320S0o.A04.size();
                        while (true) {
                            size--;
                            if (size >= 0) {
                            }
                            EGS egsA032 = c56320S0o.A03(size);
                            C0CO.A02(egsA032);
                            C56319S0n.A0g(c56319S0n, egsA032);
                        }
                        s3o22.A0A.A1L = null;
                        s3o22.A01 = ImmutableList.m410of();
                        s3o22.A06.A07(0.0d);
                        if (z2) {
                        }
                    }
                }
                return z;
            }
            z = false;
            return z;
        } finally {
            c51832Rj.A00(motionEvent);
        }
    }
}
