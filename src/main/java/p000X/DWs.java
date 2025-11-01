package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.sender.plugins.preprocessor.htnotesmessagepreprocessor.HTNotesMessagePreprocessorImplementation;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.share.MemoryShareMetadata;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DWs implements InterfaceC30103E8p {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final HighlightsFeedContent A0A;
    public final InterfaceC30145EAf A0B;
    public final C5WG A0C;
    public final C0K4 A0D;
    public final Activity A0E;
    public final View A0F;
    public final C0X0 A0G;
    public final CRH A0H;

    public DWs(Activity activity, Context context, View view, C0X0 c0x0, FbUserSession fbUserSession, HighlightsFeedContent highlightsFeedContent, InterfaceC30145EAf interfaceC30145EAf) {
        C18P.A1J(context, fbUserSession);
        this.A00 = context;
        this.A0A = highlightsFeedContent;
        this.A01 = fbUserSession;
        this.A0G = c0x0;
        this.A0E = activity;
        this.A0F = view;
        this.A0B = interfaceC30145EAf;
        this.A09 = C273518x.A00(16426);
        this.A07 = C27791Ba.A00(context, 69572);
        this.A06 = C273518x.A00(16427);
        this.A05 = AbstractC165607oQ.A0P();
        this.A03 = AbstractC93734aB.A0d();
        this.A04 = C273518x.A00(32785);
        this.A08 = C273318u.A00(131353);
        this.A02 = C273318u.A00(83293);
        this.A0C = (C5WG) C272118f.A01(83085);
        this.A0D = AnonymousClass016.A01(new C29102DnB(this, 39));
        C26722CiV c26722CiV = (C26722CiV) C1Y5.A00("com_facebook_messaging_highlightstab_xsharelibraries_composer_sender_plugins_interfaces_preprocessor_HTMessagePreprocessorInterfaceSpec", "All", new Object[]{fbUserSession, highlightsFeedContent});
        CRH crh = new CRH();
        crh.A00 = c26722CiV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = crh;
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x0076 A[Catch: Exception -> 0x007b, all -> 0x0081, TryCatch #3 {Exception -> 0x007b, blocks: (B:158:0x0030, B:160:0x0034, B:162:0x003a, B:170:0x0054, B:172:0x0062, B:174:0x0071, B:176:0x0078, B:175:0x0076, B:163:0x003f, B:165:0x0045, B:167:0x0049, B:168:0x004e), top: B:289:0x0030, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0095 A[Catch: all -> 0x0221, TRY_LEAVE, TryCatch #1 {all -> 0x0221, blocks: (B:155:0x001f, B:157:0x0024, B:173:0x006e, B:184:0x008c, B:181:0x0082, B:255:0x017b, B:256:0x017e, B:185:0x008f, B:187:0x0095, B:189:0x00a4, B:252:0x0170, B:190:0x00a9, B:192:0x00ad, B:214:0x00f3, B:211:0x00ea, B:215:0x00f6, B:217:0x00fa, B:219:0x0109, B:221:0x010d, B:243:0x0157, B:240:0x014b, B:244:0x015a, B:246:0x015e, B:158:0x0030, B:160:0x0034, B:162:0x003a, B:170:0x0054, B:172:0x0062, B:174:0x0071, B:176:0x0078, B:175:0x0076, B:163:0x003f, B:165:0x0045, B:167:0x0049, B:168:0x004e, B:178:0x007c, B:179:0x0080, B:193:0x00b9, B:195:0x00bd, B:197:0x00c3, B:205:0x00dd, B:206:0x00e2, B:198:0x00c8, B:200:0x00ce, B:202:0x00d2, B:203:0x00d7, B:208:0x00e6, B:209:0x00e8, B:222:0x0119, B:224:0x011d, B:226:0x0123, B:234:0x013d, B:235:0x0143, B:227:0x0128, B:229:0x012e, B:231:0x0132, B:232:0x0137, B:237:0x0147, B:238:0x0149, B:188:0x009d, B:250:0x016e, B:218:0x0102, B:248:0x016c, B:247:0x0166), top: B:290:0x001f, inners: #0, #4, #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00a9 A[Catch: all -> 0x0221, TryCatch #1 {all -> 0x0221, blocks: (B:155:0x001f, B:157:0x0024, B:173:0x006e, B:184:0x008c, B:181:0x0082, B:255:0x017b, B:256:0x017e, B:185:0x008f, B:187:0x0095, B:189:0x00a4, B:252:0x0170, B:190:0x00a9, B:192:0x00ad, B:214:0x00f3, B:211:0x00ea, B:215:0x00f6, B:217:0x00fa, B:219:0x0109, B:221:0x010d, B:243:0x0157, B:240:0x014b, B:244:0x015a, B:246:0x015e, B:158:0x0030, B:160:0x0034, B:162:0x003a, B:170:0x0054, B:172:0x0062, B:174:0x0071, B:176:0x0078, B:175:0x0076, B:163:0x003f, B:165:0x0045, B:167:0x0049, B:168:0x004e, B:178:0x007c, B:179:0x0080, B:193:0x00b9, B:195:0x00bd, B:197:0x00c3, B:205:0x00dd, B:206:0x00e2, B:198:0x00c8, B:200:0x00ce, B:202:0x00d2, B:203:0x00d7, B:208:0x00e6, B:209:0x00e8, B:222:0x0119, B:224:0x011d, B:226:0x0123, B:234:0x013d, B:235:0x0143, B:227:0x0128, B:229:0x012e, B:231:0x0132, B:232:0x0137, B:237:0x0147, B:238:0x0149, B:188:0x009d, B:250:0x016e, B:218:0x0102, B:248:0x016c, B:247:0x0166), top: B:290:0x001f, inners: #0, #4, #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00fa A[Catch: all -> 0x0221, TRY_LEAVE, TryCatch #1 {all -> 0x0221, blocks: (B:155:0x001f, B:157:0x0024, B:173:0x006e, B:184:0x008c, B:181:0x0082, B:255:0x017b, B:256:0x017e, B:185:0x008f, B:187:0x0095, B:189:0x00a4, B:252:0x0170, B:190:0x00a9, B:192:0x00ad, B:214:0x00f3, B:211:0x00ea, B:215:0x00f6, B:217:0x00fa, B:219:0x0109, B:221:0x010d, B:243:0x0157, B:240:0x014b, B:244:0x015a, B:246:0x015e, B:158:0x0030, B:160:0x0034, B:162:0x003a, B:170:0x0054, B:172:0x0062, B:174:0x0071, B:176:0x0078, B:175:0x0076, B:163:0x003f, B:165:0x0045, B:167:0x0049, B:168:0x004e, B:178:0x007c, B:179:0x0080, B:193:0x00b9, B:195:0x00bd, B:197:0x00c3, B:205:0x00dd, B:206:0x00e2, B:198:0x00c8, B:200:0x00ce, B:202:0x00d2, B:203:0x00d7, B:208:0x00e6, B:209:0x00e8, B:222:0x0119, B:224:0x011d, B:226:0x0123, B:234:0x013d, B:235:0x0143, B:227:0x0128, B:229:0x012e, B:231:0x0132, B:232:0x0137, B:237:0x0147, B:238:0x0149, B:188:0x009d, B:250:0x016e, B:218:0x0102, B:248:0x016c, B:247:0x0166), top: B:290:0x001f, inners: #0, #4, #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0109 A[Catch: all -> 0x0221, TRY_ENTER, TryCatch #1 {all -> 0x0221, blocks: (B:155:0x001f, B:157:0x0024, B:173:0x006e, B:184:0x008c, B:181:0x0082, B:255:0x017b, B:256:0x017e, B:185:0x008f, B:187:0x0095, B:189:0x00a4, B:252:0x0170, B:190:0x00a9, B:192:0x00ad, B:214:0x00f3, B:211:0x00ea, B:215:0x00f6, B:217:0x00fa, B:219:0x0109, B:221:0x010d, B:243:0x0157, B:240:0x014b, B:244:0x015a, B:246:0x015e, B:158:0x0030, B:160:0x0034, B:162:0x003a, B:170:0x0054, B:172:0x0062, B:174:0x0071, B:176:0x0078, B:175:0x0076, B:163:0x003f, B:165:0x0045, B:167:0x0049, B:168:0x004e, B:178:0x007c, B:179:0x0080, B:193:0x00b9, B:195:0x00bd, B:197:0x00c3, B:205:0x00dd, B:206:0x00e2, B:198:0x00c8, B:200:0x00ce, B:202:0x00d2, B:203:0x00d7, B:208:0x00e6, B:209:0x00e8, B:222:0x0119, B:224:0x011d, B:226:0x0123, B:234:0x013d, B:235:0x0143, B:227:0x0128, B:229:0x012e, B:231:0x0132, B:232:0x0137, B:237:0x0147, B:238:0x0149, B:188:0x009d, B:250:0x016e, B:218:0x0102, B:248:0x016c, B:247:0x0166), top: B:290:0x001f, inners: #0, #4, #5, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Message A00(Message message, ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        boolean zA002;
        Boolean bool2;
        Boolean boolBZU2;
        int i2;
        InterfaceC164647mX interfaceC164647mX2;
        String str;
        MemoryViewModel memoryViewModelA00;
        String str2;
        Uri uriA04;
        boolean zA003;
        Boolean bool3;
        Object obj3;
        Boolean boolBZU3;
        C5QF c5qf = new C5QF(message);
        InterfaceC30145EAf interfaceC30145EAf = this.A0B;
        C26164CVb c26164CVb = this.A0H.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c26164CVb.A04;
        c1ye.A05("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.HTMessagePreprocessorInterfaceSpec", "preprocess");
        try {
            if (c26164CVb.A07 != null) {
                obj = c26164CVb.A07;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                c1ye.A00();
                HighlightsFeedContent highlightsFeedContent = this.A0A;
                i2 = highlightsFeedContent.A01;
                if (i2 == CLU.A0D.value) {
                    str2 = memoryViewModelA00.A0B;
                    uriA04 = C0C4.A04(str2);
                    if (uriA04 != null) {
                    }
                }
                if (i2 == CLU.A0F.value) {
                }
                if (str != null) {
                    C8WK c8wk = new C8WK();
                    c8wk.A09 = str;
                    c8wk.A0B = "";
                    c8wk.A03 = C2A9.A0N;
                    c5qf.A0G = new MessageRepliedTo(c8wk);
                }
                return AbstractC93734aB.A0g(c5qf);
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = c26164CVb.A04;
            c1ye2.A02("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.htnotesmessagepreprocessor.HTNotesMessagePreprocessorImplementation");
            try {
                try {
                    C4H2 c4h2 = c26164CVb.A01;
                    if (c4h2 == null || (boolBZU3 = c4h2.BZU("com.facebook.messaging.highlightstab.xsharelibraries.composer.sender.plugins.preprocessor.HighlightstabXsharelibrariesComposerSenderPreprocessorKillSwitch")) == null) {
                        int i3 = C1Y5.A00;
                        zA003 = (AbstractC26693Ci1.A00 != i3 || (bool3 = AbstractC26693Ci1.A01) == null) ? AbstractC26693Ci1.A00(c1ye2, atomicIntegerA15, i3) : bool3.booleanValue();
                    } else {
                        zA003 = boolBZU3.booleanValue();
                    }
                    if (zA003) {
                        HighlightsFeedContent highlightsFeedContent2 = c26164CVb.A02;
                        C24750yX.A0G(highlightsFeedContent2, 0);
                        if (highlightsFeedContent2.A01 == CLU.A0F.value) {
                            FbUserSession fbUserSession = c26164CVb.A00;
                            C24750yX.A0G(fbUserSession, 1);
                            HTNotesMessagePreprocessorImplementation hTNotesMessagePreprocessorImplementation = new HTNotesMessagePreprocessorImplementation();
                            hTNotesMessagePreprocessorImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c26164CVb.A03 = hTNotesMessagePreprocessorImplementation;
                            obj3 = C1Y5.A02;
                        } else {
                            obj3 = C1Y5.A03;
                        }
                        c26164CVb.A07 = obj3;
                        C18P.A17(c1ye2);
                        obj = c26164CVb.A07;
                        obj2 = C1Y5.A03;
                        try {
                            try {
                                if (obj == obj2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.htnotesmessagepreprocessor.HTNotesMessagePreprocessorImplementation", "preprocess");
                                    c5qf.A1Q = 7;
                                    C18P.A18(c1ye);
                                } else if (c26164CVb.A06 == null) {
                                    atomicIntegerA15.getAndIncrement();
                                    C1YE c1ye3 = c26164CVb.A04;
                                    c1ye3.A02("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.htbirthdaymessagepreprocessor.HTBirthdayMessagePreprocessorImplementation");
                                    try {
                                        try {
                                            C4H2 c4h22 = c26164CVb.A01;
                                            if (c4h22 == null || (boolBZU2 = c4h22.BZU("com.facebook.messaging.highlightstab.xsharelibraries.composer.sender.plugins.preprocessor.HighlightstabXsharelibrariesComposerSenderPreprocessorKillSwitch")) == null) {
                                                int i4 = C1Y5.A00;
                                                zA002 = (AbstractC26693Ci1.A00 != i4 || (bool2 = AbstractC26693Ci1.A01) == null) ? AbstractC26693Ci1.A00(c1ye3, atomicIntegerA15, i4) : bool2.booleanValue();
                                            } else {
                                                zA002 = boolBZU2.booleanValue();
                                            }
                                            if (zA002) {
                                                C24750yX.A0G(c26164CVb.A02, 1);
                                            }
                                            c26164CVb.A06 = obj2;
                                            C18P.A17(c1ye3);
                                            if (c26164CVb.A06 == obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.htbirthdaymessagepreprocessor.HTBirthdayMessagePreprocessorImplementation", "preprocess");
                                                throw AnonymousClass001.A0R("feedContent");
                                            }
                                            if (c26164CVb.A05 == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye = c26164CVb.A04;
                                                c1ye.A02("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.htattributionmessagepreprocessor.HTAttributionMessagePreprocessorImplementation");
                                                try {
                                                    try {
                                                        C4H2 c4h23 = c26164CVb.A01;
                                                        if (c4h23 == null || (boolBZU = c4h23.BZU("com.facebook.messaging.highlightstab.xsharelibraries.composer.sender.plugins.preprocessor.HighlightstabXsharelibrariesComposerSenderPreprocessorKillSwitch")) == null) {
                                                            int i5 = C1Y5.A00;
                                                            zA00 = (AbstractC26693Ci1.A00 != i5 || (bool = AbstractC26693Ci1.A01) == null) ? AbstractC26693Ci1.A00(c1ye, atomicIntegerA15, i5) : bool.booleanValue();
                                                        } else {
                                                            zA00 = boolBZU.booleanValue();
                                                        }
                                                        if (zA00) {
                                                            C24750yX.A0G(c26164CVb.A02, 0);
                                                        }
                                                        c26164CVb.A05 = obj2;
                                                        C18P.A17(c1ye);
                                                    } catch (Exception e) {
                                                        c26164CVb.A05 = obj2;
                                                        throw e;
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
                                            if (c26164CVb.A05 != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.highlightstab.xsharelibraries.composer.sender.preprocessor.htattributionmessagepreprocessor.HTAttributionMessagePreprocessorImplementation", "preprocess");
                                                throw AnonymousClass001.A0R("feedContent");
                                            }
                                        } catch (Exception e2) {
                                            c26164CVb.A06 = obj2;
                                            throw e2;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye3.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else if (c26164CVb.A06 == obj2) {
                                }
                                c1ye.A00();
                                HighlightsFeedContent highlightsFeedContent3 = this.A0A;
                                i2 = highlightsFeedContent3.A01;
                                if (i2 == CLU.A0D.value && ThreadKey.A0Y(threadKey) && (memoryViewModelA00 = AbstractC26422CdD.A00(highlightsFeedContent3)) != null) {
                                    str2 = memoryViewModelA00.A0B;
                                    try {
                                        uriA04 = C0C4.A04(str2);
                                        if (uriA04 != null) {
                                            C5VS c5vs = new C5VS();
                                            c5vs.A07(C5VO.A0D);
                                            c5vs.A0G = uriA04;
                                            ThreadKey threadKey2 = memoryViewModelA00.A07;
                                            c5vs.A0I = new MemoryShareMetadata(null, threadKey2 != null ? AbstractC22356AkH.A0k(threadKey2) : null, memoryViewModelA00.A0D, str2, C17700kr.A00, memoryViewModelA00.A05, AbstractC93734aB.A07(memoryViewModelA00.A06));
                                            MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                            builderA0x.add((Object) mediaResourceA0p);
                                            c5qf.A0H(C1C4.A02(builderA0x, message.A18));
                                        }
                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                    }
                                }
                                if (i2 == CLU.A0F.value) {
                                    C186408pw c186408pw = (C186408pw) interfaceC164647mX.B09(C1298169g.A00);
                                    if (c186408pw != null && (interfaceC164647mX2 = (InterfaceC164647mX) c186408pw.A00) != null) {
                                        str = ((AbstractC187088rA) interfaceC164647mX2).A08;
                                    }
                                    return AbstractC93734aB.A0g(c5qf);
                                }
                                str = highlightsFeedContent3.A0O;
                                if (str != null && str.length() != 0) {
                                    C8WK c8wk2 = new C8WK();
                                    c8wk2.A09 = str;
                                    c8wk2.A0B = "";
                                    c8wk2.A03 = C2A9.A0N;
                                    c5qf.A0G = new MessageRepliedTo(c8wk2);
                                }
                                return AbstractC93734aB.A0g(c5qf);
                            } catch (Throwable th2) {
                                th = th2;
                                if (!zA0F) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        } catch (Exception e3) {
                            throw e3;
                        }
                    }
                } catch (Exception e4) {
                    c26164CVb.A07 = C1Y5.A03;
                    throw e4;
                }
            } catch (Throwable th3) {
                th = th3;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th4) {
            c1ye.A00();
            throw th4;
        }
    }

    public static final void A01(FbUserSession fbUserSession, DWs dWs, Message message, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        ListenableFuture listenableFutureA01 = AbstractC27681Czq.A01(message, navigationTrigger, fbUserSession, str);
        C273418w.A0J(dWs.A09, new C28520DcA(5, fbUserSession, dWs, interfaceC164647mX), listenableFutureA01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(FbUserSession fbUserSession, DWs dWs, Message message, InterfaceC164647mX interfaceC164647mX) {
        HighlightsFeedContent highlightsFeedContent;
        Long l;
        Sticker sticker;
        C139276fd c139276fd;
        Uri uriA04;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        C59104TiH c59104TiH;
        String str;
        String str2;
        String str3 = message.A1f;
        if (str3 == null || (l = (highlightsFeedContent = dWs.A0A).A0L) == null) {
            return;
        }
        long jLongValue = l.longValue();
        String str4 = message.A0F().A00;
        String str5 = highlightsFeedContent.A0V;
        ImmutableList immutableList = message.A18;
        if (!AbstractC165607oQ.A1a(immutableList)) {
            z = false;
            MediaResource mediaResource = (MediaResource) immutableList.get(0);
            String str6 = mediaResource.A0y;
            if (C24750yX.areEqual(str6, "image/gif")) {
                C52312Tn c52312Tn = (C52312Tn) AbstractC29061Hl.A06(fbUserSession, 66929);
                String str7 = highlightsFeedContent.A0O;
                if (str4 == null) {
                    str4 = "";
                }
                String strA0e = C18O.A0e();
                String str8 = mediaResource.A10;
                Uri uri = mediaResource.A0G;
                String string = uri.toString();
                String string2 = uri.toString();
                Integer numValueOf = Integer.valueOf(mediaResource.A04);
                Integer numValueOf2 = Integer.valueOf(mediaResource.A00);
                ContentAppAttribution contentAppAttribution = mediaResource.A0J;
                String str9 = null;
                Long lA0g = (contentAppAttribution == null || (str2 = contentAppAttribution.A04) == null) ? null : AbstractC18180ln.A0g(str2);
                if (contentAppAttribution != null) {
                    str9 = contentAppAttribution.A06;
                    str = contentAppAttribution.A09;
                } else {
                    str = null;
                }
                long jA00 = C273418w.A00(dWs.A03);
                interfaceExecutorC879147rARm = C18N.A0P(c52312Tn, 0);
                mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                c59104TiH = new C59104TiH(c52312Tn, mailboxFutureImplA04, numValueOf, numValueOf2, lA0g, str3, str7, str4, str5, strA0e, str8, string, string2, str6, str9, str, jLongValue, jA00);
                if (interfaceExecutorC879147rARm.CtE(c59104TiH)) {
                    mailboxFutureImplA04.cancel(z);
                    return;
                }
                return;
            }
            if (str4 == null) {
                ((C52312Tn) AbstractC29061Hl.A06(fbUserSession, 66929)).A00(jLongValue, str3, C273418w.A00(dWs.A03), highlightsFeedContent.A0O, str4, str5);
                return;
            }
            return;
        }
        if ((interfaceC164647mX instanceof C113935Wc) && (sticker = ((C113935Wc) interfaceC164647mX).A00) != null && ((uriA04 = (c139276fd = (C139276fd) AbstractC272018e.A05(69266)).A04(sticker)) != null || (uriA04 = c139276fd.A0A(sticker)) != null)) {
            C52312Tn c52312Tn2 = (C52312Tn) AbstractC29061Hl.A06(fbUserSession, 66929);
            String str10 = highlightsFeedContent.A0O;
            if (str4 == null) {
                str4 = "";
            }
            String strA0e2 = C18O.A0e();
            String string3 = uriA04.toString();
            String string4 = uriA04.toString();
            Context context = dWs.A00;
            Integer numValueOf3 = Integer.valueOf(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19004c));
            Integer numValueOf4 = Integer.valueOf(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19004c));
            long jA002 = C273418w.A00(dWs.A03);
            z = false;
            interfaceExecutorC879147rARm = c52312Tn2.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            c59104TiH = new C59104TiH(c52312Tn2, mailboxFutureImplA04, numValueOf3, numValueOf4, null, str3, str10, str4, str5, strA0e2, null, string3, string4, "image/png", null, null, jLongValue, jA002);
            if (interfaceExecutorC879147rARm.CtE(c59104TiH)) {
            }
        }
        if (str4 == null) {
        }
    }

    public static final void A03(DWs dWs) {
        InterfaceC30145EAf interfaceC30145EAf = dWs.A0B;
        if (interfaceC30145EAf != null) {
            interfaceC30145EAf.CFK();
        }
        Context context = dWs.A00;
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(context, 66203);
        Activity activity = dWs.A0E;
        if (activity != null) {
            AbstractC22363AkO.A0v(context, activity.findViewById(R.id.content), migColorScheme);
            return;
        }
        try {
            View view = dWs.A0F;
            if (view != null) {
                AbstractC22363AkO.A0v(context, view, migColorScheme);
            }
        } catch (Exception e) {
            C18960nH.A0H("HighlightsTabComposerMessageSender", "Cannot show the send message toast", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(DWs dWs, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) {
        C4LW c49939O4y;
        ListenableFuture listenableFuture;
        String str2;
        String str3;
        String str4;
        String strA00;
        HighlightsFeedContent highlightsFeedContent = dWs.A0A;
        DB4 db4 = DB4.A00;
        CLU clu = CLU.A09;
        int i = 0;
        CLU clu2 = CLU.A05;
        CLU[] cluArr = {clu, clu2, CLU.A0C, CLU.A0B, CLU.A08};
        ArrayList arrayListA0u = AnonymousClass001.A0u(5);
        do {
            AnonymousClass001.A1J(arrayListA0u, cluArr[i].value);
            i++;
        } while (i < 5);
        if (!arrayListA0u.contains(Integer.valueOf(highlightsFeedContent.A01))) {
            A01(dWs.A01, dWs, message, navigationTrigger, interfaceC164647mX, str);
            return;
        }
        if (ThreadKey.A0Y(threadKey)) {
            String strA0Z = AbstractC10760Rg.A0Z("https://www.facebook.com", highlightsFeedContent.A0N);
            List list = highlightsFeedContent.A0g;
            if (list.isEmpty() || ((HighlightsAttachmentContent) list.get(0)).A0I == null) {
                str2 = highlightsFeedContent.A0P;
                if (str2 == null) {
                    str2 = highlightsFeedContent.A0Y;
                }
            } else {
                str2 = ((HighlightsAttachmentContent) list.get(0)).A0I;
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
            }
            if (list.isEmpty()) {
                str3 = highlightsFeedContent.A0f;
                str4 = highlightsFeedContent.A0d;
            } else {
                str3 = ((HighlightsAttachmentContent) list.get(0)).A0D;
                if (str3 == null && (str3 = ((HighlightsAttachmentContent) list.get(0)).A0E) == null) {
                    str3 = highlightsFeedContent.A0f;
                }
                str4 = ((HighlightsAttachmentContent) list.get(0)).A0H;
            }
            String str5 = message.A0F().A00;
            if (str3 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            BSQ bsq = new BSQ(strA0Z, str3, str2, str4, str5, 5);
            C113765Vi c113765ViA00 = dWs.A0C.A00(C2A7.A04(message));
            C27765D3a c27765D3a = (C27765D3a) dWs.A0D.getValue();
            FbUserSession fbUserSession = dWs.A01;
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C51R c51r = navigationTrigger.A01;
            if (c51r != null) {
                C273418w.A0G(dWs.A02);
                strA00 = C152377Au.A00(c51r);
            } else {
                strA00 = null;
            }
            SettableFuture settableFutureA0f = C18N.A0f();
            AbstractC42681u7.A02(null, null, new C36187HIj(fbUserSession, bsq, c113765ViA00, highlightsFeedContent, c27765D3a, threadKey, settableFutureA0f, strA00, null), AbstractC93754aD.A10(), 3);
            c49939O4y = new C28533DcN(bsq, dWs, 15);
            listenableFuture = settableFutureA0f;
        } else {
            FbUserSession fbUserSession2 = dWs.A01;
            CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
            if (cluA00 != null) {
                int i2 = !cluA00.equals(clu2) ? 15 : 14;
                List listEmptyList = Collections.emptyList();
                C24750yX.A0C(listEmptyList);
                List listEmptyList2 = Collections.emptyList();
                C24750yX.A0C(listEmptyList2);
                String str6 = highlightsFeedContent.A0O;
                String str7 = highlightsFeedContent.A0P;
                String strA0Z2 = AbstractC10760Rg.A0Z("https://www.facebook.com", highlightsFeedContent.A0N);
                String str8 = FLY.A0B.shareType;
                String str9 = highlightsFeedContent.A0Y;
                A6P a6p = (A6P) C273418w.A0D(dWs.A07);
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                Share share = new Share(null, null, null, null, null, str7, str8, null, null, str6, strA0Z2, str9, null, null, null, null, null, null, listEmptyList, listEmptyList2);
                C08540Fu c08540FuA0E = C05A.A0E();
                Integer numValueOf = Integer.valueOf(i2);
                C5QF c5qfA04 = A6P.A04(fbUserSession2, threadKey, a6p);
                c5qfA04.A0J(c08540FuA0E);
                c5qfA04.A0S = GF5.A01(share);
                c5qfA04.A02(null);
                c5qfA04.A1Q = numValueOf;
                c5qfA04.A0A(new SecretString((String) null));
                ListenableFuture listenableFutureA01 = AbstractC27681Czq.A01(dWs.A00(AbstractC93734aB.A0g(c5qfA04), threadKey, interfaceC164647mX), navigationTrigger, fbUserSession2, str);
                c49939O4y = new C49939O4y(interfaceC164647mX, message, fbUserSession2, navigationTrigger, dWs, str, 1);
                listenableFuture = listenableFutureA01;
            }
        }
        C273418w.A0J(dWs.A09, c49939O4y, listenableFuture);
    }

    @Override // p000X.InterfaceC30103E8p
    public void CvD(FbUserSession fbUserSession, Message message, ThreadKey threadKey, NavigationTrigger navigationTrigger, InterfaceC164647mX interfaceC164647mX, String str) throws NumberFormatException {
        String strA0g;
        AbstractC93764aE.A13(fbUserSession, interfaceC164647mX, message);
        C18P.A1K(navigationTrigger, str);
        C0M4 c0m4 = this.A09.A00;
        ((Executor) c0m4.get()).execute(new RunnableC28599Dda(this));
        Message messageA00 = A00(message, threadKey, interfaceC164647mX);
        HighlightsFeedContent highlightsFeedContent = this.A0A;
        int i = highlightsFeedContent.A01;
        if (i != CLU.A0D.value || ThreadKey.A0Y(threadKey)) {
            if (i == CLU.A08.value) {
                ((Executor) c0m4.get()).execute(new RunnableC28899Dia(this, messageA00, threadKey, navigationTrigger, interfaceC164647mX, str));
                return;
            } else {
                A04(this, messageA00, threadKey, navigationTrigger, interfaceC164647mX, str);
                return;
            }
        }
        C119675ka c119675ka = (C119675ka) C1C7.A02(null, fbUserSession, 82000);
        long j = Long.parseLong(highlightsFeedContent.A0O);
        ThreadKey threadKey2 = message.A0V;
        if (threadKey2 == null || (strA0g = C18O.A0g(threadKey2)) == null) {
            strA0g = "";
        }
        c119675ka.A00(C18N.A0g(), null, strA0g, message.A0F().A00, message.A1q, this.A0C.A01(C2A7.A04(message)), null, C51R.A5F.f380id, j).addResultCallback(new DT4(3, fbUserSession, interfaceC164647mX, message, this));
    }
}
