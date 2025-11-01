package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelediting.channeleditingoperation.ChatChannelEditingImplementation;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummarySaveParams;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public final class CXr {
    public C26710CiJ A00;

    public void A00(CommunityChannelPrivacyType communityChannelPrivacyType, MessengerApprovalMode messengerApprovalMode, ThreadSummary threadSummary, ImmutableList immutableList, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        long j;
        C27823D8a c27823D8a = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27823D8a.A08;
        c1ye.A05("messaging.communitymessaging.channeleditingoperation.ChannelEditingOperationInterfaceSpec", "performOperation");
        try {
            try {
                try {
                    if (str.equals("create_chat") && C27823D8a.A00(c27823D8a)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation", "performOperation");
                        ChatChannelCreationImplementation chatChannelCreationImplementation = c27823D8a.A04;
                        if (str3 != null && str6 != null) {
                            Context context = chatChannelCreationImplementation.A00;
                            C27348Ct8 c27348Ct8 = new C27348Ct8(C273318u.A01(context, 83049), C273318u.A01(context, 83048), messengerApprovalMode, chatChannelCreationImplementation, l2, str6, str9, str7);
                            Cxj cxj = (Cxj) c27348Ct8.A01.get();
                            String str11 = c27348Ct8.A06;
                            C0M4 c0m4 = cxj.A00.A00;
                            C18N.A0W(c0m4).markerStart(231287744);
                            C18N.A0W(c0m4).markerAnnotate(231287744, "group_id", str11);
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            String str12 = c27348Ct8.A05;
                            if (str12 != null) {
                                linkedHashMapA10.put("entry_point", str12);
                            }
                            MessengerApprovalMode messengerApprovalMode2 = c27348Ct8.A02;
                            if (messengerApprovalMode2 != null && messengerApprovalMode2 == MessengerApprovalMode.A03) {
                                linkedHashMapA10.put("member_join_request_enabled", ConstantsKt.CAMERA_ID_BACK);
                            }
                            ((C22724AqU) c27348Ct8.A00.get()).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(c27348Ct8.A04), str11, null, null, "chat_create_button", "chat_creation_sheet", "thread_create", c27348Ct8.A07, null, linkedHashMapA10));
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            LiveData liveDataA00 = ((C34635Gcl) AbstractC29061Hl.A06(chatChannelCreationImplementation.A02, 100104)).A00(new CommunityMessagingThreadSummarySaveParams(communityChannelPrivacyType, messengerApprovalMode, threadSummary, immutableList, C0RG.A00, l, l2, str9, str4, str10, str6, str3, null, AbstractC22362AkN.A13("joinRequestApprovalSetting", AbstractC93764aE.A0e("approvalMode", hashSetA0x, hashSetA0x))), str2);
                            C24750yX.A0K(liveDataA00, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary>");
                            ChatChannelCreationImplementation.A00(liveDataA00, c27348Ct8, chatChannelCreationImplementation);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("edit_chat") && C27823D8a.A02(c27823D8a)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelediting.channeleditingoperation.ChatChannelEditingImplementation", "performOperation");
                        ChatChannelEditingImplementation chatChannelEditingImplementation = c27823D8a.A06;
                        if (threadSummary != null) {
                            CommunityMessagingThreadSummarySaveParams communityMessagingThreadSummarySaveParams = new CommunityMessagingThreadSummarySaveParams(null, null, threadSummary, immutableList, C0RG.A01, l, null, null, str4, str10, "", str3, str7, AnonymousClass001.A0x());
                            Context context2 = chatChannelEditingImplementation.A00;
                            C34820Gfu c34820GfuA01 = ((GDQ) C273318u.A05(context2, 82473)).A01(context2, 2132021915);
                            c34820GfuA01.ABM();
                            DGL.A00(chatChannelEditingImplementation.A01, ((C34635Gcl) AbstractC29061Hl.A06(chatChannelEditingImplementation.A02, 100104)).A00(communityMessagingThreadSummarySaveParams, str2), new C29746Dxf(c34820GfuA01, chatChannelEditingImplementation, threadSummary, l2, str3, str4, str5, str6, str7, str8), 33);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (str.equals("suggest_chat") && C27823D8a.A01(c27823D8a)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation", "performOperation");
                        ChatChannelSuggestionImplementation chatChannelSuggestionImplementation = c27823D8a.A05;
                        if (str3 != null && str6 != null) {
                            boolean zA1S = AnonymousClass001.A1S(str10);
                            MessengerApprovalMode messengerApprovalMode3 = messengerApprovalMode == null ? MessengerApprovalMode.A04 : messengerApprovalMode;
                            C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                            LinkedHashMap linkedHashMapA102 = C18N.A10();
                            linkedHashMapA102.put(C18M.A00(344), str3);
                            if (str4 != null) {
                                linkedHashMapA102.put("char_cnt_in_description", str4);
                            }
                            linkedHashMapA102.put("has_image", zA1S ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                            linkedHashMapA102.put("member_join_request_enabled", String.valueOf(messengerApprovalMode3.value));
                            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(l2), str6, null, null, "submit_button", "chat_suggestion_bottom_sheet", "suggest_chat", str7, null, linkedHashMapA102));
                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                            LiveData liveDataA002 = ((C34635Gcl) AbstractC29061Hl.A06(chatChannelSuggestionImplementation.A02, 100104)).A00(new CommunityMessagingThreadSummarySaveParams(null, messengerApprovalMode, null, immutableList, C0RG.A0C, l, l2, str9, str4, str10, str6, str3, null, AbstractC93764aE.A0e("approvalMode", hashSetA0x2, hashSetA0x2)), str2);
                            C24750yX.A0K(liveDataA002, "null cannot be cast to non-null type androidx.lifecycle.LiveData<com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary>");
                            Context context3 = chatChannelSuggestionImplementation.A00;
                            C34820Gfu c34820GfuA012 = ((GDQ) C273318u.A05(context3, 82473)).A01(context3, 2132021126);
                            c34820GfuA012.ABM();
                            DGL.A00(chatChannelSuggestionImplementation.A01, liveDataA002, new C29969E3k(16, c34820GfuA012, chatChannelSuggestionImplementation), 32);
                        }
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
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

    public void A01(String str, String str2) {
        LiveData liveData;
        C27823D8a c27823D8a = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c27823D8a.A08;
        c1ye.A05("messaging.communitymessaging.channeleditingoperation.ChannelEditingOperationInterfaceSpec", "restoreOperationState");
        try {
            if (str.equals("create_chat") && C27823D8a.A00(c27823D8a)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channelcreation.chat.channeleditingoperation.ChatChannelCreationImplementation", "restoreOperationState");
                try {
                    try {
                        ChatChannelCreationImplementation chatChannelCreationImplementation = c27823D8a.A04;
                        C34635Gcl c34635Gcl = (C34635Gcl) AbstractC29061Hl.A06(chatChannelCreationImplementation.A02, 100104);
                        if (str2 != null && str2.length() != 0 && (liveData = (LiveData) c34635Gcl.A05.get(str2)) != null) {
                            ChatChannelCreationImplementation.A00(liveData, null, chatChannelCreationImplementation);
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } else {
                if (!str.equals("edit_chat") || !C27823D8a.A02(c27823D8a)) {
                    if (str.equals("suggest_chat") && C27823D8a.A01(c27823D8a)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelcreation.chat.chatsuggestion.channeleditingoperation.ChatChannelSuggestionImplementation", "restoreOperationState");
                    }
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channelediting.channeleditingoperation.ChatChannelEditingImplementation", "restoreOperationState");
            }
            C18P.A18(c1ye);
        } finally {
            c1ye.A00();
        }
    }
}
