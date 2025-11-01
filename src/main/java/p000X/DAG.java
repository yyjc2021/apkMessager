package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.chatsuggestion.channeleditingcontent.ChatSuggestionContentImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.onestepcreation.channeleditingcontent.OneStepCreationContentImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.templatecreation.channeleditingcontent.TemplateCreationContentImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.twostepcreation.channeleditingcontent.TwoStepCreationContentImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelediting.channeleditingcontent.ChannelEditingContentImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DAG {
    public Context A00;
    public C4H2 A01;
    public ChatSuggestionContentImplementation A02;
    public OneStepCreationContentImplementation A03;
    public TemplateCreationContentImplementation A04;
    public TwoStepCreationContentImplementation A05;
    public ChannelEditingContentImplementation A06;
    public C1YE A07;
    public boolean A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;

    public static boolean A00(DAG dag) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (dag.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = dag.A07;
            c1ye.A02("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingcontent.ChatSuggestionContentImplementation");
            try {
                try {
                    C4H2 c4h2 = dag.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.CommunitymessagingChannelcreationChatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26677Chl.A00 != i || (bool = AbstractC26677Chl.A01) == null) ? AbstractC26677Chl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = dag.A00;
                        C24750yX.A0G(context, 1);
                        ChatSuggestionContentImplementation chatSuggestionContentImplementation = new ChatSuggestionContentImplementation();
                        chatSuggestionContentImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        dag.A02 = chatSuggestionContentImplementation;
                        dag.A09 = C1Y5.A02;
                    } else {
                        dag.A09 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    dag.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return dag.A09 != C1Y5.A03;
    }

    public static boolean A01(DAG dag) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (dag.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = dag.A07;
            c1ye.A02("messaging.communitymessaging.channelcreation.chat.onestepcreation.channeleditingcontent.OneStepCreationContentImplementation");
            try {
                try {
                    C4H2 c4h2 = dag.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.CommunitymessagingChannelcreationChatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26677Chl.A00 != i || (bool = AbstractC26677Chl.A01) == null) ? AbstractC26677Chl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = dag.A00;
                        C24750yX.A0G(context, 1);
                        OneStepCreationContentImplementation oneStepCreationContentImplementation = new OneStepCreationContentImplementation();
                        oneStepCreationContentImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        dag.A03 = oneStepCreationContentImplementation;
                        dag.A0A = C1Y5.A02;
                    } else {
                        dag.A0A = C1Y5.A03;
                    }
                } catch (Exception e) {
                    dag.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return dag.A0A != C1Y5.A03;
    }

    public static boolean A02(DAG dag) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (dag.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = dag.A07;
            c1ye.A02("messaging.communitymessaging.channelcreation.chat.templatecreation.channeleditingcontent.TemplateCreationContentImplementation");
            try {
                try {
                    C4H2 c4h2 = dag.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.CommunitymessagingChannelcreationChatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26677Chl.A00 != i || (bool = AbstractC26677Chl.A01) == null) ? AbstractC26677Chl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = dag.A00;
                        C24750yX.A0G(context, 1);
                        TemplateCreationContentImplementation templateCreationContentImplementation = new TemplateCreationContentImplementation();
                        templateCreationContentImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        dag.A04 = templateCreationContentImplementation;
                        dag.A0B = C1Y5.A02;
                    } else {
                        dag.A0B = C1Y5.A03;
                    }
                } catch (Exception e) {
                    dag.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return dag.A0B != C1Y5.A03;
    }

    public static boolean A03(DAG dag) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (dag.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = dag.A07;
            c1ye.A02("messaging.communitymessaging.channelcreation.chat.twostepcreation.channeleditingcontent.TwoStepCreationContentImplementation");
            try {
                try {
                    C4H2 c4h2 = dag.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.CommunitymessagingChannelcreationChatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26677Chl.A00 != i || (bool = AbstractC26677Chl.A01) == null) ? AbstractC26677Chl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = dag.A00;
                        C24750yX.A0G(context, 1);
                        TwoStepCreationContentImplementation twoStepCreationContentImplementation = new TwoStepCreationContentImplementation();
                        twoStepCreationContentImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        dag.A05 = twoStepCreationContentImplementation;
                        dag.A0C = C1Y5.A02;
                    } else {
                        dag.A0C = C1Y5.A03;
                    }
                } catch (Exception e) {
                    dag.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return dag.A0C != C1Y5.A03;
    }

    public static boolean A04(DAG dag) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (dag.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = dag.A07;
            c1ye.A02("messaging.communitymessaging.channelediting.channeleditingcontent.ChannelEditingContentImplementation");
            try {
                try {
                    C4H2 c4h2 = dag.A01;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelediting.CommunitymessagingChanneleditingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26678Chm.A00 != i || (bool = AbstractC26678Chm.A01) == null) ? AbstractC26678Chm.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = dag.A00;
                        boolean z = dag.A08;
                        C24750yX.A0G(context, 1);
                        ChannelEditingContentImplementation channelEditingContentImplementation = new ChannelEditingContentImplementation();
                        channelEditingContentImplementation.A00 = context;
                        channelEditingContentImplementation.A01 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        dag.A06 = channelEditingContentImplementation;
                        dag.A0D = C1Y5.A02;
                    } else {
                        dag.A0D = C1Y5.A03;
                    }
                } catch (Exception e) {
                    dag.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return dag.A0D != C1Y5.A03;
    }
}
