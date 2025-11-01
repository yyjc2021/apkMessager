package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.media.editing.trimmer.DraweeStripView;
import com.facebook.messaging.media.editing.video.player.VVPMultimediaEditorVideoPlayer;
import java.util.Timer;

/* loaded from: classes8.dex */
public final class K0S implements View.OnTouchListener {
    public int A00;
    public int A01;
    public int A02;
    public View A03;
    public View A04;
    public DraweeStripView A05;
    public C41686Jln A06;
    public C40292J8n A07;
    public J6G A08;
    public C40914JXr A09;
    public J3E A0A;
    public C40729JPy A0B;
    public Integer A0C;
    public boolean A0D;
    public int A0E;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0185  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int iA00;
        int iA01;
        J3E j3e;
        int i;
        int i2;
        C41919Jrk c41919Jrk;
        Integer num;
        Integer num2;
        int actionMasked = motionEvent.getActionMasked();
        int rawX = (int) motionEvent.getRawX();
        if (actionMasked == 0) {
            this.A0E = rawX;
            return true;
        }
        if (actionMasked == 1) {
            J6G j6g = this.A08;
            if (j6g.A07) {
                j6g.A05.cancel();
                j6g.A07 = false;
            }
            C40729JPy c40729JPy = this.A0B;
            boolean z = this.A0D;
            Integer num3 = c40729JPy.A01;
            Integer num4 = C0RG.A00;
            C41919Jrk c41919Jrk2 = c40729JPy.A00;
            if (num3 == num4) {
                c41919Jrk2.A05();
            } else {
                if (c41919Jrk2.A0O instanceof VVPMultimediaEditorVideoPlayer) {
                    c41919Jrk2.A0D.get();
                    if (C18N.A1X(AbstractC93734aB.A0o(c41919Jrk2.A0C, 0), 72341671765876197L)) {
                    }
                }
                C40292J8n c40292J8n = c41919Jrk2.A0H;
                c40292J8n.A00();
                c40292J8n.A01(c41919Jrk2.A0J.A01(r1.A00(C41686Jln.A01(c41919Jrk2.A0G)) - 1000) - c41919Jrk2.A09.getWidth());
                c41919Jrk2.A06();
            }
            if (z) {
                c41919Jrk2.A0F.A04(c41919Jrk2.A04(), c41919Jrk2.A03());
            }
            View view2 = this.A07.A01;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.A0D = false;
            return true;
        }
        if (actionMasked == 2) {
            int i3 = this.A01;
            boolean zA1Z = AbstractC36437HSs.A1Z(rawX, i3);
            boolean zA1U = C18O.A1U(rawX, this.A05.getWidth() - i3);
            this.A0D = true;
            J6G j6g2 = this.A08;
            if (j6g2.A07 && !zA1Z && !zA1U) {
                j6g2.A05.cancel();
                j6g2.A07 = false;
            }
            if (!j6g2.A07) {
                if (zA1Z) {
                    num2 = C0RG.A00;
                } else if (zA1U) {
                    num2 = C0RG.A01;
                }
                Integer num5 = this.A0C;
                j6g2.A05.cancel();
                j6g2.A05 = new Timer();
                j6g2.A07 = true;
                j6g2.A05.scheduleAtFixedRate(new C43294KcO(j6g2, num2, num5), 0L, 20L);
            }
            int i4 = rawX - this.A0E;
            Integer num6 = this.A0C;
            Integer num7 = C0RG.A00;
            if (num6 != num7 || rawX - this.A02 >= this.A03.getLeft() - this.A00) {
                if (num6 == C0RG.A01 && rawX + this.A02 > this.A04.getRight() + this.A00) {
                    View view3 = this.A03;
                    int left = view3.getLeft();
                    int right = view3.getRight();
                    if (left + i4 >= 0 && right + i4 <= this.A05.getWidth()) {
                        C41686Jln c41686Jln = this.A06;
                        iA00 = C41686Jln.A00(c41686Jln);
                        iA01 = C41686Jln.A01(c41686Jln) + i4;
                        C40914JXr c40914JXr = this.A09;
                        int iA002 = c40914JXr.A00(iA01) - c40914JXr.A00(iA00);
                        C41686Jln c41686Jln2 = this.A06;
                        int iA003 = c40914JXr.A00(C41686Jln.A01(c41686Jln2)) - c40914JXr.A00(C41686Jln.A00(c41686Jln2));
                        j3e = this.A0A;
                        i = j3e.A01;
                        if (i > 0 || iA002 >= i) {
                            i2 = j3e.A00;
                            if (i2 > 0 && iA002 > i2) {
                                if (i <= 0) {
                                    if (iA003 >= i) {
                                        int i5 = j3e.A00;
                                        if (i5 <= 0 || iA003 <= i5) {
                                            this.A07.A00();
                                            c41686Jln2.A02(i4);
                                        }
                                        this.A0E = rawX;
                                    }
                                }
                            }
                            C40729JPy c40729JPy2 = this.A0B;
                            c41919Jrk = c40729JPy2.A00;
                            c41919Jrk.A0T = true;
                            num = c40729JPy2.A01;
                            C41686Jln c41686Jln3 = c41919Jrk.A0G;
                            if (num != num7) {
                                int iA004 = C41686Jln.A00(c41686Jln3) + i4;
                                C41919Jrk.A02(c41919Jrk, iA004);
                                c41919Jrk.A0F.A05(c41919Jrk.A0J.A00(iA004), true);
                            } else {
                                c41919Jrk.A07(C41686Jln.A01(c41686Jln3) + i4);
                            }
                            if (!c41919Jrk.A0S) {
                                C41801Jno.A00(c41919Jrk.A0F).DDD();
                            }
                            this.A0E = rawX;
                        }
                    }
                }
                this.A07.A00();
            } else {
                View view4 = this.A04;
                int left2 = view4.getLeft();
                int right2 = view4.getRight();
                if (left2 + i4 >= 0 && right2 + i4 <= this.A05.getWidth()) {
                    C41686Jln c41686Jln4 = this.A06;
                    iA00 = C41686Jln.A00(c41686Jln4) + i4;
                    iA01 = C41686Jln.A01(c41686Jln4);
                }
                C40914JXr c40914JXr2 = this.A09;
                int iA0022 = c40914JXr2.A00(iA01) - c40914JXr2.A00(iA00);
                C41686Jln c41686Jln22 = this.A06;
                int iA0032 = c40914JXr2.A00(C41686Jln.A01(c41686Jln22)) - c40914JXr2.A00(C41686Jln.A00(c41686Jln22));
                j3e = this.A0A;
                i = j3e.A01;
                if (i > 0) {
                    i2 = j3e.A00;
                    if (i2 > 0) {
                        if (i <= 0) {
                        }
                    }
                    C40729JPy c40729JPy22 = this.A0B;
                    c41919Jrk = c40729JPy22.A00;
                    c41919Jrk.A0T = true;
                    num = c40729JPy22.A01;
                    C41686Jln c41686Jln32 = c41919Jrk.A0G;
                    if (num != num7) {
                    }
                    if (!c41919Jrk.A0S) {
                    }
                    this.A0E = rawX;
                    this.A07.A00();
                }
            }
        }
        return true;
    }
}
