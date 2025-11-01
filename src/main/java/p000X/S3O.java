package p000X;

import android.graphics.PointF;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.chatheads.view.ChatHeadCloseTargetView;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.chatheads.view.ChatHeadsMiniView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes11.dex */
public final class S3O extends GestureDetector.SimpleOnGestureListener {
    public int A00;
    public ImmutableList A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public final C113475Ty A06;
    public final PointF A07;
    public final C865641e A08;
    public final C865641e A09;
    public final /* synthetic */ C56319S0n A0A;

    public S3O(C56319S0n c56319S0n, C113465Tw c113465Tw) {
        this.A0A = c56319S0n;
        C865641e c865641eA03 = C865641e.A03(200.0d, 9.0d);
        this.A09 = c865641eA03;
        this.A08 = C865641e.A03(100.0d, 7.0d);
        this.A07 = new PointF();
        this.A01 = ImmutableList.m410of();
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(c865641eA03);
        c113475Ty.A0A(new C8t0(this, c56319S0n, 1));
        this.A06 = c113475Ty;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A00(S3O s3o) {
        if (s3o.A01.isEmpty()) {
            return;
        }
        EGS egs = (EGS) s3o.A01.get(0);
        float f = s3o.A02 - s3o.A04;
        C56319S0n c56319S0n = s3o.A0A;
        int i = C56319S0n.A1m;
        float f2 = (s3o.A03 - s3o.A05) + (c56319S0n.A03 / 2.0f);
        ChatHeadCloseTargetView chatHeadCloseTargetViewA0S = AbstractC56224RyX.A0S(c56319S0n);
        chatHeadCloseTargetViewA0S.A0V(s3o.A07);
        double d = s3o.A06.A09.A00;
        double d2 = f + (c56319S0n.A04 / 2.0f);
        int i2 = (int) (((r11.x - d2) * d) + d2);
        double d3 = f2;
        int i3 = (int) (((r11.y - d3) * d) + d3);
        float f3 = i2;
        float f4 = i3;
        ((AbstractC56627SMd) egs).A00.A06(f3 - (c56319S0n.A04 / 2.0f), f4 - (c56319S0n.A03 / 2.0f));
        Integer num = C0RG.A00;
        if (!chatHeadCloseTargetViewA0S.A05) {
            PointF pointF = chatHeadCloseTargetViewA0S.A0B;
            chatHeadCloseTargetViewA0S.A0V(pointF);
            float f5 = f3 - pointF.x;
            float f6 = f4 - pointF.y;
            float f7 = (f5 * f5) + (f6 * f6);
            int i4 = chatHeadCloseTargetViewA0S.A09;
            if (f7 <= i4 * i4) {
                num = C0RG.A01;
            }
        }
        if (num != egs.A08) {
            if (num == C0RG.A01) {
                egs.performHapticFeedback(0);
            }
            C4GG it = s3o.A01.iterator();
            while (it.hasNext()) {
                EGS egs2 = (EGS) it.next();
                if (egs2.A08 != num) {
                    egs2.A08 = num;
                    egs2.refreshDrawableState();
                }
            }
        }
    }

    public EGS A01() {
        if (this.A01.isEmpty()) {
            return null;
        }
        return (EGS) C18N.A0p(this.A01);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        C56319S0n c56319S0n = this.A0A;
        int i = C56319S0n.A1m;
        Handler handler = c56319S0n.A0H;
        C0CO.A02(handler);
        handler.sendEmptyMessageDelayed(12, i);
        this.A02 = motionEvent.getX();
        this.A03 = motionEvent.getY();
        EGS egsA01 = A01();
        C0CO.A02(egsA01);
        C36748Hcc c36748Hcc = ((AbstractC56627SMd) egsA01).A00;
        this.A04 = this.A02 - ((float) c36748Hcc.A03.A09.A00);
        this.A05 = this.A03 - ((float) c36748Hcc.A04.A09.A00);
        AbstractC56224RyX.A1E(this.A06);
        C36748Hcc.A01(c36748Hcc);
        c36748Hcc.A03.A02();
        c36748Hcc.A04.A02();
        c56319S0n.A1f = false;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0063  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        BubbleView bubbleView;
        BubbleView bubbleView2;
        EGS egsA01 = A01();
        C0CO.A02(egsA01);
        Integer num = egsA01.A08;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            return false;
        }
        C56319S0n c56319S0n = this.A0A;
        int i = C56319S0n.A1m;
        Handler handler = c56319S0n.A0H;
        C0CO.A02(handler);
        handler.removeMessages(12);
        if (AbstractC56224RyX.A00(f, f2) >= c56319S0n.A06) {
            ChatHeadCloseTargetView chatHeadCloseTargetViewA0S = AbstractC56224RyX.A0S(c56319S0n);
            float rawX = motionEvent2.getRawX();
            float rawY = motionEvent2.getRawY();
            if (f2 > 0.0f) {
                z = AbstractC165607oQ.A01(rawX + (f * ((((float) chatHeadCloseTargetViewA0S.getResources().getDisplayMetrics().heightPixels) - rawY) / f2)), (float) (chatHeadCloseTargetViewA0S.getWidth() / 2)) < ((float) (chatHeadCloseTargetViewA0S.A08 / 2));
            }
        }
        if (z) {
            C56319S0n.A0p(c56319S0n, this.A01, "fling_to_close");
            C4GG it = this.A01.iterator();
            while (it.hasNext()) {
                EGS egs = (EGS) it.next();
                ThreadKey threadKey = egs.A03;
                C56320S0o c56320S0o = c56319S0n.A19;
                if (c56320S0o.A04.containsKey(threadKey.toString())) {
                    c56320S0o.A07(threadKey);
                    C56320S0o c56320S0o2 = c56319S0n.A1A;
                    EGS egsA04 = c56320S0o2.A04(threadKey);
                    c56320S0o2.A07(threadKey);
                    egs.setOnTouchListener(null);
                    if (egsA04 != null) {
                        ChatHeadsMiniView chatHeadsMiniView = c56319S0n.A1H;
                        C0CO.A02(chatHeadsMiniView);
                        egsA04.A0U();
                        chatHeadsMiniView.removeView(egsA04);
                        egsA04.setOnTouchListener(null);
                    }
                    c56319S0n.A1Y.add(egs);
                    c56319S0n.A12.A02(c56319S0n.A0L, threadKey);
                    C36748Hcc c36748Hcc = ((AbstractC56627SMd) egs).A00;
                    float fA05 = (C56319S0n.A05(c56319S0n) / 2.0f) - (c56319S0n.A04 / 2.0f);
                    ChatHeadCloseTargetView chatHeadCloseTargetViewA0S2 = AbstractC56224RyX.A0S(c56319S0n);
                    float height = ((chatHeadCloseTargetViewA0S2.getHeight() + chatHeadCloseTargetViewA0S2.A0A) - (chatHeadCloseTargetViewA0S2.A0D.getHeight() / 2)) - (c56319S0n.A03 / 2.0f);
                    if (egs.A08 != num2) {
                        egs.A08 = num2;
                        egs.refreshDrawableState();
                    }
                    SettableFuture settableFutureA04 = c36748Hcc.A04(fA05, height, f, f2);
                    c36748Hcc.A03.A05 = true;
                    c36748Hcc.A04.A05 = true;
                    settableFutureA04.addListener(new SIM(c56319S0n, egs), C1E5.A01);
                }
                if (C56319S0n.A13(c56319S0n, egs.A03) && (bubbleView2 = c56319S0n.A0S) != null && bubbleView2.A0H) {
                    C36748Hcc c36748Hcc2 = bubbleView2.A09;
                    c36748Hcc2.A04(f, f2, f, f2);
                    c36748Hcc2.A03.A05 = true;
                    c36748Hcc2.A04.A05 = true;
                }
            }
            ChatHeadCloseTargetView chatHeadCloseTargetViewA0S3 = AbstractC56224RyX.A0S(c56319S0n);
            if (!chatHeadCloseTargetViewA0S3.A04) {
                ChatHeadCloseTargetView.A00(chatHeadCloseTargetViewA0S3);
            }
            ChatHeadCloseTargetView.A02(chatHeadCloseTargetViewA0S3, chatHeadCloseTargetViewA0S3.getWidth() / 2, (chatHeadCloseTargetViewA0S3.getHeight() + chatHeadCloseTargetViewA0S3.A0A) - (chatHeadCloseTargetViewA0S3.A0D.getHeight() / 2));
            C56319S0n.A09(c56319S0n);
        } else {
            this.A06.A07(0.0d);
            AbstractC56224RyX.A0S(c56319S0n).A0U();
            InterfaceC60144UAm interfaceC60144UAm = c56319S0n.A1g ? c56319S0n.A0P : c56319S0n.A1D;
            C56320S0o c56320S0o3 = c56319S0n.A19;
            C0CO.A02(c56320S0o3);
            int iA02 = c56320S0o3.A02(A01().A03);
            EGS egsA012 = A01();
            C0CO.A02(egsA012);
            C36748Hcc c36748Hcc3 = ((AbstractC56627SMd) egsA012).A00;
            if (!c56319S0n.A1g) {
                int iA05 = C56319S0n.A05(c56319S0n);
                int iA052 = C56319S0n.A05(c56319S0n) - c56319S0n.A04;
                float f3 = (float) c36748Hcc3.A03.A09.A00;
                float f4 = (float) c36748Hcc3.A04.A09.A00;
                float f5 = iA052 * 0.25f;
                float fMin = Math.min(Math.max(-f5, (f * 0.17f) + f3), iA05 + f5);
                C56319S0n.A0e(c56319S0n, fMin, f4 + ((((fMin - f3) / 0.17f) / f) * f2 * 0.17f));
            }
            EGS egs2 = (EGS) this.A01.get(0);
            PointF pointFB36 = interfaceC60144UAm.B36(iA02);
            ((AbstractC56627SMd) egs2).A00.A04(pointFB36.x, pointFB36.y, f, f2);
            C56319S0n.A09(c56319S0n);
            if (C56319S0n.A13(c56319S0n, egs2.A03) && (bubbleView = c56319S0n.A0S) != null && bubbleView.A0H) {
                bubbleView.A09.A04(0.0f, 0.0f, f, f2);
                BubbleView.A05(AbstractC36439HSu.A0I(bubbleView), bubbleView, false);
                return true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        double d;
        EGS egsA01 = A01();
        C0CO.A02(egsA01);
        C56319S0n c56319S0n = this.A0A;
        int i = C56319S0n.A1m;
        Handler handler = c56319S0n.A0H;
        C0CO.A02(handler);
        handler.removeMessages(12);
        this.A02 = motionEvent2.getX();
        this.A03 = motionEvent2.getY();
        boolean zA13 = C56319S0n.A13(c56319S0n, egsA01.A03);
        ChatHeadCloseTargetView chatHeadCloseTargetViewA0S = AbstractC56224RyX.A0S(c56319S0n);
        if (!c56319S0n.A1f) {
            c56319S0n.A1f = true;
            c56319S0n.A15.A02(c56319S0n.A0L);
            C56319S0n.A0C(c56319S0n);
            C56319S0n.A0V(c56319S0n);
            C56319S0n.A0g(c56319S0n, egsA01);
            if (zA13 && c56319S0n.A0S != null) {
                PointF pointFB36 = (c56319S0n.A1g ? c56319S0n.A0P : c56319S0n.A1D).B36(c56319S0n.A19.A02(egsA01.A03));
                BubbleView bubbleView = c56319S0n.A0S;
                C36748Hcc c36748Hcc = ((AbstractC56627SMd) egsA01).A00;
                float f3 = -pointFB36.x;
                float f4 = -pointFB36.y;
                if (bubbleView.A0H) {
                    bubbleView.A09.A05(c36748Hcc, f3, f4);
                    BubbleView.A01(bubbleView, false);
                }
            }
            chatHeadCloseTargetViewA0S.A02 = new C58331TAf(this);
        }
        float f5 = this.A02 - this.A04;
        float f6 = this.A03 - this.A05;
        float f7 = (c56319S0n.A04 / 2.0f) + f5;
        float f8 = (c56319S0n.A03 / 2.0f) + f6;
        FbUserSession fbUserSession = c56319S0n.A0L;
        if (chatHeadCloseTargetViewA0S.A05) {
            ChatHeadCloseTargetView.A00(chatHeadCloseTargetViewA0S);
        }
        chatHeadCloseTargetViewA0S.A05 = false;
        if (chatHeadCloseTargetViewA0S.A04 || chatHeadCloseTargetViewA0S.A0W(f7, f8)) {
            ChatHeadCloseTargetView.A02(chatHeadCloseTargetViewA0S, f7, f8);
        }
        if (!chatHeadCloseTargetViewA0S.A04) {
            chatHeadCloseTargetViewA0S.A00 = f7;
            chatHeadCloseTargetViewA0S.A01 = f8;
            if (chatHeadCloseTargetViewA0S.A03 == null) {
                SettableFuture settableFutureA0f = C18N.A0f();
                chatHeadCloseTargetViewA0S.A03 = settableFutureA0f;
                C59394Tnb.A01(settableFutureA0f, fbUserSession, chatHeadCloseTargetViewA0S, 0);
                chatHeadCloseTargetViewA0S.A0E.A04();
                if (ChatHeadCloseTargetView.A03(chatHeadCloseTargetViewA0S)) {
                    chatHeadCloseTargetViewA0S.A03.set(null);
                }
            }
        }
        if (c56319S0n.A1g) {
            int iMax = Math.max(0, AbstractC50863Ofy.A07(c56319S0n.A19.A04.size(), 1, c56319S0n.A0P.Ast(f5, f6)));
            if (iMax != this.A00) {
                ThreadKey threadKey = egsA01.A03;
                C56320S0o c56320S0o = c56319S0n.A19;
                if (c56320S0o.A02(threadKey) != iMax) {
                    c56320S0o.A09(threadKey, iMax);
                    c56319S0n.A1A.A09(threadKey, iMax);
                    C56319S0n.A09(c56319S0n);
                }
                this.A00 = iMax;
                if (zA13) {
                    C0CO.A02(c56319S0n.A1M);
                    PointF pointFB362 = (c56319S0n.A1g ? c56319S0n.A0P : c56319S0n.A1D).B36(c56319S0n.A19.A02(c56319S0n.A1M.A03));
                    BubbleView bubbleView2 = c56319S0n.A0S;
                    C0CO.A02(bubbleView2);
                    C36748Hcc c36748Hcc2 = ((AbstractC56627SMd) c56319S0n.A1M).A00;
                    float f9 = -pointFB362.x;
                    float f10 = -pointFB362.y;
                    if (bubbleView2.A0H) {
                        bubbleView2.A09.A05(c36748Hcc2, f9, f10);
                    }
                }
            }
        }
        boolean zA0W = chatHeadCloseTargetViewA0S.A0W(f7, f8);
        C113475Ty c113475Ty = this.A06;
        if (zA0W) {
            c113475Ty.A09(this.A09);
            d = 1.0d;
        } else {
            c113475Ty.A09(this.A08);
            d = 0.0d;
        }
        c113475Ty.A07(d);
        A00(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e1  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        String str;
        EGS egsA01 = A01();
        C0CO.A02(egsA01);
        ThreadKey threadKey = egsA01.A03;
        if (threadKey != null) {
            C56319S0n c56319S0n = this.A0A;
            int i = C56319S0n.A1m;
            AbstractC56224RyX.A0p((C1SJ) c56319S0n.A0n.get(), c56319S0n.A0L, c56319S0n, "tap_chat_head");
            String strA00 = c56319S0n.A1g ? "chathead_click_expended" : AbstractC93724aA.A00(1019);
            A01();
            if (A01() != null) {
                boolean z = A01().A0B;
                Boolean boolValueOf = Boolean.valueOf(z);
                Long l = A01().A09;
                if (!C56319S0n.A13(c56319S0n, threadKey)) {
                    if (!c56319S0n.A1g) {
                        MessagingPerformanceLogger messagingPerformanceLogger = c56319S0n.A0z;
                        String strA0z = threadKey.A0z();
                        C24750yX.A0G(strA0z, 0);
                        MessagingPerformanceLogger.A0J(messagingPerformanceLogger, strA0z, "chat_heads");
                        C1NX c1nx = c56319S0n.A10;
                        String strA0z2 = threadKey.A0z();
                        synchronized (c1nx) {
                            C24750yX.A0G(strA0z2, 0);
                        }
                    }
                    EGS egsA04 = c56319S0n.A19.A04(threadKey);
                    long j = egsA04 != null ? egsA04.A01 : -1L;
                    if (ThreadKey.A0q(threadKey)) {
                        C113665Uw c113665Uw = c56319S0n.A12;
                        ConcurrentMap concurrentMap = c113665Uw.A09;
                        if (concurrentMap.isEmpty() || !concurrentMap.containsKey(threadKey.toString())) {
                            C56319S0n.A0n(c56319S0n, threadKey, c56319S0n.A1g ? "switch" : "expand");
                            boolean z2 = c56319S0n.A1g;
                            C139736gO c139736gOA0Y = AbstractC56224RyX.A0Y(c56319S0n);
                            FbUserSession fbUserSession = c56319S0n.A0L;
                            C24750yX.A0G(fbUserSession, 0);
                            if (z2) {
                                C24750yX.A0G(threadKey, 1);
                                str = "CHAT_HEAD_SWITCH_EVENT";
                            } else {
                                C24750yX.A0G(threadKey, 1);
                                str = "CHAT_HEAD_EXPAND_EVENT";
                            }
                            C139736gO.A04(fbUserSession, c139736gOA0Y, threadKey, str);
                            C5PQ c5pq = c56319S0n.A1N;
                            if (ECG.A1a(C1CO.A08(), 36323629344182632L) && AbstractC56224RyX.A1S()) {
                                C5PQ.A01(c5pq);
                                C186048pM.A02(EnumC186058pN.THREAD, threadKey, 7);
                            }
                            C56319S0n.A0m(c56319S0n, threadKey, EnumC28021Bz.A0Y, l, strA00, j, boolValueOf.booleanValue());
                        } else {
                            ThreadKey threadKey2 = (ThreadKey) concurrentMap.get(threadKey.toString());
                            C34234GDz c34234GDz = (C34234GDz) C28231Dh.A01(c56319S0n.A0E, 100213);
                            C56319S0n.A0n(c56319S0n, threadKey2, "auto_redirection");
                            FbUserSession fbUserSession2 = c56319S0n.A0L;
                            AbstractC93754aD.A1N(fbUserSession2, threadKey2, 1);
                            ((C1CI) C273418w.A0D(c34234GDz.A06)).A06(new RunnableC59728TwP(fbUserSession2, c34234GDz, threadKey2, threadKey, strA00));
                            String string = threadKey.toString();
                            String string2 = threadKey2.toString();
                            c113665Uw.A09.remove(string);
                            c113665Uw.A08.remove(string2);
                        }
                    }
                } else if (c56319S0n.A1g) {
                    c56319S0n.A17(strA00);
                } else {
                    C56319S0n.A0i(c56319S0n, null);
                }
            }
        }
        C56319S0n c56319S0n2 = this.A0A;
        int i2 = C56319S0n.A1m;
        AbstractC56224RyX.A0S(c56319S0n2).A0U();
        return true;
    }
}
