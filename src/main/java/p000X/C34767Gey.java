package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.plugins.core.imagine.aieditmenuitem.AiBotImageEditMenuItemPluginImplementation;
import com.facebook.messaging.aibot.plugins.core.imagine.editwithaiforuserimagesmenuitem.EditWithAiForUserImagesMenuItemImplementation;
import com.facebook.messaging.aibot.plugins.core.imagine.imaginememenuitem.ImagineMeMenuItemPluginImplementation;
import com.facebook.messaging.aibot.plugins.core.imagine.reimaginemenuitem.AiBotReimagineContextMenuItem;
import com.facebook.messaging.aibot.plugins.feedback.badfeedbackmenuitem.AIBotBadFeedbackContextMenuItemPluginImplementation;
import com.facebook.messaging.aibot.plugins.feedback.goodfeedbackmenuitem.AIBotFeedbackContextMenuItemPluginImplementation;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.avatar.avatardetail.plugins.contextmenu.avatardetail.AvatarDetailMenuItem;
import com.facebook.messaging.bump.plugins.bump.contextmenu.BumpMenuItemPluginImplementation;
import com.facebook.messaging.business.plugins.feedback.badfeedbackmenuitem.BusinessResponseBadFeedbackContextMenuItemPluginImplementation;
import com.facebook.messaging.business.plugins.feedback.goodfeedbackmenuitem.BusinessResponseGoodFeedbackContextMenuItemPluginImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.toggletranslationmenuitem.MessagingInThreadToggleTranslationMenuItemImpl;
import com.facebook.messaging.communitymessaging.polls.plugins.pollcreationmenuitem.impl.PollCreationMenuItemPluginImplementation;
import com.facebook.messaging.communitymessaging.sharing.plugins.sharetogroupmenuitem.impl.ShareToGroupMenuItemPluginImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.createsubthreadmenuitem.CreateSubthreadMenuItemImplementation;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.viewsubthreadmenuitem.ViewSubthreadMenuItemImplementation;
import com.facebook.messaging.composer.stax.edit.event.InitiateMessageEditingEvent;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.editmessage.plugins.editmessage.contextmenu.EditMessageMenuItemPluginImplementation;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attachment.ImageUrl;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.faq.creation.BusinessInboxFAQCreationActivity;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionListModel;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import com.facebook.messaging.nativepagereply.faq.mesettings.BusinessInboxFAQSettingActivity;
import com.facebook.messaging.nativepagereply.plugins.faq.contextmenu.BusinessInboxFAQContextMenuItemImplementation;
import com.facebook.messaging.nativepagereply.plugins.savedreplies.contextmenu.SavedRepliesContextMenuItemPluginImplementation;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.model.SavedRepliesKeyboardOpenParams;
import com.facebook.messaging.pinnedmessages.plugins.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.publicchats.plugins.contextmenu.sharemessagetostorycontextmenuitem.ShareMessageToStoryContextMenuItemImplementation;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadsubscriptions.plugin.plugins.contextmenu.impl.SubscribeMenuItemPluginImplementation;
import com.facebook.messaging.threadsubscriptions.plugin.plugins.contextmenu.unsubscribeimpl.UnsubscribeMenuItemPluginImplementation;
import com.facebook.messaging.threadview.plugins.contextmenuitems.copyitem.CopyMenuItemPluginImplementation;
import com.facebook.messaging.threadview.plugins.contextmenuitems.menuitems.CancelMenuItemPluginImplementation;
import com.facebook.messaging.translation.plugins.contextmenu.TranslationContextMenuItemImpl;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$color.C01872;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.stickers.generatedstickers.plugins.contextmenu.generatesticker.GeneratedStickerGenerateStickerMenuItemPluginImplementation;
import com.facebook.stickers.generatedstickers.plugins.contextmenu.thumbdown.GeneratedStickerThumbDownMenuItemPluginImplementation;
import com.facebook.stickers.generatedstickers.plugins.contextmenu.thumbup.GeneratedStickerThumbUpMenuItemPluginImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.aibot.feedback.model.AiBotFeedbackParams;
import com.facebook.xapp.messaging.business.feedback.model.BusinessResponseFeedbackParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gey */
/* loaded from: classes7.dex */
public final class C34767Gey implements HQU {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC187048r6 A05;
    public Message A06;
    public ThreadSummary A07;
    public C1YE A08;
    public C6U0 A09;
    public Capabilities A0A;
    public C33901cz A0B;
    public AiBotImageEditMenuItemPluginImplementation A0C;
    public EditWithAiForUserImagesMenuItemImplementation A0D;
    public ImagineMeMenuItemPluginImplementation A0E;
    public AiBotReimagineContextMenuItem A0F;
    public AIBotBadFeedbackContextMenuItemPluginImplementation A0G;
    public AIBotFeedbackContextMenuItemPluginImplementation A0H;
    public AvatarDetailMenuItem A0I;
    public BumpMenuItemPluginImplementation A0J;
    public BusinessResponseBadFeedbackContextMenuItemPluginImplementation A0K;
    public BusinessResponseGoodFeedbackContextMenuItemPluginImplementation A0L;
    public MessagingInThreadToggleTranslationMenuItemImpl A0M;
    public PollCreationMenuItemPluginImplementation A0N;
    public ShareToGroupMenuItemPluginImplementation A0O;
    public CreateSubthreadMenuItemImplementation A0P;
    public ViewSubthreadMenuItemImplementation A0Q;
    public EditMessageMenuItemPluginImplementation A0R;
    public BusinessInboxFAQContextMenuItemImplementation A0S;
    public SavedRepliesContextMenuItemPluginImplementation A0T;
    public PinMessageV2ContextMenuItemPluginImplementation A0U;
    public ShareMessageToStoryContextMenuItemImplementation A0V;
    public SubscribeMenuItemPluginImplementation A0W;
    public UnsubscribeMenuItemPluginImplementation A0X;
    public CopyMenuItemPluginImplementation A0Y;
    public CancelMenuItemPluginImplementation A0Z;
    public TranslationContextMenuItemImpl A0a;
    public GeneratedStickerGenerateStickerMenuItemPluginImplementation A0b;
    public GeneratedStickerThumbDownMenuItemPluginImplementation A0c;
    public GeneratedStickerThumbUpMenuItemPluginImplementation A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;
    public Object A11;
    public Object A12;
    public Object A13;
    public Object A14;
    public Object A15;
    public Object A16;
    public Object A17;
    public Object A18;
    public Object A19;
    public int[] A1A;

    /* JADX WARN: Removed duplicated region for block: B:74:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x007b A[Catch: Exception -> 0x0085, all -> 0x008b, TryCatch #2 {Exception -> 0x0085, blocks: (B:56:0x0012, B:58:0x0016, B:60:0x001c, B:63:0x0027, B:66:0x003b, B:68:0x003f, B:70:0x0045, B:72:0x0049, B:75:0x0057, B:78:0x0064, B:80:0x006e, B:85:0x007e, B:86:0x0082, B:83:0x007a, B:84:0x007b, B:61:0x0021), top: B:100:0x0012, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        Object obj;
        boolean z;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        Boolean boolBZU;
        if (this.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.imagine.aieditmenuitem.AiBotImageEditMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC22360AkL.A0x(0, 1, context, message, fbUserSession);
                        if (AbstractC31971Xk.A00(context)) {
                            obj = C1Y5.A03;
                            this.A0e = obj;
                        } else if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A17() || (threadKey2 = threadSummary.A0g) == null) {
                            z = false;
                            if (!AbstractC182408iA.A08(message)) {
                                if (((C34781ei) C272118f.A01(67762)).A1P(message.A0V, z)) {
                                    AiBotImageEditMenuItemPluginImplementation aiBotImageEditMenuItemPluginImplementation = new AiBotImageEditMenuItemPluginImplementation();
                                    aiBotImageEditMenuItemPluginImplementation.A00 = fbUserSession;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0C = aiBotImageEditMenuItemPluginImplementation;
                                    obj = C1Y5.A02;
                                }
                                this.A0e = obj;
                            }
                        } else {
                            z = true;
                            if (!C1289065j.A01(AbstractC165617oR.A0j(threadKey2), threadSummary.A06)) {
                            }
                            if (!AbstractC182408iA.A08(message)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0e != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00c7 A[Catch: Exception -> 0x00d1, all -> 0x00d7, EDGE_INSN: B:138:0x00c7->B:121:0x00c7 BREAK  A[LOOP:0: B:98:0x0062->B:106:0x0084], EDGE_INSN: B:139:0x00c7->B:121:0x00c7 BREAK  A[LOOP:0: B:98:0x0062->B:106:0x0084], EDGE_INSN: B:140:0x00c7->B:121:0x00c7 BREAK  A[LOOP:0: B:98:0x0062->B:106:0x0084], TRY_ENTER, TryCatch #1 {Exception -> 0x00d1, blocks: (B:76:0x0012, B:78:0x0016, B:80:0x001c, B:83:0x0027, B:85:0x0036, B:87:0x003e, B:89:0x0042, B:91:0x0048, B:93:0x0052, B:95:0x0058, B:97:0x005e, B:98:0x0062, B:100:0x0068, B:102:0x0074, B:104:0x0080, B:107:0x0085, B:109:0x008d, B:111:0x0091, B:114:0x009e, B:116:0x00af, B:119:0x00ba, B:122:0x00ca, B:123:0x00ce, B:117:0x00b4, B:121:0x00c7, B:81:0x0021), top: B:135:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        ImmutableList immutableList;
        ThreadKey threadKey;
        ImageUrl imageUrlA00;
        Boolean boolBZU;
        if (this.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.imagine.editwithaiforuserimagesmenuitem.EditWithAiForUserImagesMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A01;
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC22360AkL.A0x(0, 1, context, message, fbUserSession);
                        boolean z = false;
                        if (threadSummary == null || message.A04() != C2A9.A0N || (immutableList = message.A10) == null || immutableList.isEmpty() || !((Attachment) AbstractC12100Xa.A0U(immutableList)).A0Q || AbstractC182408iA.A05(message) || AbstractC31971Xk.A00(context)) {
                            obj = C1Y5.A03;
                            this.A0f = obj;
                        } else {
                            Iterator<E> it = immutableList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    Attachment attachment = (Attachment) it.next();
                                    if (attachment.A04 != EnumC55002cn.IMAGE || (imageUrlA00 = attachment.A07.A03.A00(C2d6.A02)) == null || imageUrlA00.A02 == null) {
                                        break;
                                    }
                                } else {
                                    if (threadSummary.A0i.A17() && (threadKey = threadSummary.A0g) != null) {
                                        if (C1289065j.A01(AbstractC165617oR.A0j(threadKey), threadSummary.A06)) {
                                            z = true;
                                        }
                                    }
                                    C272118f.A01(16759);
                                    C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                                    boolean zA0B = C2A7.A0B(fbUserSession, message);
                                    ThreadKey threadKey2 = message.A0V;
                                    if (zA0B ? c34781eiA0U.A1L(fbUserSession, threadKey2, z) : c34781eiA0U.A1K(fbUserSession, threadKey2, z)) {
                                        EditWithAiForUserImagesMenuItemImplementation editWithAiForUserImagesMenuItemImplementation = new EditWithAiForUserImagesMenuItemImplementation();
                                        editWithAiForUserImagesMenuItemImplementation.A00 = fbUserSession;
                                        editWithAiForUserImagesMenuItemImplementation.A01 = message;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        this.A0D = editWithAiForUserImagesMenuItemImplementation;
                                        obj = C1Y5.A02;
                                    }
                                }
                            }
                            obj = C1Y5.A03;
                            this.A0f = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0f != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #2 {Exception -> 0x0061, blocks: (B:46:0x0012, B:48:0x0016, B:50:0x001c, B:53:0x0027, B:55:0x0037, B:58:0x0042, B:60:0x0048, B:62:0x0055, B:66:0x005e, B:64:0x005b, B:65:0x005c, B:51:0x0021), top: B:78:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.imagine.imaginememenuitem.ImagineMeMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A03;
                        Message message = this.A06;
                        C24750yX.A0G(message, 1);
                        if (AbstractC182408iA.A0A(message) || C118395hd.A00.A04(message)) {
                            C272118f.A01(67762);
                            if (C34781ei.A0K()) {
                                C24750yX.A0G(fbUserSession, 1);
                                ImagineMeMenuItemPluginImplementation imagineMeMenuItemPluginImplementation = new ImagineMeMenuItemPluginImplementation();
                                imagineMeMenuItemPluginImplementation.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0E = imagineMeMenuItemPluginImplementation;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0g = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0g != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0069 A[Catch: Exception -> 0x008f, all -> 0x0095, TryCatch #0 {Exception -> 0x008f, blocks: (B:56:0x0012, B:58:0x0016, B:60:0x001c, B:63:0x0027, B:65:0x0039, B:67:0x003d, B:69:0x0043, B:71:0x0047, B:74:0x0055, B:76:0x005b, B:80:0x006e, B:82:0x0074, B:84:0x0080, B:86:0x008a, B:79:0x006b, B:78:0x0069, B:61:0x0021), top: B:98:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        boolean z;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        Boolean boolBZU;
        if (this.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.aibot.core.imagine.reimaginemenuitem.AiBotReimagineContextMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1K(message, fbUserSession);
                        C271818c c271818cA00 = C271818c.A00(67762);
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A17() || (threadKey2 = threadSummary.A0g) == null) {
                            z = false;
                            if ((AbstractC182408iA.A08(message) || !((C34781ei) c271818cA00.get()).A1P(message.A0V, z)) && AbstractC182408iA.A04(message) && ((C34781ei) c271818cA00.get()).A0t()) {
                                AiBotReimagineContextMenuItem aiBotReimagineContextMenuItem = new AiBotReimagineContextMenuItem();
                                aiBotReimagineContextMenuItem.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0F = aiBotReimagineContextMenuItem;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0h = obj;
                        } else {
                            boolean zA01 = C1289065j.A01(AbstractC165617oR.A0j(threadKey2), threadSummary.A06);
                            z = true;
                            if (!zA01) {
                            }
                            if (AbstractC182408iA.A08(message)) {
                                AiBotReimagineContextMenuItem aiBotReimagineContextMenuItem2 = new AiBotReimagineContextMenuItem();
                                aiBotReimagineContextMenuItem2.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0F = aiBotReimagineContextMenuItem2;
                                obj = C1Y5.A02;
                                this.A0h = obj;
                            } else {
                                AiBotReimagineContextMenuItem aiBotReimagineContextMenuItem22 = new AiBotReimagineContextMenuItem();
                                aiBotReimagineContextMenuItem22.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0F = aiBotReimagineContextMenuItem22;
                                obj = C1Y5.A02;
                                this.A0h = obj;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0h = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0h != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x008b A[Catch: Exception -> 0x0095, all -> 0x009b, TRY_ENTER, TryCatch #1 {Exception -> 0x0095, blocks: (B:46:0x0016, B:48:0x001a, B:50:0x0020, B:58:0x003a, B:60:0x004c, B:63:0x0062, B:66:0x008e, B:67:0x0092, B:61:0x005c, B:65:0x008b, B:51:0x0025, B:53:0x002b, B:55:0x002f, B:56:0x0034), top: B:79:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(156);
            c1ye.A02("messaging.aibot.feedback.badfeedbackmenuitem.AIBotBadFeedbackContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178028Yl.A00 != i || (bool = AbstractC178028Yl.A01) == null) ? AbstractC178028Yl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C18O.A1M(message, 0, fbUserSession);
                        if (AbstractC182408iA.A06(message) ? C18N.A1X(C273418w.A09(AIBotBadFeedbackContextMenuItemPluginImplementation.A07), 36321636479157999L) : AbstractC182408iA.A07(message)) {
                            C24750yX.A0G(context, 1);
                            AIBotBadFeedbackContextMenuItemPluginImplementation aIBotBadFeedbackContextMenuItemPluginImplementation = new AIBotBadFeedbackContextMenuItemPluginImplementation();
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A00 = context;
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A05 = message;
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A06 = threadSummary;
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A01 = fbUserSession;
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A04 = AbstractC165607oQ.A0M();
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A03 = C273318u.A00(69311);
                            aIBotBadFeedbackContextMenuItemPluginImplementation.A02 = AbstractC22354AkF.A0G();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0G = aIBotBadFeedbackContextMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0i = obj;
                    }
                } catch (Exception e) {
                    this.A0i = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0i != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x008b A[Catch: Exception -> 0x0095, all -> 0x009b, TRY_ENTER, TryCatch #1 {Exception -> 0x0095, blocks: (B:46:0x0016, B:48:0x001a, B:50:0x0020, B:58:0x003a, B:60:0x004c, B:63:0x0062, B:66:0x008e, B:67:0x0092, B:61:0x005c, B:65:0x008b, B:51:0x0025, B:53:0x002b, B:55:0x002f, B:56:0x0034), top: B:79:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(156);
            c1ye.A02("messaging.aibot.feedback.goodfeedbackmenuitem.AIBotFeedbackContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178028Yl.A00 != i || (bool = AbstractC178028Yl.A01) == null) ? AbstractC178028Yl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C18O.A1M(message, 0, fbUserSession);
                        if (AbstractC182408iA.A06(message) ? C18N.A1X(C273418w.A09(AIBotFeedbackContextMenuItemPluginImplementation.A07), 36321636479157999L) : AbstractC182408iA.A07(message)) {
                            C24750yX.A0G(context, 1);
                            AIBotFeedbackContextMenuItemPluginImplementation aIBotFeedbackContextMenuItemPluginImplementation = new AIBotFeedbackContextMenuItemPluginImplementation();
                            aIBotFeedbackContextMenuItemPluginImplementation.A00 = context;
                            aIBotFeedbackContextMenuItemPluginImplementation.A05 = message;
                            aIBotFeedbackContextMenuItemPluginImplementation.A06 = threadSummary;
                            aIBotFeedbackContextMenuItemPluginImplementation.A01 = fbUserSession;
                            aIBotFeedbackContextMenuItemPluginImplementation.A04 = AbstractC165607oQ.A0M();
                            aIBotFeedbackContextMenuItemPluginImplementation.A03 = C273318u.A00(69311);
                            aIBotFeedbackContextMenuItemPluginImplementation.A02 = AbstractC22354AkF.A0G();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = aIBotFeedbackContextMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0j = obj;
                    }
                } catch (Exception e) {
                    this.A0j = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0j != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0058 A[Catch: Exception -> 0x00b4, all -> 0x00ba, TryCatch #1 {Exception -> 0x00b4, blocks: (B:70:0x0012, B:72:0x0016, B:74:0x001c, B:82:0x0036, B:84:0x0042, B:101:0x007d, B:103:0x0081, B:105:0x0085, B:107:0x0092, B:109:0x00af, B:92:0x005a, B:87:0x0049, B:89:0x0052, B:93:0x005d, B:94:0x0061, B:96:0x0067, B:98:0x0075, B:91:0x0058, B:75:0x0021, B:77:0x0027, B:79:0x002b, B:80:0x0030), top: B:121:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.avatar.avatardetail.contextmenu.avatardetail.AvatarDetailMenuItem");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.avatar.avatardetail.plugins.contextmenu.AvatarDetailContextMenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33565Frj.A00 != i || (bool = AbstractC33565Frj.A01) == null) ? AbstractC33565Frj.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        C24750yX.A0G(message, 0);
                        String str = message.A1Y;
                        if (str == null || str.length() <= 0) {
                            ImmutableList immutableList = message.A10;
                            C24750yX.A0C(immutableList);
                            if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
                                Iterator<E> it = immutableList.iterator();
                                while (it.hasNext()) {
                                    Attachment attachment = (Attachment) it.next();
                                    if (attachment.A01 <= 0 || attachment.A04 != EnumC55002cn.STICKER) {
                                    }
                                }
                            }
                            obj = C1Y5.A03;
                            this.A0k = obj;
                        }
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || threadSummary.A13 == null) {
                            obj = C1Y5.A03;
                            this.A0k = obj;
                        } else {
                            C141846kI c141846kI = AbstractC141836kH.A00;
                            C2M9 c2m9 = threadKey.A06;
                            C24750yX.A0B(c2m9);
                            if (c141846kI.A01(c2m9)) {
                                FbUserSession fbUserSession = this.A03;
                                Context context = this.A01;
                                C18O.A1M(fbUserSession, 1, context);
                                AvatarDetailMenuItem avatarDetailMenuItem = new AvatarDetailMenuItem();
                                avatarDetailMenuItem.A01 = fbUserSession;
                                avatarDetailMenuItem.A03 = message;
                                avatarDetailMenuItem.A04 = threadSummary;
                                avatarDetailMenuItem.A00 = context;
                                avatarDetailMenuItem.A02 = AbstractC165607oQ.A0M();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0I = avatarDetailMenuItem;
                                obj = C1Y5.A02;
                            }
                            this.A0k = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0k != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0073 A[Catch: Exception -> 0x0177, all -> 0x017d, TryCatch #0 {Exception -> 0x0177, blocks: (B:97:0x0014, B:99:0x0018, B:101:0x001e, B:109:0x0038, B:111:0x0069, B:113:0x006d, B:117:0x0079, B:119:0x0084, B:120:0x008d, B:125:0x0098, B:127:0x00a1, B:129:0x00aa, B:131:0x00b6, B:133:0x00be, B:135:0x00c2, B:137:0x00c6, B:140:0x00cf, B:142:0x00d5, B:145:0x00e5, B:147:0x00e9, B:149:0x00f1, B:151:0x00f7, B:153:0x00fd, B:155:0x0103, B:157:0x0109, B:159:0x010f, B:162:0x011d, B:164:0x0125, B:166:0x0137, B:168:0x0171, B:116:0x0075, B:115:0x0073, B:102:0x0023, B:104:0x0029, B:106:0x002d, B:107:0x0032), top: B:180:0x0014, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        C2M9 c2m9;
        ThreadKey threadKey2;
        Boolean boolBZU;
        if (this.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.bump.bump.contextmenu.BumpMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.bump.plugins.bump.BumpKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C8Z4.A00 != i || (bool = C8Z4.A01) == null) ? C8Z4.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        AbstractC93754aD.A1N(message, capabilities, 1);
                        C24750yX.A0G(fbUserSession, 4);
                        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68163);
                        C271918d c271918dA00 = C271918d.A00(67778);
                        C29931Lm c29931LmA0J = ECF.A0J(fbUserSession, 68022);
                        C271918d c271918dA002 = C271918d.A00(67550);
                        if (threadSummary == null || (threadKey2 = threadSummary.A0i) == null || !threadKey2.A1J()) {
                            if (((C182648ig) AbstractC272018e.A05(67775)).A01(threadSummary, c33901cz != null ? (User) c33901cz.A02("otherUser", null) : null) || threadSummary == null) {
                                obj = C1Y5.A03;
                                this.A0l = obj;
                            } else {
                                c271918dA002.get();
                                if (!C52982Xy.A00(threadSummary)) {
                                    c271918dA002.get();
                                    if (!C2P5.A0G(threadSummary) && ((C8Z1) c29931LmA0L.get()).A04(message) && message.A04() == C2A9.A0N && (((threadKey = message.A0V) == null || (c2m9 = threadKey.A06) == null || !c2m9.equals(C2M9.A0B)) && ((!C2A7.A0d(message) || C18N.A1X(ECG.A0e(c271918dA00), 36317324332118358L)) && !threadSummary.A2c && C24750yX.areEqual(threadSummary.A0i, threadKey) && !C2A7.A0L(message) && !C2A7.A0Y(message) && !C2A7.A0P(message) && !C2A7.A0u(message) && ((!AbstractC52392Tx.A00(threadSummary) || !threadSummary.Adv().equals(C2MO.A01)) && capabilities.A00(42))))) {
                                        c29931LmA0J.get();
                                        if (!C18N.A1X(C1CO.A08(), 36326163374693331L)) {
                                            C24750yX.A0G(context, 4);
                                            BumpMenuItemPluginImplementation bumpMenuItemPluginImplementation = new BumpMenuItemPluginImplementation();
                                            bumpMenuItemPluginImplementation.A07 = message;
                                            bumpMenuItemPluginImplementation.A08 = threadSummary;
                                            bumpMenuItemPluginImplementation.A01 = fbUserSession;
                                            bumpMenuItemPluginImplementation.A00 = context;
                                            bumpMenuItemPluginImplementation.A04 = AbstractC165607oQ.A0M();
                                            bumpMenuItemPluginImplementation.A06 = AbstractC29061Hl.A02(fbUserSession, 49653);
                                            bumpMenuItemPluginImplementation.A05 = C27791Ba.A00(context, 69572);
                                            bumpMenuItemPluginImplementation.A03 = ECG.A0I();
                                            bumpMenuItemPluginImplementation.A02 = C273518x.A00(100191);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0J = bumpMenuItemPluginImplementation;
                                            obj = C1Y5.A02;
                                        }
                                        this.A0l = obj;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0l = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0l != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0076 A[Catch: Exception -> 0x0080, all -> 0x0086, TRY_ENTER, TryCatch #0 {Exception -> 0x0080, blocks: (B:46:0x0016, B:48:0x001a, B:50:0x0020, B:58:0x003a, B:60:0x0054, B:62:0x005a, B:65:0x0079, B:66:0x007d, B:64:0x0076, B:51:0x0025, B:53:0x002b, B:55:0x002f, B:56:0x0034), top: B:78:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(158);
            c1ye.A02("messaging.business.feedback.badfeedbackmenuitem.BusinessResponseBadFeedbackContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179248bi.A00 != i || (bool = AbstractC179248bi.A01) == null) ? AbstractC179248bi.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        AbstractC93754aD.A1N(message, fbUserSession, 1);
                        if (C18N.A1X(C273418w.A09(BusinessResponseBadFeedbackContextMenuItemPluginImplementation.A05), 36324694495876926L) && AbstractC179258bk.A00(fbUserSession, message)) {
                            ThreadSummary threadSummary = this.A07;
                            C24750yX.A0G(context, 1);
                            BusinessResponseBadFeedbackContextMenuItemPluginImplementation businessResponseBadFeedbackContextMenuItemPluginImplementation = new BusinessResponseBadFeedbackContextMenuItemPluginImplementation();
                            businessResponseBadFeedbackContextMenuItemPluginImplementation.A00 = context;
                            businessResponseBadFeedbackContextMenuItemPluginImplementation.A03 = message;
                            businessResponseBadFeedbackContextMenuItemPluginImplementation.A04 = threadSummary;
                            businessResponseBadFeedbackContextMenuItemPluginImplementation.A01 = fbUserSession;
                            businessResponseBadFeedbackContextMenuItemPluginImplementation.A02 = AbstractC165607oQ.A0M();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0K = businessResponseBadFeedbackContextMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0m = obj;
                    }
                } catch (Exception e) {
                    this.A0m = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0m != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0076 A[Catch: Exception -> 0x0080, all -> 0x0086, TRY_ENTER, TryCatch #0 {Exception -> 0x0080, blocks: (B:46:0x0016, B:48:0x001a, B:50:0x0020, B:58:0x003a, B:60:0x0054, B:62:0x005a, B:65:0x0079, B:66:0x007d, B:64:0x0076, B:51:0x0025, B:53:0x002b, B:55:0x002f, B:56:0x0034), top: B:78:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0n == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(158);
            c1ye.A02("messaging.business.feedback.goodfeedbackmenuitem.BusinessResponseGoodFeedbackContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179248bi.A00 != i || (bool = AbstractC179248bi.A01) == null) ? AbstractC179248bi.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        Context context = this.A01;
                        AbstractC93754aD.A1N(message, fbUserSession, 1);
                        if (C18N.A1X(C273418w.A09(BusinessResponseGoodFeedbackContextMenuItemPluginImplementation.A05), 36324694495876926L) && AbstractC179258bk.A00(fbUserSession, message)) {
                            ThreadSummary threadSummary = this.A07;
                            C24750yX.A0G(context, 1);
                            BusinessResponseGoodFeedbackContextMenuItemPluginImplementation businessResponseGoodFeedbackContextMenuItemPluginImplementation = new BusinessResponseGoodFeedbackContextMenuItemPluginImplementation();
                            businessResponseGoodFeedbackContextMenuItemPluginImplementation.A00 = context;
                            businessResponseGoodFeedbackContextMenuItemPluginImplementation.A03 = message;
                            businessResponseGoodFeedbackContextMenuItemPluginImplementation.A04 = threadSummary;
                            businessResponseGoodFeedbackContextMenuItemPluginImplementation.A01 = fbUserSession;
                            businessResponseGoodFeedbackContextMenuItemPluginImplementation.A02 = AbstractC165607oQ.A0M();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0L = businessResponseGoodFeedbackContextMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0n = obj;
                    }
                } catch (Exception e) {
                    this.A0n = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0n != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0088 A[Catch: Exception -> 0x008d, all -> 0x0093, TryCatch #1 {Exception -> 0x008d, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:57:0x0036, B:59:0x0047, B:61:0x004d, B:63:0x005d, B:65:0x008a, B:64:0x0088, B:50:0x0021, B:52:0x0027, B:54:0x002b, B:55:0x0030), top: B:77:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0o == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.inthreadtranslation.toggletranslationmenuitem.MessagingInThreadToggleTranslationMenuItemImpl");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.CommunitymessagingInthreadtranslationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183688ke.A00 != i || (bool = AbstractC183688ke.A01) == null) ? AbstractC183688ke.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(message, 0);
                        C24750yX.A0H(capabilities, 1, fbUserSession);
                        ThreadKey threadKey = message.A0V;
                        if (threadKey == null || !threadKey.A1H()) {
                            obj = C1Y5.A03;
                            this.A0o = obj;
                        } else {
                            C272118f.A01(68275);
                            if (C8Z8.A00(message).AZd(message, capabilities)) {
                                Context context = this.A01;
                                C33901cz c33901cz = this.A0B;
                                InterfaceC187048r6 interfaceC187048r6 = this.A05;
                                C18O.A1O(context, 1, interfaceC187048r6);
                                MessagingInThreadToggleTranslationMenuItemImpl messagingInThreadToggleTranslationMenuItemImpl = new MessagingInThreadToggleTranslationMenuItemImpl();
                                messagingInThreadToggleTranslationMenuItemImpl.A00 = context;
                                messagingInThreadToggleTranslationMenuItemImpl.A03 = message;
                                messagingInThreadToggleTranslationMenuItemImpl.A05 = capabilities;
                                messagingInThreadToggleTranslationMenuItemImpl.A06 = c33901cz;
                                messagingInThreadToggleTranslationMenuItemImpl.A01 = fbUserSession;
                                messagingInThreadToggleTranslationMenuItemImpl.A02 = interfaceC187048r6;
                                C272118f.A01(68275);
                                messagingInThreadToggleTranslationMenuItemImpl.A04 = C8Z8.A00(message);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0M = messagingInThreadToggleTranslationMenuItemImpl;
                                obj = C1Y5.A02;
                            }
                            this.A0o = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0o = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0o != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x008b A[Catch: Exception -> 0x012a, all -> 0x0130, TryCatch #2 {Exception -> 0x012a, blocks: (B:91:0x0012, B:93:0x0016, B:95:0x001c, B:109:0x0064, B:112:0x0081, B:114:0x0085, B:118:0x0091, B:120:0x0099, B:122:0x009f, B:124:0x00a3, B:126:0x00a9, B:128:0x00ad, B:131:0x00b4, B:133:0x00ba, B:136:0x00c2, B:138:0x00c8, B:141:0x00d5, B:143:0x00e0, B:144:0x00e9, B:146:0x00ef, B:148:0x0101, B:151:0x011d, B:117:0x008d, B:116:0x008b, B:96:0x0021, B:98:0x0027, B:100:0x002b, B:101:0x0030, B:107:0x005c, B:104:0x0036, B:106:0x0059, B:155:0x0126, B:156:0x0129), top: B:168:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0p == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.polls.pollcreationmenuitem.impl.PollCreationMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.polls.plugins.pollcreationmenuitem.PollCreationMenuItemKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRD.A00;
                        if (i2 != i || (bool = FRD.A01) == null) {
                            if (FRD.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.polls.pollcreationmenuitem.PollCreationMenuItemKillSwitch");
                                try {
                                    try {
                                        C272118f.A01(82426);
                                        FRD.A01 = C18P.A0b(C1CO.A0A(C1BN.A02()), 36321503335171728L);
                                        FRD.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FRD.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = this.A03;
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0B;
                        Context context = this.A01;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0H(message, 1, capabilities);
                        if (capabilities.A00(36) && ((threadSummary == null || (threadKey = threadSummary.A0i) == null || threadKey.A1H()) && message.A04() == C2A9.A0N && C2A7.A0H(message) && message.A09 == null && !C2A7.A0D(message) && (((immutableList = message.A19) == null || immutableList.isEmpty()) && !C2A7.A0F(message) && !C2A7.A0u(message) && (threadSummary == null || !AbstractC52392Tx.A00(threadSummary) || !threadSummary.Adv().equals(C2MO.A01))))) {
                            if (!((C182648ig) AbstractC272018e.A05(67775)).A01(threadSummary, c33901cz != null ? (User) c33901cz.A02("otherUser", null) : null) && C18N.A1X(ECG.A0d(82426), 36321503335171728L)) {
                                C24750yX.A0G(context, 1);
                                PollCreationMenuItemPluginImplementation pollCreationMenuItemPluginImplementation = new PollCreationMenuItemPluginImplementation();
                                pollCreationMenuItemPluginImplementation.A00 = context;
                                pollCreationMenuItemPluginImplementation.A04 = threadSummary;
                                pollCreationMenuItemPluginImplementation.A03 = message;
                                pollCreationMenuItemPluginImplementation.A01 = fbUserSession;
                                pollCreationMenuItemPluginImplementation.A02 = AbstractC165607oQ.A0M();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0N = pollCreationMenuItemPluginImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0p = obj;
                        } else {
                            obj = C1Y5.A03;
                            this.A0p = obj;
                        }
                    }
                } catch (Exception e2) {
                    this.A0p = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0p != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0068 A[Catch: Exception -> 0x00ef, all -> 0x00f5, TryCatch #0 {Exception -> 0x00ef, blocks: (B:90:0x0012, B:92:0x0016, B:94:0x001c, B:108:0x0051, B:110:0x005e, B:112:0x0062, B:116:0x006e, B:118:0x0074, B:120:0x0078, B:122:0x007e, B:124:0x0082, B:139:0x00bb, B:141:0x00c1, B:137:0x00a8, B:145:0x00ca, B:147:0x00e3, B:115:0x006a, B:126:0x0088, B:128:0x008e, B:130:0x0092, B:132:0x009a, B:134:0x00a2, B:135:0x00a4, B:114:0x0068, B:95:0x0021, B:97:0x0027, B:99:0x002b, B:100:0x0030, B:106:0x0049, B:103:0x0036, B:105:0x0046, B:151:0x00eb, B:152:0x00ee), top: B:164:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A0q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.sharing.sharetogroupmenuitem.impl.ShareToGroupMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.sharing.plugins.sharetogroupmenuitem.CommunitymessagingSharingSharetogroupmenuitemKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FRF.A00;
                        if (i2 != i || (bool = FRF.A01) == null) {
                            if (FRF.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.sharing.sharetogroupmenuitem.CommunitymessagingSharingSharetogroupmenuitemKillSwitch");
                                try {
                                    try {
                                        FRF.A01 = true;
                                        FRF.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = FRF.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC93754aD.A1L(message, fbUserSession);
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || threadKey.A17()) {
                            if (!C2A7.A0H(message) || message.A09 != null || C2A7.A0D(message) || (((immutableList = message.A19) != null && !immutableList.isEmpty()) || C2A7.A0F(message) || C2A7.A0u(message))) {
                                if (!C2A7.A0H(message) && message.A09 == null) {
                                    ImmutableList immutableList2 = message.A10;
                                    if (immutableList2.size() == 1) {
                                        Attachment attachment = (Attachment) AbstractC12100Xa.A0V(immutableList2);
                                        if ((attachment != null ? attachment.A04 : null) == EnumC55002cn.IMAGE) {
                                        }
                                    }
                                }
                                obj = C1Y5.A03;
                                this.A0q = obj;
                            }
                            if (C18N.A1X(ECG.A0d(68201), 36321688018831354L)) {
                                C24750yX.A0G(context, 1);
                                ShareToGroupMenuItemPluginImplementation shareToGroupMenuItemPluginImplementation = new ShareToGroupMenuItemPluginImplementation();
                                shareToGroupMenuItemPluginImplementation.A00 = context;
                                shareToGroupMenuItemPluginImplementation.A03 = message;
                                shareToGroupMenuItemPluginImplementation.A04 = threadSummary;
                                shareToGroupMenuItemPluginImplementation.A01 = fbUserSession;
                                shareToGroupMenuItemPluginImplementation.A02 = AbstractC165607oQ.A0M();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0O = shareToGroupMenuItemPluginImplementation;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0q = obj;
                        }
                    }
                } catch (Exception e2) {
                    this.A0q = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0069 A[Catch: Exception -> 0x006e, all -> 0x0074, TryCatch #0 {Exception -> 0x006e, blocks: (B:44:0x0012, B:46:0x0016, B:48:0x001c, B:56:0x0036, B:58:0x0054, B:60:0x0064, B:62:0x006b, B:61:0x0069, B:49:0x0021, B:51:0x0027, B:53:0x002b, B:54:0x0030), top: B:74:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0r == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.threadedreplies.creation.createsubthreadmenuitem.CreateSubthreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.CommunitymessagingThreadedrepliesCreationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33577Frv.A00 != i || (bool = AbstractC33577Frv.A01) == null) ? AbstractC33577Frv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(context, 0);
                        AbstractC93764aE.A0j(1, message, capabilities, fbUserSession);
                        if (((C178718ai) C28231Dh.A01(context, 67746)).A01(fbUserSession, message, capabilities)) {
                            CreateSubthreadMenuItemImplementation createSubthreadMenuItemImplementation = new CreateSubthreadMenuItemImplementation();
                            createSubthreadMenuItemImplementation.A00 = context;
                            createSubthreadMenuItemImplementation.A02 = message;
                            createSubthreadMenuItemImplementation.A01 = fbUserSession;
                            createSubthreadMenuItemImplementation.A03 = capabilities;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0P = createSubthreadMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0r = obj;
                    }
                } catch (Exception e) {
                    this.A0r = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0r != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x007e A[Catch: Exception -> 0x0096, all -> 0x009c, TryCatch #1 {Exception -> 0x0096, blocks: (B:61:0x0012, B:63:0x0016, B:65:0x001c, B:73:0x0036, B:75:0x0057, B:76:0x0059, B:78:0x005d, B:83:0x0067, B:89:0x0072, B:91:0x007a, B:95:0x0083, B:94:0x0080, B:88:0x0071, B:93:0x007e, B:66:0x0021, B:68:0x0027, B:70:0x002b, B:71:0x0030), top: B:109:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0E() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0s == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.communitymessaging.threadedreplies.creation.viewsubthreadmenuitem.ViewSubthreadMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.threadedreplies.plugins.creation.CommunitymessagingThreadedrepliesCreationKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33577Frv.A00 != i || (bool = AbstractC33577Frv.A01) == null) ? AbstractC33577Frv.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        Message message = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0H(message, 1, fbUserSession);
                        C178718ai c178718ai = (C178718ai) C28231Dh.A01(context, 67746);
                        ThreadKey threadKey = message.A0V;
                        ThreadSummary threadSummaryA00 = c178718ai.A00(threadKey);
                        if ((threadKey != null ? threadKey.A06 : null) != C2M9.A09 || message.A0U == null) {
                            obj = C1Y5.A03;
                            this.A0s = obj;
                        } else {
                            C272118f.A01(67757);
                            if (C113005Rn.A00(fbUserSession) && (threadSummaryA00 == null || !threadSummaryA00.A0i.A17() || threadSummaryA00.A2W)) {
                                ViewSubthreadMenuItemImplementation viewSubthreadMenuItemImplementation = new ViewSubthreadMenuItemImplementation();
                                viewSubthreadMenuItemImplementation.A00 = context;
                                viewSubthreadMenuItemImplementation.A01 = fbUserSession;
                                viewSubthreadMenuItemImplementation.A02 = message;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0Q = viewSubthreadMenuItemImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A0s = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0s = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0s != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00cf A[Catch: Exception -> 0x0118, all -> 0x011e, TryCatch #0 {Exception -> 0x0118, blocks: (B:70:0x0016, B:72:0x001a, B:74:0x0020, B:82:0x003a, B:84:0x0064, B:86:0x007b, B:88:0x007f, B:89:0x0083, B:91:0x0091, B:93:0x0097, B:95:0x009f, B:97:0x00a5, B:99:0x00b1, B:105:0x00d2, B:107:0x00d8, B:109:0x00dc, B:111:0x00e2, B:113:0x00e6, B:114:0x0115, B:104:0x00cf, B:75:0x0025, B:77:0x002b, B:79:0x002f, B:80:0x0034), top: B:126:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        Boolean boolBZU;
        if (this.A0t == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(167);
            c1ye.A02("messaging.editmessage.editmessage.contextmenu.EditMessageMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C8YR.A00 != i || (bool = C8YR.A01) == null) ? C8YR.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        ThreadSummary threadSummary = this.A07;
                        AbstractC93764aE.A0j(1, fbUserSession, message, capabilities);
                        C8Z1 c8z1 = (C8Z1) C1C7.A05(fbUserSession, 68163);
                        C271918d c271918dA00 = C271918d.A00(67905);
                        C271918d c271918dA002 = C271918d.A00(147748);
                        if (c8z1.A04(message)) {
                            c271918dA002.get();
                            C178908b1 c178908b1 = (C178908b1) c271918dA00.get();
                            C24750yX.A0G(c178908b1, 0);
                            if (AbstractC29281Ij.A0A(AbstractC93734aB.A13(message))) {
                                obj = C1Y5.A03;
                                this.A0t = obj;
                            } else {
                                ParticipantInfo participantInfo = message.A0L;
                                if (C24750yX.areEqual(participantInfo != null ? participantInfo.A0G.f3830id : null, ECH.A0i(c178908b1.A01).A17) && c178908b1.A01(threadSummary) && capabilities.A00(194) && !C8ZZ.A00(message) && message.A0B().A00() == EnumC113145Sj.A0I && message.A1I.intValue() < C18N.A0B(AbstractC93744aC.A0L(c178908b1.A02), 36600968267830931L) && c178908b1.A00(message) && (((immutableList = message.A16) == null || immutableList.isEmpty()) && message.A09 == null)) {
                                    C24750yX.A0G(context, 3);
                                    EditMessageMenuItemPluginImplementation editMessageMenuItemPluginImplementation = new EditMessageMenuItemPluginImplementation();
                                    editMessageMenuItemPluginImplementation.A01 = fbUserSession;
                                    editMessageMenuItemPluginImplementation.A05 = message;
                                    editMessageMenuItemPluginImplementation.A00 = context;
                                    editMessageMenuItemPluginImplementation.A07 = capabilities;
                                    editMessageMenuItemPluginImplementation.A06 = threadSummary;
                                    editMessageMenuItemPluginImplementation.A03 = C273318u.A00(100646);
                                    editMessageMenuItemPluginImplementation.A04 = AbstractC165607oQ.A0M();
                                    editMessageMenuItemPluginImplementation.A02 = C273318u.A00(147748);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0R = editMessageMenuItemPluginImplementation;
                                    obj = C1Y5.A02;
                                }
                                this.A0t = obj;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0t = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0t != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0037 A[Catch: Exception -> 0x0073, all -> 0x0079, TryCatch #1 {Exception -> 0x0073, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:56:0x003a, B:58:0x0052, B:59:0x0070, B:55:0x0037, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0G() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0u == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.nativepagereply.faq.contextmenu.BusinessInboxFAQContextMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.faq.NativepagereplyFaqKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AnonymousClass236.A00 != i || (bool = AnonymousClass236.A01) == null) ? AnonymousClass236.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        Message message = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0H(message, 1, fbUserSession);
                        if (((C179388bx) AbstractC272018e.A05(68087)).A00(fbUserSession, message)) {
                            C24750yX.A0G(context, 1);
                            BusinessInboxFAQContextMenuItemImplementation businessInboxFAQContextMenuItemImplementation = new BusinessInboxFAQContextMenuItemImplementation();
                            businessInboxFAQContextMenuItemImplementation.A00 = context;
                            businessInboxFAQContextMenuItemImplementation.A01 = fbUserSession;
                            businessInboxFAQContextMenuItemImplementation.A03 = message;
                            businessInboxFAQContextMenuItemImplementation.A02 = AbstractC29061Hl.A02(fbUserSession, 67625);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0S = businessInboxFAQContextMenuItemImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0u = obj;
                    }
                } catch (Exception e) {
                    this.A0u = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0u != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x00ba A[Catch: Exception -> 0x00c4, all -> 0x00ca, TRY_ENTER, TryCatch #1 {Exception -> 0x00c4, blocks: (B:55:0x0016, B:57:0x001a, B:59:0x0020, B:67:0x003a, B:69:0x0046, B:71:0x0059, B:73:0x005f, B:75:0x0063, B:77:0x0069, B:79:0x0078, B:81:0x0086, B:84:0x00bd, B:85:0x00c1, B:83:0x00ba, B:60:0x0025, B:62:0x002b, B:64:0x002f, B:65:0x0034), top: B:97:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0H() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ImmutableList immutableList;
        Boolean boolBZU;
        if (this.A0v == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(88);
            c1ye.A02("messaging.nativepagereply.savedreplies.contextmenu.SavedRepliesContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180108dR.A00 != i || (bool = AbstractC180108dR.A01) == null) ? AbstractC180108dR.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        if (!ThreadKey.A0l(message.A0V)) {
                            C179388bx c179388bx = (C179388bx) AbstractC272018e.A05(68087);
                            C24750yX.A0G(fbUserSession, 0);
                            if (!c179388bx.A00(fbUserSession, message) && C2A7.A0H(message) && (((immutableList = message.A10) == null || immutableList.isEmpty()) && C18N.A1X(C1CO.A08(), 2342157103730401358L) && ((C2AO) C273418w.A0D(c179388bx.A02)).A0C())) {
                                SavedRepliesContextMenuItemPluginImplementation savedRepliesContextMenuItemPluginImplementation = new SavedRepliesContextMenuItemPluginImplementation();
                                savedRepliesContextMenuItemPluginImplementation.A04 = C271818c.A00(16710);
                                savedRepliesContextMenuItemPluginImplementation.A03 = AbstractC93744aC.A0F();
                                savedRepliesContextMenuItemPluginImplementation.A05 = C271818c.A00(100955);
                                savedRepliesContextMenuItemPluginImplementation.A02 = C271818c.A00(100696);
                                savedRepliesContextMenuItemPluginImplementation.A01 = C271918d.A00(100695);
                                savedRepliesContextMenuItemPluginImplementation.A00 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0T = savedRepliesContextMenuItemPluginImplementation;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            this.A0v = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A0v = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0v != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x005d A[Catch: Exception -> 0x00da, all -> 0x00e0, TryCatch #1 {Exception -> 0x00da, blocks: (B:48:0x0015, B:50:0x0019, B:52:0x001f, B:58:0x0037, B:60:0x0054, B:62:0x005d, B:65:0x0065, B:69:0x006e, B:71:0x0074, B:68:0x006b, B:67:0x0069, B:53:0x0024, B:55:0x002c, B:56:0x0031), top: B:83:0x0015, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0069 A[Catch: Exception -> 0x00da, all -> 0x00e0, TryCatch #1 {Exception -> 0x00da, blocks: (B:48:0x0015, B:50:0x0019, B:52:0x001f, B:58:0x0037, B:60:0x0054, B:62:0x005d, B:65:0x0065, B:69:0x006e, B:71:0x0074, B:68:0x006b, B:67:0x0069, B:53:0x0024, B:55:0x002c, B:56:0x0031), top: B:83:0x0015, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0I() {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (this.A0w == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(6);
            c1ye.A02("messaging.pinnedmessages.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C8YY.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C8YY.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Message message = this.A06;
                        Context context = this.A01;
                        Capabilities capabilities = this.A0A;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        AbstractC165637oT.A11(0, message, capabilities, fbUserSession);
                        C271918d c271918dA00 = C271918d.A00(67849);
                        if (!capabilities.A00(172)) {
                            c271918dA00.get();
                            if (C34237GEd.A00(fbUserSession, threadSummary)) {
                                if (C2A7.A0P(message) || ((threadSummary != null && threadSummary.A2L) || C2TH.A04(threadSummary))) {
                                    obj = C1Y5.A03;
                                } else {
                                    C24750yX.A0G(context, 1);
                                    PinMessageV2ContextMenuItemPluginImplementation pinMessageV2ContextMenuItemPluginImplementation = new PinMessageV2ContextMenuItemPluginImplementation();
                                    pinMessageV2ContextMenuItemPluginImplementation.A00 = context;
                                    pinMessageV2ContextMenuItemPluginImplementation.A01 = fbUserSession;
                                    pinMessageV2ContextMenuItemPluginImplementation.A0B = message;
                                    pinMessageV2ContextMenuItemPluginImplementation.A04 = C273318u.A01(context, 100949);
                                    pinMessageV2ContextMenuItemPluginImplementation.A07 = C273318u.A00(82348);
                                    pinMessageV2ContextMenuItemPluginImplementation.A09 = C273318u.A00(66990);
                                    pinMessageV2ContextMenuItemPluginImplementation.A05 = AbstractC22354AkF.A0O();
                                    pinMessageV2ContextMenuItemPluginImplementation.A08 = AbstractC29061Hl.A02(fbUserSession, 100946);
                                    pinMessageV2ContextMenuItemPluginImplementation.A06 = AbstractC165607oQ.A0M();
                                    pinMessageV2ContextMenuItemPluginImplementation.A0A = ECG.A0O(context);
                                    pinMessageV2ContextMenuItemPluginImplementation.A0C = (C33864FxD) C1C7.A05(fbUserSession, 100948);
                                    pinMessageV2ContextMenuItemPluginImplementation.A03 = C273518x.A00(67425);
                                    pinMessageV2ContextMenuItemPluginImplementation.A02 = AbstractC22354AkF.A0S();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0U = pinMessageV2ContextMenuItemPluginImplementation;
                                    obj = C1Y5.A02;
                                }
                                this.A0w = obj;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0w = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0w != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x006a A[Catch: Exception -> 0x0119, all -> 0x011f, TryCatch #2 {Exception -> 0x0119, blocks: (B:96:0x0012, B:98:0x0016, B:100:0x001c, B:114:0x0051, B:116:0x005e, B:118:0x0062, B:123:0x0072, B:124:0x0074, B:126:0x007a, B:128:0x0082, B:130:0x008c, B:133:0x0098, B:135:0x009c, B:137:0x00a2, B:139:0x00a8, B:141:0x00ae, B:147:0x00ba, B:149:0x00cc, B:151:0x00da, B:153:0x00e2, B:155:0x00f1, B:157:0x010c, B:121:0x006c, B:120:0x006a, B:101:0x0021, B:103:0x0027, B:105:0x002b, B:106:0x0030, B:112:0x0049, B:109:0x0036, B:111:0x0046, B:161:0x0115, B:162:0x0118), top: B:178:0x0012, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0J() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        String str;
        String str2;
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        Boolean boolBZU;
        if (this.A0x == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.publicchats.contextmenu.sharemessagetostorycontextmenuitem.ShareMessageToStoryContextMenuItemImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.contextmenu.PublicchatsContextmenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32617FRp.A00;
                        if (i2 != i || (bool = AbstractC32617FRp.A01) == null) {
                            if (AbstractC32617FRp.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.publicchats.contextmenu.PublicchatsContextmenuKillSwitch");
                                try {
                                    try {
                                        AbstractC32617FRp.A01 = true;
                                        AbstractC32617FRp.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32617FRp.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        ThreadSummary threadSummary = this.A07;
                        Message message = this.A06;
                        FbUserSession fbUserSession = this.A03;
                        int iA04 = AbstractC93754aD.A04(message, fbUserSession, 1);
                        if (threadSummary != null) {
                            Capabilities capabilities = threadSummary.A13;
                            threadKey = (capabilities == null || !capabilities.A00(223)) ? threadSummary.A0i : null;
                            obj = C1Y5.A03;
                            this.A0x = obj;
                        }
                        if (ThreadKey.A0l(threadKey)) {
                            if (message.A04() != C2A9.A0N) {
                                ImmutableList immutableList = message.A18;
                                boolean z = true;
                                boolean zA1X = false;
                                if (!AbstractC165607oQ.A1a(immutableList)) {
                                    boolean z2 = AbstractC93734aB.A0r(immutableList, 0).A0R == C5VO.A0G;
                                    InterfaceC22304AjR interfaceC22304AjR = message.A09;
                                    if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c138736efAyI = c118265hNBG0.AyI()) == null || (c119085j7A0x = c138736efAyI.A0x()) == null || AbstractC165607oQ.A15(c119085j7A0x) == null) {
                                        z = false;
                                    }
                                    if (z2 || z) {
                                        try {
                                            str = C18N.A0D().getPackageManager().getPackageInfo("com.facebook.katana", 0).versionName;
                                        } catch (Exception unused) {
                                        }
                                        if (str != null && (str2 = C18N.A1b(AbstractC93744aC.A0x(str, "\\.", iA04), 0)[0]) != null) {
                                            if (Integer.parseInt(str2) > 533) {
                                                zA1X = C18N.A1X(C1CO.A08(), 36318990789262185L);
                                                if (zA1X) {
                                                }
                                                this.A0x = obj;
                                            }
                                        }
                                    }
                                    obj = C1Y5.A03;
                                    this.A0x = obj;
                                }
                            }
                            Context context = this.A01;
                            C24750yX.A0G(context, 1);
                            ShareMessageToStoryContextMenuItemImplementation shareMessageToStoryContextMenuItemImplementation = new ShareMessageToStoryContextMenuItemImplementation();
                            shareMessageToStoryContextMenuItemImplementation.A00 = context;
                            shareMessageToStoryContextMenuItemImplementation.A04 = threadSummary;
                            shareMessageToStoryContextMenuItemImplementation.A03 = message;
                            shareMessageToStoryContextMenuItemImplementation.A01 = fbUserSession;
                            shareMessageToStoryContextMenuItemImplementation.A02 = AbstractC165607oQ.A0M();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0V = shareMessageToStoryContextMenuItemImplementation;
                            obj = C1Y5.A02;
                            this.A0x = obj;
                        } else {
                            obj = C1Y5.A03;
                            this.A0x = obj;
                        }
                    }
                } catch (Exception e2) {
                    this.A0x = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0x != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0078 A[Catch: Exception -> 0x0094, all -> 0x009a, TryCatch #1 {Exception -> 0x0094, blocks: (B:50:0x0016, B:52:0x001a, B:54:0x0020, B:62:0x003a, B:65:0x0060, B:69:0x007d, B:71:0x0083, B:73:0x0089, B:75:0x0091, B:68:0x007a, B:67:0x0078, B:55:0x0025, B:57:0x002b, B:59:0x002f, B:60:0x0034), top: B:87:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0K() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(51);
            c1ye.A02("messaging.replies.replies.contextmenu.ReplyContextMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178608aU.A00 != i || (bool = AbstractC178608aU.A01) == null) ? AbstractC178608aU.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(message, 0);
                        C18O.A1M(capabilities, 1, fbUserSession);
                        Object obj = (!((C8Z1) AbstractC93734aB.A0L(fbUserSession, 68163).get()).A04(message) || (c33901cz != null && ((C182648ig) AbstractC272018e.A05(67775)).A01(threadSummary, (User) c33901cz.A02("otherUser", null))) || C2A7.A0P(message) || C2A7.A0u(message) || !capabilities.A00(42)) ? C1Y5.A03 : C1Y5.A02;
                        this.A0y = obj;
                    }
                } catch (Exception e) {
                    this.A0y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0089 A[Catch: Exception -> 0x008e, all -> 0x0094, TryCatch #0 {Exception -> 0x008e, blocks: (B:50:0x0012, B:52:0x0016, B:54:0x001c, B:62:0x0036, B:64:0x0040, B:66:0x0046, B:68:0x004c, B:70:0x0055, B:72:0x0060, B:74:0x008b, B:73:0x0089, B:55:0x0021, B:57:0x0027, B:59:0x002b, B:60:0x0030), top: B:86:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0L() {
        boolean zA00;
        Boolean bool;
        Object obj;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        Boolean boolBZU;
        if (this.A0z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.threadsubscriptions.plugin.contextmenu.impl.SubscribeMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadsubscriptions.plugin.plugins.contextmenu.ContextMenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33616Fsb.A00 != i || (bool = AbstractC33616Fsb.A01) == null) ? AbstractC33616Fsb.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        C24750yX.A0G(message, 0);
                        InterfaceC22304AjR interfaceC22304AjR = message.A09;
                        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || c118275hOA0y.A0t(-188060316) == null || !(!c118275hOA0y.getBooleanValue(978050325))) {
                            obj = C1Y5.A03;
                        } else {
                            Context context = this.A01;
                            FbUserSession fbUserSession = this.A03;
                            C24750yX.A0J(context, fbUserSession);
                            SubscribeMenuItemPluginImplementation subscribeMenuItemPluginImplementation = new SubscribeMenuItemPluginImplementation();
                            subscribeMenuItemPluginImplementation.A04 = message;
                            subscribeMenuItemPluginImplementation.A00 = context;
                            subscribeMenuItemPluginImplementation.A01 = fbUserSession;
                            subscribeMenuItemPluginImplementation.A03 = AbstractC165607oQ.A0M();
                            subscribeMenuItemPluginImplementation.A02 = C273318u.A00(82520);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0W = subscribeMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A0z = obj;
                    }
                } catch (Exception e) {
                    this.A0z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0z != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0087 A[Catch: Exception -> 0x008c, all -> 0x0092, TryCatch #1 {Exception -> 0x008c, blocks: (B:49:0x0012, B:51:0x0016, B:53:0x001c, B:61:0x0036, B:63:0x0040, B:65:0x0046, B:67:0x004c, B:69:0x0055, B:71:0x005e, B:73:0x0089, B:72:0x0087, B:54:0x0021, B:56:0x0027, B:58:0x002b, B:59:0x0030), top: B:85:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0M() {
        boolean zA00;
        Boolean bool;
        Object obj;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        Boolean boolBZU;
        if (this.A10 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.threadsubscriptions.plugin.contextmenu.unsubscribeimpl.UnsubscribeMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadsubscriptions.plugin.plugins.contextmenu.ContextMenuKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33616Fsb.A00 != i || (bool = AbstractC33616Fsb.A01) == null) ? AbstractC33616Fsb.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        C24750yX.A0G(message, 0);
                        InterfaceC22304AjR interfaceC22304AjR = message.A09;
                        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || c118275hOA0y.A0t(-188060316) == null || !c118275hOA0y.getBooleanValue(978050325)) {
                            obj = C1Y5.A03;
                        } else {
                            FbUserSession fbUserSession = this.A03;
                            Context context = this.A01;
                            C24750yX.A0J(fbUserSession, context);
                            UnsubscribeMenuItemPluginImplementation unsubscribeMenuItemPluginImplementation = new UnsubscribeMenuItemPluginImplementation();
                            unsubscribeMenuItemPluginImplementation.A04 = message;
                            unsubscribeMenuItemPluginImplementation.A01 = fbUserSession;
                            unsubscribeMenuItemPluginImplementation.A00 = context;
                            unsubscribeMenuItemPluginImplementation.A03 = AbstractC165607oQ.A0M();
                            unsubscribeMenuItemPluginImplementation.A02 = C273318u.A00(82520);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0X = unsubscribeMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        }
                        this.A10 = obj;
                    }
                } catch (Exception e) {
                    this.A10 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A10 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0057 A[Catch: Exception -> 0x00c1, all -> 0x00c7, TryCatch #1 {Exception -> 0x00c1, blocks: (B:46:0x0012, B:48:0x0016, B:50:0x001c, B:58:0x0036, B:61:0x004f, B:65:0x005c, B:67:0x007e, B:64:0x0059, B:63:0x0057, B:51:0x0021, B:53:0x0027, B:55:0x002b, B:56:0x0030), top: B:79:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0N() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A11 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.threadview.contextmenuitems.copyitem.CopyMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadview.plugins.contextmenuitems.ThreadviewContextmenuitemsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33617Fsc.A00 != i || (bool = AbstractC33617Fsc.A01) == null) ? AbstractC33617Fsc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        ThreadSummary threadSummary = this.A07;
                        C33901cz c33901cz = this.A0B;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(message, 0);
                        C18O.A1M(capabilities, 1, fbUserSession);
                        if (C2A7.A0u(message) || (threadSummary != null && ThreadKey.A0k(threadSummary.A0i))) {
                            obj = C1Y5.A03;
                            this.A11 = obj;
                        } else {
                            C272118f.A01(68275);
                            InterfaceC36394HQt interfaceC36394HQtA00 = C8Z8.A00(message);
                            if (!AbstractC29281Ij.A0A(C2A7.A07(fbUserSession, message, Boolean.valueOf(interfaceC36394HQtA00.Azi(fbUserSession, message, capabilities, interfaceC36394HQtA00.CgX(message, c33901cz)))))) {
                                Context context = this.A01;
                                C24750yX.A0G(context, 1);
                                CopyMenuItemPluginImplementation copyMenuItemPluginImplementation = new CopyMenuItemPluginImplementation();
                                copyMenuItemPluginImplementation.A01 = context;
                                copyMenuItemPluginImplementation.A06 = message;
                                copyMenuItemPluginImplementation.A07 = capabilities;
                                copyMenuItemPluginImplementation.A08 = c33901cz;
                                copyMenuItemPluginImplementation.A02 = fbUserSession;
                                Object systemService = context.getSystemService("clipboard");
                                C24750yX.A0K(systemService, AnonymousClass000.A00(3));
                                copyMenuItemPluginImplementation.A00 = (ClipboardManager) systemService;
                                copyMenuItemPluginImplementation.A05 = ECG.A0O(context);
                                copyMenuItemPluginImplementation.A03 = C273318u.A00(100646);
                                copyMenuItemPluginImplementation.A04 = AbstractC165607oQ.A0M();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0Y = copyMenuItemPluginImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A11 = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A11 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A11 != C1Y5.A03;
    }

    private boolean A0O() {
        int i;
        if (this.A12 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.threadview.contextmenuitems.debugitem.MessageDebugMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if ((c4h2 == null || c4h2.BZU("com.facebook.messaging.threadview.plugins.contextmenuitems.ThreadviewContextmenuitemsKillSwitch") == null) && (AbstractC33617Fsc.A00 != (i = C1Y5.A00) || AbstractC33617Fsc.A01 == null)) {
                        AbstractC33617Fsc.A00(c1ye, atomicIntegerA15, i);
                    }
                    this.A12 = C1Y5.A03;
                } catch (Exception e) {
                    this.A12 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A12 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0 A[Catch: Exception -> 0x00da, all -> 0x00e0, TRY_ENTER, TryCatch #1 {Exception -> 0x00da, blocks: (B:51:0x0012, B:53:0x0016, B:55:0x001c, B:63:0x0036, B:65:0x005b, B:67:0x006a, B:69:0x0072, B:71:0x0080, B:73:0x008e, B:76:0x00d3, B:77:0x00d7, B:75:0x00d0, B:56:0x0021, B:58:0x0027, B:60:0x002b, B:61:0x0030), top: B:89:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0P() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A13 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.threadview.contextmenuitems.menuitems.CancelMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.threadview.plugins.contextmenuitems.ThreadviewContextmenuitemsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33617Fsc.A00 != i || (bool = AbstractC33617Fsc.A01) == null) ? AbstractC33617Fsc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        FbUserSession fbUserSession = this.A03;
                        int iA04 = AbstractC93754aD.A04(message, fbUserSession, 0);
                        C4IH c4ih = (C4IH) C272118f.A01(67605);
                        C271818c c271818cA00 = C271818c.A00(32873);
                        if (!c4ih.A03(C5T5.A02(threadSummary)) && C18N.A1X(C1CO.A08(), 36318191915382320L) && message.A04() == C2A9.A0M && (C82883ss.A00((C82883ss) c271818cA00.get(), message) == C4DA.VIDEO_CLIP || C82883ss.A00((C82883ss) c271818cA00.get(), message) == C4DA.PHOTOS)) {
                            Context context = this.A01;
                            C24750yX.A0G(context, iA04);
                            CancelMenuItemPluginImplementation cancelMenuItemPluginImplementation = new CancelMenuItemPluginImplementation();
                            cancelMenuItemPluginImplementation.A01 = fbUserSession;
                            cancelMenuItemPluginImplementation.A00 = context;
                            cancelMenuItemPluginImplementation.A04 = C273318u.A00(100646);
                            cancelMenuItemPluginImplementation.A07 = AbstractC165607oQ.A0M();
                            cancelMenuItemPluginImplementation.A05 = C273318u.A01(context, 67178);
                            cancelMenuItemPluginImplementation.A03 = C273518x.A00(32785);
                            cancelMenuItemPluginImplementation.A02 = C273518x.A00(32879);
                            cancelMenuItemPluginImplementation.A06 = AbstractC22354AkF.A0O();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0Z = cancelMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A13 = obj;
                    }
                } catch (Exception e) {
                    this.A13 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A13 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x008d A[Catch: Exception -> 0x0092, all -> 0x0098, TryCatch #1 {Exception -> 0x0092, blocks: (B:41:0x0016, B:43:0x001a, B:45:0x0020, B:53:0x003a, B:55:0x0057, B:57:0x008f, B:56:0x008d, B:46:0x0025, B:48:0x002b, B:50:0x002f, B:51:0x0034), top: B:69:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0Q() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A14 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC165597oP.A00(483);
            c1ye.A02("messaging.translation.contextmenu.TranslationContextMenuItemImpl");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183638kZ.A00 != i || (bool = AbstractC183638kZ.A01) == null) ? AbstractC183638kZ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(message, 0);
                        C24750yX.A0H(capabilities, 1, fbUserSession);
                        C272118f.A01(68275);
                        if (C8Z8.A00(message).AZd(message, capabilities)) {
                            Context context = this.A01;
                            C33901cz c33901cz = this.A0B;
                            InterfaceC187048r6 interfaceC187048r6 = this.A05;
                            ThreadSummary threadSummary = this.A07;
                            C18O.A1M(context, 1, interfaceC187048r6);
                            TranslationContextMenuItemImpl translationContextMenuItemImpl = new TranslationContextMenuItemImpl();
                            translationContextMenuItemImpl.A00 = context;
                            translationContextMenuItemImpl.A04 = message;
                            translationContextMenuItemImpl.A07 = c33901cz;
                            translationContextMenuItemImpl.A03 = interfaceC187048r6;
                            translationContextMenuItemImpl.A05 = threadSummary;
                            translationContextMenuItemImpl.A01 = fbUserSession;
                            C272118f.A01(68275);
                            translationContextMenuItemImpl.A06 = C8Z8.A00(message);
                            translationContextMenuItemImpl.A02 = C273318u.A00(69321);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0a = translationContextMenuItemImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A14 = obj;
                    }
                } catch (Exception e) {
                    this.A14 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A14 != C1Y5.A03;
    }

    private boolean A0R() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A15 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.wellbeing.reportingenforcement.messagelongpress.metagenmessagecontext.MetaGenMessageContextImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.reportingenforcement.plugins.messagelongpress.WellbeingReportingenforcementMessagelongpressKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33619Fse.A00 != i || (bool = AbstractC33619Fse.A01) == null) ? AbstractC33619Fse.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    this.A15 = (zA00 && C18N.A1X(C1CO.A0A(this.A03), 36321426025760353L)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A15 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A15 != C1Y5.A03;
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0050, code lost:
    
        if (r6.A2W != false) goto L107;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0067 A[Catch: Exception -> 0x00f5, all -> 0x00fb, TryCatch #1 {Exception -> 0x00f5, blocks: (B:87:0x0012, B:89:0x0016, B:91:0x001c, B:99:0x0036, B:105:0x004e, B:107:0x0052, B:108:0x0054, B:113:0x0063, B:112:0x005d, B:146:0x00f4, B:117:0x006d, B:119:0x0073, B:121:0x0079, B:123:0x009c, B:125:0x00a0, B:140:0x00db, B:142:0x00ea, B:116:0x0069, B:130:0x00ac, B:132:0x00bc, B:136:0x00d4, B:145:0x00f0, B:115:0x0067, B:92:0x0021, B:94:0x0027, B:96:0x002b, B:97:0x0030), top: B:158:0x0012, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x006d A[Catch: Exception -> 0x00f5, all -> 0x00fb, TryCatch #1 {Exception -> 0x00f5, blocks: (B:87:0x0012, B:89:0x0016, B:91:0x001c, B:99:0x0036, B:105:0x004e, B:107:0x0052, B:108:0x0054, B:113:0x0063, B:112:0x005d, B:146:0x00f4, B:117:0x006d, B:119:0x0073, B:121:0x0079, B:123:0x009c, B:125:0x00a0, B:140:0x00db, B:142:0x00ea, B:116:0x0069, B:130:0x00ac, B:132:0x00bc, B:136:0x00d4, B:145:0x00f0, B:115:0x0067, B:92:0x0021, B:94:0x0027, B:96:0x002b, B:97:0x0030), top: B:158:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0S() {
        boolean zA00;
        Boolean bool;
        Object obj;
        ThreadKey threadKey;
        Boolean boolBZU;
        if (this.A16 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.wellbeing.reportingenforcement.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.wellbeing.reportingenforcement.plugins.messagelongpress.WellbeingReportingenforcementMessagelongpressKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33619Fse.A00 != i || (bool = AbstractC33619Fse.A01) == null) ? AbstractC33619Fse.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A03;
                        Message message = this.A06;
                        ThreadSummary threadSummary = this.A07;
                        C24750yX.A0H(fbUserSession, 1, message);
                        if (!C2TH.A04(threadSummary)) {
                            if (threadSummary == null) {
                                threadKey = null;
                            }
                            if (ThreadKey.A0i(threadKey)) {
                                if (threadSummary == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (!threadSummary.A2W) {
                                }
                            } else if (AbstractC182408iA.A07(message) || C2A7.A0u(message)) {
                                obj = C1Y5.A03;
                                this.A16 = obj;
                            } else {
                                C181278g2 c181278g2 = (C181278g2) C1C7.A05(fbUserSession, 66539);
                                C02P c02p = (C02P) AbstractC93734aB.A11();
                                C271918d c271918dA00 = C271918d.A00(67969);
                                boolean z = !c181278g2.A00(message);
                                ContentAppAttribution contentAppAttribution = message.A0A;
                                if (contentAppAttribution == null || contentAppAttribution.A08 == null || c02p == C02P.A0G) {
                                    if (z) {
                                        EnumC113335Tj enumC113335TjA00 = ((C113325Ti) c271918dA00.get()).A00(fbUserSession, threadSummary, C0RG.A0C);
                                        if (enumC113335TjA00 == EnumC113335Tj.A0e) {
                                            AbstractC272018e.A05(99214);
                                            if (C18N.A1X(C1CO.A08(), 36325123993262197L)) {
                                                obj = C1Y5.A02;
                                            }
                                        } else if (threadSummary != null && threadSummary.A0l == null && enumC113335TjA00 != null) {
                                            obj = C1Y5.A02;
                                        }
                                    }
                                    obj = C1Y5.A03;
                                } else {
                                    if (z) {
                                        try {
                                            C272118f.A01(67132);
                                            if (!C18N.A1X(C1CO.A08(), 2342157885414777770L)) {
                                                obj = C1Y5.A02;
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    obj = C1Y5.A03;
                                }
                                this.A16 = obj;
                            }
                        } else if (threadSummary == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        threadKey = threadSummary.A0i;
                        if (ThreadKey.A0i(threadKey)) {
                        }
                    }
                } catch (Exception e) {
                    this.A16 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A16 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0074 A[Catch: Exception -> 0x0079, all -> 0x007f, TryCatch #1 {Exception -> 0x0079, blocks: (B:52:0x0012, B:54:0x0016, B:56:0x001c, B:64:0x0036, B:66:0x0048, B:69:0x0052, B:71:0x005c, B:73:0x006d, B:77:0x0076, B:75:0x0073, B:76:0x0074, B:57:0x0021, B:59:0x0027, B:61:0x002b, B:62:0x0030), top: B:91:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0T() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A17 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("stickers.generatedstickers.contextmenu.generatesticker.GeneratedStickerGenerateStickerMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.generatedstickers.plugins.GeneratedstickersKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33624Fsj.A00 != i || (bool = AbstractC33624Fsj.A01) == null) ? AbstractC33624Fsj.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Capabilities capabilities = this.A0A;
                        Context context = this.A01;
                        AbstractC93754aD.A1N(message, capabilities, 1);
                        if (C2A7.A0c(message) && C2A7.A0S(message)) {
                            if (((C146606sq) C272118f.A01(68452)).A06(message.A0V, capabilities)) {
                                FbUserSession fbUserSession = this.A03;
                                C24750yX.A0H(context, 1, fbUserSession);
                                GeneratedStickerGenerateStickerMenuItemPluginImplementation generatedStickerGenerateStickerMenuItemPluginImplementation = new GeneratedStickerGenerateStickerMenuItemPluginImplementation();
                                generatedStickerGenerateStickerMenuItemPluginImplementation.A00 = context;
                                generatedStickerGenerateStickerMenuItemPluginImplementation.A01 = fbUserSession;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A0b = generatedStickerGenerateStickerMenuItemPluginImplementation;
                                obj = C1Y5.A02;
                            }
                            this.A17 = obj;
                        } else {
                            obj = C1Y5.A03;
                            this.A17 = obj;
                        }
                    }
                } catch (Exception e) {
                    this.A17 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A17 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:57:0x0036, B:59:0x0053, B:62:0x005b, B:64:0x0075, B:63:0x0073, B:50:0x0021, B:52:0x0027, B:54:0x002b, B:55:0x0030), top: B:76:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0U() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A18 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("stickers.generatedstickers.contextmenu.thumbdown.GeneratedStickerThumbDownMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.generatedstickers.plugins.GeneratedstickersKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33624Fsj.A00 != i || (bool = AbstractC33624Fsj.A01) == null) ? AbstractC33624Fsj.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C18O.A1M(message, 0, fbUserSession);
                        boolean zA002 = ((C181278g2) C1C7.A05(fbUserSession, 66539)).A00(message);
                        if (C2A7.A0c(message) && C2A7.A0S(message) && zA002) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A05;
                            C24750yX.A0H(interfaceC187048r6, 1, context);
                            GeneratedStickerThumbDownMenuItemPluginImplementation generatedStickerThumbDownMenuItemPluginImplementation = new GeneratedStickerThumbDownMenuItemPluginImplementation();
                            generatedStickerThumbDownMenuItemPluginImplementation.A02 = interfaceC187048r6;
                            generatedStickerThumbDownMenuItemPluginImplementation.A00 = context;
                            generatedStickerThumbDownMenuItemPluginImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0c = generatedStickerThumbDownMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A18 = obj;
                    }
                } catch (Exception e) {
                    this.A18 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A18 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0073 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #0 {Exception -> 0x0078, blocks: (B:45:0x0012, B:47:0x0016, B:49:0x001c, B:57:0x0036, B:59:0x0053, B:62:0x005b, B:64:0x0075, B:63:0x0073, B:50:0x0021, B:52:0x0027, B:54:0x002b, B:55:0x0030), top: B:76:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0V() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A19 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("stickers.generatedstickers.contextmenu.thumbup.GeneratedStickerThumbUpMenuItemPluginImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.generatedstickers.plugins.GeneratedstickersKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33624Fsj.A00 != i || (bool = AbstractC33624Fsj.A01) == null) ? AbstractC33624Fsj.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Message message = this.A06;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C18O.A1M(message, 0, fbUserSession);
                        boolean zA002 = ((C181278g2) C1C7.A05(fbUserSession, 66539)).A00(message);
                        if (C2A7.A0c(message) && C2A7.A0S(message) && zA002) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A05;
                            C24750yX.A0H(interfaceC187048r6, 1, context);
                            GeneratedStickerThumbUpMenuItemPluginImplementation generatedStickerThumbUpMenuItemPluginImplementation = new GeneratedStickerThumbUpMenuItemPluginImplementation();
                            generatedStickerThumbUpMenuItemPluginImplementation.A02 = interfaceC187048r6;
                            generatedStickerThumbUpMenuItemPluginImplementation.A00 = context;
                            generatedStickerThumbUpMenuItemPluginImplementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0d = generatedStickerThumbUpMenuItemPluginImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A19 = obj;
                    }
                } catch (Exception e) {
                    this.A19 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A19 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:689:0x0812  */
    @Override // p000X.HQU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MenuDialogItem AK5(Parcelable parcelable, int i) {
        MenuDialogItem menuDialogItemA00;
        long j;
        int i2;
        ThreadKey threadKey;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadview.contextmenu.ContextMenuPluginInterfaceSpec", "createDialogItem");
        try {
            try {
                try {
                    if (i == 40) {
                        if (A0V()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.generatedstickers.contextmenu.thumbup.GeneratedStickerThumbUpMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                            GSX gsxA01 = GSX.A01();
                            GSX.A04(gsxA01, GeneratedStickerThumbUpMenuItemPluginImplementation.A03);
                            gsxA01.A03 = 2132023131;
                            GSX.A03(EnumC34131dQ.A4h, c45761zkA0O, gsxA01);
                            menuDialogItemA00 = GSX.A00(gsxA01, "thumb_up");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 41) {
                        if (A0U()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.generatedstickers.contextmenu.thumbdown.GeneratedStickerThumbDownMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O2 = AbstractC93754aD.A0O();
                            GSX gsxA012 = GSX.A01();
                            GSX.A04(gsxA012, GeneratedStickerThumbDownMenuItemPluginImplementation.A03);
                            gsxA012.A03 = 2132023130;
                            GSX.A03(EnumC34131dQ.A2i, c45761zkA0O2, gsxA012);
                            menuDialogItemA00 = GSX.A00(gsxA012, "thumb_down");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 48) {
                        if (A0T()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.generatedstickers.contextmenu.generatesticker.GeneratedStickerGenerateStickerMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O3 = AbstractC93754aD.A0O();
                            GSX gsxA013 = GSX.A01();
                            GSX.A04(gsxA013, GeneratedStickerGenerateStickerMenuItemPluginImplementation.A02);
                            gsxA013.A03 = 2132023155;
                            GSX.A03(EnumC34131dQ.A7C, c45761zkA0O3, gsxA013);
                            menuDialogItemA00 = GSX.A00(gsxA013, AbstractC93724aA.A00(1175));
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 33) {
                        if (A0N()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadview.contextmenuitems.copyitem.CopyMenuItemPluginImplementation", "createDialogItem");
                            CopyMenuItemPluginImplementation copyMenuItemPluginImplementation = this.A0Y;
                            GSX gsxA014 = GSX.A01();
                            GSX.A04(gsxA014, CopyMenuItemPluginImplementation.A09);
                            gsxA014.A03 = 2132025720;
                            GSX.A03(EnumC34131dQ.A2H, AbstractC165617oR.A0D(copyMenuItemPluginImplementation.A04), gsxA014);
                            menuDialogItemA00 = GSX.A00(gsxA014, "copy");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 38) {
                        if (A05()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.feedback.goodfeedbackmenuitem.AIBotFeedbackContextMenuItemPluginImplementation", "createDialogItem");
                            AIBotFeedbackContextMenuItemPluginImplementation aIBotFeedbackContextMenuItemPluginImplementation = this.A0H;
                            GSX gsxA015 = GSX.A01();
                            GSX.A04(gsxA015, AIBotFeedbackContextMenuItemPluginImplementation.A08);
                            gsxA015.A03 = 2132018208;
                            C273418w.A0G(aIBotFeedbackContextMenuItemPluginImplementation.A02);
                            GSX.A03(C34781ei.A0V() ? EnumC34131dQ.A4F : EnumC34131dQ.A4h, AbstractC165617oR.A0D(aIBotFeedbackContextMenuItemPluginImplementation.A04), gsxA015);
                            menuDialogItemA00 = GSX.A00(gsxA015, "ai_bot");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 44) {
                        if (A04()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.feedback.badfeedbackmenuitem.AIBotBadFeedbackContextMenuItemPluginImplementation", "createDialogItem");
                            AIBotBadFeedbackContextMenuItemPluginImplementation aIBotBadFeedbackContextMenuItemPluginImplementation = this.A0G;
                            GSX gsxA016 = GSX.A01();
                            GSX.A04(gsxA016, AIBotBadFeedbackContextMenuItemPluginImplementation.A08);
                            gsxA016.A03 = 2132018167;
                            C273418w.A0G(aIBotBadFeedbackContextMenuItemPluginImplementation.A02);
                            GSX.A03(C34781ei.A0U() ? EnumC34131dQ.A4E : EnumC34131dQ.A2i, AbstractC165617oR.A0D(aIBotBadFeedbackContextMenuItemPluginImplementation.A04), gsxA016);
                            menuDialogItemA00 = GSX.A00(gsxA016, "ai_bot");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 26) {
                        if (A0K()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.replies.replies.contextmenu.ReplyContextMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O4 = AbstractC93754aD.A0O();
                            GSX gsxA02 = GSX.A02(26);
                            gsxA02.A03 = 2132025735;
                            GSX.A03(EnumC34131dQ.A6J, c45761zkA0O4, gsxA02);
                            menuDialogItemA00 = GSX.A00(gsxA02, "reply");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 39) {
                        if (A06()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.avatar.avatardetail.contextmenu.avatardetail.AvatarDetailMenuItem", "createDialogItem");
                            AvatarDetailMenuItem avatarDetailMenuItem = this.A0I;
                            GSX gsxA017 = GSX.A01();
                            GSX.A04(gsxA017, AvatarDetailMenuItem.A05);
                            gsxA017.A03 = 2132018957;
                            gsxA017.A01 = AbstractC165617oR.A0D(avatarDetailMenuItem.A02).A04(AnonymousClass701.A00().migIconName);
                            gsxA017.A06 = AbstractC56223RyW.A00(30);
                            gsxA017.A00 = C01872._name_removed__res_0x7f1802b7;
                            menuDialogItemA00 = new MenuDialogItem(gsxA017);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 29) {
                        if (A0P()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadview.contextmenuitems.menuitems.CancelMenuItemPluginImplementation", "createDialogItem");
                            CancelMenuItemPluginImplementation cancelMenuItemPluginImplementation = this.A0Z;
                            GSX gsxA018 = GSX.A01();
                            GSX.A04(gsxA018, CancelMenuItemPluginImplementation.A08);
                            gsxA018.A03 = 2132025719;
                            gsxA018.A01 = AbstractC165617oR.A0D(cancelMenuItemPluginImplementation.A07).A01();
                            gsxA018.A00 = C01872._name_removed__res_0x7f1802b7;
                            menuDialogItemA00 = GSX.A00(gsxA018, "cancel_upload");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 57) {
                        if (A0L()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsubscriptions.plugin.contextmenu.impl.SubscribeMenuItemPluginImplementation", "createDialogItem");
                            SubscribeMenuItemPluginImplementation subscribeMenuItemPluginImplementation = this.A0W;
                            GSX gsxA019 = GSX.A01();
                            GSX.A04(gsxA019, SubscribeMenuItemPluginImplementation.A05);
                            gsxA019.A03 = 2132025745;
                            GSX.A03(EnumC34131dQ.A7a, AbstractC165617oR.A0D(subscribeMenuItemPluginImplementation.A03), gsxA019);
                            menuDialogItemA00 = new MenuDialogItem(gsxA019);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 58) {
                        if (A0M()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsubscriptions.plugin.contextmenu.unsubscribeimpl.UnsubscribeMenuItemPluginImplementation", "createDialogItem");
                            UnsubscribeMenuItemPluginImplementation unsubscribeMenuItemPluginImplementation = this.A0X;
                            GSX gsxA0110 = GSX.A01();
                            GSX.A04(gsxA0110, UnsubscribeMenuItemPluginImplementation.A05);
                            gsxA0110.A03 = 2132025751;
                            GSX.A03(EnumC34131dQ.A7a, AbstractC165617oR.A0D(unsubscribeMenuItemPluginImplementation.A03), gsxA0110);
                            menuDialogItemA00 = new MenuDialogItem(gsxA0110);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 32) {
                        if (A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.bump.bump.contextmenu.BumpMenuItemPluginImplementation", "createDialogItem");
                            BumpMenuItemPluginImplementation bumpMenuItemPluginImplementation = this.A0J;
                            GSX gsxA0111 = GSX.A01();
                            GSX.A04(gsxA0111, BumpMenuItemPluginImplementation.A09);
                            gsxA0111.A03 = 2132025718;
                            GSX.A03(EnumC34131dQ.A1Q, AbstractC165617oR.A0D(bumpMenuItemPluginImplementation.A04), gsxA0111);
                            menuDialogItemA00 = GSX.A00(gsxA0111, "bump");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 47) {
                        if (A0C()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.sharing.sharetogroupmenuitem.impl.ShareToGroupMenuItemPluginImplementation", "createDialogItem");
                            ShareToGroupMenuItemPluginImplementation shareToGroupMenuItemPluginImplementation = this.A0O;
                            GSX gsxA0112 = GSX.A01();
                            GSX.A04(gsxA0112, ShareToGroupMenuItemPluginImplementation.A05);
                            gsxA0112.A03 = 2132025744;
                            GSX.A03(EnumC34131dQ.A0J, AbstractC165617oR.A0D(shareToGroupMenuItemPluginImplementation.A02), gsxA0112);
                            menuDialogItemA00 = new MenuDialogItem(gsxA0112);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 34) {
                        if (A0F()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.editmessage.editmessage.contextmenu.EditMessageMenuItemPluginImplementation", "createDialogItem");
                            EditMessageMenuItemPluginImplementation editMessageMenuItemPluginImplementation = this.A0R;
                            GSX gsxA0113 = GSX.A01();
                            GSX.A04(gsxA0113, EditMessageMenuItemPluginImplementation.A08);
                            C273418w.A0G(editMessageMenuItemPluginImplementation.A02);
                            gsxA0113.A03 = 2132025722;
                            GSX.A03(EnumC34131dQ.A5V, AbstractC165617oR.A0D(editMessageMenuItemPluginImplementation.A04), gsxA0113);
                            menuDialogItemA00 = GSX.A00(gsxA0113, AbstractC93724aA.A00(1120));
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 30) {
                        if (A0I()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.pinnedmessages.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation", "createDialogItem");
                            PinMessageV2ContextMenuItemPluginImplementation pinMessageV2ContextMenuItemPluginImplementation = this.A0U;
                            FbUserSession fbUserSession = pinMessageV2ContextMenuItemPluginImplementation.A01;
                            Message message = pinMessageV2ContextMenuItemPluginImplementation.A0B;
                            C8VX c8vx = (C8VX) AbstractC29061Hl.A06(fbUserSession, 68115);
                            String str = message.A1f;
                            if (str == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C8VY c8vy = (C8VY) c8vx.A02.get(str);
                            if (c8vy == null) {
                                c8vy = C8VY.A02;
                            }
                            boolean z = true;
                            boolean zA1W = C18O.A1W(c8vy, C8VY.A03);
                            boolean zA1W2 = C18O.A1W(c8vy, C8VY.A04);
                            if ((message.A0Z == null && !zA1W) || zA1W2) {
                                z = false;
                            }
                            pinMessageV2ContextMenuItemPluginImplementation.A0C.A00.put(str, Boolean.valueOf(z));
                            GSX gsxA022 = GSX.A02(30);
                            gsxA022.A00 = C01872._name_removed__res_0x7f1802b7;
                            gsxA022.A01 = AbstractC165617oR.A0D(pinMessageV2ContextMenuItemPluginImplementation.A06).A04(z ? EnumC34131dQ.A61 : EnumC34131dQ.A60);
                            gsxA022.A03 = z ? 2132020857 : 2132020853;
                            menuDialogItemA00 = new MenuDialogItem(gsxA022);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 27) {
                        if (A0H()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.savedreplies.contextmenu.SavedRepliesContextMenuItemPluginImplementation", "createDialogItem");
                            SavedRepliesContextMenuItemPluginImplementation savedRepliesContextMenuItemPluginImplementation = this.A0T;
                            AbstractC22359AkK.A1Q(C18P.A0V(savedRepliesContextMenuItemPluginImplementation.A03), C23A.A0G);
                            GSX gsxA023 = GSX.A02(27);
                            gsxA023.A03 = 2132032575;
                            GSX.A03(EnumC34131dQ.A52, (C45761zk) savedRepliesContextMenuItemPluginImplementation.A04.get(), gsxA023);
                            menuDialogItemA00 = new MenuDialogItem(gsxA023);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 35) {
                        if (A0D()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadedreplies.creation.createsubthreadmenuitem.CreateSubthreadMenuItemImplementation", "createDialogItem");
                            CreateSubthreadMenuItemImplementation createSubthreadMenuItemImplementation = this.A0P;
                            C45761zk c45761zkA0O5 = AbstractC93754aD.A0O();
                            C272118f.A01(67757);
                            GSX gsxA0114 = GSX.A01();
                            GSX.A04(gsxA0114, FN2.A0J);
                            gsxA0114.A03 = C18N.A1X(C1CO.A0A(createSubthreadMenuItemImplementation.A01), 36320794667008855L) ? 2132021151 : 2132021150;
                            gsxA0114.A06 = "create_subthread";
                            gsxA0114.A01 = c45761zkA0O5.A04(EnumC34131dQ.A7a);
                            menuDialogItemA00 = new MenuDialogItem(gsxA0114);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 37) {
                        if (A0E()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadedreplies.creation.viewsubthreadmenuitem.ViewSubthreadMenuItemImplementation", "createDialogItem");
                            ViewSubthreadMenuItemImplementation viewSubthreadMenuItemImplementation = this.A0Q;
                            C45761zk c45761zkA0O6 = AbstractC93754aD.A0O();
                            C272118f.A01(67757);
                            GSX gsxA0115 = GSX.A01();
                            GSX.A04(gsxA0115, FN2.A0z);
                            gsxA0115.A03 = C18N.A1X(C1CO.A0A(viewSubthreadMenuItemImplementation.A01), 36320794667008855L) ? 2132035316 : 2132035315;
                            gsxA0115.A06 = "view_subthread";
                            gsxA0115.A01 = c45761zkA0O6.A04(EnumC34131dQ.A7a);
                            menuDialogItemA00 = new MenuDialogItem(gsxA0115);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 50) {
                        if (A0A()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.inthreadtranslation.toggletranslationmenuitem.MessagingInThreadToggleTranslationMenuItemImpl", "createDialogItem");
                            MessagingInThreadToggleTranslationMenuItemImpl messagingInThreadToggleTranslationMenuItemImpl = this.A0M;
                            C45761zk c45761zkA0O7 = AbstractC93754aD.A0O();
                            InterfaceC36394HQt interfaceC36394HQt = messagingInThreadToggleTranslationMenuItemImpl.A04;
                            Message message2 = messagingInThreadToggleTranslationMenuItemImpl.A03;
                            int i3 = interfaceC36394HQt.Azi(messagingInThreadToggleTranslationMenuItemImpl.A01, message2, messagingInThreadToggleTranslationMenuItemImpl.A05, interfaceC36394HQt.CgX(message2, messagingInThreadToggleTranslationMenuItemImpl.A06)) ? 2132034632 : 2132034633;
                            GSX gsxA0116 = GSX.A01();
                            GSX.A04(gsxA0116, FN2.A0u);
                            gsxA0116.A03 = i3;
                            gsxA0116.A06 = "toggle_translation";
                            gsxA0116.A01 = c45761zkA0O7.A04(EnumC34131dQ.A4W);
                            menuDialogItemA00 = new MenuDialogItem(gsxA0116);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 10) {
                        if (A0S()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.reportingenforcement.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O8 = AbstractC93754aD.A0O();
                            GSX gsxA024 = GSX.A02(10);
                            gsxA024.A01 = c45761zkA0O8.A04(EnumC34131dQ.A1h);
                            gsxA024.A03 = 2132025736;
                            menuDialogItemA00 = GSX.A00(gsxA024, AbstractC93724aA.A00(1545));
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 31) {
                        if (A0G()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.faq.contextmenu.BusinessInboxFAQContextMenuItemImplementation", "createDialogItem");
                            BusinessInboxFAQContextMenuItemImplementation businessInboxFAQContextMenuItemImplementation = this.A0S;
                            C45761zk c45761zkA0O9 = AbstractC93754aD.A0O();
                            FbUserSession fbUserSession2 = ((GE2) C273418w.A0D(businessInboxFAQContextMenuItemImplementation.A02)).A00;
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1642));
                            if (c62112rgA0A.isSampled()) {
                                C62112rg.A06(c62112rgA0A, "business_inbox_faq");
                                C62112rg.A03(new C30526ERf(), c62112rgA0A, fbUserSession2);
                            }
                            GSX gsxA025 = GSX.A02(31);
                            gsxA025.A03 = 2132022521;
                            GSX.A03(EnumC34131dQ.A28, c45761zkA0O9, gsxA025);
                            menuDialogItemA00 = GSX.A00(gsxA025, "add_to_faq");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 43) {
                        if (A0R()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.reportingenforcement.messagelongpress.metagenmessagecontext.MetaGenMessageContextImplementation", "createDialogItem");
                            C45761zk c45761zkA0O10 = AbstractC93754aD.A0O();
                            GSX gsxA026 = GSX.A02(43);
                            gsxA026.A01 = c45761zkA0O10.A04(EnumC34131dQ.A70);
                            gsxA026.A03 = 2132035528;
                            menuDialogItemA00 = GSX.A00(gsxA026, "message_context_attribution");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 45) {
                        if (A0B()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.polls.pollcreationmenuitem.impl.PollCreationMenuItemPluginImplementation", "createDialogItem");
                            PollCreationMenuItemPluginImplementation pollCreationMenuItemPluginImplementation = this.A0N;
                            GSX gsxA0117 = GSX.A01();
                            GSX.A04(gsxA0117, PollCreationMenuItemPluginImplementation.A05);
                            gsxA0117.A03 = 2132025732;
                            GSX.A03(EnumC34131dQ.A5p, AbstractC165617oR.A0D(pollCreationMenuItemPluginImplementation.A02), gsxA0117);
                            menuDialogItemA00 = GSX.A00(gsxA0117, "poll_creation_from_message");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 65) {
                        if (A00()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.imagine.aieditmenuitem.AiBotImageEditMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O11 = AbstractC93754aD.A0O();
                            GSX gsxA0118 = GSX.A01();
                            GSX.A04(gsxA0118, AiBotImageEditMenuItemPluginImplementation.A01);
                            gsxA0118.A03 = 2132021948;
                            GSX.A03(EnumC34131dQ.A7v, c45761zkA0O11, gsxA0118);
                            gsxA0118.A04 = parcelable;
                            menuDialogItemA00 = GSX.A00(gsxA0118, AbstractC22351AkC.A00(145));
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 66) {
                        if (A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.imagine.editwithaiforuserimagesmenuitem.EditWithAiForUserImagesMenuItemImplementation", "createDialogItem");
                            C45761zk c45761zkA0O12 = AbstractC93754aD.A0O();
                            GSX gsxA0119 = GSX.A01();
                            GSX.A04(gsxA0119, EditWithAiForUserImagesMenuItemImplementation.A02);
                            gsxA0119.A03 = 2132021948;
                            GSX.A03(EnumC34131dQ.A7v, c45761zkA0O12, gsxA0119);
                            gsxA0119.A04 = parcelable;
                            menuDialogItemA00 = GSX.A00(gsxA0119, "edit_with_ai_for_user_images");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 64) {
                        if (A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.imagine.imaginememenuitem.ImagineMeMenuItemPluginImplementation", "createDialogItem");
                            C45761zk c45761zkA0O13 = AbstractC93754aD.A0O();
                            GSX gsxA0120 = GSX.A01();
                            GSX.A04(gsxA0120, ImagineMeMenuItemPluginImplementation.A01);
                            gsxA0120.A03 = 2132023737;
                            GSX.A03(EnumC34131dQ.A3w, c45761zkA0O13, gsxA0120);
                            menuDialogItemA00 = GSX.A00(gsxA0120, AbstractC93724aA.A00(1205));
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 54) {
                        if (A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.imagine.reimaginemenuitem.AiBotReimagineContextMenuItem", "createDialogItem");
                            C45761zk c45761zkA0O14 = AbstractC93754aD.A0O();
                            GSX gsxA0121 = GSX.A01();
                            GSX.A04(gsxA0121, AiBotReimagineContextMenuItem.A01);
                            gsxA0121.A03 = 2132018199;
                            GSX.A03(EnumC34131dQ.A3y, c45761zkA0O14, gsxA0121);
                            menuDialogItemA00 = GSX.A00(gsxA0121, AbstractC93724aA.A00(937));
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 59) {
                        if (A0J()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.contextmenu.sharemessagetostorycontextmenuitem.ShareMessageToStoryContextMenuItemImplementation", "createDialogItem");
                            ShareMessageToStoryContextMenuItemImplementation shareMessageToStoryContextMenuItemImplementation = this.A0V;
                            GSX gsxA0122 = GSX.A01();
                            GSX.A04(gsxA0122, FN2.A0r);
                            gsxA0122.A03 = 2132020856;
                            GSX.A03(EnumC34131dQ.A7I, AbstractC165617oR.A0D(shareMessageToStoryContextMenuItemImplementation.A02), gsxA0122);
                            menuDialogItemA00 = GSX.A00(gsxA0122, "share_message_to_story");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 61) {
                        if (A0Q()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.translation.contextmenu.TranslationContextMenuItemImpl", "createDialogItem");
                            TranslationContextMenuItemImpl translationContextMenuItemImpl = this.A0a;
                            ThreadSummary threadSummary = translationContextMenuItemImpl.A05;
                            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                                C273418w.A0G(translationContextMenuItemImpl.A02);
                                FbUserSession fbUserSession3 = translationContextMenuItemImpl.A01;
                                C9YH c9yhA00 = TranslationContextMenuItemImpl.A00(translationContextMenuItemImpl);
                                A2F.A00(fbUserSession3, threadKey, (c9yhA00 == null || c9yhA00.ordinal() != 2) ? C0RG.A00 : C0RG.A0C);
                            }
                            C45761zk c45761zkA0O15 = AbstractC93754aD.A0O();
                            if (TranslationContextMenuItemImpl.A00(translationContextMenuItemImpl) == C9YH.A06 && translationContextMenuItemImpl.A06.BS0(translationContextMenuItemImpl.A04)) {
                                i2 = 2132035318;
                            } else if (TranslationContextMenuItemImpl.A00(translationContextMenuItemImpl) == C9YH.A05) {
                                boolean zBS0 = translationContextMenuItemImpl.A06.BS0(translationContextMenuItemImpl.A04);
                                i2 = 2132035310;
                                if (!zBS0) {
                                    i2 = 2132025748;
                                }
                            }
                            GSX gsxA0123 = GSX.A01();
                            gsxA0123.A02 = TranslationContextMenuItemImpl.A08;
                            gsxA0123.A03 = i2;
                            gsxA0123.A01 = c45761zkA0O15.A04(EnumC34131dQ.A7g);
                            gsxA0123.A06 = "text_translation";
                            gsxA0123.A00 = C01872._name_removed__res_0x7f1802b7;
                            menuDialogItemA00 = new MenuDialogItem(gsxA0123);
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 69) {
                        if (A09()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.feedback.goodfeedbackmenuitem.BusinessResponseGoodFeedbackContextMenuItemPluginImplementation", "createDialogItem");
                            BusinessResponseGoodFeedbackContextMenuItemPluginImplementation businessResponseGoodFeedbackContextMenuItemPluginImplementation = this.A0L;
                            GSX gsxA0124 = GSX.A01();
                            GSX.A04(gsxA0124, BusinessResponseGoodFeedbackContextMenuItemPluginImplementation.A06);
                            gsxA0124.A03 = 2132019564;
                            GSX.A03(EnumC34131dQ.A4F, AbstractC165617oR.A0D(businessResponseGoodFeedbackContextMenuItemPluginImplementation.A02), gsxA0124);
                            menuDialogItemA00 = GSX.A00(gsxA0124, "business_response_good_feedback");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 70) {
                        if (A08()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.feedback.badfeedbackmenuitem.BusinessResponseBadFeedbackContextMenuItemPluginImplementation", "createDialogItem");
                            BusinessResponseBadFeedbackContextMenuItemPluginImplementation businessResponseBadFeedbackContextMenuItemPluginImplementation = this.A0K;
                            GSX gsxA0125 = GSX.A01();
                            GSX.A04(gsxA0125, BusinessResponseBadFeedbackContextMenuItemPluginImplementation.A06);
                            gsxA0125.A03 = 2132019563;
                            GSX.A03(EnumC34131dQ.A4F, AbstractC165617oR.A0D(businessResponseBadFeedbackContextMenuItemPluginImplementation.A02), gsxA0125);
                            menuDialogItemA00 = GSX.A00(gsxA0125, "business_response_bad_feedback");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        }
                    } else if (i == 71 && A0O()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.threadview.contextmenuitems.debugitem.MessageDebugMenuItemPluginImplementation", "createDialogItem");
                        throw AnonymousClass001.A0R("migIconResolver$delegate");
                    }
                    return null;
                    return menuDialogItemA00;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:317:0x002c  */
    @Override // p000X.HQU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String Aci(int i) {
        String strA0Z;
        long j;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadview.contextmenu.ContextMenuPluginInterfaceSpec", "getBugReportOperationString");
        if (i == 40) {
            try {
                if (A0V()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("stickers.generatedstickers.contextmenu.thumbup.GeneratedStickerThumbUpMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Thumb up generated sticker";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 41 && A0U()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("stickers.generatedstickers.contextmenu.thumbdown.GeneratedStickerThumbDownMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Thumb down generated sticker";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 48 && A0T()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("stickers.generatedstickers.contextmenu.generatesticker.GeneratedStickerGenerateStickerMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Generate a sticker";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 33 && A0N()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.contextmenuitems.copyitem.CopyMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Copy";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 38 && A05()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.aibot.feedback.goodfeedbackmenuitem.AIBotFeedbackContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: AI Response Feedback";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 44 && A04()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.aibot.feedback.badfeedbackmenuitem.AIBotBadFeedbackContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: AI Bad Response Feedback";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 26 && A0K()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.replies.replies.contextmenu.ReplyContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Reply";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 39 && A06()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.avatar.avatardetail.contextmenu.avatardetail.AvatarDetailMenuItem", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Avatar Detail";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 29 && A0P()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.contextmenuitems.menuitems.CancelMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: CancelUpload";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 57 && A0L()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadsubscriptions.plugin.contextmenu.impl.SubscribeMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: SubscribeToContent";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 58 && A0M()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadsubscriptions.plugin.contextmenu.unsubscribeimpl.UnsubscribeMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: UnsubscribeToContent";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 32 && A07()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.bump.bump.contextmenu.BumpMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: BumpMessage";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 47 && A0C()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.sharing.sharetogroupmenuitem.impl.ShareToGroupMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: ShareToGroup";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 34 && A0F()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.editmessage.editmessage.contextmenu.EditMessageMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: EditMessage";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 30 && A0I()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.pinnedmessages.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: PinMessage";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 27 && A0H()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.savedreplies.contextmenu.SavedRepliesContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: CreateSavedReply";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 35 && A0D()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.threadedreplies.creation.createsubthreadmenuitem.CreateSubthreadMenuItemImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: CreateSubthread";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 37 && A0E()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.threadedreplies.creation.viewsubthreadmenuitem.ViewSubthreadMenuItemImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: ViewSubthread";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 50 && A0A()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.inthreadtranslation.toggletranslationmenuitem.MessagingInThreadToggleTranslationMenuItemImpl", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: MessagingInThreadToggleTranslationMenu";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 10 && A0S()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.reportingenforcement.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: ReportMessage";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 31 && A0G()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.faq.contextmenu.BusinessInboxFAQContextMenuItemImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: add_to_faq";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 43 && A0R()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.wellbeing.reportingenforcement.messagelongpress.metagenmessagecontext.MetaGenMessageContextImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: MessageContext";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 45 && A0B()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.polls.pollcreationmenuitem.impl.PollCreationMenuItemPluginImplementation", "getBugReportOperationString");
                    try {
                        try {
                            strA0Z = AbstractC10760Rg.A0Z(AbstractC76793hO.A00(264), "CreatePoll");
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else if (i == 65 && A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.aibot.core.imagine.aieditmenuitem.AiBotImageEditMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Edit with AI";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 66 && A01()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.aibot.core.imagine.editwithaiforuserimagesmenuitem.EditWithAiForUserImagesMenuItemImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Edit with AI for user images";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 64 && A02()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.aibot.core.imagine.imaginememenuitem.ImagineMeMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: AI Imagine Yourself";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 54 && A03()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.aibot.core.imagine.reimaginemenuitem.AiBotReimagineContextMenuItem", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: AI Reimagine";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 59 && A0J()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.publicchats.contextmenu.sharemessagetostorycontextmenuitem.ShareMessageToStoryContextMenuItemImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: ShareMessageToStory";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 61 && A0Q()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.translation.contextmenu.TranslationContextMenuItemImpl", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: TranslationContextMenuItem";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 69 && A09()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.feedback.goodfeedbackmenuitem.BusinessResponseGoodFeedbackContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Business Response Good Feedback";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else if (i == 70 && A08()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.business.feedback.badfeedbackmenuitem.BusinessResponseBadFeedbackContextMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Business Response Bad Feedback";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                } else {
                    if (i != 71 || !A0O()) {
                        return null;
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.threadview.contextmenuitems.debugitem.MessageDebugMenuItemPluginImplementation", "getBugReportOperationString");
                    strA0Z = "CLick on Menu Item: Message Debug";
                    j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        return strA0Z;
    }

    /* JADX WARN: Type inference failed for: r1v32, types: [boolean, int] */
    @Override // p000X.HQU
    public int[] B1e() {
        int[] iArr = this.A1A;
        if (iArr != null) {
            return iArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A0V() ? 1 : 0);
            int i3 = A1N;
            if (A0U()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0T()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0N()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A05()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A04()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A0K()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A06()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A0P()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A0L()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A0M()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A07()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0C()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A0F()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A0I()) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (A0H()) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (A0D()) {
                i18 = i17 + 1;
            }
            int i19 = i18;
            if (A0E()) {
                i19 = i18 + 1;
            }
            int i20 = i19;
            if (A0A()) {
                i20 = i19 + 1;
            }
            int i21 = i20;
            if (A0S()) {
                i21 = i20 + 1;
            }
            int i22 = i21;
            if (A0G()) {
                i22 = i21 + 1;
            }
            int i23 = i22;
            if (A0R()) {
                i23 = i22 + 1;
            }
            int i24 = i23;
            if (A0B()) {
                i24 = i23 + 1;
            }
            int i25 = i24;
            if (A00()) {
                i25 = i24 + 1;
            }
            int i26 = i25;
            if (A01()) {
                i26 = i25 + 1;
            }
            int i27 = i26;
            if (A02()) {
                i27 = i26 + 1;
            }
            int i28 = i27;
            if (A03()) {
                i28 = i27 + 1;
            }
            int i29 = i28;
            if (A0J()) {
                i29 = i28 + 1;
            }
            int i30 = i29;
            if (A0Q()) {
                i30 = i29 + 1;
            }
            int i31 = i30;
            if (A09()) {
                i31 = i30 + 1;
            }
            int i32 = i31;
            if (A08()) {
                i32 = i31 + 1;
            }
            int i33 = i32;
            if (A0O()) {
                i33 = i32 + 1;
            }
            this.A00 = i33;
            i2 = i33;
        }
        int[] iArr2 = new int[i2];
        int i34 = 0;
        if (A0V()) {
            iArr2[0] = 40;
            i34 = 1;
        }
        if (A0U()) {
            iArr2[i34] = 41;
            i34++;
        }
        if (A0T()) {
            iArr2[i34] = 48;
            i34++;
        }
        if (A0N()) {
            iArr2[i34] = 33;
            i34++;
        }
        if (A05()) {
            iArr2[i34] = 38;
            i34++;
        }
        if (A04()) {
            iArr2[i34] = 44;
            i34++;
        }
        if (A0K()) {
            iArr2[i34] = 26;
            i34++;
        }
        if (A06()) {
            iArr2[i34] = 39;
            i34++;
        }
        if (A0P()) {
            iArr2[i34] = 29;
            i34++;
        }
        if (A0L()) {
            iArr2[i34] = 57;
            i34++;
        }
        if (A0M()) {
            iArr2[i34] = 58;
            i34++;
        }
        if (A07()) {
            iArr2[i34] = 32;
            i34++;
        }
        if (A0C()) {
            iArr2[i34] = 47;
            i34++;
        }
        if (A0F()) {
            iArr2[i34] = 34;
            i34++;
        }
        if (A0I()) {
            iArr2[i34] = 30;
            i34++;
        }
        if (A0H()) {
            iArr2[i34] = 27;
            i34++;
        }
        if (A0D()) {
            iArr2[i34] = 35;
            i34++;
        }
        if (A0E()) {
            iArr2[i34] = 37;
            i34++;
        }
        if (A0A()) {
            iArr2[i34] = 50;
            i34++;
        }
        if (A0S()) {
            iArr2[i34] = 10;
            i34++;
        }
        if (A0G()) {
            iArr2[i34] = 31;
            i34++;
        }
        if (A0R()) {
            iArr2[i34] = 43;
            i34++;
        }
        if (A0B()) {
            iArr2[i34] = 45;
            i34++;
        }
        if (A00()) {
            iArr2[i34] = 65;
            i34++;
        }
        if (A01()) {
            iArr2[i34] = 66;
            i34++;
        }
        if (A02()) {
            iArr2[i34] = 64;
            i34++;
        }
        if (A03()) {
            iArr2[i34] = 54;
            i34++;
        }
        if (A0J()) {
            iArr2[i34] = 59;
            i34++;
        }
        if (A0Q()) {
            iArr2[i34] = 61;
            i34++;
        }
        if (A09()) {
            iArr2[i34] = 69;
            i34++;
        }
        if (A08()) {
            iArr2[i34] = 70;
            i34++;
        }
        if (A0O()) {
            iArr2[i34] = 71;
        }
        this.A1A = iArr2;
        return iArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:1355:0x0ec7 A[Catch: Exception -> 0x0f98, all -> 0x0f9a, TryCatch #3 {Exception -> 0x0f98, blocks: (B:964:0x0342, B:966:0x0369, B:968:0x0375, B:970:0x0380, B:971:0x0381, B:972:0x0386, B:974:0x038c, B:976:0x039a, B:978:0x03a6, B:980:0x03aa, B:981:0x03ba, B:987:0x03cb, B:986:0x03c7, B:985:0x03c2, B:988:0x03cc, B:1271:0x0c82, B:1273:0x0caa, B:1274:0x0cae, B:1308:0x0dc3, B:1310:0x0dd3, B:1312:0x0ddd, B:1314:0x0de1, B:1316:0x0df1, B:1317:0x0df3, B:1319:0x0e0c, B:1321:0x0e12, B:1322:0x0e21, B:1324:0x0e27, B:1326:0x0e2d, B:1329:0x0e5c, B:1331:0x0e62, B:1327:0x0e4a, B:1341:0x0e98, B:1343:0x0ea2, B:1345:0x0ea6, B:1347:0x0eac, B:1349:0x0eb0, B:1350:0x0eb4, B:1366:0x0efe, B:1368:0x0f04, B:1371:0x0f0c, B:1373:0x0f26, B:1375:0x0f2c, B:1376:0x0f3b, B:1380:0x0f54, B:1382:0x0f73, B:1377:0x0f40, B:1355:0x0ec7, B:1357:0x0ed3, B:1359:0x0ee1), top: B:1605:0x0332, outer: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:1364:0x0efa A[PHI: r9 r10 r13 r14
      0x0efa: PHI (r9v31 java.lang.String) = (r9v29 java.lang.String), (r9v34 java.lang.String) binds: [B:1362:0x0ef5, B:1354:0x0ec5] A[DONT_GENERATE, DONT_INLINE]
      0x0efa: PHI (r10v9 java.lang.String) = (r10v8 java.lang.String), (r10v12 java.lang.String) binds: [B:1362:0x0ef5, B:1354:0x0ec5] A[DONT_GENERATE, DONT_INLINE]
      0x0efa: PHI (r13v6 java.lang.Integer) = (r13v4 java.lang.Integer), (r13v11 java.lang.Integer) binds: [B:1362:0x0ef5, B:1354:0x0ec5] A[DONT_GENERATE, DONT_INLINE]
      0x0efa: PHI (r14v5 java.lang.Integer) = (r14v3 java.lang.Integer), (r14v10 java.lang.Integer) binds: [B:1362:0x0ef5, B:1354:0x0ec5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1386:0x0f96  */
    /* JADX WARN: Removed duplicated region for block: B:1409:0x0fda A[Catch: Exception -> 0x1319, all -> 0x131b, TryCatch #11 {all -> 0x131b, blocks: (B:825:0x0028, B:827:0x003d, B:828:0x0053, B:1585:0x1318, B:1587:0x131a, B:834:0x006b, B:836:0x0082, B:1584:0x1314, B:845:0x00bd, B:895:0x01f5, B:897:0x0207, B:899:0x020b, B:901:0x020f, B:903:0x0215, B:904:0x021d, B:906:0x0221, B:912:0x022f, B:913:0x0250, B:918:0x0264, B:924:0x027c, B:926:0x028a, B:928:0x0292, B:929:0x0296, B:931:0x02a6, B:932:0x02aa, B:933:0x02ca, B:935:0x02d3, B:937:0x02d9, B:1078:0x05f8, B:1087:0x0642, B:1089:0x0653, B:1090:0x0661, B:1092:0x066b, B:1094:0x069a, B:1096:0x069e, B:1098:0x06a8, B:1100:0x06ae, B:1102:0x06c0, B:1103:0x06cd, B:1104:0x06da, B:1106:0x06f7, B:1108:0x0707, B:1109:0x070b, B:1112:0x072e, B:1113:0x0764, B:1114:0x0768, B:1115:0x076e, B:1116:0x0774, B:1126:0x0797, B:1128:0x07c4, B:1129:0x07d1, B:1131:0x07e0, B:1133:0x07ef, B:1134:0x07f8, B:1158:0x090e, B:1160:0x091c, B:1162:0x0934, B:1163:0x0956, B:1168:0x0964, B:1174:0x097c, B:1177:0x0989, B:1179:0x09ab, B:1181:0x09b5, B:1182:0x09c6, B:1192:0x09f0, B:1193:0x09f1, B:1196:0x0a1f, B:1187:0x09e8, B:1189:0x09ec, B:1285:0x0ce1, B:1288:0x0ceb, B:1290:0x0d2e, B:1292:0x0d32, B:1294:0x0d36, B:1297:0x0d63, B:1398:0x0fb7, B:1400:0x0fc3, B:1402:0x0fc7, B:1409:0x0fda, B:1403:0x0fca, B:1405:0x0fce, B:1407:0x0fd2, B:1419:0x100e, B:1421:0x101b, B:1422:0x1025, B:1497:0x1163, B:1499:0x118b, B:1501:0x1193, B:1503:0x119d, B:1504:0x11a9, B:1506:0x11b1, B:1508:0x11bb, B:1510:0x11c8, B:1512:0x11cc, B:1513:0x11d7, B:1515:0x11db, B:1517:0x11df, B:1518:0x11e9, B:1520:0x11f8, B:1521:0x11fe, B:1523:0x1214, B:1583:0x1307), top: B:1609:0x0018, outer: #7, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:1413:0x0ffa  */
    /* JADX WARN: Removed duplicated region for block: B:1531:0x1224  */
    /* JADX WARN: Removed duplicated region for block: B:877:0x019a A[Catch: Exception -> 0x12e9, all -> 0x12eb, TryCatch #2 {Exception -> 0x12e9, blocks: (B:854:0x0109, B:856:0x013c, B:857:0x0145, B:866:0x016e, B:868:0x0180, B:870:0x0184, B:872:0x0188, B:874:0x018e, B:875:0x0196, B:877:0x019a, B:883:0x01a8, B:884:0x01c9, B:889:0x01dd, B:1152:0x08fb, B:949:0x030b, B:951:0x0312, B:953:0x0318, B:955:0x031c, B:998:0x0405, B:1000:0x0411, B:1002:0x0417, B:1004:0x041d, B:1006:0x0426, B:1008:0x042c, B:1010:0x0434, B:1020:0x0479, B:1022:0x0485, B:1024:0x048b, B:1026:0x0491, B:1028:0x049a, B:1030:0x04a0, B:1040:0x04cb, B:1042:0x04f2, B:1043:0x04f4, B:1045:0x0504, B:1151:0x08f7, B:1046:0x0535, B:1056:0x0559, B:1058:0x055f, B:1060:0x0565, B:1062:0x0597, B:1063:0x05bb, B:1065:0x05ca, B:1067:0x05d0, B:1144:0x0836, B:1146:0x08a4, B:1150:0x08f2, B:1246:0x0bc5, B:1248:0x0bf6, B:1250:0x0bfa, B:1252:0x0c12, B:1254:0x0c16, B:1255:0x0c1a, B:1261:0x0c58, B:1262:0x0c62, B:1260:0x0c43, B:1431:0x1054, B:1433:0x105a, B:1435:0x106d, B:1437:0x1073, B:1439:0x1079, B:1441:0x107f, B:1444:0x108a, B:1447:0x1094, B:1452:0x10c2, B:1465:0x10ef, B:1468:0x10fb, B:1470:0x1105, B:1471:0x1107, B:1473:0x110e, B:1474:0x1112, B:1476:0x111c, B:1478:0x1120, B:1479:0x1122, B:1481:0x1126, B:1482:0x1128, B:1457:0x10d5, B:1459:0x10db, B:1461:0x10e1, B:1463:0x10e7, B:1464:0x10eb, B:1537:0x1238, B:1539:0x124c, B:1540:0x124e, B:1542:0x1256, B:1544:0x125c, B:1554:0x1291, B:1556:0x12a4, B:1557:0x12a6, B:1559:0x12ae, B:1562:0x12b7), top: B:1604:0x00f9, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:881:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:906:0x0221 A[Catch: Exception -> 0x1319, all -> 0x131b, TryCatch #11 {all -> 0x131b, blocks: (B:825:0x0028, B:827:0x003d, B:828:0x0053, B:1585:0x1318, B:1587:0x131a, B:834:0x006b, B:836:0x0082, B:1584:0x1314, B:845:0x00bd, B:895:0x01f5, B:897:0x0207, B:899:0x020b, B:901:0x020f, B:903:0x0215, B:904:0x021d, B:906:0x0221, B:912:0x022f, B:913:0x0250, B:918:0x0264, B:924:0x027c, B:926:0x028a, B:928:0x0292, B:929:0x0296, B:931:0x02a6, B:932:0x02aa, B:933:0x02ca, B:935:0x02d3, B:937:0x02d9, B:1078:0x05f8, B:1087:0x0642, B:1089:0x0653, B:1090:0x0661, B:1092:0x066b, B:1094:0x069a, B:1096:0x069e, B:1098:0x06a8, B:1100:0x06ae, B:1102:0x06c0, B:1103:0x06cd, B:1104:0x06da, B:1106:0x06f7, B:1108:0x0707, B:1109:0x070b, B:1112:0x072e, B:1113:0x0764, B:1114:0x0768, B:1115:0x076e, B:1116:0x0774, B:1126:0x0797, B:1128:0x07c4, B:1129:0x07d1, B:1131:0x07e0, B:1133:0x07ef, B:1134:0x07f8, B:1158:0x090e, B:1160:0x091c, B:1162:0x0934, B:1163:0x0956, B:1168:0x0964, B:1174:0x097c, B:1177:0x0989, B:1179:0x09ab, B:1181:0x09b5, B:1182:0x09c6, B:1192:0x09f0, B:1193:0x09f1, B:1196:0x0a1f, B:1187:0x09e8, B:1189:0x09ec, B:1285:0x0ce1, B:1288:0x0ceb, B:1290:0x0d2e, B:1292:0x0d32, B:1294:0x0d36, B:1297:0x0d63, B:1398:0x0fb7, B:1400:0x0fc3, B:1402:0x0fc7, B:1409:0x0fda, B:1403:0x0fca, B:1405:0x0fce, B:1407:0x0fd2, B:1419:0x100e, B:1421:0x101b, B:1422:0x1025, B:1497:0x1163, B:1499:0x118b, B:1501:0x1193, B:1503:0x119d, B:1504:0x11a9, B:1506:0x11b1, B:1508:0x11bb, B:1510:0x11c8, B:1512:0x11cc, B:1513:0x11d7, B:1515:0x11db, B:1517:0x11df, B:1518:0x11e9, B:1520:0x11f8, B:1521:0x11fe, B:1523:0x1214, B:1583:0x1307), top: B:1609:0x0018, outer: #7, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:910:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:917:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:988:0x03cc A[Catch: Exception -> 0x0f98, all -> 0x0f9a, TryCatch #3 {Exception -> 0x0f98, blocks: (B:964:0x0342, B:966:0x0369, B:968:0x0375, B:970:0x0380, B:971:0x0381, B:972:0x0386, B:974:0x038c, B:976:0x039a, B:978:0x03a6, B:980:0x03aa, B:981:0x03ba, B:987:0x03cb, B:986:0x03c7, B:985:0x03c2, B:988:0x03cc, B:1271:0x0c82, B:1273:0x0caa, B:1274:0x0cae, B:1308:0x0dc3, B:1310:0x0dd3, B:1312:0x0ddd, B:1314:0x0de1, B:1316:0x0df1, B:1317:0x0df3, B:1319:0x0e0c, B:1321:0x0e12, B:1322:0x0e21, B:1324:0x0e27, B:1326:0x0e2d, B:1329:0x0e5c, B:1331:0x0e62, B:1327:0x0e4a, B:1341:0x0e98, B:1343:0x0ea2, B:1345:0x0ea6, B:1347:0x0eac, B:1349:0x0eb0, B:1350:0x0eb4, B:1366:0x0efe, B:1368:0x0f04, B:1371:0x0f0c, B:1373:0x0f26, B:1375:0x0f2c, B:1376:0x0f3b, B:1380:0x0f54, B:1382:0x0f73, B:1377:0x0f40, B:1355:0x0ec7, B:1357:0x0ed3, B:1359:0x0ee1), top: B:1605:0x0332, outer: #10 }] */
    @Override // p000X.HQU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Buy(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, int i) {
        long j;
        boolean z;
        long j2;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        String strValueOf;
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        SecretString secretString;
        C118265hN c118265hNBG02;
        C138736ef c138736efAyI2;
        C119085j7 c119085j7A0x2;
        List list;
        String str;
        String str2;
        String string;
        Integer numValueOf;
        Integer numValueOf2;
        ImageAttachmentData imageAttachmentData;
        Uri uri;
        ImageAttachmentData imageAttachmentData2;
        String str3;
        ThreadKey threadKey3;
        C070909i c070909iA0M;
        Context context2;
        Intent intentPutExtra;
        ImmutableList immutableList;
        ThreadKey threadKey4;
        Object obj;
        String str4;
        C118265hN c118265hNBG03;
        C118275hO c118275hOA0y;
        String strA0t;
        Long lA0g;
        C118265hN c118265hNBG04;
        C118275hO c118275hOA0y2;
        String strA0t2;
        Long lA0g2;
        ImmutableSet immutableSetA08;
        ParticipantInfo participantInfo;
        UserKey userKey;
        String strA01;
        String str5;
        ThreadKey threadKey5;
        Integer numValueOf3;
        String str6;
        ThreadKey threadKey6;
        Integer numValueOf4;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadview.contextmenu.ContextMenuPluginInterfaceSpec", "onClick");
        str = null;
        String str7 = null;
        try {
            try {
                try {
                    if (i == 40) {
                        if (A0V()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.generatedstickers.contextmenu.thumbup.GeneratedStickerThumbUpMenuItemPluginImplementation", "onClick");
                            GeneratedStickerThumbUpMenuItemPluginImplementation generatedStickerThumbUpMenuItemPluginImplementation = this.A0d;
                            Message message = this.A06;
                            C24750yX.A0G(message, 1);
                            C34376GKp c34376GKp = (C34376GKp) AbstractC272018e.A05(101275);
                            String str8 = message.A1w;
                            if (str8 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C33331bj c33331bj = C5NW.A01;
                            MigColorScheme migColorSchemeB0P = generatedStickerThumbUpMenuItemPluginImplementation.A02.B0P();
                            C24750yX.A0C(migColorSchemeB0P);
                            c34376GKp.A02(context, view, new C5NW(migColorSchemeB0P), str8);
                            z = true;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        c1ye.A00();
                        return false;
                    }
                    if (i == 41) {
                        if (A0U()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.generatedstickers.contextmenu.thumbdown.GeneratedStickerThumbDownMenuItemPluginImplementation", "onClick");
                            GeneratedStickerThumbDownMenuItemPluginImplementation generatedStickerThumbDownMenuItemPluginImplementation = this.A0c;
                            Message message2 = this.A06;
                            C24750yX.A0G(message2, 1);
                            C34376GKp c34376GKp2 = (C34376GKp) AbstractC272018e.A05(101275);
                            FbUserSession fbUserSession = generatedStickerThumbDownMenuItemPluginImplementation.A01;
                            String str9 = message2.A1w;
                            if (str9 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C33331bj c33331bj2 = C5NW.A01;
                            MigColorScheme migColorSchemeB0P2 = generatedStickerThumbDownMenuItemPluginImplementation.A02.B0P();
                            C24750yX.A0C(migColorSchemeB0P2);
                            c34376GKp2.A01(context, view, fbUserSession, new C5NW(migColorSchemeB0P2), str9);
                            z = true;
                            if (zA0F) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        c1ye.A00();
                        return false;
                    }
                    if (i == 48) {
                        if (A0T()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("stickers.generatedstickers.contextmenu.generatesticker.GeneratedStickerGenerateStickerMenuItemPluginImplementation", "onClick");
                            GeneratedStickerGenerateStickerMenuItemPluginImplementation generatedStickerGenerateStickerMenuItemPluginImplementation = this.A0b;
                            LifecycleOwner lifecycleOwner = this.A02;
                            C24750yX.A0G(lifecycleOwner, 2);
                            C273418w c273418wA01 = C273318u.A01(generatedStickerGenerateStickerMenuItemPluginImplementation.A00, 131906);
                            C273418w c273418wA0b = ECF.A0b();
                            ThreadKey threadKey7 = threadSummary.A0i;
                            AbstractC272018e.A05(69471);
                            C41112JcL.A00(c0x0, lifecycleOwner, threadKey7, new O0C(1, c273418wA0b, generatedStickerGenerateStickerMenuItemPluginImplementation, c273418wA01, interfaceC141096ir), "GeneratedStickerGenerateStickerMenuItemPluginImplementation", null);
                            z = true;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        c1ye.A00();
                        return false;
                    }
                    try {
                        try {
                            if (i == 33) {
                                if (A0N()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadview.contextmenuitems.copyitem.CopyMenuItemPluginImplementation", "onClick");
                                    CopyMenuItemPluginImplementation copyMenuItemPluginImplementation = this.A0Y;
                                    C34360GJv.A00((C34360GJv) C273418w.A0D(copyMenuItemPluginImplementation.A03), CopyMenuItemPluginImplementation.A09);
                                    Message message3 = copyMenuItemPluginImplementation.A06;
                                    FbUserSession fbUserSession2 = copyMenuItemPluginImplementation.A02;
                                    Capabilities capabilities = copyMenuItemPluginImplementation.A07;
                                    C33901cz c33901cz = copyMenuItemPluginImplementation.A08;
                                    C272118f.A01(68275);
                                    InterfaceC36394HQt interfaceC36394HQtA00 = C8Z8.A00(message3);
                                    String strA07 = C2A7.A07(fbUserSession2, message3, Boolean.valueOf(interfaceC36394HQtA00.Azi(fbUserSession2, message3, capabilities, interfaceC36394HQtA00.CgX(message3, c33901cz))));
                                    if (strA07 != null) {
                                        copyMenuItemPluginImplementation.A00.setPrimaryClip(ClipData.newPlainText(strA07, strA07));
                                    }
                                    AbstractC165617oR.A1T(ECH.A0e(copyMenuItemPluginImplementation.A05), 2132025755);
                                    z = true;
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                c1ye.A00();
                                return false;
                            }
                            if (i == 38) {
                                if (A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.feedback.goodfeedbackmenuitem.AIBotFeedbackContextMenuItemPluginImplementation", "onClick");
                                    AIBotFeedbackContextMenuItemPluginImplementation aIBotFeedbackContextMenuItemPluginImplementation = this.A0H;
                                    Context context3 = aIBotFeedbackContextMenuItemPluginImplementation.A00;
                                    FbUserSession fbUserSession3 = aIBotFeedbackContextMenuItemPluginImplementation.A01;
                                    C147216tr c147216tr = new C147216tr(fbUserSession3, context3);
                                    Message message4 = aIBotFeedbackContextMenuItemPluginImplementation.A05;
                                    BotResponseMetadata botResponseMetadata = message4.A0o;
                                    if (botResponseMetadata == null || (str6 = botResponseMetadata.A0E) == null) {
                                        throw C18N.A0j();
                                    }
                                    ThreadSummary threadSummary2 = aIBotFeedbackContextMenuItemPluginImplementation.A06;
                                    if (threadSummary2 != null) {
                                        threadKey6 = threadSummary2.A0i;
                                        ImmutableList immutableList2 = threadSummary2.A1B;
                                        if (immutableList2 != null) {
                                            numValueOf4 = Integer.valueOf(immutableList2.size());
                                        }
                                        ParticipantInfo participantInfo2 = message4.A0L;
                                        String str10 = participantInfo2 != null ? participantInfo2.A0G.f3830id : null;
                                        if (threadKey6 != null) {
                                            if (numValueOf4 != null && str10 != null) {
                                                A0Z a0z = (A0Z) C273418w.A0D(aIBotFeedbackContextMenuItemPluginImplementation.A03);
                                                int iIntValue = numValueOf4.intValue();
                                                C24750yX.A0G(fbUserSession3, 0);
                                                A0Z.A00(threadKey6, a0z, AbstractC165597oP.A00(142), str10, str6, "long_tap", "text", null, iIntValue);
                                            }
                                            c147216tr.A01(threadKey6, new AiBotFeedbackParams(str6, null, null), false);
                                        }
                                        z = true;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        threadKey6 = null;
                                    }
                                    numValueOf4 = null;
                                    ParticipantInfo participantInfo22 = message4.A0L;
                                    if (participantInfo22 != null) {
                                    }
                                    if (threadKey6 != null) {
                                    }
                                    z = true;
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                    }
                                }
                                c1ye.A00();
                                return false;
                            }
                            if (i == 44) {
                                if (A04()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.feedback.badfeedbackmenuitem.AIBotBadFeedbackContextMenuItemPluginImplementation", "onClick");
                                    AIBotBadFeedbackContextMenuItemPluginImplementation aIBotBadFeedbackContextMenuItemPluginImplementation = this.A0G;
                                    Context context4 = aIBotBadFeedbackContextMenuItemPluginImplementation.A00;
                                    FbUserSession fbUserSession4 = aIBotBadFeedbackContextMenuItemPluginImplementation.A01;
                                    C147216tr c147216tr2 = new C147216tr(fbUserSession4, context4);
                                    Message message5 = aIBotBadFeedbackContextMenuItemPluginImplementation.A05;
                                    BotResponseMetadata botResponseMetadata2 = message5.A0o;
                                    if (botResponseMetadata2 == null || (str5 = botResponseMetadata2.A0E) == null) {
                                        throw C18N.A0j();
                                    }
                                    ThreadSummary threadSummary3 = aIBotBadFeedbackContextMenuItemPluginImplementation.A06;
                                    if (threadSummary3 != null) {
                                        threadKey5 = threadSummary3.A0i;
                                        ImmutableList immutableList3 = threadSummary3.A1B;
                                        if (immutableList3 != null) {
                                            numValueOf3 = Integer.valueOf(immutableList3.size());
                                        }
                                        ParticipantInfo participantInfo3 = message5.A0L;
                                        String str11 = participantInfo3 != null ? participantInfo3.A0G.f3830id : null;
                                        if (threadKey5 != null) {
                                            if (numValueOf3 != null && str11 != null) {
                                                A0Z a0z2 = (A0Z) C273418w.A0D(aIBotBadFeedbackContextMenuItemPluginImplementation.A03);
                                                int iIntValue2 = numValueOf3.intValue();
                                                C24750yX.A0G(fbUserSession4, 0);
                                                A0Z.A00(threadKey5, a0z2, AbstractC165597oP.A00(141), str11, str5, "long_tap", "text", null, iIntValue2);
                                            }
                                            c147216tr2.A00(threadKey5, new AiBotFeedbackParams(str5, null, null), false);
                                        }
                                        z = true;
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        threadKey5 = null;
                                    }
                                    numValueOf3 = null;
                                    ParticipantInfo participantInfo32 = message5.A0L;
                                    if (participantInfo32 != null) {
                                    }
                                    if (threadKey5 != null) {
                                    }
                                    z = true;
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                    }
                                }
                                c1ye.A00();
                                return false;
                            }
                            if (i == 26) {
                                if (A0K()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.replies.replies.contextmenu.ReplyContextMenuItemPluginImplementation", "onClick");
                                    Message message6 = this.A06;
                                    C24750yX.A0G(message6, 2);
                                    ThreadKey threadKey8 = threadSummary.A0i;
                                    if (threadKey8.A17()) {
                                        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                                        ThreadKey threadKey9 = threadSummary.A0g;
                                        String strValueOf2 = String.valueOf(threadKey9 != null ? AbstractC165617oR.A0j(threadKey9) : null);
                                        String strA0y = AbstractC22353AkE.A0y(threadSummary);
                                        String strA0x = AbstractC22353AkE.A0x(threadKey8);
                                        ParticipantInfo participantInfo4 = message6.A0L;
                                        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf2, strA0y, strA0x, participantInfo4 != null ? participantInfo4.A0G.f3830id : null, AbstractC76793hO.A00(634), "long_press_options", AbstractC22351AkC.A00(708), "thread_view", null, null));
                                    }
                                    interfaceC141096ir.Cg7(message6);
                                    if (AbstractC182408iA.A05(message6) && (strA01 = AbstractC182408iA.A01(context)) != null) {
                                        interfaceC141096ir.Ciu(C2ON.A0Q, C24750yX.A07(new BTO(C0RG.A0j, strA01)));
                                    }
                                    z = true;
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                c1ye.A00();
                                return false;
                            }
                            if (i == 39) {
                                if (A06()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.avatar.avatardetail.contextmenu.avatardetail.AvatarDetailMenuItem", "onClick");
                                    AvatarDetailMenuItem avatarDetailMenuItem = this.A0I;
                                    ThreadSummary threadSummary4 = avatarDetailMenuItem.A04;
                                    z = false;
                                    if (threadSummary4 != null && (participantInfo = avatarDetailMenuItem.A03.A0L) != null && (userKey = participantInfo.A0G) != null) {
                                        AbstractC26282Car.A00(avatarDetailMenuItem.A00, threadSummary4.A0i, userKey, C0RG.A00);
                                        z = true;
                                    }
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                c1ye.A00();
                                return false;
                            }
                            try {
                                try {
                                    if (i == 29) {
                                        if (A0P()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadview.contextmenuitems.menuitems.CancelMenuItemPluginImplementation", "onClick");
                                            CancelMenuItemPluginImplementation cancelMenuItemPluginImplementation = this.A0Z;
                                            Message message7 = this.A06;
                                            FbUserSession fbUserSession5 = this.A03;
                                            C18O.A1M(message7, 2, fbUserSession5);
                                            C34360GJv.A00((C34360GJv) C273418w.A0D(cancelMenuItemPluginImplementation.A04), CancelMenuItemPluginImplementation.A08);
                                            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession5, 132621);
                                            if (!message7.A18.isEmpty()) {
                                                C117415fW c117415fW = (C117415fW) C273418w.A0D(c273418wA02);
                                                String str12 = message7.A1q;
                                                if (str12 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                synchronized (c117415fW) {
                                                    try {
                                                        immutableSetA08 = ImmutableSet.A08(c117415fW.A00.AWR(str12));
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                Iterator<E> it = immutableSetA08.iterator();
                                                boolean zA01 = false;
                                                while (it.hasNext()) {
                                                    zA01 |= C117415fW.A01(c117415fW, (GLD) it.next(), str12);
                                                }
                                                if (zA01) {
                                                    C32878Fds c32878Fds = (C32878Fds) C273418w.A0D(cancelMenuItemPluginImplementation.A05);
                                                    String str13 = message7.A1f;
                                                    if (str13 == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    ThreadKey threadKey10 = message7.A0V;
                                                    if (threadKey10 == null) {
                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                    }
                                                    c32878Fds.A00(context, fbUserSession5, new C35098GkY(fbUserSession5, message7, interfaceC141096ir, cancelMenuItemPluginImplementation), threadKey10, str13, str12, false);
                                                } else {
                                                    C23061AwO c23061AwOA0Q = ECJ.A0Q(context, cancelMenuItemPluginImplementation.A06);
                                                    c23061AwOA0Q.A0M(2132019752);
                                                    c23061AwOA0Q.A05(2132019751);
                                                    c23061AwOA0Q.A0G(GUI.A00, "OK");
                                                    AbstractC22355AkG.A17(c23061AwOA0Q);
                                                }
                                                z = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 57) {
                                        if (A0L()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadsubscriptions.plugin.contextmenu.impl.SubscribeMenuItemPluginImplementation", "onClick");
                                            SubscribeMenuItemPluginImplementation subscribeMenuItemPluginImplementation = this.A0W;
                                            Message message8 = subscribeMenuItemPluginImplementation.A04;
                                            C24750yX.A0G(message8, 0);
                                            InterfaceC22304AjR interfaceC22304AjR = message8.A09;
                                            if (interfaceC22304AjR != null && (c118265hNBG04 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y2 = c118265hNBG04.A0y()) != null && (strA0t2 = c118275hOA0y2.A0t(-188060316)) != null && (lA0g2 = AbstractC18180ln.A0g(strA0t2)) != null) {
                                                long jLongValue = lA0g2.longValue();
                                                ThreadKey threadKey11 = message8.A0V;
                                                if (threadKey11 != null) {
                                                    long jA0w = threadKey11.A0w();
                                                    C273418w.A0G(subscribeMenuItemPluginImplementation.A02);
                                                    FbUserSession fbUserSession6 = subscribeMenuItemPluginImplementation.A01;
                                                    C24750yX.A0G(fbUserSession6, 0);
                                                    CBK cbk = (CBK) C1C7.A02(null, fbUserSession6, 82519);
                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cbk, 0);
                                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35682Gyf(5, jA0w, jLongValue, cbk, mailboxFutureImplA04), false);
                                                }
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 58) {
                                        if (A0M()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.threadsubscriptions.plugin.contextmenu.unsubscribeimpl.UnsubscribeMenuItemPluginImplementation", "onClick");
                                            UnsubscribeMenuItemPluginImplementation unsubscribeMenuItemPluginImplementation = this.A0X;
                                            Message message9 = unsubscribeMenuItemPluginImplementation.A04;
                                            C24750yX.A0G(message9, 0);
                                            InterfaceC22304AjR interfaceC22304AjR2 = message9.A09;
                                            if (interfaceC22304AjR2 != null && (c118265hNBG03 = interfaceC22304AjR2.BG0()) != null && (c118275hOA0y = c118265hNBG03.A0y()) != null && (strA0t = c118275hOA0y.A0t(-1137264824)) != null && (lA0g = AbstractC18180ln.A0g(strA0t)) != null) {
                                                long jLongValue2 = lA0g.longValue();
                                                C273418w.A0G(unsubscribeMenuItemPluginImplementation.A02);
                                                C27848D9r.A01(unsubscribeMenuItemPluginImplementation.A01, jLongValue2);
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 32) {
                                        if (A07()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.bump.bump.contextmenu.BumpMenuItemPluginImplementation", "onClick");
                                            BumpMenuItemPluginImplementation bumpMenuItemPluginImplementation = this.A0J;
                                            A6P a6p = (A6P) C273418w.A0D(bumpMenuItemPluginImplementation.A05);
                                            FbUserSession fbUserSession7 = bumpMenuItemPluginImplementation.A01;
                                            Message message10 = bumpMenuItemPluginImplementation.A07;
                                            ThreadKey threadKey12 = message10.A0V;
                                            C5QF c5qfA0k = ECF.A0k(a6p.A0J(fbUserSession7, threadKey12, bumpMenuItemPluginImplementation.A00.getString(2132019516)));
                                            c5qfA0k.A0G = C8ZZ.A00(message10) ? message10.A0G : MessageRepliedTo.A00(message10, EnumC182988jL.A02);
                                            Message messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                                            MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(bumpMenuItemPluginImplementation.A03);
                                            String str14 = messageA0g.A1q;
                                            if (str14 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            C5QV c5qv = C5QV.A05;
                                            messagingPerformanceLoggerA0G.A0d(threadKey12, str14, "text", c5qv.toString(), 0, message10.A02, 0L, false);
                                            C5QQ c5qq = (C5QQ) C273418w.A0D(bumpMenuItemPluginImplementation.A06);
                                            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("BUMP_A_MESSAGE");
                                            C273418w.A0G(bumpMenuItemPluginImplementation.A02);
                                            c5qq.A0P(c5qv, messageA0g, navigationTriggerA03, "BUMP_A_MESSAGE", C35571gD.A00(fbUserSession7));
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 47) {
                                        if (A0C()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.sharing.sharetogroupmenuitem.impl.ShareToGroupMenuItemPluginImplementation", "onClick");
                                            ShareToGroupMenuItemPluginImplementation shareToGroupMenuItemPluginImplementation = this.A0O;
                                            ThreadSummary threadSummary5 = shareToGroupMenuItemPluginImplementation.A04;
                                            if (threadSummary5 == null || (str4 = shareToGroupMenuItemPluginImplementation.A03.A1f) == null) {
                                                z = false;
                                            } else {
                                                FxK fxK = (FxK) AbstractC272018e.A05(99839);
                                                FbUserSession fbUserSession8 = shareToGroupMenuItemPluginImplementation.A01;
                                                Context context5 = shareToGroupMenuItemPluginImplementation.A00;
                                                long j3 = threadSummary5.A06;
                                                boolean zA0V = C24750yX.A0V(fbUserSession8, context5);
                                                Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(C33651cP.A0N, Long.valueOf(j3), str4));
                                                if (((AbstractC18840mw) C272118f.A01(16709)).A01("com.facebook.katana", 0) != null) {
                                                    Intent data = AbstractC93734aB.A0C().setData(uriA0G);
                                                    C24750yX.A0C(data);
                                                    C45611zV c45611zV = (C45611zV) C273418w.A0D(fxK.A00);
                                                    Integer num = C0RG.A15;
                                                    C24750yX.A0G(num, zA0V ? 1 : 0);
                                                    C45611zV.A05(context5, data, uriA0G, null, fbUserSession8, c45611zV, num, null);
                                                } else {
                                                    C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                                                    if (c111455Kn.A08() && c111455Kn.A09()) {
                                                        ((C111455Kn) AbstractC272018e.A05(67683)).A06(context5, "com.facebook.katana");
                                                    }
                                                }
                                                z = true;
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 34) {
                                        if (A0F()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.editmessage.editmessage.contextmenu.EditMessageMenuItemPluginImplementation", "onClick");
                                            EditMessageMenuItemPluginImplementation editMessageMenuItemPluginImplementation = this.A0R;
                                            C273418w.A0G(editMessageMenuItemPluginImplementation.A02);
                                            C34360GJv c34360GJv = (C34360GJv) C273418w.A0D(editMessageMenuItemPluginImplementation.A03);
                                            FN2 fn2 = EditMessageMenuItemPluginImplementation.A08;
                                            Message message11 = editMessageMenuItemPluginImplementation.A05;
                                            AbstractC22360AkL.A1O(c34360GJv, fn2);
                                            C34360GJv.A00(c34360GJv, fn2);
                                            C4H5 c4h5AfU = interfaceC141096ir.AfU();
                                            C24750yX.A0G(message11, 0);
                                            InitiateMessageEditingEvent initiateMessageEditingEvent = new InitiateMessageEditingEvent();
                                            initiateMessageEditingEvent.A00 = message11;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c4h5AfU.ARf(initiateMessageEditingEvent);
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 30) {
                                        if (A0I()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.pinnedmessages.production.contextmenu.PinMessageV2ContextMenuItemPluginImplementation", "onClick");
                                            PinMessageV2ContextMenuItemPluginImplementation pinMessageV2ContextMenuItemPluginImplementation = this.A0U;
                                            if (((C138216dd) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A04)).A02()) {
                                                Message message12 = pinMessageV2ContextMenuItemPluginImplementation.A0B;
                                                if (message12.A04() != C2A9.A0M) {
                                                    C9H7 c9h7 = (C9H7) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A09);
                                                    FbUserSession fbUserSession9 = pinMessageV2ContextMenuItemPluginImplementation.A01;
                                                    C24750yX.A0G(fbUserSession9, 0);
                                                    int iA03 = ((C100884nR) C273418w.A0D(((C58342jQ) C273418w.A0D(c9h7.A01)).A0F)).A03(C18M.A00(460), "9956");
                                                    String str15 = message12.A1f;
                                                    if (str15 != null && (threadKey4 = message12.A0V) != null && (obj = pinMessageV2ContextMenuItemPluginImplementation.A0C.A00.get(str15)) != null) {
                                                        if (AnonymousClass001.A1U(obj)) {
                                                            FbUserSession fbUserSession10 = pinMessageV2ContextMenuItemPluginImplementation.A01;
                                                            if (((C54182bI) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A03)).A00(threadSummary.A0i)) {
                                                                ((C27576Cxu) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A07)).A01(fbUserSession10, threadKey4, str15);
                                                            } else {
                                                                ((C32907FeZ) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A08)).A00(threadKey4, str15, null);
                                                            }
                                                        } else {
                                                            ((C58342jQ) C273418w.A0D(((C9H7) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A09)).A01)).A0Y().A00(fbUserSession9, "9956");
                                                            if (ThreadKey.A0i(threadKey4)) {
                                                                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(pinMessageV2ContextMenuItemPluginImplementation.A02);
                                                                ThreadKey threadKey13 = threadSummary.A0g;
                                                                c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, threadKey13 != null ? C18O.A0g(threadKey13) : null, AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, "pin_button", "long_press_message_bottom_sheet", "pin_message", "thread_view", null, null));
                                                            }
                                                            if (iA03 <= 0) {
                                                                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A05)).A04(pinMessageV2ContextMenuItemPluginImplementation.A00);
                                                                c23061AwOA04.A0M(2132020855);
                                                                c23061AwOA04.A05(2132020854);
                                                                c23061AwOA04.A0D(new A6k(threadKey4, threadSummary, pinMessageV2ContextMenuItemPluginImplementation, view, str15, 0), 2132020853);
                                                                c23061AwOA04.A07(GUC.A00);
                                                                AbstractC22355AkG.A17(c23061AwOA04);
                                                            } else {
                                                                PinMessageV2ContextMenuItemPluginImplementation.A00(view, threadKey4, threadSummary, pinMessageV2ContextMenuItemPluginImplementation, str15);
                                                            }
                                                        }
                                                    }
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                            } else {
                                                ECH.A1T(ECH.A0e(pinMessageV2ContextMenuItemPluginImplementation.A0A), 2132029019);
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 27) {
                                        if (A0H()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.savedreplies.contextmenu.SavedRepliesContextMenuItemPluginImplementation", "onClick");
                                            SavedRepliesContextMenuItemPluginImplementation savedRepliesContextMenuItemPluginImplementation = this.A0T;
                                            Message message13 = this.A06;
                                            FbUserSession fbUserSession11 = this.A03;
                                            String strA13 = AbstractC93734aB.A13(message13);
                                            Preconditions.checkNotNull(strA13);
                                            ((C34419GQl) savedRepliesContextMenuItemPluginImplementation.A05.get()).A00 = "message_action";
                                            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1678));
                                            if (c62112rgA0A.isSampled()) {
                                                C62112rg.A06(c62112rgA0A, "business__inbox__saved__replies");
                                                C34419GQl.A01(new ES0(), c62112rgA0A, fbUserSession11);
                                            }
                                            savedRepliesContextMenuItemPluginImplementation.A02.get();
                                            C24750yX.A0G(fbUserSession11, 0);
                                            if (C18P.A1O() && C18N.A1X(C1CO.A08(), 36315245568992858L)) {
                                                savedRepliesContextMenuItemPluginImplementation.A01.get();
                                                C34389GLm.A01(context, fbUserSession11, null, strA13, "message_action");
                                            } else {
                                                C27797D4s c27797D4s = new C27797D4s();
                                                C2N6.A07(strA13, "message");
                                                c27797D4s.A02(new SavedRepliesKeyboardOpenParams(strA13, C0RG.A01));
                                                interfaceC141096ir.BjS(c27797D4s.A01(), AbstractC165597oP.A00(57));
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 35) {
                                        if (A0D()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadedreplies.creation.createsubthreadmenuitem.CreateSubthreadMenuItemImplementation", "onClick");
                                            CreateSubthreadMenuItemImplementation createSubthreadMenuItemImplementation = this.A0P;
                                            C33737Fum c33737Fum = (C33737Fum) AbstractC29061Hl.A06(createSubthreadMenuItemImplementation.A01, 82792);
                                            int iA00 = AbstractC17160jp.A00();
                                            C0M4 c0m4 = c33737Fum.A00.A00;
                                            C18N.A0W(c0m4).markerStart(1072834547, iA00);
                                            C18N.A0W(c0m4).markerAnnotate(1072834547, iA00, "isOptimistic", "false");
                                            G0A g0a = new G0A(c33737Fum, iA00);
                                            C272118f.A01(147660);
                                            FbUserSession fbUserSession12 = createSubthreadMenuItemImplementation.A01;
                                            C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession12, 82793);
                                            Context context6 = createSubthreadMenuItemImplementation.A00;
                                            C34820Gfu c34820GfuA01 = ((GDQ) C273318u.A05(context6, 82473)).A01(context6, 2132021125);
                                            c34820GfuA01.ABM();
                                            Context context7 = createSubthreadMenuItemImplementation.A00;
                                            Message message14 = createSubthreadMenuItemImplementation.A02;
                                            C30357EJp c30357EJp = new C30357EJp(1, g0a, createSubthreadMenuItemImplementation, c34820GfuA01, c273418wA022);
                                            C24750yX.A0G(context7, 0);
                                            C24750yX.A0H(message14, 1, fbUserSession12);
                                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                                            ThreadKey threadKey14 = message14.A0V;
                                            if (threadKey14 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, C18O.A0g(threadKey14), "parent_thread_id");
                                            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, message14.A1f, "parent_message_id");
                                            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                                            C273418w.A0J(AbstractC165607oQ.A0J(), c30357EJp, AbstractC22359AkK.A0t(fbUserSession12, AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C30877EdS.class, "CreateCommunityChannelSubThreadMutation", null, "input", "fbandroid", -944119277, 96, 2456060157L, 2456060157L, false, true))));
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 37) {
                                        if (A0E()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadedreplies.creation.viewsubthreadmenuitem.ViewSubthreadMenuItemImplementation", "onClick");
                                            ViewSubthreadMenuItemImplementation viewSubthreadMenuItemImplementation = this.A0Q;
                                            C272118f.A01(67757);
                                            ThreadKey threadKey15 = viewSubthreadMenuItemImplementation.A02.A0U;
                                            if (threadKey15 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            FbUserSession fbUserSession13 = viewSubthreadMenuItemImplementation.A01;
                                            ((CXE) AbstractC29061Hl.A06(fbUserSession13, 82793)).A00(C0RG.A0C, threadKey15.A04);
                                            if (C113005Rn.A00(fbUserSession13)) {
                                                Fh7 fh7 = (Fh7) AbstractC165627oS.A12(viewSubthreadMenuItemImplementation.A00, 100956);
                                                C33738Fun c33738FunA00 = fh7.A00(fbUserSession13);
                                                c33738FunA00.A00.ABM();
                                                fh7.A02(fbUserSession13, new C35045Gjc(view, viewSubthreadMenuItemImplementation, c33738FunA00, fh7, threadKey15), threadKey15);
                                            } else {
                                                ViewSubthreadMenuItemImplementation.A00(viewSubthreadMenuItemImplementation, threadKey15);
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 50) {
                                        if (A0A()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.inthreadtranslation.toggletranslationmenuitem.MessagingInThreadToggleTranslationMenuItemImpl", "onClick");
                                            MessagingInThreadToggleTranslationMenuItemImpl messagingInThreadToggleTranslationMenuItemImpl = this.A0M;
                                            String str16 = messagingInThreadToggleTranslationMenuItemImpl.A03.A1f;
                                            if (str16 == null) {
                                                z = false;
                                            } else {
                                                FbUserSession fbUserSession14 = messagingInThreadToggleTranslationMenuItemImpl.A01;
                                                Object objA06 = AbstractC29061Hl.A06(fbUserSession14, 69323);
                                                C97X c97x = (C97X) objA06;
                                                InterfaceC36394HQt interfaceC36394HQt = messagingInThreadToggleTranslationMenuItemImpl.A04;
                                                Message message15 = messagingInThreadToggleTranslationMenuItemImpl.A03;
                                                boolean zAzi = interfaceC36394HQt.Azi(messagingInThreadToggleTranslationMenuItemImpl.A01, message15, messagingInThreadToggleTranslationMenuItemImpl.A05, interfaceC36394HQt.CgX(message15, messagingInThreadToggleTranslationMenuItemImpl.A06));
                                                boolean z2 = !zAzi;
                                                if (zAzi || messagingInThreadToggleTranslationMenuItemImpl.A04.BS0(messagingInThreadToggleTranslationMenuItemImpl.A03)) {
                                                    synchronized (objA06) {
                                                        try {
                                                            C97X.A02(c97x, str16, z2);
                                                        } catch (Throwable th2) {
                                                            throw th2;
                                                        }
                                                    }
                                                    if (!zAzi) {
                                                    }
                                                    z = true;
                                                } else {
                                                    C35564GuR c35564GuR = new C35564GuR(view, messagingInThreadToggleTranslationMenuItemImpl);
                                                    Context context8 = messagingInThreadToggleTranslationMenuItemImpl.A00;
                                                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                                                    String strBOA = messagingInThreadToggleTranslationMenuItemImpl.A04.BOA();
                                                    synchronized (objA06) {
                                                        try {
                                                            C24750yX.A0G(fbUserSession14, 0);
                                                            C18O.A1M(context8, 1, strBOA);
                                                            C97X.A02(c97x, str16, true);
                                                            c97x.A04(fbUserSession14, threadKeyA0b, (C35563GuQ) C273418w.A0D(c97x.A01), c35564GuR, str16, strBOA);
                                                        } catch (Throwable th3) {
                                                            throw th3;
                                                        }
                                                    }
                                                }
                                                AbstractC272018e.A05(67845);
                                                Context context9 = messagingInThreadToggleTranslationMenuItemImpl.A00;
                                                C28051Cd c28051Cd = AbstractC178738ak.A00;
                                                C24750yX.A0H(fbUserSession14, 1, context9);
                                                C48c c48cA0A = C273418w.A0A(C18N.A0L());
                                                c48cA0A.Ck8(C18O.A0K(AbstractC178738ak.A00, AbstractC10760Rg.A0N(((FbUserSessionImpl) fbUserSession14).A00, '/')), 4);
                                                c48cA0A.commit();
                                                z = true;
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 10) {
                                        if (A0S()) {
                                            try {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.wellbeing.reportingenforcement.messagelongpress.reportappattributionmenuitemplugin.ReportAppAttributionMenuItemPluginImplementation", "onClick");
                                                try {
                                                    FbUserSession fbUserSession15 = this.A03;
                                                    Message message16 = this.A06;
                                                    InterfaceC187048r6 interfaceC187048r6 = this.A05;
                                                    Capabilities capabilities2 = this.A0A;
                                                    AbstractC22363AkO.A0u(3, fbUserSession15, message16, interfaceC187048r6, capabilities2);
                                                    C273418w c273418wA023 = AbstractC29061Hl.A02(fbUserSession15, 66539);
                                                    C273418w c273418wA0c = AbstractC93734aB.A0c();
                                                    C273418w c273418wA00 = C273518x.A00(67132);
                                                    C273418w c273418wA002 = C273518x.A00(99686);
                                                    C113325Ti c113325Ti = (C113325Ti) AbstractC272018e.A05(67969);
                                                    Integer num2 = C0RG.A0C;
                                                    EnumC113335Tj enumC113335TjA00 = c113325Ti.A00(fbUserSession15, threadSummary, num2);
                                                    C273418w c273418wA012 = C273318u.A01(context, 65696);
                                                    C113355Tl c113355Tl = (C113355Tl) AbstractC272018e.A05(100163);
                                                    ParticipantInfo participantInfo5 = message16.A0L;
                                                    if (participantInfo5 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    boolean zA0B = c113355Tl.A0B(threadSummary, participantInfo5.A0G);
                                                    ThreadKey threadKey16 = threadSummary.A0i;
                                                    if (ThreadKey.A0i(threadKey16) && !zA0B && capabilities2.A00(93)) {
                                                        ReportAppAttributionMenuItemPluginImplementation.A01(message16, threadSummary);
                                                        C34118G7t c34118G7t = (C34118G7t) AbstractC272018e.A05(100021);
                                                        if (enumC113335TjA00 == null || !AbstractC158037b7.A00(fbUserSession15, threadSummary, num2, EnumC113315Th.A0P.serverEntryPoint)) {
                                                            c34118G7t.A00 = new C35142GlH(context, c0x0, fbUserSession15, c273418wA023, c273418wA0c, c273418wA00, c273418wA012, c273418wA002, interfaceC187048r6, enumC113335TjA00, message16, threadSummary);
                                                            MigColorScheme migColorSchemeB0P3 = interfaceC187048r6.B0P();
                                                            C24750yX.A0C(migColorSchemeB0P3);
                                                            Resources resources = context.getResources();
                                                            C23061AwO c23061AwOA00 = C23061AwO.A00(context, migColorSchemeB0P3);
                                                            c23061AwOA00.A0M(2132022733);
                                                            c23061AwOA00.A0J(resources.getString(2132022732, resources.getString(2132022450)));
                                                            c23061AwOA00.A0K(true);
                                                            GUS.A02(c23061AwOA00, c34118G7t, 30, 2132031651);
                                                            c23061AwOA00.A0E(GUS.A00(c34118G7t, 31), resources.getString(2132031650, resources.getString(2132022450)));
                                                            c23061AwOA00.A0C(DialogInterfaceOnClickListenerC34467GTw.A00, 2132021593);
                                                            c23061AwOA00.A03();
                                                        } else {
                                                            c34118G7t.A00 = new C35141GlG(c0x0, fbUserSession15, c273418wA023, c273418wA0c, c273418wA00, c273418wA012, c273418wA002, enumC113335TjA00, message16, threadSummary);
                                                            c34118G7t.A00(context, c0x0);
                                                        }
                                                    } else {
                                                        if (threadKey16.A17()) {
                                                            ReportAppAttributionMenuItemPluginImplementation.A01(message16, threadSummary);
                                                        }
                                                        C181278g2 c181278g2 = (C181278g2) C273418w.A0D(c273418wA023);
                                                        C02P c02p = (C02P) C273418w.A0D(c273418wA0c);
                                                        C273418w.A0G(c273418wA00);
                                                        ReportAppAttributionMenuItemPluginImplementation.A00(c0x0, fbUserSession15, c02p, ECH.A0J(c273418wA012), enumC113335TjA00, (GE3) C273418w.A0D(c273418wA002), message16, c181278g2, threadSummary, EnumC113315Th.A0P);
                                                        if (C2TH.A08(threadSummary)) {
                                                            C272118f.A01(100340);
                                                            String str17 = message16.A1f;
                                                            Long lA12 = AbstractC165607oQ.A12(threadKey16);
                                                            if (str17 == null) {
                                                                str17 = ConstantsKt.CAMERA_ID_FRONT;
                                                            }
                                                            C30185ECc.A0C(fbUserSession15, lA12, C05A.A03(AbstractC93754aD.A1b("MESSAGE_ID", str17)), 48, 24, 13);
                                                        }
                                                    }
                                                    z = true;
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } finally {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 31) {
                                        if (A0G()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.faq.contextmenu.BusinessInboxFAQContextMenuItemImplementation", "onClick");
                                            BusinessInboxFAQContextMenuItemImplementation businessInboxFAQContextMenuItemImplementation = this.A0S;
                                            ((GE2) C273418w.A0D(businessInboxFAQContextMenuItemImplementation.A02)).A02();
                                            C48c c48cEdit = C18P.A0W().edit();
                                            C28051Cd c28051Cd2 = C23A.A0F;
                                            C24750yX.A0D(c28051Cd2);
                                            C18N.A1I(c48cEdit, c28051Cd2, true);
                                            C179398by c179398by = (C179398by) AbstractC29061Hl.A06(businessInboxFAQContextMenuItemImplementation.A01, 66612);
                                            AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = c179398by.A00().A01;
                                            if (automatedResponseCustomQuestionSettingModel == null || !automatedResponseCustomQuestionSettingModel.A02) {
                                                c070909iA0M = C18O.A0M();
                                                context2 = businessInboxFAQContextMenuItemImplementation.A00;
                                                intentPutExtra = C18N.A0E(context2, BusinessInboxFAQSettingActivity.class).putExtra("faq_creation_activity_entry_point", "message_action");
                                            } else {
                                                ((C32987Fgk) AbstractC29061Hl.A06(c179398by.A00, 100674)).A01("message_action");
                                                AutomatedResponseCustomQuestionListModel automatedResponseCustomQuestionListModel = c179398by.A00().A00;
                                                int size = (automatedResponseCustomQuestionListModel == null || (immutableList = automatedResponseCustomQuestionListModel.A00) == null) ? 0 : immutableList.size();
                                                c070909iA0M = C18O.A0M();
                                                context2 = businessInboxFAQContextMenuItemImplementation.A00;
                                                Intent intentPutExtra2 = C18N.A0E(context2, BusinessInboxFAQCreationActivity.class).putExtra("faq_creation_activity_mode", "add").putExtra("faq_creation_activity_entry_point", "message_action");
                                                String strA132 = AbstractC93734aB.A13(businessInboxFAQContextMenuItemImplementation.A03);
                                                if (strA132 == null) {
                                                    strA132 = "";
                                                }
                                                intentPutExtra = intentPutExtra2.putExtra("faq_creation_activity_editing_faq_model", AbstractC33211Fln.A00(strA132, size));
                                            }
                                            c070909iA0M.A0B(context2, intentPutExtra);
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 43) {
                                        if (A0R()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.reportingenforcement.messagelongpress.metagenmessagecontext.MetaGenMessageContextImplementation", "onClick");
                                            Message message17 = this.A06;
                                            C24750yX.A0G(message17, 3);
                                            C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                                            N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.mwb.metagen_context.bottom_sheet");
                                            n3iA0D.A02("message_id", message17.A1f);
                                            n3iA0D.A02(AbstractC165597oP.A00(39), AbstractC93734aB.A13(message17));
                                            ParticipantInfo participantInfo6 = message17.A0L;
                                            n3iA0D.A02("sender_id", participantInfo6 != null ? participantInfo6.A0G.f3830id : null);
                                            C44827L7j.A02(context, c0x0, null, c44827L7jA06, n3iA0D.A00(), 90, 48);
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 45) {
                                        if (A0B()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.polls.pollcreationmenuitem.impl.PollCreationMenuItemPluginImplementation", "onClick");
                                            PollCreationMenuItemPluginImplementation pollCreationMenuItemPluginImplementation = this.A0N;
                                            ThreadSummary threadSummary6 = pollCreationMenuItemPluginImplementation.A04;
                                            if (threadSummary6 == null) {
                                                z = false;
                                            } else {
                                                ThreadKey threadKey17 = threadSummary6.A0i;
                                                C2N6.A07(threadKey17, "threadKey");
                                                EnumC198449Za enumC198449Za = EnumC198449Za.MESSAGE_LONG_TAP;
                                                Message message18 = pollCreationMenuItemPluginImplementation.A03;
                                                PollingInputParams pollingInputParams = new PollingInputParams(enumC198449Za, threadKey17, null, null, AbstractC93734aB.A13(message18), false);
                                                C24750yX.A0C(threadKey17);
                                                interfaceC165037nE.Cfe(EDJ.A04(pollingInputParams, GPQ.A00, threadKey17));
                                                C33736Ful c33736Ful = (C33736Ful) AbstractC272018e.A05(100947);
                                                FbUserSession fbUserSession16 = pollCreationMenuItemPluginImplementation.A01;
                                                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC22354AkF.A04(fbUserSession16, 0), "message_action");
                                                if (c62112rgA0A2.isSampled() && (str3 = message18.A1f) != null && (threadKey3 = message18.A0V) != null) {
                                                    long jA0w2 = threadKey3.A0w();
                                                    c62112rgA0A2.A7f("action", "poll");
                                                    AbstractC93734aB.A1M(c62112rgA0A2, AbstractC22351AkC.A00(602));
                                                    c62112rgA0A2.A7f("message_type", ((C82883ss) C273418w.A0D(c33736Ful.A00)).A01(fbUserSession16, message18));
                                                    c62112rgA0A2.A7f("thread_type", ThreadKey.A0q(threadKey3) ? "1v1" : "group");
                                                    c62112rgA0A2.A7f("mid", str3);
                                                    c62112rgA0A2.A7f("reaction", "NULL");
                                                    c62112rgA0A2.A7f(AbstractC93724aA.A00(449), "NULL");
                                                    c62112rgA0A2.A6X(AbstractC93724aA.A00(477), Long.valueOf(jA0w2));
                                                    c62112rgA0A2.A7f("recipient_id", null);
                                                    c62112rgA0A2.A6X(AbstractC93724aA.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH), null);
                                                    c62112rgA0A2.A6Z("extra", null);
                                                    c62112rgA0A2.Beo();
                                                }
                                                z = true;
                                            }
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 65) {
                                        if (A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.aieditmenuitem.AiBotImageEditMenuItemPluginImplementation", "onClick");
                                            AiBotImageEditMenuItemPluginImplementation aiBotImageEditMenuItemPluginImplementation = this.A0C;
                                            Message message19 = this.A06;
                                            C24750yX.A0G(message19, 0);
                                            Long lA00 = AbstractC182408iA.A00(message19);
                                            if (lA00 != null) {
                                                long jLongValue3 = lA00.longValue();
                                                Parcelable parcelable = menuDialogItem.A04;
                                                if ((parcelable instanceof ImageAttachmentData) && (imageAttachmentData2 = (ImageAttachmentData) parcelable) != null) {
                                                    String strValueOf3 = String.valueOf(jLongValue3);
                                                    String strA03 = C24750yX.A03(imageAttachmentData2.A06.A02);
                                                    BotResponseMetadata botResponseMetadata3 = message19.A0o;
                                                    BSV bsv = new BSV((Integer) null, (Integer) null, strValueOf3, strA03, botResponseMetadata3 != null ? botResponseMetadata3.A0G : null, 112, AbstractC182408iA.A04(message19));
                                                    C272118f.A01(67762);
                                                    ThreadKey threadKey18 = message19.A0V;
                                                    boolean zA1X = (threadKey18 == null || !threadKey18.A13()) ? C18N.A1X(AbstractC93734aB.A0o(aiBotImageEditMenuItemPluginImplementation.A00, 0), 72341001750649126L) : C18N.A1X(AbstractC93734aB.A0o(aiBotImageEditMenuItemPluginImplementation.A00, 0), 72341001750124835L);
                                                    C30198ECq c30198ECqA00 = AbstractC30195ECn.A00();
                                                    if (zA1X) {
                                                        C22367AkT c22367AkTA00 = c30198ECqA00.A00();
                                                        if (c22367AkTA00 != null) {
                                                            c22367AkTA00.A0B(context, c0x0, bsv, threadSummary.A0i, CKZ.A08, C18O.A0e(), C18O.A0e(), new C22602AoL(interfaceC141096ir, 30), true);
                                                        }
                                                    } else {
                                                        C22367AkT c22367AkTA002 = c30198ECqA00.A00();
                                                        if (c22367AkTA002 != null) {
                                                            c22367AkTA002.A0A(context, c0x0, bsv, threadSummary.A0i, CKZ.A08, null, C18O.A0e(), new C29960E3b(interfaceC141096ir, 4), true, true);
                                                        }
                                                    }
                                                }
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 66) {
                                        if (A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.editwithaiforuserimagesmenuitem.EditWithAiForUserImagesMenuItemImplementation", "onClick");
                                            EditWithAiForUserImagesMenuItemImplementation editWithAiForUserImagesMenuItemImplementation = this.A0D;
                                            Parcelable parcelable2 = menuDialogItem.A04;
                                            if (!(parcelable2 instanceof ImageAttachmentData) || (imageAttachmentData = (ImageAttachmentData) parcelable2) == null) {
                                                Attachment attachment = (Attachment) ECF.A1C(editWithAiForUserImagesMenuItemImplementation.A01.A10);
                                                if (attachment != null) {
                                                    ImageUrl imageUrlA00 = attachment.A07.A03.A00(C2d6.A02);
                                                    str2 = attachment.A0H;
                                                    if (imageUrlA00 != null) {
                                                        string = imageUrlA00.A02;
                                                        numValueOf = Integer.valueOf(imageUrlA00.A01);
                                                        numValueOf2 = Integer.valueOf(imageUrlA00.A00);
                                                    } else {
                                                        string = null;
                                                        numValueOf = null;
                                                        numValueOf2 = null;
                                                    }
                                                    if (str2 != null && string != null) {
                                                        if (numValueOf == null || numValueOf2 == null || numValueOf.intValue() <= 0 || numValueOf2.intValue() <= 0) {
                                                            numValueOf = null;
                                                            numValueOf2 = null;
                                                        }
                                                        BSV bsv2 = new BSV(numValueOf, numValueOf2, str2, string, (String) null, 64, false);
                                                        C272118f.A01(67762);
                                                        ThreadKey threadKey19 = editWithAiForUserImagesMenuItemImplementation.A01.A0V;
                                                        boolean zA1X2 = (threadKey19 == null || !threadKey19.A13()) ? C18N.A1X(AbstractC93734aB.A0o(editWithAiForUserImagesMenuItemImplementation.A00, 0), 72341001750649126L) : C18N.A1X(AbstractC93734aB.A0o(editWithAiForUserImagesMenuItemImplementation.A00, 0), 72341001750124835L);
                                                        C22367AkT c22367AkTA0G = C18O.A0G();
                                                        if (zA1X2) {
                                                            if (c22367AkTA0G != null) {
                                                                c22367AkTA0G.A0B(context, c0x0, bsv2, threadSummary.A0i, CKZ.A09, C18O.A0e(), C18O.A0e(), new C22602AoL(interfaceC141096ir, 31), true);
                                                            }
                                                        } else if (c22367AkTA0G != null) {
                                                            c22367AkTA0G.A0A(context, c0x0, bsv2, threadSummary.A0i, CKZ.A09, null, C18O.A0e(), new C29960E3b(interfaceC141096ir, 6), true, true);
                                                        }
                                                        z = true;
                                                    }
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                }
                                                z = false;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            } else {
                                                str2 = imageAttachmentData.A0C;
                                                ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
                                                string = (imageAttachmentUris == null || (uri = imageAttachmentUris.A02) == null) ? null : uri.toString();
                                                numValueOf = Integer.valueOf(imageAttachmentData.A03);
                                                numValueOf2 = Integer.valueOf(imageAttachmentData.A02);
                                                if (str2 == null || string == null) {
                                                }
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 64) {
                                        if (A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.imaginememenuitem.ImagineMeMenuItemPluginImplementation", "onClick");
                                            Message message20 = this.A06;
                                            C24750yX.A0G(message20, 0);
                                            if (AbstractC182408iA.A05(message20)) {
                                                BotResponseMetadata botResponseMetadata4 = message20.A0o;
                                                if (botResponseMetadata4 != null) {
                                                    str = botResponseMetadata4.A0G;
                                                    if (str != null) {
                                                        C03R c03rA01 = A2a.A01(context, str);
                                                        String str18 = (String) c03rA01.first;
                                                        interfaceC141096ir.Ciu(C2ON.A0g, (List) c03rA01.second);
                                                        interfaceC141096ir.A8n(str18);
                                                        interfaceC141096ir.CfS();
                                                    }
                                                }
                                                z = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else {
                                                AIGeneratedMetadata aIGeneratedMetadata = message20.A0n;
                                                if (aIGeneratedMetadata != null && (list = aIGeneratedMetadata.A04) != null) {
                                                    str = (String) AbstractC12100Xa.A0V(list);
                                                    if (str != null) {
                                                    }
                                                }
                                                z = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 54) {
                                        if (A03()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.reimaginemenuitem.AiBotReimagineContextMenuItem", "onClick");
                                            Message message21 = this.A06;
                                            ArrayList arrayListA0v = AbstractC22355AkG.A0v(message21, 0);
                                            String strA012 = AbstractC182408iA.A01(context);
                                            if (strA012 != null) {
                                                arrayListA0v.add(new BTO(C0RG.A0j, strA012));
                                            }
                                            interfaceC141096ir.Cg7(message21);
                                            interfaceC141096ir.Ciu(C2ON.A0g, arrayListA0v);
                                            interfaceC141096ir.A8n(C18N.A0t(context, 2132018201));
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 59) {
                                        if (A0J()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.contextmenu.sharemessagetostorycontextmenuitem.ShareMessageToStoryContextMenuItemImplementation", "onClick");
                                            ShareMessageToStoryContextMenuItemImplementation shareMessageToStoryContextMenuItemImplementation = this.A0V;
                                            ThreadSummary threadSummary7 = shareMessageToStoryContextMenuItemImplementation.A04;
                                            if (threadSummary7 != null) {
                                                C272118f.A01(68126);
                                                Message message22 = shareMessageToStoryContextMenuItemImplementation.A03;
                                                ImmutableList immutableList4 = message22.A18;
                                                boolean zA1a = AbstractC165607oQ.A1a(immutableList4);
                                                InterfaceC22304AjR interfaceC22304AjR3 = message22.A09;
                                                String str19 = null;
                                                boolean zA1S = AnonymousClass001.A1S((interfaceC22304AjR3 == null || (c118265hNBG02 = interfaceC22304AjR3.BG0()) == null || (c138736efAyI2 = c118265hNBG02.AyI()) == null || (c119085j7A0x2 = c138736efAyI2.A0x()) == null) ? null : AbstractC165607oQ.A15(c119085j7A0x2));
                                                FbUserSession fbUserSession17 = shareMessageToStoryContextMenuItemImplementation.A01;
                                                long j4 = threadSummary7.A0i.A04;
                                                String str20 = !zA1a ? "Photo" : zA1S ? "Link" : "Text";
                                                C24750yX.A0G(fbUserSession17, 0);
                                                C22369AkV.A08(Long.valueOf(j4), C05A.A03(AbstractC93754aD.A1b(AbstractC165597oP.A00(133), str20)), 224, 117, 2);
                                                C272118f.A01(69123);
                                                if (!zA1a) {
                                                    strValueOf = AbstractC93734aB.A0r(immutableList4, 0).A0G.toString();
                                                } else if (zA1S) {
                                                    strValueOf = String.valueOf((interfaceC22304AjR3 == null || (c118265hNBG0 = interfaceC22304AjR3.BG0()) == null || (c138736efAyI = c118265hNBG0.AyI()) == null || (c119085j7A0x = c138736efAyI.A0x()) == null) ? null : AbstractC165607oQ.A15(c119085j7A0x));
                                                } else {
                                                    strValueOf = null;
                                                }
                                                String strA133 = AbstractC93734aB.A13(message22);
                                                if (AbstractC29281Ij.A0A(strA133)) {
                                                    strA133 = "";
                                                }
                                                Context context10 = shareMessageToStoryContextMenuItemImplementation.A00;
                                                String str21 = threadSummary7.A1s;
                                                GroupThreadData groupThreadDataAqk = threadSummary7.Aqk();
                                                String str22 = groupThreadDataAqk != null ? groupThreadDataAqk.A0A : null;
                                                int i2 = (int) threadSummary7.A0E;
                                                Uri uri2 = threadSummary7.A0S;
                                                String string2 = uri2 != null ? uri2.toString() : null;
                                                String strA0r = AbstractC165617oR.A0r(j4);
                                                Integer num3 = C0RG.A01;
                                                ParticipantInfo participantInfo7 = message22.A0L;
                                                if (participantInfo7 == null || (secretString = participantInfo7.A0A) == null) {
                                                    if (participantInfo7 != null) {
                                                    }
                                                    GFU.A00(context10, EnumC52224Pgn.TEXT, fbUserSession17, num3, str21, str22, string2, strA0r, strA133, str7, str19, message22.A1f, strValueOf, i2);
                                                } else {
                                                    str7 = secretString.A00;
                                                }
                                                SecretString secretString2 = participantInfo7.A0C;
                                                if (secretString2 != null) {
                                                    str19 = secretString2.A00;
                                                }
                                                GFU.A00(context10, EnumC52224Pgn.TEXT, fbUserSession17, num3, str21, str22, string2, strA0r, strA133, str7, str19, message22.A1f, strValueOf, i2);
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 61) {
                                        if (A0Q()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.translation.contextmenu.TranslationContextMenuItemImpl", "onClick");
                                            TranslationContextMenuItemImpl translationContextMenuItemImpl = this.A0a;
                                            C209009wY c209009wY = (C209009wY) AbstractC272018e.A05(69475);
                                            FbUserSession fbUserSession18 = translationContextMenuItemImpl.A01;
                                            Message message23 = translationContextMenuItemImpl.A04;
                                            ThreadKey threadKey20 = message23.A0V;
                                            c209009wY.A00(c0x0, fbUserSession18, threadKey20, null);
                                            C273418w c273418wA024 = AbstractC29061Hl.A02(AbstractC165627oS.A0L().A02(), 69324);
                                            String str23 = message23.A1f;
                                            if (str23 != null) {
                                                C9YH c9yhA00 = TranslationContextMenuItemImpl.A00(translationContextMenuItemImpl);
                                                C9YH c9yh = C9YH.A06;
                                                if (c9yhA00 == c9yh && translationContextMenuItemImpl.A06.BS0(translationContextMenuItemImpl.A04)) {
                                                    ((C1926696p) C273418w.A0D(c273418wA024)).A08(C9YH.A05, str23);
                                                } else if (TranslationContextMenuItemImpl.A00(translationContextMenuItemImpl) == C9YH.A05 && translationContextMenuItemImpl.A06.BS0(translationContextMenuItemImpl.A04)) {
                                                    ((C1926696p) C273418w.A0D(c273418wA024)).A08(c9yh, str23);
                                                    ThreadSummary threadSummary8 = translationContextMenuItemImpl.A05;
                                                    if (threadSummary8 != null && (threadKey2 = threadSummary8.A0i) != null) {
                                                        C273418w.A0G(translationContextMenuItemImpl.A02);
                                                        A2F.A00(fbUserSession18, threadKey2, C0RG.A0N);
                                                    }
                                                } else {
                                                    ThreadSummary threadSummary9 = translationContextMenuItemImpl.A05;
                                                    if (threadSummary9 != null && (threadKey = threadSummary9.A0i) != null) {
                                                        C273418w.A0G(translationContextMenuItemImpl.A02);
                                                        A2F.A00(fbUserSession18, threadKey, C0RG.A01);
                                                    }
                                                    C35565GuS c35565GuS = new C35565GuS(view, c273418wA024, translationContextMenuItemImpl, str23);
                                                    C1926696p c1926696p = (C1926696p) C273418w.A0D(c273418wA024);
                                                    Context context11 = translationContextMenuItemImpl.A00;
                                                    if (threadKey20 != null) {
                                                        String strBOA2 = translationContextMenuItemImpl.A06.BOA();
                                                        synchronized (c1926696p) {
                                                            try {
                                                                C18O.A1L(context11, 0, strBOA2);
                                                                C1926696p.A02(c1926696p, C9YH.A03, str23);
                                                                c1926696p.A04(c1926696p.A01, threadKey20, (AEH) C273418w.A0D(c1926696p.A02), c35565GuS, str23, strBOA2);
                                                            } catch (Throwable th4) {
                                                                throw th4;
                                                            }
                                                        }
                                                    }
                                                    z = false;
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                }
                                                z = true;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            } else {
                                                z = false;
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 69) {
                                        if (A09()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.business.feedback.goodfeedbackmenuitem.BusinessResponseGoodFeedbackContextMenuItemPluginImplementation", "onClick");
                                            BusinessResponseGoodFeedbackContextMenuItemPluginImplementation businessResponseGoodFeedbackContextMenuItemPluginImplementation = this.A0L;
                                            Context context12 = businessResponseGoodFeedbackContextMenuItemPluginImplementation.A00;
                                            C24750yX.A0G(context12, 1);
                                            C273418w c273418wA003 = C273318u.A00(98414);
                                            ThreadSummary threadSummary10 = businessResponseGoodFeedbackContextMenuItemPluginImplementation.A04;
                                            ThreadKey threadKey21 = threadSummary10 != null ? threadSummary10.A0i : null;
                                            Message message24 = businessResponseGoodFeedbackContextMenuItemPluginImplementation.A03;
                                            String str24 = message24.A1f;
                                            ParticipantInfo participantInfo8 = message24.A0L;
                                            String str25 = participantInfo8 != null ? participantInfo8.A0G.f3830id : null;
                                            if (threadKey21 != null) {
                                                FbUserSession fbUserSession19 = businessResponseGoodFeedbackContextMenuItemPluginImplementation.A01;
                                                BusinessResponseFeedbackParams businessResponseFeedbackParams = new BusinessResponseFeedbackParams(str24, C0RG.A00, str25);
                                                C24750yX.A0G(fbUserSession19, 0);
                                                ((G6J) C273418w.A0D(c273418wA003)).A00(context12, fbUserSession19, threadKey21, businessResponseFeedbackParams, false);
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                        c1ye.A00();
                                        return false;
                                    }
                                    if (i == 70) {
                                        if (A08()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.business.feedback.badfeedbackmenuitem.BusinessResponseBadFeedbackContextMenuItemPluginImplementation", "onClick");
                                            BusinessResponseBadFeedbackContextMenuItemPluginImplementation businessResponseBadFeedbackContextMenuItemPluginImplementation = this.A0K;
                                            Context context13 = businessResponseBadFeedbackContextMenuItemPluginImplementation.A00;
                                            C24750yX.A0G(context13, 1);
                                            C273418w c273418wA004 = C273318u.A00(98414);
                                            ThreadSummary threadSummary11 = businessResponseBadFeedbackContextMenuItemPluginImplementation.A04;
                                            ThreadKey threadKey22 = threadSummary11 != null ? threadSummary11.A0i : null;
                                            Message message25 = businessResponseBadFeedbackContextMenuItemPluginImplementation.A03;
                                            String str26 = message25.A1f;
                                            ParticipantInfo participantInfo9 = message25.A0L;
                                            String str27 = participantInfo9 != null ? participantInfo9.A0G.f3830id : null;
                                            if (threadKey22 != null) {
                                                FbUserSession fbUserSession20 = businessResponseBadFeedbackContextMenuItemPluginImplementation.A01;
                                                BusinessResponseFeedbackParams businessResponseFeedbackParams2 = new BusinessResponseFeedbackParams(str26, C0RG.A01, str27);
                                                C24750yX.A0G(fbUserSession20, 0);
                                                ((G6J) C273418w.A0D(c273418wA004)).A00(context13, fbUserSession20, threadKey22, businessResponseFeedbackParams2, false);
                                            }
                                            z = true;
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        }
                                    } else if (i == 71 && A0O()) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.contextmenuitems.debugitem.MessageDebugMenuItemPluginImplementation", "onClick");
                                        C24750yX.A0G(this.A06, 1);
                                        throw AnonymousClass001.A0R("logger$delegate");
                                    }
                                    c1ye.A00();
                                    return false;
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                        }
                    } catch (Exception e3) {
                        throw e3;
                    }
                    return z;
                } catch (Throwable th7) {
                    th = th7;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                }
            } catch (Exception e4) {
                throw e4;
            }
        } finally {
            c1ye.A00();
        }
    }
}
