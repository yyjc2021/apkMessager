package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.95F */
/* loaded from: classes5.dex */
public final class C95F {
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public final C1Ae A07;
    public final C273418w A03 = AbstractC165607oQ.A0P();
    public final C273418w A00 = C273518x.A00(69133);

    public C95F(C1Ae c1Ae) {
        this.A07 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A05 = C273318u.A03(interfaceC76673fl, 69137);
        this.A02 = C273318u.A03(interfaceC76673fl, 147687);
        Context contextA07 = AbstractC165607oQ.A07(interfaceC76673fl);
        this.A06 = contextA07;
        this.A01 = C27791Ba.A00(contextA07, 65619);
        this.A04 = C273318u.A03(interfaceC76673fl, 101012);
    }

    public final void A00(Context context, FbUserSession fbUserSession, EBB ebb, QuickReplyLoggingType quickReplyLoggingType, QuickReplyItem quickReplyItem, ThreadKey threadKey, String str, int i, long j, boolean z) {
        String str2;
        String strA0r;
        String str3;
        C62112rg c62112rgA0A;
        AbstractC09640Lv c9b1;
        String str4;
        ExtensionParams extensionParamsA00;
        C24750yX.A0H(quickReplyItem, 1, threadKey);
        C24750yX.A0G(fbUserSession, 8);
        long jA01 = C273418w.A01(this.A03) - j;
        if (str != null) {
            C273418w.A0G(this.A02);
            String str5 = quickReplyItem.A0B;
            if (str5 == null) {
                str5 = "";
            }
            String strA15 = AbstractC93734aB.A15(threadKey);
            String strValueOf = String.valueOf(threadKey.A05);
            C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1607));
            if (c62112rgA0A2.isSampled()) {
                AbstractC93744aC.A1A(c62112rgA0A2, Long.parseLong(strA15));
                c62112rgA0A2.A6X("position", C18N.A0l(i));
                c62112rgA0A2.A7f("ad_id", str);
                c62112rgA0A2.A7f("message_key", str5);
                c62112rgA0A2.A6X("user_id", AbstractC18180ln.A0g(strValueOf));
                c62112rgA0A2.A5N("is_duplicated_click", null);
                c62112rgA0A2.Beo();
            }
        }
        String strValueOf2 = quickReplyItem.A0A;
        if (strValueOf2 != null && AbstractC18130li.A0V(strValueOf2, "mm_opt_in_icebreaker_", false)) {
            int length = strValueOf2.length();
            strValueOf2 = C24750yX.A05(strValueOf2, AbstractC18130li.A07(strValueOf2, "mm_opt_in_icebreaker_", length - 1), length - 3);
        }
        C8Y2 c8y2 = quickReplyItem.A02;
        C8Y2 c8y22 = C8Y2.POLL;
        if (c8y2 == c8y22) {
            PollingInputParams pollingInputParams = new PollingInputParams(EnumC198449Za.POLL_COMPOSER_ENTRY_POINT, threadKey, null, null, null, false);
            if (ebb != null) {
                extensionParamsA00 = GPQ.A01(threadKey, pollingInputParams);
                ebb.D9l(extensionParamsA00);
            }
        } else {
            c8y22 = C8Y2.PROMPT;
            if (c8y2 != c8y22) {
                C0M4 c0m4 = this.A00.A00;
                C208619vi c208619vi = (C208619vi) c0m4.get();
                String strA152 = AbstractC93734aB.A15(threadKey);
                if (c8y2 == null || (str2 = c8y2.dbValue) == null) {
                    str2 = "";
                }
                if (!z) {
                    strValueOf2 = String.valueOf(i);
                }
                String str6 = quickReplyItem.A0B;
                C24750yX.A0B(str6);
                if (quickReplyLoggingType != null) {
                    int iOrdinal = quickReplyLoggingType.ordinal();
                    if (iOrdinal == 1) {
                        c62112rgA0A = C18O.A0A(C273418w.A03(c208619vi.A00), "ls_business_icebreaker_tapped");
                        if (c62112rgA0A.isSampled() && strValueOf2 != null) {
                            c9b1 = new C9B1();
                            c9b1.A07("id", strValueOf2);
                            AbstractC165607oQ.A1I(c9b1, "type", 64);
                            if (strA152 != null) {
                                C9B0 c9b0 = new C9B0();
                                c9b0.A07("id", strA152);
                                c62112rgA0A.A7h(c9b0, "page");
                                str4 = "quick_reply";
                                c62112rgA0A.A7h(c9b1, str4);
                                c62112rgA0A.Beo();
                            }
                        }
                    } else if (iOrdinal == 0) {
                        c62112rgA0A = C18O.A0A(C273418w.A03(c208619vi.A00), "ls_bot_composer_quick_reply_tapped");
                        if (c62112rgA0A.isSampled() && strValueOf2 != null) {
                            C193469Ay c193469Ay = new C193469Ay();
                            c193469Ay.A07("id", strValueOf2);
                            AbstractC165607oQ.A1I(c193469Ay, "type", AbstractC202409iu.A00(str2));
                            if (strA152 != null) {
                                C193459Ax c193459Ax = new C193459Ax();
                                c193459Ax.A07("id", strA152);
                                c62112rgA0A.A7h(c193459Ax, "page");
                                c62112rgA0A.A7h(c193469Ay, "quick_reply");
                                c9b1 = new C9Aw();
                                AbstractC165607oQ.A1I(c9b1, "type", z ? 59 : 58);
                                str4 = "display";
                                c62112rgA0A.A7h(c9b1, str4);
                                c62112rgA0A.Beo();
                            }
                        }
                    }
                }
                QuickReplyLoggingType quickReplyLoggingType2 = QuickReplyLoggingType.A05;
                QuickReplyLoggingType quickReplyLoggingType3 = quickReplyItem.A01;
                if (quickReplyLoggingType2 == quickReplyLoggingType3) {
                    ((C208619vi) c0m4.get()).A00("tray_item_tap", C18O.A0g(threadKey), threadKey.A06.toString(), threadKey.A1T() ? "MI" : threadKey.A15() ? "ACT" : null);
                } else if (QuickReplyLoggingType.A07 == quickReplyLoggingType3) {
                    C208619vi c208619vi2 = (C208619vi) c0m4.get();
                    String str7 = quickReplyItem.A08;
                    long j2 = i;
                    if (str7 == null) {
                        str7 = "";
                    }
                    C62112rg c62112rgA0A3 = C18O.A0A(C273418w.A03(c208619vi2.A00), "msgr_smart_reply_events");
                    if (c62112rgA0A3.isSampled()) {
                        c62112rgA0A3.A0H(TraceFieldType.AdhocEventName);
                        c62112rgA0A3.A6X(C18M.A00(232), Long.valueOf(((InterfaceC17960lN) C272118f.A01(131160)).now()));
                        AbstractC93734aB.A1K(AbstractC203249kR.A00(threadKey), c62112rgA0A3);
                        c62112rgA0A3.A7f("smart_reply_batch_id", str7);
                        c62112rgA0A3.A7f("model_id", "");
                        c62112rgA0A3.A6X("index", Long.valueOf(j2));
                        c62112rgA0A3.Beo();
                    }
                }
                C137456cJ c137456cJ = (C137456cJ) AbstractC93754aD.A0m(this.A07, fbUserSession, 69131);
                if (c8y2 == C8Y2.USER_BIRTHDAY || c8y2 == C8Y2.USER_ZIP_CODE || c8y2 == C8Y2.USER_STATE) {
                    c0m4.get();
                }
                if (c137456cJ.A07) {
                    C205539p1 c205539p1 = (C205539p1) C273418w.A0D(this.A05);
                    ThreadKey threadKey2 = c137456cJ.A01.A01;
                    if (threadKey2 == null || (strA0r = AbstractC165617oR.A0r(threadKey2.A02)) == null) {
                        strA0r = "";
                    }
                    if (c8y2 == null || (str3 = c8y2.dbValue) == null) {
                        str3 = "";
                    }
                    String str8 = c137456cJ.A05;
                    boolean z2 = c137456cJ.A07;
                    String str9 = c137456cJ.A02;
                    C62112rg c62112rgA0A4 = C18O.A0A(C273418w.A03(c205539p1.A00), "messenger_ads_quick_reply_tapped");
                    if (c62112rgA0A4.isSampled()) {
                        AbstractC93744aC.A1A(c62112rgA0A4, Long.parseLong(strA0r));
                        c62112rgA0A4.A7f(AbstractC93724aA.A00(288), str9);
                        c62112rgA0A4.A7f("message_id", str8);
                        c62112rgA0A4.A7f("title", str6);
                        c62112rgA0A4.A7f("payload", strValueOf2);
                        c62112rgA0A4.A7f("type", str3);
                        c62112rgA0A4.A6X("index", C18N.A0l(i));
                        c62112rgA0A4.A5N(AbstractC76793hO.A00(3), Boolean.valueOf(z2));
                        c62112rgA0A4.A6X("ttc", Long.valueOf(jA01));
                        c62112rgA0A4.Beo();
                    }
                }
                if (c8y2 != null && C8Y2.UNSET_OR_UNRECOGNIZED_QUICK_REPLY_TYPE != c8y2) {
                    if (c8y2 == C8Y2.TEXT) {
                        ((C49Y) C273418w.A0D(this.A01)).Cur(AnonymousClass001.A08("platform_postback_finished"));
                        return;
                    }
                    return;
                } else {
                    if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                        return;
                    }
                    C273418w.A0G(this.A04);
                    C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
                    c23061AwOA0b.A0M(2132034967);
                    c23061AwOA0b.A05(2132034966);
                    c23061AwOA0b.A0A(null);
                    c23061AwOA0b.A03();
                    return;
                }
            }
            if (ebb != null) {
                extensionParamsA00 = EDJ.A00(new CreatePromptExtensionExtras(threadKey));
                ebb.D9l(extensionParamsA00);
            }
        }
        C22369AkV.A00.A0E(c8y22.toString(), AbstractC165607oQ.A12(threadKey));
    }
}
