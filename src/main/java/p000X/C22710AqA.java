package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import com.facebook.messaging.highlightstab.model.HighlightsReplyMessageContent;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AqA */
/* loaded from: classes6.dex */
public final class C22710AqA {
    public static final Set A0A = AbstractC23750vr.A07(EnumC81693qi.A1f, EnumC81693qi.A0w, EnumC81693qi.A1n, EnumC81693qi.A0I);
    public WeakReference A00;
    public boolean A01;
    public long A02;
    public String A03;
    public final Context A05;
    public final FbUserSession A06;
    public final C273418w A09 = C273518x.A00(83096);
    public boolean A04 = true;
    public final C273418w A08 = AbstractC165607oQ.A0P();
    public final C273418w A07 = C273318u.A00(69108);

    public C22710AqA() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A05 = contextA0H;
        this.A06 = AbstractC22362AkN.A0B(contextA0H);
    }

    @NeverInline
    public static final long A00(C22710AqA c22710AqA) {
        if (c22710AqA.A02 == 0) {
            return 0L;
        }
        return TimeUnit.MILLISECONDS.toMillis(C273418w.A01(c22710AqA.A08) - c22710AqA.A02);
    }

    public static final void A01(C56332fO c56332fO, CO4 co4, EnumC26013CNn enumC26013CNn, HighlightsFeedContent highlightsFeedContent, String str) {
        B20 b20 = new B20();
        b20.A01(co4, "target");
        b20.A01(enumC26013CNn, "composer_send_type");
        AbstractC165607oQ.A1I(b20, "action_result", 0);
        if (str != null) {
            b20.A09("extra_ids", C18O.A0x("EMOJI_UNICODE", str));
        }
        if (highlightsFeedContent != null) {
            int i = highlightsFeedContent.A01;
            if (i == CLU.A03.value) {
                b20.A09("extra_ids", C18O.A0x("DAYS_SINCE_BIRTHDAY", String.valueOf(C18P.A0A(highlightsFeedContent.A0o))));
            }
            if (i == CLU.A0F.value) {
                b20.A09("extra_ids", C18O.A0x("NOTE_ID", highlightsFeedContent.A0O));
            }
        }
        c56332fO.A09(b20, "action_info");
    }

    public static final void A02(C56332fO c56332fO, CO2 co2, Integer num, Integer num2, String str) {
        int iIntValue;
        int iIntValue2;
        B22 b22 = new B22();
        B21 b21 = new B21();
        if (str != null) {
            b21.A07("item_id", str);
        }
        b22.A02(b21, "ids");
        AbstractC22352AkD.A1A(co2, b22);
        if (num != null && (iIntValue2 = num.intValue()) != -1) {
            AbstractC22358AkJ.A17(b22, iIntValue2);
        }
        if (num2 != null && (iIntValue = num2.intValue()) != -1) {
            AbstractC22359AkK.A1F(b22, iIntValue);
        }
        c56332fO.A09(b22, "item_container");
    }

    public static final void A03(C56332fO c56332fO, HighlightsAttachmentContent highlightsAttachmentContent, HighlightsFeedContent highlightsFeedContent) {
        AnonymousClass088 anonymousClass088;
        CLM clmA00;
        AbstractC09640Lv b22 = new B22();
        AbstractC09640Lv b21 = new B21();
        b21.A06("thread_id", highlightsFeedContent.A0L);
        b21.A07("message_id", highlightsFeedContent.A0V);
        b21.A06("group_id", highlightsFeedContent.A0G);
        b21.A07("item_id", highlightsFeedContent.A0O);
        b21.A07("media_id", highlightsFeedContent.A0S);
        b22.A02(b21, "ids");
        int i = highlightsFeedContent.A01;
        CLU cluA01 = AbstractC27691D0a.A01(Integer.valueOf(i));
        AbstractC22352AkD.A1A(cluA01 != null ? AbstractC26420CdB.A00(cluA01) : null, b22);
        HashMap mapA0w = AnonymousClass001.A0w();
        for (HighlightsReactionContent highlightsReactionContent : highlightsFeedContent.A0m) {
            long j = highlightsReactionContent.A01;
            if (j != 0) {
                mapA0w.put(highlightsReactionContent.A03, Long.valueOf(j));
            }
        }
        b22.A09("emoji_map", mapA0w);
        HashMap mapA0w2 = AnonymousClass001.A0w();
        for (HighlightsReplyMessageContent highlightsReplyMessageContent : highlightsFeedContent.A0n) {
            mapA0w2.put(String.valueOf(highlightsReplyMessageContent.A00), String.valueOf(highlightsReplyMessageContent.A0M));
        }
        b22.A09("reply_ids", mapA0w2);
        if (highlightsAttachmentContent != null) {
            Integer num = highlightsAttachmentContent.A03;
            if (num != null && (clmA00 = AbstractC26421CdC.A00(num)) != null) {
                int iOrdinal = clmA00.ordinal();
                if (iOrdinal == 0) {
                    anonymousClass088 = EnumC26008CNi.PHOTO;
                } else if (iOrdinal == 1) {
                    anonymousClass088 = EnumC26008CNi.VIDEO;
                } else if (iOrdinal == 2 || iOrdinal == 3) {
                    anonymousClass088 = EnumC26008CNi.BLUE_POST;
                }
                b22.A01(anonymousClass088, "media_type");
            }
        } else if (i == CLU.A05.value && highlightsFeedContent.A0g.isEmpty()) {
            anonymousClass088 = EnumC26008CNi.TEXT_ONLY;
            b22.A01(anonymousClass088, "media_type");
        }
        int i2 = highlightsFeedContent.A00;
        if (Integer.valueOf(i2).intValue() != -1) {
            Long lA0l = C18N.A0l(i2);
            b22.A06("absolute_position", lA0l);
            b22.A06("relative_position", lA0l);
        }
        c56332fO.A09(b22, "item_container");
        String str = highlightsFeedContent.A0a;
        if (str != null) {
            AbstractC09640Lv b23 = new B23();
            b23.A07("ranking_service_id", "messenger_highlights_tab_feed");
            b23.A07(TraceFieldType.RequestID, str);
            b23.A04("score", highlightsFeedContent.A04);
            c56332fO.A09(b23, "item_ranking_info");
        }
    }

    public static final void A04(C56332fO c56332fO, HighlightsFeedContent highlightsFeedContent, C23908BQl c23908BQl, int i, int i2, long j) {
        B25 b25 = new B25();
        if (i != -1) {
            b25.A06("visible_percentage", C18N.A0l(i));
        }
        if (i2 != -1) {
            b25.A06("coverage_percentage", C18N.A0l(i2));
        }
        long j2 = c23908BQl.A08;
        if (j2 != -1) {
            b25.A06("event_timestamp", Long.valueOf(j2));
        }
        if (j != -1) {
            b25.A06("impression_duration_ms", Long.valueOf(j));
        }
        if (highlightsFeedContent != null) {
            b25.A03("seen", highlightsFeedContent.A02);
        }
        c56332fO.A09(b25, "vpv_info");
    }

    public static final void A05(C56332fO c56332fO, Integer num, String str, int i, int i2, boolean z) {
        B22 b22 = new B22();
        B21 b21 = new B21();
        b21.A07("story_id", str);
        b22.A02(b21, "ids");
        AbstractC22352AkD.A1A(z ? CO2.A01 : CO2.A0K, b22);
        AbstractC22358AkJ.A17(b22, i);
        AbstractC22359AkK.A1F(b22, i2);
        if (num != null) {
            b22.A06(AbstractC36434HSp.A00(53), C18O.A0b(num));
        }
        c56332fO.A09(b22, "item_container");
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r10v0 X.AqA) */
    public static final synchronized void A06(CO4 co4, EnumC26013CNn enumC26013CNn, C22710AqA c22710AqA, HighlightsAttachmentContent highlightsAttachmentContent, HighlightsFeedContent highlightsFeedContent) {
        synchronized (c22710AqA) {
            C24750yX.A0G(highlightsFeedContent, 0);
            if (c22710AqA.A0A() && (co4 == CO4.A01 || co4 == CO4.A0A)) {
                c22710AqA.A04 = false;
            }
            if (A0B(highlightsFeedContent.A01) || !A0C(highlightsFeedContent) || (co4 != CO4.A01 && co4 != CO4.A09 && co4 != CO4.A0E && co4 != CO4.A0C && co4 != CO4.A0F && co4 != CO4.A03 && co4 != CO4.A02 && co4 != CO4.A05 && co4 != CO4.A04 && co4 != CO4.A06 && co4 != CO4.A0G)) {
                AbstractC93754aD.A14(c22710AqA.A05);
                A07(c22710AqA, new C22419AlJ(16, c22710AqA, enumC26013CNn, highlightsAttachmentContent, highlightsFeedContent, co4), 1);
            }
        }
    }

    @NeverInline
    public static final void A07(C22710AqA c22710AqA, Function1 function1, int i) {
        c22710AqA.A09(C22383Akj.A0B(function1, c22710AqA, 21), 1, 0, i);
    }

    public static final void A08(C22710AqA c22710AqA, Function1 function1, int i, int i2, long j) {
        c22710AqA.A09(new C29705Dwy(j, function1, 6), 0, i, i2);
    }

    private final void A09(Function1 function1, int i, int i2, int i3) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "messenger_surface_events"), HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        if (C0JZ.A00(c56332fO)) {
            String str = this.A03;
            if (str != null) {
                C0CQ.A02(str, 10);
            }
            AbstractC22363AkO.A19(c56332fO, "event", i);
            AbstractC22363AkO.A19(c56332fO, "surface", i2);
            AbstractC22363AkO.A19(c56332fO, "unit_type", i3);
            String str2 = this.A03;
            if (str2 != null) {
                c56332fO.A0C("msgr_surface_events_session_id", str2);
            }
            ((C0K7) function1.invoke(c56332fO)).Beo();
        }
    }

    private final synchronized boolean A0A() {
        return AnonymousClass001.A1S(this.A03);
    }

    @NeverInline
    public static final boolean A0B(int i) {
        return i == CLU.A0N.value || i == CLU.A0A.value;
    }

    @NeverInline
    public static final boolean A0C(HighlightsFeedContent highlightsFeedContent) {
        Long l = highlightsFeedContent.A0C;
        return (l == null || ((int) (l.longValue() & (1 << 1))) == 0) ? false : true;
    }

    @NeverInline
    public final synchronized void A0D() {
        A08(this, new C22370AkW(this, 36), 0, 1, A00(this));
    }

    public final synchronized void A0E() {
        C26816Ck1 c26816Ck1;
        FriendsTabFragment friendsTabFragment;
        CVR cvr;
        if (!A0A()) {
            C27138CpU c27138CpU = (C27138CpU) C273418w.A0D(this.A09);
            if (!c27138CpU.A01.getAndSet(true)) {
                C273418w.A0C(c27138CpU.A00).markerStart(91372371);
            }
            this.A03 = C18O.A0e();
            this.A02 = C273418w.A01(this.A08);
            WeakReference weakReference = this.A00;
            if (weakReference != null && (c26816Ck1 = (C26816Ck1) weakReference.get()) != null && (cvr = (friendsTabFragment = c26816Ck1.A00).A0R) != null) {
                cvr.A05.A01();
                friendsTabFragment.A0R.A03.A02();
            }
        }
    }

    public final synchronized void A0F(long j) {
        C26816Ck1 c26816Ck1;
        FriendsTabFragment friendsTabFragment;
        CVR cvr;
        if (A0A()) {
            if (this.A01) {
                A08(this, new C22370AkW(this, 35), 0, 1, A00(this));
                this.A01 = false;
            }
            WeakReference weakReference = this.A00;
            if (weakReference != null && (c26816Ck1 = (C26816Ck1) weakReference.get()) != null && (cvr = (friendsTabFragment = c26816Ck1.A00).A0R) != null) {
                cvr.A03.A05(Long.valueOf(C273418w.A01(cvr.A02) - j));
                friendsTabFragment.A0R.A05.A02();
            }
            if (this.A04) {
                this.A03 = null;
                C27138CpU c27138CpU = (C27138CpU) C273418w.A0D(this.A09);
                if (c27138CpU.A01.getAndSet(false)) {
                    C273418w.A0C(c27138CpU.A00).markerEnd(91372371, (short) 2);
                }
            } else {
                this.A04 = true;
            }
        }
    }

    public final synchronized void A0G(CO4 co4, CO2 co2) {
        A07(this, new C22549AnT(14, co4, co2, this), 22);
    }

    public final synchronized void A0H(HighlightsFeedContent highlightsFeedContent, String str) {
        C24750yX.A0G(highlightsFeedContent, 0);
        if (A0B(highlightsFeedContent.A01) || !A0C(highlightsFeedContent)) {
            AbstractC93754aD.A14(this.A05);
            A07(this, new HK8(highlightsFeedContent, this, str, 6), 1);
        }
    }
}
