package p000X;

import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageReactions;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.mms.MmsData;
import com.facebook.messaging.model.payment.PaymentRequestData;
import com.facebook.messaging.model.payment.PaymentTransactionData;
import com.facebook.messaging.model.send.PendingSendQueueKey;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.model.montagereactions.MontageReactions;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.messaging.powerups.model.MessagePowerup;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.workchat.threadview.message.subthreadmetadata.WorkChatSubthreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionsCount;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.businessfeedback.BusinessFeedbackMetadata;
import com.facebook.xapp.messaging.threadview.model.groupedmessages.GroupedMessageForwardMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.imagine.ImagineMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.mustache.MustacheActionMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.5QF */
/* loaded from: classes4.dex */
public final class C5QF {
    public static volatile C4AZ A2K;
    public static volatile C5QM A2L;
    public static volatile C5T0 A2M;
    public static volatile C8VV A2N;
    public static volatile C7UC A2O;
    public static volatile C8Y7 A2P;
    public static volatile C113745Vg A2Q;
    public static volatile C5QG A2R;
    public static volatile C182968jH A2S;
    public static volatile C7UA A2T;
    public static volatile C7UB A2U;
    public static volatile C7UD A2V;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public CommerceData A07;
    public InterfaceC114275Yq A08;
    public InterfaceC22304AjR A09;
    public ContentAppAttribution A0A;
    public AdminMessageCta A0B;
    public C5Yc A0C;

    @Deprecated
    public GenericAdminMessageInfo A0D;
    public MessageReactions A0E;
    public EnumC113185Sp A0F;
    public MessageRepliedTo A0G;
    public C5QH A0H;
    public EnumC114265Ym A0I;
    public C2A9 A0J;
    public ParticipantInfo A0K;
    public ParticipantInfo A0L;
    public Publicity A0M;
    public MmsData A0N;
    public PaymentRequestData A0O;
    public PaymentTransactionData A0P;
    public PendingSendQueueKey A0Q;
    public SendError A0R;
    public SentShareAttachment A0S;
    public ThreadKey A0T;
    public ThreadKey A0U;
    public ThreadKey A0V;
    public MontageAttributionData A0W;
    public MontageMetadata A0X;
    public MontageReactions A0Y;
    public PinnedMessageMetadata A0Z;
    public MessagePowerup A0a;
    public EnumC113175So A0b;
    public SecretString A0c;
    public SecretString A0d;
    public SecretString A0e;
    public SecretString A0f;
    public ComposerAppAttribution A0g;
    public WorkChatSubthreadMetadata A0h;
    public Capabilities A0i;
    public GenAIPromptContextMetadata A0j;
    public SubsequentSendMetadata A0k;
    public MessageReactionsCount A0l;
    public AiForwardedMetadata A0m;
    public AIGeneratedMetadata A0n;
    public BotResponseMetadata A0o;
    public BusinessFeedbackMetadata A0p;
    public GroupedMessageForwardMetadata A0q;
    public HighlightsTabMetadata A0r;
    public ImagineMetadata A0s;
    public InlineEntityMetadata A0t;
    public MustacheActionMetadata A0u;
    public NoteMetadata A0v;
    public StickerPackMetadata A0w;
    public WearablesAttributionMessageMetadata A0x;
    public XmaContentLoggingMetadata A0y;
    public ImmutableList A0z;
    public ImmutableList A10;
    public ImmutableList A11;
    public ImmutableList A12;
    public ImmutableList A13;
    public ImmutableList A14;
    public ImmutableList A15;
    public ImmutableList A16;
    public ImmutableList A17;
    public ImmutableList A18;
    public ImmutableList A19;
    public ImmutableMap A1A;
    public ImmutableMap A1B;
    public ImmutableMap A1C;
    public ImmutableMap A1D;
    public Boolean A1E;
    public Boolean A1F;
    public Boolean A1G;
    public Boolean A1H;
    public Integer A1I;
    public Integer A1J;
    public Integer A1K;
    public Integer A1L;
    public Integer A1M;
    public Integer A1N;
    public Integer A1O;
    public Integer A1P;
    public Integer A1Q;
    public Integer A1R;
    public Long A1S;
    public Long A1T;
    public Long A1U;
    public Long A1V;
    public Long A1W;
    public String A1X;
    public String A1Y;
    public String A1Z;
    public String A1a;
    public String A1b;
    public String A1c;
    public String A1d;
    public String A1e;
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
    public Set A23;
    public boolean A24;
    public boolean A25;
    public boolean A26;
    public boolean A27;
    public boolean A28;
    public boolean A29;
    public boolean A2A;
    public boolean A2B;
    public boolean A2C;
    public boolean A2D;
    public boolean A2E;
    public boolean A2F;
    public boolean A2G;
    public boolean A2H;
    public boolean A2I;
    public boolean A2J;

    public C5QF(Message message) {
        this.A23 = AnonymousClass001.A0x();
        C2N6.A06(message);
        this.A0n = message.A0n;
        this.A1X = message.A1X;
        this.A0B = message.A0B;
        this.A0z = message.A0z;
        this.A00 = message.A00;
        this.A0m = message.A0m;
        this.A0C = message.A0C;
        this.A10 = message.A10;
        this.A1Y = message.A1Y;
        this.A11 = message.A11;
        this.A0o = message.A0o;
        this.A1A = message.A1A;
        this.A0p = message.A0p;
        this.A0H = message.A0H;
        this.A1B = message.A1B;
        this.A07 = message.A07;
        this.A1Z = message.A1Z;
        this.A02 = message.A02;
        this.A0g = message.A0g;
        this.A0A = message.A0A;
        this.A1a = message.A1a;
        this.A1b = message.A1b;
        this.A0T = message.A0T;
        this.A1S = message.A1S;
        this.A1I = message.A1I;
        this.A12 = message.A12;
        this.A1T = message.A1T;
        this.A1C = message.A1C;
        this.A1c = message.A1c;
        this.A1J = message.A1J;
        this.A1d = message.A1d;
        this.A1e = message.A1e;
        this.A24 = message.A24;
        this.A0j = message.A0j;
        this.A0D = message.A0D;
        this.A0K = message.A0K;
        this.A0q = message.A0q;
        this.A25 = message.A25;
        this.A26 = message.A26;
        this.A0r = message.A0r;
        this.A1f = message.A1f;
        this.A0s = message.A0s;
        this.A0t = message.A0t;
        this.A0c = message.A0c;
        this.A27 = message.A27;
        this.A1E = message.A1E;
        this.A28 = message.A28;
        this.A29 = message.A29;
        this.A2A = message.A2A;
        this.A2B = message.A2B;
        this.A2C = message.A2C;
        this.A2D = message.A2D;
        this.A2E = message.A2E;
        this.A2F = message.A2F;
        this.A2G = message.A2G;
        this.A1F = message.A1F;
        this.A2H = message.A2H;
        this.A1g = message.A1g;
        this.A1U = message.A1U;
        this.A13 = message.A13;
        this.A1K = message.A1K;
        this.A1L = message.A1L;
        this.A0b = message.A0b;
        this.A1V = message.A1V;
        this.A1h = message.A1h;
        this.A0l = message.A0l;
        this.A0F = message.A0F;
        this.A0G = message.A0G;
        this.A14 = message.A14;
        this.A0N = message.A0N;
        this.A0W = message.A0W;
        this.A1i = message.A1i;
        this.A1j = message.A1j;
        this.A15 = message.A15;
        this.A0X = message.A0X;
        this.A0Y = message.A0Y;
        this.A1M = message.A1M;
        this.A1k = message.A1k;
        this.A1N = message.A1N;
        this.A1O = message.A1O;
        this.A1l = message.A1l;
        this.A1P = message.A1P;
        this.A1m = message.A1m;
        this.A1n = message.A1n;
        this.A0J = message.A0J;
        this.A1o = message.A1o;
        this.A0u = message.A0u;
        this.A0v = message.A0v;
        this.A1p = message.A1p;
        this.A1q = message.A1q;
        this.A1r = message.A1r;
        this.A0O = message.A0O;
        this.A0P = message.A0P;
        this.A0Z = message.A0Z;
        this.A1D = message.A1D;
        this.A1s = message.A1s;
        this.A0a = message.A0a;
        this.A16 = message.A16;
        this.A17 = message.A17;
        this.A0M = message.A0M;
        this.A0E = message.A0E;
        this.A03 = message.A03;
        this.A1t = message.A1t;
        this.A1u = message.A1u;
        this.A1Q = message.A1Q;
        this.A0I = message.A0I;
        this.A0R = message.A0R;
        this.A0Q = message.A0Q;
        this.A0L = message.A0L;
        this.A18 = message.A18;
        this.A0S = message.A0S;
        this.A04 = message.A04;
        this.A19 = message.A19;
        this.A2I = message.A2I;
        this.A1G = message.A1G;
        this.A1H = message.A1H;
        this.A2J = message.A2J;
        this.A0d = message.A0d;
        this.A1v = message.A1v;
        this.A1w = message.A1w;
        this.A1x = message.A1x;
        this.A0w = message.A0w;
        this.A1y = message.A1y;
        this.A01 = message.A01;
        this.A0k = message.A0k;
        this.A0U = message.A0U;
        this.A1z = message.A1z;
        this.A1R = message.A1R;
        this.A0e = message.A0e;
        this.A0i = message.A0i;
        this.A0V = message.A0V;
        this.A1W = message.A1W;
        this.A05 = message.A05;
        this.A20 = message.A20;
        this.A0f = message.A0f;
        this.A21 = message.A21;
        this.A06 = message.A06;
        this.A22 = message.A22;
        this.A0x = message.A0x;
        this.A0h = message.A0h;
        this.A09 = message.A09;
        this.A0y = message.A0y;
        this.A08 = message.A08;
        this.A23 = C18N.A0y(message.A23);
    }

    @NeverInline
    public static void A00(C5QF c5qf, String str) {
        c5qf.A0A(new SecretString(str));
    }

    public static void A01(C5QF c5qf, String str) {
        if (c5qf.A23.contains(str)) {
            return;
        }
        HashSet hashSet = new HashSet(c5qf.A23);
        c5qf.A23 = hashSet;
        hashSet.add(str);
    }

    public void A02(InterfaceC22304AjR interfaceC22304AjR) {
        if (A2S == null) {
            synchronized (this) {
                if (A2S == null) {
                    A2S = new C182968jH();
                }
            }
        }
        this.A09 = C6GM.A01(interfaceC22304AjR);
    }

    public void A03(C5QH c5qh) {
        this.A0H = c5qh;
        C2N6.A07(c5qh, "channelSource");
        A01(this, "channelSource");
    }

    public void A04(EnumC114265Ym enumC114265Ym) {
        this.A0I = enumC114265Ym;
        C2N6.A07(enumC114265Ym, "sendChannel");
        A01(this, "sendChannel");
    }

    public void A05(C2A9 c2a9) {
        this.A0J = c2a9;
        if (c2a9 != null) {
            A01(this, "msgType");
        } else {
            C2N6.A07(c2a9, "msgType");
            throw C0RU.createAndThrow();
        }
    }

    public void A06(Publicity publicity) {
        this.A0M = publicity;
        C2N6.A07(publicity, "publicity");
        A01(this, "publicity");
    }

    public void A07(SendError sendError) {
        this.A0R = sendError;
        A01(this, "sendError");
    }

    public void A08(MessagePowerup messagePowerup) {
        this.A0a = messagePowerup;
        A01(this, "powerup");
    }

    public void A09(SecretString secretString) {
        this.A0d = secretString;
        A01(this, "snippet");
    }

    public void A0A(SecretString secretString) {
        this.A0e = secretString;
        if (secretString != null) {
            A01(this, "text");
        } else {
            C2N6.A07(secretString, "text");
            throw C0RU.createAndThrow();
        }
    }

    public void A0B(C4G6 c4g6) {
        if (A2O == null) {
            synchronized (this) {
                if (A2O == null) {
                    A2O = new C7UC();
                }
            }
        }
        this.A0Y = new MontageReactions(new HashMultimap(c4g6));
        A01(this, "montageReactions");
    }

    public void A0C(C4G6 c4g6) {
        if (A2N == null) {
            synchronized (this) {
                if (A2N == null) {
                    A2N = new C8VV();
                }
            }
        }
        this.A0E = new MessageReactions(new HashMultimap(c4g6));
        A01(this, "reactions");
    }

    public void A0D(String str) {
        if (A2R == null) {
            synchronized (this) {
                if (A2R == null) {
                    A2R = new C5QG();
                }
            }
        }
        if (str != null && str.startsWith("m_mid")) {
            C18960nH.A0G(AnonymousClass000.A00(179), "Encountered a legacy message id.");
        }
        this.A1f = str;
    }

    public void A0E(List list) {
        if (A2T == null) {
            synchronized (this) {
                if (A2T == null) {
                    A2T = new C7UA();
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A0z = immutableListCopyOf;
        C2N6.A07(immutableListCopyOf, "affectedUsers");
    }

    public void A0F(List list) {
        if (A2K == null) {
            synchronized (this) {
                if (A2K == null) {
                    A2K = new C4AZ();
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A10 = immutableListCopyOf;
        if (immutableListCopyOf != null) {
            return;
        }
        C2N6.A07(immutableListCopyOf, "attachments");
        throw C0RU.createAndThrow();
    }

    public void A0G(List list) {
        if (A2U == null) {
            synchronized (this) {
                if (A2U == null) {
                    A2U = new C7UB();
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A14 = immutableListCopyOf;
        C2N6.A07(immutableListCopyOf, "metadataAtTextRanges");
    }

    public void A0H(List list) {
        if (A2Q == null) {
            synchronized (this) {
                if (A2Q == null) {
                    A2Q = new C113745Vg();
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A18 = immutableListCopyOf;
        if (immutableListCopyOf != null) {
            return;
        }
        C2N6.A07(immutableListCopyOf, "sentMediaAttachments");
        throw C0RU.createAndThrow();
    }

    public void A0I(List list) {
        if (A2V == null) {
            synchronized (this) {
                if (A2V == null) {
                    A2V = new C7UD();
                }
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.A19 = immutableListCopyOf;
        C2N6.A07(immutableListCopyOf, "shares");
    }

    public void A0J(Map map) {
        if (A2L == null) {
            synchronized (this) {
                if (A2L == null) {
                    A2L = new C5QM();
                }
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
        this.A1B = immutableMapCopyOf;
        if (immutableMapCopyOf != null) {
            return;
        }
        C2N6.A07(immutableMapCopyOf, "clientTags");
        throw C0RU.createAndThrow();
    }

    public void A0K(Map map) {
        if (A2M == null) {
            synchronized (this) {
                if (A2M == null) {
                    A2M = new C5T0();
                }
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
        this.A1C = immutableMapCopyOf;
        if (immutableMapCopyOf != null) {
            return;
        }
        C2N6.A07(immutableMapCopyOf, "extensibleMessageData");
        throw C0RU.createAndThrow();
    }

    public void A0L(Map map) {
        if (A2P == null) {
            synchronized (this) {
                if (A2P == null) {
                    A2P = new C8Y7();
                }
            }
        }
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
        this.A1D = immutableMapCopyOf;
        if (immutableMapCopyOf != null) {
            return;
        }
        C2N6.A07(immutableMapCopyOf, "platformMetadata");
        throw C0RU.createAndThrow();
    }

    public C5QF() {
        this.A23 = new HashSet();
        this.A0z = ImmutableList.m410of();
        this.A10 = ImmutableList.m410of();
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        this.A1A = immutableMap;
        this.A1B = immutableMap;
        this.A1I = 0;
        this.A1C = immutableMap;
        this.A14 = ImmutableList.m410of();
        this.A1D = immutableMap;
        this.A18 = ImmutableList.m410of();
        this.A19 = ImmutableList.m410of();
        Boolean bool = Boolean.FALSE;
        this.A1G = bool;
        this.A1H = bool;
        this.A01 = -1;
        this.A1R = 0;
    }
}
