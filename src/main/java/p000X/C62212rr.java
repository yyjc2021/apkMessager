package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentInvisible;
import com.facebook.messaging.analytics.ttrc.surface.fragment.event.FragmentVisible;
import com.facebook.messaging.inbox.fragment.plugins.core.markfolderseen.InboxMarkFolderSeenImplementation;
import com.facebook.messaging.nativepagereply.plugins.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation;
import com.facebook.messaging.neue.nux.plugins.survey.inboxlifecycle.InboxLifecycleEndOfNuxSurveyImplementation;
import com.facebook.messaging.notify.plugins.inbox.inboxlifecycle.InboxLifecycleClearNotificationImplementation;
import com.facebook.messaging.periodicdeprecation.plugins.inboxlifecycle.periodicdeprecation.PeriodicDeprecationImplementation;
import com.facebook.messaging.prefetcher.plugins.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher;
import com.facebook.messaging.presence.plugins.inboxperf.inboxlifecyclelistener.InboxLifecyclePerfLoggingImplementation;
import com.facebook.messaging.rtc.meetups.speakeasy.plugins.logging.inboxlifecycle.InboxLifecycleLoggingImplementation;
import com.facebook.messaging.threadwarning.plugins.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible;
import com.facebook.xapp.messaging.events.common.lifecycle.OnVisible;
import com.google.common.base.Preconditions;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62212rr implements InterfaceC878747m {

    /* renamed from: $t */
    public final int f141$t;
    public final Object A00;

    public C62212rr(Object obj, int i) {
        this.f141$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC878747m
    public void C6m() {
        String str;
        C30229EEa c30229EEa;
        switch (this.f141$t) {
            case 0:
                C34871er c34871er = (C34871er) this.A00;
                CallerContext callerContext = C34871er.A1R;
                c34871er.A0c = false;
                C4EB c4eb = c34871er.A0A;
                if (c4eb != null) {
                    c4eb.DGl();
                    return;
                } else {
                    str = "multiSelectToggledReceiver";
                    break;
                }
            case 1:
                C37851kJ c37851kJ = (C37851kJ) this.A00;
                C37891kN c37891kN = c37851kJ.A00;
                if (c37891kN == null) {
                    str = "lifecycleInterface";
                    break;
                } else {
                    C37881kM c37881kM = c37891kN.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c37881kM.A0c;
                    c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onFragmentInvisible");
                    try {
                        try {
                            try {
                                if (C37881kM.A07(c37881kM)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.presence.inboxperf.inboxlifecyclelistener.InboxLifecyclePerfLoggingImplementation", "onFragmentInvisible");
                                    InboxLifecyclePerfLoggingImplementation inboxLifecyclePerfLoggingImplementation = c37881kM.A0D;
                                    FbUserSession fbUserSession = inboxLifecyclePerfLoggingImplementation.A00;
                                    C31941Xh c31941Xh = (C31941Xh) AbstractC29061Hl.A06(fbUserSession, 67406);
                                    synchronized (c31941Xh) {
                                        try {
                                            if (C31941Xh.A00(c31941Xh).isMarkerOn(91358261, true)) {
                                                C31941Xh.A00(c31941Xh).markerAnnotate(91358261, "cancel_reason", "inbox_no_longer_visible");
                                                C31941Xh.A00(c31941Xh).markerEnd(91358261, (short) 4);
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    C31931Xg c31931Xg = (C31931Xg) C273418w.A0D(inboxLifecyclePerfLoggingImplementation.A01);
                                    if (C31931Xg.A00(c31931Xg).isMarkerOn(91361775)) {
                                        C31931Xg.A00(c31931Xg).markerEnd(91361775, (short) 4);
                                    }
                                    ((AnonymousClass214) AbstractC29061Hl.A06(fbUserSession, 66117)).A02("InboxLifecyclePerfLoggingImplementation", "Inbox Active Now Not Visible", C18N.A1Z());
                                    C18P.A18(c1ye);
                                }
                                if (C37881kM.A06(c37881kM)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher", "onFragmentInvisible");
                                    InboxLifecycleMessagesPrefetcher inboxLifecycleMessagesPrefetcher = c37881kM.A0C;
                                    ReqContext reqContextA04 = C03H.A04("InboxLifecycleMessagesPrefetcher", 0);
                                    try {
                                        AtomicBoolean atomicBoolean = ((C21S) ((C21O) AbstractC29061Hl.A06(inboxLifecycleMessagesPrefetcher.A00, 66002)).A06.get()).A06;
                                        if (!atomicBoolean.get()) {
                                            atomicBoolean.set(true);
                                        }
                                        if (reqContextA04 != null) {
                                            reqContextA04.close();
                                        }
                                        C18P.A18(c1ye);
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            C0GM.A00(reqContextA04, th2);
                                            throw th3;
                                        }
                                    }
                                }
                                if (C37881kM.A08(c37881kM)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadwarning.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation", "onFragmentInvisible");
                                    c37881kM.A0F.A00 = false;
                                }
                                if (C37881kM.A03(c37881kM)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation", "onFragmentInvisible");
                                    ((C4EB) C18N.A0q(c37881kM.A07.A04)).DGl();
                                }
                                c1ye.A00();
                                C1ON.A00().Cjl(new FragmentInvisible("inbox"));
                                InterfaceC875945w interfaceC875945w = c37851kJ.A01;
                                if (interfaceC875945w != null) {
                                    interfaceC875945w.Cjl(OnInvisible.A00);
                                    return;
                                } else {
                                    str = "publisher";
                                    break;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                            C18P.A18(c1ye);
                        }
                    } catch (Throwable th4) {
                        c1ye.A00();
                        throw th4;
                    }
                }
            default:
                C34271dg c34271dg = (C34271dg) this.A00;
                if ((c34271dg.mHost != null ? c34271dg.mChildFragmentManager : c34271dg.getChildFragmentManager()).A0a("global_search_fragment_tag") != null) {
                    C34104G5l c34104G5l = c34271dg.A07;
                    if (c34104G5l != null) {
                        c34104G5l.A00 = C273418w.A00(c34104G5l.A04);
                        c34104G5l.A03 = TriState.valueOf(true);
                        c34104G5l.A0A = c34104G5l.A09.A06() ? c34104G5l.A07.A09 : null;
                        return;
                    }
                    return;
                }
                C64492w3 c64492w3 = c34271dg.A09;
                if (c64492w3 != null) {
                    c64492w3.A0K = true;
                    C64492w3.A03(c64492w3);
                    C69573Gj c69573Gj = (C69573Gj) c64492w3.A0I.get();
                    if (c69573Gj == null || !c64492w3.A0L || (c30229EEa = c69573Gj.A00.A06) == null) {
                        return;
                    }
                    C5TV c5tv = c30229EEa.A0A;
                    if (c5tv == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c5tv.A0Q()) {
                        c5tv.A06();
                        return;
                    }
                    return;
                }
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0235 A[Catch: all -> 0x056d, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023b A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0290 A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02cb A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0327 A[Catch: all -> 0x056d, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032b A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0353 A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038f A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03b1 A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03cd A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0496 A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0414 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01db A[Catch: all -> 0x056d, TRY_LEAVE, TryCatch #8 {all -> 0x056d, blocks: (B:58:0x0129, B:60:0x012f, B:83:0x01d3, B:231:0x04f3, B:281:0x0555, B:282:0x0558, B:84:0x01d6, B:86:0x01db, B:106:0x0232, B:243:0x050a, B:107:0x0235, B:109:0x023b, B:115:0x0287, B:278:0x054a, B:116:0x028a, B:118:0x0290, B:125:0x02c4, B:126:0x02c7, B:128:0x02cb, B:149:0x0324, B:260:0x0526, B:150:0x0327, B:152:0x032b, B:154:0x034a, B:155:0x034d, B:157:0x0353, B:162:0x0386, B:163:0x0389, B:165:0x038f, B:169:0x03a8, B:170:0x03ab, B:172:0x03b1, B:174:0x03c4, B:175:0x03c7, B:177:0x03cd, B:183:0x040d, B:184:0x0410, B:186:0x0414, B:209:0x048f, B:272:0x053b, B:210:0x0492, B:212:0x0496, B:218:0x04dc, B:129:0x02d5, B:131:0x02dd, B:147:0x0315, B:148:0x0322, B:132:0x02e2, B:134:0x02e8, B:136:0x02ec, B:137:0x02f1, B:143:0x030a, B:140:0x02f7, B:142:0x0307, B:254:0x051d, B:255:0x0520, B:257:0x0522, B:258:0x0524, B:110:0x0243, B:112:0x0265, B:114:0x0273, B:276:0x0548, B:119:0x0298, B:124:0x02c1, B:249:0x0516, B:250:0x0519, B:153:0x0333, B:158:0x035b, B:160:0x0371, B:161:0x0374, B:166:0x0397, B:168:0x039d, B:173:0x03b9, B:178:0x03d5, B:180:0x03f0, B:182:0x03fe, B:213:0x049e, B:215:0x04b0, B:216:0x04c0, B:217:0x04c4, B:87:0x01e5, B:89:0x01ed, B:103:0x0222, B:105:0x0230, B:104:0x022e, B:90:0x01f2, B:92:0x01f8, B:94:0x01fc, B:95:0x0201, B:101:0x021a, B:98:0x0207, B:100:0x0217, B:237:0x04ff, B:238:0x0502, B:240:0x0504, B:241:0x0508, B:61:0x0137, B:62:0x0146, B:64:0x014b, B:65:0x014c, B:67:0x0161, B:70:0x0180, B:72:0x01ad, B:73:0x01b3, B:76:0x01bb, B:79:0x01c1, B:227:0x04ef, B:71:0x0198, B:229:0x04f1, B:187:0x041e, B:189:0x0426, B:205:0x0467, B:207:0x0484, B:208:0x048d, B:190:0x042b, B:192:0x0431, B:194:0x0435, B:195:0x043a, B:201:0x045c, B:198:0x0440, B:200:0x0459, B:266:0x0532, B:267:0x0535, B:269:0x0537, B:270:0x0539), top: B:300:0x0129, inners: #2, #3, #4, #10, #17 }] */
    @Override // p000X.InterfaceC878747m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C6q() throws Throwable {
        long j;
        boolean zA1P;
        String str;
        int i;
        Object obj;
        Object obj2;
        boolean zA0F;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        InterfaceC875945w interfaceC875945w;
        String str2;
        boolean zBooleanValue2;
        Boolean bool2;
        Object obj4;
        boolean zBooleanValue3;
        Boolean bool3;
        Object obj5;
        CharSequence charSequence;
        switch (this.f141$t) {
            case 0:
                C34871er c34871er = (C34871er) this.A00;
                CallerContext callerContext = C34871er.A1R;
                ((InputMethodManager) C273418w.A0D(c34871er.A12)).hideSoftInputFromWindow(C34871er.A04(c34871er).getWindowToken(), 0);
                C4EB c4eb = c34871er.A0A;
                if (c4eb != null) {
                    c4eb.Cm1();
                    return;
                } else {
                    str2 = "multiSelectToggledReceiver";
                    break;
                }
            case 1:
                C37851kJ c37851kJ = (C37851kJ) this.A00;
                C37891kN c37891kN = c37851kJ.A00;
                if (c37891kN != null) {
                    C37881kM c37881kM = c37891kN.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c37881kM.A0c;
                    c1ye.A05("messaging.inbox.fragment.lifecycle.FragmentLifecycleInterfaceSpec", "onFragmentVisible");
                    try {
                        if (C37881kM.A07(c37881kM)) {
                            try {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.presence.inboxperf.inboxlifecyclelistener.InboxLifecyclePerfLoggingImplementation", "onFragmentVisible");
                                try {
                                    InboxLifecyclePerfLoggingImplementation inboxLifecyclePerfLoggingImplementation = c37881kM.A0D;
                                    FbUserSession fbUserSession = inboxLifecyclePerfLoggingImplementation.A00;
                                    C31941Xh c31941Xh = (C31941Xh) AbstractC29061Hl.A06(fbUserSession, 67406);
                                    synchronized (c31941Xh) {
                                        try {
                                            c31941Xh.A06("inbox_visible", -1);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    C31931Xg c31931Xg = (C31931Xg) C273418w.A0D(inboxLifecyclePerfLoggingImplementation.A01);
                                    if (C31931Xg.A00(c31931Xg).isMarkerOn(91361775)) {
                                        C31931Xg.A00(c31931Xg).markerPoint(91361775, "inbox_visible");
                                        QuickPerformanceLogger quickPerformanceLoggerA00 = C31931Xg.A00(c31931Xg);
                                        C0M4 c0m4 = c31931Xg.A01.A00;
                                        if (((StartupStateMachine) c0m4.get()).A03()) {
                                            str = "cold_start";
                                        } else {
                                            StartupStateMachine startupStateMachine = (StartupStateMachine) c0m4.get();
                                            synchronized (startupStateMachine) {
                                                try {
                                                    zA1P = AnonymousClass001.A1P(startupStateMachine.A01, 3);
                                                } catch (Throwable th2) {
                                                    throw th2;
                                                }
                                            }
                                            str = zA1P ? "hot_start" : ((StartupStateMachine) c0m4.get()).A05() ? "warm_start" : "lukewarm_start";
                                        }
                                        quickPerformanceLoggerA00.markerAnnotate(91361775, "start_type", str);
                                        C31931Xg.A00(c31931Xg).markerAnnotate(91361775, "presence_setting", ((C31951Xi) C273418w.A0D(c31931Xg.A00)).A07());
                                    }
                                    ((AnonymousClass214) AbstractC29061Hl.A06(fbUserSession, 66117)).A02("InboxLifecyclePerfLoggingImplementation", "Inbox Active Now Visible", C18N.A1Z());
                                    C18P.A18(c1ye);
                                    if (c37881kM.A0M != null) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A02("messaging.neue.nux.survey.inboxlifecycle.InboxLifecycleEndOfNuxSurveyImplementation");
                                        try {
                                            try {
                                                Boolean boolBZU = c37881kM.A0b.BZU("com.facebook.messaging.neue.nux.plugins.survey.NeueNuxSurveyKillSwitch");
                                                if (boolBZU != null) {
                                                    zBooleanValue3 = boolBZU.booleanValue();
                                                } else {
                                                    int i2 = C1Y5.A00;
                                                    int i3 = C21I.A00;
                                                    if (i3 != i2 || (bool3 = C21I.A01) == null) {
                                                        if (C21I.A01 == null || i3 != i2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A03("messaging.neue.nux.survey.NeueNuxSurveyKillSwitch");
                                                            try {
                                                                try {
                                                                    C21I.A01 = true;
                                                                    C21I.A00 = i2;
                                                                } finally {
                                                                }
                                                            } catch (Exception e) {
                                                                throw e;
                                                            }
                                                        }
                                                        zBooleanValue3 = C21I.A01.booleanValue();
                                                    } else {
                                                        zBooleanValue3 = bool3.booleanValue();
                                                    }
                                                }
                                                if (zBooleanValue3) {
                                                    c37881kM.A08 = new InboxLifecycleEndOfNuxSurveyImplementation(c37881kM.A0a);
                                                    obj5 = C1Y5.A02;
                                                } else {
                                                    obj5 = C1Y5.A03;
                                                }
                                                c37881kM.A0M = obj5;
                                                C18P.A17(c1ye);
                                                obj = c37881kM.A0M;
                                                obj2 = C1Y5.A03;
                                            } catch (Exception e2) {
                                                c37881kM.A0M = C1Y5.A03;
                                                throw e2;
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
                                        try {
                                            if (obj != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.neue.nux.survey.inboxlifecycle.InboxLifecycleEndOfNuxSurveyImplementation", "onFragmentVisible");
                                                try {
                                                    InboxLifecycleEndOfNuxSurveyImplementation inboxLifecycleEndOfNuxSurveyImplementation = c37881kM.A08;
                                                    Context context = c37881kM.A0Y;
                                                    C24750yX.A0G(context, 0);
                                                    C0M4 c0m42 = inboxLifecycleEndOfNuxSurveyImplementation.A00.A00;
                                                    C21K c21k = (C21K) c0m42.get();
                                                    if (((C30391Nn) C273418w.A0D(c21k.A01)).A03(C0RG.A00)) {
                                                        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c21k.A00);
                                                        C28061Ce c28061Ce = C1DM.A7R;
                                                        if (fbSharedPreferencesA0B.Ac7(c28061Ce, false)) {
                                                            C21K c21k2 = (C21K) c0m42.get();
                                                            C18P.A14(c21k2.A00.A00, c28061Ce, false);
                                                            c21k2.A02.A04(context, "831403647209504");
                                                        }
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Exception e3) {
                                                    throw e3;
                                                }
                                            }
                                            if (C37881kM.A06(c37881kM)) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.prefetcher.messagesprefetcher.inboxlifecycle.InboxLifecycleMessagesPrefetcher", "onFragmentVisible");
                                                InboxLifecycleMessagesPrefetcher inboxLifecycleMessagesPrefetcher = c37881kM.A0C;
                                                ReqContext reqContextA04 = C03H.A04("InboxLifecycleMessagesPrefetcher", 0);
                                                try {
                                                    AtomicBoolean atomicBoolean = ((C21S) ((C21O) AbstractC29061Hl.A06(inboxLifecycleMessagesPrefetcher.A00, 66002)).A06.get()).A06;
                                                    if (atomicBoolean.get()) {
                                                        atomicBoolean.set(false);
                                                    }
                                                    if (reqContextA04 != null) {
                                                        reqContextA04.close();
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Throwable th4) {
                                                    try {
                                                        throw th4;
                                                    } catch (Throwable th5) {
                                                        C0GM.A00(reqContextA04, th4);
                                                        throw th5;
                                                    }
                                                }
                                            }
                                            if (c37881kM.A0O != null) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A02("messaging.rtc.meetups.speakeasy.logging.inboxlifecycle.InboxLifecycleLoggingImplementation");
                                                try {
                                                    try {
                                                        Boolean boolBZU2 = c37881kM.A0b.BZU("com.facebook.messaging.rtc.meetups.speakeasy.plugins.logging.RtcMeetupsSpeakeasyLoggingKillSwitch");
                                                        if (boolBZU2 != null) {
                                                            zBooleanValue2 = boolBZU2.booleanValue();
                                                        } else {
                                                            int i4 = C1Y5.A00;
                                                            int i5 = C21T.A00;
                                                            if (i5 != i4 || (bool2 = C21T.A01) == null) {
                                                                if (C21T.A01 == null || i5 != i4) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A03("messaging.rtc.meetups.speakeasy.logging.RtcMeetupsSpeakeasyLoggingKillSwitch");
                                                                    try {
                                                                        try {
                                                                            C21T.A01 = true;
                                                                            C21T.A00 = i4;
                                                                        } finally {
                                                                        }
                                                                    } catch (Exception e4) {
                                                                        throw e4;
                                                                    }
                                                                }
                                                                zBooleanValue2 = C21T.A01.booleanValue();
                                                            } else {
                                                                zBooleanValue2 = bool2.booleanValue();
                                                            }
                                                        }
                                                        if (zBooleanValue2) {
                                                            c37881kM.A0E = new InboxLifecycleLoggingImplementation(c37881kM.A0a, c37881kM.A0Y);
                                                            obj4 = C1Y5.A02;
                                                        } else {
                                                            obj4 = obj2;
                                                        }
                                                        c37881kM.A0O = obj4;
                                                        C18P.A17(c1ye);
                                                        if (c37881kM.A0O != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.rtc.meetups.speakeasy.logging.inboxlifecycle.InboxLifecycleLoggingImplementation", "onFragmentVisible");
                                                            C21V c21v = (C21V) AbstractC29061Hl.A06(c37881kM.A0E.A00, 67154);
                                                            c21v.A00.clear();
                                                            C273418w.A0G(c21v.A01);
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (C37881kM.A05(c37881kM)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.notify.inbox.inboxlifecycle.InboxLifecycleClearNotificationImplementation", "onFragmentVisible");
                                                            InboxLifecycleClearNotificationImplementation inboxLifecycleClearNotificationImplementation = c37881kM.A0A;
                                                            final C21Z c21z = (C21Z) C273418w.A0D(inboxLifecycleClearNotificationImplementation.A01);
                                                            final FbUserSession fbUserSession2 = inboxLifecycleClearNotificationImplementation.A00;
                                                            Runnable runnable = new Runnable() { // from class: X.21a
                                                                public static final String __redex_internal_original_name = "ClearAllNotificationsHelper$scheduleClearAllNotifications$clearAllNotificationsRunnable$1";

                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    C21Z c21z2 = c21z;
                                                                    ((C45E) AbstractC272018e.A08(null, c21z2.A01.A00.A00, 66317)).AFJ(fbUserSession2, "InboxFragmentOnVisible");
                                                                    c21z2.A00 = null;
                                                                }
                                                            };
                                                            ScheduledFuture scheduledFuture = c21z.A00;
                                                            if (scheduledFuture != null) {
                                                                scheduledFuture.cancel(false);
                                                            }
                                                            c21z.A00 = ((ScheduledExecutorService) C273418w.A0D(c21z.A02)).schedule(runnable, 3L, TimeUnit.SECONDS);
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (C37881kM.A02(c37881kM)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.inbox.fragment.core.markfolderseen.InboxMarkFolderSeenImplementation", "onFragmentVisible");
                                                            InboxMarkFolderSeenImplementation inboxMarkFolderSeenImplementation = c37881kM.A03;
                                                            EnumC28011By enumC28011By = inboxMarkFolderSeenImplementation.A00;
                                                            if (enumC28011By != null) {
                                                                ((AnonymousClass651) C273418w.A0D(inboxMarkFolderSeenImplementation.A01)).A00(enumC28011By);
                                                            }
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (C37881kM.A08(c37881kM)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.threadwarning.core.inboxlifecycle.ThreadWarningInboxLifecycleImplementation", "onFragmentVisible");
                                                            ThreadWarningInboxLifecycleImplementation threadWarningInboxLifecycleImplementation = c37881kM.A0F;
                                                            threadWarningInboxLifecycleImplementation.A00 = true;
                                                            ThreadWarningInboxLifecycleImplementation.A00(threadWarningInboxLifecycleImplementation.A01, threadWarningInboxLifecycleImplementation.A02, threadWarningInboxLifecycleImplementation);
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (C37881kM.A03(c37881kM)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.nativepagereply.filters.inboxlifecycle.InboxFilterStatusBroadcastListenerImplementation", "onFragmentVisible");
                                                            InboxFilterStatusBroadcastListenerImplementation inboxFilterStatusBroadcastListenerImplementation = c37881kM.A07;
                                                            ((C4EB) C18N.A0q(inboxFilterStatusBroadcastListenerImplementation.A04)).Cm1();
                                                            if (((C35331fn) C273418w.A0D(inboxFilterStatusBroadcastListenerImplementation.A02)).A01() || ((C35331fn) C273418w.A0D(inboxFilterStatusBroadcastListenerImplementation.A02)).A00 == EnumC28201Db.A02) {
                                                                inboxFilterStatusBroadcastListenerImplementation.A03.AEV(((C35331fn) C273418w.A0D(inboxFilterStatusBroadcastListenerImplementation.A02)).A00);
                                                            }
                                                            C18P.A18(c1ye);
                                                        }
                                                        if (c37881kM.A0N == null) {
                                                            try {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A02("messaging.periodicdeprecation.inboxlifecycle.periodicdeprecation.PeriodicDeprecationImplementation");
                                                                try {
                                                                    Boolean boolBZU3 = c37881kM.A0b.BZU("com.facebook.messaging.periodicdeprecation.plugins.inboxlifecycle.PeriodicdeprecationInboxlifecycleKillSwitch");
                                                                    if (boolBZU3 != null) {
                                                                        zBooleanValue = boolBZU3.booleanValue();
                                                                    } else {
                                                                        int i6 = C1Y5.A00;
                                                                        int i7 = C21f.A00;
                                                                        if (i7 != i6 || (bool = C21f.A01) == null) {
                                                                            if (C21f.A01 == null || i7 != i6) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A03("messaging.periodicdeprecation.inboxlifecycle.PeriodicdeprecationInboxlifecycleKillSwitch");
                                                                                try {
                                                                                    try {
                                                                                        C21f.A01 = C18P.A0b(C1CO.A08(), 36318415253682011L);
                                                                                        C21f.A00 = i6;
                                                                                    } finally {
                                                                                    }
                                                                                } catch (Exception e5) {
                                                                                    throw e5;
                                                                                }
                                                                            }
                                                                            zBooleanValue = C21f.A01.booleanValue();
                                                                        } else {
                                                                            zBooleanValue = bool.booleanValue();
                                                                        }
                                                                    }
                                                                    if (zBooleanValue) {
                                                                        Context context2 = c37881kM.A0Y;
                                                                        FbUserSession fbUserSession3 = c37881kM.A0a;
                                                                        C24750yX.A0G(context2, 0);
                                                                        C24750yX.A0G(fbUserSession3, 1);
                                                                        if (((AnonymousClass255) AbstractC272018e.A08(context2, null, 67057)).A02(C0RG.A0j)) {
                                                                            c37881kM.A0B = new PeriodicDeprecationImplementation(fbUserSession3, context2);
                                                                            obj3 = C1Y5.A02;
                                                                        } else {
                                                                            obj3 = obj2;
                                                                        }
                                                                        c37881kM.A0N = obj3;
                                                                        C18P.A17(c1ye);
                                                                    }
                                                                } catch (Exception e6) {
                                                                    c37881kM.A0N = obj2;
                                                                    throw e6;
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
                                                        if (c37881kM.A0N != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.periodicdeprecation.inboxlifecycle.periodicdeprecation.PeriodicDeprecationImplementation", "onFragmentVisible");
                                                            PeriodicDeprecationImplementation periodicDeprecationImplementation = c37881kM.A0B;
                                                            if (((AnonymousClass255) C273418w.A0D(periodicDeprecationImplementation.A02)).A02(C0RG.A0Y)) {
                                                                String strA00 = AbstractC76793hO.A00(470);
                                                                C06I c06i = (C06I) C272118f.A01(3);
                                                                Uri uriA04 = null;
                                                                try {
                                                                    uriA04 = C0C4.A04(strA00);
                                                                } catch (SecurityException | UnsupportedOperationException unused) {
                                                                }
                                                                Intent flags = new Intent("android.intent.action.VIEW", uriA04).setFlags(268468224);
                                                                C24750yX.A0C(flags);
                                                                c06i.A06().A0B(periodicDeprecationImplementation.A00, flags);
                                                            }
                                                            C18P.A18(c1ye);
                                                        }
                                                        c1ye.A00();
                                                        interfaceC875945w = c37851kJ.A01;
                                                        if (interfaceC875945w == null) {
                                                            interfaceC875945w.Cjl(OnVisible.A00);
                                                            C1ON.A00().Cjl(new FragmentVisible("inbox"));
                                                            return;
                                                        } else {
                                                            str2 = "publisher";
                                                            break;
                                                        }
                                                    } catch (Exception e7) {
                                                        c37881kM.A0O = obj2;
                                                        throw e7;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } else {
                                                if (c37881kM.A0O != obj2) {
                                                }
                                                if (C37881kM.A05(c37881kM)) {
                                                }
                                                if (C37881kM.A02(c37881kM)) {
                                                }
                                                if (C37881kM.A08(c37881kM)) {
                                                }
                                                if (C37881kM.A03(c37881kM)) {
                                                }
                                                if (c37881kM.A0N == null) {
                                                }
                                                if (c37881kM.A0N != obj2) {
                                                }
                                                c1ye.A00();
                                                interfaceC875945w = c37851kJ.A01;
                                                if (interfaceC875945w == null) {
                                                }
                                            }
                                        } finally {
                                            th = th;
                                            if (!zA0F) {
                                            }
                                            i = 820237276;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } else {
                                        obj = c37881kM.A0M;
                                        obj2 = C1Y5.A03;
                                        if (obj != obj2) {
                                        }
                                        if (C37881kM.A06(c37881kM)) {
                                        }
                                        if (c37881kM.A0O != null) {
                                        }
                                    }
                                } catch (Exception e8) {
                                    throw e8;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                i = 820237276;
                                C0CT.A00(j, i);
                                throw th;
                            }
                        } else if (c37881kM.A0M != null) {
                        }
                        C0CT.A00(j, i);
                        throw th;
                    } catch (Throwable th8) {
                        c1ye.A00();
                        throw th8;
                    }
                }
                str2 = "lifecycleInterface";
                break;
            default:
                C34271dg c34271dg = (C34271dg) this.A00;
                if ((c34271dg.mHost != null ? c34271dg.mChildFragmentManager : c34271dg.getChildFragmentManager()).A0a("global_search_fragment_tag") == null) {
                    C64492w3 c64492w3 = c34271dg.A09;
                    if (c64492w3 != null) {
                        c64492w3.A0K = false;
                        C64492w3.A04(c64492w3);
                        return;
                    }
                    return;
                }
                C34104G5l c34104G5l = c34271dg.A07;
                if (c34104G5l != null) {
                    TriState triState = c34104G5l.A03;
                    if (triState.isSet()) {
                        if (triState == TriState.YES) {
                            TriState triStateValueOf = TriState.valueOf(((C5TV) AbstractC29061Hl.A06(c34104G5l.A02, 49281)).A0Q());
                            if (!triStateValueOf.isSet() ? !(C273418w.A00(c34104G5l.A04) - c34104G5l.A00 > 10000 || (charSequence = c34104G5l.A0A) == null || AbstractC18130li.A0Q(charSequence)) : triStateValueOf.asBoolean()) {
                                C43961wV c43961wV = c34104G5l.A09;
                                if (c43961wV.A06()) {
                                    C41703Jm6 c41703Jm6 = c34104G5l.A07;
                                    FbUserSession fbUserSession4 = c34104G5l.A02;
                                    C24750yX.A0G(fbUserSession4, 0);
                                    C41703Jm6.A00(fbUserSession4, c41703Jm6);
                                }
                                c43961wV.A03();
                                C30599EVn c30599EVn = c34104G5l.A08.A00;
                                if (c30599EVn.A0A == EnumC32441FKi.A03 && c30599EVn.A0E != null) {
                                    C30599EVn.A04(c30599EVn, c30599EVn.A0G);
                                }
                                C0M4 c0m43 = c30599EVn.A03;
                                Preconditions.checkNotNull(c0m43);
                                if (!((C5TV) c0m43.get()).A0Q()) {
                                    C0M4 c0m44 = c30599EVn.A03;
                                    Preconditions.checkNotNull(c0m44);
                                    if (((C5TV) c0m44.get()).A0R()) {
                                        C30599EVn.A04(c30599EVn, c30599EVn.A0G);
                                        C0M4 c0m45 = c30599EVn.A03;
                                        Preconditions.checkNotNull(c0m45);
                                        ((C5TV) c0m45.get()).A0F(null, null);
                                    }
                                    C30599EVn.A05(c30599EVn, "", true);
                                }
                            } else {
                                C34104G5l.A00(c34104G5l);
                            }
                        }
                        c34104G5l.A0A = null;
                        c34104G5l.A03 = TriState.UNSET;
                        return;
                    }
                    return;
                }
                return;
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
