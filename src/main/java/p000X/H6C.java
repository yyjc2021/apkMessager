package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.plugins.threadsettingsentrypoint.UgcCreationThreadSettingsActionButtonHeaderImplementation;
import com.facebook.messaging.aibot.plugins.core.threadsettings.aipagelabel.AiPageThreadSettingSubheading;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.editcommunitybutton.CommunityMessagingEditCommunityButtonImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.privacylevelsubheading.CommunityInfoPrivacyLevelSubheading;
import com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinchatthreadsettingscontextsubheading.C0135x7b3f5893;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.actionbuttonheader.CommunityMessagingActionButtonHeaderImplementation;
import com.facebook.messaging.cutover.plugins.threadsettingse2eeactionbutton.E2EEPrivacyDisclosureThreadSettingsButtonImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.plugins.threaddetails.attributionsubheading.PublicChatsAttributionSubheadingImplementation;
import com.facebook.messaging.singleowneradditionalprofile.plugins.core.threadsettingscontextsubheading.IdentityReinforcementThreadSettingsContextSubheading;
import com.facebook.messaging.threadsettings.plugins.core.contextsubheading.activestatus.ActiveStatusThreadSettingsContextSubheading;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6C implements HOV {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ThreadKey A06;

    public H6C(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A00 = context;
        this.A02 = fbUserSession;
        this.A06 = threadKey;
        this.A01 = c0x0;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65584);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16670);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66639);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x032b A[Catch: Exception -> 0x03b9, all -> 0x03bb, TryCatch #1 {Exception -> 0x03b9, blocks: (B:15:0x00be, B:17:0x00c4, B:19:0x00c8, B:20:0x00d1, B:26:0x00e8, B:28:0x00f8, B:29:0x010f, B:139:0x02e9, B:34:0x0126, B:36:0x0131, B:38:0x013b, B:39:0x013d, B:44:0x0151, B:46:0x016f, B:47:0x0171, B:50:0x017f, B:71:0x01cc, B:55:0x0189, B:56:0x018d, B:59:0x0195, B:138:0x02e5, B:62:0x01a4, B:64:0x01b3, B:68:0x01bf, B:72:0x01d0, B:70:0x01c5, B:77:0x01ed, B:79:0x01f4, B:81:0x01fa, B:83:0x01fe, B:86:0x0205, B:89:0x0212, B:95:0x022e, B:97:0x0234, B:99:0x023a, B:101:0x023e, B:103:0x0244, B:109:0x025c, B:111:0x0268, B:113:0x027d, B:114:0x0282, B:115:0x0286, B:116:0x028a, B:118:0x028e, B:123:0x0299, B:124:0x029f, B:125:0x02a5, B:127:0x02ae, B:132:0x02c4, B:134:0x02d4, B:136:0x02d8, B:137:0x02e0, B:144:0x02fb, B:147:0x031d, B:152:0x032b, B:153:0x0334, B:158:0x035a, B:166:0x0391, B:159:0x035f, B:162:0x036b, B:165:0x0389, B:149:0x0323, B:171:0x03a5, B:173:0x03ab, B:175:0x03b1, B:176:0x03b3), top: B:264:0x00be, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x035f A[Catch: Exception -> 0x03b9, all -> 0x03bb, TryCatch #1 {Exception -> 0x03b9, blocks: (B:15:0x00be, B:17:0x00c4, B:19:0x00c8, B:20:0x00d1, B:26:0x00e8, B:28:0x00f8, B:29:0x010f, B:139:0x02e9, B:34:0x0126, B:36:0x0131, B:38:0x013b, B:39:0x013d, B:44:0x0151, B:46:0x016f, B:47:0x0171, B:50:0x017f, B:71:0x01cc, B:55:0x0189, B:56:0x018d, B:59:0x0195, B:138:0x02e5, B:62:0x01a4, B:64:0x01b3, B:68:0x01bf, B:72:0x01d0, B:70:0x01c5, B:77:0x01ed, B:79:0x01f4, B:81:0x01fa, B:83:0x01fe, B:86:0x0205, B:89:0x0212, B:95:0x022e, B:97:0x0234, B:99:0x023a, B:101:0x023e, B:103:0x0244, B:109:0x025c, B:111:0x0268, B:113:0x027d, B:114:0x0282, B:115:0x0286, B:116:0x028a, B:118:0x028e, B:123:0x0299, B:124:0x029f, B:125:0x02a5, B:127:0x02ae, B:132:0x02c4, B:134:0x02d4, B:136:0x02d8, B:137:0x02e0, B:144:0x02fb, B:147:0x031d, B:152:0x032b, B:153:0x0334, B:158:0x035a, B:166:0x0391, B:159:0x035f, B:162:0x036b, B:165:0x0389, B:149:0x0323, B:171:0x03a5, B:173:0x03ab, B:175:0x03b1, B:176:0x03b3), top: B:264:0x00be, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0400  */
    @Override // p000X.HOV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        InterfaceC78183kB interfaceC78183kBA0Q;
        boolean z;
        Object objA02;
        GroupThreadData groupThreadDataAqk;
        int size;
        String strA0e;
        String str;
        String strA0t;
        Context context;
        int i;
        String str2;
        GroupThreadData groupThreadDataAqk2;
        GroupThreadData groupThreadDataAqk3;
        String str3;
        C183368jz c183368jz;
        C31753Es0 c31753Es0 = (C31753Es0) obj;
        C24750yX.A0G(c31753Es0, 0);
        C5TM c5tm = (C5TM) C273418w.A0D(this.A04);
        ThreadSummary threadSummary = c31753Es0.A00;
        C5TN c5tnA04 = c5tm.A04(threadSummary);
        if (c5tnA04 != null) {
            C31759Es8 c31759Es8 = C31759Es8.A02;
            String str4 = c5tnA04.A03;
            C273418w.A0G(this.A03);
            ThreadKey threadKey = this.A06;
            if (threadSummary != null) {
                interfaceC78183kBA0Q = ((C36571hz) C273418w.A0D(this.A05)).A0I(threadSummary, AbstractC22357AkI.A1W(threadSummary.A1B.size(), 3));
            } else {
                User user = c31753Es0.A01;
                if (user != null) {
                    interfaceC78183kBA0Q = ((C36571hz) C273418w.A0D(this.A05)).A0Q(user);
                }
            }
            if (interfaceC78183kBA0Q != null) {
                BTR btr = new BTR(str4, (List) c5tnA04.A02, 30);
                C22571Anq c22571Anq = new C22571Anq(interfaceC78183kBA0Q);
                Context context2 = this.A00;
                ThreadSummary threadSummary2 = c31753Es0.A00;
                User user2 = c31753Es0.A01;
                Capabilities capabilities = c31753Es0.A02;
                C33901cz c33901cz = c31753Es0.A04;
                FbUserSession fbUserSession = this.A02;
                GT8 gt8 = ((C33677Ftf) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_contextsubheading_ThreadSettingsContextSubheadingInterfaceSpec", "All", new Object[]{context2, threadKey, threadSummary2, user2, capabilities, c33901cz, fbUserSession})).A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = gt8.A0C;
                c1ye.A05("messaging.threadsettings.contextsubheading.ThreadSettingsContextSubheadingInterfaceSpec", "getSubheading");
                try {
                    ArrayList arrayListA0u = AnonymousClass001.A0u(GT8.A00(gt8));
                    try {
                        if (GT8.A01(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.aipagelabel.AiPageThreadSettingSubheading", "getSubheading");
                            try {
                                AiPageThreadSettingSubheading aiPageThreadSettingSubheading = gt8.A04;
                                User user3 = aiPageThreadSettingSubheading.A01;
                                arrayListA0u.add((user3 == null || !user3.A03) ? null : aiPageThreadSettingSubheading.A00.getString(2132034301));
                                C18P.A18(c1ye);
                            } catch (Exception e) {
                                throw e;
                            }
                        }
                        if (GT8.A09(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.singleowneradditionalprofile.core.threadsettingscontextsubheading.IdentityReinforcementThreadSettingsContextSubheading", "getSubheading");
                            IdentityReinforcementThreadSettingsContextSubheading identityReinforcementThreadSettingsContextSubheading = gt8.A0F;
                            C8Ut c8Ut = (C8Ut) C273418w.A0D(identityReinforcementThreadSettingsContextSubheading.A02);
                            FbUserSession fbUserSession2 = identityReinforcementThreadSettingsContextSubheading.A01;
                            User user4 = identityReinforcementThreadSettingsContextSubheading.A04;
                            if (user4 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            arrayListA0u.add(c8Ut.A01(fbUserSession2, user4, true, C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136152159465L)));
                            C18P.A18(c1ye);
                        }
                        if (GT8.A02(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.business.bmcconsiderationgrowth.sellerprofile.categorysubheading.PageCategoryThreadSettingsSubheading", "getSubheading");
                            C33901cz c33901cz2 = gt8.A05.A00;
                            String str5 = null;
                            if (!AbstractC34385GLa.A02(c33901cz2) && (c183368jz = (C183368jz) c33901cz2.A02(null, C183368jz.class)) != null) {
                                str5 = c183368jz.A02;
                            }
                            arrayListA0u.add(str5);
                            C18P.A18(c1ye);
                        }
                        if (GT8.A0A(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.threadsettings.core.contextsubheading.activestatus.ActiveStatusThreadSettingsContextSubheading", "getSubheading");
                            ActiveStatusThreadSettingsContextSubheading activeStatusThreadSettingsContextSubheading = gt8.A0G;
                            G1A g1a = (G1A) C273418w.A0D(activeStatusThreadSettingsContextSubheading.A02);
                            Context context3 = activeStatusThreadSettingsContextSubheading.A00;
                            ThreadSummary threadSummary3 = activeStatusThreadSettingsContextSubheading.A03;
                            User user5 = activeStatusThreadSettingsContextSubheading.A04;
                            C32697FYd c32697FYd = (C32697FYd) activeStatusThreadSettingsContextSubheading.A06.A02(null, C32697FYd.class);
                            String string = c32697FYd != null ? c32697FYd.A02 : null;
                            Capabilities capabilities2 = activeStatusThreadSettingsContextSubheading.A05;
                            FbUserSession fbUserSession3 = activeStatusThreadSettingsContextSubheading.A01;
                            AbstractC22361AkM.A0y(0, context3, capabilities2, fbUserSession3);
                            if (user5 != null && user5.A03) {
                                string = null;
                            } else if (string == null) {
                                if (!ThreadKey.A0m(threadSummary3 != null ? threadSummary3.A0i : null)) {
                                    string = null;
                                    if (user5 != null) {
                                        C273418w.A0G(g1a.A01);
                                        if (capabilities2.A00(50)) {
                                            String str6 = user5.A1S;
                                            String str7 = user5.A0a.displayName;
                                            string = (str6 == str7 || !(str6 == null || str7 == null || !str6.equalsIgnoreCase(str7))) ? context3.getString(2132034397) : context3.getString(2132034398, str6);
                                        }
                                    }
                                } else {
                                    if (threadSummary3 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    AbstractC29061Hl.A02(fbUserSession3, 16783);
                                    C273418w.A0G(g1a.A00);
                                    string = null;
                                }
                            }
                            arrayListA0u.add(string);
                            C18P.A18(c1ye);
                        }
                        if (GT8.A05(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.requesttojoin.requesttojoinchatthreadsettingscontextsubheading.CommunityMessagingRequestToJoinChatThreadSettingsContextSubheading", "getSubheading");
                            C0135x7b3f5893 c0135x7b3f5893 = gt8.A08;
                            ThreadSummary threadSummary4 = c0135x7b3f5893.A01;
                            boolean z2 = false;
                            if (threadSummary4 != null && (groupThreadDataAqk3 = threadSummary4.Aqk()) != null && (str3 = groupThreadDataAqk3.A0A) != null && str3.length() != 0) {
                                z2 = true;
                            }
                            arrayListA0u.add(AbstractC10760Rg.A0Z(c0135x7b3f5893.A00.getString(2132031670), z2 ? "\n" : ""));
                            C18P.A18(c1ye);
                        }
                        if (GT8.A06(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadsettings.contextsubheading.CommunityMessagingThreadSettingsContextSubheading", "getSubheading");
                            ThreadSummary threadSummary5 = gt8.A09.A00;
                            if (threadSummary5 == null || (groupThreadDataAqk2 = threadSummary5.Aqk()) == null || (str2 = groupThreadDataAqk2.A0A) == null || str2.length() <= 0) {
                                str2 = "";
                            }
                            arrayListA0u.add(str2);
                            C18P.A18(c1ye);
                        }
                        if (GT8.A04(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communityinfo.privacylevelsubheading.CommunityInfoPrivacyLevelSubheading", "getSubheading");
                            CommunityInfoPrivacyLevelSubheading communityInfoPrivacyLevelSubheading = gt8.A07;
                            Object objA022 = communityInfoPrivacyLevelSubheading.A01.A02(null, Community.class);
                            if (objA022 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            Community community = (Community) objA022;
                            long jA09 = AbstractC22358AkJ.A09(community);
                            String str8 = community.A0U;
                            C24750yX.A0C(str8);
                            if (C1289065j.A01(C18O.A0c(str8), jA09)) {
                                context = communityInfoPrivacyLevelSubheading.A00;
                                i = 2132021741;
                            } else {
                                CommunityMessagingFbGroupType communityMessagingFbGroupType = community.A0L;
                                if (communityMessagingFbGroupType != null) {
                                    int iOrdinal = communityMessagingFbGroupType.ordinal();
                                    if (iOrdinal == 0) {
                                        context = communityInfoPrivacyLevelSubheading.A00;
                                        i = 2132031216;
                                    } else if (iOrdinal == 1) {
                                        context = communityInfoPrivacyLevelSubheading.A00;
                                        i = 2132030987;
                                    } else if (iOrdinal == 2) {
                                        context = communityInfoPrivacyLevelSubheading.A00;
                                        i = 2132023497;
                                    }
                                }
                                strA0t = "";
                                arrayListA0u.add(strA0t);
                                C18P.A18(c1ye);
                            }
                            strA0t = C18N.A0t(context, i);
                            arrayListA0u.add(strA0t);
                            C18P.A18(c1ye);
                        }
                        if (GT8.A03(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.communityinfo.communitydescriptionsubheading.CommunityDescriptionSubheading", "getSubheading");
                            Community community2 = (Community) gt8.A06.A00.A02(null, Community.class);
                            if (community2 == null || (str = community2.A0R) == null) {
                                throw AnonymousClass001.A0O();
                            }
                            arrayListA0u.add(AbstractC10760Rg.A0N(str, '\n'));
                        }
                        if (GT8.A07(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.attributionsubheading.PublicChatsAttributionSubheadingImplementation", "getSubheading");
                            PublicChatsAttributionSubheadingImplementation publicChatsAttributionSubheadingImplementation = gt8.A0D;
                            C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
                            ThreadSummary threadSummary6 = publicChatsAttributionSubheadingImplementation.A02;
                            boolean zA07 = C2TH.A07(threadSummary6);
                            if (C18N.A1X(C53222Yx.A00(c53222Yx), 36318990781528872L)) {
                                if (zA07 || C2TH.A05(threadSummary6)) {
                                    size = (int) threadSummary6.A0E;
                                } else {
                                    C24750yX.A0G(threadSummary6, 0);
                                    size = threadSummary6.A1B.size();
                                }
                                Integer numValueOf = Integer.valueOf(size);
                                Context context4 = publicChatsAttributionSubheadingImplementation.A00;
                                String strA00 = C0RB.A00(C18N.A0F(context4), numValueOf, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
                                if (size != 0) {
                                    strA0e = C18N.A0t(context4, zA07 ? 2132031167 : 2132033235);
                                } else {
                                    StringBuilder sbA0k = AnonymousClass001.A0k();
                                    sbA0k.append(context4.getString(zA07 ? 2132031167 : 2132033235));
                                    sbA0k.append(" \u2022 ");
                                    sbA0k.append(strA00);
                                    sbA0k.append(' ');
                                    strA0e = AnonymousClass001.A0e(context4.getResources().getString(size == 1 ? 2132033236 : 2132033237), sbA0k);
                                }
                                arrayListA0u.add(strA0e);
                            } else {
                                if (zA07) {
                                    size = 0;
                                }
                                Integer numValueOf2 = Integer.valueOf(size);
                                Context context42 = publicChatsAttributionSubheadingImplementation.A00;
                                String strA002 = C0RB.A00(C18N.A0F(context42), numValueOf2, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false);
                                if (size != 0) {
                                }
                                arrayListA0u.add(strA0e);
                            }
                        }
                        if (GT8.A08(gt8)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.descriptionsubheading.PublicChatsDescriptionSubheadingImplementation", "getSubheading");
                            ThreadSummary threadSummary7 = gt8.A0E.A00;
                            arrayListA0u.add((threadSummary7 == null || (groupThreadDataAqk = threadSummary7.Aqk()) == null) ? null : groupThreadDataAqk.A0A);
                        }
                        while (arrayListA0u.size() < GT8.A00(gt8)) {
                            arrayListA0u.add(null);
                        }
                        c1ye.A00();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Iterator it = arrayListA0u.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            CharSequence charSequence = (CharSequence) next;
                            if (charSequence != null && !AbstractC18130li.A0Q(charSequence)) {
                                arrayListA0t.add(next);
                            }
                        }
                        User user6 = c31753Es0.A01;
                        if (user6 != null) {
                            z = user6.A2G;
                        }
                        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                        C35821gg c35821ggA00 = C35811gf.A00();
                        C0X0 c0x0 = this.A01;
                        Capabilities capabilities3 = c31753Es0.A02;
                        C33901cz c33901cz3 = c31753Es0.A04;
                        C34439GRz c34439GRz = ((C33676Fte) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_actionbuttonheader_ActionButtonHeaderInterfaceSpec", "All", new Object[]{context2, threadKey, threadSummary, user6, c0x0, capabilities3, c33901cz3, fbUserSession})).A00;
                        atomicIntegerA15.getAndIncrement();
                        C1YE c1ye2 = c34439GRz.A0B;
                        c1ye2.A05("messaging.threadsettings.actionbuttonheader.ActionButtonHeaderInterfaceSpec", "getActionButtonHeaderItem");
                        try {
                            ArrayList arrayListA0u2 = AnonymousClass001.A0u(C34439GRz.A00(c34439GRz));
                            if (C34439GRz.A04(c34439GRz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("messaging.cutover.threadsettingse2eeactionbutton.E2EEPrivacyDisclosureThreadSettingsButtonImpl", "getActionButtonHeaderItem");
                                try {
                                    try {
                                        E2EEPrivacyDisclosureThreadSettingsButtonImpl e2EEPrivacyDisclosureThreadSettingsButtonImpl = c34439GRz.A08;
                                        Context context5 = e2EEPrivacyDisclosureThreadSettingsButtonImpl.A00;
                                        C24750yX.A0G(context5, 1);
                                        C271918d c271918dA0J = AbstractC22352AkD.A0J(context5, 66203);
                                        CharSequence charSequenceA0t = C18N.A0t(context5, 2132022286);
                                        Drawable drawable = context5.getDrawable(C01892.fb_ic_privacy_filled_16);
                                        if (drawable != null) {
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                            spannableStringBuilder.append(" ");
                                            spannableStringBuilder.append(" ");
                                            spannableStringBuilder.append(charSequenceA0t);
                                            int iA00 = C0CS.A00(context5, 9.0f);
                                            drawable.setBounds(0, 0, iA00, iA00);
                                            C45811zp c45811zp = C45801zo.A03;
                                            drawable.setColorFilter(C45811zp.A00(((MigColorScheme) c271918dA0J.get()).B7P()));
                                            spannableStringBuilder.setSpan(new C36587HZx(drawable, 2), 0, 1, 33);
                                            charSequenceA0t = spannableStringBuilder;
                                        }
                                        arrayListA0u2.add(new C34207GCl(ViewOnClickListenerC34510Gai.A00(e2EEPrivacyDisclosureThreadSettingsButtonImpl, 42), null, charSequenceA0t, true));
                                        C18P.A18(c1ye2);
                                    } finally {
                                        C18P.A18(c1ye2);
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            }
                            if (C34439GRz.A03(c34439GRz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("messaging.communitymessaging.threadsettings.actionbuttonheader.CommunityMessagingActionButtonHeaderImplementation", "getActionButtonHeaderItem");
                                CommunityMessagingActionButtonHeaderImplementation communityMessagingActionButtonHeaderImplementation = c34439GRz.A07;
                                Context context6 = communityMessagingActionButtonHeaderImplementation.A00;
                                arrayListA0u2.add(new C34207GCl(ViewOnClickListenerC34510Gai.A00(communityMessagingActionButtonHeaderImplementation, 34), context6.getString(2132021912), context6.getString(2132017874), false));
                                C18P.A18(c1ye2);
                            }
                            if (C34439GRz.A02(c34439GRz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("messaging.communitymessaging.communityinfo.editcommunitybutton.CommunityMessagingEditCommunityButtonImplementation", "getActionButtonHeaderItem");
                                CommunityMessagingEditCommunityButtonImplementation communityMessagingEditCommunityButtonImplementation = c34439GRz.A06;
                                ThreadSummary threadSummary8 = communityMessagingEditCommunityButtonImplementation.A03;
                                arrayListA0u2.add(new C34207GCl(new DFI(threadSummary8 != null ? ECF.A1A(threadSummary8) : null, communityMessagingEditCommunityButtonImplementation, 18), null, communityMessagingEditCommunityButtonImplementation.A00.getString(2132021918), false));
                                C18P.A18(c1ye2);
                            }
                            if (C34439GRz.A01(c34439GRz)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A04("messaging.aibot.botpicker.ugcbot.creation.threadsettingsentrypoint.UgcCreationThreadSettingsActionButtonHeaderImplementation", "getActionButtonHeaderItem");
                                UgcCreationThreadSettingsActionButtonHeaderImplementation ugcCreationThreadSettingsActionButtonHeaderImplementation = c34439GRz.A05;
                                arrayListA0u2.add(new C34207GCl(new DFI((C5TO) ugcCreationThreadSettingsActionButtonHeaderImplementation.A03.A02(null, C5TO.class), ugcCreationThreadSettingsActionButtonHeaderImplementation, 5), null, ugcCreationThreadSettingsActionButtonHeaderImplementation.A00.getString(2132018364), false));
                            }
                            while (arrayListA0u2.size() < C34439GRz.A00(c34439GRz)) {
                                arrayListA0u2.add(null);
                            }
                            c1ye2.A00();
                            if (!arrayListA0u2.isEmpty()) {
                                AnonymousClass289 anonymousClass289 = C31746Erl.A01;
                                C31746Erl c31746Erl = new C31746Erl();
                                c31746Erl.A00 = arrayListA0u2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c35821ggA00.A01(anonymousClass289, c31746Erl);
                            }
                            if (threadKey.A13() && (objA02 = c33901cz3.A02(null, C5TO.class)) != null) {
                                c35821ggA00.A01(C5TO.A0D, objA02);
                            }
                            if (C5TP.A01(capabilities3)) {
                                c35821ggA00.A01(GHN.A01, GHN.A00);
                            }
                            Object objA023 = c33901cz3.A02(null, C5TQ.class);
                            if (objA023 != null) {
                                c35821ggA00.A01(C5TQ.A01, objA023);
                            }
                            Object objA024 = c33901cz3.A02(null, C5TR.class);
                            if (objA024 != null) {
                                c35821ggA00.A01(C5TR.A01, objA024);
                            }
                            HeterogeneousMap heterogeneousMapA00 = c35821ggA00.A00();
                            C24750yX.A0G(heterogeneousMapA00, 6);
                            C31786EtM c31786EtM = new C31786EtM();
                            c31786EtM.A01 = btr;
                            c31786EtM.A00 = c22571Anq;
                            c31786EtM.A04 = arrayListA0t;
                            c31786EtM.A05 = z;
                            c31786EtM.A02 = heterogeneousMapA00;
                            c31786EtM.A03 = "ContextRow";
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c31786EtM;
                        } catch (Throwable th) {
                            c1ye2.A00();
                            throw th;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            }
        }
        return null;
    }
}
