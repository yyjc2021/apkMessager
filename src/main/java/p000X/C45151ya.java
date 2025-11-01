package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.CloseConnectionRenderStart;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxDataRendered;
import com.facebook.messaging.communitymessaging.plugins.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.itemslogging.ChannelListItemsLoggingImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.itemviewbinder.managechannelviewbinder.ManageChannelItemViewBinderImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.sectionheader.C0132x6a52ce0;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatsheaderviewbinder.SuggestedCommunityChatsHeaderViewBinderImplementation;
import com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.vlistitemviewbinder.FriendRequestVListItemViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.headerviewbinder.PeopleYouMayKnowHeaderViewBinderImplementation;
import com.facebook.messaging.friending.plugins.pymkinboxviewbinders.itemviewbinder.PeopleYouMayKnowItemViewBinderImplementation;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.nullstateviewbinder.InboxSubtabsNullStateItemViewBinderImplementation;
import com.facebook.messaging.marketplace.plugins.folder.itemviewbinder.MarketplaceFolderItemViewBinderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.itemslogger.SpamFolderItemsLoggerImplementation;
import com.facebook.messaging.newfriendbump.plugins.inboxfolder.itemviewbinder.NewFriendBumpOverflowFolderItemViewBinderImplementation;
import com.facebook.messaging.support.plugins.inboxfolder.itemviewbinder.SupportInboxFolderItemViewBinderImpl;
import com.facebook.messaging.threadlist.plugins.messengerui.itemviewbinder.threaditem.ThreadItemComponentPlugin;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.inboxfolder.itemviewbinder.MessageRequestInboxFolderItemViewBinderImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListRendered;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45151ya extends AbstractC874845h {
    public static final MigColorScheme A0A = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C44791xx A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44941yE A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4KC A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C3HH A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C3GZ A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A09;

    public C45151ya() {
        super("InboxUnitItemsSection");
        this.A06 = A0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0454 A[Catch: all -> 0x0ae4, TryCatch #4 {all -> 0x0ae4, blocks: (B:3:0x0005, B:5:0x0019, B:7:0x001f, B:400:0x0aa4, B:402:0x0aac, B:410:0x0ac7, B:413:0x0ad2, B:414:0x0ad5, B:9:0x009e, B:11:0x00a6, B:13:0x00aa, B:34:0x00ed, B:31:0x00e3, B:35:0x00f0, B:37:0x00f6, B:39:0x0183, B:42:0x018d, B:44:0x0195, B:46:0x019b, B:48:0x0213, B:51:0x021d, B:53:0x0225, B:55:0x0229, B:76:0x026e, B:78:0x0276, B:73:0x0264, B:79:0x027c, B:81:0x0282, B:83:0x02d0, B:86:0x02da, B:88:0x02e2, B:90:0x02e8, B:92:0x0331, B:95:0x033b, B:97:0x0343, B:99:0x0349, B:101:0x0357, B:104:0x0361, B:106:0x0369, B:108:0x036d, B:129:0x03b4, B:126:0x03aa, B:130:0x03b7, B:132:0x03bd, B:134:0x044a, B:137:0x0454, B:139:0x045c, B:141:0x0462, B:143:0x0470, B:146:0x047a, B:148:0x0482, B:150:0x0488, B:151:0x0491, B:153:0x0499, B:155:0x049f, B:159:0x04be, B:161:0x04c6, B:163:0x04cc, B:165:0x050a, B:168:0x0514, B:170:0x051c, B:172:0x0522, B:174:0x0530, B:177:0x053a, B:179:0x0542, B:181:0x0548, B:222:0x0660, B:225:0x066a, B:227:0x0672, B:229:0x0678, B:231:0x06b4, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:243:0x0705, B:246:0x070f, B:248:0x0717, B:250:0x071d, B:252:0x072b, B:255:0x0735, B:257:0x073d, B:259:0x0743, B:261:0x0751, B:264:0x075b, B:266:0x0763, B:268:0x0769, B:270:0x078b, B:273:0x0795, B:275:0x079d, B:277:0x07a1, B:299:0x07e8, B:296:0x07db, B:300:0x07eb, B:302:0x07f1, B:304:0x07fe, B:307:0x0808, B:309:0x0810, B:311:0x0816, B:313:0x0824, B:316:0x082e, B:318:0x0836, B:320:0x083c, B:322:0x085d, B:325:0x0867, B:327:0x086f, B:329:0x0875, B:331:0x0883, B:334:0x088d, B:336:0x0895, B:338:0x089b, B:340:0x08a9, B:343:0x08b3, B:345:0x08bb, B:347:0x08c1, B:352:0x0974, B:355:0x097e, B:357:0x0986, B:359:0x098c, B:361:0x099a, B:364:0x09a4, B:366:0x09ac, B:368:0x09b2, B:370:0x09c0, B:373:0x09ca, B:375:0x09d2, B:377:0x09d8, B:379:0x09e6, B:382:0x09f0, B:384:0x09f8, B:386:0x09fe, B:388:0x0a0c, B:391:0x0a16, B:393:0x0a1e, B:395:0x0a24, B:397:0x0a9b, B:14:0x00b4, B:16:0x00ba, B:24:0x00d4, B:26:0x00d9, B:25:0x00d7, B:17:0x00bf, B:19:0x00c5, B:21:0x00c9, B:22:0x00ce, B:28:0x00dd, B:29:0x00e1, B:56:0x0233, B:58:0x023b, B:66:0x0255, B:68:0x025a, B:67:0x0258, B:59:0x0240, B:61:0x0246, B:63:0x024a, B:64:0x024f, B:70:0x025e, B:71:0x0262, B:8:0x0027, B:408:0x0ac5, B:38:0x00fe, B:47:0x01a3, B:82:0x028a, B:91:0x02f0, B:100:0x0351, B:133:0x03c5, B:142:0x046a, B:157:0x04af, B:158:0x04bd, B:156:0x04a7, B:164:0x04d4, B:173:0x052a, B:182:0x0550, B:184:0x0583, B:186:0x0587, B:188:0x0591, B:202:0x05c1, B:203:0x05d2, B:205:0x05d7, B:212:0x0633, B:221:0x0651, B:219:0x064a, B:211:0x062e, B:191:0x05a9, B:193:0x05ad, B:195:0x05b1, B:197:0x05b5, B:199:0x05b9, B:230:0x0680, B:239:0x06d4, B:241:0x06da, B:242:0x06dd, B:251:0x0725, B:260:0x074b, B:269:0x0771, B:303:0x07f9, B:312:0x081e, B:321:0x0844, B:330:0x087d, B:339:0x08a3, B:348:0x08c9, B:351:0x0944, B:360:0x0994, B:369:0x09ba, B:378:0x09e0, B:387:0x0a06, B:396:0x0a2c, B:109:0x037b, B:111:0x0381, B:119:0x039b, B:121:0x03a0, B:120:0x039e, B:112:0x0386, B:114:0x038c, B:116:0x0390, B:117:0x0395, B:123:0x03a4, B:124:0x03a8, B:278:0x07ab, B:280:0x07b1, B:290:0x07cf, B:291:0x07d1, B:289:0x07cc, B:281:0x07b6, B:283:0x07bc, B:285:0x07c0, B:286:0x07c5, B:293:0x07d5, B:294:0x07d9), top: B:425:0x0005, inners: #0, #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0808 A[Catch: all -> 0x0ae4, TryCatch #4 {all -> 0x0ae4, blocks: (B:3:0x0005, B:5:0x0019, B:7:0x001f, B:400:0x0aa4, B:402:0x0aac, B:410:0x0ac7, B:413:0x0ad2, B:414:0x0ad5, B:9:0x009e, B:11:0x00a6, B:13:0x00aa, B:34:0x00ed, B:31:0x00e3, B:35:0x00f0, B:37:0x00f6, B:39:0x0183, B:42:0x018d, B:44:0x0195, B:46:0x019b, B:48:0x0213, B:51:0x021d, B:53:0x0225, B:55:0x0229, B:76:0x026e, B:78:0x0276, B:73:0x0264, B:79:0x027c, B:81:0x0282, B:83:0x02d0, B:86:0x02da, B:88:0x02e2, B:90:0x02e8, B:92:0x0331, B:95:0x033b, B:97:0x0343, B:99:0x0349, B:101:0x0357, B:104:0x0361, B:106:0x0369, B:108:0x036d, B:129:0x03b4, B:126:0x03aa, B:130:0x03b7, B:132:0x03bd, B:134:0x044a, B:137:0x0454, B:139:0x045c, B:141:0x0462, B:143:0x0470, B:146:0x047a, B:148:0x0482, B:150:0x0488, B:151:0x0491, B:153:0x0499, B:155:0x049f, B:159:0x04be, B:161:0x04c6, B:163:0x04cc, B:165:0x050a, B:168:0x0514, B:170:0x051c, B:172:0x0522, B:174:0x0530, B:177:0x053a, B:179:0x0542, B:181:0x0548, B:222:0x0660, B:225:0x066a, B:227:0x0672, B:229:0x0678, B:231:0x06b4, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:243:0x0705, B:246:0x070f, B:248:0x0717, B:250:0x071d, B:252:0x072b, B:255:0x0735, B:257:0x073d, B:259:0x0743, B:261:0x0751, B:264:0x075b, B:266:0x0763, B:268:0x0769, B:270:0x078b, B:273:0x0795, B:275:0x079d, B:277:0x07a1, B:299:0x07e8, B:296:0x07db, B:300:0x07eb, B:302:0x07f1, B:304:0x07fe, B:307:0x0808, B:309:0x0810, B:311:0x0816, B:313:0x0824, B:316:0x082e, B:318:0x0836, B:320:0x083c, B:322:0x085d, B:325:0x0867, B:327:0x086f, B:329:0x0875, B:331:0x0883, B:334:0x088d, B:336:0x0895, B:338:0x089b, B:340:0x08a9, B:343:0x08b3, B:345:0x08bb, B:347:0x08c1, B:352:0x0974, B:355:0x097e, B:357:0x0986, B:359:0x098c, B:361:0x099a, B:364:0x09a4, B:366:0x09ac, B:368:0x09b2, B:370:0x09c0, B:373:0x09ca, B:375:0x09d2, B:377:0x09d8, B:379:0x09e6, B:382:0x09f0, B:384:0x09f8, B:386:0x09fe, B:388:0x0a0c, B:391:0x0a16, B:393:0x0a1e, B:395:0x0a24, B:397:0x0a9b, B:14:0x00b4, B:16:0x00ba, B:24:0x00d4, B:26:0x00d9, B:25:0x00d7, B:17:0x00bf, B:19:0x00c5, B:21:0x00c9, B:22:0x00ce, B:28:0x00dd, B:29:0x00e1, B:56:0x0233, B:58:0x023b, B:66:0x0255, B:68:0x025a, B:67:0x0258, B:59:0x0240, B:61:0x0246, B:63:0x024a, B:64:0x024f, B:70:0x025e, B:71:0x0262, B:8:0x0027, B:408:0x0ac5, B:38:0x00fe, B:47:0x01a3, B:82:0x028a, B:91:0x02f0, B:100:0x0351, B:133:0x03c5, B:142:0x046a, B:157:0x04af, B:158:0x04bd, B:156:0x04a7, B:164:0x04d4, B:173:0x052a, B:182:0x0550, B:184:0x0583, B:186:0x0587, B:188:0x0591, B:202:0x05c1, B:203:0x05d2, B:205:0x05d7, B:212:0x0633, B:221:0x0651, B:219:0x064a, B:211:0x062e, B:191:0x05a9, B:193:0x05ad, B:195:0x05b1, B:197:0x05b5, B:199:0x05b9, B:230:0x0680, B:239:0x06d4, B:241:0x06da, B:242:0x06dd, B:251:0x0725, B:260:0x074b, B:269:0x0771, B:303:0x07f9, B:312:0x081e, B:321:0x0844, B:330:0x087d, B:339:0x08a3, B:348:0x08c9, B:351:0x0944, B:360:0x0994, B:369:0x09ba, B:378:0x09e0, B:387:0x0a06, B:396:0x0a2c, B:109:0x037b, B:111:0x0381, B:119:0x039b, B:121:0x03a0, B:120:0x039e, B:112:0x0386, B:114:0x038c, B:116:0x0390, B:117:0x0395, B:123:0x03a4, B:124:0x03a8, B:278:0x07ab, B:280:0x07b1, B:290:0x07cf, B:291:0x07d1, B:289:0x07cc, B:281:0x07b6, B:283:0x07bc, B:285:0x07c0, B:286:0x07c5, B:293:0x07d5, B:294:0x07d9), top: B:425:0x0005, inners: #0, #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0ab7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018d A[Catch: all -> 0x0ae4, TryCatch #4 {all -> 0x0ae4, blocks: (B:3:0x0005, B:5:0x0019, B:7:0x001f, B:400:0x0aa4, B:402:0x0aac, B:410:0x0ac7, B:413:0x0ad2, B:414:0x0ad5, B:9:0x009e, B:11:0x00a6, B:13:0x00aa, B:34:0x00ed, B:31:0x00e3, B:35:0x00f0, B:37:0x00f6, B:39:0x0183, B:42:0x018d, B:44:0x0195, B:46:0x019b, B:48:0x0213, B:51:0x021d, B:53:0x0225, B:55:0x0229, B:76:0x026e, B:78:0x0276, B:73:0x0264, B:79:0x027c, B:81:0x0282, B:83:0x02d0, B:86:0x02da, B:88:0x02e2, B:90:0x02e8, B:92:0x0331, B:95:0x033b, B:97:0x0343, B:99:0x0349, B:101:0x0357, B:104:0x0361, B:106:0x0369, B:108:0x036d, B:129:0x03b4, B:126:0x03aa, B:130:0x03b7, B:132:0x03bd, B:134:0x044a, B:137:0x0454, B:139:0x045c, B:141:0x0462, B:143:0x0470, B:146:0x047a, B:148:0x0482, B:150:0x0488, B:151:0x0491, B:153:0x0499, B:155:0x049f, B:159:0x04be, B:161:0x04c6, B:163:0x04cc, B:165:0x050a, B:168:0x0514, B:170:0x051c, B:172:0x0522, B:174:0x0530, B:177:0x053a, B:179:0x0542, B:181:0x0548, B:222:0x0660, B:225:0x066a, B:227:0x0672, B:229:0x0678, B:231:0x06b4, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:243:0x0705, B:246:0x070f, B:248:0x0717, B:250:0x071d, B:252:0x072b, B:255:0x0735, B:257:0x073d, B:259:0x0743, B:261:0x0751, B:264:0x075b, B:266:0x0763, B:268:0x0769, B:270:0x078b, B:273:0x0795, B:275:0x079d, B:277:0x07a1, B:299:0x07e8, B:296:0x07db, B:300:0x07eb, B:302:0x07f1, B:304:0x07fe, B:307:0x0808, B:309:0x0810, B:311:0x0816, B:313:0x0824, B:316:0x082e, B:318:0x0836, B:320:0x083c, B:322:0x085d, B:325:0x0867, B:327:0x086f, B:329:0x0875, B:331:0x0883, B:334:0x088d, B:336:0x0895, B:338:0x089b, B:340:0x08a9, B:343:0x08b3, B:345:0x08bb, B:347:0x08c1, B:352:0x0974, B:355:0x097e, B:357:0x0986, B:359:0x098c, B:361:0x099a, B:364:0x09a4, B:366:0x09ac, B:368:0x09b2, B:370:0x09c0, B:373:0x09ca, B:375:0x09d2, B:377:0x09d8, B:379:0x09e6, B:382:0x09f0, B:384:0x09f8, B:386:0x09fe, B:388:0x0a0c, B:391:0x0a16, B:393:0x0a1e, B:395:0x0a24, B:397:0x0a9b, B:14:0x00b4, B:16:0x00ba, B:24:0x00d4, B:26:0x00d9, B:25:0x00d7, B:17:0x00bf, B:19:0x00c5, B:21:0x00c9, B:22:0x00ce, B:28:0x00dd, B:29:0x00e1, B:56:0x0233, B:58:0x023b, B:66:0x0255, B:68:0x025a, B:67:0x0258, B:59:0x0240, B:61:0x0246, B:63:0x024a, B:64:0x024f, B:70:0x025e, B:71:0x0262, B:8:0x0027, B:408:0x0ac5, B:38:0x00fe, B:47:0x01a3, B:82:0x028a, B:91:0x02f0, B:100:0x0351, B:133:0x03c5, B:142:0x046a, B:157:0x04af, B:158:0x04bd, B:156:0x04a7, B:164:0x04d4, B:173:0x052a, B:182:0x0550, B:184:0x0583, B:186:0x0587, B:188:0x0591, B:202:0x05c1, B:203:0x05d2, B:205:0x05d7, B:212:0x0633, B:221:0x0651, B:219:0x064a, B:211:0x062e, B:191:0x05a9, B:193:0x05ad, B:195:0x05b1, B:197:0x05b5, B:199:0x05b9, B:230:0x0680, B:239:0x06d4, B:241:0x06da, B:242:0x06dd, B:251:0x0725, B:260:0x074b, B:269:0x0771, B:303:0x07f9, B:312:0x081e, B:321:0x0844, B:330:0x087d, B:339:0x08a3, B:348:0x08c9, B:351:0x0944, B:360:0x0994, B:369:0x09ba, B:378:0x09e0, B:387:0x0a06, B:396:0x0a2c, B:109:0x037b, B:111:0x0381, B:119:0x039b, B:121:0x03a0, B:120:0x039e, B:112:0x0386, B:114:0x038c, B:116:0x0390, B:117:0x0395, B:123:0x03a4, B:124:0x03a8, B:278:0x07ab, B:280:0x07b1, B:290:0x07cf, B:291:0x07d1, B:289:0x07cc, B:281:0x07b6, B:283:0x07bc, B:285:0x07c0, B:286:0x07c5, B:293:0x07d5, B:294:0x07d9), top: B:425:0x0005, inners: #0, #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02da A[Catch: all -> 0x0ae4, TryCatch #4 {all -> 0x0ae4, blocks: (B:3:0x0005, B:5:0x0019, B:7:0x001f, B:400:0x0aa4, B:402:0x0aac, B:410:0x0ac7, B:413:0x0ad2, B:414:0x0ad5, B:9:0x009e, B:11:0x00a6, B:13:0x00aa, B:34:0x00ed, B:31:0x00e3, B:35:0x00f0, B:37:0x00f6, B:39:0x0183, B:42:0x018d, B:44:0x0195, B:46:0x019b, B:48:0x0213, B:51:0x021d, B:53:0x0225, B:55:0x0229, B:76:0x026e, B:78:0x0276, B:73:0x0264, B:79:0x027c, B:81:0x0282, B:83:0x02d0, B:86:0x02da, B:88:0x02e2, B:90:0x02e8, B:92:0x0331, B:95:0x033b, B:97:0x0343, B:99:0x0349, B:101:0x0357, B:104:0x0361, B:106:0x0369, B:108:0x036d, B:129:0x03b4, B:126:0x03aa, B:130:0x03b7, B:132:0x03bd, B:134:0x044a, B:137:0x0454, B:139:0x045c, B:141:0x0462, B:143:0x0470, B:146:0x047a, B:148:0x0482, B:150:0x0488, B:151:0x0491, B:153:0x0499, B:155:0x049f, B:159:0x04be, B:161:0x04c6, B:163:0x04cc, B:165:0x050a, B:168:0x0514, B:170:0x051c, B:172:0x0522, B:174:0x0530, B:177:0x053a, B:179:0x0542, B:181:0x0548, B:222:0x0660, B:225:0x066a, B:227:0x0672, B:229:0x0678, B:231:0x06b4, B:234:0x06be, B:236:0x06c6, B:238:0x06cc, B:243:0x0705, B:246:0x070f, B:248:0x0717, B:250:0x071d, B:252:0x072b, B:255:0x0735, B:257:0x073d, B:259:0x0743, B:261:0x0751, B:264:0x075b, B:266:0x0763, B:268:0x0769, B:270:0x078b, B:273:0x0795, B:275:0x079d, B:277:0x07a1, B:299:0x07e8, B:296:0x07db, B:300:0x07eb, B:302:0x07f1, B:304:0x07fe, B:307:0x0808, B:309:0x0810, B:311:0x0816, B:313:0x0824, B:316:0x082e, B:318:0x0836, B:320:0x083c, B:322:0x085d, B:325:0x0867, B:327:0x086f, B:329:0x0875, B:331:0x0883, B:334:0x088d, B:336:0x0895, B:338:0x089b, B:340:0x08a9, B:343:0x08b3, B:345:0x08bb, B:347:0x08c1, B:352:0x0974, B:355:0x097e, B:357:0x0986, B:359:0x098c, B:361:0x099a, B:364:0x09a4, B:366:0x09ac, B:368:0x09b2, B:370:0x09c0, B:373:0x09ca, B:375:0x09d2, B:377:0x09d8, B:379:0x09e6, B:382:0x09f0, B:384:0x09f8, B:386:0x09fe, B:388:0x0a0c, B:391:0x0a16, B:393:0x0a1e, B:395:0x0a24, B:397:0x0a9b, B:14:0x00b4, B:16:0x00ba, B:24:0x00d4, B:26:0x00d9, B:25:0x00d7, B:17:0x00bf, B:19:0x00c5, B:21:0x00c9, B:22:0x00ce, B:28:0x00dd, B:29:0x00e1, B:56:0x0233, B:58:0x023b, B:66:0x0255, B:68:0x025a, B:67:0x0258, B:59:0x0240, B:61:0x0246, B:63:0x024a, B:64:0x024f, B:70:0x025e, B:71:0x0262, B:8:0x0027, B:408:0x0ac5, B:38:0x00fe, B:47:0x01a3, B:82:0x028a, B:91:0x02f0, B:100:0x0351, B:133:0x03c5, B:142:0x046a, B:157:0x04af, B:158:0x04bd, B:156:0x04a7, B:164:0x04d4, B:173:0x052a, B:182:0x0550, B:184:0x0583, B:186:0x0587, B:188:0x0591, B:202:0x05c1, B:203:0x05d2, B:205:0x05d7, B:212:0x0633, B:221:0x0651, B:219:0x064a, B:211:0x062e, B:191:0x05a9, B:193:0x05ad, B:195:0x05b1, B:197:0x05b5, B:199:0x05b9, B:230:0x0680, B:239:0x06d4, B:241:0x06da, B:242:0x06dd, B:251:0x0725, B:260:0x074b, B:269:0x0771, B:303:0x07f9, B:312:0x081e, B:321:0x0844, B:330:0x087d, B:339:0x08a3, B:348:0x08c9, B:351:0x0944, B:360:0x0994, B:369:0x09ba, B:378:0x09e0, B:387:0x0a06, B:396:0x0a2c, B:109:0x037b, B:111:0x0381, B:119:0x039b, B:121:0x03a0, B:120:0x039e, B:112:0x0386, B:114:0x038c, B:116:0x0390, B:117:0x0395, B:123:0x03a4, B:124:0x03a8, B:278:0x07ab, B:280:0x07b1, B:290:0x07cf, B:291:0x07d1, B:289:0x07cc, B:281:0x07b6, B:283:0x07bc, B:285:0x07c0, B:286:0x07c5, B:293:0x07d5, B:294:0x07d9), top: B:425:0x0005, inners: #0, #1, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(C44961yG c44961yG, final InterfaceC877646s interfaceC877646s, C1YE c1ye, MigColorScheme migColorScheme, String str, AtomicInteger atomicInteger) {
        long j;
        int i;
        C1GB c1gbA2O;
        long j2;
        boolean zA00;
        Boolean bool;
        float f;
        int i2;
        String strA0P;
        int i3;
        String strA0P2;
        boolean zA002;
        Boolean bool2;
        boolean zA003;
        Boolean bool3;
        boolean zA0F;
        boolean zA004;
        Boolean bool4;
        try {
            try {
                try {
                    if (str.equals("NFB_OVERFLOW_FOLDER") && C44961yG.A0S(c44961yG)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.newfriendbump.inboxfolder.itemviewbinder.NewFriendBumpOverflowFolderItemViewBinderImplementation", "createComponent");
                        NewFriendBumpOverflowFolderItemViewBinderImplementation newFriendBumpOverflowFolderItemViewBinderImplementation = c44961yG.A0Q;
                        Context context = newFriendBumpOverflowFolderItemViewBinderImplementation.A00;
                        C24750yX.A0G(context, 1);
                        C77823jT c77823jT = (C77823jT) C28231Dh.A01(context, 68712);
                        AbstractC272018e.A05(68259);
                        FbUserSession fbUserSession = newFriendBumpOverflowFolderItemViewBinderImplementation.A03;
                        C54022as c54022as = (C54022as) AbstractC29061Hl.A06(fbUserSession, 68254);
                        AbstractC90674Kz abstractC90674Kz = newFriendBumpOverflowFolderItemViewBinderImplementation.A05;
                        C24750yX.A0G(abstractC90674Kz, 1);
                        C37311jI c37311jI = (C37311jI) abstractC90674Kz.A00(68240);
                        C41681s6 c41681s6 = newFriendBumpOverflowFolderItemViewBinderImplementation.A06;
                        C77813jS c77813jS = new C77813jS(c41681s6, new C77803jR());
                        c77813jS.A2P(fbUserSession);
                        c77813jS.A2R((C77743jK) interfaceC877646s);
                        c77813jS.A2Y(c41681s6.A0P(2132029084));
                        c77813jS.A2X(migColorScheme);
                        c77813jS.A2Q(EnumC34131dQ.A3p);
                        c77813jS.A2S(c77823jT);
                        c77813jS.A2Z(C28B.A01(fbUserSession));
                        c77813jS.A2V(EnumC35341fo.A0E);
                        c77813jS.A2T(newFriendBumpOverflowFolderItemViewBinderImplementation.A09);
                        c77813jS.A2U(c37311jI);
                        c77813jS.A2W(c54022as);
                        c1gbA2O = c77813jS.A2O();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (c1gbA2O != null) {
                        }
                    } else if (str.equals("NFB_OVERFLOW_FOLDER_HEADER")) {
                        if (c44961yG.A0Z == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.newfriendbump.inboxfolder.headeritemviewbinder.NewFriendBumpOverflowFolderHeaderViewBinderImplementation");
                            try {
                                try {
                                    Boolean boolA01 = C44961yG.A01(c44961yG, "com.facebook.messaging.newfriendbump.plugins.inboxfolder.NewfriendbumpInboxfolderKillSwitch");
                                    if (boolA01 != null) {
                                        zA004 = boolA01.booleanValue();
                                    } else {
                                        int i4 = C1Y5.A00;
                                        zA004 = (AbstractC69443Ft.A00 != i4 || (bool4 = AbstractC69443Ft.A01) == null) ? AbstractC69443Ft.A00(c1ye, atomicInteger, i4) : bool4.booleanValue();
                                    }
                                    c44961yG.A0Z = zA004 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye);
                                } catch (Exception e) {
                                    c44961yG.A0Z = C1Y5.A03;
                                    throw e;
                                }
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c44961yG.A0Z != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.newfriendbump.inboxfolder.headeritemviewbinder.NewFriendBumpOverflowFolderHeaderViewBinderImplementation", "createComponent");
                            FbUserSession fbUserSession2 = c44961yG.A1F;
                            C41681s6 c41681s62 = c44961yG.A1K;
                            C24750yX.A0G(fbUserSession2, 0);
                            C24750yX.A0G(c41681s62, 1);
                            CharSequence charSequence = ((C673333n) interfaceC877646s).A00;
                            C29T c29t = C29T.A03;
                            C29V c29v = C29V.A0B;
                            C29Y c29y = C29X.A02;
                            c1gbA2O = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A00, C28u.CENTER, 1)), new C61682qx(C0RG.A06, 0, Double.doubleToRawLongBits(EnumC45451zD.A03.A00()))), new C61682qx(C0RG.A07, 0, Double.doubleToRawLongBits(EnumC45451zD.A04.A00()))), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, true, true, false, false, false, false);
                            if (zA0F) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        }
                    } else if (str.equals("MESSAGE_REQUEST_FOLDER") && C44961yG.A0Y(c44961yG)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.inboxfolder.itemviewbinder.MessageRequestInboxFolderItemViewBinderImpl", "createComponent");
                        final MessageRequestInboxFolderItemViewBinderImpl messageRequestInboxFolderItemViewBinderImpl = c44961yG.A0V;
                        C41681s6 c41681s63 = messageRequestInboxFolderItemViewBinderImpl.A08;
                        Context context2 = c41681s63.A0C;
                        C24750yX.A0C(context2);
                        C27801Bb c27801Bb = new C27801Bb(context2, 68712);
                        C4ZQ c4zq = new C4ZQ() { // from class: X.3jQ
                            public static Object[] A00(Object obj, long j3) {
                                return new Object[]{3, 0L, (byte) 0, obj, 9, 0L, (byte) 0, null, 22, 0L, (byte) 0, -1L, 3, 0L, (byte) 0, null, 22, 0L, (byte) 0, null, 22, 0L, (byte) 0, Long.valueOf(j3)};
                            }

                            @Override // p000X.C4ZQ
                            public void CAL(C77743jK c77743jK) {
                                MessageRequestInboxFolderItemViewBinderImpl messageRequestInboxFolderItemViewBinderImpl2 = messageRequestInboxFolderItemViewBinderImpl;
                                EN0 en0 = (EN0) C273418w.A0D(messageRequestInboxFolderItemViewBinderImpl2.A06);
                                long jA00 = AbstractC33450Fpp.A00(c77743jK.A02.A21);
                                TransportAgnosticLogging.logTalEventToPipe(en0.A01, 0, false, 6, A00(messageRequestInboxFolderItemViewBinderImpl2.A0B, jA00), C3FW.A00);
                                messageRequestInboxFolderItemViewBinderImpl2.A09.C6a(EnumC77733jJ.A03, false);
                                C273418w.A0G(messageRequestInboxFolderItemViewBinderImpl2.A05);
                                if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72339859288820955L)) {
                                    ((CZQ) C273418w.A0D(messageRequestInboxFolderItemViewBinderImpl2.A04)).A03(messageRequestInboxFolderItemViewBinderImpl2.A00, C0RG.A0C);
                                }
                            }

                            @Override // p000X.C4ZQ
                            public boolean CAW(C77743jK c77743jK) {
                                MessageRequestInboxFolderItemViewBinderImpl messageRequestInboxFolderItemViewBinderImpl2 = messageRequestInboxFolderItemViewBinderImpl;
                                C273418w.A0G(messageRequestInboxFolderItemViewBinderImpl2.A05);
                                if (!C18N.A1V(C1DO.A0A, C1CO.A03(), 72339859288689881L)) {
                                    return false;
                                }
                                TransportAgnosticLogging.logTalEventToPipe(((EN0) C273418w.A0D(messageRequestInboxFolderItemViewBinderImpl2.A06)).A01, 0, false, 6, new Object[]{3, 0L, (byte) 0, messageRequestInboxFolderItemViewBinderImpl2.A0B, 9, 0L, (byte) 0, null, 22, 0L, (byte) 0, -1L, 3, 0L, (byte) 0, null, 22, 0L, (byte) 0, null, 22, 0L, (byte) 0, null}, C3FV.A00);
                                C77763jN.A00(null, c77743jK.A02, EnumC35341fo.A0A, messageRequestInboxFolderItemViewBinderImpl2.A0A);
                                return true;
                            }

                            @Override // p000X.C4ZQ
                            public void CAf(C77743jK c77743jK) {
                                MessageRequestInboxFolderItemViewBinderImpl messageRequestInboxFolderItemViewBinderImpl2 = messageRequestInboxFolderItemViewBinderImpl;
                                EN0 en0 = (EN0) C273418w.A0D(messageRequestInboxFolderItemViewBinderImpl2.A06);
                                long jA00 = AbstractC33450Fpp.A00(c77743jK.A02.A21);
                                TransportAgnosticLogging.logTalEventToPipe(en0.A01, 0, false, 6, A00(messageRequestInboxFolderItemViewBinderImpl2.A0B, jA00), C3FX.A00);
                            }
                        };
                        C37311jI c37311jI2 = (C37311jI) messageRequestInboxFolderItemViewBinderImpl.A01.A00(68240);
                        C77813jS c77813jS2 = new C77813jS(c41681s63, new C77803jR());
                        c77813jS2.A2P(messageRequestInboxFolderItemViewBinderImpl.A00);
                        c77813jS2.A2Y(c41681s63.A0P(2132025945));
                        c77813jS2.A2R((C77743jK) interfaceC877646s);
                        c77813jS2.A2T(c4zq);
                        c77813jS2.A2X(migColorScheme);
                        c77813jS2.A2Q(EnumC34131dQ.A52);
                        c77813jS2.A2S((C77823jT) c27801Bb.get());
                        c77813jS2.A2V(EnumC35341fo.A0D);
                        c77813jS2.A2W((C54022as) messageRequestInboxFolderItemViewBinderImpl.A07.A00.get());
                        c77813jS2.A2Z(false);
                        c77813jS2.A2U(c37311jI2);
                        c1gbA2O = c77813jS2.A2O();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (c1gbA2O != null) {
                        }
                    } else if (str.equals("MESSAGE_REQUEST_DISCLAIMER")) {
                        if (c44961yG.A0c == null) {
                            atomicInteger.getAndIncrement();
                            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.threadlist.topbanner.MessageRequestsThreadListTopBannerImplementation");
                            try {
                                try {
                                    Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadlist.WellbeingUnknowncontactMessagerequestsThreadlistKillSwitch");
                                    if (boolBZU != null) {
                                        zA003 = boolBZU.booleanValue();
                                    } else {
                                        int i5 = C1Y5.A00;
                                        zA003 = (C2Ue.A00 != i5 || (bool3 = C2Ue.A01) == null) ? C2Ue.A00(c1ye, atomicInteger, i5) : bool3.booleanValue();
                                    }
                                    c44961yG.A0c = zA003 ? C1Y5.A02 : C1Y5.A03;
                                    long j3 = c1ye.A00;
                                    if (Systrace.A0F(j3)) {
                                        C0CT.A00(j3, -1763805368);
                                    }
                                } catch (Exception e2) {
                                    c44961yG.A0c = C1Y5.A03;
                                    throw e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c44961yG.A0c != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.threadlist.topbanner.MessageRequestsThreadListTopBannerImplementation", "createComponent");
                            C41681s6 c41681s64 = c44961yG.A1K;
                            C24750yX.A0G(c41681s64, 1);
                            C2HE c2heA05 = C2H9.A05(c41681s64, 0);
                            c2heA05.A2v(false);
                            c2heA05.A2q(((C65642yA) interfaceC877646s).A00);
                            c2heA05.A2p(migColorScheme);
                            c2heA05.A2o(C29T.A03);
                            c2heA05.A2n(C29V.A0B);
                            c2heA05.A1o(C28u.CENTER);
                            c2heA05.A1t(AnonymousClass277.HORIZONTAL, EnumC45451zD.A06.A00());
                            c2heA05.A1t(AnonymousClass277.VERTICAL, EnumC45451zD.A05.A00());
                            c2heA05.A2s(true);
                            c1gbA2O = c2heA05.A2N();
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        }
                    } else if (str.equals("CM_CHANNEL_MANAGEMENT") && C44961yG.A06(c44961yG)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelorganization.itemviewbinder.managechannelviewbinder.ManageChannelItemViewBinderImplementation", "createComponent");
                        ManageChannelItemViewBinderImplementation manageChannelItemViewBinderImplementation = c44961yG.A04;
                        BZ4 bz4A05 = C25394Bvu.A05(manageChannelItemViewBinderImplementation.A03);
                        FbUserSession fbUserSession3 = manageChannelItemViewBinderImplementation.A01;
                        C25394Bvu c25394Bvu = bz4A05.A01;
                        c25394Bvu.A01 = fbUserSession3;
                        BitSet bitSet = bz4A05.A02;
                        bitSet.set(2);
                        c25394Bvu.A03 = ((C673133l) interfaceC877646s).A00;
                        bitSet.set(4);
                        c25394Bvu.A04 = migColorScheme;
                        bitSet.set(1);
                        c25394Bvu.A00 = manageChannelItemViewBinderImplementation.A00;
                        bitSet.set(3);
                        c25394Bvu.A02 = manageChannelItemViewBinderImplementation.A02;
                        bitSet.set(0);
                        AbstractC88894Cm.A05(bitSet, bz4A05.A03, 5);
                        bz4A05.A0D();
                        c1gbA2O = bz4A05.A01;
                        C24750yX.A0C(c1gbA2O);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (c1gbA2O != null) {
                        }
                    } else if (str.equals("FILTER_SEGMENTED_CONTROL") && C44961yG.A0R(c44961yG)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.filters.filtersegmentedcontrolviewbinder.FilterSegmentedControlViewBinderImplementation", "createComponent");
                        c1gbA2O = c44961yG.A0P.A01(migColorScheme);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (c1gbA2O != null) {
                        }
                    } else if (str.equals("ARCHIVED_CHATS_HEADER")) {
                        if (c44961yG.A0W == null) {
                            atomicInteger.getAndIncrement();
                            String strA00 = AbstractC165597oP.A00(31);
                            c1ye.A02("messaging.archivedchats.archive.archivedchatsheaderitemviewbinder.ArchivedChatsHeaderItemViewBinderImplementation");
                            try {
                                try {
                                    Boolean boolA012 = C44961yG.A01(c44961yG, strA00);
                                    if (boolA012 != null) {
                                        zA002 = boolA012.booleanValue();
                                    } else {
                                        int i6 = C1Y5.A00;
                                        zA002 = (AbstractC69383Fn.A00 != i6 || (bool2 = AbstractC69383Fn.A01) == null) ? AbstractC69383Fn.A00(c1ye, atomicInteger, i6) : bool2.booleanValue();
                                    }
                                    c44961yG.A0W = zA002 ? C1Y5.A02 : C1Y5.A03;
                                    C18P.A17(c1ye);
                                } catch (Exception e3) {
                                    c44961yG.A0W = C1Y5.A03;
                                    throw e3;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = -1763805368;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        }
                        if (c44961yG.A0W != C1Y5.A03) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.archivedchats.archive.archivedchatsheaderitemviewbinder.ArchivedChatsHeaderItemViewBinderImplementation", "createComponent");
                            FbUserSession fbUserSession4 = c44961yG.A1F;
                            C41681s6 c41681s65 = c44961yG.A1K;
                            C24750yX.A0G(fbUserSession4, 0);
                            C24750yX.A0G(c41681s65, 1);
                            CharSequence charSequence2 = ((C673033k) interfaceC877646s).A00;
                            C29T c29t2 = C29T.A03;
                            C29V c29v2 = C29V.A0B;
                            C29Y c29y2 = C29X.A02;
                            c1gbA2O = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A00, C28u.CENTER, 1)), new C61682qx(C0RG.A06, 0, Double.doubleToRawLongBits(EnumC45451zD.A03.A00()))), new C61682qx(C0RG.A07, 0, Double.doubleToRawLongBits(EnumC45451zD.A04.A00()))), null, EnumC49722Gy.A04, c29v2, null, c29t2, migColorScheme, null, charSequence2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, true, true, false, false, false, false);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        }
                    } else if (str.equals("PUBLIC_CHANNEL_INVITES_NULL_STATE") && C44961yG.A0V(c44961yG)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.publicchats.threadlist.leftnav.nullstateviewbinder.PublicChannelInvitesNullStateViewBinderImplementation", "createComponent");
                        c1gbA2O = c44961yG.A0S.A00(migColorScheme);
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (c1gbA2O != null) {
                        }
                    } else {
                        if (str.equals("SUGGESTED_PUBLIC_CHANNELS_HEADER") && C44961yG.A0T(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.publicchats.suggestedpublicchannels.viewbinder.header.SuggestedPublicChannelsHeaderViewBinderImplementation", "createComponent");
                            C113415Tr.A05(c44961yG.A0R.A02);
                            throw new NullPointerException("getTitle");
                        }
                        if (str.equals("SUGGESTED_PUBLIC_CHANNELS") && C44961yG.A0U(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.publicchats.suggestedpublicchannels.viewbinder.threaditem.SuggestedPublicChannelsThreadItemViewBinderImplementation", "createComponent");
                            throw new NullPointerException("getChannelSummary");
                        }
                        if (str.equals("SUGGESTED_COMMUNITY_CHATS_HEADER") && C44961yG.A0D(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatsheaderviewbinder.SuggestedCommunityChatsHeaderViewBinderImplementation", "createComponent");
                            SuggestedCommunityChatsHeaderViewBinderImplementation suggestedCommunityChatsHeaderViewBinderImplementation = c44961yG.A0B;
                            C673433o c673433o = (C673433o) interfaceC877646s;
                            FbUserSession fbUserSession5 = suggestedCommunityChatsHeaderViewBinderImplementation.A02;
                            BTO bto = c673433o.A00;
                            String str2 = bto.A01;
                            String str3 = bto.A02;
                            C22408Al8 c22408Al8 = new C22408Al8(39, c673433o, suggestedCommunityChatsHeaderViewBinderImplementation);
                            C22592AoB c22592AoB = new C22592AoB(suggestedCommunityChatsHeaderViewBinderImplementation, 43);
                            String string = suggestedCommunityChatsHeaderViewBinderImplementation.A00.getString(2132033654);
                            C24750yX.A0C(string);
                            c1gbA2O = new C25111Bqe(fbUserSession5, migColorScheme, str2, str3, string, c22408Al8, c22592AoB, true);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("SUGGESTED_COMMUNITY_CHATS") && C44961yG.A0E(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.suggestedcommunitychats.suggestedcommunitychatsviewbinder.SuggestedCommunityChatsViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0C.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("INBOX_SUBTABS_NULL_STATE") && C44961yG.A0N(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.inboxsubtabs.subtabs.nullstateviewbinder.InboxSubtabsNullStateItemViewBinderImplementation", "createComponent");
                            InboxSubtabsNullStateItemViewBinderImplementation inboxSubtabsNullStateItemViewBinderImplementation = c44961yG.A0L;
                            C41681s6 c41681s66 = inboxSubtabsNullStateItemViewBinderImplementation.A01;
                            C26u c26uA01 = C26D.A01(c41681s66, null, 0);
                            c26uA01.A2S(EnumC49622Gn.CENTER);
                            c26uA01.A2R(C28u.CENTER);
                            EnumC28201Db enumC28201Db = ((C57302hT) interfaceC877646s).A00;
                            if (((MobileConfigUnsafeContext) C37601jo.A00((C37601jo) C272118f.A01(66943))).Ac4(36322985098890884L) && enumC28201Db == EnumC28201Db.A02 && (!AbstractC31971Xk.A00(inboxSubtabsNullStateItemViewBinderImplementation.A01.A0C) || C18N.A1X(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36322985099480710L))) {
                                f = 50.0f;
                            } else if (enumC28201Db == EnumC28201Db.A02 || enumC28201Db == EnumC28201Db.A0G || enumC28201Db == EnumC28201Db.A0F || enumC28201Db == EnumC28201Db.A0E) {
                                f = 250.0f;
                            } else {
                                f = 130.0f;
                                if (enumC28201Db == EnumC28201Db.A0H) {
                                }
                            }
                            c26uA01.A11(f);
                            c26uA01.A10(EnumC45451zD.A06.A00());
                            int iOrdinal = enumC28201Db.ordinal();
                            switch (iOrdinal) {
                                case 0:
                                    i2 = 2132029709;
                                    strA0P = c41681s66.A0P(i2);
                                    break;
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 7:
                                case 9:
                                case 10:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                default:
                                    strA0P = "";
                                    break;
                                case 5:
                                case 6:
                                case 11:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                    i2 = 2132029713;
                                    strA0P = c41681s66.A0P(i2);
                                    break;
                                case 8:
                                    i2 = 2132029714;
                                    strA0P = c41681s66.A0P(i2);
                                    break;
                                case 12:
                                    i2 = 2132029707;
                                    strA0P = c41681s66.A0P(i2);
                                    break;
                                case 17:
                                    i2 = 2132029711;
                                    strA0P = c41681s66.A0P(i2);
                                    break;
                            }
                            C29T c29t3 = C29T.A0C;
                            C29V c29v3 = C29V.A0B;
                            C29W c29w = C29W.A02;
                            C29Y c29y3 = C29X.A02;
                            C29X c29xA00 = C61682qx.A00(null, C0RG.A03, 0, C18O.A05(EnumC45451zD.A05));
                            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                            EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                            c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA00, c29w, enumC49722Gy, c29v3, null, c29t3, migColorScheme, null, strA0P, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                            switch (iOrdinal) {
                                case 0:
                                    i3 = 2132029710;
                                    strA0P2 = c41681s66.A0P(i3);
                                    break;
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 7:
                                case 9:
                                case 10:
                                case 13:
                                case 14:
                                case 15:
                                case 16:
                                default:
                                    strA0P2 = "";
                                    break;
                                case 5:
                                case 6:
                                case 11:
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                    i3 = 2132029708;
                                    strA0P2 = c41681s66.A0P(i3);
                                    break;
                                case 8:
                                    i3 = 2132029715;
                                    strA0P2 = c41681s66.A0P(i3);
                                    break;
                                case 12:
                                    i3 = 2132029706;
                                    strA0P2 = c41681s66.A0P(i3);
                                    break;
                                case 17:
                                    i3 = 2132029712;
                                    strA0P2 = c41681s66.A0P(i3);
                                    break;
                            }
                            c26uA01.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, c29w, enumC49722Gy, c29v3, null, C29T.A02, migColorScheme, null, strA0P2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                            c1gbA2O = c26uA01.A00;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("PEOPLE_YOU_MAY_KNOW_HEADER") && C44961yG.A0J(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.pymkinboxviewbinders.headerviewbinder.PeopleYouMayKnowHeaderViewBinderImplementation", "createComponent");
                            final PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation = c44961yG.A0H;
                            C26u c26uA012 = C26D.A01(peopleYouMayKnowHeaderViewBinderImplementation.A07, null, 0);
                            final int i7 = ((AbstractC877946x) interfaceC877646s).AxD().A01;
                            c26uA012.A2P(new C25083BqC(peopleYouMayKnowHeaderViewBinderImplementation.A02, new InterfaceC30067E7e() { // from class: X.3Rb
                                @Override // p000X.InterfaceC30067E7e
                                public void CeO() {
                                    PeopleYouMayKnowHeaderViewBinderImplementation peopleYouMayKnowHeaderViewBinderImplementation2 = peopleYouMayKnowHeaderViewBinderImplementation;
                                    C22833AsR c22833AsR = (C22833AsR) C273418w.A0D(peopleYouMayKnowHeaderViewBinderImplementation2.A06);
                                    C2KL c2kl = C2KL.ONE_PX_IMPRESSION;
                                    C2KN c2kn = C2KN.A0C;
                                    C2KS c2ks = C2KS.A0l;
                                    C2KO c2ko = C2KO.A0x;
                                    Long lA0l = C18N.A0l(i7);
                                    ImmutableList immutableList = ((C21D) C273418w.A0D(peopleYouMayKnowHeaderViewBinderImplementation2.A04)).A01;
                                    c22833AsR.A06(null, null, c2kn, c2ko, c2ks, c2kl, lA0l, C18N.A0l(immutableList != null ? immutableList.size() : 0), null, null, null);
                                }
                            }, migColorScheme, peopleYouMayKnowHeaderViewBinderImplementation.A0A, peopleYouMayKnowHeaderViewBinderImplementation.A09, peopleYouMayKnowHeaderViewBinderImplementation.A0B, true, true));
                            c1gbA2O = c26uA012.A00;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("PEOPLE_YOU_MAY_KNOW") && C44961yG.A0L(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.pymkinboxviewbinders.itemviewbinder.PeopleYouMayKnowItemViewBinderImplementation", "createComponent");
                            final PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation = c44961yG.A0J;
                            C44791xx c44791xx = peopleYouMayKnowItemViewBinderImplementation.A0B;
                            if (c44791xx != null) {
                                c44791xx.A03(interfaceC877646s);
                            }
                            C29D c29d = (C29D) interfaceC877646s;
                            c1gbA2O = new C25219BsW(peopleYouMayKnowItemViewBinderImplementation.A02, new DN5(peopleYouMayKnowItemViewBinderImplementation, interfaceC877646s), c29d.A01, (C21D) C273418w.A0D(peopleYouMayKnowItemViewBinderImplementation.A04), new E9V() { // from class: X.3Rc
                                @Override // p000X.E9V
                                public void CA3() {
                                    PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation2 = peopleYouMayKnowItemViewBinderImplementation;
                                    C44791xx c44791xx2 = peopleYouMayKnowItemViewBinderImplementation2.A0B;
                                    if (c44791xx2 != null) {
                                        c44791xx2.A02(peopleYouMayKnowItemViewBinderImplementation2.A02, interfaceC877646s);
                                    }
                                }

                                @Override // p000X.E9V
                                public void CeR(C22614AoY c22614AoY) throws NumberFormatException {
                                    C24750yX.A0G(c22614AoY, 0);
                                    PeopleYouMayKnowItemViewBinderImplementation peopleYouMayKnowItemViewBinderImplementation2 = peopleYouMayKnowItemViewBinderImplementation;
                                    C37611jp c37611jp = (C37611jp) C273418w.A0D(peopleYouMayKnowItemViewBinderImplementation2.A05);
                                    FbUserSession fbUserSession6 = peopleYouMayKnowItemViewBinderImplementation2.A02;
                                    c37611jp.A02();
                                    C44791xx c44791xx2 = peopleYouMayKnowItemViewBinderImplementation2.A0B;
                                    if (c44791xx2 != null) {
                                        c44791xx2.A01(fbUserSession6, interfaceC877646s);
                                    }
                                    peopleYouMayKnowItemViewBinderImplementation2.A0A.A00(fbUserSession6, c22614AoY);
                                }
                            }, migColorScheme, C0RG.A00, c29d.A00);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("PEOPLE_YOU_MAY_KNOW_HSCROLL") && C44961yG.A0K(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.pymkinboxviewbinders.hscrollitemviewbinder.PeopleYouMayKnowHscrollViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0I.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("FRIEND_REQUEST_HSCROLL") && C44961yG.A0G(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.friendrequestinboxviewbinders.hscrollitemviewbinder.FriendRequestHScrollItemViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0E.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("FRIEND_REQUEST_VLIST") && C44961yG.A0H(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.friendrequestinboxviewbinders.vlistitemviewbinder.FriendRequestVListItemViewBinderImplementation", "createComponent");
                            FriendRequestVListItemViewBinderImplementation friendRequestVListItemViewBinderImplementation = c44961yG.A0F;
                            c1gbA2O = new C25216BsT(friendRequestVListItemViewBinderImplementation.A02, friendRequestVListItemViewBinderImplementation.A07, ((C673833s) interfaceC877646s).A00, friendRequestVListItemViewBinderImplementation.A08, migColorScheme, C0RG.A01);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("FRIEND_REQUEST_DIVIDER")) {
                            if (c44961yG.A0X == null) {
                                atomicInteger.getAndIncrement();
                                c1ye.A02("messaging.friending.friendrequestinboxviewbinders.dividerviewbinder.FriendRequestDividerViewBinderImplementation");
                                try {
                                    try {
                                        Boolean boolA013 = C44961yG.A01(c44961yG, "com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.FriendingFriendrequestinboxviewbindersKillSwitch");
                                        if (boolA013 != null) {
                                            zA00 = boolA013.booleanValue();
                                        } else {
                                            int i8 = C1Y5.A00;
                                            zA00 = (AbstractC69423Fr.A00 != i8 || (bool = AbstractC69423Fr.A01) == null) ? AbstractC69423Fr.A00(c1ye, atomicInteger, i8) : bool.booleanValue();
                                        }
                                        c44961yG.A0X = zA00 ? C1Y5.A02 : C1Y5.A03;
                                        C18P.A17(c1ye);
                                    } catch (Exception e4) {
                                        c44961yG.A0X = C1Y5.A03;
                                        throw e4;
                                    }
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    i = -1763805368;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            }
                            if (c44961yG.A0X != C1Y5.A03) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.friending.friendrequestinboxviewbinders.dividerviewbinder.FriendRequestDividerViewBinderImplementation", "createComponent");
                                c1gbA2O = new C22721AqR(null, migColorScheme, 0);
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                                if (c1gbA2O != null) {
                                }
                            }
                        } else if (str.equals("FRIEND_REQUEST_HEADER") && C44961yG.A0F(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.friendrequestinboxviewbinders.headerviewbinder.FriendRequestHeaderViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0D.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("PEOPLE_YOU_MAY_KNOW_DIVIDER") && C44961yG.A0I(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.friending.pymkinboxviewbinders.dividerviewbinder.PeopleYouMayKnowDividerViewBinderImplementation", "createComponent");
                            C26u c26uA013 = C26D.A01(c44961yG.A0G.A00, null, 0);
                            c26uA013.A2P(new C22721AqR(null, migColorScheme, 0));
                            c26uA013.A1t(AnonymousClass277.VERTICAL, 8.0f);
                            c1gbA2O = c26uA013.A00;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("COMMUNITY_INSIGHTS_DASHBOARD_ENTRY_POINT") && C44961yG.A0B(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.insights.insightsdashboardentrypointviewbinder.InsightsDashboardEntryPointViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A09.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("COMMUNITY_ADMIN_SUGGESTED_ACTIONS") && C44961yG.A03(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.adminonboarding.adminsuggestedactions.AdminSuggestedActionsViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A01.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("COMMUNITY_CREATE_OR_SUGGEST_CHAT_ENTRY_POINT") && C44961yG.A05(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.channellist.createorsuggestchatentrypointviewbinder.CreateOrSuggestChatEntryPointViewBinderImplementation", "createComponent");
                            CreateOrSuggestChatEntryPointViewBinderImplementation createOrSuggestChatEntryPointViewBinderImplementation = c44961yG.A03;
                            C26u c26uA014 = C26D.A01(createOrSuggestChatEntryPointViewBinderImplementation.A04, null, 0);
                            FbUserSession fbUserSession6 = createOrSuggestChatEntryPointViewBinderImplementation.A01;
                            SIR sir = (SIR) interfaceC877646s;
                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(createOrSuggestChatEntryPointViewBinderImplementation.A04, null);
                            anonymousClass273A01.A0a(72.0f);
                            anonymousClass273A01.A0q(100.0f);
                            AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
                            EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                            anonymousClass273A01.A1t(anonymousClass277, enumC45451zD.A00());
                            anonymousClass273A01.A1t(AnonymousClass277.BOTTOM, enumC45451zD.A00());
                            anonymousClass273A01.A2R(C28u.CENTER);
                            anonymousClass273A01.A1c(new C49332Fj(new C29969E3k(17, sir, createOrSuggestChatEntryPointViewBinderImplementation)));
                            anonymousClass273A01.A1a(new C49332Fj(new C22732Aqe(25, fbUserSession6, createOrSuggestChatEntryPointViewBinderImplementation, sir)));
                            boolean z = sir.A03;
                            int iA05 = ((C45761zk) C272118f.A01(16710)).A05(EnumC34131dQ.A5n, EnumC45771zl.SIZE_32);
                            C41681s6 c41681s67 = createOrSuggestChatEntryPointViewBinderImplementation.A04;
                            C58H c58hA05 = C58G.A05(c41681s67);
                            C27650CzL c27650CzL = new C27650CzL();
                            c27650CzL.A06(c41681s67.A0P(z ? 2132021138 : 2132033649));
                            c27650CzL.A03(migColorScheme);
                            c27650CzL.A01(AbstractC27714D0z.A01("", iA05, migColorScheme.B7V(), migColorScheme.B7P()));
                            c58hA05.A2P(c27650CzL.A00());
                            anonymousClass273A01.A2P(c58hA05.A2N());
                            c26uA014.A2P(anonymousClass273A01.A00);
                            c1gbA2O = c26uA014.A00;
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("PAUSED_GROUP_PERSISTENT_BANNER") && C44961yG.A0C(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.pausechat.pausegroupitemviewbinder.PauseGroupBannerViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0A.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("COMMUNITY_HIGHLIGHTS_MODULE") && C44961yG.A0A(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communityhighlights.itemviewbinder.CommunityHighlightsModuleItemViewBinderImpl", "createComponent");
                            c1gbA2O = c44961yG.A08.A00(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("MSPLIT_CONVERSATION_STARTERS_HEADER") && C44961yG.A0P(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.msplit.conversationstarters.viewbinders.headerviewbinder.MSplitConversationStartersHeaderViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0N.A00(migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("MSPLIT_CONVERSATION_STARTER_ITEM") && C44961yG.A0Q(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.msplit.conversationstarters.viewbinders.itemviewbinder.MSplitConversationStartersThreadItemViewBinderImplementation", "createComponent");
                            c1gbA2O = c44961yG.A0O.A01(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                            }
                        } else if (str.equals("SUPPORT_FOLDER") && C44961yG.A0W(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.support.inboxfolder.itemviewbinder.SupportInboxFolderItemViewBinderImpl", "createComponent");
                            SupportInboxFolderItemViewBinderImpl supportInboxFolderItemViewBinderImpl = c44961yG.A0T;
                            C41681s6 c41681s68 = supportInboxFolderItemViewBinderImpl.A07;
                            Context context3 = c41681s68.A0C;
                            C24750yX.A0C(context3);
                            C27801Bb c27801Bb2 = new C27801Bb(context3, 68712);
                            C37311jI c37311jI3 = (C37311jI) supportInboxFolderItemViewBinderImpl.A01.A00(68240);
                            C71753Rk c71753Rk = new C71753Rk(supportInboxFolderItemViewBinderImpl, 1);
                            C77813jS c77813jS3 = new C77813jS(c41681s68, new C77803jR());
                            c77813jS3.A2P(supportInboxFolderItemViewBinderImpl.A00);
                            c77813jS3.A2Y(c41681s68.A0P(2132033757));
                            c77813jS3.A2R((C77743jK) interfaceC877646s);
                            c77813jS3.A2T(c71753Rk);
                            c77813jS3.A2X(migColorScheme);
                            c77813jS3.A2Q(EnumC34131dQ.A65);
                            c77813jS3.A2S((C77823jT) c27801Bb2.get());
                            c77813jS3.A2V(EnumC35341fo.A0G);
                            c77813jS3.A2W((C54022as) C273418w.A0D(supportInboxFolderItemViewBinderImpl.A06));
                            c77813jS3.A2Z(false);
                            c77813jS3.A2U(c37311jI3);
                            c1gbA2O = c77813jS3.A2O();
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (c1gbA2O != null) {
                                C2Q5 c2q5 = new C2Q5();
                                c2q5.A00 = c1gbA2O;
                                return new C2Q6(c2q5);
                            }
                        }
                    }
                    throw C18O.A0W("No binding found for type ", interfaceC877646s.BO4());
                } catch (Exception e5) {
                    throw e5;
                }
            } catch (Throwable th4) {
                th = th4;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = 820237276;
            }
        } finally {
            c1ye.A00();
        }
    }

    public static Object A01(C41681s6 c41681s6, C0132x6a52ce0 c0132x6a52ce0, C1YE c1ye, MigColorScheme migColorScheme) {
        try {
            try {
                try {
                    C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                    c2heA05.A2v(false);
                    c2heA05.A2q(c0132x6a52ce0.A00.getText(2132020418));
                    c2heA05.A2p(migColorScheme);
                    c2heA05.A2o(C29T.A03);
                    c2heA05.A2n(C29V.A0B);
                    c2heA05.A1o(C28u.CENTER);
                    C18O.A13(c2heA05, EnumC45451zD.A06, AnonymousClass277.HORIZONTAL);
                    C18O.A13(c2heA05, EnumC45451zD.A05, AnonymousClass277.VERTICAL);
                    c2heA05.A2s(true);
                    C2H9 c2h9A2N = c2heA05.A2N();
                    c1ye.A00();
                    C2Q5 c2q5 = new C2Q5();
                    c2q5.A00 = c2h9A2N;
                    return new C2Q6(c2q5);
                } finally {
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, 820237276);
                    }
                }
            } catch (Throwable th) {
                c1ye.A00();
                throw th;
            }
        } catch (Exception e) {
            throw e;
        }
    }

    public static Object A02(C41681s6 c41681s6, InterfaceC877646s interfaceC877646s, C1YE c1ye, MigColorScheme migColorScheme) {
        try {
            try {
                try {
                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A0a(1.0f);
                    anonymousClass273A01.A0q(100.0f);
                    AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
                    EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                    C18O.A13(anonymousClass273A01, enumC45451zD, anonymousClass277);
                    C18O.A13(anonymousClass273A01, enumC45451zD, AnonymousClass277.RIGHT);
                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A012.A0b(100.0f);
                    anonymousClass273A012.A0q(100.0f);
                    anonymousClass273A012.A15(migColorScheme.B7V());
                    anonymousClass273A01.A2P(anonymousClass273A012.A00);
                    AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
                    if (anonymousClass271 == null) {
                        throw C18O.A0W("No binding found for type ", interfaceC877646s.BO4());
                    }
                    C2Q5 c2q5 = new C2Q5();
                    c2q5.A00 = anonymousClass271;
                    return new C2Q6(c2q5);
                } catch (Exception e) {
                    throw e;
                }
            } finally {
                c1ye.A00();
            }
        } finally {
            long j = c1ye.A00;
            if (Systrace.A0F(j)) {
                C0CT.A00(j, 820237276);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06d6  */
    /* JADX WARN: Type inference failed for: r1v42, types: [X.2QU] */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44, types: [X.1GB] */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean z;
        long j;
        int i;
        long j2;
        boolean zBooleanValue;
        boolean z2;
        ?? c479929i;
        boolean zA00;
        Boolean bool;
        C1GB c1gb;
        C1GB c1gb2;
        boolean zA0F;
        int i2 = c89744Gn.A01;
        if (i2 == -680621655) {
            C82803sj c82803sj = (C82803sj) obj;
            C2Q4 c2q4 = (C2Q4) c82803sj.A01;
            C2Q4 c2q42 = (C2Q4) c82803sj.A00;
            C24750yX.A0G(c2q4, 1);
            C24750yX.A0G(c2q42, 2);
            if (!C24750yX.areEqual(c2q4.A01, c2q42.A01) || !c2q4.A00.Baq(c2q42.A00)) {
            }
        } else if (i2 == 239257522) {
            C4AQ c4aq = c89744Gn.A00.A01;
            C2Q4 c2q43 = (C2Q4) ((C2QO) obj).A01;
            C44941yE c44941yE = ((C45151ya) c4aq).A02;
            C24750yX.A0G(c44941yE, 1);
            C24750yX.A0G(c2q43, 2);
            InterfaceC877646s interfaceC877646s = c2q43.A00;
            MigColorScheme migColorScheme = c2q43.A01;
            C44971yH c44971yH = c44941yE.A00;
            String strBO4 = interfaceC877646s.BO4();
            C44961yG c44961yG = c44971yH.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c44961yG.A1O;
            c1ye.A05("messaging.inbox.itemviewbinder.ItemViewBinderInterfaceSpec", "createComponent");
            try {
                try {
                    try {
                        if (strBO4.equals("COMMUNITY_DEPRECATION_NOTICE") && C44961yG.A09(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communitydeprecationnotice.communitydeprecationnoticeviewbinder.CommunityDeprecationNoticeItemViewBinderImplementation", "createComponent");
                            C1GB c1gbA00 = c44961yG.A07.A00(interfaceC877646s, migColorScheme);
                            if (zA0F) {
                                c1gb2 = c1gbA00;
                                C0CT.A00(j2, 820237276);
                                c1gb = c1gb2;
                            }
                        } else if (strBO4.equals("INBOX_SUBTABS") && C44961yG.A0M(c44961yG)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.inboxsubtabs.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation", "createComponent");
                            C1GB c1gbA03 = c44961yG.A0K.A03(interfaceC877646s, migColorScheme);
                            j2 = c1ye.A00;
                            c1gb2 = c1gbA03;
                            c1gb = c1gbA03;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                                c1gb = c1gb2;
                            }
                        } else {
                            if (strBO4.equals("MONTAGE_AND_ACTIVE_NOW")) {
                                if (c44961yG.A0Y == null) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A02("messaging.friendsinboxunit.inboxunit.itemviewbinder.FriendsInboxUnitItemViewBinderImplementation");
                                    try {
                                        try {
                                            Boolean boolBZU = c44961yG.A1H.BZU("com.facebook.messaging.friendsinboxunit.plugins.inboxunit.FriendsInboxUnitKillSwitch");
                                            if (boolBZU != null) {
                                                zA00 = boolBZU.booleanValue();
                                            } else {
                                                int i3 = C1Y5.A00;
                                                zA00 = (AbstractC35691gP.A00 != i3 || (bool = AbstractC35691gP.A01) == null) ? AbstractC35691gP.A00(c1ye, atomicInteger, i3) : bool.booleanValue();
                                            }
                                            c44961yG.A0Y = zA00 ? C1Y5.A02 : C1Y5.A03;
                                            long j3 = c1ye.A00;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, -1763805368);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        c44961yG.A0Y = C1Y5.A03;
                                        throw e;
                                    }
                                }
                                if (c44961yG.A0Y != C1Y5.A03) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.friendsinboxunit.inboxunit.itemviewbinder.FriendsInboxUnitItemViewBinderImplementation", "createComponent");
                                    try {
                                        try {
                                            C41681s6 c41681s6 = c44961yG.A1K;
                                            C44751xt c44751xt = c44961yG.A1M;
                                            C0X0 c0x0 = c44961yG.A1D;
                                            InterfaceC875145m interfaceC875145m = c44961yG.A1J;
                                            InterfaceC88804Cb interfaceC88804Cb = c44961yG.A1N;
                                            FbUserSession fbUserSession = c44961yG.A1F;
                                            C44791xx c44791xx = c44961yG.A1L;
                                            InterfaceC875945w interfaceC875945w = c44961yG.A1P;
                                            LifecycleOwner lifecycleOwner = c44961yG.A1E;
                                            Context context = c44961yG.A1B;
                                            C24750yX.A0G(c41681s6, 0);
                                            C24750yX.A0G(c44751xt, 1);
                                            C24750yX.A0G(c0x0, 2);
                                            C24750yX.A0G(interfaceC875145m, 3);
                                            C24750yX.A0G(interfaceC88804Cb, 4);
                                            C24750yX.A0G(fbUserSession, 5);
                                            C24750yX.A0G(interfaceC875945w, 8);
                                            C24750yX.A0G(lifecycleOwner, 9);
                                            C24750yX.A0G(context, 11);
                                            if (c44791xx == null) {
                                                c479929i = new C479929i();
                                            } else {
                                                Object objA01 = C1C7.A01(null, null, fbUserSession, 67406);
                                                C31941Xh c31941Xh = (C31941Xh) objA01;
                                                C2QP c2qp = (C2QP) C272118f.A01(67500);
                                                C35751gX c35751gX = (C35751gX) interfaceC877646s;
                                                ImmutableList immutableList = c35751gX.A04;
                                                int size = immutableList == null ? 0 : immutableList.size();
                                                ImmutableList immutableList2 = c35751gX.A05;
                                                if (immutableList2 == null || immutableList2.isEmpty()) {
                                                    z2 = false;
                                                } else {
                                                    z2 = true;
                                                    synchronized (objA01) {
                                                        try {
                                                            if (!c31941Xh.A01) {
                                                                c31941Xh.A01 = true;
                                                                C31941Xh.A01(c31941Xh, "cc_live_data_update_end", "cc_live_data_update_end");
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                AbstractC272018e.A05(67949);
                                                C2QR c2qrA00 = C2QQ.A00(c41681s6.A0C, c0x0, lifecycleOwner, fbUserSession, interfaceC875145m, c44751xt, interfaceC88804Cb, c35751gX);
                                                boolean z3 = c35751gX.A03.A00(C2QT.A01) != null;
                                                c44791xx.A04(immutableList);
                                                C2QW c2qw = new C2QW(c41681s6, new C2QU());
                                                c479929i = c2qw.A01;
                                                c479929i.A02 = fbUserSession;
                                                BitSet bitSet = c2qw.A02;
                                                bitSet.set(2);
                                                c479929i.A00 = c0x0;
                                                bitSet.set(3);
                                                c479929i.A05 = c35751gX;
                                                bitSet.set(6);
                                                c479929i.A04 = c44791xx;
                                                bitSet.set(4);
                                                c479929i.A07 = c2qp;
                                                bitSet.set(5);
                                                c479929i.A03 = c2qrA00;
                                                bitSet.set(9);
                                                c479929i.A06 = c2qrA00;
                                                bitSet.set(0);
                                                c479929i.A08 = migColorScheme;
                                                bitSet.set(8);
                                                c479929i.A09 = interfaceC875945w;
                                                bitSet.set(10);
                                                c479929i.A01 = lifecycleOwner;
                                                bitSet.set(7);
                                                c479929i.A0A = z3;
                                                bitSet.set(1);
                                                AbstractC88894Cm.A05(bitSet, c2qw.A03, 11);
                                                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                                    c2qw.A0D();
                                                }
                                                synchronized (objA01) {
                                                    try {
                                                        C31941Xh.A02(c31941Xh, "prepare_view_model_end", new String[]{"prepare_view_model_end", "view_render_start"}, -1);
                                                        if (c31941Xh.A06 && !c31941Xh.A07 && ((C21G) C273418w.A0D(c31941Xh.A0B)).A02() && size != 0) {
                                                            c31941Xh.A07 = true;
                                                            C31941Xh.A01(c31941Xh, "msys_prepare_view_model_end", "msys_prepare_view_model_end");
                                                            C31941Xh.A01(c31941Xh, "msys_view_render_start", "msys_view_render_start");
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                                if (z2) {
                                                    synchronized (objA01) {
                                                        try {
                                                            if (!c31941Xh.A02) {
                                                                C31941Xh.A01(c31941Xh, "cc_render_start", "cc_render_start");
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    C1ON.A00().Cjl(new CloseConnectionRenderStart());
                                                }
                                            }
                                            j2 = c1ye.A00;
                                            c1gb = c479929i;
                                            if (Systrace.A0F(j2)) {
                                                c1gb2 = c479929i;
                                                C0CT.A00(j2, 820237276);
                                                c1gb = c1gb2;
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                }
                            }
                            if (strBO4.equals("THREAD") && C44961yG.A0X(c44961yG)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.threadlist.messengerui.itemviewbinder.threaditem.ThreadItemComponentPlugin", "createComponent");
                                ThreadItemComponentPlugin threadItemComponentPlugin = c44961yG.A0U;
                                final Context context2 = threadItemComponentPlugin.A08.A0C;
                                C24750yX.A0C(context2);
                                C29B c29b = (C29B) interfaceC877646s;
                                AbstractC272018e.A05(68246);
                                AbstractC272018e.A05(68251);
                                AbstractC90674Kz abstractC90674Kz = threadItemComponentPlugin.A06;
                                C37311jI c37311jI = (C37311jI) abstractC90674Kz.A00(68240);
                                C0X0 c0x02 = threadItemComponentPlugin.A02;
                                LifecycleOwner lifecycleOwner2 = threadItemComponentPlugin.A03;
                                InterfaceC875145m interfaceC875145m2 = threadItemComponentPlugin.A07;
                                final C44751xt c44751xt2 = threadItemComponentPlugin.A09;
                                InterfaceC88804Cb interfaceC88804Cb2 = threadItemComponentPlugin.A0A;
                                CallerContext callerContext = threadItemComponentPlugin.A05;
                                String str = threadItemComponentPlugin.A0B;
                                C51562Qb c51562Qb = threadItemComponentPlugin.A00;
                                if (c51562Qb == null) {
                                    c51562Qb = new C51562Qb(context2, threadItemComponentPlugin.A01, c0x02, lifecycleOwner2, threadItemComponentPlugin.A04, callerContext, interfaceC875145m2, c44751xt2, interfaceC88804Cb2, str);
                                    threadItemComponentPlugin.A00 = c51562Qb;
                                }
                                C1GB c51582Qd = new C51582Qd(c0x02, threadItemComponentPlugin.A04, (C34631eO) threadItemComponentPlugin.A0C.getValue(), abstractC90674Kz, interfaceC88804Cb2, new C4AX(context2, c44751xt2) { // from class: X.2Qc
                                    public final Context A00;
                                    public final C44751xt A01;

                                    {
                                        this.A00 = context2;
                                        this.A01 = c44751xt2;
                                    }

                                    @Override // p000X.C4AX
                                    public void Bsg(Context context3, C53682aI c53682aI, C29B c29b2) throws NumberFormatException {
                                        C24750yX.A0I(context3, c29b2);
                                        this.A01.A04(c29b2.AxD(), AbstractC10760Rg.A0b(c53682aI.A03, c53682aI.A04, ':'), C18O.A0x("ch", AbstractC31971Xk.A00(this.A00) ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT));
                                        c53682aI.A02.Bsg(context3, c53682aI, c29b2);
                                    }
                                }, c37311jI, c29b, c51562Qb, migColorScheme);
                                j2 = c1ye.A00;
                                c1gb = c51582Qd;
                                if (Systrace.A0F(j2)) {
                                    c1gb2 = c51582Qd;
                                    C0CT.A00(j2, 820237276);
                                    c1gb = c1gb2;
                                }
                            } else {
                                try {
                                    try {
                                        if (strBO4.equals("DIVIDER")) {
                                            if (c44961yG.A0a == null) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A02("messaging.threadlist.messengerui.divideritemviewbinder.DividerItemViewBinderImplementation");
                                                try {
                                                    try {
                                                        c44961yG.A0a = C18Q.A0g(c44961yG.A1H, c1ye, atomicInteger) ? C1Y5.A02 : C1Y5.A03;
                                                    } finally {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e3) {
                                                    c44961yG.A0a = C1Y5.A03;
                                                    throw e3;
                                                }
                                            }
                                            if (c44961yG.A0a != C1Y5.A03) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.threadlist.messengerui.divideritemviewbinder.DividerItemViewBinderImplementation", "createComponent");
                                                C41681s6 c41681s62 = c44961yG.A1K;
                                                C24750yX.A0G(c41681s62, 0);
                                                return A02(c41681s62, interfaceC877646s, c1ye, migColorScheme);
                                            }
                                        }
                                        if (strBO4.equals("COMMUNITY_FOLDER_SELECTION_BANNER") && C44961yG.A07(c44961yG)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.sectionheader.CommunitiesChatsDrawerFolderSectionHeaderViewBinderImplementation", "createComponent");
                                            C0132x6a52ce0 c0132x6a52ce0 = c44961yG.A05;
                                            C41681s6 c41681s63 = c44961yG.A1K;
                                            C24750yX.A0G(c41681s63, 0);
                                            return A01(c41681s63, c0132x6a52ce0, c1ye, migColorScheme);
                                        }
                                        if (strBO4.equals("COMMUNITY_FOLDER_FB_GROUP_HEADER") && C44961yG.A08(c44961yG)) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.sectionheaderfbgroups.FbGroupChatSectionHeaderViewBinderImplementation", "createComponent");
                                            CharSequence text = c44961yG.A06.A00.getText(2132022460);
                                            C24750yX.A0C(text);
                                            C29Y c29y = C29X.A02;
                                            C1GB c31973Ewd = new C31973Ewd(null, AbstractC43861wL.A04, new C29X(new C29X(null, new C61682qx(C0RG.A07, 0, Double.doubleToRawLongBits(EnumC45451zD.A05.A00()))), new C61692qy(C0RG.A00, C28u.CENTER, 1)), migColorScheme, text, null, null, false);
                                            j2 = c1ye.A00;
                                            c1gb = c31973Ewd;
                                            if (Systrace.A0F(j2)) {
                                                c1gb2 = c31973Ewd;
                                                C0CT.A00(j2, 820237276);
                                                c1gb = c1gb2;
                                            }
                                        } else {
                                            if (strBO4.equals("MORE_THREADS")) {
                                                if (c44961yG.A0b == null) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A02("messaging.threadlist.messengerui.itemviewbinder.morethreadsitem.MoreThreadsItemViewBinderImplementation");
                                                    try {
                                                        try {
                                                            Boolean boolBZU2 = c44961yG.A1H.BZU("com.facebook.messaging.threadlist.plugins.messengerui.ThreadlistMessengeruiKillSwitch");
                                                            if (boolBZU2 != null) {
                                                                zBooleanValue = boolBZU2.booleanValue();
                                                            } else {
                                                                int i4 = C1Y5.A00;
                                                                Boolean boolA00 = C2QX.A00(i4);
                                                                zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2QX.A01(c1ye, atomicInteger, i4);
                                                            }
                                                            c44961yG.A0b = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                                                            long j4 = c1ye.A00;
                                                            if (Systrace.A0F(j4)) {
                                                                C0CT.A00(j4, -1763805368);
                                                            }
                                                        } finally {
                                                            C18P.A17(c1ye);
                                                        }
                                                    } catch (Exception e4) {
                                                        c44961yG.A0b = C1Y5.A03;
                                                        throw e4;
                                                    }
                                                }
                                                if (c44961yG.A0b != C1Y5.A03) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.threadlist.messengerui.itemviewbinder.morethreadsitem.MoreThreadsItemViewBinderImplementation", "createComponent");
                                                    try {
                                                        try {
                                                            C41681s6 c41681s64 = c44961yG.A1K;
                                                            InterfaceC875945w interfaceC875945w2 = c44961yG.A1P;
                                                            FbUserSession fbUserSession2 = c44961yG.A1F;
                                                            C24750yX.A0G(c41681s64, 0);
                                                            C24750yX.A0G(interfaceC875945w2, 2);
                                                            C24750yX.A0G(fbUserSession2, 5);
                                                            C51602Qf c51602Qf = new C51602Qf(c41681s64, new C51592Qe());
                                                            C51592Qe c51592Qe = c51602Qf.A01;
                                                            c51592Qe.A00 = fbUserSession2;
                                                            BitSet bitSet2 = c51602Qf.A02;
                                                            bitSet2.set(1);
                                                            c51592Qe.A01 = (C477428f) interfaceC877646s;
                                                            bitSet2.set(3);
                                                            c51592Qe.A02 = migColorScheme;
                                                            bitSet2.set(0);
                                                            c51592Qe.A04 = true;
                                                            bitSet2.set(2);
                                                            c51592Qe.A03 = interfaceC875945w2;
                                                            bitSet2.set(4);
                                                            AbstractC88894Cm.A05(bitSet2, c51602Qf.A03, 5);
                                                            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                                                c51602Qf.A0D();
                                                            }
                                                            j2 = c1ye.A00;
                                                            c1gb = c51592Qe;
                                                            if (Systrace.A0F(j2)) {
                                                                c1gb2 = c51592Qe;
                                                                C0CT.A00(j2, 820237276);
                                                                c1gb = c1gb2;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                                throw th;
                                                            }
                                                            i = 820237276;
                                                            C0CT.A00(j, i);
                                                            throw th;
                                                        }
                                                    } catch (Exception e5) {
                                                        throw e5;
                                                    }
                                                }
                                            }
                                            if (strBO4.equals("COMMUNITIES_CATEGORY") && C44961yG.A04(c44961yG)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.channellist.categories.CategoryItemViewBinderImplementation", "createComponent");
                                                C1GB c1gbA002 = c44961yG.A02.A00(interfaceC877646s, migColorScheme);
                                                j2 = c1ye.A00;
                                                c1gb = c1gbA002;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb2 = c1gbA002;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb = c1gb2;
                                                }
                                            } else if (strBO4.equals("MESSENGER_ADS_ITEM") && C44961yG.A02(c44961yG)) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.business.inboxads.inboxads.itemviewbinder.InboxAdsItemViewBinderImplementation", "createComponent");
                                                C1GB c1gbA003 = c44961yG.A00.A00(c44961yG.A1F, c44961yG.A1K, interfaceC877646s, migColorScheme);
                                                j2 = c1ye.A00;
                                                c1gb = c1gbA003;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb2 = c1gbA003;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb = c1gb2;
                                                }
                                            } else {
                                                if (!strBO4.equals("MARKETPLACE_FOLDER") || !C44961yG.A0O(c44961yG)) {
                                                    return A00(c44961yG, interfaceC877646s, c1ye, migColorScheme, strBO4, atomicInteger);
                                                }
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.marketplace.folder.itemviewbinder.MarketplaceFolderItemViewBinderImplementation", "createComponent");
                                                try {
                                                    try {
                                                        final MarketplaceFolderItemViewBinderImplementation marketplaceFolderItemViewBinderImplementation = c44961yG.A0M;
                                                        final Context context3 = c44961yG.A1B;
                                                        final FbUserSession fbUserSession3 = c44961yG.A1F;
                                                        C41681s6 c41681s65 = c44961yG.A1K;
                                                        final InterfaceC88804Cb interfaceC88804Cb3 = c44961yG.A1N;
                                                        C44791xx c44791xx2 = c44961yG.A1L;
                                                        final CallerContext callerContext2 = c44961yG.A1G;
                                                        final String str2 = c44961yG.A1Q;
                                                        final C0X0 c0x03 = c44961yG.A1D;
                                                        final AbstractC10740Re abstractC10740Re = c44961yG.A1C;
                                                        AbstractC90674Kz abstractC90674Kz2 = c44961yG.A1I;
                                                        C77823jT c77823jT = (C77823jT) C28231Dh.A01(context3, 68712);
                                                        final C77743jK c77743jK = (C77743jK) interfaceC877646s;
                                                        if (c44791xx2 != null) {
                                                            c44791xx2.A03(interfaceC877646s);
                                                        }
                                                        ((C2BR) AbstractC272018e.A08(context3, null, 66826)).A00(context3, fbUserSession3, ((User) AbstractC272018e.A05(66265)).A0n).A01(new C4Bx() { // from class: X.3kp
                                                            @Override // p000X.C4Bx
                                                            public void CY1(User user) {
                                                                marketplaceFolderItemViewBinderImplementation.A00 = user.A0r.A00(86);
                                                            }

                                                            @Override // p000X.C4Bx
                                                            public void onFailure(Throwable th5) {
                                                            }
                                                        });
                                                        final C78523kq c78523kq = (C78523kq) C272118f.A01(68708);
                                                        final boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323801143857837L);
                                                        C4ZQ c4zq = new C4ZQ() { // from class: X.3kr
                                                            @Override // p000X.C4ZQ
                                                            public void CAL(C77743jK c77743jK2) {
                                                                interfaceC88804Cb3.C6a(EnumC77733jJ.A02, marketplaceFolderItemViewBinderImplementation.A00);
                                                                FbUserSession fbUserSession4 = fbUserSession3;
                                                                boolean zA03 = c77743jK.A03();
                                                                C24750yX.A0G(fbUserSession4, 0);
                                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1520));
                                                                if (c62112rgA0A.isSampled()) {
                                                                    c62112rgA0A.A5N("is_unread", Boolean.valueOf(zA03));
                                                                    c62112rgA0A.Beo();
                                                                }
                                                            }

                                                            @Override // p000X.C4ZQ
                                                            public boolean CAW(C77743jK c77743jK2) {
                                                                if (c77743jK.A00.isSet()) {
                                                                    return true;
                                                                }
                                                                if (!zAc4) {
                                                                    return false;
                                                                }
                                                                C4M7 c4m7 = (C4M7) AbstractC272018e.A05(32961);
                                                                CallerContext callerContext3 = callerContext2;
                                                                String str3 = str2;
                                                                C77763jN c77763jNA02 = c4m7.A02(context3, abstractC10740Re, c0x03, fbUserSession3, callerContext3, str3);
                                                                ((C77773jO) marketplaceFolderItemViewBinderImplementation.A02.get()).A00.A00(c77763jNA02);
                                                                C77763jN.A00(null, c77743jK2.A02, EnumC35341fo.A0A, c77763jNA02);
                                                                return true;
                                                            }

                                                            @Override // p000X.C4ZQ
                                                            public void CAf(C77743jK c77743jK2) {
                                                                FbUserSession fbUserSession4 = fbUserSession3;
                                                                boolean zA03 = c77743jK.A03();
                                                                C24750yX.A0G(fbUserSession4, 0);
                                                                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "marketplace_folder_impression");
                                                                if (c62112rgA00.isSampled()) {
                                                                    c62112rgA00.A5N("is_unread", Boolean.valueOf(zA03));
                                                                    c62112rgA00.Beo();
                                                                }
                                                            }
                                                        };
                                                        int i5 = 2132034190;
                                                        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A4v;
                                                        if (marketplaceFolderItemViewBinderImplementation.A00) {
                                                            i5 = 2132034180;
                                                            enumC34131dQ = EnumC34131dQ.A47;
                                                        }
                                                        C54022as c54022as = (C54022as) C1C7.A04(fbUserSession3, 68254);
                                                        AbstractC272018e.A05(68259);
                                                        C24750yX.A0G(abstractC90674Kz2, 1);
                                                        C37311jI c37311jI2 = (C37311jI) abstractC90674Kz2.A00(68240);
                                                        C77813jS c77813jS = new C77813jS(c41681s65, new C77803jR());
                                                        c77813jS.A2P(fbUserSession3);
                                                        c77813jS.A2R(c77743jK);
                                                        c77813jS.A2Y(c41681s65.A0P(i5));
                                                        c77813jS.A2X(migColorScheme);
                                                        c77813jS.A2Q(enumC34131dQ);
                                                        c77813jS.A2T(c4zq);
                                                        c77813jS.A2S(c77823jT);
                                                        c77813jS.A2V(EnumC35341fo.A0C);
                                                        c77813jS.A2W(c54022as);
                                                        c77813jS.A2Z(C28B.A01(fbUserSession3));
                                                        c77813jS.A2U(c37311jI2);
                                                        C1GB c1gbA2O = c77813jS.A2O();
                                                        j2 = c1ye.A00;
                                                        c1gb = c1gbA2O;
                                                        if (Systrace.A0F(j2)) {
                                                            c1gb2 = c1gbA2O;
                                                            C0CT.A00(j2, 820237276);
                                                            c1gb = c1gb2;
                                                        }
                                                    } finally {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                        }
                                                        i = 820237276;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e6) {
                                                    throw e6;
                                                }
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception e7) {
                                    throw e7;
                                }
                            }
                        }
                        c1ye.A00();
                        C2Q5 c2q5 = new C2Q5();
                        c2q5.A00 = c1gb;
                        return new C2Q6(c2q5);
                    } catch (Throwable th6) {
                        th = th6;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                } catch (Exception e8) {
                    throw e8;
                }
            } catch (Throwable th7) {
                c1ye.A00();
                throw th7;
            }
        } else {
            if (i2 != 1171108835) {
                return null;
            }
            C2QD c2qd = (C2QD) obj;
            C2Q4 c2q44 = (C2Q4) c2qd.A01;
            C2Q4 c2q45 = (C2Q4) c2qd.A00;
            C24750yX.A0G(c2q44, 1);
            C24750yX.A0G(c2q45, 2);
            InterfaceC877646s interfaceC877646s2 = c2q44.A00;
            String strBO42 = interfaceC877646s2.BO4();
            InterfaceC877646s interfaceC877646s3 = c2q45.A00;
            z = C24750yX.areEqual(strBO42, interfaceC877646s3.BO4()) && ((AbstractC877946x) interfaceC877646s2).AxD().A04 == ((AbstractC877946x) interfaceC877646s3).AxD().A04;
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        ((C45161yc) abstractC64162vT2).A00 = ((C45161yc) abstractC64162vT).A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0217  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        long j2;
        boolean zA0F;
        ThreadKey threadKey;
        FbUserSession fbUserSession = this.A00;
        List list = this.A09;
        InterfaceC875945w interfaceC875945w = this.A07;
        C3HH c3hh = this.A04;
        String str = this.A08;
        C24750yX.A0G(c45201yg, 6);
        C24750yX.A0G(fbUserSession, 8);
        C24750yX.A0G(list, 9);
        C24750yX.A0G(interfaceC875945w, 10);
        C1ON.A00().Cjl(new OnInboxDataRendered(str, z, z2, list.size()));
        synchronized (((C21C) C1C7.A01(null, null, fbUserSession, 100807)).A00) {
        }
        ArrayList arrayList = null;
        if (C2RO.A00) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C29B) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ThreadSummary threadSummary = ((C29B) it.next()).A01;
                if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                    arrayList3.add(threadKey);
                }
            }
            if (!arrayList3.isEmpty()) {
                C2RO.A00 = false;
                arrayList = arrayList3;
            }
        }
        interfaceC875945w.Cjl(new OnThreadListRendered(c45201yg, arrayList));
        if (c3hh != null) {
            if (list.isEmpty() || !(list.get(0) instanceof C477428f)) {
                C34491e2 c34491e2 = c3hh.A00;
                C3AW c3aw = c34491e2.A0J;
                if (c3aw != null) {
                    String str2 = c34491e2.A0O.dbName;
                    EM6 em6 = c3aw.A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = em6.A05;
                    c1ye.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logOnDataRendered");
                    try {
                        try {
                            try {
                                if (!str2.equals("community") || !EM6.A01(em6)) {
                                    if (str2.equals("other") && EM6.A02(em6)) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.nativepagereply.spam.spamfolder.itemslogger.SpamFolderItemsLoggerImplementation", "logOnDataRendered");
                                        SpamFolderItemsLoggerImplementation spamFolderItemsLoggerImplementation = em6.A04;
                                        int i4 = 0;
                                        if ((list.size() != 1 || ((InterfaceC877646s) list.get(0)).Auj() != C29L.A0c) && !spamFolderItemsLoggerImplementation.A01) {
                                            spamFolderItemsLoggerImplementation.A01 = true;
                                            FbUserSession fbUserSession2 = spamFolderItemsLoggerImplementation.A00;
                                            if (fbUserSession2 != null) {
                                                String str3 = ((FbUserSessionImpl) fbUserSession2).A02;
                                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                                    Iterator it2 = list.iterator();
                                                    while (it2.hasNext()) {
                                                        if (((InterfaceC877646s) it2.next()).Auj() == C29L.A1N && (i4 = i4 + 1) < 0) {
                                                            AbstractC16250gj.A1K();
                                                            throw C0RU.createAndThrow();
                                                        }
                                                    }
                                                }
                                                C272118f.A01(147907);
                                                long j3 = i4;
                                                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_biim_spam_folder_fetch");
                                                if (c62112rgA0A.isSampled()) {
                                                    C62112rg.A06(c62112rgA0A, "biim_spam_folder");
                                                    C66422zW c66422zW = new C66422zW();
                                                    c66422zW.A06(AnonymousClass000.A00(32), Long.valueOf(j3));
                                                    C62112rg.A04(c66422zW, c62112rgA0A, str3);
                                                }
                                            }
                                        }
                                    }
                                    if (c34491e2.A0d) {
                                        return;
                                    }
                                    c34491e2.A0d = true;
                                    if (c34491e2.isVisible()) {
                                        C3GV c3gv = c34491e2.A12;
                                        C23K c23k = c3hh.A01;
                                        C24750yX.A0G(c23k, 0);
                                        C3AY c3ay = c3gv.A00;
                                        if (c3ay != null) {
                                            C30407ELr c30407ELr = c3ay.A00.A00;
                                            AtomicInteger atomicInteger2 = C1Y5.A04;
                                            atomicInteger2.getAndIncrement();
                                            c1ye = c30407ELr.A07;
                                            c1ye.A05("messaging.inboxfolders.subheader.FoldersSubheaderInterfaceSpec", "startSubscription");
                                            if (C30407ELr.A01(c30407ELr)) {
                                                atomicInteger2.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation", "startSubscription");
                                                try {
                                                    try {
                                                        c30407ELr.A04.A00(c23k);
                                                        C18P.A18(c1ye);
                                                    } finally {
                                                        th = th;
                                                        if (!zA0F) {
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logOnDataRendered");
                                ChannelListItemsLoggingImplementation channelListItemsLoggingImplementation = em6.A03;
                                boolean zA00 = AbstractC65382xf.A00(c45201yg, new C29964E3f(channelListItemsLoggingImplementation, 13));
                                GA2 ga2 = (GA2) channelListItemsLoggingImplementation.A02.A00.get();
                                FbUserSession fbUserSession3 = channelListItemsLoggingImplementation.A01;
                                int size = list.size();
                                C24750yX.A0G(fbUserSession3, 0);
                                if (zA00) {
                                    MarkerEditor markerEditorWithMarker = C273418w.A0C(ga2.A02).withMarker(231283107);
                                    markerEditorWithMarker.annotate("result_count", size);
                                    markerEditorWithMarker.annotate("cm_msys_sync_group", true);
                                    markerEditorWithMarker.markerEditingCompleted();
                                    ((C32139Ezf) C273418w.A0D(ga2.A01)).A0P("result_count", size);
                                }
                                GA2 ga22 = (GA2) channelListItemsLoggingImplementation.A02.A00.get();
                                if (list.size() == 0) {
                                    C273418w.A0C(ga22.A02).markerEnd(231283107, (short) 2);
                                } else if (zA00) {
                                    ga22.A00 = true;
                                    C273418w.A0C(ga22.A02).markerEnd(231283107, (short) 2);
                                    ((C32139Ezf) C273418w.A0D(ga22.A01)).A0K("channel_list");
                                } else if (ga22.A00) {
                                }
                                ((C32139Ezf) C273418w.A0D(ga22.A01)).A0L("channel_list");
                                long j4 = c1ye.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, 820237276);
                                }
                                if (c34491e2.A0d) {
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j2 = c1ye.A00;
                            if (!Systrace.A0F(j2)) {
                                throw th;
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                } else if (c34491e2.A0d) {
                }
                C0CT.A00(j2, 820237276);
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C45161yc c45161yc = (C45161yc) super.A03;
        C24750yX.A0G(this.A00, 0);
        c45161yc.A00 = new C34631eO(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595393400015633L));
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        int size;
        C45161yc c45161yc = (C45161yc) super.A03;
        FbUserSession fbUserSession = this.A00;
        List list = this.A09;
        C4KC c4kc = this.A03;
        C3GZ c3gz = this.A05;
        C44791xx c44791xx = this.A01;
        C34631eO c34631eO = c45161yc.A00;
        C24750yX.A0G(fbUserSession, 6);
        if (c44791xx != null && (c3gz == null || c3gz.A00.A0h)) {
            if (list == null) {
                throw AnonymousClass001.A0O();
            }
            synchronized (c44791xx) {
                int size2 = list.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    InboxTrackableItem inboxTrackableItemA00 = C44791xx.A00(c44791xx, (InterfaceC877646s) list.get(i6));
                    if (i6 < i || i6 > i2) {
                        c44791xx.A01.A03(fbUserSession, inboxTrackableItemA00);
                    } else {
                        c44791xx.A01.A02(fbUserSession, inboxTrackableItemA00);
                    }
                }
            }
        } else if (list == null) {
            return;
        }
        if (list.size() == 0 || c4kc == null || c34631eO == null || i2 < (i3 - 1) - 10 || list.size() - 1 < 0) {
            return;
        }
        while (true) {
            int i7 = size - 1;
            if (list.get(size) instanceof C477428f) {
                Object obj = list.get(size);
                if (obj == null) {
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.threadlist.morethreadsitem.model.InboxMoreThreadsItem");
                    throw C0RU.createAndThrow();
                }
                if (((C477428f) obj).A00 == C0RG.A00) {
                    if (c34631eO.A00()) {
                        return;
                    }
                    c4kc.CUE();
                    return;
                }
            }
            if (i7 < 0) {
                return;
            } else {
                size = i7;
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public boolean A0h(AbstractC874845h abstractC874845h, AbstractC874845h abstractC874845h2) {
        return true;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C45131yY c45131yY;
        List list = this.A09;
        MigColorScheme migColorScheme = this.A06;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(list, 1);
        C24750yX.A0G(migColorScheme, 2);
        if (list.isEmpty()) {
            c45131yY = new C45131yY();
        } else {
            c45131yY = new C45131yY();
            C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(new C62552sP(migColorScheme, 5), list));
            C24750yX.A0C(immutableListCopyOf);
            c2q1A00.A06(immutableListCopyOf);
            ((C4DK) c2q1A00).A00.A07 = "items";
            C1GE c1ge = C1GE.A02;
            c2q1A00.A05(AbstractC90174Ip.A05(c1ge, c44101wk, C45151ya.class, "InboxUnitItemsSection", null, 239257522));
            c2q1A00.A04(AbstractC90174Ip.A05(c1ge, c44101wk, C45151ya.class, "InboxUnitItemsSection", null, 1171108835));
            c2q1A00.A03(AbstractC90174Ip.A05(c1ge, c44101wk, C45151ya.class, "InboxUnitItemsSection", null, -680621655));
            c45131yY.A00(c2q1A00);
        }
        return c45131yY.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C45161yc();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C45151ya c45151ya = (C45151ya) abstractC874845h;
                MigColorScheme migColorScheme = this.A06;
                MigColorScheme migColorScheme2 = c45151ya.A06;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                String str = this.A08;
                String str2 = c45151ya.A08;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                C3HH c3hh = this.A04;
                C3HH c3hh2 = c45151ya.A04;
                if (c3hh != null) {
                    if (!c3hh.equals(c3hh2)) {
                        return false;
                    }
                } else if (c3hh2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c45151ya.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C44791xx c44791xx = this.A01;
                C44791xx c44791xx2 = c45151ya.A01;
                if (c44791xx != null) {
                    if (!c44791xx.equals(c44791xx2)) {
                        return false;
                    }
                } else if (c44791xx2 != null) {
                    return false;
                }
                C44941yE c44941yE = this.A02;
                C44941yE c44941yE2 = c45151ya.A02;
                if (c44941yE != null) {
                    if (!c44941yE.equals(c44941yE2)) {
                        return false;
                    }
                } else if (c44941yE2 != null) {
                    return false;
                }
                List list = this.A09;
                List list2 = c45151ya.A09;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                C4KC c4kc = this.A03;
                C4KC c4kc2 = c45151ya.A03;
                if (c4kc != null) {
                    if (!c4kc.equals(c4kc2)) {
                        return false;
                    }
                } else if (c4kc2 != null) {
                    return false;
                }
                InterfaceC875945w interfaceC875945w = this.A07;
                InterfaceC875945w interfaceC875945w2 = c45151ya.A07;
                if (interfaceC875945w != null) {
                    if (!interfaceC875945w.equals(interfaceC875945w2)) {
                        return false;
                    }
                } else if (interfaceC875945w2 != null) {
                    return false;
                }
                C3GZ c3gz = this.A05;
                C3GZ c3gz2 = c45151ya.A05;
                if (c3gz != null) {
                    if (!c3gz.equals(c3gz2)) {
                        return false;
                    }
                } else if (c3gz2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}
