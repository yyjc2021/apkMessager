package p000X;

import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.communitymessaging.threadfull.model.ThreadFullnessState;
import com.facebook.messaging.events.model.EventData;
import com.facebook.messaging.games.pushnotification.model.GamesPushNotificationSettings;
import com.facebook.messaging.model.business.MessageSuggestedReply;
import com.facebook.messaging.model.messages.MessageDraft;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MontageThreadPreview;
import com.facebook.messaging.model.threads.NewFriendBumpThreadData;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ProfessionalMetadata;
import com.facebook.messaging.model.threads.RelatedPageThreadData;
import com.facebook.messaging.model.threads.ThreadBookingRequests;
import com.facebook.messaging.model.threads.ThreadConnectivityData;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadMediaPreview;
import com.facebook.messaging.model.threads.ThreadRtcCallInfoData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.threadview.notificationbanner.model.animated.AnimatedThreadActivityBannerDataModel;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.collect.RegularImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.2MQ */
/* loaded from: classes2.dex */
public final class C2MQ {
    public static volatile C5SZ A2d;
    public static volatile C68953Dt A2e;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public long A0N;
    public long A0O;
    public Uri A0P;
    public Uri A0Q;
    public Uri A0R;
    public Uri A0S;
    public C2MO A0T;
    public EnumC52332Tp A0U;
    public TriState A0V;
    public CallToAction A0W;
    public CallToAction A0X;
    public ThreadFullnessState A0Y;
    public EventData A0Z;
    public GamesPushNotificationSettings A0a;
    public MessageSuggestedReply A0b;
    public EnumC28011By A0c;
    public MessageDraft A0d;
    public ParticipantInfo A0e;
    public ThreadKey A0f;
    public ThreadKey A0g;
    public ThreadKey A0h;
    public ThreadKey A0i;
    public AdsConversionsQPData A0j;
    public GroupThreadData A0k;
    public MarketplaceThreadData A0l;
    public MontageThreadPreview A0m;
    public NewFriendBumpThreadData A0n;
    public NotificationSetting A0o;
    public NotificationSetting A0p;
    public C2U3 A0q;
    public ProfessionalMetadata A0r;
    public RelatedPageThreadData A0s;
    public ThreadBookingRequests A0t;
    public ThreadConnectivityData A0u;
    public ThreadCustomization A0v;
    public ThreadMediaPreview A0w;
    public ThreadRtcCallInfoData A0x;
    public EnumC50882Mq A0y;
    public AdContextData A0z;

    @Deprecated
    public MontageBucketPreview A10;
    public C2MT A11;
    public AnimatedThreadActivityBannerDataModel A12;
    public Capabilities A13;
    public HeterogeneousMap A14;
    public CompositeThreadThemeInfo A15;
    public ImmutableList A16;
    public ImmutableList A17;
    public ImmutableList A18;
    public ImmutableList A19;
    public ImmutableList A1A;
    public ImmutableList A1B;
    public ImmutableList A1C;
    public ImmutableList A1D;
    public ImmutableList A1E;
    public ImmutableList A1F;
    public ImmutableList A1G;
    public ImmutableList A1H;
    public ImmutableMap A1I;
    public ImmutableMap A1J;
    public ImmutableSet A1K;
    public Boolean A1L;
    public Boolean A1M;
    public Integer A1N;
    public Integer A1O;
    public Integer A1P;
    public Integer A1Q;
    public Integer A1R;
    public Integer A1S;
    public Integer A1T;
    public Integer A1U;
    public Long A1V;
    public Long A1W;
    public Long A1X;
    public Long A1Y;
    public Long A1Z;
    public Long A1a;
    public Long A1b;
    public Long A1c;
    public Long A1d;
    public Long A1e;
    public String A1f;
    public String A1g;
    public String A1h;
    public String A1i;
    public String A1j;
    public String A1k;
    public String A1l;
    public String A1m;
    public String A1n;
    public String A1o;
    public String A1p;
    public String A1q;
    public String A1r;
    public String A1s;
    public String A1t;
    public String A1u;
    public String A1v;
    public String A1w;
    public String A1x;
    public String A1y;
    public String A1z;
    public String A20;
    public String A21;
    public String A22;
    public String A23;
    public String A24;
    public String A25;
    public String A26;
    public Set A27;
    public boolean A28;
    public boolean A29;
    public boolean A2A;
    public boolean A2B;
    public boolean A2C;

    @Deprecated
    public boolean A2D;
    public boolean A2E;
    public boolean A2F;
    public boolean A2G;
    public boolean A2H;
    public boolean A2I;
    public boolean A2J;
    public boolean A2K;
    public boolean A2L;
    public boolean A2M;
    public boolean A2N;
    public boolean A2O;
    public boolean A2P;
    public boolean A2Q;
    public boolean A2R;
    public boolean A2S;
    public boolean A2T;
    public boolean A2U;
    public boolean A2V;
    public boolean A2W;
    public boolean A2X;
    public boolean A2Y;
    public boolean A2Z;
    public boolean A2a;
    public boolean A2b;
    public boolean A2c;

    /* JADX WARN: Multi-variable type inference failed */
    public C2MQ(InterfaceC89344Er interfaceC89344Er) {
        this.A27 = new HashSet();
        C2N6.A06(interfaceC89344Er);
        if (interfaceC89344Er instanceof ThreadSummary) {
            ThreadSummary threadSummary = (ThreadSummary) interfaceC89344Er;
            this.A04 = threadSummary.A04;
            this.A1V = threadSummary.A1V;
            this.A1f = threadSummary.A1f;
            this.A0z = threadSummary.A0z;
            this.A1g = threadSummary.A1g;
            this.A1h = threadSummary.A1h;
            this.A1i = threadSummary.A1i;
            this.A0j = threadSummary.A0j;
            this.A16 = threadSummary.A16;
            this.A1W = threadSummary.A1W;
            this.A28 = threadSummary.A28;
            this.A1X = threadSummary.A1X;
            this.A12 = threadSummary.A12;
            this.A05 = threadSummary.A05;
            this.A01 = threadSummary.A01;
            this.A0P = threadSummary.A0P;
            this.A17 = threadSummary.A17;
            this.A0o = threadSummary.A0o;
            this.A29 = threadSummary.A29;
            this.A0T = threadSummary.A0T;
            this.A13 = threadSummary.A13;
            this.A1N = threadSummary.A1N;
            this.A1K = threadSummary.A1K;
            this.A18 = threadSummary.A18;
            this.A06 = threadSummary.A06;
            this.A1j = threadSummary.A1j;
            this.A0Q = threadSummary.A0Q;
            this.A07 = threadSummary.A07;
            this.A15 = threadSummary.A15;
            this.A1Y = threadSummary.A1Y;
            this.A1k = threadSummary.A1k;
            this.A1Z = threadSummary.A1Z;
            this.A1a = threadSummary.A1a;
            this.A2A = threadSummary.A2A;
            this.A1l = threadSummary.A1l;
            this.A0d = threadSummary.A0d;
            this.A1O = threadSummary.A1O;
            this.A0Z = threadSummary.A0Z;
            this.A0c = threadSummary.A0c;
            this.A0a = threadSummary.A0a;
            this.A00 = threadSummary.A00;
            this.A1P = threadSummary.A1P;
            this.A0k = threadSummary.A0k;
            this.A0U = threadSummary.A0U;
            this.A2B = threadSummary.A2B;
            this.A2C = threadSummary.A2C;
            this.A2D = threadSummary.A2D;
            this.A2E = threadSummary.A2E;
            this.A2F = threadSummary.A2F;
            this.A2G = threadSummary.A2G;
            this.A2H = threadSummary.A2H;
            this.A2I = threadSummary.A2I;
            this.A2J = threadSummary.A2J;
            this.A2K = threadSummary.A2K;
            this.A2L = threadSummary.A2L;
            this.A2M = threadSummary.A2M;
            this.A2N = threadSummary.A2N;
            this.A2O = threadSummary.A2O;
            this.A2P = threadSummary.A2P;
            this.A1L = threadSummary.A1L;
            this.A2Q = threadSummary.A2Q;
            this.A2R = threadSummary.A2R;
            this.A2S = threadSummary.A2S;
            this.A2T = threadSummary.A2T;
            this.A2U = threadSummary.A2U;
            this.A2V = threadSummary.A2V;
            this.A02 = threadSummary.A02;
            this.A2W = threadSummary.A2W;
            this.A2X = threadSummary.A2X;
            this.A2Y = threadSummary.A2Y;
            this.A0V = threadSummary.A0V;
            this.A1Q = threadSummary.A1Q;
            this.A1M = threadSummary.A1M;
            this.A2Z = threadSummary.A2Z;
            this.A2a = threadSummary.A2a;
            this.A2b = threadSummary.A2b;
            this.A2c = threadSummary.A2c;
            this.A08 = threadSummary.A08;
            this.A0R = threadSummary.A0R;
            this.A1b = threadSummary.A1b;
            this.A09 = threadSummary.A09;
            this.A1m = threadSummary.A1m;
            this.A0W = threadSummary.A0W;
            this.A1n = threadSummary.A1n;
            this.A1o = threadSummary.A1o;
            this.A1p = threadSummary.A1p;
            this.A1q = threadSummary.A1q;
            this.A0A = threadSummary.A0A;
            this.A19 = threadSummary.A19;
            this.A0B = threadSummary.A0B;
            this.A0C = threadSummary.A0C;
            this.A0D = threadSummary.A0D;
            this.A0X = threadSummary.A0X;
            this.A1R = threadSummary.A1R;
            this.A1r = threadSummary.A1r;
            this.A1I = threadSummary.A1I;
            this.A0l = threadSummary.A0l;
            this.A0w = threadSummary.A0w;
            this.A0E = threadSummary.A0E;
            this.A0b = threadSummary.A0b;
            this.A14 = threadSummary.A14;
            this.A0y = threadSummary.A0y;
            this.A10 = threadSummary.A10;
            this.A0f = threadSummary.A0f;
            this.A0m = threadSummary.A0m;
            this.A1s = threadSummary.A1s;
            this.A0n = threadSummary.A0n;
            this.A1c = threadSummary.A1c;
            this.A1S = threadSummary.A1S;
            this.A0p = threadSummary.A0p;
            this.A1d = threadSummary.A1d;
            this.A1A = threadSummary.A1A;
            this.A0q = threadSummary.A0q;
            this.A0F = threadSummary.A0F;
            this.A1t = threadSummary.A1t;
            this.A0G = threadSummary.A0G;
            this.A0g = threadSummary.A0g;
            this.A1u = threadSummary.A1u;
            this.A1B = threadSummary.A1B;
            this.A1C = threadSummary.A1C;
            this.A1v = threadSummary.A1v;
            this.A0S = threadSummary.A0S;
            this.A1w = threadSummary.A1w;
            this.A1x = threadSummary.A1x;
            this.A1y = threadSummary.A1y;
            this.A0H = threadSummary.A0H;
            this.A0r = threadSummary.A0r;
            this.A1z = threadSummary.A1z;
            this.A0I = threadSummary.A0I;
            this.A1D = threadSummary.A1D;
            this.A1E = threadSummary.A1E;
            this.A1F = threadSummary.A1F;
            this.A1e = threadSummary.A1e;
            this.A0s = threadSummary.A0s;
            this.A0J = threadSummary.A0J;
            this.A0K = threadSummary.A0K;
            this.A20 = threadSummary.A20;
            this.A0h = threadSummary.A0h;
            this.A1G = threadSummary.A1G;
            this.A0L = threadSummary.A0L;
            this.A21 = threadSummary.A21;
            this.A0e = threadSummary.A0e;
            this.A1T = threadSummary.A1T;
            this.A0t = threadSummary.A0t;
            this.A0u = threadSummary.A0u;
            this.A0v = threadSummary.A0v;
            this.A0Y = threadSummary.A0Y;
            this.A1U = threadSummary.A1U;
            this.A0i = threadSummary.A0i;
            this.A22 = threadSummary.A22;
            this.A0M = threadSummary.A0M;
            this.A23 = threadSummary.A23;
            this.A0x = threadSummary.A0x;
            this.A11 = threadSummary.A11;
            this.A1J = threadSummary.A1J;
            this.A24 = threadSummary.A24;
            this.A0N = threadSummary.A0N;
            this.A03 = threadSummary.A03;
            this.A0O = threadSummary.A0O;
            this.A25 = threadSummary.A25;
            this.A26 = threadSummary.A26;
            this.A1H = threadSummary.A1H;
            this.A27 = new HashSet(threadSummary.A27);
            return;
        }
        ThreadSummary threadSummary2 = (ThreadSummary) interfaceC89344Er;
        this.A04 = threadSummary2.A04;
        this.A1V = threadSummary2.A1V;
        this.A1f = threadSummary2.A1f;
        this.A0z = threadSummary2.A0z;
        this.A1g = threadSummary2.A1g;
        this.A1h = threadSummary2.A1h;
        this.A1i = threadSummary2.A1i;
        this.A0j = threadSummary2.A0j;
        this.A16 = threadSummary2.A16;
        this.A1W = threadSummary2.A1W;
        this.A28 = threadSummary2.A28;
        this.A1X = threadSummary2.A1X;
        this.A12 = threadSummary2.A12;
        this.A05 = threadSummary2.A05;
        this.A01 = threadSummary2.A01;
        this.A0P = threadSummary2.A0P;
        ImmutableList immutableList = threadSummary2.A17;
        this.A17 = immutableList;
        C2N6.A07(immutableList, "botParticipants");
        A04(interfaceC89344Er.AdG());
        this.A29 = threadSummary2.A29;
        C2MO c2moAdv = interfaceC89344Er.Adv();
        this.A0T = c2moAdv;
        String str = "cannotReplyReason";
        C2MO c2mo = c2moAdv;
        if (c2moAdv != null) {
            A00(this, "cannotReplyReason");
            this.A13 = threadSummary2.A13;
            this.A1N = threadSummary2.A1N;
            A0H(threadSummary2.A1K);
            this.A18 = threadSummary2.A18;
            this.A06 = threadSummary2.A06;
            this.A1j = threadSummary2.A1j;
            this.A0Q = threadSummary2.A0Q;
            this.A07 = threadSummary2.A07;
            A0C(interfaceC89344Er.Afc());
            this.A1Y = threadSummary2.A1Y;
            this.A1k = threadSummary2.A1k;
            this.A1Z = threadSummary2.A1Z;
            this.A1a = threadSummary2.A1a;
            this.A2A = threadSummary2.A2A;
            this.A1l = threadSummary2.A1l;
            this.A0d = threadSummary2.A0d;
            this.A1O = threadSummary2.A1O;
            this.A0Z = threadSummary2.A0Z;
            this.A0c = threadSummary2.A0c;
            this.A0a = threadSummary2.A0a;
            this.A00 = threadSummary2.A00;
            this.A1P = threadSummary2.A1P;
            A03(interfaceC89344Er.Aqk());
            this.A0U = threadSummary2.A0U;
            this.A2B = threadSummary2.A2B;
            this.A2C = threadSummary2.A2C;
            this.A2D = threadSummary2.A2D;
            this.A2E = threadSummary2.A2E;
            this.A2F = threadSummary2.A2F;
            this.A2G = threadSummary2.A2G;
            this.A2H = threadSummary2.A2H;
            this.A2I = threadSummary2.A2I;
            this.A2J = threadSummary2.A2J;
            this.A2K = threadSummary2.A2K;
            this.A2L = threadSummary2.A2L;
            this.A2M = threadSummary2.A2M;
            this.A2N = threadSummary2.A2N;
            this.A2O = threadSummary2.A2O;
            this.A2P = threadSummary2.A2P;
            this.A1L = threadSummary2.A1L;
            this.A2Q = threadSummary2.A2Q;
            this.A2R = threadSummary2.A2R;
            this.A2S = threadSummary2.A2S;
            this.A2T = threadSummary2.A2T;
            this.A2U = threadSummary2.A2U;
            this.A2V = threadSummary2.A2V;
            this.A02 = threadSummary2.A02;
            this.A2W = threadSummary2.A2W;
            this.A2X = threadSummary2.A2X;
            this.A2Y = threadSummary2.A2Y;
            TriState triStateBbu = interfaceC89344Er.Bbu();
            this.A0V = triStateBbu;
            C2N6.A07(triStateBbu, "isThreadQueueEnabled");
            A00(this, "isThreadQueueEnabled");
            this.A1Q = threadSummary2.A1Q;
            this.A1M = threadSummary2.A1M;
            this.A2Z = threadSummary2.A2Z;
            this.A2a = threadSummary2.A2a;
            this.A2b = threadSummary2.A2b;
            this.A2c = threadSummary2.A2c;
            this.A08 = threadSummary2.A08;
            this.A0R = threadSummary2.A0R;
            this.A1b = threadSummary2.A1b;
            this.A09 = threadSummary2.A09;
            String strAvS = interfaceC89344Er.AvS();
            this.A1m = strAvS;
            C2N6.A07(strAvS, "lastMessageAdminTextType");
            A00(this, "lastMessageAdminTextType");
            this.A0W = threadSummary2.A0W;
            A0J(interfaceC89344Er.AvT());
            this.A1o = threadSummary2.A1o;
            this.A1p = threadSummary2.A1p;
            this.A1q = threadSummary2.A1q;
            this.A0A = threadSummary2.A0A;
            this.A19 = interfaceC89344Er.AvU();
            A00(this, "lastMissedCallParticipantIDs");
            this.A0B = threadSummary2.A0B;
            this.A0C = threadSummary2.A0C;
            this.A0D = threadSummary2.A0D;
            this.A0X = threadSummary2.A0X;
            this.A1R = threadSummary2.A1R;
            String str2 = threadSummary2.A1r;
            this.A1r = str2;
            str = "loggedInUserId";
            c2mo = str2;
            if (str2 != 0) {
                A0F(threadSummary2.A1I);
                this.A0l = threadSummary2.A0l;
                this.A0w = threadSummary2.A0w;
                this.A0E = threadSummary2.A0E;
                this.A0b = threadSummary2.A0b;
                A0B(interfaceC89344Er.B06());
                A09(interfaceC89344Er.B0f());
                this.A10 = threadSummary2.A10;
                this.A0f = threadSummary2.A0f;
                this.A0m = threadSummary2.A0m;
                this.A1s = threadSummary2.A1s;
                this.A0n = threadSummary2.A0n;
                this.A1c = threadSummary2.A1c;
                this.A1S = Integer.valueOf(interfaceC89344Er.B2T());
                A00(this, "notificationGroupSetting");
                A05(interfaceC89344Er.B2U());
                this.A1d = threadSummary2.A1d;
                this.A1A = threadSummary2.A1A;
                A06(interfaceC89344Er.B3R());
                this.A0F = threadSummary2.A0F;
                this.A1t = threadSummary2.A1t;
                this.A0G = threadSummary2.A0G;
                this.A0g = threadSummary2.A0g;
                this.A1u = threadSummary2.A1u;
                A0D(threadSummary2.A1B);
                this.A1C = threadSummary2.A1C;
                this.A1v = threadSummary2.A1v;
                this.A0S = threadSummary2.A0S;
                this.A1w = threadSummary2.A1w;
                this.A1x = threadSummary2.A1x;
                A0K(interfaceC89344Er.B6Y());
                this.A0H = threadSummary2.A0H;
                this.A0r = threadSummary2.A0r;
                this.A1z = threadSummary2.A1z;
                this.A0I = threadSummary2.A0I;
                this.A1D = threadSummary2.A1D;
                this.A1E = threadSummary2.A1E;
                this.A1F = threadSummary2.A1F;
                this.A1e = threadSummary2.A1e;
                this.A0s = threadSummary2.A0s;
                this.A0J = threadSummary2.A0J;
                this.A0K = threadSummary2.A0K;
                this.A20 = threadSummary2.A20;
                this.A0h = threadSummary2.A0h;
                A0E(threadSummary2.A1G);
                this.A0L = threadSummary2.A0L;
                this.A21 = threadSummary2.A21;
                this.A0e = threadSummary2.A0e;
                this.A1T = threadSummary2.A1T;
                this.A0t = threadSummary2.A0t;
                this.A0u = threadSummary2.A0u;
                A07(interfaceC89344Er.BIp());
                ThreadFullnessState threadFullnessStateBIs = interfaceC89344Er.BIs();
                this.A0Y = threadFullnessStateBIs;
                str = "threadFullnessState";
                c2mo = threadFullnessStateBIs;
                if (threadFullnessStateBIs != null) {
                    A00(this, "threadFullnessState");
                    this.A1U = threadSummary2.A1U;
                    A02(threadSummary2.A0i);
                    this.A22 = threadSummary2.A22;
                    this.A0M = threadSummary2.A0M;
                    this.A23 = threadSummary2.A23;
                    A08(interfaceC89344Er.BJ5());
                    A0A(interfaceC89344Er.BJ7());
                    A0G(threadSummary2.A1J);
                    this.A24 = threadSummary2.A24;
                    this.A0N = threadSummary2.A0N;
                    this.A03 = threadSummary2.A03;
                    this.A0O = threadSummary2.A0O;
                    this.A25 = threadSummary2.A25;
                    this.A26 = threadSummary2.A26;
                    this.A1H = threadSummary2.A1H;
                    return;
                }
            }
        }
        C2N6.A07(c2mo, str);
        throw C0RU.createAndThrow();
    }

    public static void A00(C2MQ c2mq, String str) {
        if (c2mq.A27.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c2mq.A27);
        c2mq.A27 = hashSet;
        hashSet.add(str);
    }

    public void A01(C2MO c2mo) {
        if (A2d == null) {
            synchronized (this) {
                if (A2d == null) {
                    A2d = new C5SZ();
                }
            }
        }
        if (c2mo == null) {
            c2mo = C2MO.A0B;
        }
        this.A0T = c2mo;
        if (c2mo != null) {
            A00(this, "cannotReplyReason");
        } else {
            C2N6.A07(c2mo, "cannotReplyReason");
            throw C0RU.createAndThrow();
        }
    }

    public void A02(ThreadKey threadKey) {
        this.A0i = threadKey;
        if (threadKey != null) {
            return;
        }
        C2N6.A07(threadKey, "threadKey");
        throw C0RU.createAndThrow();
    }

    public void A03(GroupThreadData groupThreadData) {
        this.A0k = groupThreadData;
        if (groupThreadData != null) {
            A00(this, "groupThreadData");
        } else {
            C2N6.A07(groupThreadData, "groupThreadData");
            throw C0RU.createAndThrow();
        }
    }

    public void A04(NotificationSetting notificationSetting) {
        this.A0o = notificationSetting;
        if (notificationSetting != null) {
            A00(this, "callNotificationSetting");
        } else {
            C2N6.A07(notificationSetting, "callNotificationSetting");
            throw C0RU.createAndThrow();
        }
    }

    public void A05(NotificationSetting notificationSetting) {
        this.A0p = notificationSetting;
        if (notificationSetting != null) {
            A00(this, "notificationSetting");
        } else {
            C2N6.A07(notificationSetting, "notificationSetting");
            throw C0RU.createAndThrow();
        }
    }

    @NeverInline
    public void A06(C2U3 c2u3) {
        this.A0q = c2u3;
        C2N6.A07(c2u3, "optimisticGroupState");
        A00(this, "optimisticGroupState");
    }

    public void A07(ThreadCustomization threadCustomization) {
        this.A0v = threadCustomization;
        if (threadCustomization != null) {
            A00(this, "threadCustomization");
        } else {
            C2N6.A07(threadCustomization, "threadCustomization");
            throw C0RU.createAndThrow();
        }
    }

    public void A08(ThreadRtcCallInfoData threadRtcCallInfoData) {
        this.A0x = threadRtcCallInfoData;
        if (threadRtcCallInfoData != null) {
            A00(this, "threadRtcCallInfoData");
        } else {
            C2N6.A07(threadRtcCallInfoData, "threadRtcCallInfoData");
            throw C0RU.createAndThrow();
        }
    }

    public void A09(EnumC50882Mq enumC50882Mq) {
        this.A0y = enumC50882Mq;
        if (enumC50882Mq != null) {
            A00(this, "missedCallStatus");
        } else {
            C2N6.A07(enumC50882Mq, "missedCallStatus");
            throw C0RU.createAndThrow();
        }
    }

    @NeverInline
    public void A0A(C2MT c2mt) {
        this.A11 = c2mt;
        if (c2mt != null) {
            A00(this, "threadStatus");
        } else {
            C2N6.A07(c2mt, "threadStatus");
            throw C0RU.createAndThrow();
        }
    }

    public void A0B(HeterogeneousMap heterogeneousMap) {
        this.A14 = heterogeneousMap;
        if (heterogeneousMap != null) {
            A00(this, "metadata");
        } else {
            C2N6.A07(heterogeneousMap, "metadata");
            throw C0RU.createAndThrow();
        }
    }

    public void A0C(CompositeThreadThemeInfo compositeThreadThemeInfo) {
        this.A15 = compositeThreadThemeInfo;
        if (compositeThreadThemeInfo != null) {
            A00(this, "compositeThreadThemeInfo");
        } else {
            C2N6.A07(compositeThreadThemeInfo, "compositeThreadThemeInfo");
            throw C0RU.createAndThrow();
        }
    }

    public void A0D(ImmutableList immutableList) {
        this.A1B = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "participants");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A0E(ImmutableList immutableList) {
        this.A1G = immutableList;
        if (immutableList != null) {
            return;
        }
        C2N6.A07(immutableList, "senders");
        throw C0RU.createAndThrow();
    }

    public void A0F(ImmutableMap immutableMap) {
        this.A1I = immutableMap;
        if (immutableMap != null) {
            return;
        }
        C2N6.A07(immutableMap, "magicWords");
        throw C0RU.createAndThrow();
    }

    public void A0G(ImmutableMap immutableMap) {
        this.A1J = immutableMap;
        if (immutableMap != null) {
            return;
        }
        C2N6.A07(immutableMap, "threadThemePayloadMap");
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public void A0H(ImmutableSet immutableSet) {
        this.A1K = immutableSet;
        if (immutableSet != null) {
            return;
        }
        C2N6.A07(immutableSet, "communityChatFlags");
        throw C0RU.createAndThrow();
    }

    public void A0I(String str) {
        if (A2e == null) {
            synchronized (this) {
                if (A2e == null) {
                    A2e = new C68953Dt();
                }
            }
        }
        if (str == null) {
            str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
        }
        this.A1m = str;
        C2N6.A07(str, "lastMessageAdminTextType");
        A00(this, "lastMessageAdminTextType");
    }

    @NeverInline
    public void A0J(String str) {
        this.A1n = str;
        C2N6.A07(str, "lastMessageBreadcrumbType");
        A00(this, "lastMessageBreadcrumbType");
    }

    @NeverInline
    public void A0K(String str) {
        this.A1y = str;
        C2N6.A07(str, "policyViolationContentVisibility");
        A00(this, "policyViolationContentVisibility");
    }

    public C2MQ() {
        this.A27 = new HashSet();
        this.A17 = ImmutableList.m410of();
        this.A1K = RegularImmutableSet.A05;
        this.A2N = false;
        this.A2Z = true;
        this.A0A = -1L;
        this.A1r = "";
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        this.A1I = immutableMap;
        this.A1B = ImmutableList.m410of();
        this.A1G = ImmutableList.m410of();
        this.A0L = -1L;
        this.A1J = immutableMap;
        this.A03 = -1;
    }
}
