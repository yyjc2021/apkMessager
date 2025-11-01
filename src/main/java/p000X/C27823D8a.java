package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelediting.channeleditingoperation.ChatChannelEditingImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.D8a, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27823D8a {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C4H2 A03;
    public ChatChannelCreationImplementation A04;
    public ChatChannelSuggestionImplementation A05;
    public ChatChannelEditingImplementation A06;
    public E9M A07;
    public C1YE A08;
    public boolean A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;

    public static boolean A00(C27823D8a c27823D8a) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27823D8a.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27823D8a.A08;
            c1ye.A02("messaging.communitymessaging.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation");
            try {
                try {
                    C4H2 c4h2 = c27823D8a.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.CommunitymessagingChannelcreationChatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26677Chl.A00 != i || (bool = AbstractC26677Chl.A01) == null) ? AbstractC26677Chl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c27823D8a.A00;
                        E9M e9m = c27823D8a.A07;
                        LifecycleOwner lifecycleOwner = c27823D8a.A01;
                        boolean z = c27823D8a.A09;
                        FbUserSession fbUserSession = c27823D8a.A02;
                        AbstractC93764aE.A0j(1, context, e9m, lifecycleOwner);
                        C24750yX.A0G(fbUserSession, 5);
                        ChatChannelCreationImplementation chatChannelCreationImplementation = new ChatChannelCreationImplementation();
                        chatChannelCreationImplementation.A00 = context;
                        chatChannelCreationImplementation.A05 = e9m;
                        chatChannelCreationImplementation.A01 = lifecycleOwner;
                        chatChannelCreationImplementation.A06 = z;
                        chatChannelCreationImplementation.A02 = fbUserSession;
                        chatChannelCreationImplementation.A04 = C273518x.A00(147651);
                        chatChannelCreationImplementation.A03 = C273518x.A00(82551);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27823D8a.A04 = chatChannelCreationImplementation;
                        c27823D8a.A0A = C1Y5.A02;
                    } else {
                        c27823D8a.A0A = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c27823D8a.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27823D8a.A0A != C1Y5.A03;
    }

    public static boolean A01(C27823D8a c27823D8a) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27823D8a.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27823D8a.A08;
            c1ye.A02("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation");
            try {
                try {
                    C4H2 c4h2 = c27823D8a.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.CommunitymessagingChannelcreationChatKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26677Chl.A00 != i || (bool = AbstractC26677Chl.A01) == null) ? AbstractC26677Chl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c27823D8a.A00;
                        E9M e9m = c27823D8a.A07;
                        LifecycleOwner lifecycleOwner = c27823D8a.A01;
                        FbUserSession fbUserSession = c27823D8a.A02;
                        C18Q.A0J(1, context, e9m, lifecycleOwner, fbUserSession);
                        ChatChannelSuggestionImplementation chatChannelSuggestionImplementation = new ChatChannelSuggestionImplementation();
                        chatChannelSuggestionImplementation.A00 = context;
                        chatChannelSuggestionImplementation.A03 = e9m;
                        chatChannelSuggestionImplementation.A01 = lifecycleOwner;
                        chatChannelSuggestionImplementation.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27823D8a.A05 = chatChannelSuggestionImplementation;
                        c27823D8a.A0B = C1Y5.A02;
                    } else {
                        c27823D8a.A0B = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c27823D8a.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27823D8a.A0B != C1Y5.A03;
    }

    public static boolean A02(C27823D8a c27823D8a) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (c27823D8a.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c27823D8a.A08;
            c1ye.A02("messaging.communitymessaging.channelediting.channeleditingoperation.ChatChannelEditingImplementation");
            try {
                try {
                    C4H2 c4h2 = c27823D8a.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelediting.CommunitymessagingChanneleditingKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC26678Chm.A00 != i || (bool = AbstractC26678Chm.A01) == null) ? AbstractC26678Chm.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = c27823D8a.A00;
                        E9M e9m = c27823D8a.A07;
                        LifecycleOwner lifecycleOwner = c27823D8a.A01;
                        FbUserSession fbUserSession = c27823D8a.A02;
                        C18Q.A0J(1, context, e9m, lifecycleOwner, fbUserSession);
                        ChatChannelEditingImplementation chatChannelEditingImplementation = new ChatChannelEditingImplementation();
                        chatChannelEditingImplementation.A00 = context;
                        chatChannelEditingImplementation.A03 = e9m;
                        chatChannelEditingImplementation.A01 = lifecycleOwner;
                        chatChannelEditingImplementation.A02 = fbUserSession;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c27823D8a.A06 = chatChannelEditingImplementation;
                        c27823D8a.A0C = C1Y5.A02;
                    } else {
                        c27823D8a.A0C = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c27823D8a.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c27823D8a.A0C != C1Y5.A03;
    }
}
