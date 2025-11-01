package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.msys.core.MsysFetchThreadOperation;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeoutException;

/* renamed from: X.22g */
/* loaded from: classes2.dex */
public final class C463822g {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;

    public C463822g(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 100890);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 100889);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 100916);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 100115);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 16581);
        this.A0D = C273318u.A00(67523);
        this.A0E = AbstractC29061Hl.A02(fbUserSession, 100891);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 132652);
        this.A09 = C273318u.A00(66038);
        this.A0A = C273518x.A00(100097);
        this.A04 = C273518x.A00(32873);
        this.A0C = C273518x.A00(68201);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 65603);
        this.A01 = C273518x.A00(67762);
        this.A0B = C273318u.A00(83241);
    }

    public static final GTG A00(C463822g c463822g) {
        return (GTG) C273418w.A0D(c463822g.A0E);
    }

    public static final GQY A01(C463822g c463822g) {
        return (GQY) C273418w.A0D(c463822g.A0F);
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0112 A[Catch: all -> 0x02eb, TryCatch #1 {all -> 0x02eb, blocks: (B:168:0x0046, B:171:0x0053, B:173:0x005e, B:175:0x0064, B:176:0x0079, B:178:0x0084, B:180:0x008a, B:194:0x00cf, B:196:0x00d3, B:198:0x00e1, B:200:0x00e7, B:202:0x0102, B:204:0x0112, B:206:0x012a, B:208:0x012e, B:209:0x0132, B:211:0x015d, B:212:0x0167, B:214:0x01a1, B:216:0x01a5, B:218:0x01ab, B:220:0x01af, B:222:0x01b3, B:224:0x01b7, B:226:0x01bf, B:227:0x01c9, B:229:0x01cd, B:231:0x01d1, B:233:0x01d7, B:235:0x01dd, B:237:0x01e4, B:283:0x02e6, B:284:0x02ea, B:281:0x02da, B:238:0x01eb, B:239:0x021a, B:240:0x0229, B:241:0x0236, B:282:0x02df, B:242:0x023a, B:246:0x0244, B:249:0x024e, B:251:0x0252, B:253:0x025a, B:255:0x0260, B:257:0x0268, B:259:0x0274, B:262:0x0282, B:264:0x0286, B:266:0x028a, B:268:0x0292, B:269:0x02a9, B:271:0x02af, B:272:0x02b5, B:274:0x02bb, B:276:0x02cc, B:193:0x00c4, B:183:0x0091, B:185:0x0097, B:187:0x009d, B:189:0x00a3, B:191:0x00a9, B:192:0x00b5), top: B:292:0x0046, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x012a A[Catch: all -> 0x02eb, TryCatch #1 {all -> 0x02eb, blocks: (B:168:0x0046, B:171:0x0053, B:173:0x005e, B:175:0x0064, B:176:0x0079, B:178:0x0084, B:180:0x008a, B:194:0x00cf, B:196:0x00d3, B:198:0x00e1, B:200:0x00e7, B:202:0x0102, B:204:0x0112, B:206:0x012a, B:208:0x012e, B:209:0x0132, B:211:0x015d, B:212:0x0167, B:214:0x01a1, B:216:0x01a5, B:218:0x01ab, B:220:0x01af, B:222:0x01b3, B:224:0x01b7, B:226:0x01bf, B:227:0x01c9, B:229:0x01cd, B:231:0x01d1, B:233:0x01d7, B:235:0x01dd, B:237:0x01e4, B:283:0x02e6, B:284:0x02ea, B:281:0x02da, B:238:0x01eb, B:239:0x021a, B:240:0x0229, B:241:0x0236, B:282:0x02df, B:242:0x023a, B:246:0x0244, B:249:0x024e, B:251:0x0252, B:253:0x025a, B:255:0x0260, B:257:0x0268, B:259:0x0274, B:262:0x0282, B:264:0x0286, B:266:0x028a, B:268:0x0292, B:269:0x02a9, B:271:0x02af, B:272:0x02b5, B:274:0x02bb, B:276:0x02cc, B:193:0x00c4, B:183:0x0091, B:185:0x0097, B:187:0x009d, B:189:0x00a3, B:191:0x00a9, B:192:0x00b5), top: B:292:0x0046, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x02df A[Catch: all -> 0x02eb, TryCatch #1 {all -> 0x02eb, blocks: (B:168:0x0046, B:171:0x0053, B:173:0x005e, B:175:0x0064, B:176:0x0079, B:178:0x0084, B:180:0x008a, B:194:0x00cf, B:196:0x00d3, B:198:0x00e1, B:200:0x00e7, B:202:0x0102, B:204:0x0112, B:206:0x012a, B:208:0x012e, B:209:0x0132, B:211:0x015d, B:212:0x0167, B:214:0x01a1, B:216:0x01a5, B:218:0x01ab, B:220:0x01af, B:222:0x01b3, B:224:0x01b7, B:226:0x01bf, B:227:0x01c9, B:229:0x01cd, B:231:0x01d1, B:233:0x01d7, B:235:0x01dd, B:237:0x01e4, B:283:0x02e6, B:284:0x02ea, B:281:0x02da, B:238:0x01eb, B:239:0x021a, B:240:0x0229, B:241:0x0236, B:282:0x02df, B:242:0x023a, B:246:0x0244, B:249:0x024e, B:251:0x0252, B:253:0x025a, B:255:0x0260, B:257:0x0268, B:259:0x0274, B:262:0x0282, B:264:0x0286, B:266:0x028a, B:268:0x0292, B:269:0x02a9, B:271:0x02af, B:272:0x02b5, B:274:0x02bb, B:276:0x02cc, B:193:0x00c4, B:183:0x0091, B:185:0x0097, B:187:0x009d, B:189:0x00a3, B:191:0x00a9, B:192:0x00b5), top: B:292:0x0046, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SettableFuture A02(InterfaceC114275Yq interfaceC114275Yq, Message message, FT8 ft8, C51R c51r, boolean z, boolean z2) {
        ImmutableMap immutableMap;
        Object obj;
        Bundle bundle;
        String strA00;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        SentShareAttachment sentShareAttachment;
        SendTamXMAMessageParams sendTamXMAMessageParams2;
        String str;
        String str2;
        C24750yX.A0G(message, 0);
        C24750yX.A0G(c51r, 3);
        ThreadKey threadKey = message.A0V;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        MsysFetchThreadOperation msysFetchThreadOperationA01 = ((C30401Np) this.A06.A00.get()).A01(threadKey);
        if (msysFetchThreadOperationA01 != null && !ThreadKey.A0r(threadKey) && message.A04() == C2A9.A0M) {
            synchronized (msysFetchThreadOperationA01.A09) {
                msysFetchThreadOperationA01.A0A.add(0, message);
            }
        }
        C02M.A05("MsysMutationService.sendMessageInternal", 1013265363);
        try {
            String str3 = message.A1r;
            ImmutableList immutableList = message.A18;
            int i = C0DB.A00(immutableList) ? 4 : 1;
            long jIntValue = C5QO.A00(threadKey).intValue();
            if (str3 != null && str3.length() != 0) {
                ((C105094wT) C273418w.A0D(this.A09)).A06(str3, C24750yX.A07(Long.valueOf(jIntValue)), i, 2204);
            }
            if (threadKey.A15()) {
                String str4 = message.A1q;
                long j = 0;
                if (str4 != null) {
                    try {
                        j = Long.parseLong(str4);
                    } catch (NumberFormatException e) {
                        AbstractC19000nL.A04("MsysMutationService", "Failed to parse offline threading ID", e);
                    }
                }
                ThreadKey threadKey2 = message.A0T;
                if (threadKey2 == null || !(((C41201r9) C273418w.A0D(this.A0A)).A07(threadKey2) || threadKey2.A16())) {
                    if ((ft8 == null || !C18O.A1Y(ft8.A00, true)) && (immutableMap = message.A1B) != null && immutableMap.containsKey("intent_model") && (obj = immutableMap.get("intent_model")) != null && ((obj.equals("FORWARD_SHARE") || obj.equals(ECE.A00(286)) || obj.equals(ECE.A00(241))) && threadKey2 != null)) {
                        SentShareAttachment sentShareAttachment2 = message.A0S;
                        if (sentShareAttachment2 == null || (bundle = sentShareAttachment2.A00) == null || bundle.getString("sdk_xma_data_class_sender_copy_signature_validation_params") == null) {
                            if (ThreadKey.A0r(threadKey2)) {
                                C273418w.A0G(this.A0D);
                            } else if ((!ThreadKey.A0Z(threadKey2) || !C18N.A1X(C273418w.A09(this.A01), 36321052386936027L)) && !ThreadKey.A0Y(threadKey2)) {
                                this.A0B.A00.get();
                                PlatformLogger.platformEventStructuredLoggerAddPointForE2EEMedia(j, 0, "forward_no_sdk");
                                C5QX c5qx = (C5QX) this.A05.A00.get();
                                if (!z) {
                                    throw AnonymousClass001.A0q("Resending message not supported");
                                }
                                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                C24750yX.A0C(contextA00);
                                C03b c03bA01 = AnonymousClass016.A01(new C186688qS(17, contextA00, c5qx));
                                C03b c03bA012 = AnonymousClass016.A01(new C186688qS(18, contextA00, c5qx));
                                C273418w c273418wA01 = C273318u.A01(contextA00, 100888);
                                C273418w c273418wA00 = C273518x.A00(49288);
                                if (c51r == C51R.A9L) {
                                    strA00 = (String) message.A1B.get(TraceFieldType.ContentType);
                                } else {
                                    c5qx.A01.A00.get();
                                    strA00 = C152377Au.A00(c51r);
                                }
                                User user = (User) AbstractC272018e.A05(66265);
                                String str5 = user.A17;
                                C24750yX.A0C(str5);
                                List listSingletonList = Collections.singletonList(Long.valueOf(Long.parseLong(str5)));
                                C24750yX.A0C(listSingletonList);
                                ArrayList arrayList = new ArrayList(listSingletonList);
                                List listSingletonList2 = Collections.singletonList(user.A0a.A00());
                                C24750yX.A0C(listSingletonList2);
                                ArrayList arrayList2 = new ArrayList(listSingletonList2);
                                if (C2A7.A0r(message) && (sentShareAttachment = message.A0S) != null && sentShareAttachment.A01 == FLS.A03 && (sendTamXMAMessageParams2 = sentShareAttachment.A04) != null && (str = sendTamXMAMessageParams2.A07) != null && (str2 = sendTamXMAMessageParams2.A08) != null && AbstractC18180ln.A0h(str2, 10) != null) {
                                    arrayList2.add(str);
                                    arrayList.add(C18O.A0c(str2));
                                }
                                SentShareAttachment sentShareAttachment3 = message.A0S;
                                if (sentShareAttachment3 != null && (sendTamXMAMessageParams = sentShareAttachment3.A04) != null && sendTamXMAMessageParams.A00 == 2016) {
                                    String str6 = sendTamXMAMessageParams.A07;
                                    if (str6 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    arrayList2.add(str6);
                                    String str7 = sendTamXMAMessageParams.A08;
                                    if (str7 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    arrayList.add(C18O.A0c(str7));
                                }
                                ((C37771kB) c5qx.A08.A00.get()).A06(new C30274EGc(contextA00, c273418wA01, c273418wA00, interfaceC114275Yq, message, c5qx, ft8, C1CO.A08(), (C35791gc) AbstractC272018e.A05(68418), user, c51r, strA00, c03bA012, c03bA01), arrayList, arrayList2);
                            }
                        }
                        C273418w.A0G(this.A0B);
                        PlatformLogger.platformEventStructuredLoggerAddPointForE2EEMedia(j, 0, "forward_over_sdk");
                        ((GBP) C273418w.A0D(this.A07)).A01(message, c51r);
                    }
                } else if (!C18N.A1X((C4A5) C273418w.A0D(((C31351Sk) C273418w.A0D(this.A0C)).A00), 2378184620848979243L)) {
                    if (!immutableList.isEmpty()) {
                    }
                    this.A0B.A00.get();
                    PlatformLogger.platformEventStructuredLoggerAddPointForE2EEMedia(j, 0, "forward_no_sdk");
                    C5QX c5qx2 = (C5QX) this.A05.A00.get();
                    if (!z) {
                    }
                } else if (C82883ss.A00((C82883ss) C273418w.A0D(this.A04), message) == C4DA.PHOTOS) {
                }
            } else {
                if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
                    throw C18P.A0r(threadKey, "Send message not supported for thread type: ", AnonymousClass001.A0k());
                }
                A00(this).A0N(message, ft8, c51r, z, z2);
            }
            SettableFuture settableFuture = new SettableFuture();
            settableFuture.set(new C64802wd(message, true, false));
            C02M.A00(96033008);
            return settableFuture;
        } catch (Throwable th) {
            C02M.A00(-257159203);
            throw th;
        }
    }

    public /* bridge */ /* synthetic */ SettableFuture A03(ImmutableList immutableList, Long l, String str) {
        long jLongValue = l.longValue();
        C24750yX.A0G(immutableList, 1);
        final GTG gtgA00 = A00(this);
        Long lValueOf = Long.valueOf(jLongValue);
        final SettableFuture settableFutureA0f = C18N.A0f();
        final long jA0D = C18P.A0D(gtgA00.A06);
        final ThreadKey threadKeyA0P = ThreadKey.A0P(C2M9.A0E, gtgA00.A0M(lValueOf, str, immutableList).A00);
        final C23K c23k = (C23K) gtgA00.A0C.get();
        final InterfaceC76223ei interfaceC76223ei = new InterfaceC76223ei() { // from class: X.3Sd
            @Override // p000X.InterfaceC76223ei
            public void CXC(Set set) {
                GTG gtg = gtgA00;
                if (C18P.A0D(gtg.A06) - jA0D > 10000) {
                    settableFutureA0f.setException(new TimeoutException("timeout on waiting optimistic to non-optimistic transition"));
                } else if (set.contains("orca_thread_list")) {
                    GTG.A0I(gtg, settableFutureA0f, threadKeyA0P.A04);
                }
            }

            @Override // p000X.InterfaceC76223ei
            public /* synthetic */ void CXD(Set set, Map map) {
            }
        };
        c23k.A00(interfaceC76223ei);
        settableFutureA0f.addListener(new Runnable() { // from class: X.3Y6
            public static final String __redex_internal_original_name = "MsysFacebookMutationService$$ExternalSyntheticLambda12";

            @Override // java.lang.Runnable
            public final void run() {
                c23k.A01(interfaceC76223ei);
            }
        }, C1E5.A01);
        GTG.A0I(gtgA00, settableFutureA0f, threadKeyA0P.A04);
        return settableFutureA0f;
    }

    public void A04(ThreadKey threadKey) {
        C1070751e c1070751eA0C;
        MailboxCallback ecy;
        C24750yX.A0G(threadKey, 0);
        if (ThreadKey.A0V(threadKey)) {
            C273418w.A0G(this.A0D);
            if (C30341Nf.A07()) {
                GQY gqyA01 = A01(this);
                c1070751eA0C = GQY.A00(gqyA01).A0C(C18O.A0h(threadKey, gqyA01));
                ecy = new C64182vV(gqyA01, 9);
                c1070751eA0C.addResultCallback(ecy);
            } else {
                ((C30276EGe) C273418w.A0D(this.A08)).A06(threadKey);
            }
        } else if (ThreadKey.A0n(threadKey) || ThreadKey.A0a(threadKey)) {
            GTG gtgA00 = A00(this);
            c1070751eA0C = C18O.A0L(gtgA00).A0C(C18P.A0k(threadKey, gtgA00));
            ecy = new ECY(threadKey, gtgA00, 9);
            c1070751eA0C.addResultCallback(ecy);
        } else {
            if (!threadKey.A1N()) {
                throw C18P.A0r(threadKey, "leaveGroup not supported for thread type: ", AnonymousClass001.A0k());
            }
            C0M4 c0m4 = this.A08.A00;
            ((C30276EGe) c0m4.get()).A06(threadKey);
            ((C30276EGe) c0m4.get()).A05(threadKey);
        }
        MsysFetchThreadOperation msysFetchThreadOperationA01 = ((C30401Np) C273418w.A0D(this.A06)).A01(threadKey);
        if (msysFetchThreadOperationA01 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putSerializable("broadcast_cause", EnumC114065Wr.THREADS_REMOVE);
            msysFetchThreadOperationA01.A06.A07(bundleA0G, msysFetchThreadOperationA01.A05, msysFetchThreadOperationA01.A07, "com.facebook.messaging.msys.core.MsysFetchThreadOperation");
        }
    }

    public void A05(ThreadKey threadKey) {
        if (threadKey.A15()) {
            GQY gqyA01 = A01(this);
            GQY.A00(gqyA01).A0A(C18O.A0h(threadKey, gqyA01)).addResultCallback(new C64182vV(gqyA01, 10));
            return;
        }
        if (!threadKey.A1T() && !ThreadKey.A0Z(threadKey)) {
            throw C18P.A0r(threadKey, "Mark thread as archived not support for thread type: ", AnonymousClass001.A0k());
        }
        GTG gtgA00 = A00(this);
        boolean zA02 = C62152rl.A02(gtgA00);
        C877146l c877146lA0L = C18O.A0L(gtgA00);
        if (zA02) {
            c877146lA0L.A0A(C18P.A0k(threadKey, gtgA00));
            return;
        }
        long jA0x = threadKey.A0x();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c877146lA0L.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "archiveThread");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Ns2(c1070751eA07, c877146lA0L, iA03, 0, jA0x), false), iA03);
    }

    public void A06(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        if (threadKey.A15()) {
            GQY gqyA01 = A01(this);
            GQY.A00(gqyA01).A0E(C18O.A0h(threadKey, gqyA01)).addResultCallback(new C64182vV(gqyA01, 11));
            return;
        }
        if (!threadKey.A1T() && !ThreadKey.A0Z(threadKey)) {
            throw C18P.A0r(threadKey, "Mark thread as unarchived not support for thread type: ", AnonymousClass001.A0k());
        }
        GTG gtgA00 = A00(this);
        boolean zA02 = C62152rl.A02(gtgA00);
        C877146l c877146lA0L = C18O.A0L(gtgA00);
        if (zA02) {
            c877146lA0L.A0E(C18P.A0k(threadKey, gtgA00));
            return;
        }
        long jA0x = threadKey.A0x();
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146lA0L, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "unarchiveThread");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new Ns2(c1070751eA07, c877146lA0L, iA03, 3, jA0x), false), iA03);
    }

    public /* bridge */ /* synthetic */ void A07(ThreadKey threadKey, C2MG c2mg, HPT hpt, Long l, Long l2) {
        C30276EGe c30276EGe;
        long jLongValue;
        int i;
        GQY gqyA01;
        C1070751e c1070751eA04;
        int i2;
        long jLongValue2 = l.longValue();
        C24750yX.A0G(threadKey, 0);
        if (!ThreadKey.A0V(threadKey)) {
            if (!ThreadKey.A0n(threadKey)) {
                throw C18P.A0r(threadKey, "clientParticipantUpdateAdminStatus not supported for thread type: ", AnonymousClass001.A0k());
            }
            C2MG c2mg2 = C2MG.A05;
            GTG gtgA00 = A00(this);
            ECY ecy = new ECY(gtgA00, hpt, 11);
            C877146l c877146l = (C877146l) gtgA00.A0I.get();
            String strA0k = C18P.A0k(threadKey, gtgA00);
            Long lValueOf = Long.valueOf(jLongValue2);
            (c2mg == c2mg2 ? c877146l.A06(lValueOf, strA0k) : c877146l.A04(lValueOf, strA0k)).addResultCallback(ecy);
            return;
        }
        C2MG c2mg3 = C2MG.A05;
        C273418w.A0G(this.A0D);
        boolean zA07 = C30341Nf.A07();
        if (c2mg == c2mg3) {
            if (zA07) {
                gqyA01 = A01(this);
                c1070751eA04 = GQY.A00(gqyA01).A06(Long.valueOf(jLongValue2), C18O.A0h(threadKey, gqyA01));
                i2 = 13;
                c1070751eA04.addResultCallback(new ECY(hpt, gqyA01, i2));
                return;
            }
            if (l2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c30276EGe = (C30276EGe) C273418w.A0D(this.A08);
            jLongValue = l2.longValue();
            i = 1;
            C30276EGe.A00(c30276EGe, hpt, i, jLongValue);
        }
        if (zA07) {
            gqyA01 = A01(this);
            c1070751eA04 = GQY.A00(gqyA01).A04(Long.valueOf(jLongValue2), C18O.A0h(threadKey, gqyA01));
            i2 = 14;
            c1070751eA04.addResultCallback(new ECY(hpt, gqyA01, i2));
            return;
        }
        if (l2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c30276EGe = (C30276EGe) C273418w.A0D(this.A08);
        jLongValue = l2.longValue();
        i = 0;
        C30276EGe.A00(c30276EGe, hpt, i, jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A08(ModifyThreadParams modifyThreadParams) {
        GQY gqyA01;
        Long lA0c;
        AbstractC62092re abstractC62092reA08;
        int i;
        GQY gqy;
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        C1070751e c1070751eA07;
        int iA03;
        NsE nsE;
        ThreadKey threadKey = modifyThreadParams.A02;
        if (modifyThreadParams.A0D) {
            GTG gtgA00 = A00(this);
            String str = modifyThreadParams.A07;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            boolean zA02 = C62152rl.A02(gtgA00);
            C877146l c877146lA0L = C18O.A0L(gtgA00);
            if (zA02) {
                c877146lA0L.A0F(C18P.A0k(threadKey, gtgA00), str);
                return;
            }
            long jA0x = threadKey.A0x();
            z = false;
            interfaceExecutorC879147rARm = c877146lA0L.mMailboxApiHandleMetaProvider.ARm(0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            iA03 = AbstractC62092re.A03(c1070751eA07, "updateNameForThread");
            nsE = new NsE(c1070751eA07, c877146lA0L, str, iA03, 1, jA0x);
        } else {
            if (!modifyThreadParams.A0B) {
                if (modifyThreadParams.A0C) {
                    C34626Gcc c34626Gcc = (C34626Gcc) AbstractC29061Hl.A06(this.A00, 99149);
                    long j = modifyThreadParams.A00;
                    MailboxFeature mailboxFeature = (MailboxFeature) c34626Gcc.A01.get();
                    Long lValueOf = Long.valueOf(threadKey.A0w());
                    Long lValueOf2 = Long.valueOf(j);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    abstractC62092reA08 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                    C18P.A1A(abstractC62092reA08, interfaceExecutorC879147rARm2, new C62962t4(3, mailboxFeature, lValueOf2, lValueOf, abstractC62092reA08), false);
                    i = 21;
                    gqy = c34626Gcc;
                } else {
                    ModifyThreadParams.NicknamePair nicknamePair = modifyThreadParams.A05;
                    if (nicknamePair == null) {
                        if (!modifyThreadParams.A0F) {
                            throw AnonymousClass001.A0P("Unsupported modify-threads operation.");
                        }
                        MediaResource mediaResource = modifyThreadParams.A06;
                        if (mediaResource == null) {
                            gqyA01 = A01(this);
                            C24750yX.A0F(threadKey);
                            lA0c = null;
                        } else {
                            C30333EIp c30333EIp = (C30333EIp) ((HRG) C273418w.A0D(this.A03)).DCr(mediaResource).get();
                            int iIntValue = c30333EIp.A03.intValue();
                            if (iIntValue != 3) {
                                if (iIntValue == 4) {
                                    throw C18N.A0r("Media upload failure", c30333EIp.A06);
                                }
                                throw AnonymousClass001.A0P(AbstractC44809L6o.A00(289));
                            }
                            MediaUploadResult mediaUploadResult = c30333EIp.A00;
                            if (mediaUploadResult == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String str2 = mediaUploadResult.A08;
                            if (str2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            gqyA01 = A01(this);
                            C24750yX.A0F(threadKey);
                            lA0c = C18O.A0c(str2);
                        }
                        gqyA01.A04(threadKey, lA0c);
                        return;
                    }
                    C24750yX.A0F(threadKey);
                    String str3 = nicknamePair.A01;
                    C24750yX.A0C(str3);
                    String str4 = nicknamePair.A00;
                    if (!ThreadKey.A0Y(threadKey)) {
                        GTG gtgA002 = A00(this);
                        C18O.A0L(gtgA002).A08(C18O.A0c(str3), C18P.A0k(threadKey, gtgA002), str4);
                        return;
                    }
                    GQY gqyA012 = A01(this);
                    long j2 = Long.parseLong(str3);
                    C24750yX.A0G(threadKey, 0);
                    abstractC62092reA08 = GQY.A00(gqyA012).A08(Long.valueOf(j2), C18O.A0h(threadKey, gqyA012), str4);
                    i = 14;
                    gqy = gqyA012;
                }
                abstractC62092reA08.addResultCallback(new C64182vV(gqy, i));
                return;
            }
            if (!ThreadKey.A0r(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0j(threadKey) && !ThreadKey.A0Z(threadKey)) {
                return;
            }
            GTG gtgA003 = A00(this);
            ThreadCustomization threadCustomization = modifyThreadParams.A04;
            String str5 = threadCustomization.A02;
            if (((C113975Wi) gtgA003.A04.get()).A01()) {
                String str6 = threadCustomization.A01;
                Long lValueOf3 = null;
                if (str6 != null) {
                    try {
                        lValueOf3 = Long.valueOf(Long.parseLong(str6));
                    } catch (NumberFormatException unused) {
                    }
                }
                if (C62152rl.A02(gtgA003)) {
                    C877146l c877146lA0L2 = C18O.A0L(gtgA003);
                    String strA0k = C18P.A0k(threadKey, gtgA003);
                    if (str5 == null) {
                        str5 = "";
                    }
                    c877146lA0L2.A09(lValueOf3, strA0k, str5);
                    return;
                }
                MailboxFeature mailboxFeature2 = (MailboxFeature) gtgA003.A0J.get();
                long jA0x2 = threadKey.A0x();
                if (str5 == null) {
                    str5 = "";
                }
                InterfaceExecutorC879147r interfaceExecutorC879147rARm3 = mailboxFeature2.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm3);
                if (interfaceExecutorC879147rARm3.CtE(new Th0(mailboxFeature2, lValueOf3, mailboxFutureImplA04, str5, 1, jA0x2))) {
                    return;
                }
                mailboxFutureImplA04.cancel(false);
                return;
            }
            C877146l c877146lA0L3 = C18O.A0L(gtgA003);
            long jA0x3 = threadKey.A0x();
            if (str5 == null) {
                str5 = "";
            }
            z = false;
            interfaceExecutorC879147rARm = c877146lA0L3.mMailboxApiHandleMetaProvider.ARm(0);
            c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
            iA03 = AbstractC62092re.A03(c1070751eA07, "updateEmojiForThread");
            nsE = new NsE(c1070751eA07, c877146lA0L3, str5, iA03, 0, jA0x3);
        }
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, nsE, z), iA03);
    }

    public void A09(ImmutableList immutableList) {
        MsysFetchThreadOperation msysFetchThreadOperation;
        C1070751e c1070751eA0B;
        MailboxCallback c64182vV;
        C24750yX.A0G(immutableList, 0);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKey = (ThreadKey) c4ggA0e.next();
            if (ThreadKey.A0Y(threadKey)) {
                GQY gqyA01 = A01(this);
                C24750yX.A0F(threadKey);
                C24750yX.A0G(threadKey, 0);
                c1070751eA0B = GQY.A00(gqyA01).A0B(C18O.A0h(threadKey, gqyA01));
                c64182vV = new C64182vV(gqyA01, 8);
            } else if (ThreadKey.A0r(threadKey) || ThreadKey.A0Z(threadKey)) {
                GTG gtgA00 = A00(this);
                boolean zA02 = C62152rl.A02(gtgA00);
                C877146l c877146lA0L = C18O.A0L(gtgA00);
                if (zA02) {
                    c1070751eA0B = c877146lA0L.A0B(C18P.A0k(threadKey, gtgA00));
                } else {
                    long jA0x = threadKey.A0x();
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146lA0L, 0);
                    c1070751eA0B = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                    int iA03 = AbstractC62092re.A03(c1070751eA0B, "deleteThread");
                    C18N.A1U(C18P.A1V(c1070751eA0B, interfaceExecutorC879147rA0P, new Ns2(c1070751eA0B, c877146lA0L, iA03, 1, jA0x), false), iA03);
                }
                c64182vV = new ECY(threadKey, gtgA00, 10);
            } else {
                if (!ThreadKey.A0f(threadKey)) {
                    throw C18P.A0r(threadKey, "Delete thread not supported for thread type: ", AnonymousClass001.A0k());
                }
                ((C30276EGe) C273418w.A0D(this.A08)).A05(threadKey);
            }
            c1070751eA0B.addResultCallback(c64182vV);
        }
        C83303te c83303te = (C83303te) ((C30401Np) C273418w.A0D(this.A06)).A00.get();
        synchronized (c83303te.A01) {
            msysFetchThreadOperation = c83303te.A00;
        }
        if (msysFetchThreadOperation == null || !immutableList.contains(msysFetchThreadOperation.A07)) {
            return;
        }
        msysFetchThreadOperation.A01();
    }
}
