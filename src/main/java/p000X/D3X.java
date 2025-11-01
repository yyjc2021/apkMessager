package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.plugins.channeljoining.bottomsheetsubtitle.ChatDescriptionBottomSheetSubtitle;
import com.facebook.messaging.communitymessaging.plugins.events.joiningbottomsheetsubtitle.EventsJoiningBottomSheetSubtitle;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D3X {
    public int A00;
    public Context A01;
    public C4H2 A02;
    public ChatDescriptionBottomSheetSubtitle A03;
    public EventsJoiningBottomSheetSubtitle A04;
    public ThreadSummary A05;
    public C1YE A06;
    public List A07;
    public Object A08;
    public Object A09;

    public static boolean A00(D3X d3x) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (d3x.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = d3x.A06;
            c1ye.A02("messaging.communitymessaging.channeljoining.bottomsheetsubtitle.ChatDescriptionBottomSheetSubtitle");
            try {
                try {
                    C4H2 c4h2 = d3x.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channeljoining.CommunitymessagingChanneljoiningKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = CQO.A00;
                        if (i2 != i || (bool = CQO.A01) == null) {
                            if (CQO.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.channeljoining.CommunitymessagingChanneljoiningKillSwitch");
                                try {
                                    try {
                                        CQO.A01 = true;
                                        CQO.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = CQO.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = d3x.A05;
                        C24750yX.A0G(threadSummary, 1);
                        ChatDescriptionBottomSheetSubtitle chatDescriptionBottomSheetSubtitle = new ChatDescriptionBottomSheetSubtitle();
                        chatDescriptionBottomSheetSubtitle.A00 = threadSummary;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        d3x.A03 = chatDescriptionBottomSheetSubtitle;
                        d3x.A08 = C1Y5.A02;
                    } else {
                        d3x.A08 = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    d3x.A08 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return d3x.A08 != C1Y5.A03;
    }

    public static boolean A01(D3X d3x) {
        boolean zA00;
        Boolean bool;
        List list;
        Boolean boolBZU;
        if (d3x.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = d3x.A06;
            String strA00 = AbstractC93724aA.A00(135);
            c1ye.A02("messaging.communitymessaging.events.joiningbottomsheetsubtitle.EventsJoiningBottomSheetSubtitle");
            try {
                try {
                    C4H2 c4h2 = d3x.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C5TA.A00 != i || (bool = C5TA.A01) == null) ? C5TA.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (!zA00 || (list = d3x.A07) == null || list.isEmpty()) {
                        d3x.A09 = C1Y5.A03;
                    } else {
                        Context context = d3x.A01;
                        C24750yX.A0G(context, 1);
                        EventsJoiningBottomSheetSubtitle eventsJoiningBottomSheetSubtitle = new EventsJoiningBottomSheetSubtitle();
                        eventsJoiningBottomSheetSubtitle.A00 = context;
                        eventsJoiningBottomSheetSubtitle.A01 = list;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        d3x.A04 = eventsJoiningBottomSheetSubtitle;
                        d3x.A09 = C1Y5.A02;
                    }
                } catch (Exception e) {
                    d3x.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return d3x.A09 != C1Y5.A03;
    }
}
